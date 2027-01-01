package com.ylight.app.library;

import com.ylight.app.innertube.Track;
import com.ylight.app.innertube.YtMusic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Presentation-agnostic model of the Library screen: ordered rows, section
 * titles, and click resolution (play a run, open a channel, create/delete a
 * playlist). Views only render rows and execute the returned intent.
 *
 * Pure Java: tested on the JVM, no Android imports.
 */
public final class LibraryModel {

    /** Optional display filter for account-derived track groups. */
    public interface TrackFilter {
        boolean keep(Track track);
    }

    public enum Kind { HEADER, TRACK, PLAYLIST, SERVER_PLAYLIST, NEW_PLAYLIST,
        CHANNEL, ACCOUNT_TAB, MUSIC_MIX }

    public static final class Row {
        public final Kind kind;
        public final String id;
        public final String title;
        public final String subtitle;
        public final String thumbnailUrl;
        public final String durationText;
        /** For CHANNEL and ACCOUNT_TAB rows: browse params for the feed. */
        public final String channelParams;

        Row(Kind kind, String id, String title, String subtitle,
            String thumbnailUrl, String durationText, String channelParams) {
            this.kind = kind;
            this.id = id;
            this.title = title;
            this.subtitle = subtitle;
            this.thumbnailUrl = thumbnailUrl;
            this.durationText = durationText;
            this.channelParams = channelParams;
        }
    }

    public enum IntentType { NONE, PLAY, OPEN_CHANNEL, OPEN_ACCOUNT_TAB, CREATE_PLAYLIST }

    public static final class Intent {
        public final IntentType type;
        /** PLAY: ordered tracks; OPEN_CHANNEL: empty. */
        public final List<Track> tracks;
        public final int startIndex;
        public final String channelId;
        public final String channelParams;
        public final String channelTitle;

        private Intent(IntentType type, List<Track> tracks, int startIndex,
                       String channelId, String channelParams, String channelTitle) {
            this.type = type;
            this.tracks = tracks;
            this.startIndex = startIndex;
            this.channelId = channelId;
            this.channelParams = channelParams;
            this.channelTitle = channelTitle;
        }

        static Intent none() {
            return new Intent(IntentType.NONE, null, 0, null, null, null);
        }

        static Intent play(List<Track> tracks, int startIndex) {
            return new Intent(IntentType.PLAY, tracks, startIndex, null, null, null);
        }

        static Intent channel(String id, String params, String title) {
            return new Intent(IntentType.OPEN_CHANNEL, null, 0, id, params, title);
        }

        /** channelId carries the browse id (FEmy_youtube), channelParams the tab params. */
        static Intent accountTab(String browseId, String params, String title) {
            return new Intent(IntentType.OPEN_ACCOUNT_TAB, null, 0,
                    browseId, params, title);
        }

        static Intent createPlaylist() {
            return new Intent(IntentType.CREATE_PLAYLIST, null, 0, null, null, null);
        }
    }

    /** Section titles are localized by the caller, the model stays String-only. */
    public static final class Labels {
        public final String downloads;
        public final String liked;
        public final String history;
        public final String playlists;
        public final String newPlaylist;
        public final String account;
        public final String subscriptions;
        public final String serverPlaylists;
        public final String music;

        public Labels(String downloads, String liked, String history,
                      String playlists, String newPlaylist, String account,
                      String subscriptions, String serverPlaylists, String music) {
            this.downloads = downloads;
            this.liked = liked;
            this.history = history;
            this.playlists = playlists;
            this.newPlaylist = newPlaylist;
            this.account = account;
            this.subscriptions = subscriptions;
            this.serverPlaylists = serverPlaylists;
            this.music = music;
        }
    }

    private final List<Row> rows = new ArrayList<Row>();
    private final Map<String, List<Track>> playlistTracks = new HashMap<String, List<Track>>();
    private final YtMusic.SubscriptionFeed feed;
    private final List<YtMusic.AccountTab> accountTabs;
    private final TrackFilter trackFilter;

    public LibraryModel(LibraryRepository repository, List<LibraryRepository.Item> downloaded,
                        YtMusic.SubscriptionFeed feed,
                        List<YtMusic.AccountTab> accountTabs,
                        List<YtMusic.MixCard> serverPlaylists,
                        List<YtMusic.MusicMix> musicMixes, Labels labels) {
        this(repository, downloaded, feed, accountTabs, serverPlaylists, musicMixes,
                labels, null);
    }

