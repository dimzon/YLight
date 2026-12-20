package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the YouTube Music surface: FEmusic_home carousels
 * (3 shelves x 10 mix cards on the live guest feed) and one mix page
 * (81 songs in the captured fixture).
 */
public class MusicParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = MusicParseTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[16 * 1024];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

    @Test
    public void parsesMusicHomeCarousels() throws Exception {
        JSONObject root = new JSONObject(readResource("music-home.json"));
        List<YtMusic.MusicShelf> shelves = YtMusic.parseMusicHome(root);

        assertEquals("shelves", 3, shelves.size());
        for (YtMusic.MusicShelf shelf : shelves) {
            assertNotNull("shelf title", shelf.title);
            assertEquals("cards", 10, shelf.mixes.size());
        }
        YtMusic.MixCard first = shelves.get(0).mixes.get(0);
        assertNotNull("mix title", first.title);
        assertNotNull("mix browseId", first.browseId);
        assertTrue("mix browseId is a YTM playlist id",
                first.browseId.startsWith("VL"));
    }

    @Test
    public void parsesFlattenedSearchSections() throws Exception {
        JSONObject root = new JSONObject(readResource("search.json"));
        org.json.JSONArray sections = root.getJSONObject("contents")
                .getJSONObject("tabbedSearchResultsRenderer")
                .getJSONArray("tabs").getJSONObject(0)
                .getJSONObject("tabRenderer").getJSONObject("content")
                .getJSONObject("sectionListRenderer").getJSONArray("contents");

        // The captured geo-limited response contains only artist profiles.
        // Inject a watch endpoint into the first flattened item (section 1 is
        // itemSectionRenderer -> musicResponsiveListItemRenderer directly) to
        // exercise the new traversal branch. The item-level browse endpoint
        // is removed too: artist rows keep it, song rows never carry it
        // (and browse rows are collection cards, not tracks).
        JSONObject item = sections.getJSONObject(1)
                .getJSONObject("itemSectionRenderer")
                .getJSONArray("contents").getJSONObject(0)
                .getJSONObject("musicResponsiveListItemRenderer");
        item.remove("navigationEndpoint");
        org.json.JSONArray runs = item.getJSONArray("flexColumns").getJSONObject(0)
                .getJSONObject("musicResponsiveListItemFlexColumnRenderer")
                .getJSONObject("text").getJSONArray("runs");
        runs.getJSONObject(0).put("navigationEndpoint", new JSONObject()
                .put("watchEndpoint", new JSONObject().put("videoId", "dQw4w9WgXcQ")));

        List<Track> tracks = YtMusic.parseSearchShelves(root);
        assertEquals("flattened track parsed", 1, tracks.size());
        assertEquals("dQw4w9WgXcQ", tracks.get(0).videoId);
        assertNotNull("title", tracks.get(0).title);
    }

    @Test
    public void parsesTvSearchFallback() throws Exception {
        JSONObject root = new JSONObject(readResource("tv-search.json"));
        List<Track> tracks = YtMusic.parseTvSearch(root);

        assertFalse("TV search videos", tracks.isEmpty());
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
    }

    @Test
    public void parsesWebRadioQueue() throws Exception {
        JSONObject root = new JSONObject(readResource("web-next.json"));
        List<Track> tracks = YtMusic.parseWebQueue(root, "uJ_1HMAGb4k");

        assertFalse("WEB radio queue", tracks.isEmpty());
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertFalse("seed excluded", "uJ_1HMAGb4k".equals(track.videoId));
            assertNotNull("title", track.title);
        }
    }

    @Test
    public void readsMusicUnavailableNotice() throws Exception {
        JSONObject root = new JSONObject(readResource("music-home-unavailable.json"));
        String notice = YtMusic.musicNotice(root);
        assertNotNull("notice", notice);
        assertTrue("geo message", notice.toLowerCase().contains("available"));
    }

    @Test
    public void picksAudioFormatByQualityCap() throws Exception {
        org.json.JSONArray formats = new org.json.JSONArray();
        formats.put(format(140, "audio/mp4; codecs=\"mp4a.40.2\"", 129000));
        formats.put(format(251, "audio/webm; codecs=\"opus\"", 160000));
        formats.put(format(139, "audio/mp4; codecs=\"mp4a.40.2\"", 48000));
        formats.put(format(250, "audio/webm; codecs=\"opus\"", 70000));
        JSONObject streaming = new JSONObject();
        streaming.put("adaptiveFormats", formats);
        JSONObject root = new JSONObject();
        root.put("streamingData", streaming);

        assertEquals("high, any container", 251,
                YtMusic.pickAudioFormat(root, false, Long.MAX_VALUE).getInt("itag"));
        assertEquals("medium cap", 140,
                YtMusic.pickAudioFormat(root, false, 150_000L).getInt("itag"));
        assertEquals("medium cap, MP4 preferred", 140,
                YtMusic.pickAudioFormat(root, true, 150_000L).getInt("itag"));
        assertEquals("low cap", 250,
                YtMusic.pickAudioFormat(root, false, 70_000L).getInt("itag"));
        assertEquals("low cap, MP4 preferred", 139,
                YtMusic.pickAudioFormat(root, true, 70_000L).getInt("itag"));
        assertEquals("nothing fits cap: best available", 251,
                YtMusic.pickAudioFormat(root, false, 10_000L).getInt("itag"));
    }

    @Test
    public void picksCacheAudioFormatByDownloadSetting() throws Exception {
        org.json.JSONArray formats = new org.json.JSONArray();
        formats.put(format(140, "audio/mp4; codecs=\"mp4a.40.2\"", 129000));
        formats.put(format(251, "audio/webm; codecs=\"opus\"", 160000));
        formats.put(format(139, "audio/mp4; codecs=\"mp4a.40.2\"", 48000));
        formats.put(format(250, "audio/webm; codecs=\"opus\"", 70000));
        JSONObject streaming = new JSONObject();
        streaming.put("adaptiveFormats", formats);
        JSONObject root = new JSONObject();
        root.put("streamingData", streaming);

        MutableSettings settings = new MutableSettings();
        com.ylight.app.core.UserSettingsStore.set(settings);
        try {
            settings.format = YtMusic.DOWNLOAD_M4A;
            assertEquals("audio/mp4", YtMusic.preferredDownloadMimePrefix());
            assertEquals("M4A setting picks MP4", 140,
                    YtMusic.pickAudioFormatForMimePrefix(root,
                            YtMusic.preferredDownloadMimePrefix(),
                            Long.MAX_VALUE).getInt("itag"));

            settings.format = YtMusic.DOWNLOAD_MKA;
            assertEquals("audio/webm", YtMusic.preferredDownloadMimePrefix());
            assertEquals("MKA setting picks Opus/WebM", 251,
                    YtMusic.pickAudioFormatForMimePrefix(root,
                            YtMusic.preferredDownloadMimePrefix(),
                            Long.MAX_VALUE).getInt("itag"));

            assertEquals("webm under low cap", 250,
                    YtMusic.pickAudioFormatForMimePrefix(root, "audio/webm",
                            70_000L).getInt("itag"));
            assertEquals("mp4 under low cap", 139,
                    YtMusic.pickAudioFormatForMimePrefix(root, "audio/mp4",
                            70_000L).getInt("itag"));
            assertNull("absent container",
                    YtMusic.pickAudioFormatForMimePrefix(root, "audio/ogg",
                            Long.MAX_VALUE));
        } finally {
            com.ylight.app.core.UserSettingsStore.set(null);
        }
    }

    private static final class MutableSettings implements com.ylight.app.core.UserSettings {
        int quality = YtMusic.QUALITY_HIGH;
        int format = YtMusic.DOWNLOAD_M4A;

        @Override
        public int audioQuality() {
            return quality;
        }

        @Override
        public int qualityWifi() {
            return quality;
        }

        @Override
        public int qualityMobile() {
            return quality;
        }

        @Override
        public int downloadFormat() {
            return format;
        }

        @Override
        public long cacheLimitBytes() {
            return 4L * 1024 * 1024 * 1024;
        }

        @Override
        public boolean autoCacheEnabled() {
            return true;
        }

        @Override
        public boolean cacheOnMobile() {
            return false;
        }

        @Override
        public boolean watchHistoryEnabled() {
            return false;
        }
    }

    @Test
    public void picksSabrAudioByQualityCap() throws Exception {
        org.json.JSONArray formats = new org.json.JSONArray();
        formats.put(sabrFormat(251, "audio/webm; codecs=\"opus\"", 160000));
        formats.put(sabrFormat(250, "audio/webm; codecs=\"opus\"", 70000));
        formats.put(sabrFormat(140, "audio/mp4; codecs=\"mp4a.40.2\"", 129000));

        MutableSettings settings = new MutableSettings();
        com.ylight.app.core.UserSettingsStore.set(settings);
        try {
            settings.quality = YtMusic.QUALITY_HIGH;
            assertEquals(251, YtMusic.pickSabrAudio(formats).getInt("itag"));
            settings.quality = YtMusic.QUALITY_MEDIUM;
            assertEquals(140, YtMusic.pickSabrAudio(formats).getInt("itag"));
            settings.quality = YtMusic.QUALITY_LOW;
            assertEquals(250, YtMusic.pickSabrAudio(formats).getInt("itag"));
        } finally {
            com.ylight.app.core.UserSettingsStore.set(null);
        }
    }

    @Test
    public void picksSabrContainerByFormatSettingAndQualityCap() throws Exception {
        org.json.JSONArray formats = new org.json.JSONArray();
        formats.put(sabrFormat(251, "audio/webm; codecs=\"opus\"", 160000));
        formats.put(sabrFormat(250, "audio/webm; codecs=\"opus\"", 70000));
        formats.put(sabrFormat(140, "audio/mp4; codecs=\"mp4a.40.2\"", 129000));
        formats.put(sabrFormat(139, "audio/mp4; codecs=\"mp4a.40.2\"", 48000));

        MutableSettings settings = new MutableSettings();
        com.ylight.app.core.UserSettingsStore.set(settings);
        try {
            settings.quality = YtMusic.QUALITY_HIGH;
            assertEquals("M4A setting picks AAC", 140,
                    YtMusic.pickSabrMp4(formats).getInt("itag"));
            assertEquals("MKA setting picks Opus", 251,
                    YtMusic.pickSabrWebm(formats).getInt("itag"));

            // Playback prefers the configured container and honours the
            // quality setting; downloads keep taking the best container stream.
            settings.quality = YtMusic.QUALITY_MEDIUM;
            assertEquals("medium cap AAC playback", 140,
                    YtMusic.pickSabrForMimePrefix(formats, "audio/mp4", true)
                            .getInt("itag"));
            assertEquals("medium cap Opus playback", 250,
                    YtMusic.pickSabrForMimePrefix(formats, "audio/webm", true)
                            .getInt("itag"));
            assertEquals("MKA download ignores cap", 251,
                    YtMusic.pickSabrWebm(formats).getInt("itag"));

            settings.quality = YtMusic.QUALITY_LOW;
            assertEquals("low cap AAC playback", 139,
                    YtMusic.pickSabrForMimePrefix(formats, "audio/mp4", true)
                            .getInt("itag"));
            assertEquals("low cap Opus playback", 250,
                    YtMusic.pickSabrForMimePrefix(formats, "audio/webm", true)
                            .getInt("itag"));

            assertNull("absent container",
                    YtMusic.pickSabrMp4(new org.json.JSONArray()
                            .put(sabrFormat(251, "audio/webm; codecs=\"opus\"", 160000))));
        } finally {
            com.ylight.app.core.UserSettingsStore.set(null);
        }
    }

    @Test
    public void keepsThePlayerMediaUrlAndOpaqueConfigUnchanged() throws Exception {
        String url = "https://media.example/videoplayback?x=%2F&n=opaque&sig=dummy%3D";
        byte[] config = {0x0a, 0x01, 0x7f, 0x22, 0x02, 0x11, 0x12};
        org.json.JSONArray formats = new org.json.JSONArray()
                .put(sabrFormat(251, "audio/webm", 160000))
                .put(sabrFormat(160, "video/mp4", 120000).put("height", 144));
        JSONObject response = new JSONObject()
                .put("streamingData", new JSONObject().put("serverAbrStreamingUrl", url)
                        .put("adaptiveFormats", formats))
                .put("playerConfig", new JSONObject().put("mediaCommonConfig",
                        new JSONObject().put("mediaUstreamerRequestConfig",
                                new JSONObject().put("videoPlaybackUstreamerConfig",
                                        Base64.getUrlEncoder().withoutPadding().encodeToString(config)))));

        StreamInfo info = YtMusic.sabrAudio(response, "test", InnerTubeClients.TVHTML5, true, null);
        assertNotNull(info);
        assertEquals(url, info.sabr.serverAbrStreamingUrl);
        assertArrayEquals(config, info.sabr.videoPlaybackUstreamerConfig);
    }

    @Test
    public void parsesAccountLibraryTabs() throws Exception {
        JSONObject root = new JSONObject(readResource("my-youtube.json"));
        YtMusic.AccountLibrary library = YtMusic.parseAccountLibrary(root);

        assertTrue("core tabs present", library.tabs.size() >= 5);
        YtMusic.AccountTab history = library.tabs.get(0);
        assertEquals("History (paused)", history.title);
        assertEquals("cAg%3D", history.params);
        assertTrue("history selectable", history.selectable);

        boolean playlistsSeparator = false;
        int playlistTabs = 0;
        for (YtMusic.AccountTab tab : library.tabs) {
            if (!tab.selectable) {
                playlistsSeparator = true;
            } else if (!"cAg%3D".equals(tab.params) && !"cAY%3D".equals(tab.params)
                    && !"cAc%3D".equals(tab.params) && !"cAU%3D".equals(tab.params)
                    && !"cACyBAJMTA%3D%3D".equals(tab.params)) {
                playlistTabs++;
            }
        }
        assertTrue("Playlists separator present", playlistsSeparator);
        assertTrue("saved playlists surface as tabs", playlistTabs > 0);

        assertFalse("selected tab videos", library.selectedVideos.isEmpty());
        assertNotNull("selected tab title", library.selectedTitle);
        for (Track track : library.selectedVideos) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
    }

    @Test
    public void parsesAccountTabPage() throws Exception {
        JSONObject root = new JSONObject(readResource("my-youtube-tab.json"));
        List<Track> tracks = YtMusic.parseAccountTab(root);

        assertTrue("tab page videos", tracks.size() >= 20);
        java.util.Set<String> ids = new java.util.HashSet<String>();
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertTrue("no duplicates", ids.add(track.videoId));
            assertNotNull("title", track.title);
        }
        assertEquals("Your videos first item", "vVLRPYya-lw", tracks.get(0).videoId);
    }

    @Test
    public void parsesAccountTabDirectSurface() throws Exception {
        // Playlist tabs answer without the secondary-nav wrapper.
        JSONObject root = new JSONObject(readResource("my-youtube-mymusic.json"));
        List<Track> tracks = YtMusic.parseAccountTab(root);

        assertFalse("direct surface videos", tracks.isEmpty());
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
    }

    @Test
    public void parsesSuggestions() throws Exception {
        // Firefox-client payload: [query, [suggestions...], [], {...}].
        String payload = "[\"rihanna\",[\"rihanna diamonds\",\"rihanna live\","
                + "\"rihanna karaoke\"],[],{\"google:suggestsubtypes\":[[512],[512]]}]";
        List<String> items = YtMusic.parseSuggestions(payload);
        assertEquals(3, items.size());
        assertEquals("rihanna diamonds", items.get(0));

        assertEquals("caps at 12", 12, YtMusic.parseSuggestions(
                "[\"q\",[\"s0\",\"s1\",\"s2\",\"s3\",\"s4\",\"s5\",\"s6\",\"s7\","
                        + "\"s8\",\"s9\",\"s10\",\"s11\",\"s12\",\"s13\"]] ").size());
        assertTrue(YtMusic.parseSuggestions("[\"q\",[]]").isEmpty());
    }

    @Test
    public void parsesTvHomeFeed() throws Exception {
        // TV home when YTM is geo-blocked: 3 video shelves + 1 shorts shelf.
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        List<Track> tracks = YtMusic.parseHome(root);

        // 3 x 5 video tiles; the 8 shorts are filtered out for audio-only.
        // One video repeats across shelves, so 15 tiles dedupe to 14 tracks.
        assertEquals(14, tracks.size());
        java.util.Set<String> ids = new java.util.HashSet<String>();
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertTrue("no duplicates", ids.add(track.videoId));
            assertNotNull("title", track.title);
            assertFalse("no shorts leaked", track.title.contains("#"));
        }
    }

    @Test
    public void parsesTvHomeShelves() throws Exception {
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        List<YtMusic.HomeShelf> shelves = YtMusic.parseHomeShelves(root);

        assertEquals("video shelves only", 3, shelves.size());
        int total = 0;
        java.util.Set<String> ids = new java.util.HashSet<String>();
        for (YtMusic.HomeShelf shelf : shelves) {
            assertNotNull("shelf title", shelf.title);
            assertFalse("shelf title", shelf.title.isEmpty());
            assertFalse("shelf tracks", shelf.tracks.isEmpty());
            for (Track track : shelf.tracks) {
                assertTrue("no duplicates across shelves", ids.add(track.videoId));
                total++;
            }
        }
        assertEquals(14, total);
    }

    private static JSONObject sabrFormat(int itag, String mime, long bitrate)
            throws Exception {
        JSONObject format = format(itag, mime, bitrate);
        format.put("lastModified", "1234567890");
        return format;
    }

    private static JSONObject format(int itag, String mime, long bitrate)
            throws Exception {
        JSONObject format = new JSONObject();
        format.put("itag", itag);
        format.put("mimeType", mime);
        format.put("bitrate", bitrate);
        format.put("url", "https://example/" + itag);
        return format;
    }

    @Test
    public void parsesMusicPlaylist() throws Exception {
        JSONObject root = new JSONObject(readResource("music-playlist.json"));
        List<Track> tracks = YtMusic.parseMusicPlaylist(root);

        assertEquals("mix songs", 81, tracks.size());
        for (Track track : tracks) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
        boolean anyDuration = false;
        for (Track track : tracks) {
            if (track.durationText != null) {
                anyDuration = true;
                break;
            }
        }
        assertTrue("at least one track has a duration", anyDuration);
    }
}
