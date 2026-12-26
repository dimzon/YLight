package com.ylight.app.innertube;

import com.ylight.app.core.YLog;
import com.ylight.app.core.jsonpath.PathBinder;
import com.ylight.app.core.model.GridTab;
import com.ylight.app.core.model.GridTabList;
import com.ylight.app.core.model.ItemWrapper;
import com.ylight.app.core.model.LockupItem;
import com.ylight.app.core.model.Section;
import com.ylight.app.core.model.SectionTab;
import com.ylight.app.core.model.Thumbnail;
import com.ylight.app.core.model.TileItem;
import com.ylight.app.core.model.VideoItem;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * High-level YouTube Music operations: search, playback URL resolution,
 * radio queue. Pure Java over {@link InnerTube} + org.json.
 */
public final class YtMusic {

    private static final String TAG = "YtMusic";

    /** Safety cap for complete-list continuation loops (cycle guard handles repeats). */
    private static final int MAX_CONTINUATION_PAGES = 200;

    public static final int QUALITY_HIGH = com.ylight.app.core.UserSettings.QUALITY_HIGH;
    public static final int QUALITY_MEDIUM = com.ylight.app.core.UserSettings.QUALITY_MEDIUM;
    public static final int QUALITY_LOW = com.ylight.app.core.UserSettings.QUALITY_LOW;

    public static final int DOWNLOAD_M4A = com.ylight.app.core.UserSettings.DOWNLOAD_M4A;
    public static final int DOWNLOAD_MKA = com.ylight.app.core.UserSettings.DOWNLOAD_MKA;

    private static final ThreadLocal<Integer> QUALITY_OVERRIDE =
            new ThreadLocal<Integer>();

    public static int audioQuality() {
        Integer override = QUALITY_OVERRIDE.get();
        int quality = override != null ? override
                : com.ylight.app.core.UserSettingsStore.get().audioQuality();
        return quality == QUALITY_MEDIUM || quality == QUALITY_LOW
                ? quality : QUALITY_HIGH;
    }

    /**
     * Resolves a stream at an explicit quality tier, regardless of the current
     * network settings. Used by cache jobs so their stored quality is stable.
     */
    public static StreamInfo resolveAudio(String videoId, int quality)
            throws IOException {
        QUALITY_OVERRIDE.set(quality);
        try {
            return resolveAudio(videoId);
        } finally {
            QUALITY_OVERRIDE.remove();
        }
    }

    public static int downloadFormat() {
        return com.ylight.app.core.UserSettingsStore.get().downloadFormat()
                == DOWNLOAD_MKA ? DOWNLOAD_MKA : DOWNLOAD_M4A;
    }

    /** Audio MIME prefix for the configured download/cache container. */
    static String preferredDownloadMimePrefix() {
        return downloadFormat() == DOWNLOAD_MKA ? "audio/webm" : "audio/mp4";
    }

    private static long qualityBitrateCap() {
        switch (audioQuality()) {
            case QUALITY_MEDIUM:
                return 150_000L;
            case QUALITY_LOW:
                return 70_000L;
            default:
                return Long.MAX_VALUE;
        }
    }

    private YtMusic() {
    }

    // ---------------------------------------------------------------- search

    /** Search result: video rows plus channel, album and playlist cards. */
    public static final class SearchResult {
        public final List<Track> tracks;
        public final List<MixCard> channels;
        public final List<MixCard> albums;
        public final List<MixCard> playlists;
        /** The top result card (musicCardShelfRenderer), when the search has one. */
        public final MixCard topResult;
        /** A corrected query YouTube Music suggests (did-you-mean / showing-for). */
        public final String spelling;
        /** True when the results came from the native YTM (WEB_REMIX) surface. */
        public final boolean fromMusic;

        SearchResult(List<Track> tracks, List<MixCard> channels,
                     List<MixCard> albums, List<MixCard> playlists) {
            this(tracks, channels, albums, playlists, true);
        }

        SearchResult(List<Track> tracks, List<MixCard> channels,
                     List<MixCard> albums, List<MixCard> playlists,
                     boolean fromMusic) {
            this(tracks, channels, albums, playlists, null, null, fromMusic);
        }

        SearchResult(List<Track> tracks, List<MixCard> channels,
                     List<MixCard> albums, List<MixCard> playlists,
                     MixCard topResult, String spelling, boolean fromMusic) {
            this.tracks = tracks;
            this.channels = channels;
            this.albums = albums;
            this.playlists = playlists;
            this.topResult = topResult;
            this.spelling = spelling;
            this.fromMusic = fromMusic;
        }
    }