    public LibraryModel(LibraryRepository repository, List<LibraryRepository.Item> downloaded,
                        YtMusic.SubscriptionFeed feed,
                        List<YtMusic.AccountTab> accountTabs,
                        List<YtMusic.MixCard> serverPlaylists,
                        List<YtMusic.MusicMix> musicMixes, Labels labels,
                        TrackFilter trackFilter) {
        this.feed = feed;
        this.accountTabs = accountTabs;
        this.trackFilter = trackFilter;
        if (downloaded != null && !downloaded.isEmpty()) {
            addGroup(labels.downloads, toTracks(downloaded));
        }
        if (repository != null) {
            addGroup(labels.liked, filtered(toTracks(repository.liked())));
            addGroup(labels.history, filtered(toTracks(repository.history())));

            rows.add(new Row(Kind.HEADER, null, labels.playlists, null, null, null, null));
            for (LibraryRepository.Playlist playlist : repository.playlists()) {
                List<Track> tracks = toTracks(playlist.items);
                playlistTracks.put(playlist.id, tracks);
                rows.add(new Row(Kind.PLAYLIST, playlist.id,
                        "▶ " + playlist.name + " (" + tracks.size() + ")",
                        null, null, null, null));
                addTracks(tracks);
            }
            rows.add(new Row(Kind.NEW_PLAYLIST, null, labels.newPlaylist,
                    null, null, null, null));
        }
        if (musicMixes != null && !musicMixes.isEmpty()) {
            rows.add(new Row(Kind.HEADER, null, labels.music, null, null, null, null));
            for (YtMusic.MusicMix mix : musicMixes) {
                rows.add(new Row(Kind.MUSIC_MIX, mix.videoId, mix.title,
                        mix.subtitle, mix.thumbnailUrl, null, mix.playlistId));
            }
        }
        if (serverPlaylists != null && !serverPlaylists.isEmpty()) {
            rows.add(new Row(Kind.HEADER, null, labels.serverPlaylists,
                    null, null, null, null));
            for (YtMusic.MixCard card : serverPlaylists) {
                rows.add(new Row(Kind.SERVER_PLAYLIST, card.browseId, card.title,
                        card.subtitle, card.thumbnailUrl, null, card.params));
            }
        }
        if (accountTabs != null && !accountTabs.isEmpty()) {
            rows.add(new Row(Kind.HEADER, null, labels.account, null, null, null, null));
            for (YtMusic.AccountTab tab : accountTabs) {
                if (!tab.selectable) {
                    continue; // "Playlists" separator
                }
                rows.add(new Row(Kind.ACCOUNT_TAB, "FEmy_youtube", tab.title,
                        null, null, null, tab.params));
            }
        }
        if (feed != null && (!feed.channels.isEmpty() || !feed.videos.isEmpty())) {
            rows.add(new Row(Kind.HEADER, null, labels.subscriptions,
                    null, null, null, null));
            for (YtMusic.ChannelItem channel : feed.channels) {
                rows.add(new Row(Kind.CHANNEL, channel.channelId,
                        channel.title != null ? channel.title : channel.channelId,
                        null, channel.thumbnailUrl, null, channel.params));
            }
            addTracks(filtered(feed.videos));
        }
    }

    public List<Row> rows() {
        return rows;
    }

    /** Shelf kinds for the sectioned (home-style) library layout. */
    public enum SectionKind { TRACKS, CHANNELS, FEED_VIDEOS, PLAYLISTS,
        MUSIC_MIXES, SERVER_PLAYLISTS, ACCOUNT_TABS }

    /** One shelf: a section of the flat rows, addressed by flat positions
     *  so click resolution stays in {@link #resolveClick(int)}. */
    public static final class Section {
        public final SectionKind kind;
        public final String title;
        public final List<Integer> positions;

        Section(SectionKind kind, String title, List<Integer> positions) {
            this.kind = kind;
            this.title = title;
            this.positions = positions;
        }
    }

    /**
     * Groups the flat rows into shelves by their HEADER boundaries.
     * Playlist contents (track rows under a PLAYLIST row) are excluded -
     * they belong to the playlist detail screen, not the shelf. The
     * subscriptions header yields two shelves: channels, then the feed
     * videos that follow them.
     */
    public List<Section> sections() {
        List<Section> out = new ArrayList<Section>();
        SectionKind currentKind = null;
        String currentTitle = null;
        List<Integer> current = null;
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            if (row.kind == Kind.HEADER) {
                currentKind = null;
                currentTitle = row.title;
                current = null;
                continue;
            }
            if (currentTitle == null) {
                currentTitle = "";
            }
            SectionKind want;
            switch (row.kind) {
                case PLAYLIST:
                case NEW_PLAYLIST:
                    want = SectionKind.PLAYLISTS;
                    break;
                case MUSIC_MIX:
                    want = SectionKind.MUSIC_MIXES;
                    break;
                case SERVER_PLAYLIST:
                    want = SectionKind.SERVER_PLAYLISTS;
                    break;
                case ACCOUNT_TAB:
                    want = SectionKind.ACCOUNT_TABS;
                    break;
                case CHANNEL:
                    want = SectionKind.CHANNELS;
                    break;
                case TRACK:
                    if (currentKind == SectionKind.PLAYLISTS) {
                        continue; // playlist contents, not a shelf item
                    }
                    want = currentKind == SectionKind.CHANNELS
                            || currentKind == SectionKind.FEED_VIDEOS
                            ? SectionKind.FEED_VIDEOS : SectionKind.TRACKS;
                    break;
                default:
                    continue;
            }
            if (want != currentKind) {
                current = new ArrayList<Integer>();
                out.add(new Section(want, currentTitle, current));
                currentKind = want;
            }
            current.add(i);
        }
        return out;
    }

    public boolean isEmpty() {
        return rows.isEmpty();
    }

    public Row row(int position) {
        return position >= 0 && position < rows.size() ? rows.get(position) : null;
    }

    /** Resolves what a tap on the row should do. */
    public Intent resolveClick(int position) {
        Row row = row(position);
        if (row == null) {
            return Intent.none();
        }
        if (row.kind == Kind.NEW_PLAYLIST) {
            return Intent.createPlaylist();
        }
        if (row.kind == Kind.PLAYLIST) {
            List<Track> tracks = playlistTracks.get(row.id);
            return tracks == null || tracks.isEmpty()
                    ? Intent.none() : Intent.play(new ArrayList<Track>(tracks), 0);
        }
        if (row.kind == Kind.CHANNEL) {
            return Intent.channel(row.id, row.channelParams, row.title);
        }
        if (row.kind == Kind.ACCOUNT_TAB) {
            return Intent.accountTab(row.id, row.channelParams, row.title);
        }
        if (row.kind != Kind.TRACK) {
            return Intent.none(); // section header
        }
        int start = position;
        while (start > 0 && !isBoundary(rows.get(start - 1))) {
            start--;
        }
        int end = position;
        while (end + 1 < rows.size() && !isBoundary(rows.get(end + 1))) {
            end++;
        }
        List<Track> group = new ArrayList<Track>();
        int playIndex = 0;
        for (int i = start; i <= end; i++) {
            Row candidate = rows.get(i);
            if (candidate.kind == Kind.TRACK) {
                if (i == position) {
                    playIndex = group.size();
                }
                group.add(toTrack(candidate));
            }
        }
        return group.isEmpty() ? Intent.none() : Intent.play(group, playIndex);
    }

    /** Playlist id when the long-pressed row is a playlist header, else null. */
    public String playlistIdAt(int position) {
        Row row = row(position);
        return row != null && row.kind == Kind.PLAYLIST ? row.id : null;
    }

    public boolean isActionable(int position) {
        Row row = row(position);
        return row != null && row.kind == Kind.TRACK;
    }

    public int videoCount() {
        return feed != null ? feed.videos.size() : 0;
    }

    public int channelCount() {
        return feed != null ? feed.channels.size() : 0;
    }

    public boolean hasFeed() {
        return feed != null;
    }

    private boolean isBoundary(Row row) {
        return row.kind == Kind.HEADER || row.kind == Kind.CHANNEL
                || row.kind == Kind.PLAYLIST || row.kind == Kind.NEW_PLAYLIST
                || row.kind == Kind.SERVER_PLAYLIST || row.kind == Kind.MUSIC_MIX
                || row.kind == Kind.ACCOUNT_TAB;
    }

    private List<Track> filtered(List<Track> tracks) {
        if (trackFilter == null || tracks == null) {
            return tracks;
        }
        List<Track> kept = new ArrayList<Track>();
        for (Track track : tracks) {
            if (track != null && trackFilter.keep(track)) {
                kept.add(track);
            }
        }
        return kept;
    }

    private void addGroup(String title, List<Track> tracks) {
        if (tracks.isEmpty()) {
            return;
        }
        rows.add(new Row(Kind.HEADER, null, title, null, null, null, null));
        addTracks(tracks);
    }

    private void addTracks(List<Track> tracks) {
        for (Track track : tracks) {
            rows.add(new Row(Kind.TRACK, track.videoId, track.title, track.author,
                    track.thumbnailUrl, track.durationText, null));
        }
    }

    private static Track toTrack(Row row) {
        return new Track(row.id, row.title, row.subtitle, row.durationText,
                row.thumbnailUrl);
    }

    private static List<Track> toTracks(List<LibraryRepository.Item> items) {
        return LibraryTracks.of(items);
    }
}