    /**
     * The All-tab MUSIC response carries no durations for list items
     * (verified on the wire: no fixedColumns/lengthText/lengthSeconds
     * anywhere in it). The Songs-filtered MUSIC search returns them
     * as the trailing run of the second flex column
     * ("Artist • Album • 4:23"), which the existing parser already
     * extracts. Fill missing durations by videoId from that response.
     * Best-effort: any failure leaves the All-tab results untouched.
     */
    private static void enrichSongDurations(String query, List<Track> tracks) {
        boolean anyMissing = false;
        for (Track t : tracks) {
            if (t.durationText == null || t.durationText.isEmpty()) {
                anyMissing = true;
                break;
            }
        }
        if (!anyMissing) {
            return;
        }
        try {
            JSONObject body = new JSONObject();
            body.put("query", query);
            body.put("params", "EgWKAQIIAw==");
            body.put("suggestStats", new JSONObject());
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "search", body);
            List<Track> songs = parseSearchShelves(response);
            java.util.Map<String, String> byId = new java.util.HashMap<>();
            for (Track s : songs) {
                if (s.videoId != null && s.durationText != null
                        && !s.durationText.isEmpty()) {
                    byId.put(s.videoId, s.durationText);
                }
            }
            int filled = 0;
            for (int i = 0; i < tracks.size(); i++) {
                Track t = tracks.get(i);
                if ((t.durationText == null || t.durationText.isEmpty())
                        && t.videoId != null) {
                    String d = byId.get(t.videoId);
                    if (d != null) {
                        tracks.set(i, new Track(t.videoId, t.title, t.author,
                                d, t.thumbnailUrl));
                        filled++;
                    }
                }
            }
            YLog.i(TAG, "duration enrichment from songs search: filled "
                    + filled + "/" + tracks.size());
        } catch (Exception e) {
            YLog.w(TAG, "duration enrichment failed: " + e);
        }
    }

    /** General YTM search; shelf order already groups Songs/Videos/Albums/Artists. */
    public static List<Track> search(String query) throws IOException {
        return searchResult(query).tracks;
    }

    /** YTM search filters (the search page's tab params). */
    public static final class SearchFilter {
        public static final String SONGS = "EgWKAQIIAWoQEAMQBBAJEAoQBRAREBAQFQ%3D%3D";
        public static final String VIDEOS = "EgWKAQIQAWoQEAMQBBAJEAoQBRAREBAQFQ%3D%3D";
        public static final String ALBUMS = "EgWKAQIYAWoQEAMQBBAJEAoQBRAREBAQFQ%3D%3D";
        public static final String ARTISTS = "EgWKAQIgAWoQEAMQBBAJEAoQBRAREBAQFQ%3D%3D";
        public static final String PLAYLISTS = "EgeKAQQoADgBahIQAxAEEAkQDhAKEAUQERAQEBU%3D";

        private SearchFilter() {
        }
    }

    /**
     * A filtered YTM search (one of {@link SearchFilter}'s params): the page's
     * song/video rows as tracks. Empty when YTM is geo-blocked or has no rows.
     */
    public static List<Track> searchFiltered(String query, String params) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("query", query);
            if (params != null && !params.isEmpty()) {
                body.put("params", params);
            }
            body.put("suggestStats", new JSONObject());
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "search", body);
            return parseSearchShelves(response);
        } catch (JSONException e) {
            throw new IOException("Search parse failed", e);
        }
    }

    /**
     * A filtered YTM search that lists collection cards (Artists, Albums,
     * Playlists): the rows carry browse endpoints, not playable ids.
     */
    public static List<MixCard> searchFilteredCards(String query, String params)
            throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("query", query);
            if (params != null && !params.isEmpty()) {
                body.put("params", params);
            }
            body.put("suggestStats", new JSONObject());
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "search", body);
            List<MixCard> cards = new ArrayList<MixCard>();
            collectSearchCards(response, cards, new java.util.HashSet<String>(), 0);
            return cards;
        } catch (JSONException e) {
            throw new IOException("Search parse failed", e);
        }
    }

    public static SearchResult searchResult(String query) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("query", query);
            body.put("suggestStats", new JSONObject()); // harmless, matches web client
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "search", body);
            List<Track> tracks = parseSearchShelves(response);
            if (!tracks.isEmpty()) {
                enrichSongDurations(query, tracks);
                List<MixCard> cards = new ArrayList<MixCard>();
                collectSearchCards(response, cards,
                        new java.util.HashSet<String>(), 0);
                List<MixCard> channels = new ArrayList<MixCard>();
                List<MixCard> albums = new ArrayList<MixCard>();
                List<MixCard> playlists = new ArrayList<MixCard>();
                for (MixCard card : cards) {
                    if (card.browseId.startsWith("UC")) {
                        channels.add(card);
                    } else if (card.browseId.startsWith("MPRE")) {
                        albums.add(card);
                    } else if (card.browseId.startsWith("VL")) {
                        playlists.add(card);
                    }
                }
                MixCard topResult = parseTopResult(response);
                String spelling = parseSpelling(response);
                YLog.i(TAG, "search '" + query + "' -> " + tracks.size()
                        + " tracks, " + channels.size() + " channels, "
                        + albums.size() + " albums, "
                        + playlists.size() + " playlists"
                        + (topResult != null ? ", top=" + topResult.title : ""));
                return new SearchResult(tracks, channels, albums, playlists,
                        topResult, spelling, true);
            }
            // YTM is unavailable in some countries (messageRenderer instead
            // of results). Regular YouTube search still works there.
            YLog.w(TAG, "music search empty, falling back to TV search");
            TvSearchResult tv = tvSearchResult(query);
            YLog.i(TAG, "search '" + query + "' -> " + tv.tracks.size()
                    + " tracks, " + tv.channels.size() + " channels, "
                    + tv.playlists.size() + " playlists");
            return new SearchResult(tv.tracks, tv.channels,
                    new ArrayList<MixCard>(), tv.playlists, false);
        } catch (JSONException e) {
            throw new IOException("Search parse failed", e);
        }
    }

    /**
     * The top result card (musicCardShelfRenderer) of an unfiltered search:
     * its title names where it goes (a song plays, anything else opens).
     */
    static MixCard parseTopResult(JSONObject response) {
        JSONObject shelf = findObjectByKey(response, "musicCardShelfRenderer", 0);
        return shelf != null ? parseCardShelf(shelf) : null;
    }

    /**
     * A corrected query YouTube Music suggests, from showingResultsForRenderer
     * or didYouMeanRenderer (whichever the search carried).
     */
    static String parseSpelling(JSONObject response) {
        JSONObject showing = findObjectByKey(response, "showingResultsForRenderer", 0);
        if (showing != null) {
            String corrected = textOf(showing.optJSONObject("correctedQuery"));
            if (corrected != null && !corrected.isEmpty()) {
                return corrected;
            }
        }
        JSONObject didYouMean = findObjectByKey(response, "didYouMeanRenderer", 0);
        if (didYouMean != null) {
            String corrected = textOf(didYouMean.optJSONObject("correctedQuery"));
            if (corrected != null && !corrected.isEmpty()) {
                return corrected;
            }
        }
        return null;
    }

    private static void collectSearchCards(JSONObject node, List<MixCard> cards,
                                           java.util.Set<String> seen, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject twoRow = node.optJSONObject("musicTwoRowItemRenderer");
        if (twoRow != null) {
            MixCard card = parseMixCard(twoRow);
            if (card != null && seen.add(card.browseId)) {
                cards.add(card);
            }
        }
        JSONObject shelf = node.optJSONObject("musicCardShelfRenderer");
        if (shelf != null) {
            MixCard card = parseCardShelf(shelf);
            if (card != null && seen.add(card.browseId)) {
                cards.add(card);
            }
        }
        JSONObject responsiveItem = node.optJSONObject("musicResponsiveListItemRenderer");
        if (responsiveItem != null) {
            MixCard card = parseResponsiveCard(responsiveItem);
            if (card != null && seen.add(card.browseId)) {
                cards.add(card);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectSearchCards((JSONObject) child, cards, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectSearchCards(array.optJSONObject(i), cards, seen, depth + 1);
                }
            }
        }
    }

    /**
     * Album/artist/playlist rows in YTM search are responsive list items whose
     * own navigationEndpoint carries the browse id (e.g. MPRE...). Songs and
     * videos have no browse endpoint here and are returned as tracks instead.
     */
    private static MixCard parseResponsiveCard(JSONObject item) {
        JSONObject nav = item.optJSONObject("navigationEndpoint");
        JSONObject browse = nav != null ? nav.optJSONObject("browseEndpoint") : null;
        if (browse == null) {
            return null;
        }
        String browseId = browse.optString("browseId", null);
        if (browseId == null || browseId.isEmpty()
                || !(browseId.startsWith("UC") || browseId.startsWith("MPRE")
                || browseId.startsWith("VL"))) {
            return null;
        }
        String title = null;
        String subtitle = null;
        JSONArray columns = item.optJSONArray("flexColumns");
        if (columns != null) {
            for (int c = 0; c < columns.length(); c++) {
                JSONObject column = columns.optJSONObject(c);
                JSONObject renderer = column != null
                        ? column.optJSONObject("musicResponsiveListItemFlexColumnRenderer")
                        : null;
                if (renderer == null) {
                    continue;
                }
                String text = textOf(renderer.optJSONObject("text"));
                if (title == null) {
                    title = text;
                } else if (subtitle == null) {
                    subtitle = text;
                }
            }
        }
        String thumb = null;
        JSONObject thumbRenderer = item.optJSONObject("thumbnail");
        JSONObject musicThumb = thumbRenderer != null
                ? thumbRenderer.optJSONObject("musicThumbnailRenderer") : null;
        if (musicThumb != null) {
            thumb = largestThumb(musicThumb.optJSONObject("thumbnail"));
        }
        String duration = trailingDuration(subtitle);
        if (duration != null) {
            subtitle = subtitle.trim()
                    .substring(0, subtitle.trim().length() - duration.length())
                    .replaceAll("[\\s•·]+$", "");
        } else {
            duration = badgeDuration(item.optJSONObject("thumbnail"));
        }
        return new MixCard(title != null ? title : browseId, subtitle, thumb,
                browseId, browse.optString("params", null), duration);
    }

    private static MixCard parseCardShelf(JSONObject shelf) {
        String browseId = browseIdFromText(shelf.optJSONObject("title"));
        if (browseId == null) {
            browseId = browseIdFromText(shelf.optJSONObject("subtitle"));
        }
        if (browseId == null) {
            return null;
        }
        String title = textOf(shelf.optJSONObject("title"));
        String subtitle = textOf(shelf.optJSONObject("subtitle"));
        String thumb = null;
        JSONObject thumbnail = shelf.optJSONObject("thumbnail");
        JSONObject musicThumb = thumbnail != null
                ? thumbnail.optJSONObject("musicThumbnailRenderer") : null;
        if (musicThumb != null) {
            thumb = largestThumb(musicThumb.optJSONObject("thumbnail"));
        }
        String duration = trailingDuration(subtitle);
        if (duration != null) {
            subtitle = subtitle.trim()
                    .substring(0, subtitle.trim().length() - duration.length())
                    .replaceAll("[\\s•·]+$", "");
        }
        return new MixCard(title != null ? title : browseId, subtitle, thumb,
                browseId, null, duration);
    }

    private static String browseIdFromText(JSONObject text) {
        JSONArray runs = text != null ? text.optJSONArray("runs") : null;
        if (runs == null) {
            return null;
        }
        for (int i = 0; i < runs.length(); i++) {
            JSONObject run = runs.optJSONObject(i);
            JSONObject navigation = run != null
                    ? run.optJSONObject("navigationEndpoint") : null;
            JSONObject browse = navigation != null
                    ? navigation.optJSONObject("browseEndpoint") : null;
            if (browse != null) {
                String browseId = browse.optString("browseId", null);
                if (browseId != null && !browseId.isEmpty()) {
                    return browseId;
                }
            }
        }
        return null;
    }

    static List<Track> parseSearchShelves(JSONObject response) {
        List<Track> tracks = new ArrayList<Track>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        try {
            JSONArray sections = response
                    .getJSONObject("contents")
                    .getJSONObject("tabbedSearchResultsRenderer")
                    .getJSONArray("tabs")
                    .getJSONObject(0)
                    .getJSONObject("tabRenderer")
                    .getJSONObject("content")
                    .getJSONObject("sectionListRenderer")
                    .getJSONArray("contents");
            YLog.i(TAG, "search sections: " + sections.length());
            for (int s = 0; s < sections.length(); s++) {
                collectTracks(sections.optJSONObject(s), tracks, seen, 0);
            }
        } catch (JSONException e) {
            YLog.w(TAG, "search shelves parse: " + e);
        }
        return tracks;
    }

    /**
     * YTM search nests results as sectionList > itemSectionRenderer > musicShelfRenderer
     * (and a musicCardShelfRenderer for the top result). Walk that tree.
     */
    private static void collectTracks(JSONObject node, List<Track> tracks,
                                      java.util.Set<String> seen, int depth) {
        if (node == null || depth > 4) {
            return;
        }
        JSONObject shelf = node.optJSONObject("musicShelfRenderer");
        if (shelf != null) {
            addItems(shelf.optJSONArray("contents"), tracks, seen);
            return;
        }
        JSONObject card = node.optJSONObject("musicCardShelfRenderer");
        if (card != null) {
            addItems(card.optJSONArray("contents"), tracks, seen);
            return;
        }
        // Newer flattened layout: itemSectionRenderer.contents[*] holds the
        // musicResponsiveListItemRenderer directly (no musicShelfRenderer).
        JSONObject direct = node.optJSONObject("musicResponsiveListItemRenderer");
        if (direct != null) {
            Track track = parseResponsiveListItem(direct);
            if (track != null && seen.add(track.videoId)) {
                tracks.add(track);
            }
            return;
        }
        JSONObject section = node.optJSONObject("itemSectionRenderer");
        if (section != null) {
            JSONArray contents = section.optJSONArray("contents");
            if (contents != null) {
                for (int i = 0; i < contents.length(); i++) {
                    collectTracks(contents.optJSONObject(i), tracks, seen, depth + 1);
                }
            }
        }
    }

    private static void addItems(JSONArray items, List<Track> tracks,
                                 java.util.Set<String> seen) {
        if (items == null) {
            return;
        }
        for (int i = 0; i < items.length(); i++) {
            // Entries arrive wrapped: {"musicResponsiveListItemRenderer": {...}}
            JSONObject renderer = items.optJSONObject(i);
            if (renderer == null) {
                continue;
            }
            JSONObject inner = renderer.optJSONObject("musicResponsiveListItemRenderer");
            if (inner == null) {
                continue;
            }
            Track track = parseResponsiveListItem(inner);
            if (track != null && seen.add(track.videoId)) {
                tracks.add(track);
            }
        }
    }

    /**
     * Regular YouTube search over the TV surface. Used as a fallback when the
     * YouTube Music web client answers with the geo "not available" message.
     */
    public static List<Track> tvSearch(String query) throws IOException {
        return tvSearchResult(query).tracks;
    }

    /** TV search: videos plus channel and playlist cards (TV has no albums). */
    public static final class TvSearchResult {
        public final List<Track> tracks = new ArrayList<Track>();
        public final List<MixCard> channels = new ArrayList<MixCard>();
        public final List<MixCard> playlists = new ArrayList<MixCard>();
    }

    public static TvSearchResult tvSearchResult(String query) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("query", query);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.TVHTML5, "search", body);
            return parseTvSearchFull(response);
        } catch (JSONException e) {
            throw new IOException("TV search parse failed", e);
        }
    }

    static List<Track> parseTvSearch(JSONObject response) {
        return parseTvSearchFull(response).tracks;
    }

    static TvSearchResult parseTvSearchFull(JSONObject response) {
        TvSearchResult result = new TvSearchResult();
        JSONObject contents = response.optJSONObject("contents");
        JSONObject sectionList = contents != null
                ? contents.optJSONObject("sectionListRenderer") : null;
        if (sectionList == null) {
            return result;
        }
        try {
            JSONObject inner = new JSONObject();
            inner.put("sectionListRenderer", sectionList);
            JSONObject tvSurface = new JSONObject();
            tvSurface.put("content", inner);
            JSONObject container = new JSONObject();
            container.put("tvSurfaceContentRenderer", tvSurface);
            JSONObject wrapper = new JSONObject();
            wrapper.put("content", container);

            SectionTab tab = PathBinder.bind(wrapper, SectionTab.class);
            if (tab != null && tab.getSections() != null) {
                SubscriptionFeed feed = new SubscriptionFeed();
                java.util.Set<String> seen = new java.util.HashSet<String>();
                for (Section section : tab.getSections()) {
                    parseSection(section, feed, seen, result);
                }
                result.tracks.addAll(feed.videos);
            }
        } catch (JSONException e) {
            YLog.w(TAG, "tv search parse: " + e);
        }
        YLog.i(TAG, "tv search -> " + result.tracks.size() + " videos, "
                + result.channels.size() + " channels, "
                + result.playlists.size() + " playlists");
        return result;
    }

    private static Track parseResponsiveListItem(JSONObject item) {
        try {
            // Album/artist/playlist rows carry a browse endpoint at the item
            // level and are collection cards (see parseResponsiveCard), never
            // tracks — even if some nested field mentions a video. Song rows
            // carry watch endpoints or none at the item level.
            JSONObject nav = item.optJSONObject("navigationEndpoint");
            if (nav != null && nav.optJSONObject("browseEndpoint") != null) {
                return null;
            }
            String title = null;
            String author = null;
            String duration = null;
            String videoId = null;

            JSONArray columns = item.optJSONArray("flexColumns");
            if (columns != null) {
                for (int c = 0; c < columns.length(); c++) {
                    JSONObject column = columns.getJSONObject(c)
                            .optJSONObject("musicResponsiveListItemFlexColumnRenderer");
                    if (column == null || !column.has("text")) {
                        continue;
                    }
                    JSONObject textObject = column.getJSONObject("text");
                    String text = joinRuns(textObject);
                    if (title == null) {
                        title = text;
                        // Search results carry the watchEndpoint inside the title runs.
                        videoId = watchIdFromRuns(textObject);
                    } else if (text != null) {
                        String parsedDuration = extractDuration(text);
                        if (parsedDuration != null && duration == null) {
                            duration = parsedDuration;
                        }
                        if (author == null) {
                            String candidate = parsedDuration != null
                                    ? text.replace(parsedDuration, "").trim()
                                            .replaceAll("^[\\s•·]+|[\\s•·]+$", "")
                                    : text;
                            if (!candidate.isEmpty() && !isMetaText(candidate)) {
                                author = candidate;
                            }
                        }
                    }
                }
            }

            if (duration == null) {
                JSONArray fixed = item.optJSONArray("fixedColumns");
                if (fixed != null) {
                    for (int c = 0; c < fixed.length(); c++) {
                        JSONObject column = fixed.optJSONObject(c) != null
                                ? fixed.optJSONObject(c)
                                .optJSONObject("musicResponsiveListItemFixedColumnRenderer") : null;
                        if (column == null || !column.has("text")) {
                            continue;
                        }
                        String text = joinRuns(column.getJSONObject("text"));
                        String parsed = extractDuration(text);
                        if (parsed != null) {
                            duration = parsed;
                            break;
                        }
                    }
                }
            }
            if (duration == null) {
                duration = badgeDuration(item.optJSONObject("thumbnail"));
            }
            if (videoId == null && item.optJSONObject("navigationEndpoint") != null) {
                JSONObject watch = item.getJSONObject("navigationEndpoint")
                        .optJSONObject("watchEndpoint");
                if (watch != null) {
                    videoId = watch.optString("videoId", null);
                }
            }
            if (videoId == null && item.optJSONObject("playlistItemData") != null) {
                videoId = item.getJSONObject("playlistItemData").optString("videoId", null);
            }
            if (videoId == null && item.optJSONObject("overlay") != null) {
                videoId = watchIdFromOverlay(item.getJSONObject("overlay"));
            }
            if (videoId == null || videoId.isEmpty()) {
                return null;
            }

            String thumbnail = null;
            JSONObject thumb = item.optJSONObject("thumbnail");
            JSONObject inner = thumb != null
                    ? thumb.optJSONObject("musicThumbnailRenderer") : null;
            if (inner != null) {
                thumbnail = largestThumb(inner.optJSONObject("thumbnail"));
            }
            return new Track(videoId, title, author, duration, thumbnail);
        } catch (JSONException e) {
            return null;
        }
    }

    /** simpleText or concatenated runs of a YTM text object. */
    private static String textOf(JSONObject textObject) {
        if (textObject == null) {
            return null;
        }
        String simple = textObject.optString("simpleText", null);
        if (simple != null && !simple.isEmpty()) {
            return simple;
        }
        return joinRuns(textObject);
    }

    /** Concatenates all text runs of a YTM text object ("Song" + " • " + "4:03"). */
    private static String joinRuns(JSONObject textObject) {
        JSONArray runs = textObject.optJSONArray("runs");
        if (runs == null || runs.length() == 0) {
            return textObject.optString("simpleText", null);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < runs.length(); i++) {
            sb.append(runs.optJSONObject(i).optString("text", ""));
        }
        return sb.toString();
    }

    /** First watchEndpoint videoId among the text runs (search results). */
    private static String watchIdFromRuns(JSONObject textObject) {
        JSONArray runs = textObject.optJSONArray("runs");
        if (runs == null) {
            return null;
        }
        for (int i = 0; i < runs.length(); i++) {
            JSONObject nav = runs.optJSONObject(i).optJSONObject("navigationEndpoint");
            if (nav == null) {
                continue;
            }
            JSONObject watch = nav.optJSONObject("watchEndpoint");
            if (watch != null) {
                String id = watch.optString("videoId", null);
                if (id != null && !id.isEmpty()) {
                    return id;
                }
            }
        }
        return null;
    }

    /** playNavigationEndpoint inside the thumbnail overlay play button. */
    private static String watchIdFromOverlay(JSONObject overlay) {
        JSONObject item = overlay.optJSONObject("musicItemThumbnailOverlayRenderer");
        if (item == null) {
            return null;
        }
        JSONObject content = item.optJSONObject("content");
        JSONObject play = content != null
                ? content.optJSONObject("musicPlayButtonRenderer") : null;
        if (play == null) {
            return null;
        }
        JSONObject nav = play.optJSONObject("playNavigationEndpoint");
        JSONObject watch = nav != null ? nav.optJSONObject("watchEndpoint") : null;
        return watch != null ? watch.optString("videoId", null) : null;
    }

    private static final java.util.regex.Pattern TRAILING_DURATION =
            java.util.regex.Pattern.compile("(\\d{1,2}:\\d{2}(?::\\d{2})?)\\s*$");

    /** Duration token at the very end of a card subtitle ("… • 64M views • 3:20"). */
    private static String trailingDuration(String text) {
        if (text == null) {
            return null;
        }
        java.util.regex.Matcher m = TRAILING_DURATION.matcher(text.trim());
        return m.find() ? m.group(1) : null;
    }

    /** Duration shown as a thumbnail badge anywhere under the given subtree. */
    private static String badgeDuration(JSONObject node) {
        return badgeDuration(node, 0);
    }

    private static String badgeDuration(JSONObject node, int depth) {
        if (node == null || depth > 8) {
            return null;
        }
        JSONObject badge = node.optJSONObject("thumbnailBadgeViewModel");
        if (badge != null) {
            String text = badge.optString("text", null);
            if (text != null && text.trim().matches("\\d{1,2}:\\d{2}(:\\d{2})?")) {
                return text.trim();
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                String found = badgeDuration((JSONObject) child, depth + 1);
                if (found != null) {
                    return found;
                }
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    String found = badgeDuration(array.optJSONObject(i), depth + 1);
                    if (found != null) {
                        return found;
                    }
                }
            }
        }
        return null;
    }

    private static String extractDuration(String text) {
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("(\\d{1,2}(?::\\d{2}){1,2})").matcher(text);
        return m.find() ? m.group(1) : null;
    }

    private static boolean isMetaText(String text) {
        String t = text.trim();
        if (t.isEmpty()) {
            return true;
        }
        if (t.equals("Song") || t.equals("Video") || t.equals("Album") || t.equals("Artist")
                || t.equals("Playlist") || t.equals("Single") || t.equals("EP")) {
            return true;
        }
        return t.matches(".*(plays|views).*");
    }

    private static String keysOf(JSONObject object) {
        StringBuilder sb = new StringBuilder();
        java.util.Iterator<String> it = object.keys();
        while (it.hasNext()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(it.next());
        }
        return sb.toString();
    }

    private static String firstRun(JSONObject textObject) {
        JSONArray runs = textObject.optJSONArray("runs");
        if (runs != null && runs.length() > 0) {
            return runs.optJSONObject(0).optString("text", null);
        }
        return null;
    }

    private static String largestThumb(JSONObject thumbnail) {
        if (thumbnail == null) {
            return null;
        }
        JSONArray variants = thumbnail.optJSONArray("thumbnails");
        if (variants == null || variants.length() == 0) {
            return null;
        }
        return variants.optJSONObject(variants.length() - 1).optString("url", null);
    }

    // ---------------------------------------------------------------- player

    /**
     * Resolves a playable audio source: a direct googlevideo URL when the
     * client still returns one, otherwise a SABR (UMP) session buffered to a
     * local file. Walks the client fallback order.
     */
    public static StreamInfo resolveAudio(String videoId)
            throws IOException {
        return resolveAudio(videoId, null);
    }

    /**
     * @param reloadToken from a SABR ReloadPlayerResponse; the next player
     *                    request carries it in
     *                    playbackContext.reloadPlaybackContext, and the server
     *                    answers with a fresh session for the same position.
     */
    public static StreamInfo resolveAudio(String videoId, String reloadToken)
            throws IOException {
        // Playback and write-through cache follow the "Download format"
        // setting: M4A/AAC for DOWNLOAD_M4A, Opus/WebM for DOWNLOAD_MKA.
        boolean wantMka = downloadFormat() == DOWNLOAD_MKA;
        if (com.ylight.app.pot.PoTokenStore.isEnabled()) {
            // Playback uses the same attested TV session as downloads; the
            // legacy ladder below stays as a fallback.
            try {
                return resolveTvAudio(videoId, wantMka, !wantMka, reloadToken, true);
            } catch (IOException e) {
                YLog.w(TAG, "TV playback path failed for " + videoId + ": " + e);
            }
        }
        IOException last = null;
        for (InnerTubeClients.Client client : InnerTubeClients.PLAYBACK_ORDER) {
            try {
                JSONObject response = playerResponse(videoId, client);

                StreamInfo direct = directAudioPreferred(response, videoId, client, wantMka);
                if (direct != null) {
                    YLog.i(TAG, "Resolved " + videoId + " via " + client.key
                            + " (direct) itag " + direct.itag);
                    return direct;
                }

                StreamInfo sabr = sabrAudioForFormat(response, videoId, client, wantMka);
                if (sabr != null) {
                    YLog.i(TAG, "Resolved " + videoId + " via " + client.key
                            + " (sabr) itag " + sabr.itag + " -> " + sabr.localPath);
                    return sabr;
                }
                throw new IOException(client.key + " has neither direct URL nor SABR");
            } catch (IOException | JSONException e) {
                YLog.w(TAG, client.key + " failed for " + videoId + ": " + e);
                last = e instanceof IOException ? (IOException) e
                        : new IOException("parse", e);
            }
        }
        throw last != null ? last : new IOException("No playable stream for " + videoId);
    }

    /**
     * Direct audio in the container selected by the download format setting;
     * falls back to the best available stream when that container is absent.
     */
    private static StreamInfo directAudioPreferred(JSONObject response, String videoId,
                                                    InnerTubeClients.Client client,
                                                    boolean wantMka) throws JSONException {
        StreamInfo preferred = directAudioForContainer(response, videoId, client,
                preferredDownloadMimePrefix(), true);
        if (preferred != null) {
            return preferred;
        }
        return directAudio(response, videoId, client, !wantMka);
    }

    /**
     * SABR audio in the container selected by the download format setting;
     * falls back to the generic pick when the preferred container is absent.
     */
    private static StreamInfo sabrAudioForFormat(JSONObject response, String videoId,
                                                 InnerTubeClients.Client client,
                                                 boolean wantMka)
            throws IOException, JSONException {
        String visitor = visitorDataOf(response);
        byte[] streamingPot = visitor != null
                ? com.ylight.app.pot.PoTokenStore.tokenFor(visitor) : null;
        StreamInfo preferred = sabrAudio(response, videoId, client,
                wantMka, !wantMka, streamingPot, null, true);
        if (preferred != null) {
            return preferred;
        }
        return sabrAudio(response, videoId, client, false, false,
                streamingPot, null, true);
    }

    private static StreamInfo resolveTvAudio(String videoId, boolean webmOnly, boolean mp4Only)
            throws IOException {
        return resolveTvAudio(videoId, webmOnly, mp4Only, null, false);
    }

    private static StreamInfo resolveTvAudio(String videoId, boolean webmOnly, boolean mp4Only,
                                             String reloadToken)
            throws IOException {
        return resolveTvAudio(videoId, webmOnly, mp4Only, reloadToken, false);
    }

    private static StreamInfo resolveTvAudio(String videoId, boolean webmOnly, boolean mp4Only,
                                             String reloadToken, boolean applyQuality)
            throws IOException {
        byte[] tvPot = com.ylight.app.pot.PoTokenStore.tvSessionToken();
        if (tvPot == null || com.ylight.app.pot.PoTokenStore.tvVisitorData() == null
                || com.ylight.app.pot.PoTokenStore.livingRoomPoTokenId() == null) {
            throw new IOException("TV playback session is incomplete");
        }
        try {
            TvPlayerExtras.Build player = TvPlayerExtras.get().load();
            browsePreamble(videoId);
            player.fetchTclJs();
            JSONObject response = playerResponseTv(videoId, base64Url(tvPot),
                    player.signatureTimestamp, reloadToken);
            player.fetchWebJs();
            player.fetchWebJs();
            webPlayerStep(videoId);
            StreamInfo sabr = sabrAudio(response, videoId, InnerTubeClients.TVHTML5,
                    webmOnly, mp4Only, tvPot, player, applyQuality);
            if (sabr == null) {
                throw new IOException("TV player did not provide a SABR audio stream");
            }
            YLog.i(TAG, "Resolved " + videoId + " via TVHTML5 (sabr) itag " + sabr.itag);
            return sabr;
        } catch (JSONException e) {
            throw new IOException("Cannot parse TV playback response", e);
        }
    }

    /**
     * TV player request in SmartTube's QueryBuilder shape: the attested
     * living-room session (visitor + tvAppInfo + PoToken) travels with it.
     */
    private static JSONObject playerResponseTv(String videoId, String poTokenBase64Url,
                                               int signatureTimestamp)
            throws IOException, JSONException {
        return playerResponseTv(videoId, poTokenBase64Url, signatureTimestamp, null);
    }

    private static JSONObject playerResponseTv(String videoId, String poTokenBase64Url,
                                               int signatureTimestamp, String reloadToken)
            throws IOException, JSONException {
        JSONObject client = new JSONObject();
        client.put("clientName", InnerTubeClients.TVHTML5.clientName);
        client.put("clientVersion", InnerTubeClients.TVHTML5.clientVersion);
        client.put("clientScreen", "WATCH");
        client.put("userAgent", InnerTubeClients.TVHTML5.userAgent);
        // SmartTube's TV chunk: Cobalt browser identity parsed from the UA.
        client.put("browserName", "Cobalt");
        client.put("browserVersion", "22.lts.3.306369-gold");
        String livingRoom = com.ylight.app.pot.PoTokenStore.livingRoomPoTokenId();
        if (livingRoom != null) {
            client.put("tvAppInfo", new JSONObject().put("livingRoomPoTokenId", livingRoom));
        }
        // The reference TV request carries neither webp flag, and uses the
        // device locale (ru-RU / RU / 180 on the box).
        client.put("acceptLanguage", "ru-RU");
        client.put("acceptRegion", "RU");
        client.put("utcOffsetMinutes", "180");
        String tvVisitor = com.ylight.app.pot.PoTokenStore.tvVisitorData();
        if (tvVisitor != null) {
            client.put("visitorData", tvVisitor);
        }
        JSONObject body = new JSONObject();
        body.put("context", new JSONObject()
                .put("client", client)
                .put("user", new JSONObject()
                        .put("enableSafetyMode", false)
                        .put("lockedSafetyMode", false)));
        // SmartTube's TV body carries the live player signature timestamp:
        // without it the TV frontend answers "The page needs to be reloaded".
        // Field order matters as well: the reference writes playbackContext
        // before serviceIntegrityDimensions.
        JSONObject playbackContext = new JSONObject()
                .put("contentPlaybackContext", new JSONObject()
                        .put("html5Preference", "HTML5_PREF_WANTS")
                        .put("lactMilliseconds", 60000)
                        .put("isInlinePlaybackNoAd", true)
                        .put("signatureTimestamp", signatureTimestamp))
                .put("devicePlaybackCapabilities", new JSONObject()
                        .put("supportsVp9Encoding", true)
                        .put("supportXhr", false));
        if (reloadToken != null && !reloadToken.isEmpty()) {
            // The server's ReloadPlayerResponse token, exactly where the
            // reference puts it (QueryBuilder in SmartTube).
            playbackContext.put("reloadPlaybackContext", new JSONObject()
                    .put("reloadPlaybackParams", new JSONObject()
                            .put("token", reloadToken)));
        }
        body.put("playbackContext", playbackContext);
        if (poTokenBase64Url != null && !poTokenBase64Url.isEmpty()) {
            body.put("serviceIntegrityDimensions",
                    new JSONObject().put("poToken", poTokenBase64Url));
        }
        body.put("racyCheckOk", true);
        body.put("contentCheckOk", true);
        body.put("videoId", videoId);
        body.put("cpn", randomCpn());
        // The reference serialises with a space after every key's colon;
        // matching it keeps the request byte equal (1642 bytes).
        YLog.d(TAG, "TV player body: " + referenceJson(body));
        JSONObject response = InnerTube.get().callRawJson(InnerTubeClients.TVHTML5, "player",
                referenceJson(body));
        assertPlayable(InnerTubeClients.TVHTML5, response);
        storeTracking(videoId, response);
        YLog.d(TAG, "player " + videoId + " ok via TVHTML5 (attested)");
        return response;
    }

    /**
     * Player request in the exact shape of SmartTube's working TVHTML5_SIMPLY
     * call: no attestation, a playback context and a playback nonce.
     */
    private static JSONObject playerResponseSimply(String videoId)
            throws IOException, JSONException {
        JSONObject client = new JSONObject();
        client.put("clientName", InnerTubeClients.TVHTML5_SIMPLY.clientName);
        client.put("clientVersion", InnerTubeClients.TVHTML5_SIMPLY.clientVersion);
        client.put("clientScreen", "WATCH");
        client.put("userAgent", InnerTubeClients.TVHTML5_SIMPLY.userAgent);
        client.put("browserName", "Cobalt");
        client.put("browserVersion", "22.lts.3.306369-gold");
        client.put("acceptLanguage", "en");
        client.put("acceptRegion", "US");
        client.put("utcOffsetMinutes", "180");
        String visitor = InnerTube.get().currentVisitor();
        if (visitor != null) {
            client.put("visitorData", visitor);
        }
        JSONObject body = new JSONObject();
        body.put("context", new JSONObject()
                .put("client", client)
                .put("user", new JSONObject()
                        .put("enableSafetyMode", false)
                        .put("lockedSafetyMode", false)));
        body.put("playbackContext", new JSONObject()
                .put("contentPlaybackContext", new JSONObject()
                        .put("html5Preference", "HTML5_PREF_WANTS")
                        .put("lactMilliseconds", 60000)
                        .put("isInlinePlaybackNoAd", true)
                        .put("signatureTimestamp", SIGNATURE_TIMESTAMP))
                .put("devicePlaybackCapabilities", new JSONObject()
                        .put("supportsVp9Encoding", true)
                        .put("supportXhr", false)));
        body.put("racyCheckOk", true);
        body.put("contentCheckOk", true);
        body.put("videoId", videoId);
        body.put("cpn", randomCpn());
        JSONObject response = InnerTube.get().callRaw(
                InnerTubeClients.TVHTML5_SIMPLY, "player", body);
        assertPlayable(InnerTubeClients.TVHTML5_SIMPLY, response);
        storeTracking(videoId, response);
        YLog.d(TAG, "player " + videoId + " ok via TVHTML5_SIMPLY");
        return response;
    }

    /** Debug-only: forces one SABR client (set from the test activity). */
    public static volatile String SABR_CLIENT_OVERRIDE;

    /** Player JS signature timestamp SmartTube sends; refresh when stale. */
    private static final int SIGNATURE_TIMESTAMP = 20789;

    /** Content playback nonce, a 16-char id SmartTube sends per playback. */
    /** Debug: a fixed cpn (the reference's), for comparisons. */
    public static volatile String CPN_OVERRIDE;

    private static String randomCpn() {
        if (CPN_OVERRIDE != null && !CPN_OVERRIDE.isEmpty()) {
            return CPN_OVERRIDE;
        }
        String alphabet =
                "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_";
        StringBuilder sb = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            sb.append(alphabet.charAt(RANDOM.nextInt(alphabet.length())));
        }
        return sb.toString();
    }

    private static final java.util.Random RANDOM = new java.util.Random();

    private static void assertPlayable(InnerTubeClients.Client client, JSONObject response)
            throws IOException {
        String status = response.optJSONObject("playabilityStatus") != null
                ? response.getJSONObject("playabilityStatus").optString("status") : "";
        if (!"OK".equals(status)) {
            JSONObject playability = response.optJSONObject("playabilityStatus");
            String reason = playability != null
                    ? playability.optString("reason", "") : "";
            throw new IOException(client.key + " status " + status
                    + (reason.isEmpty() ? "" : ": " + reason));
        }
    }


    private static JSONObject playerResponse(String videoId, InnerTubeClients.Client client)
            throws IOException, JSONException {
        return playerResponse(videoId, client, null);
    }

    /**
     * Player request, optionally attesting the session with a PoToken.
     * YouTube attaches the SABR allowance to the attested request, so the
     * token also travels in {@code serviceIntegrityDimensions.poToken}.
     */
    private static JSONObject playerResponse(String videoId, InnerTubeClients.Client client,
                                             String poTokenBase64Url)
            throws IOException, JSONException {
        JSONObject body = new JSONObject();
        body.put("videoId", videoId);
        body.put("contentCheckOk", true);
        body.put("racyCheckOk", true);
        if (poTokenBase64Url != null && !poTokenBase64Url.isEmpty()) {
            body.put("serviceIntegrityDimensions",
                    new JSONObject().put("poToken", poTokenBase64Url));
        }
        JSONObject response = InnerTube.get().call(client, "player", body);
        assertPlayable(client, response);
        storeTracking(videoId, response);
        YLog.d(TAG, "player " + videoId + " ok via " + client.key);
        return response;
    }

    /** Keeps the tracking URLs needed for server-side watch history. */
    private static void storeTracking(String videoId, JSONObject response) {
        JSONObject tracking = response.optJSONObject("playbackTracking");
        if (tracking == null) {
            return;
        }
        String playbackUrl = baseUrlOf(tracking.optJSONObject("videostatsPlaybackUrl"));
        String watchtimeUrl = baseUrlOf(tracking.optJSONObject("videostatsWatchtimeUrl"));
        JSONObject details = response.optJSONObject("videoDetails");
        long length = details != null ? details.optLong("lengthSeconds", 0) : 0;
        PlaybackTracking.store(videoId, playbackUrl, watchtimeUrl, length);
    }

    private static String baseUrlOf(JSONObject entry) {
        if (entry == null) {
            return null;
        }
        String base = entry.optString("baseUrl", null);
        return base != null && !base.isEmpty() ? base : null;
    }

    private static StreamInfo directAudio(JSONObject response, String videoId,
                                          InnerTubeClients.Client client) throws JSONException {
        return directAudio(response, videoId, client, false);
    }

    public static StreamInfo resolveDownload(String videoId) throws IOException {
        return resolveDownload(videoId, false);
    }

    /**
     * Cache downloads prefer a direct googlevideo URL: it has no SABR
     * playback-clock session, so caching can run while music is playing.
     * The container follows the "Download format" setting (M4A vs MKA/Opus),
     * like pinned downloads; SABR remains the fallback for tracks with no
     * direct audio in the requested container.
     */
    public static StreamInfo resolveCacheDownload(String videoId, int quality)
            throws IOException {
        QUALITY_OVERRIDE.set(quality);
        try {
            String container = preferredDownloadMimePrefix();
            // First direct stream in the cache order (ANDROID_VR skipped:
            // its googlevideo URLs 403 with our headers).
            for (InnerTubeClients.Client client : InnerTubeClients.CACHE_DIRECT_ORDER) {
                try {
                    JSONObject response = playerResponse(videoId, client);
                    StreamInfo direct = directAudioForContainer(response, videoId,
                            client, container, true);
                    if (direct != null && direct.url != null
                            && !direct.url.isEmpty()) {
                        YLog.i(TAG, "cache download " + videoId + " via "
                                + direct.viaClient + " (direct, " + container
                                + ") itag " + direct.itag
                                + " bitrate " + direct.bitrate);
                        return direct;
                    }
                } catch (IOException | JSONException ignored) {
                    // Try the next client; SABR is the final fallback.
                }
            }
            YLog.w(TAG, "cache download " + videoId + ": no direct " + container
                    + ", falling back to SABR");
            return resolveDownload(videoId, true);
        } finally {
            QUALITY_OVERRIDE.remove();
        }
    }

    public static StreamInfo resolveDownload(String videoId, boolean applyQuality)
            throws IOException {
        IOException last = null;
        // M4A (ilst tags + cover art read everywhere) is the default; MKA
        // picks Opus/WebM, which WebmRemuxer tags the same way. The first
        // pass is strict about the container (clients that only expose the
        // other one are skipped); the second pass takes the best any client
        // has if the preferred container is unavailable everywhere.
        boolean wantMka = downloadFormat() == DOWNLOAD_MKA;
        if (SABR_CLIENT_OVERRIDE != null) {
            // Debug hook: force one SABR client, bypassing the strategy order.
            for (InnerTubeClients.Client client : InnerTubeClients.PLAYBACK_ORDER) {
                if (client.key.equals(SABR_CLIENT_OVERRIDE)) {
                    JSONObject response = playerResponse(videoId, client);
                    return sabrAudio(response, videoId, client, wantMka);
                }
            }
        }
        YLog.i(TAG, "resolveDownload " + videoId + " format pref: "
                + (wantMka ? "MKA" : "M4A"));
        if (wantMka && com.ylight.app.pot.PoTokenStore.isEnabled()) {
            return resolveTvAudio(videoId, true, false);
        }

        // 1c) The old embedded TV client serves SABR without attestation
        //     while the egress is not flagged.
        if (wantMka) {
            try {
                JSONObject response = playerResponseSimply(videoId);
                StreamInfo sabr = sabrAudio(response, videoId,
                        InnerTubeClients.TVHTML5_SIMPLY, true);
                if (sabr != null) {
                    YLog.i(TAG, "download " + videoId
                            + " via TVHTML5_SIMPLY (sabr) itag " + sabr.itag
                            + " " + sabr.mimeType);
                    return sabr;
                }
            } catch (IOException | JSONException e) {
                YLog.w(TAG, "TVHTML5_SIMPLY sabr failed: " + e);
                last = e instanceof IOException ? (IOException) e : new IOException(e);
            }
        }

        // 1) Direct URL in the requested container. Clients that only expose
        //    the other container are skipped.
        for (InnerTubeClients.Client client : InnerTubeClients.PLAYBACK_ORDER) {
            try {
                JSONObject response = playerResponse(videoId, client);
                StreamInfo direct = directAudio(response, videoId, client,
                        !wantMka, applyQuality);
                if (direct == null) {
                    continue;
                }
                String mime = direct.mimeType != null ? direct.mimeType : "";
                if (wantMka && !mime.contains("webm")) {
                    continue;
                }
                if (!wantMka && !mime.contains("mp4")) {
                    continue;
                }
                YLog.i(TAG, "download " + videoId + " via " + client.key
                        + " itag " + direct.itag + " " + direct.mimeType);
                return direct;
            } catch (IOException | JSONException e) {
                last = e instanceof IOException ? (IOException) e : new IOException(e);
            }
        }
        // 2) No direct WebM is served anymore: buffer the Opus stream through
        //    the SABR session instead (SabrDownloader writes it to a file).
        if (wantMka) {
            for (InnerTubeClients.Client client : InnerTubeClients.PLAYBACK_ORDER) {
                try {
                    JSONObject response = playerResponse(videoId, client);
                    String visitor = visitorDataOf(response);
                    if (visitor != null) {
                        // Two tokens: the streaming one (bound to the visitor)
                        // goes into the SABR streamer context; the player one
                        // (bound to the video) attests the player request.
                        byte[] streamingPot =
                                com.ylight.app.pot.PoTokenStore.tokenFor(visitor);
                        byte[] playerPot =
                                com.ylight.app.pot.PoTokenStore.tokenFor(videoId);
                        if (streamingPot != null || playerPot != null) {
                            try {
                                response = playerResponse(videoId, client,
                                        playerPot != null ? base64Url(playerPot) : null);
                            } catch (IOException | JSONException attestationError) {
                                YLog.w(TAG, client.key + ": attested player failed: "
                                        + attestationError);
                            }
                        }
                        StreamInfo sabr = sabrAudio(response, videoId, client, true,
                                streamingPot);
                        if (sabr != null) {
                            YLog.i(TAG, "download " + videoId + " via " + client.key
                                    + " (sabr) itag " + sabr.itag + " " + sabr.mimeType);
                            return sabr;
                        }
                    }
                    StreamInfo sabr = sabrAudio(response, videoId, client, true);
                    if (sabr != null) {
                        YLog.i(TAG, "download " + videoId + " via " + client.key
                                + " (sabr) itag " + sabr.itag + " " + sabr.mimeType);
                        return sabr;
                    }
                } catch (IOException | JSONException e) {
                    YLog.w(TAG, "sabr download failed via " + client.key + ": " + e);
                    last = e instanceof IOException ? (IOException) e : new IOException(e);
                } catch (RuntimeException e) {
                    YLog.w(TAG, "sabr download crashed via " + client.key + ": " + e);
                    throw e;
                }
            }
        }
        // 3) Any direct stream, so the download still succeeds.
        for (InnerTubeClients.Client client : InnerTubeClients.PLAYBACK_ORDER) {
            try {
                JSONObject response = playerResponse(videoId, client);
                StreamInfo direct = directAudio(response, videoId, client, false,
                        applyQuality);
                if (direct != null) {
                    YLog.i(TAG, "download " + videoId + " via " + client.key
                            + " itag " + direct.itag + " " + direct.mimeType
                            + " (container fallback)");
                    return direct;
                }
            } catch (IOException | JSONException e) {
                last = e instanceof IOException ? (IOException) e : new IOException(e);
            }
        }
        throw last != null ? last : new IOException("No downloadable stream for " + videoId);
    }

    private static StreamInfo directAudio(JSONObject response, String videoId,
                                          InnerTubeClients.Client client,
                                          boolean preferMp4) throws JSONException {
        return directAudio(response, videoId, client, preferMp4, true);
    }

    private static StreamInfo directAudio(JSONObject response, String videoId,
                                          InnerTubeClients.Client client,
                                          boolean preferMp4, boolean applyQuality)
            throws JSONException {
        long cap = applyQuality ? qualityBitrateCap() : Long.MAX_VALUE;
        JSONObject best = pickAudioFormat(response, preferMp4, cap);
        return toStreamInfo(response, videoId, client, best);
    }

    /**
     * The track's measured loudness relative to YouTube's -14 LUFS target,
     * in dB (positive = louder than target). From the selected format's
     * loudnessDb when present, else playerConfig.audioConfig
     * (trackAbsoluteLoudnessLkfs or perceptualLoudnessDb minus
     * loudnessTargetLkfs, default -14). NaN when the response carries neither.
     */
    static float loudnessDb(JSONObject response, JSONObject format) {
        if (format != null && format.has("loudnessDb")) {
            double v = format.optDouble("loudnessDb", Double.NaN);
            if (!Double.isNaN(v)) {
                return (float) v;
            }
        }
        JSONObject playerConfig = response != null
                ? response.optJSONObject("playerConfig") : null;
        JSONObject audioConfig = playerConfig != null
                ? playerConfig.optJSONObject("audioConfig") : null;
        if (audioConfig != null) {
            double track = audioConfig.optDouble("trackAbsoluteLoudnessLkfs", Double.NaN);
            if (Double.isNaN(track)) {
                track = audioConfig.optDouble("perceptualLoudnessDb", Double.NaN);
            }
            if (!Double.isNaN(track)) {
                double target = audioConfig.optDouble("loudnessTargetLkfs", -14.0);
                if (Double.isNaN(target)) {
                    target = -14.0;
                }
                return (float) (track - target);
            }
        }
        return Float.NaN;
    }

    /** Direct audio restricted to one MIME prefix (the cache format setting). */
    private static StreamInfo directAudioForContainer(JSONObject response,
                                                      String videoId,
                                                      InnerTubeClients.Client client,
                                                      String mimePrefix,
                                                      boolean applyQuality)
            throws JSONException {
        long cap = applyQuality ? qualityBitrateCap() : Long.MAX_VALUE;
        return toStreamInfo(response, videoId, client,
                pickAudioFormatForMimePrefix(response, mimePrefix, cap));
    }

    private static StreamInfo toStreamInfo(JSONObject response, String videoId,
                                           InnerTubeClients.Client client,
                                           JSONObject best) throws JSONException {
        if (best == null) {
            return null;
        }
        return new StreamInfo(
                videoId,
                best.getString("url"),
                null,
                null,
                best.optInt("itag", 0),
                best.optString("mimeType", ""),
                best.optLong("bitrate", 0),
                best.optLong("contentLength", 0),
                client.key,
                loudnessDb(response, best));
    }

    /**
     * Picks the highest-bitrate direct audio format under {@code bitrateCap}.
     * When nothing fits the cap, the best matching format is returned so
     * playback still works (e.g. only a 128 kbps MP4 exists for "low").
     */
    static JSONObject pickAudioFormat(JSONObject response, boolean preferMp4,
                                      long bitrateCap) throws JSONException {
        JSONObject best = pickAudioFormatForMimePrefix(response,
                preferMp4 ? "audio/mp4" : null, bitrateCap);
        if (best == null && preferMp4) {
            // No MP4 present: fall back to any direct audio (webm/opus stays raw).
            best = pickAudioFormatForMimePrefix(response, null, bitrateCap);
        }
        return best;
    }

    /**
     * Picks the highest-bitrate direct audio matching {@code mimePrefix}
     * (e.g. "audio/webm", "audio/mp4"; null matches any audio) under
     * {@code bitrateCap}. When nothing fits the cap, the best matching format
     * is returned so playback still works.
     */
    static JSONObject pickAudioFormatForMimePrefix(JSONObject response,
                                                   String mimePrefix,
                                                   long bitrateCap)
            throws JSONException {
        JSONObject streamingData = response.optJSONObject("streamingData");
        if (streamingData == null) {
            return null;
        }
        JSONArray formats = streamingData.optJSONArray("adaptiveFormats");
        if (formats == null) {
            return null;
        }
        JSONObject bestWithinCap = null;
        long bestWithinBitrate = -1;
        JSONObject bestAny = null;
        long bestAnyBitrate = -1;
        for (int i = 0; i < formats.length(); i++) {
            JSONObject format = formats.getJSONObject(i);
            String mime = format.optString("mimeType", "");
            if (!mime.startsWith("audio")) {
                continue;
            }
            if (format.optString("url", "").isEmpty()) {
                continue; // ciphered or SABR item
            }
            if (mimePrefix != null && !mime.startsWith(mimePrefix)) {
                continue;
            }
            long bitrate = format.optLong("bitrate", 0);
            if (bitrate > bestAnyBitrate) {
                bestAnyBitrate = bitrate;
                bestAny = format;
            }
            if (bitrate <= bitrateCap && bitrate > bestWithinBitrate) {
                bestWithinBitrate = bitrate;
                bestWithinCap = format;
            }
        }
        return bestWithinCap != null ? bestWithinCap : bestAny;
    }

    /** Builds a SABR session from the player response and buffers the track to a file. */
    private static StreamInfo sabrAudio(JSONObject response,
                                        String videoId, InnerTubeClients.Client client)
            throws IOException, JSONException {
        return sabrAudio(response, videoId, client, false);
    }

    /** webmOnly forces an Opus/WebM SABR pick (MKA downloads). */
    private static StreamInfo sabrAudio(JSONObject response, String videoId,
                                        InnerTubeClients.Client client,
                                        boolean webmOnly)
            throws IOException, JSONException {
        String visitor = visitorDataOf(response);
        byte[] streamingPot = visitor != null
                ? com.ylight.app.pot.PoTokenStore.tokenFor(visitor) : null;
        return sabrAudio(response, videoId, client, webmOnly, streamingPot);
    }

    static StreamInfo sabrAudio(JSONObject response, String videoId,
                                InnerTubeClients.Client client,
                                boolean webmOnly, byte[] streamingPot)
            throws IOException, JSONException {
        return sabrAudio(response, videoId, client, webmOnly, false, streamingPot);
    }

    private static StreamInfo sabrAudio(JSONObject response, String videoId,
                                        InnerTubeClients.Client client,
                                        boolean webmOnly, boolean mp4Only,
                                        byte[] streamingPot)
            throws IOException, JSONException {
        return sabrAudio(response, videoId, client, webmOnly, mp4Only, streamingPot, null);
    }

    private static StreamInfo sabrAudio(JSONObject response, String videoId,
                                        InnerTubeClients.Client client,
                                        boolean webmOnly, boolean mp4Only,
                                        byte[] streamingPot, TvPlayerExtras.Build player)
            throws IOException, JSONException {
        return sabrAudio(response, videoId, client, webmOnly, mp4Only,
                streamingPot, player, false);
    }

    private static StreamInfo sabrAudio(JSONObject response, String videoId,
                                        InnerTubeClients.Client client,
                                        boolean webmOnly, boolean mp4Only,
                                        byte[] streamingPot, TvPlayerExtras.Build player,
                                        boolean applyQuality)
            throws IOException, JSONException {
        JSONObject streamingData = response.optJSONObject("streamingData");
        if (streamingData == null) {
            YLog.w(TAG, client.key + ": no streamingData for SABR");
            return null;
        }
        String sabrUrl = streamingData.optString("serverAbrStreamingUrl", "");
        if (sabrUrl.isEmpty()) {
            YLog.w(TAG, client.key + ": no serverAbrStreamingUrl for SABR");
            return null;
        }
        if (player != null) {
            // The TV player prepares its SABR address with the same script
            // version used for the player call; without it the first media
            // request is refused with an empty 403.
            sabrUrl = TvPlayerExtras.prepareStreamUrl(sabrUrl, player);
            YLog.d(TAG, "SABR URL prepared with TV player " + player.id);
        }
        String configB64 = null;
        JSONObject playerConfig = response.optJSONObject("playerConfig");
        if (playerConfig != null) {
            JSONObject common = playerConfig.optJSONObject("mediaCommonConfig");
            if (common != null) {
                JSONObject ustreamer = common.optJSONObject("mediaUstreamerRequestConfig");
                if (ustreamer != null) {
                    configB64 = ustreamer.optString("videoPlaybackUstreamerConfig", null);
                }
            }
        }
        if (configB64 == null || configB64.isEmpty()) {
            YLog.w(TAG, client.key + ": no videoPlaybackUstreamerConfig");
            return null;
        }
        byte[] ustreamerConfig;
        try {
            ustreamerConfig = decodeBase64Url(configB64);
        } catch (IllegalArgumentException e) {
            throw new IOException("bad ustreamer config", e);
        }
        YLog.d(TAG, client.key + ": ustreamer config " + ustreamerConfig.length + " bytes");

        JSONArray formats = streamingData.optJSONArray("adaptiveFormats");
        if (formats == null) {
            return null;
        }
        JSONObject audio;
        if (webmOnly) {
            audio = pickSabrForMimePrefix(formats, "audio/webm", applyQuality);
        } else if (mp4Only) {
            audio = pickSabrForMimePrefix(formats, "audio/mp4", applyQuality);
        } else {
            audio = pickSabrAudio(formats);
        }
        JSONObject video = pickDiscardVideo(formats);
        if (audio == null || video == null) {
            YLog.w(TAG, client.key + ": no SABR audio/video formats");
            return null;
        }

        JSONObject details = response.optJSONObject("videoDetails");
        long durationMs = audio.optLong("approxDurationMs", 0);
        if (durationMs <= 0) {
            long seconds = details != null ? details.optLong("lengthSeconds", 0) : 0;
            durationMs = seconds * 1000L;
        }
        boolean knownVod = details != null
                && (Boolean.FALSE.equals(details.opt("isLiveContent"))
                || Boolean.FALSE.equals(details.opt("isLive")))
                && !details.optBoolean("isLiveContent") && !details.optBoolean("isLive")
                && !details.optBoolean("isLiveNow") && !details.optBoolean("isUpcoming")
                && !details.optBoolean("isPostLiveDvr");
        String audioTrackId = null;
        JSONObject audioTrack = audio.optJSONObject("audioTrack");
        if (audioTrack != null) {
            audioTrackId = audioTrack.optString("id", null);
        }
        String mime = audio.optString("mimeType", "");
        int semi = mime.indexOf(';');
        if (semi > 0) {
            mime = mime.substring(0, semi);
        }

        com.ylight.app.sabr.SabrBootstrap.FormatId audioFormat =
                formatId(audio);
        com.ylight.app.sabr.SabrBootstrap.FormatId videoFormat =
                formatId(video);
        if (audioFormat.lastModified == 0) {
            YLog.w(TAG, client.key + ": SABR audio format has no lastModified");
            return null;
        }
        if (videoFormat.lastModified == 0) {
            YLog.w(TAG, client.key + ": SABR video format has no lastModified");
            return null;
        }

        String origin = "WEB_REMIX".equals(client.clientName)
                ? "https://music.youtube.com" : null;
        // Attestation: YouTube serves only a short Opus allowance without a
        // BotGuard PoToken. The provider is optional (see PoTokenStore).
        String visitorData = null;
        JSONObject responseContext = response.optJSONObject("responseContext");
        if (responseContext != null) {
            visitorData = responseContext.optString("visitorData", null);
        }
        // The PoToken is bound to the visitor it was minted for. A TV
        // session token therefore also dictates the SABR identity: sending
        // the token with another visitor makes the server refuse (403).
        if (streamingPot != null) {
            String tvVisitor = com.ylight.app.pot.PoTokenStore.tvVisitorData();
            if (tvVisitor != null) {
                YLog.i(TAG, client.key + ": SABR visitor -> TV session visitor");
                visitorData = tvVisitor;
            }
        }
        byte[] poToken = streamingPot != null ? streamingPot
                : com.ylight.app.pot.PoTokenStore.tokenFor(visitorData);
        if (poToken != null) {
            YLog.i(TAG, client.key + ": SABR poToken " + poToken.length + " bytes");
            // The reference sets pot on the media URL itself, so both the
            // downloader and the live playback session carry it.
            if (sabrUrl.indexOf("pot=") < 0) {
                sabrUrl = sabrUrl + (sabrUrl.indexOf('?') < 0 ? "?" : "&")
                        + "pot=" + base64Url(poToken);
            }
        }
        com.ylight.app.sabr.SabrBootstrap bootstrap =
                new com.ylight.app.sabr.SabrBootstrap(
                        videoId,
                        sabrUrl,
                        ustreamerConfig,
                        client.clientId,
                        client.clientVersion,
                        client.userAgent,
                        origin,
                        audioFormat,
                        videoFormat,
                        video.optInt("height", 144),
                        audioTrackId,
                        audio.optBoolean("isDrc", false),
                        audio.optLong("bitrate", 0),
                        durationMs,
                        mime,
                        visitorData,
                        poToken,
                        knownVod);

        return new StreamInfo(videoId, null, null, bootstrap,
                audioFormat.itag, mime, audio.optLong("bitrate", 0),
                audio.optLong("contentLength", 0), client.key + "+sabr",
                loudnessDb(response, audio));
    }

    /**
     * The TV watch page request SmartTube makes before playback: best effort,
     * its failure must not stop the download.
     */
    /**
     * The TV watch page SmartTube loads before playback, byte for byte the
     * body it sent (only the visitor and the video id are substituted).
     */
    private static final String NEXT_TEMPLATE =
            "{\"context\": {\"client\": {\"clientName\": \"TVHTML5\",\"clientVersion\": \"7.20260901.15.00\",\"cl"
            + "ientScreen\": \"WATCH\",\"userAgent\": \"Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0)"
            + " Cobalt/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8"
            + "695_2019/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0\",\"browserName\":"
            + " \"Cobalt\",\"browserVersion\": \"22.lts.3.306369-gold\",\"tvAppInfo\":{\"appQuality\":\"TV_APP_QUAL"
            + "ITY_FULL_ANIMATION\",\"zylonLeftNav\":true},\"webpSupport\":false,\"animatedWebpSupport\":true,\"acc"
            + "eptLanguage\": \"ru-RU\",\"acceptRegion\": \"RU\",\"utcOffsetMinutes\": \"180\",\"visitorData\": \"_"
            + "_VISITOR__\"},\"user\":{\"enableSafetyMode\": false,\"lockedSafetyMode\":false}},\"racyCheckOk\": tr"
            + "ue,\"contentCheckOk\": true,\"videoId\": \"__VIDEO__\"}";

    private static void nextCallTv(String videoId) {
        try {
            String visitor = com.ylight.app.pot.PoTokenStore.tvVisitorData();
            if (visitor == null) {
                return;
            }
            String body = NEXT_TEMPLATE
                    .replace("__VISITOR__", visitor)
                    .replace("__VIDEO__", videoId);
            InnerTube.get().callRawJson(InnerTubeClients.TVHTML5, "next", body);
            YLog.d(TAG, "TV next page ok");
        } catch (Exception e) {
            YLog.w(TAG, "TV next page failed: " + e);
        }
    }

    private static final String BROWSE_FESUBSCRIPTIONS =
            "{\"context\":{\"client\":{\"clientName\":\"TVHTML5\",\"clientVersion\":\"7.20260901.15.00\",\"client"
            + "Screen\":\"WATCH\",\"userAgent\":\"Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobal"
            + "t/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8695_20"
            + "19/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0\",\"browserName\":\"Coba"
            + "lt\",\"browserVersion\":\"22.lts.3.306369-gold\",\"tvAppInfo\":{\"appQuality\":\"TV_APP_QUALITY_FULL"
            + "_ANIMATION\",\"zylonLeftNav\":true},\"webpSupport\":false,\"animatedWebpSupport\":true,\"acceptLangu"
            + "age\":\"ru-RU\",\"acceptRegion\":\"RU\",\"utcOffsetMinutes\":\"180\",\"visitorData\":\"__VISITOR__\""
            + "},\"user\":{\"enableSafetyMode\":false,\"lockedSafetyMode\":false}},\"racyCheckOk\":true,\"contentCh"
            + "eckOk\":true,\"browseId\":\"FEsubscriptions\"}";

    private static final String BROWSE_DEFAULT =
            "{\"context\":{\"client\":{\"clientName\":\"TVHTML5\",\"clientVersion\":\"7.20260901.15.00\",\"client"
            + "Screen\":\"WATCH\",\"userAgent\":\"Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobal"
            + "t/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8695_20"
            + "19/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0\",\"browserName\":\"Coba"
            + "lt\",\"browserVersion\":\"22.lts.3.306369-gold\",\"tvAppInfo\":{\"appQuality\":\"TV_APP_QUALITY_FULL"
            + "_ANIMATION\",\"zylonLeftNav\":true},\"webpSupport\":false,\"animatedWebpSupport\":true,\"acceptLangu"
            + "age\":\"ru-RU\",\"acceptRegion\":\"RU\",\"utcOffsetMinutes\":\"180\",\"visitorData\":\"__VISITOR__\""
            + "},\"user\":{\"enableSafetyMode\":false,\"lockedSafetyMode\":false}},\"racyCheckOk\":true,\"contentCh"
            + "eckOk\":true,\"browseId\":\"default\"}";

    private static final String BROWSE_FEHISTORY =
            "{\"context\":{\"client\":{\"clientName\":\"TVHTML5\",\"clientVersion\":\"7.20260901.15.00\",\"client"
            + "Screen\":\"WATCH\",\"userAgent\":\"Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobal"
            + "t/22.lts.3.306369-gold (unlike Gecko) v8/8.8.278.8-jit gles Starboard/13, Amazon_ATV_mediatek8695_20"
            + "19/NS6294 (Amazon, AFTMM, Wireless) com.amazon.firetv.youtube/22.3.r2.v66.0\",\"browserName\":\"Coba"
            + "lt\",\"browserVersion\":\"22.lts.3.306369-gold\",\"tvAppInfo\":{\"appQuality\":\"TV_APP_QUALITY_FULL"
            + "_ANIMATION\",\"zylonLeftNav\":true},\"webpSupport\":false,\"animatedWebpSupport\":true,\"acceptLangu"
            + "age\":\"ru-RU\",\"acceptRegion\":\"RU\",\"utcOffsetMinutes\":\"180\",\"visitorData\":\"__VISITOR__\""
            + "},\"user\":{\"enableSafetyMode\":false,\"lockedSafetyMode\":false}},\"racyCheckOk\":true,\"contentCh"
            + "eckOk\":true,\"browseId\":\"FEhistory\"}";

    private static final String PLAYER_WEB =
            "{\"context\": {\"client\": {\"clientName\": \"WEB\",\"clientVersion\": \"2.20260907.06.00\",\"client"
            + "Screen\": \"WATCH\",\"userAgent\": \"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (K"
            + "HTML, like Gecko) Chrome/124.0.0.0 Safari/537.36\",\"browserName\": \"Chrome\",\"browserVersion\": \""
            + "124.0.0.0\",\"acceptLanguage\": \"ru-RU\",\"acceptRegion\": \"RU\",\"utcOffsetMinutes\": \"180\",\""
            + "visitorData\": \"__VISITOR__\"},\"user\":{\"enableSafetyMode\": false,\"lockedSafetyMode\":false}},\""
            + "playbackContext\": {\"contentPlaybackContext\": {\"html5Preference\": \"HTML5_PREF_WANTS\",\"lactMi"
            + "lliseconds\": 60000,\"isInlinePlaybackNoAd\": true,\"signatureTimestamp\": 20793},\"devicePlaybackCa"
            + "pabilities\": {\"supportsVp9Encoding\": true,\"supportXhr\": true}},\"racyCheckOk\": true,\"contentC"
            + "heckOk\": true,\"videoId\": \"__VIDEO__\",\"cpn\": \"__CPN__\"}";

    /**
     * The reference opens the three browse pages before its player call; the
     * WEB player it sends right after the player call. Both bodies are
     * verbatim from the capture, only the session values are substituted.
     */
    private static void browsePreamble(String videoId) {
        String visitor = com.ylight.app.pot.PoTokenStore.tvVisitorData();
        if (visitor == null) {
            return;
        }
        step("browse FEsubscriptions", BROWSE_FESUBSCRIPTIONS, visitor, videoId);
        step("browse default", BROWSE_DEFAULT, visitor, videoId);
        step("browse FEhistory", BROWSE_FEHISTORY, visitor, videoId);
    }

    private static void webPlayerStep(String videoId) {
        String visitor = com.ylight.app.pot.PoTokenStore.tvVisitorData();
        if (visitor == null) {
            return;
        }
        step("player WEB", PLAYER_WEB, visitor, videoId);
    }

    private static void step(String label, String template, String visitor, String videoId) {
        try {
            String body = template.replace("__VISITOR__", visitor)
                    .replace("__VIDEO__", videoId)
                    .replace("__CPN__", randomCpn());
            boolean browse = label.startsWith("browse");
            String endpoint = browse ? "browse" : "player";
            // The second player is the web client: its body names WEB, so the
            // headers must carry client 1 and the same version.
            InnerTubeClients.Client client = browse
                    ? InnerTubeClients.TVHTML5 : InnerTubeClients.WEB_PLAYER;
            if (browse) {
                // Captured browse calls carry the visitor header and no
                // client-name/version headers at all.
                InnerTube.get().callRawJsonPage(client, endpoint, body);
            } else {
                InnerTube.get().callRawJson(client, endpoint, body);
            }
            YLog.d(TAG, "preamble " + label + " ok");
        } catch (Exception e) {
            YLog.w(TAG, "preamble " + label + " failed: " + e);
        }
    }

    private static String visitorDataOf(JSONObject response) {
        JSONObject context = response.optJSONObject("responseContext");
        if (context == null) {
            return null;
        }
        String visitor = context.optString("visitorData", null);
        return visitor != null && !visitor.isEmpty() ? visitor : null;
    }

    /** Minimal base64url encoder (no padding) for the player poToken field. */
    static String base64Url(byte[] data) {
        final char[] alphabet =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        StringBuilder out = new StringBuilder((data.length * 4 + 2) / 3);
        int buffer = 0;
        int bits = 0;
        for (byte b : data) {
            buffer = (buffer << 8) | (b & 0xff);
            bits += 8;
            while (bits >= 6) {
                out.append(alphabet[(buffer >> (bits - 6)) & 0x3f]);
                bits -= 6;
            }
        }
        if (bits > 0) {
            out.append(alphabet[(buffer << (6 - bits)) & 0x3f]);
        }
        return out.toString();
    }

    /**
     * org.json separates keys with ":"; the reference's builder writes
     * ": ". Only the spacing differs, but on this API the bytes are compared.
     */
    private static String referenceJson(org.json.JSONObject object) {
        String raw = object.toString();
        StringBuilder out = new StringBuilder(raw.length() + 32);
        boolean inString = false;
        boolean escaped = false;
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (inString) {
                out.append(c);
                if (escaped) {
                    escaped = false;
                } else if (c == '\\') {
                    escaped = true;
                } else if (c == '"') {
                    inString = false;
                }
                continue;
            }
            if (c == '"') {
                inString = true;
                out.append(c);
            } else if (c == ':') {
                out.append(": ");
            } else {
                out.append(c);
            }
        }
        // The reference's builder leaves slashes unescaped, writes the
        // tvAppInfo object with inner spaces and its user object without
        // one after "user:", and "lockedSafetyMode":false without a space.
        return out.toString()
                .replace("\\/", "/")
                .replace("\"tvAppInfo\": {\"livingRoomPoTokenId\"",
                        "\"tvAppInfo\": { \"livingRoomPoTokenId\"")
                .replace("\"user\": {\"enableSafetyMode\"",
                        "\"user\":{\"enableSafetyMode\"")
                .replace("\"lockedSafetyMode\": false",
                        "\"lockedSafetyMode\":false")
                .replaceAll("(\"livingRoomPoTokenId\": \"[^\"]*\")\\}",
                        "$1 }");
    }

    private static byte[] decodeBase64Url(String value) {
        String padded = value.replace('-', '+').replace('_', '/');
        int remainder = padded.length() % 4;
        if (remainder == 2) {
            padded += "==";
        } else if (remainder == 3) {
            padded += "=";
        }
        return java.util.Base64.getDecoder().decode(padded);
    }

    private static com.ylight.app.sabr.SabrBootstrap.FormatId formatId(JSONObject format) {
        long lastModified = 0;
        try {
            lastModified = Long.parseLong(format.optString("lastModified", "0"));
        } catch (NumberFormatException ignored) {
            // keep 0
        }
        return new com.ylight.app.sabr.SabrBootstrap.FormatId(
                format.optInt("itag", 0),
                lastModified,
                format.optString("xtags", null));
    }

    static JSONObject pickSabrAudio(JSONArray formats) throws JSONException {
        return pickSabrForMimePrefix(formats, null, true);
    }

    /** Best mp4 (AAC) SABR format for M4A downloads. */
    static JSONObject pickSabrMp4(JSONArray formats) {
        return pickSabrForMimePrefix(formats, "audio/mp4", false);
    }

    /** Best Opus/WebM SABR format (MKA downloads ignore the quality cap). */
    static JSONObject pickSabrWebm(JSONArray formats) {
        return pickSabrForMimePrefix(formats, "audio/webm", false);
    }

    /**
     * Best SABR audio under the quality cap. A {@code mimePrefix} restricts
     * the container (playback prefers the download-format setting); null
     * matches any audio. Downloads pass {@code applyQuality=false} and always
     * take the best available stream, playback honours the quality cap.
     */
    static JSONObject pickSabrForMimePrefix(JSONArray formats, String mimePrefix,
                                            boolean applyQuality) {
        if (formats == null) {
            return null;
        }
        long cap = applyQuality ? qualityBitrateCap() : Long.MAX_VALUE;
        JSONObject bestWithinCap = null;
        long bestWithinBitrate = -1;
        JSONObject bestAny = null;
        long bestAnyBitrate = -1;
        for (int i = 0; i < formats.length(); i++) {
            JSONObject format = formats.optJSONObject(i);
            if (format == null) {
                continue;
            }
            String mime = format.optString("mimeType", "");
            if (!mime.startsWith("audio")) {
                continue;
            }
            if (mimePrefix != null && !mime.startsWith(mimePrefix)) {
                continue;
            }
            if (!hasSabrIdentity(format)) {
                continue;
            }
            long bitrate = format.optLong("bitrate", 0);
            if (bitrate > bestAnyBitrate) {
                bestAnyBitrate = bitrate;
                bestAny = format;
            }
            if (bitrate <= cap && bitrate > bestWithinBitrate) {
                bestWithinBitrate = bitrate;
                bestWithinCap = format;
            }
        }
        return bestWithinCap != null ? bestWithinCap : bestAny;
    }

    /**
     * The video format a music stream never plays: SmartTube's reference
     * request selects the first video format of the response (the highest
     * one), and the server answers 403 to a request that selects the
     * smallest. Match the reference.
     */
    private static JSONObject pickDiscardVideo(JSONArray formats) throws JSONException {
        for (int i = 0; i < formats.length(); i++) {
            JSONObject format = formats.getJSONObject(i);
            if (!format.optString("mimeType", "").startsWith("video")) {
                continue;
            }
            if (format.optInt("height", 0) <= 0 || !hasSabrIdentity(format)) {
                continue;
            }
            return format;
        }
        return null;
    }

    private static boolean hasSabrIdentity(JSONObject format) {
        if (format.optInt("itag", 0) <= 0) {
            return false;
        }
        long lastModified = 0;
        try {
            lastModified = Long.parseLong(format.optString("lastModified", "0"));
        } catch (NumberFormatException ignored) {
            // keep 0
        }
        return lastModified > 0;
    }

    /** Metadata of the resolved track (used by the player UI). */
    public static Track trackDetails(String videoId) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("videoId", videoId);
            body.put("contentCheckOk", true);
            body.put("racyCheckOk", true);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.ANDROID, "player", body);
            JSONObject details = response.optJSONObject("videoDetails");
            if (details == null) {
                return new Track(videoId, videoId, "", null, null);
            }
            String thumb = null;
            JSONArray thumbs = details.optJSONObject("thumbnail") != null
                    ? details.getJSONObject("thumbnail").optJSONArray("thumbnails") : null;
            if (thumbs != null && thumbs.length() > 0) {
                thumb = thumbs.getJSONObject(thumbs.length() - 1).optString("url", null);
            }
            long seconds = details.optLong("lengthSeconds", 0);
            return new Track(
                    videoId,
                    details.optString("title", videoId),
                    details.optString("author", ""),
                    seconds > 0 ? formatDuration(seconds) : null,
                    thumb);
        } catch (JSONException e) {
            return new Track(videoId, videoId, "", null, null);
        }
    }

    // ----------------------------------------------------------------- radio

    /** Radio queue for a seed video (RD playlist), excluding the seed itself. */
    public static List<Track> radio(String videoId) throws IOException {
        return radio(videoId, null);
    }

    /**
     * Radio queue with the exact RD playlist id from a mix card. Genre mixes
     * use ids like RDGMEM... that are not "RD" + videoId, so the id must be
     * passed through unchanged (the reference plays that watch endpoint).
     */
    public static List<Track> radio(String videoId, String playlistId)
            throws IOException {
        String queueId = playlistId != null && playlistId.startsWith("RD")
                ? playlistId : "RD" + videoId;
        boolean explicit = playlistId != null && playlistId.startsWith("RD");
        // The reference loads watch-next for RD mixes with the TV client.
        if (explicit) {
            try {
                JSONObject body = new JSONObject();
                body.put("videoId", videoId);
                body.put("playlistId", queueId);
                JSONObject response = InnerTube.get()
                        .call(InnerTubeClients.TVHTML5, "next", body);
                List<Track> tracks = parseQueue(response, videoId);
                if (tracks.isEmpty()) {
                    tracks = parseWebQueue(response, videoId);
                }
                if (!tracks.isEmpty()) {
                    YLog.i(TAG, "radio for " + videoId + " (" + queueId + ") -> "
                            + tracks.size() + " tracks (tv)");
                    return tracks;
                }
            } catch (Exception e) {
                YLog.w(TAG, "TV next for " + queueId + " failed: " + e);
            }
        }
        try {
            JSONObject body = new JSONObject();
            body.put("videoId", videoId);
            body.put("playlistId", queueId);
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "next", body);
            List<Track> tracks = parseQueue(response, videoId);
            if (!tracks.isEmpty()) {
                YLog.i(TAG, "radio for " + videoId + " (" + queueId + ") -> "
                        + tracks.size() + " tracks");
                return tracks;
            }
            YLog.w(TAG, "music radio empty, falling back to WEB next");
        } catch (Exception e) {
            YLog.w(TAG, "music next for " + queueId + " failed: " + e);
        }
        try {
            // YTM unavailable (geo) or empty panel: the WEB watch-next
            // surface still returns the RD queue under twoColumnWatchNext.
            JSONObject webBody = new JSONObject();
            webBody.put("videoId", videoId);
            webBody.put("playlistId", queueId);
            JSONObject web = InnerTube.get()
                    .call(InnerTubeClients.WEB, "next", webBody);
            List<Track> tracks = parseWebQueue(web, videoId);
            YLog.i(TAG, "radio for " + videoId + " (" + queueId + ") -> "
                    + tracks.size() + " tracks (web)");
            return tracks;
        } catch (JSONException e) {
            throw new IOException("Radio parse failed", e);
        }
    }

    /**
     * WEB watch-next queue: contents.twoColumnWatchNextResults.playlist.playlist
     * .contents[*].playlistPanelVideoRenderer (singleColumn in some layouts).
     */
    static List<Track> parseWebQueue(JSONObject response, String excludeVideoId) {
        List<Track> tracks = new ArrayList<Track>();
        JSONArray contents = webPlaylistContents(response);
        if (contents == null) {
            YLog.w(TAG, "web queue: playlist contents not found");
            return tracks;
        }
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (int i = 0; i < contents.length(); i++) {
            JSONObject entry = contents.optJSONObject(i);
            JSONObject video = entry != null
                    ? entry.optJSONObject("playlistPanelVideoRenderer") : null;
            if (video == null) {
                continue;
            }
            String videoId = null;
            JSONObject nav = video.optJSONObject("navigationEndpoint");
            JSONObject watch = nav != null ? nav.optJSONObject("watchEndpoint") : null;
            if (watch != null) {
                videoId = watch.optString("videoId", null);
            }
            if (videoId == null) {
                videoId = watchIdFromRuns(video.optJSONObject("title"));
            }
            if (videoId == null || videoId.isEmpty()
                    || videoId.equals(excludeVideoId) || !seen.add(videoId)) {
                continue;
            }
            tracks.add(new Track(
                    videoId,
                    textOf(video.optJSONObject("title")),
                    textOf(video.optJSONObject("longBylineText")),
                    textOf(video.optJSONObject("lengthText")),
                    largestThumb(video.optJSONObject("thumbnail"))));
        }
        return tracks;
    }

    private static JSONArray webPlaylistContents(JSONObject response) {
        JSONObject contents = response.optJSONObject("contents");
        if (contents == null) {
            return null;
        }
        JSONObject two = contents.optJSONObject("twoColumnWatchNextResults");
        JSONObject playlist = two != null ? two.optJSONObject("playlist") : null;
        JSONObject inner = playlist != null ? playlist.optJSONObject("playlist") : null;
        if (inner != null) {
            return inner.optJSONArray("contents");
        }
        JSONObject one = contents.optJSONObject("singleColumnWatchNextResults");
        playlist = one != null ? one.optJSONObject("playlist") : null;
        inner = playlist != null ? playlist.optJSONObject("playlist") : null;
        return inner != null ? inner.optJSONArray("contents") : null;
    }

    private static List<Track> parseQueue(JSONObject response, String excludeVideoId) {
        List<Track> tracks = new ArrayList<Track>();
        JSONObject panel = findPlaylistPanel(response, 0);
        if (panel == null) {
            YLog.w(TAG, "queue: playlistPanelRenderer not found");
            return tracks;
        }
        JSONArray contents = panel.optJSONArray("contents");
        if (contents == null) {
            return tracks;
        }
        try {
            for (int i = 0; i < contents.length(); i++) {
                JSONObject entry = contents.optJSONObject(i);
                if (entry == null) {
                    continue;
                }
                JSONObject video = entry.optJSONObject("playlistPanelVideoRenderer");
                if (video == null) {
                    continue;
                }
                String id = null;
                JSONObject nav = video.optJSONObject("navigationEndpoint");
                if (nav != null && nav.optJSONObject("watchEndpoint") != null) {
                    id = nav.getJSONObject("watchEndpoint").optString("videoId", null);
                }
                if (id == null || id.equals(excludeVideoId)) {
                    continue;
                }
                String title = video.optJSONObject("title") != null
                        ? firstRun(video.getJSONObject("title")) : null;
                String author = video.optJSONObject("longBylineText") != null
                        ? firstRun(video.getJSONObject("longBylineText")) : null;
                String duration = video.optJSONObject("lengthText") != null
                        ? firstRun(video.getJSONObject("lengthText")) : null;
                String thumb = video.optJSONObject("thumbnail") != null
                        ? largestThumb(video.getJSONObject("thumbnail")) : null;
                tracks.add(new Track(id, title, author, duration, thumb));
            }
        } catch (JSONException e) {
            YLog.w(TAG, "queue parse: " + e);
        }
        return tracks;
    }

    // ---------------------------------------------------------------- related

    /**
     * One Related shelf: a title plus either song rows (tracks) or collection
     * cards (playlists/albums/artists), as YTM lays them out. A shelf holds
     * one kind, never both: tracks come from musicResponsiveListItemRenderer
     * rows, cards from musicTwoRowItemRenderer items.
     */
    public static final class RelatedShelf {
        public final String title;
        public final List<Track> tracks = new ArrayList<Track>();
        public final List<MixCard> cards = new ArrayList<MixCard>();

        RelatedShelf(String title) {
            this.title = title;
        }

        public boolean isEmpty() {
            return tracks.isEmpty() && cards.isEmpty();
        }
    }

    /**
     * Related songs, playlists and artists for a video, from its Related tab
     * (browseId "MPTR..."). Two calls: watch-next (next) names the tab's
     * browseId, browse loads the shelves. Guest WEB_REMIX; a video without a
     * Related tab (or with the surface unavailable) returns an empty list.
     */
    public static List<RelatedShelf> related(String videoId) throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            return new ArrayList<RelatedShelf>();
        }
        try {
            JSONObject nextBody = new JSONObject();
            nextBody.put("videoId", videoId);
            JSONObject next = InnerTube.get().call(InnerTubeClients.MUSIC, "next", nextBody);
            String browseId = relatedBrowseId(next);
            if (browseId == null) {
                YLog.i(TAG, "related for " + videoId + ": no MPTR tab");
                return new ArrayList<RelatedShelf>();
            }
            JSONObject browseBody = new JSONObject();
            browseBody.put("browseId", browseId);
            JSONObject page = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", browseBody);
            List<RelatedShelf> shelves = parseRelated(page);
            YLog.i(TAG, "related for " + videoId + " -> " + shelves.size() + " shelves");
            return shelves;
        } catch (JSONException e) {
            throw new IOException("Related parse failed", e);
        }
    }

    /**
     * The browseId of a video's Related tab ("MPTR...") from a watch-next
     * response, by id (never by the translated tab title).
     */
    static String relatedBrowseId(JSONObject next) {
        return tabBrowseId(next, "MPTR");
    }

    /**
     * YouTube's "Most replayed" graph for a video, from youtube.com's WEB
     * next (YouTube Music's next never carries it). Null when the upload has
     * no graph. Guest call, so looking it up leaves no account trace.
     */
    public static com.ylight.app.player.Heatmap heatmap(String videoId)
            throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            return null;
        }
        try {
            JSONObject body = new JSONObject();
            body.put("videoId", videoId);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.WEB, "next", body);
            return com.ylight.app.player.Heatmap.parse(response);
        } catch (JSONException e) {
            throw new IOException("Heatmap parse failed", e);
        }
    }

    /**
     * The browseId of a video's Lyrics tab ("MPLY...") from a watch-next
     * response, by id (never by the translated tab title).
     */
    static String lyricsBrowseId(JSONObject next) {
        return tabBrowseId(next, "MPLY");
    }

    /** The browseId of the watch-next tab whose id starts with {@code prefix}. */
    private static String tabBrowseId(JSONObject next, String prefix) {
        JSONObject contents = next.optJSONObject("contents");
        JSONObject single = contents != null
                ? contents.optJSONObject("singleColumnMusicWatchNextResultsRenderer") : null;
        JSONObject tabbed = single != null
                ? single.optJSONObject("tabbedRenderer") : null;
        JSONObject watchNext = tabbed != null
                ? tabbed.optJSONObject("watchNextTabbedResultsRenderer") : null;
        JSONArray tabs = watchNext != null ? watchNext.optJSONArray("tabs") : null;
        if (tabs == null) {
            return null;
        }
        for (int i = 0; i < tabs.length(); i++) {
            JSONObject tab = tabs.optJSONObject(i);
            JSONObject renderer = tab != null ? tab.optJSONObject("tabRenderer") : null;
            JSONObject endpoint = renderer != null
                    ? renderer.optJSONObject("endpoint") : null;
            JSONObject browse = endpoint != null
                    ? endpoint.optJSONObject("browseEndpoint") : null;
            String browseId = browse != null ? browse.optString("browseId", null) : null;
            if (browseId != null && browseId.startsWith(prefix)) {
                return browseId;
            }
        }
        return null;
    }

    /**
     * The plain lyrics YouTube Music shows on a video's Lyrics tab, as one
     * text. Signed out, so reading them leaves no trace on the account. Two
     * calls: watch-next names the MPLY tab, browse loads it. Null when the
     * video has no Lyrics tab or the tab holds no text.
     */
    public static String ytMusicLyrics(String videoId) throws IOException {
        if (videoId == null || videoId.isEmpty()) {
            return null;
        }
        try {
            JSONObject nextBody = new JSONObject();
            nextBody.put("videoId", videoId);
            JSONObject next = InnerTube.get().call(InnerTubeClients.MUSIC, "next", nextBody);
            String browseId = lyricsBrowseId(next);
            if (browseId == null) {
                return null;
            }
            JSONObject browseBody = new JSONObject();
            browseBody.put("browseId", browseId);
            JSONObject page = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", browseBody);
            return parseLyricsText(page);
        } catch (JSONException e) {
            throw new IOException("Lyrics parse failed", e);
        }
    }

    /**
     * Pure lyrics parser: the text runs of the musicDescriptionShelfRenderer,
     * concatenated. Null/empty when there is no such shelf or no text.
     */
    static String parseLyricsText(JSONObject page) {
        JSONObject shelf = findObjectByKey(page, "musicDescriptionShelfRenderer", 0);
        if (shelf == null) {
            return null;
        }
        JSONObject description = shelf.optJSONObject("description");
        JSONArray runs = description != null ? description.optJSONArray("runs") : null;
        if (runs == null) {
            return null;
        }
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < runs.length(); i++) {
            JSONObject run = runs.optJSONObject(i);
            if (run != null) {
                text.append(run.optString("text", ""));
            }
        }
        String result = text.toString();
        return result.trim().isEmpty() ? null : result;
    }

    /**
     * Pure Related parser: contents -> sectionListRenderer -> contents[*] ->
     * musicCarouselShelfRenderer. The Related browse page puts its sections
     * directly under contents (no single/twoColumn tabs wrapper). Each
     * carousel's rows are either tracks or cards; empty carousels are dropped.
     */
    static List<RelatedShelf> parseRelated(JSONObject page) {
        List<RelatedShelf> shelves = new ArrayList<RelatedShelf>();
        JSONArray sections = null;
        try {
            JSONObject contents = page.getJSONObject("contents");
            JSONObject sectionList = contents.optJSONObject("sectionListRenderer");
            if (sectionList == null) {
                // Some layouts wrap the sections in the usual single-column
                // tabs; fall through to that shape when it is the one sent.
                sectionList = contents
                        .getJSONObject("singleColumnBrowseResultsRenderer")
                        .getJSONArray("tabs")
                        .getJSONObject(0)
                        .getJSONObject("tabRenderer")
                        .getJSONObject("content")
                        .getJSONObject("sectionListRenderer");
            }
            sections = sectionList.getJSONArray("contents");
        } catch (JSONException e) {
            YLog.w(TAG, "related: no sections: " + e);
            return shelves;
        }
        for (int s = 0; s < sections.length(); s++) {
            JSONObject section = sections.optJSONObject(s);
            if (section == null) {
                continue;
            }
            // A plain track shelf (an artist's Top songs) carries rows directly,
            // a carousel carries them or cards under a header.
            JSONObject trackShelf = section.optJSONObject("musicShelfRenderer");
            JSONObject carousel = section.optJSONObject("musicCarouselShelfRenderer");
            String title = null;
            JSONArray items = null;
            if (trackShelf != null) {
                title = textOf(trackShelf.optJSONObject("title"));
                items = trackShelf.optJSONArray("contents");
            } else if (carousel != null) {
                JSONObject header = carousel.optJSONObject("header");
                JSONObject shelfHeader = header != null
                        ? header.optJSONObject("musicCarouselShelfBasicHeaderRenderer") : null;
                if (shelfHeader != null) {
                    title = textOf(shelfHeader.optJSONObject("title"));
                }
                items = carousel.optJSONArray("contents");
            }
            if (items == null) {
                continue;
            }
            RelatedShelf shelf = new RelatedShelf(title != null ? title : "");
            if (items != null) {
                for (int i = 0; i < items.length(); i++) {
                    JSONObject wrapper = items.optJSONObject(i);
                    if (wrapper == null) {
                        continue;
                    }
                    JSONObject row = wrapper.optJSONObject("musicResponsiveListItemRenderer");
                    if (row != null) {
                        Track track = parseResponsiveListItem(row);
                        if (track != null) {
                            shelf.tracks.add(track);
                        }
                        continue;
                    }
                    JSONObject twoRow = wrapper.optJSONObject("musicTwoRowItemRenderer");
                    if (twoRow != null) {
                        MixCard card = parseMixCard(twoRow);
                        if (card != null) {
                            shelf.cards.add(card);
                        }
                    }
                }
            }
            if (!shelf.isEmpty()) {
                shelves.add(shelf);
            }
        }
        return shelves;
    }

    // ---------------------------------------------------------------- artist

    /**
     * An artist page: header (name, subscriber/listener line, radio seed) plus
     * content shelves — the Top songs track shelf and the Albums / Singles /
     * Videos / Featured-on carousels. Track shelves play, card shelves open the
     * album/playlist/artist. Shelf layout is shared with Related: one kind
     * per shelf.
     */
    public static final class ArtistPage {
        public String title;
        /** Subscribers or monthly listeners line, as YTM states it. */
        public String subtitle;
        /** Radio seed playlist id ("RDEM..." / "RDAMVM..."), when offered. */
        public String radioPlaylistId;
        /** Channel id of the artist's subscribe button, when offered. */
        public String channelId;
        public String description;
        public final List<RelatedShelf> shelves = new ArrayList<RelatedShelf>();
    }

    /**
     * Fetches an artist page by its browse id (UC... or MPLA...): one browse
     * call, header from musicImmersiveHeaderRenderer (or the visual header on
     * some layouts) and shelves from the section list. Guest WEB_REMIX.
     */
    public static ArtistPage artist(String browseId) throws IOException {
        if (browseId == null || browseId.isEmpty()) {
            throw new IOException("artist: empty browse id");
        }
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", browseId);
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            ArtistPage page = parseArtist(response);
            YLog.i(TAG, "artist " + browseId + " -> " + page.shelves.size() + " shelves");
            return page;
        } catch (JSONException e) {
            throw new IOException("Artist parse failed", e);
        }
    }

    /**
     * Pure artist parser: header plus shelves. The header is the immersive or
     * visual header renderer; the shelves reuse the Related carousel parser,
     * which already handles both track rows and collection cards.
     */
    static ArtistPage parseArtist(JSONObject page) {
        ArtistPage artist = new ArtistPage();
        JSONObject header = findObjectByKey(page, "musicImmersiveHeaderRenderer", 0);
        if (header == null) {
            header = findObjectByKey(page, "musicVisualHeaderRenderer", 0);
        }
        if (header != null) {
            artist.title = textOf(header.optJSONObject("title"));
            String listeners = textOf(header.optJSONObject("monthlyListenerCount"));
            if (listeners == null || listeners.isEmpty()) {
                listeners = textOf(header.optJSONObject("secondSubtitle"));
            }
            artist.subtitle = listeners;
            JSONObject radio = header.optJSONObject("startRadioButton");
            JSONObject button = radio != null ? radio.optJSONObject("buttonRenderer") : null;
            JSONObject nav = button != null ? button.optJSONObject("navigationEndpoint") : null;
            JSONObject watch = nav != null ? nav.optJSONObject("watchEndpoint") : null;
            artist.radioPlaylistId = watch != null ? watch.optString("playlistId", null) : null;
            artist.description = textOf(header.optJSONObject("description"));
        }
        JSONObject subscribe = findObjectByKey(page, "subscribeButtonRenderer", 0);
        if (subscribe != null) {
            artist.channelId = subscribe.optString("channelId", null);
        }
        artist.shelves.addAll(parseRelated(page));
        return artist;
    }

    // ---------------------------------------------------------------- explore

    /** One mood/genre button: its label, stripe color and the category params. */
    public static final class MoodButton {
        public final String title;
        public final long stripeColor;
        /** browseEndpoint params for FEmusic_moods_and_genres_category. */
        public final String params;

        MoodButton(String title, long stripeColor, String params) {
            this.title = title;
            this.stripeColor = stripeColor;
            this.params = params;
        }
    }

    /** One group of mood/genre buttons (a grid section of the Explore page). */
    public static final class MoodGroup {
        public final List<MoodButton> buttons = new ArrayList<MoodButton>();
    }

    /**
     * Moods and genres: the Explore page's navigation buttons, grouped by its
     * grid sections. Guest WEB_REMIX; a geo-blocked answer (the "isn't
     * available in your country" message) yields an empty list.
     */
    public static List<MoodGroup> moods() throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", "FEmusic_moods_and_genres");
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            List<MoodGroup> groups = parseMoods(response);
            YLog.i(TAG, "moods -> " + groups.size() + " groups");
            return groups;
        } catch (JSONException e) {
            throw new IOException("Moods parse failed", e);
        }
    }

    /**
     * Pure moods parser: singleColumnBrowseResultsRenderer -> tabs[0] ->
     * sectionListRenderer -> contents[*].gridRenderer.items[*]
     * .musicNavigationButtonRenderer. One grid = one group.
     */
    static List<MoodGroup> parseMoods(JSONObject page) {
        List<MoodGroup> groups = new ArrayList<MoodGroup>();
        JSONArray sections = sectionListContents(page);
        if (sections == null) {
            return groups;
        }
        for (int s = 0; s < sections.length(); s++) {
            JSONObject section = sections.optJSONObject(s);
            JSONObject grid = section != null ? section.optJSONObject("gridRenderer") : null;
            JSONArray items = grid != null ? grid.optJSONArray("items") : null;
            if (items == null) {
                continue;
            }
            MoodGroup group = new MoodGroup();
            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.optJSONObject(i);
                JSONObject button = item != null
                        ? item.optJSONObject("musicNavigationButtonRenderer") : null;
                MoodButton parsed = parseMoodButton(button);
                if (parsed != null) {
                    group.buttons.add(parsed);
                }
            }
            if (!group.buttons.isEmpty()) {
                groups.add(group);
            }
        }
        return groups;
    }

    private static MoodButton parseMoodButton(JSONObject button) {
        if (button == null) {
            return null;
        }
        String title = textOf(button.optJSONObject("buttonText"));
        if (title == null || title.isEmpty()) {
            return null;
        }
        long color = button.optJSONObject("solid") != null
                ? button.getJSONObject("solid").optLong("leftStripeColor", 0) : 0;
        JSONObject click = button.optJSONObject("clickCommand");
        JSONObject browse = click != null ? click.optJSONObject("browseEndpoint") : null;
        String params = browse != null ? browse.optString("params", null) : null;
        if (params == null || params.isEmpty()) {
            return null;
        }
        return new MoodButton(title, color, params);
    }

    /** One mood/genre page: its title and content shelves (playlists/albums). */
    public static final class MoodPage {
        public String title;
        public final List<RelatedShelf> shelves = new ArrayList<RelatedShelf>();
    }

    /**
     * One mood/genre category (FEmusic_moods_and_genres_category with the
     * button's params): its title and content shelves.
     */
    public static MoodPage mood(String params) throws IOException {
        if (params == null || params.isEmpty()) {
            throw new IOException("mood: empty params");
        }
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", "FEmusic_moods_and_genres_category");
            body.put("params", params);
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            MoodPage page = new MoodPage();
            JSONObject header = findObjectByKey(response, "musicHeaderRenderer", 0);
            if (header == null) {
                header = findObjectByKey(response, "musicImmersiveHeaderRenderer", 0);
            }
            page.title = header != null ? textOf(header.optJSONObject("title")) : null;
            page.shelves.addAll(parseRelated(response));
            YLog.i(TAG, "mood -> " + page.shelves.size() + " shelves");
            return page;
        } catch (JSONException e) {
            throw new IOException("Mood page parse failed", e);
        }
    }

    /** Charts for a country: top songs, chart playlists and top artists. */
    public static final class Charts {
        public final List<Track> top = new ArrayList<Track>();
        public final List<MixCard> playlists = new ArrayList<MixCard>();
        public final List<MixCard> artists = new ArrayList<MixCard>();
    }

    /**
     * Charts for the country code (gl, e.g. "US"), or the global charts where
     * YouTube Music has none for it. Guest WEB_REMIX.
     */
    public static Charts charts(String countryCode) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", "FEmusic_charts");
            body.put("params", "sgYPRkVtdXNpY19leHBsb3Jl");
            JSONObject formData = new JSONObject();
            JSONArray selected = new JSONArray();
            selected.put(countryCode != null && !countryCode.isEmpty() ? countryCode : "US");
            formData.put("selectedValues", selected);
            body.put("formData", formData);
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            Charts charts = parseCharts(response);
            YLog.i(TAG, "charts -> top " + charts.top.size() + ", playlists "
                    + charts.playlists.size() + ", artists " + charts.artists.size());
            return charts;
        } catch (JSONException e) {
            throw new IOException("Charts parse failed", e);
        }
    }

    /**
     * Pure charts parser: the carousels. Track rows (responsive) become top
     * songs or artists, card rows (twoRow) become chart playlists/genres.
     */
    static Charts parseCharts(JSONObject page) {
        Charts charts = new Charts();
        JSONArray sections = sectionListContents(page);
        if (sections == null) {
            return charts;
        }
        for (int s = 0; s < sections.length(); s++) {
            JSONObject section = sections.optJSONObject(s);
            JSONObject carousel = section != null
                    ? section.optJSONObject("musicCarouselShelfRenderer") : null;
            if (carousel == null) {
                continue;
            }
            JSONArray items = carousel.optJSONArray("contents");
            if (items == null) {
                continue;
            }
            for (int i = 0; i < items.length(); i++) {
                JSONObject wrapper = items.optJSONObject(i);
                if (wrapper == null) {
                    continue;
                }
                JSONObject twoRow = wrapper.optJSONObject("musicTwoRowItemRenderer");
                if (twoRow != null) {
                    MixCard card = parseMixCard(twoRow);
                    if (card != null) {
                        // Video/genre/playlist cards on the charts page.
                        charts.playlists.add(card);
                    }
                    continue;
                }
                JSONObject row = wrapper.optJSONObject("musicResponsiveListItemRenderer");
                if (row != null) {
                    Track track = parseResponsiveListItem(row);
                    if (track != null && charts.top.size() < 100) {
                        charts.top.add(track);
                    }
                }
            }
        }
        return charts;
    }

    /** New albums and singles (personalised when signed in). */
    public static List<MixCard> newReleases() throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", "FEmusic_new_releases_albums");
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            List<MixCard> cards = parseNewReleases(response);
            YLog.i(TAG, "new releases -> " + cards.size() + " cards");
            return cards;
        } catch (JSONException e) {
            throw new IOException("New releases parse failed", e);
        }
    }

    /** Pure new-releases parser: gridRenderer items as twoRow cards. */
    static List<MixCard> parseNewReleases(JSONObject page) {
        List<MixCard> cards = new ArrayList<MixCard>();
        JSONArray sections = sectionListContents(page);
        if (sections == null) {
            return cards;
        }
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (int s = 0; s < sections.length(); s++) {
            JSONObject section = sections.optJSONObject(s);
            JSONObject grid = section != null ? section.optJSONObject("gridRenderer") : null;
            JSONArray items = grid != null ? grid.optJSONArray("items") : null;
            if (items == null) {
                continue;
            }
            for (int i = 0; i < items.length(); i++) {
                JSONObject wrapper = items.optJSONObject(i);
                JSONObject twoRow = wrapper != null
                        ? wrapper.optJSONObject("musicTwoRowItemRenderer") : null;
                MixCard card = twoRow != null ? parseMixCard(twoRow) : null;
                if (card != null && card.browseId != null && seen.add(card.browseId)) {
                    cards.add(card);
                }
            }
        }
        return cards;
    }

    /** contents -> sectionListRenderer -> contents, single- or two-column tabs. */
    private static JSONArray sectionListContents(JSONObject page) {
        JSONObject contents = page.optJSONObject("contents");
        if (contents == null) {
            return null;
        }
        JSONObject sectionList = contents.optJSONObject("sectionListRenderer");
        if (sectionList != null) {
            return sectionList.optJSONArray("contents");
        }
        JSONObject single = contents.optJSONObject("singleColumnBrowseResultsRenderer");
        JSONArray tabs = single != null ? single.optJSONArray("tabs") : null;
        if (tabs == null || tabs.length() == 0) {
            return null;
        }
        JSONObject tab = tabs.optJSONObject(0);
        JSONObject renderer = tab != null ? tab.optJSONObject("tabRenderer") : null;
        JSONObject content = renderer != null ? renderer.optJSONObject("content") : null;
        sectionList = content != null ? content.optJSONObject("sectionListRenderer") : null;
        return sectionList != null ? sectionList.optJSONArray("contents") : null;
    }

    // ------------------------------------------------------------ music home

    /** One Home carousel: title plus mix/playlist cards (or songs). */
    public static final class MusicShelf {
        public final String title;
        public final List<MixCard> mixes = new ArrayList<MixCard>();

        MusicShelf(String title) {
            this.title = title;
        }
    }

    /** Home result: carousels plus an optional geo/user-facing notice. */
    public static final class MusicHome {
        public final List<MusicShelf> shelves;
        public final String notice;

        MusicHome(List<MusicShelf> shelves, String notice) {
            this.shelves = shelves;
            this.notice = notice;
        }
    }

    /** A YTM mix/playlist card (musicTwoRowItemRenderer with browseEndpoint). */
    public static final class MixCard {
        public final String title;
        public final String subtitle;
        public final String thumbnailUrl;
        public final String browseId;
        public final String params;
        public final String duration;

        MixCard(String title, String subtitle, String thumbnailUrl,
                String browseId, String params) {
            this(title, subtitle, thumbnailUrl, browseId, params, null);
        }

        MixCard(String title, String subtitle, String thumbnailUrl,
                String browseId, String params, String duration) {
            this.title = title;
            this.subtitle = subtitle;
            this.thumbnailUrl = thumbnailUrl;
            this.browseId = browseId;
            this.params = params;
            this.duration = duration;
        }
    }

    /** Fetches FEmusic_home and parses its carousels. */
    public static MusicHome musicHome() throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", "FEmusic_home");
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            List<MusicShelf> shelves = parseMusicHome(response);
            String notice = shelves.isEmpty() ? musicNotice(response) : null;
            return new MusicHome(shelves, notice);
        } catch (JSONException e) {
            throw new IOException("Music home parse failed", e);
        }
    }

    /**
     * YTM answers with a messageRenderer ("YouTube Music isn't available in
     * your country...") where carousels would be.
     */
    static String musicNotice(JSONObject response) {
        JSONObject message = findMessageRenderer(response, 0);
        if (message == null) {
            return null;
        }
        String text = textOf(message.optJSONObject("text"));
        return text != null && !text.isEmpty() ? text : null;
    }

    private static JSONObject findMessageRenderer(JSONObject node, int depth) {
        if (node == null || depth > 12) {
            return null;
        }
        JSONObject message = node.optJSONObject("messageRenderer");
        if (message != null) {
            return message;
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            JSONObject found = null;
            if (child instanceof JSONObject) {
                found = findMessageRenderer((JSONObject) child, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length() && found == null; i++) {
                    found = findMessageRenderer(array.optJSONObject(i), depth + 1);
                }
            }
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    /**
     * Pure FEmusic_home parser: singleColumnBrowseResultsRenderer -> tabs[0]
     * -> sectionListRenderer -> contents[*] -> musicCarouselShelfRenderer
     * (header title + musicTwoRowItemRenderer cards).
     */
    public static List<MusicShelf> parseMusicHome(JSONObject response) {
        List<MusicShelf> shelves = new ArrayList<MusicShelf>();
        JSONArray sections = null;
        try {
            sections = response
                    .getJSONObject("contents")
                    .getJSONObject("singleColumnBrowseResultsRenderer")
                    .getJSONArray("tabs")
                    .getJSONObject(0)
                    .getJSONObject("tabRenderer")
                    .getJSONObject("content")
                    .getJSONObject("sectionListRenderer")
                    .getJSONArray("contents");
        } catch (JSONException e) {
            YLog.w(TAG, "music home: no sections: " + e);
            return shelves;
        }
        for (int s = 0; s < sections.length(); s++) {
            JSONObject section = sections.optJSONObject(s);
            JSONObject carousel = section != null
                    ? section.optJSONObject("musicCarouselShelfRenderer") : null;
            if (carousel == null) {
                continue;
            }
            String title = null;
            JSONObject header = carousel.optJSONObject("header");
            JSONObject shelfHeader = header != null
                    ? header.optJSONObject("musicCarouselShelfBasicHeaderRenderer") : null;
            if (shelfHeader != null) {
                title = textOf(shelfHeader.optJSONObject("title"));
            }
            MusicShelf shelf = new MusicShelf(title != null ? title : "");
            JSONArray items = carousel.optJSONArray("contents");
            if (items != null) {
                for (int i = 0; i < items.length(); i++) {
                    JSONObject wrapper = items.optJSONObject(i);
                    JSONObject twoRow = wrapper != null
                            ? wrapper.optJSONObject("musicTwoRowItemRenderer") : null;
                    if (twoRow == null) {
                        continue;
                    }
                    MixCard card = parseMixCard(twoRow);
                    if (card != null) {
                        shelf.mixes.add(card);
                    }
                }
            }
            if (!shelf.mixes.isEmpty()) {
                shelves.add(shelf);
            }
        }
        YLog.i(TAG, "music home -> " + shelves.size() + " shelves");
        return shelves;
    }

    private static MixCard parseMixCard(JSONObject twoRow) {
        JSONObject nav = twoRow.optJSONObject("navigationEndpoint");
        JSONObject browse = nav != null ? nav.optJSONObject("browseEndpoint") : null;
        if (browse == null) {
            return null;
        }
        String browseId = browse.optString("browseId", null);
        if (browseId == null || browseId.isEmpty()) {
            return null;
        }
        String title = textOf(twoRow.optJSONObject("title"));
        String subtitle = textOf(twoRow.optJSONObject("subtitle"));
        String thumb = null;
        JSONObject thumbRenderer = twoRow.optJSONObject("thumbnailRenderer");
        JSONObject musicThumb = thumbRenderer != null
                ? thumbRenderer.optJSONObject("musicThumbnailRenderer") : null;
        if (musicThumb != null) {
            thumb = largestThumb(musicThumb.optJSONObject("thumbnail"));
        }
        String duration = trailingDuration(subtitle);
        if (duration != null) {
            subtitle = subtitle.trim()
                    .substring(0, subtitle.trim().length() - duration.length())
                    .replaceAll("[\\s•·]+$", "");
        } else {
            duration = badgeDuration(thumbRenderer);
        }
        return new MixCard(title, subtitle, thumb, browseId,
                browse.optString("params", null), duration);
    }

    /**
     * Playlists of the signed-in YTM library. Tries the dedicated playlists
     * tab first, then the library landing page (its carousels also carry
     * playlist cards). Only VL* browse ids are kept.
     */
    public static List<MixCard> libraryPlaylists() throws IOException {
        List<MixCard> cards = new ArrayList<MixCard>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (String browseId : new String[]{"FEmusic_liked_playlists",
                "FEmusic_library_landing"}) {
            try {
                JSONObject body = new JSONObject();
                body.put("browseId", browseId);
                JSONObject response = InnerTube.get()
                        .call(InnerTubeClients.MUSIC, "browse", body);
                collectPlaylistCards(response, cards, seen, 0);
                Set<String> usedTokens = new HashSet<String>();
                String token = musicListNextToken(response);
                int pages = 1;
                while (token != null && usedTokens.add(token)
                        && pages < MAX_CONTINUATION_PAGES) {
                    JSONObject next = musicBrowseContinuation(token);
                    int before = cards.size();
                    collectPlaylistCards(next, cards, seen, 0);
                    if (cards.size() == before) {
                        break; // repeated/empty page: no more items to load
                    }
                    token = musicContinuationNextToken(next);
                    pages++;
                }
                YLog.i(TAG, "library " + browseId + " -> " + cards.size()
                        + " cards (" + pages + " pages)");
                if (cards.isEmpty()) {
                    YLog.i(TAG, "library " + browseId + " notice: "
                            + musicNotice(response));
                }
            } catch (Exception e) {
                YLog.w(TAG, "library " + browseId + " failed: " + e);
            }
            if (!cards.isEmpty()) {
                break;
            }
        }
        return cards;
    }

    private static void collectPlaylistCards(JSONObject node, List<MixCard> cards,
                                             java.util.Set<String> seen, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject twoRow = node.optJSONObject("musicTwoRowItemRenderer");
        if (twoRow != null) {
            MixCard card = parseMixCard(twoRow);
            if (card != null && card.browseId.startsWith("VL")
                    && seen.add(card.browseId)) {
                cards.add(card);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectPlaylistCards((JSONObject) child, cards, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectPlaylistCards(array.optJSONObject(i), cards, seen, depth + 1);
                }
            }
        }
    }

    /**
     * Playlists of the signed-in TV library (FEplaylist_aggregation), the
     * path the reference uses. Items are gridPlaylistRenderer entries.
     */
    public static List<MixCard> tvLibraryPlaylists() throws IOException {
        List<MixCard> cards = new ArrayList<MixCard>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    "FEplaylist_aggregation", null);
            collectTvPlaylistCards(response, cards, seen, 0);
            Set<String> usedTokens = new HashSet<String>();
            String token = tvNextToken(response);
            int pages = 1;
            while (token != null && usedTokens.add(token)
                    && pages < MAX_CONTINUATION_PAGES) {
                JSONObject next = browseContinuation(InnerTubeClients.TVHTML5, token);
                int before = cards.size();
                collectTvPlaylistCards(next, cards, seen, 0);
                if (cards.size() == before) {
                    break; // repeated/empty page: no more items to load
                }
                token = tvNextToken(next);
                pages++;
            }
            YLog.i(TAG, "tv playlists -> " + cards.size() + " (" + pages + " pages)");
            return cards;
        } catch (JSONException e) {
            throw new IOException("TV playlists parse failed", e);
        }
    }

    private static void collectTvPlaylistCards(JSONObject node, List<MixCard> cards,
                                               java.util.Set<String> seen, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject item = firstObject(node, "gridPlaylistRenderer", "playlistRenderer",
                "compactPlaylistRenderer", "pivotPlaylistRenderer");
        if (item != null) {
            String playlistId = item.optString("playlistId", null);
            if (playlistId != null && !playlistId.isEmpty() && seen.add("VL" + playlistId)) {
                String title = textOf(item.optJSONObject("title"));
                String count = textOf(item.optJSONObject("videoCountText"));
                if (count == null) {
                    count = textOf(item.optJSONObject("videoCountShortText"));
                }
                cards.add(new MixCard(title != null ? title : playlistId, count,
                        tvThumb(item), "VL" + playlistId, null));
            }
        }
        JSONObject tile = node.optJSONObject("tileRenderer");
        if (tile != null) {
            MixCard card = tilePlaylistCard(tile);
            if (card != null && seen.add(card.browseId)) {
                cards.add(card);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectTvPlaylistCards((JSONObject) child, cards, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectTvPlaylistCards(array.optJSONObject(i), cards, seen, depth + 1);
                }
            }
        }
    }

    /** A YT TV tile: Watch later / Liked videos and other library playlists. */
    private static MixCard tilePlaylistCard(JSONObject tile) {
        JSONObject command = tile.optJSONObject("onSelectCommand");
        JSONObject browse = command != null
                ? command.optJSONObject("browseEndpoint") : null;
        if (browse == null) {
            return null;
        }
        String browseId = browse.optString("browseId", null);
        if (browseId == null || !browseId.startsWith("VL")) {
            return null;
        }
        JSONObject metadata = tile.optJSONObject("metadata");
        JSONObject md = metadata != null
                ? metadata.optJSONObject("tileMetadataRenderer") : null;
        String title = md != null ? textOf(md.optJSONObject("title")) : null;
        StringBuilder subtitle = new StringBuilder();
        JSONArray lines = md != null ? md.optJSONArray("lines") : null;
        if (lines != null) {
            for (int i = 0; i < lines.length(); i++) {
                JSONObject line = lines.optJSONObject(i);
                JSONObject lineRenderer = line != null
                        ? line.optJSONObject("lineRenderer") : null;
                JSONArray items = lineRenderer != null
                        ? lineRenderer.optJSONArray("items") : null;
                if (items == null) {
                    continue;
                }
                for (int j = 0; j < items.length(); j++) {
                    JSONObject item = items.optJSONObject(j);
                    JSONObject lineItem = item != null
                            ? item.optJSONObject("lineItemRenderer") : null;
                    String text = lineItem != null
                            ? textOf(lineItem.optJSONObject("text")) : null;
                    if (text == null || text.trim().length() < 2) {
                        continue;
                    }
                    if (subtitle.length() > 0) {
                        subtitle.append(" · ");
                    }
                    subtitle.append(text.trim());
                }
            }
        }
        JSONObject header = tile.optJSONObject("header");
        JSONObject tileHeader = header != null
                ? header.optJSONObject("tileHeaderRenderer") : null;
        String thumb = tileHeader != null
                ? largestThumb(tileHeader.optJSONObject("thumbnail")) : null;
        return new MixCard(title != null ? title : browseId,
                subtitle.length() > 0 ? subtitle.toString() : null,
                thumb, browseId, null);
    }

    private static JSONObject firstObject(JSONObject node, String... keys) {
        for (String key : keys) {
            JSONObject value = node.optJSONObject(key);
            if (value != null) {
                return value;
            }
        }
        return null;
    }

    private static String tvThumb(JSONObject item) {
        String thumb = largestThumb(item.optJSONObject("thumbnail"));
        if (thumb != null) {
            return thumb;
        }
        JSONArray direct = item.optJSONArray("thumbnails");
        if (direct != null && direct.length() > 0) {
            return direct.optJSONObject(direct.length() - 1).optString("url", null);
        }
        JSONObject renderer = item.optJSONObject("thumbnailRenderer");
        JSONObject music = renderer != null
                ? renderer.optJSONObject("musicThumbnailRenderer") : null;
        return music != null ? largestThumb(music.optJSONObject("thumbnail")) : null;
    }

    // ---------------------------------------------------- continuation helpers

    /**
     * Token of a continuation item in the modern layouts
     * (continuationItemRenderer.continuationEndpoint.continuationCommand.token
     * or the "More" button command form).
     */
    static String tokenFromContinuationItem(JSONObject item) {
        if (item == null) {
            return null;
        }
        JSONObject renderer = item.optJSONObject("continuationItemRenderer");
        if (renderer == null) {
            return null;
        }
        String token = tokenFromContinuationEndpoint(
                renderer.optJSONObject("continuationEndpoint"));
        if (token != null) {
            return token;
        }
        JSONObject button = renderer.optJSONObject("button");
        JSONObject buttonRenderer = button != null
                ? button.optJSONObject("buttonRenderer") : null;
        return buttonRenderer != null
                ? tokenFromContinuationEndpoint(buttonRenderer.optJSONObject("command"))
                : null;
    }

    private static String tokenFromContinuationEndpoint(JSONObject endpoint) {
        if (endpoint == null) {
            return null;
        }
        JSONObject command = endpoint.optJSONObject("continuationCommand");
        if (command == null) {
            return null;
        }
        String token = command.optString("token", null);
        return token != null && !token.isEmpty() ? token : null;
    }

    /** Legacy nextContinuationData / modern continuationCommand entries. */
    static String tokenFromContinuationArray(JSONArray continuations) {
        if (continuations == null) {
            return null;
        }
        for (int i = 0; i < continuations.length(); i++) {
            JSONObject entry = continuations.optJSONObject(i);
            if (entry == null) {
                continue;
            }
            JSONObject next = entry.optJSONObject("nextContinuationData");
            if (next != null) {
                String token = next.optString("continuation", null);
                if (token != null && !token.isEmpty()) {
                    return token;
                }
            }
            String token = tokenFromContinuationEndpoint(entry);
            if (token != null) {
                return token;
            }
        }
        return null;
    }

    /** Trailing continuationItemRenderer inside a list of items. */
    static String tokenFromItems(JSONArray items) {
        if (items == null) {
            return null;
        }
        for (int i = items.length() - 1; i >= 0; i--) {
            String token = tokenFromContinuationItem(items.optJSONObject(i));
            if (token != null) {
                return token;
            }
        }
        return null;
    }

    private static String listToken(JSONObject container, JSONArray items) {
        if (container == null) {
            return null;
        }
        String token = tokenFromContinuationArray(
                container.optJSONArray("continuations"));
        if (token != null) {
            return token;
        }
        return tokenFromItems(items);
    }

    static JSONObject findObjectByKey(Object node, String key, int depth) {
        if (node == null || depth > 16) {
            return null;
        }
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject found = object.optJSONObject(key);
            if (found != null) {
                return found;
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                Object child = object.opt(keys.next());
                if (child instanceof JSONObject || child instanceof JSONArray) {
                    found = findObjectByKey(child, key, depth + 1);
                    if (found != null) {
                        return found;
                    }
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findObjectByKey(array.opt(i), key, depth + 1);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /** continuationItems of a web/modern append/reload response action. */
    static JSONArray actionContinuationItems(JSONObject response) {
        JSONObject action = findObjectByKey(response,
                "appendContinuationItemsAction", 0);
        if (action == null) {
            JSONObject reload = findObjectByKey(response,
                    "reloadContinuationItemsCommand", 0);
            if (reload != null && !"RELOAD_CONTINUATION_SLOT_HEADER".equals(
                    reload.optString("slot", ""))) {
                action = reload;
            }
        }
        return action != null ? action.optJSONArray("continuationItems") : null;
    }

    /** tvSurfaceContentRenderer.content of the direct surface or selected tab. */
    private static JSONObject tvSurfaceContent(JSONObject response) {
        JSONObject container = surfaceContainer(response);
        JSONObject tvSurface = container != null
                ? container.optJSONObject("tvSurfaceContentRenderer") : null;
        return tvSurface != null ? tvSurface.optJSONObject("content") : null;
    }

    /** Next-page token owned by the page's grid/list container (not shelf rows). */
    private static String tvContentToken(JSONObject content) {
        if (content == null) {
            return null;
        }
        JSONObject playlistList = content.optJSONObject("playlistVideoListRenderer");
        if (playlistList != null) {
            String token = listToken(playlistList,
                    playlistList.optJSONArray("contents"));
            if (token != null) {
                return token;
            }
        }
        JSONObject twoColumn = content.optJSONObject("twoColumnRenderer");
        if (twoColumn != null) {
            JSONObject right = twoColumn.optJSONObject("rightColumn");
            JSONObject nested = right != null
                    ? right.optJSONObject("playlistVideoListRenderer") : null;
            if (nested == null) {
                nested = findObjectByKey(twoColumn, "playlistVideoListRenderer", 0);
            }
            if (nested != null) {
                String token = listToken(nested, nested.optJSONArray("contents"));
                if (token != null) {
                    return token;
                }
            }
        }
        JSONObject grid = content.optJSONObject("gridRenderer");
        if (grid != null) {
            String token = listToken(grid, grid.optJSONArray("items"));
            if (token != null) {
                return token;
            }
        }
        JSONObject sectionList = content.optJSONObject("sectionListRenderer");
        if (sectionList != null) {
            String token = tokenFromContinuationArray(
                    sectionList.optJSONArray("continuations"));
            if (token != null) {
                return token;
            }
            // Modern section list: trailing continuationItemRenderer in contents.
            token = tokenFromItems(sectionList.optJSONArray("contents"));
            if (token != null) {
                return token;
            }
        }
        return null;
    }

    /** Next-page token of a TV browse continuation response. */
    static String tvContinuationToken(JSONObject response) {
        JSONObject continuation = response.optJSONObject("continuationContents");
        if (continuation != null) {
            String[] keys = {"playlistVideoListContinuation", "gridContinuation",
                    "sectionListContinuation", "horizontalListContinuation",
                    "itemSectionContinuation"};
            for (String key : keys) {
                JSONObject node = continuation.optJSONObject(key);
                if (node == null) {
                    continue;
                }
                JSONArray items = node.optJSONArray("contents");
                if (items == null) {
                    items = node.optJSONArray("items");
                }
                String token = listToken(node, items);
                if (token != null) {
                    return token;
                }
            }
            JSONObject tvSurface = continuation.optJSONObject(
                    "tvSurfaceContentContinuation");
            if (tvSurface != null) {
                JSONObject content = tvSurface.optJSONObject("content");
                if (content != null) {
                    // content may be a grid/section holder or the renderer itself.
                    String token = tvContentToken(content);
                    if (token != null) {
                        return token;
                    }
                    JSONObject grid = content.optJSONObject("gridRenderer");
                    if (grid != null) {
                        token = listToken(grid, grid.optJSONArray("items"));
                        if (token != null) {
                            return token;
                        }
                    }
                    JSONObject sectionList = content.optJSONObject("sectionListRenderer");
                    if (sectionList != null) {
                        token = listToken(sectionList,
                                sectionList.optJSONArray("contents"));
                        if (token != null) {
                            return token;
                        }
                    }
                }
            }
        }
        JSONArray actionItems = actionContinuationItems(response);
        if (actionItems != null) {
            String token = tokenFromItems(actionItems);
            if (token != null) {
                return token;
            }
        }
        return null;
    }

    /** Next-page token for any TV list response (initial or continuation). */
    static String tvNextToken(JSONObject response) {
        if (response == null) {
            return null;
        }
        String token = tvContentToken(tvSurfaceContent(response));
        if (token != null) {
            return token;
        }
        return tvContinuationToken(response);
    }

    private static GridTab bindGridItems(JSONArray items) throws JSONException {
        JSONObject grid = new JSONObject();
        grid.put("items", items == null ? new JSONArray() : items);
        JSONObject wrapper = new JSONObject();
        JSONObject surfaceContent = new JSONObject();
        surfaceContent.put("content", new JSONObject().put("gridRenderer", grid));
        JSONObject container = new JSONObject();
        container.put("tvSurfaceContentRenderer", surfaceContent);
        wrapper.put("content", container);
        return PathBinder.bind(wrapper, GridTab.class);
    }

    /** Grid-continuation items of a TV account tab (legacy or modern). */
    static void collectAccountTabContinuation(JSONObject response,
            List<Track> tracks, Set<String> seen) throws JSONException {
        JSONArray items = actionContinuationItems(response);
        if (items == null) {
            JSONObject continuation = response.optJSONObject("continuationContents");
            if (continuation != null) {
                JSONObject grid = continuation.optJSONObject("gridContinuation");
                if (grid != null) {
                    items = grid.optJSONArray("items");
                }
                if (items == null) {
                    JSONObject tvSurface = continuation.optJSONObject(
                            "tvSurfaceContentContinuation");
                    JSONObject content = tvSurface != null
                            ? tvSurface.optJSONObject("content") : null;
                    JSONObject renderer = content != null
                            ? content.optJSONObject("gridRenderer") : null;
                    if (renderer != null) {
                        items = renderer.optJSONArray("items");
                    }
                }
            }
        }
        if (items == null) {
            return;
        }
        GridTab tab = bindGridItems(items);
        if (tab != null) {
            collectItems(tab.getItemWrappers(), tracks, seen);
        }
    }

    /** Section-continuation shelves of a TV channel/feed response. */
    static void collectSectionContinuation(JSONObject response,
            List<Track> tracks, Set<String> seen) throws JSONException {
        JSONArray contents = null;
        JSONObject continuation = response.optJSONObject("continuationContents");
        if (continuation != null) {
            JSONObject sectionList = continuation.optJSONObject(
                    "sectionListContinuation");
            if (sectionList != null) {
                contents = sectionList.optJSONArray("contents");
            }
        }
        if (contents == null) {
            contents = actionContinuationItems(response);
        }
        if (contents == null) {
            return;
        }
        JSONObject sectionList = new JSONObject();
        sectionList.put("contents", contents);
        JSONObject wrapper = new JSONObject();
        JSONObject surfaceContent = new JSONObject();
        surfaceContent.put("content", new JSONObject()
                .put("sectionListRenderer", sectionList));
        JSONObject container = new JSONObject();
        container.put("tvSurfaceContentRenderer", surfaceContent);
        wrapper.put("content", container);
        SectionTab tab = PathBinder.bind(wrapper, SectionTab.class);
        if (tab == null || tab.getSections() == null) {
            return;
        }
        SubscriptionFeed feed = new SubscriptionFeed();
        for (Section section : tab.getSections()) {
            parseSection(section, feed, seen);
        }
        tracks.addAll(feed.videos);
    }

    /** Next page of a YouTube Music browse response (WEB_REMIX client). */
    private static JSONObject musicBrowseContinuation(String token)
            throws IOException, JSONException {
        JSONObject body = new JSONObject();
        body.put("continuation", token);
        return InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
    }

    /** Track shelf of a music playlist/mix or album page. */
    private static JSONObject findMusicTrackShelf(JSONObject response) {
        JSONObject shelf = findMusicPlaylistShelf(response, 0);
        if (shelf != null) {
            return shelf;
        }
        JSONObject contents = response.optJSONObject("contents");
        JSONObject twoColumn = contents != null
                ? contents.optJSONObject("twoColumnBrowseResultsRenderer") : null;
        JSONObject secondary = twoColumn != null
                ? twoColumn.optJSONObject("secondaryContents") : null;
        JSONObject sectionList = secondary != null
                ? secondary.optJSONObject("sectionListRenderer") : null;
        JSONArray sections = sectionList != null
                ? sectionList.optJSONArray("contents") : null;
        if (sections != null) {
            for (int i = 0; i < sections.length(); i++) {
                JSONObject section = sections.optJSONObject(i);
                JSONObject albumShelf = section != null
                        ? section.optJSONObject("musicShelfRenderer") : null;
                if (albumShelf != null) {
                    return albumShelf;
                }
            }
        }
        return findObjectByKey(response, "musicShelfRenderer", 0);
    }

    /** Own continuation token of a music track shelf (not related lists). */
    static String musicShelfNextToken(JSONObject response) {
        if (response == null) {
            return null;
        }
        JSONObject shelf = findMusicTrackShelf(response);
        if (shelf == null) {
            return null;
        }
        return listToken(shelf, shelf.optJSONArray("contents"));
    }

    /** Own continuation token of a music library list (shelf/grid). */
    private static String musicListNextToken(JSONObject response) {
        JSONObject shelf = findObjectByKey(response, "musicShelfRenderer", 0);
        if (shelf == null) {
            shelf = findObjectByKey(response, "musicPlaylistShelfRenderer", 0);
        }
        if (shelf != null) {
            String token = listToken(shelf, shelf.optJSONArray("contents"));
            if (token != null) {
                return token;
            }
        }
        JSONObject grid = findObjectByKey(response, "gridRenderer", 0);
        if (grid != null) {
            return listToken(grid, grid.optJSONArray("items"));
        }
        return null;
    }

    /** Next-page token of a YouTube Music browse continuation response. */
    static String musicContinuationNextToken(JSONObject response) {
        if (response == null) {
            return null;
        }
        JSONArray actionItems = actionContinuationItems(response);
        if (actionItems != null) {
            String token = tokenFromItems(actionItems);
            if (token != null) {
                return token;
            }
        }
        JSONObject continuation = response.optJSONObject("continuationContents");
        if (continuation != null) {
            String[] keys = {"musicPlaylistShelfContinuation",
                    "musicShelfContinuation", "sectionListContinuation",
                    "gridContinuation"};
            for (String key : keys) {
                JSONObject node = continuation.optJSONObject(key);
                if (node == null) {
                    continue;
                }
                JSONArray items = node.optJSONArray("contents");
                if (items == null) {
                    items = node.optJSONArray("items");
                }
                String token = listToken(node, items);
                if (token != null) {
                    return token;
                }
            }
        }
        return null;
    }

    /** Collects musicResponsiveListItemRenderer entries from a continuation page. */
    private static void collectResponsiveTracksDeep(JSONObject node,
                                                    List<Track> tracks,
                                                    Set<String> seen, int depth) {
        if (node == null || depth > 14) {
            return;
        }
        JSONObject renderer = node.optJSONObject("musicResponsiveListItemRenderer");
        if (renderer != null) {
            Track track = parseResponsiveListItem(renderer);
            if (track != null && seen.add(track.videoId)) {
                tracks.add(track);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectResponsiveTracksDeep((JSONObject) child, tracks, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    JSONObject item = array.optJSONObject(i);
                    if (item != null) {
                        collectResponsiveTracksDeep(item, tracks, seen, depth + 1);
                    }
                }
            }
        }
    }

    /** Appends tracks of a music playlist/album continuation response. */
    static void collectMusicContinuation(JSONObject response, List<Track> tracks,
                                         Set<String> seen) {
        collectResponsiveTracksDeep(response, tracks, seen, 0);
    }

    /** Videos of one TV playlist (browse "VL" + playlistId), all pages. */
    public static List<Track> tvPlaylistVideos(String playlistId) throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    "VL" + playlistId, null);
            List<Track> tracks = new ArrayList<Track>();
            Set<String> seen = new HashSet<String>();
            collectPlaylistVideos(response, tracks, seen, 0);
            if (tracks.isEmpty()) {
                // Some layouts answer with the account-tab grid instead.
                tracks = parseAccountTab(response);
                for (Track track : tracks) {
                    if (track.videoId != null) {
                        seen.add(track.videoId);
                    }
                }
            }
            Set<String> usedTokens = new HashSet<String>();
            String token = tvNextToken(response);
            int pages = 1;
            while (token != null && usedTokens.add(token)
                    && pages < MAX_CONTINUATION_PAGES) {
                JSONObject next = browseContinuation(InnerTubeClients.TVHTML5, token);
                if (next == null) {
                    break;
                }
                int before = tracks.size();
                collectPlaylistVideos(next, tracks, seen, 0);
                if (tracks.size() == before) {
                    break; // repeated/empty page: no more items to load
                }
                token = tvNextToken(next);
                pages++;
            }
            YLog.i(TAG, "tv playlist " + playlistId + " -> " + tracks.size()
                    + " tracks (" + pages + " pages)");
            return tracks;
        } catch (JSONException e) {
            throw new IOException("TV playlist parse failed", e);
        }
    }

    /** Display name of a VL playlist/album page (TV browse, header title). */
    public static String tvPlaylistTitle(String playlistId) throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    "VL" + playlistId, null);
            String title = playlistHeaderTitle(response, 0);
            YLog.i(TAG, "tv playlist title " + playlistId + " -> " + title);
            return title;
        } catch (JSONException e) {
            throw new IOException("TV playlist title parse failed", e);
        }
    }

    /** First playlist header title in the page tree; layouts differ. */
    static String playlistHeaderTitle(JSONObject node, int depth) {
        if (node == null || depth > 16) {
            return null;
        }
        JSONObject header = firstObject(node, "musicResponsiveHeaderRenderer",
                "musicDetailHeaderRenderer", "musicPlaylistHeaderRenderer",
                "playlistHeaderRenderer", "musicImmersiveHeaderRenderer");
        if (header != null) {
            String title = textOf(header.optJSONObject("title"));
            if (title != null && !title.isEmpty()) {
                return title;
            }
        }
        JSONObject page = node.optJSONObject("pageHeaderRenderer");
        if (page != null) {
            String title = page.optString("pageTitle", null);
            if (title != null && !title.isEmpty()) {
                return title;
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                String title = playlistHeaderTitle((JSONObject) child, depth + 1);
                if (title != null) {
                    return title;
                }
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    String title = playlistHeaderTitle(array.optJSONObject(i), depth + 1);
                    if (title != null) {
                        return title;
                    }
                }
            }
        }
        return null;
    }

    static void collectPlaylistVideos(JSONObject node, List<Track> tracks,
                                      java.util.Set<String> seen, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject video = node.optJSONObject("playlistVideoRenderer");
        if (video != null) {
            String videoId = video.optString("videoId", null);
            if (videoId != null && !videoId.isEmpty() && seen.add(videoId)) {
                String author = textOf(video.optJSONObject("shortBylineText"));
                if (author == null) {
                    author = textOf(video.optJSONObject("longBylineText"));
                }
                tracks.add(new Track(videoId, textOf(video.optJSONObject("title")),
                        author, textOf(video.optJSONObject("lengthText")),
                        tvThumb(video)));
            }
        }
        JSONObject tile = node.optJSONObject("tileRenderer");
        if (tile != null) {
            Track track = playlistVideoFromTile(tile, seen);
            if (track != null) {
                tracks.add(track);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectPlaylistVideos((JSONObject) child, tracks, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectPlaylistVideos(array.optJSONObject(i), tracks, seen, depth + 1);
                }
            }
        }
    }

    /** One playlist row in the new TV vertical-list layout. */
    private static Track playlistVideoFromTile(JSONObject tile,
                                               java.util.Set<String> seen) {
        String contentType = tile.optString("contentType", null);
        if (contentType != null && !TileItem.CONTENT_TYPE_VIDEO.equals(contentType)) {
            return null; // shorts/playlist/channel tile inside the page tree
        }
        JSONObject command = tile.optJSONObject("onSelectCommand");
        JSONObject watch = command != null
                ? command.optJSONObject("watchEndpoint") : null;
        if (watch == null) {
            return null;
        }
        String watchPlaylistId = watch.optString("playlistId", null);
        if (watchPlaylistId != null && watchPlaylistId.startsWith("RD")) {
            return null; // mix/radio seed tile, not a playlist row
        }
        String videoId = watch.optString("videoId", null);
        if (videoId == null || videoId.isEmpty() || !seen.add(videoId)) {
            return null;
        }
        JSONObject metadata = tile.optJSONObject("metadata");
        JSONObject md = metadata != null
                ? metadata.optJSONObject("tileMetadataRenderer") : null;
        String title = md != null ? textOf(md.optJSONObject("title")) : null;
        String author = null;
        JSONArray lines = md != null ? md.optJSONArray("lines") : null;
        if (lines != null && lines.length() > 0) {
            JSONObject line = lines.optJSONObject(0);
            JSONObject lineRenderer = line != null
                    ? line.optJSONObject("lineRenderer") : null;
            JSONArray items = lineRenderer != null
                    ? lineRenderer.optJSONArray("items") : null;
            if (items != null && items.length() > 0) {
                JSONObject item = items.optJSONObject(0);
                JSONObject lineItem = item != null
                        ? item.optJSONObject("lineItemRenderer") : null;
                author = lineItem != null ? textOf(lineItem.optJSONObject("text")) : null;
            }
        }
        String duration = null;
        JSONObject header = tile.optJSONObject("header");
        JSONObject tileHeader = header != null
                ? header.optJSONObject("tileHeaderRenderer") : null;
        if (tileHeader != null) {
            JSONArray overlays = tileHeader.optJSONArray("thumbnailOverlays");
            if (overlays != null) {
                for (int i = 0; i < overlays.length(); i++) {
                    JSONObject overlay = overlays.optJSONObject(i);
                    JSONObject time = overlay != null
                            ? overlay.optJSONObject("thumbnailOverlayTimeStatusRenderer") : null;
                    if (time != null) {
                        duration = textOf(time.optJSONObject("text"));
                        break;
                    }
                }
            }
        }
        String thumb = tileHeader != null
                ? largestThumb(tileHeader.optJSONObject("thumbnail")) : null;
        return new Track(videoId, title, author, duration, thumb);
    }

    /** One account music mix: a watch endpoint with an RD playlist. */
    public static final class MusicMix {
        public final String title;
        public final String subtitle;
        public final String thumbnailUrl;
        public final String videoId;
        public final String playlistId;

        MusicMix(String title, String subtitle, String thumbnailUrl,
                 String videoId, String playlistId) {
            this.title = title;
            this.subtitle = subtitle;
            this.thumbnailUrl = thumbnailUrl;
            this.videoId = videoId;
            this.playlistId = playlistId;
        }
    }

    /** Account mixes from the TV Music section (FEtopics_music). */
    public static List<MusicMix> musicMixes() throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    "FEtopics_music", null);
            List<MusicMix> mixes = new ArrayList<MusicMix>();
            Set<String> seen = new HashSet<String>();
            collectMusicMixes(response, mixes, seen, 0);
            Set<String> usedTokens = new HashSet<String>();
            String token = tvNextToken(response);
            int pages = 1;
            while (token != null && usedTokens.add(token)
                    && pages < MAX_CONTINUATION_PAGES) {
                JSONObject next = browseContinuation(InnerTubeClients.TVHTML5, token);
                int before = mixes.size();
                collectMusicMixes(next, mixes, seen, 0);
                if (mixes.size() == before) {
                    break; // repeated/empty page: no more items to load
                }
                token = tvNextToken(next);
                pages++;
            }
            YLog.i(TAG, "music mixes -> " + mixes.size() + " (" + pages + " pages)");
            return mixes;
        } catch (JSONException e) {
            throw new IOException("music mixes parse failed", e);
        }
    }

    private static void collectMusicMixes(JSONObject node, List<MusicMix> mixes,
                                          Set<String> seen, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject tile = node.optJSONObject("tileRenderer");
        if (tile != null) {
            JSONObject command = tile.optJSONObject("onSelectCommand");
            JSONObject watch = command != null
                    ? command.optJSONObject("watchEndpoint") : null;
            String videoId = watch != null ? watch.optString("videoId", null) : null;
            String playlistId = watch != null
                    ? watch.optString("playlistId", null) : null;
            if (videoId != null && !videoId.isEmpty() && playlistId != null
                    && playlistId.startsWith("RD")
                    && seen.add(videoId + "|" + playlistId)) {
                JSONObject metadata = tile.optJSONObject("metadata");
                JSONObject md = metadata != null
                        ? metadata.optJSONObject("tileMetadataRenderer") : null;
                String title = md != null ? textOf(md.optJSONObject("title")) : null;
                String subtitle = null;
                JSONArray lines = md != null ? md.optJSONArray("lines") : null;
                if (lines != null && lines.length() > 0) {
                    JSONObject line = lines.optJSONObject(0);
                    JSONObject lineRenderer = line != null
                            ? line.optJSONObject("lineRenderer") : null;
                    JSONArray items = lineRenderer != null
                            ? lineRenderer.optJSONArray("items") : null;
                    if (items != null && items.length() > 0) {
                        JSONObject item = items.optJSONObject(0);
                        JSONObject lineItem = item != null
                                ? item.optJSONObject("lineItemRenderer") : null;
                        subtitle = lineItem != null
                                ? textOf(lineItem.optJSONObject("text")) : null;
                    }
                }
                JSONObject header = tile.optJSONObject("header");
                JSONObject tileHeader = header != null
                        ? header.optJSONObject("tileHeaderRenderer") : null;
                String thumb = tileHeader != null
                        ? largestThumb(tileHeader.optJSONObject("thumbnail")) : null;
                mixes.add(new MusicMix(title != null ? title : playlistId,
                        subtitle, thumb, videoId, playlistId));
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectMusicMixes((JSONObject) child, mixes, seen, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectMusicMixes(array.optJSONObject(i), mixes, seen, depth + 1);
                }
            }
        }
    }

    /** Adds a video to a TV playlist (Watch later, Liked videos, user lists). */
    public static void addToTvPlaylist(String playlistId, String videoId)
            throws IOException {
        editTvPlaylist(playlistId, "addedVideoId", videoId, "ACTION_ADD_VIDEO");
    }

    /** Removes a video from a TV playlist by its video id. */
    public static void removeFromTvPlaylist(String playlistId, String videoId)
            throws IOException {
        editTvPlaylist(playlistId, "removedVideoId", videoId,
                "ACTION_REMOVE_VIDEO_BY_VIDEO_ID");
    }

    /** Renames a TV playlist (ACTION_SET_PLAYLIST_NAME, field playlistName). */
    public static void renameTvPlaylist(String playlistId, String name)
            throws IOException {
        editTvPlaylist(playlistId, "playlistName", name,
                "ACTION_SET_PLAYLIST_NAME");
    }

    /** Sets a TV playlist's description (ACTION_SET_PLAYLIST_DESCRIPTION). */
    public static void setTvPlaylistDescription(String playlistId, String description)
            throws IOException {
        editTvPlaylist(playlistId, "playlistDescription",
                description != null ? description : "",
                "ACTION_SET_PLAYLIST_DESCRIPTION");
    }

    /**
     * Moves a playlist entry to just before another entry, or to the end.
     * {@code setVideoId} is the entry's own id in the playlist,
     * {@code beforeSetVideoId} the entry it goes before (null = to the end).
     */
    public static void moveInTvPlaylist(String playlistId, String setVideoId,
                                        String beforeSetVideoId) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("playlistId", playlistId);
            JSONObject action = new JSONObject();
            action.put("action", "ACTION_MOVE_VIDEO_BEFORE");
            action.put("setVideoId", setVideoId);
            if (beforeSetVideoId != null && !beforeSetVideoId.isEmpty()) {
                action.put("movedSetVideoIdSuccessor", beforeSetVideoId);
            }
            JSONArray actions = new JSONArray();
            actions.put(action);
            body.put("actions", actions);
            InnerTube.get().call(InnerTubeClients.TVHTML5, "browse/edit_playlist", body);
            YLog.i(TAG, "ACTION_MOVE_VIDEO_BEFORE " + setVideoId + " -> " + playlistId);
        } catch (JSONException e) {
            throw new IOException("playlist move failed", e);
        }
    }

    private static void editTvPlaylist(String playlistId, String field, String videoId,
                                       String action) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("playlistId", playlistId);
            JSONArray actions = new JSONArray();
            actions.put(new JSONObject().put(field, videoId).put("action", action));
            body.put("actions", actions);
            InnerTube.get().call(InnerTubeClients.TVHTML5, "browse/edit_playlist", body);
            YLog.i(TAG, action + " " + videoId + " -> " + playlistId);
        } catch (JSONException e) {
            throw new IOException("playlist edit failed", e);
        }
    }

    /** Fetches a mix/playlist or album page and returns all of its songs. */
    public static List<Track> musicPlaylist(String browseId, String params)
            throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("browseId", browseId);
            if (params != null && !params.isEmpty()) {
                body.put("params", params);
            }
            JSONObject response = InnerTube.get().call(InnerTubeClients.MUSIC, "browse", body);
            List<Track> tracks = parseMusicPlaylist(response);
            Set<String> seen = new HashSet<String>();
            for (Track track : tracks) {
                if (track.videoId != null) {
                    seen.add(track.videoId);
                }
            }
            Set<String> usedTokens = new HashSet<String>();
            String token = musicShelfNextToken(response);
            int pages = 1;
            while (token != null && usedTokens.add(token)
                    && pages < MAX_CONTINUATION_PAGES) {
                JSONObject next = musicBrowseContinuation(token);
                int before = tracks.size();
                collectMusicContinuation(next, tracks, seen);
                if (tracks.size() == before) {
                    break; // repeated/empty page: no more items to load
                }
                token = musicContinuationNextToken(next);
                pages++;
            }
            if (pages > 1) {
                YLog.i(TAG, "music playlist -> " + tracks.size() + " tracks ("
                        + pages + " pages)");
            }
            return tracks;
        } catch (JSONException e) {
            throw new IOException("Music playlist parse failed", e);
        }
    }

    /**
     * Pure mix parser: finds musicPlaylistShelfRenderer and turns its
     * musicResponsiveListItemRenderer entries into tracks. Album pages use a
     * plain musicShelfRenderer instead, so both shapes are collected here.
     */
    public static List<Track> parseMusicPlaylist(JSONObject response) {
        List<Track> tracks = new ArrayList<Track>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        JSONObject shelf = findMusicPlaylistShelf(response, 0);
        collectResponsiveTracks(shelf != null ? shelf.optJSONArray("contents") : null,
                tracks, seen);
        if (tracks.isEmpty()) {
            collectResponsiveTracksFromShelf(response, tracks, seen);
        }
        YLog.i(TAG, "music playlist -> " + tracks.size() + " tracks");
        return tracks;
    }

    private static void collectResponsiveTracks(JSONArray items,
                                                List<Track> tracks,
                                                java.util.Set<String> seen) {
        if (items == null) {
            return;
        }
        for (int i = 0; i < items.length(); i++) {
            JSONObject wrapper = items.optJSONObject(i);
            JSONObject renderer = wrapper != null
                    ? wrapper.optJSONObject("musicResponsiveListItemRenderer") : null;
            if (renderer == null) {
                continue;
            }
            Track track = parseResponsiveListItem(renderer);
            if (track != null && seen.add(track.videoId)) {
                tracks.add(track);
            }
        }
    }

    /**
     * Album pages (MPRE...) nest the playlist tracks under
     * twoColumnBrowseResultsRenderer.secondaryContents.
     */
    private static void collectResponsiveTracksFromShelf(JSONObject response,
                                                         List<Track> tracks,
                                                         java.util.Set<String> seen) {
        try {
            JSONObject contents = response.getJSONObject("contents");
            JSONObject twoColumn = contents.optJSONObject("twoColumnBrowseResultsRenderer");
            JSONObject secondary = twoColumn != null
                    ? twoColumn.optJSONObject("secondaryContents")
                    : null;
            JSONObject sectionList = secondary != null
                    ? secondary.optJSONObject("sectionListRenderer") : null;
            JSONArray sections = sectionList != null
                    ? sectionList.optJSONArray("contents") : null;
            if (sections == null) {
                return;
            }
            for (int s = 0; s < sections.length(); s++) {
                JSONObject section = sections.optJSONObject(s);
                JSONObject shelf = section != null
                        ? section.optJSONObject("musicShelfRenderer") : null;
                if (shelf != null) {
                    collectResponsiveTracks(shelf.optJSONArray("contents"),
                            tracks, seen);
                }
            }
        } catch (JSONException e) {
            YLog.w(TAG, "music album parse: " + e);
        }
    }

    private static JSONObject findMusicPlaylistShelf(Object node, int depth) {
        if (node == null || depth > 15) {
            return null;
        }
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject shelf = object.optJSONObject("musicPlaylistShelfRenderer");
            if (shelf != null) {
                return shelf;
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                JSONObject found = findMusicPlaylistShelf(object.opt(keys.next()), depth + 1);
                if (found != null) {
                    return found;
                }
            }
            return null;
        }
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findMusicPlaylistShelf(array.opt(i), depth + 1);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    // ----------------------------------------------------------- subscriptions

    /** A subscribed channel as TV renders it (MSC TileItem: open browse endpoint). */
    public static final class ChannelItem {
        public final String channelId;
        public final String params;
        public final String title;
        public final String thumbnailUrl;

        ChannelItem(String channelId, String params, String title, String thumbnailUrl) {
            this.channelId = channelId;
            this.params = params;
            this.title = title;
            this.thumbnailUrl = thumbnailUrl;
        }
    }

    /** Subscriptions surface: videos (when present) plus channel tiles. */
    public static final class SubscriptionFeed {
        public final List<Track> videos = new ArrayList<Track>();
        public final List<ChannelItem> channels = new ArrayList<ChannelItem>();
    }

    /** Fetches and parses FEsubscriptions with the TV client. */
    public static SubscriptionFeed subscriptionsFeed() throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5, "FEsubscriptions", null);
            return parseSubscriptions(response);
        } catch (JSONException e) {
            throw new IOException("Subscriptions parse failed", e);
        }
    }

    /**
     * Pure parser over one TV browse response, bound through the vendored
     * MediaServiceCore DTOs: GridTabList (channel tabs) + SectionTab (shelves
     * with tileRenderer/VideoItem entries).
     */
    public static SubscriptionFeed parseSubscriptions(JSONObject response) {
        SubscriptionFeed feed = new SubscriptionFeed();

        GridTabList tabList = PathBinder.bind(response, GridTabList.class);
        if (tabList != null && tabList.getTabs() != null) {
            // The TV grid sends some channels twice with byte-identical
            // (browseId, params) - verified on a captured feed (7 of 558
            // tabs). Without dedupe the same channel renders twice and
            // the channel count over-reports.
            java.util.Set<String> seenChannelTabs = new java.util.HashSet<String>();
            for (GridTab tab : tabList.getTabs()) {
                if (tab == null) {
                    continue;
                }
                String params = tab.getParams();
                if (params == null || params.isEmpty()) {
                    continue; // the "All" tab has no channel params
                }
                String browseId = tab.getBrowseId() != null ? tab.getBrowseId() : "FEsubscriptions";
                if (!seenChannelTabs.add(browseId + "|" + params)) {
                    continue;
                }
                String title = tab.getTitle();
                String thumb = firstThumbUrl(tab.getThumbnails());
                feed.channels.add(new ChannelItem(browseId, params, title, thumb));
            }
        }

        collectSections(response, feed, new java.util.HashSet<String>());
        YLog.i(TAG, "subscriptions -> " + feed.videos.size() + " videos, "
                + feed.channels.size() + " channels");
        return feed;
    }

    private static void parseSection(Section section, SubscriptionFeed feed,
                                     java.util.Set<String> seen) {
        parseSection(section, feed, seen, null);
    }

    private static void parseSection(Section section, SubscriptionFeed feed,
                                     java.util.Set<String> seen,
                                     TvSearchResult search) {
        if (section == null || section.getItemWrappers() == null) {
            return;
        }
        String sectionTitle = section.getTitle();
        for (ItemWrapper wrapper : section.getItemWrappers()) {
            Track track = trackFromItem(wrapper, sectionTitle, seen);
            if (track != null) {
                feed.videos.add(track);
            } else if (search != null) {
                MixCard card = cardFromItem(wrapper);
                if (card != null) {
                    if (card.browseId.startsWith("UC")) {
                        if (!containsCard(search.channels, card.browseId)) {
                            search.channels.add(card);
                        }
                    } else if (!containsCard(search.playlists, card.browseId)) {
                        search.playlists.add(card);
                    }
                }
            }
        }
    }

    private static boolean containsCard(List<MixCard> cards, String browseId) {
        for (MixCard card : cards) {
            if (card.browseId.equals(browseId)) {
                return true;
            }
        }
        return false;
    }

    /** Channel or playlist lockup from the TV search response. */
    private static MixCard cardFromItem(ItemWrapper wrapper) {
        if (wrapper == null) {
            return null;
        }
        LockupItem lockup = wrapper.getLockupItem();
        if (lockup == null || lockup.isVideo()) {
            return null;
        }
        String id = lockup.getContentId();
        if (id == null || id.isEmpty()) {
            return null;
        }
        String type = lockup.getContentType() != null ? lockup.getContentType() : "";
        String title = lockup.getTitle();
        String subtitle = lockup.getAuthor();
        String thumb = lockup.getThumbnailUrl();
        YLog.d(TAG, "search card: type=" + type + " id=" + id + " title=" + title);
        if (id.startsWith("UC") || type.contains("CHANNEL")) {
            return new MixCard(title, subtitle, thumb, id, null);
        }
        if (type.contains("PLAYLIST") || id.startsWith("VL") || id.startsWith("PL")) {
            String browseId = id.startsWith("VL") ? id : "VL" + id;
            return new MixCard(title, subtitle, thumb, browseId, null);
        }
        return null;
    }

    /** Converts one grid/shelf item into a Track, or null when not a video. */
    private static Track trackFromItem(ItemWrapper wrapper, String fallbackAuthor,
                                       java.util.Set<String> seen) {
        if (wrapper == null) {
            return null;
        }
        TileItem tile = wrapper.getTileItem();
        if (tile != null) {
            if (tile.isShorts() || tile.isLive() || tile.isUpcoming() || tile.isMovie()) {
                return null; // audio-only client: not tracks
            }
            String contentType = tile.getContentType();
            if (TileItem.CONTENT_TYPE_CHANNEL.equals(contentType)
                    || TileItem.CONTENT_TYPE_PLAYLIST.equals(contentType)
                    || TileItem.CONTENT_TYPE_SHORTS.equals(contentType)) {
                return null; // channel/playlist tile, not a playable row
            }
            String videoId = tile.getOnSelectVideoId();
            if (videoId == null || videoId.isEmpty()) {
                // Menu/contentId fallbacks describe the tile's menu or a
                // movie, not the tile itself. Only a VIDEO-typed tile may
                // fall back, where the menu Play id is its own video.
                if (!TileItem.CONTENT_TYPE_VIDEO.equals(contentType)) {
                    return null;
                }
                videoId = tile.getVideoId();
            }
            if (videoId == null || videoId.isEmpty() || !seen.add(videoId)) {
                return null;
            }
            String author = fallbackAuthor;
            if (author == null && tile.getMetadata() != null) {
                author = tile.getMetadata().getFirstLineItem();
            }
            return new Track(
                    videoId,
                    tile.getTitle(),
                    author,
                    tile.getBadgeText(),
                    firstThumbUrl(tile.getThumbnails()));
        }
        VideoItem video = wrapper.getVideoItem();
        if (video != null) {
            if (video.isLive() || video.isUpcoming() || video.isMovie()) {
                return null; // streams/premieres/movies are not tracks
            }
            String videoId = video.getVideoId();
            if (videoId == null || videoId.isEmpty() || !seen.add(videoId)) {
                return null;
            }
            CharSequence userName = video.getUserName();
            return new Track(
                    videoId,
                    video.getTitle(),
                    userName != null ? userName.toString() : null,
                    video.getLengthText(),
                    firstThumbUrl(video.getThumbnails()));
        }
        LockupItem lockup = wrapper.getLockupItem();
        if (lockup != null && lockup.isVideo()) {
            String videoId = lockup.getContentId();
            if (videoId == null || videoId.isEmpty() || !seen.add(videoId)) {
                return null;
            }
            String author = lockup.getAuthor();
            if (author == null) {
                author = fallbackAuthor;
            }
            return new Track(
                    videoId,
                    lockup.getTitle(),
                    author,
                    lockup.getDurationText(),
                    lockup.getThumbnailUrl());
        }
        return null;
    }

    private static String firstThumbUrl(List<Thumbnail> thumbnails) {
        return thumbnails != null && !thumbnails.isEmpty()
                ? thumbnails.get(thumbnails.size() - 1).getUrl() : null;
    }

    /** Tab renderer marked "selected", or the first tab. */
    private static JSONObject findSelectedTabRenderer(JSONObject response) {
        JSONArray tabs = findTabsArray(response);
        if (tabs == null) {
            return null;
        }
        JSONObject first = null;
        for (int i = 0; i < tabs.length(); i++) {
            JSONObject wrapper = tabs.optJSONObject(i);
            JSONObject tab = wrapper != null ? wrapper.optJSONObject("tabRenderer") : null;
            if (tab == null) {
                continue;
            }
            if (first == null) {
                first = tab;
            }
            if (tab.optBoolean("selected", false)) {
                return tab;
            }
        }
        return first;
    }

    private static JSONArray findTabsArray(JSONObject response) {
        JSONObject contents = response.optJSONObject("contents");
        JSONObject tvBrowse = contents != null
                ? contents.optJSONObject("tvBrowseRenderer") : null;
        JSONObject content = tvBrowse != null
                ? tvBrowse.optJSONObject("content") : null;
        JSONObject secondary = content != null
                ? content.optJSONObject("tvSecondaryNavRenderer") : null;
        JSONArray sections = secondary != null
                ? secondary.optJSONArray("sections") : null;
        JSONObject section = sections != null && sections.length() > 0
                && sections.optJSONObject(0) != null
                ? sections.optJSONObject(0).optJSONObject("tvSecondaryNavSectionRenderer")
                : null;
        return section != null ? section.optJSONArray("tabs") : null;
    }

    /**
     * Videos of one channel or artist. The TV page is the reference path;
     * when it returns no playable rows (artist pages carry browse ids that
     * the TV surface does not render the same way), fall back to the YTM
     * page whose headers and shelves CollectionActivity can already play.
     */
    public static List<Track> channelVideos(String channelId, String params)
            throws IOException {
        try {
            // TV channel page: browse the channel id itself (UC...). The
            // params select a tab when present.
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    channelId != null && !channelId.isEmpty()
                            ? channelId : "FEsubscriptions", params);
            List<Track> videos = new ArrayList<Track>(parseChannelFeed(response));
            if (!videos.isEmpty()) {
                Set<String> seen = new HashSet<String>();
                for (Track track : videos) {
                    if (track.videoId != null) {
                        seen.add(track.videoId);
                    }
                }
                Set<String> usedTokens = new HashSet<String>();
                String token = tvNextToken(response);
                int pages = 1;
                while (token != null && usedTokens.add(token)
                        && pages < MAX_CONTINUATION_PAGES) {
                    JSONObject next = browseContinuation(
                            InnerTubeClients.TVHTML5, token);
                    int before = videos.size();
                    collectSectionContinuation(next, videos, seen);
                    if (videos.size() == before) {
                        break; // repeated/empty page: no more items to load
                    }
                    token = tvNextToken(next);
                    pages++;
                }
                if (pages > 1) {
                    YLog.i(TAG, "channel feed -> " + videos.size()
                            + " videos (" + pages + " pages)");
                }
                return videos;
            }
        } catch (JSONException e) {
            YLog.w(TAG, "channel TV page failed, trying YTM: " + e);
        }
        if (channelId != null && !channelId.isEmpty()) {
            return musicPlaylist(channelId, params);
        }
        return new ArrayList<Track>();
    }

    /**
     * Binds SectionTab from either a direct TV surface browse response
     * (home) or one with a secondary-nav tab set (subscriptions, channel
     * feeds). MediaServiceCore paths: $.content.tvSurfaceContentRenderer
     * .content.sectionListRenderer.contents[*].shelfRenderer.
     */
    private static void collectSections(JSONObject response, SubscriptionFeed feed,
                                        java.util.Set<String> seen) {
        SectionTab sectionTab = bindSections(response);
        if (sectionTab == null || sectionTab.getSections() == null) {
            return;
        }
        for (Section section : sectionTab.getSections()) {
            parseSection(section, feed, seen);
        }
    }

    private static SectionTab bindSections(JSONObject response) {
        JSONObject container = surfaceContainer(response);
        if (container == null) {
            return null;
        }
        try {
            JSONObject wrapper = new JSONObject();
            wrapper.put("content", container);
            return PathBinder.bind(wrapper, SectionTab.class);
        } catch (JSONException e) {
            return null;
        }
    }

    /** tvBrowseRenderer.content, or the selected tab's content. */
    private static JSONObject surfaceContainer(JSONObject response) {
        JSONObject contents = response.optJSONObject("contents");
        JSONObject tvBrowse = contents != null
                ? contents.optJSONObject("tvBrowseRenderer") : null;
        JSONObject content = tvBrowse != null
                ? tvBrowse.optJSONObject("content") : null;
        if (content == null) {
            return null;
        }
        if (content.has("tvSurfaceContentRenderer")) {
            return content;
        }
        JSONObject selectedTab = findSelectedTabRenderer(response);
        return selectedTab != null ? selectedTab.optJSONObject("content") : null;
    }

    /** Home feed (browseId "default") as a flat video list. */
    public static List<Track> homeFeed() throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5, "default", null);
            return parseHome(response);
        } catch (JSONException e) {
            throw new IOException("Home parse failed", e);
        }
    }

    /**
     * TV home grouped by shelf. "default" is the TV home feed; YMusic-style
     * clients use FEwhat_to_watch, which is tried when the first is empty.
     */
    public static List<HomeShelf> homeShelves() throws IOException {
        IOException last = null;
        for (String browseId : new String[]{"default", "FEwhat_to_watch"}) {
            try {
                List<HomeShelf> shelves = parseHomeShelves(
                        browse(InnerTubeClients.TVHTML5, browseId, null));
                if (!shelves.isEmpty()) {
                    YLog.i(TAG, "home shelves from " + browseId + ": " + shelves.size());
                    return shelves;
                }
            } catch (IOException e) {
                last = e;
            }
        }
        if (last != null) {
            throw last;
        }
        return new ArrayList<HomeShelf>();
    }

    /** Pure shelf parser over one TV browse response. */
    public static List<HomeShelf> parseHomeShelves(JSONObject response) {
        List<HomeShelf> shelves = new ArrayList<HomeShelf>();
        SectionTab tab = bindSections(response);
        if (tab == null || tab.getSections() == null) {
            return shelves;
        }
        java.util.Set<String> seen = new java.util.HashSet<String>();
        for (Section section : tab.getSections()) {
            if (section == null || section.getItemWrappers() == null) {
                continue;
            }
            String title = section.getTitle();
            List<Track> tracks = new ArrayList<Track>();
            for (ItemWrapper wrapper : section.getItemWrappers()) {
                Track track = trackFromItem(wrapper, title, seen);
                if (track != null) {
                    tracks.add(track);
                }
            }
            if (!tracks.isEmpty()) {
                shelves.add(new HomeShelf(title != null ? title : "", tracks));
            }
        }
        return shelves;
    }

    /**
     * What Home should show: YTM mix carousels when reachable, otherwise the
     * TV recommendations feed as a flat list (geo-blocked YTM still leaves the
     * signed-in account's recommendations available). The notice (when any)
     * travels along so the view can show it above the fallback.
     */
    public static final class HomeSurface {
        public final MusicHome music;
        public final List<Track> fallbackVideos = new ArrayList<Track>();
        /** The TV feed grouped by its shelves (All hits, New releases, ...). */
        public final List<HomeShelf> fallbackShelves = new ArrayList<HomeShelf>();
        public final String notice;

        HomeSurface(MusicHome music, String notice) {
            this.music = music;
            this.notice = notice;
        }

        public boolean hasMusicShelves() {
            return music != null && music.notice == null && !music.shelves.isEmpty();
        }
    }

    /** One named TV shelf: its title and the videos it holds. */
    public static final class HomeShelf {
        public final String title;
        public final List<Track> tracks;

        public HomeShelf(String title, List<Track> tracks) {
            this.title = title;
            this.tracks = tracks;
        }
    }

    public static HomeSurface homeSurface() throws IOException {
        MusicHome music = musicHome();
        String notice = music != null ? music.notice : null;
        HomeSurface surface = new HomeSurface(music, notice);
        if (!surface.hasMusicShelves()) {
            try {
                for (HomeShelf shelf : homeShelves()) {
                    surface.fallbackShelves.add(shelf);
                    surface.fallbackVideos.addAll(shelf.tracks);
                }
            } catch (Exception e) {
                // TV fallback is best-effort; the notice (if any) still shows.
            }
        }
        YLog.i(TAG, "home surface -> music shelves: " + surface.hasMusicShelves()
                + ", fallback: " + surface.fallbackVideos.size() + " videos");
        return surface;
    }

    /** Pure Home parser over one TV browse response. */
    public static List<Track> parseHome(JSONObject response) {
        SubscriptionFeed feed = new SubscriptionFeed();
        collectSections(response, feed, new java.util.HashSet<String>());
        YLog.i(TAG, "home -> " + feed.videos.size() + " videos");
        return feed.videos;
    }

    /** Pure channel-feed parser (browse FEsubscriptions + channel params). */
    public static List<Track> parseChannelFeed(JSONObject response) {
        SubscriptionFeed feed = new SubscriptionFeed();
        collectSections(response, feed, new java.util.HashSet<String>());
        YLog.i(TAG, "channel feed -> " + feed.videos.size() + " videos");
        return feed.videos;
    }

    /** One YouTube account tab: a core surface (History, Watch later, ...)
     * or a saved playlist surfaced after the "Playlists" separator. */
    public static final class AccountTab {
        public final String title;
        public final String params;
        /** false for separators such as the "Playlists" label. */
        public final boolean selectable;

        public AccountTab(String title, String params, boolean selectable) {
            this.title = title;
            this.params = params;
            this.selectable = selectable;
        }
    }

    /** Account library (FEmy_youtube): tabs plus the selected tab's videos. */
    public static final class AccountLibrary {
        public final List<AccountTab> tabs = new ArrayList<AccountTab>();
        public final List<Track> selectedVideos = new ArrayList<Track>();
        public String selectedTitle;
    }

    /** Fetches the YouTube account library (requires sign-in, TV client). */
    public static AccountLibrary accountLibrary() throws IOException {
        try {
            return parseAccountLibrary(
                    browse(InnerTubeClients.TVHTML5, "FEmy_youtube", null));
        } catch (JSONException e) {
            throw new IOException("Account library parse failed", e);
        }
    }

    /**
     * Pure parser: tabs from the secondary nav (core surfaces then saved
     * playlists) and videos of whichever tab carries a grid (the selected
     * one). Works for both the root response and single-tab pages.
     */
    static AccountLibrary parseAccountLibrary(JSONObject response) {
        AccountLibrary library = new AccountLibrary();
        GridTabList tabList = PathBinder.bind(response, GridTabList.class);
        java.util.Set<String> seen = new java.util.HashSet<String>();
        if (tabList != null && tabList.getTabs() != null) {
            for (GridTab tab : tabList.getTabs()) {
                if (tab == null || tab.getTitle() == null) {
                    continue;
                }
                library.tabs.add(new AccountTab(tab.getTitle(), tab.getParams(),
                        !tab.isUnselectable()));
                collectItems(tab.getItemWrappers(), library.selectedVideos, seen);
                if (!library.selectedVideos.isEmpty() && library.selectedTitle == null) {
                    library.selectedTitle = tab.getTitle();
                }
            }
        }
        YLog.i(TAG, "account library -> " + library.tabs.size() + " tabs, "
                + library.selectedVideos.size() + " videos");
        return library;
    }

    /** Videos of one account tab (browse FEmy_youtube + the tab params), all pages. */
    public static List<Track> accountTabVideos(String params) throws IOException {
        try {
            JSONObject response = browse(InnerTubeClients.TVHTML5,
                    "FEmy_youtube", params);
            List<Track> tracks = parseAccountTab(response);
            Set<String> seen = new HashSet<String>();
            for (Track track : tracks) {
                if (track.videoId != null) {
                    seen.add(track.videoId);
                }
            }
            Set<String> usedTokens = new HashSet<String>();
            String token = tvNextToken(response);
            int pages = 1;
            while (token != null && usedTokens.add(token)
                    && pages < MAX_CONTINUATION_PAGES) {
                JSONObject next = browseContinuation(InnerTubeClients.TVHTML5, token);
                int before = tracks.size();
                collectAccountTabContinuation(next, tracks, seen);
                if (tracks.size() == before) {
                    break; // repeated/empty page: no more items to load
                }
                token = tvNextToken(next);
                pages++;
            }
            if (pages > 1) {
                YLog.i(TAG, "account tab -> " + tracks.size() + " videos ("
                        + pages + " pages)");
            }
            return tracks;
        } catch (JSONException e) {
            throw new IOException("Account tab parse failed", e);
        }
    }

    /** Pure parser for a single account-tab page (tabbed or direct surface). */
    static List<Track> parseAccountTab(JSONObject response) {
        List<Track> tracks = new ArrayList<Track>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        GridTabList tabList = PathBinder.bind(response, GridTabList.class);
        if (tabList != null && tabList.getTabs() != null) {
            for (GridTab tab : tabList.getTabs()) {
                if (tab == null) {
                    continue;
                }
                collectItems(tab.getItemWrappers(), tracks, seen);
            }
        }
        if (tracks.isEmpty()) {
            // Playlist tabs answer without the secondary-nav wrapper: the grid
            // sits directly at contents.tvBrowseRenderer.content.
            JSONObject contents = response.optJSONObject("contents");
            JSONObject tvBrowse = contents != null
                    ? contents.optJSONObject("tvBrowseRenderer") : null;
            JSONObject content = tvBrowse != null
                    ? tvBrowse.optJSONObject("content") : null;
            if (content != null && content.has("tvSurfaceContentRenderer")) {
                JSONObject wrapper = new JSONObject();
                wrapper.put("content", content);
                GridTab surface = PathBinder.bind(wrapper, GridTab.class);
                if (surface != null) {
                    collectItems(surface.getItemWrappers(), tracks, seen);
                }
            }
        }
        YLog.i(TAG, "account tab -> " + tracks.size() + " videos");
        return tracks;
    }

    private static void collectItems(List<ItemWrapper> wrappers, List<Track> out,
                                     java.util.Set<String> seen) {
        if (wrappers == null) {
            return;
        }
        for (ItemWrapper wrapper : wrappers) {
            Track track = trackFromItem(wrapper, null, seen);
            if (track != null) {
                out.add(track);
            }
        }
    }

    private static JSONObject browse(InnerTubeClients.Client client, String browseId,
                                     String params) throws IOException, JSONException {
        JSONObject body = new JSONObject();
        body.put("browseId", browseId);
        if (params != null && !params.isEmpty()) {
            body.put("params", params);
        }
        addTvBrowseExtras(body);
        return InnerTube.get().call(client, "browse", body);
    }

    /** Next TV browse page for a continuation token (same TV body extras). */
    private static JSONObject browseContinuation(InnerTubeClients.Client client,
                                                 String token)
            throws IOException, JSONException {
        JSONObject body = new JSONObject();
        body.put("continuation", token);
        addTvBrowseExtras(body);
        return InnerTube.get().call(client, "browse", body);
    }

    private static void addTvBrowseExtras(JSONObject body) throws JSONException {
        body.put("racyCheckOk", true);
        body.put("contentCheckOk", true);
        JSONObject tvAppInfo = new JSONObject();
        tvAppInfo.put("appQuality", "TV_APP_QUALITY_LIMITED_ANIMATION");
        tvAppInfo.put("zylonLeftNav", true);
        body.put("tvAppInfo", tvAppInfo);
        body.put("webpSupport", false);
        body.put("animatedWebpSupport", true);
    }

    /** Walks the response tree looking for the playlist panel (watch-next layout varies). */
    private static JSONObject findPlaylistPanel(Object node, int depth) {
        if (node == null || depth > 12) {
            return null;
        }
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject panel = object.optJSONObject("playlistPanelRenderer");
            if (panel != null) {
                return panel;
            }
            java.util.Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                JSONObject found = findPlaylistPanel(object.opt(keys.next()), depth + 1);
                if (found != null) {
                    return found;
                }
            }
            return null;
        }
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findPlaylistPanel(array.opt(i), depth + 1);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    public static String formatDuration(long seconds) {
        long h = seconds / 3600;
        long m = (seconds % 3600) / 60;
        long s = seconds % 60;
        if (h > 0) {
            return String.format("%d:%02d:%02d", h, m, s);
        }
        return String.format("%d:%02d", m, s);
    }

    private static final int SUGGESTION_LIMIT = 12;

    /**
     * Server search suggestions from suggestqueries (firefox client returns a
     * plain UTF-8 JSON array, no auth, works where YTM is geo-blocked). Goes
     * through {@link InnerTube#execute} so auto stealth covers it too.
     */
    public static List<String> suggestions(String query) throws IOException {
        String trimmed = query == null ? "" : query.trim();
        if (trimmed.isEmpty()) {
            return new ArrayList<String>();
        }
        try {
            return parseSuggestions(fetchSuggestions(trimmed));
        } catch (JSONException e) {
            throw new IOException("Suggestions parse failed", e);
        }
    }

    private static String fetchSuggestions(String query) throws IOException {
        String url = "https://suggestqueries.google.com/complete/search"
                + "?client=firefox&ds=yt&hl=en&q=" + urlEncode(query);
        okhttp3.Request request = new okhttp3.Request.Builder().url(url).build();
        try (okhttp3.Response response = InnerTube.get().execute(request)) {
            if (!response.isSuccessful() || response.body() == null) {
                throw new IOException("Suggestions HTTP " + response.code());
            }
            return response.body().string();
        }
    }

    /** YTM's own suggestions: text terms plus instant-hit cards. */
    public static final class SearchSuggestions {
        public final List<String> terms = new ArrayList<String>();
        public final List<MixCard> hits = new ArrayList<MixCard>();
    }

    /**
     * YTM search suggestions (music/get_search_suggestions): the text terms
     * (searchSuggestionRenderer) and the instant-hit cards the input already
     * matches. Guest WEB_REMIX.
     */
    public static SearchSuggestions searchSuggestions(String input) throws IOException {
        try {
            JSONObject body = new JSONObject();
            body.put("input", input);
            JSONObject response = InnerTube.get()
                    .call(InnerTubeClients.MUSIC, "music/get_search_suggestions", body);
            return parseSearchSuggestions(response);
        } catch (JSONException e) {
            throw new IOException("Search suggestions parse failed", e);
        }
    }

    /** Pure suggestions parser: text terms + hit cards. */
    static SearchSuggestions parseSearchSuggestions(JSONObject response) {
        SearchSuggestions out = new SearchSuggestions();
        collectSearchSuggestions(response, out, 0);
        return out;
    }

    private static void collectSearchSuggestions(JSONObject node,
                                                 SearchSuggestions out, int depth) {
        if (node == null || depth > 16) {
            return;
        }
        JSONObject suggestion = node.optJSONObject("searchSuggestionRenderer");
        if (suggestion != null) {
            String text = textOf(suggestion.optJSONObject("suggestion"));
            if (text != null && !text.isEmpty() && !out.terms.contains(text)) {
                out.terms.add(text);
            }
        }
        JSONObject responsiveItem = node.optJSONObject("musicResponsiveListItemRenderer");
        if (responsiveItem != null) {
            MixCard card = parseResponsiveCard(responsiveItem);
            if (card != null) {
                out.hits.add(card);
            }
        }
        java.util.Iterator<String> keys = node.keys();
        while (keys.hasNext()) {
            Object child = node.opt(keys.next());
            if (child instanceof JSONObject) {
                collectSearchSuggestions((JSONObject) child, out, depth + 1);
            } else if (child instanceof JSONArray) {
                JSONArray array = (JSONArray) child;
                for (int i = 0; i < array.length(); i++) {
                    collectSearchSuggestions(array.optJSONObject(i), out, depth + 1);
                }
            }
        }
    }

    /** Pure parser: [query, [suggestion, ...], ...]. */
    static List<String> parseSuggestions(String payload) throws JSONException {
        List<String> out = new ArrayList<String>();
        JSONArray items = new JSONArray(payload).optJSONArray(1);
        if (items != null) {
            for (int i = 0; i < items.length() && out.size() < SUGGESTION_LIMIT; i++) {
                String item = items.optString(i, null);
                if (item != null && !item.isEmpty()) {
                    out.add(item);
                }
            }
        }
        return out;
    }

    private static String urlEncode(String value) {
        try {
            return java.net.URLEncoder.encode(value, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            return value; // UTF-8 is always present
        }
    }
}
