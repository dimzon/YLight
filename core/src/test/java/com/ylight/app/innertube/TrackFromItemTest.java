package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * Regression tests for non-track items leaking into track lists: playlist /
 * channel / shorts / upcoming tiles, collection lockups and browse rows
 * must never become {@link Track}s. Mutations are applied to captured
 * fixtures (tv-home tiles, tv-search lockups, a YTM playlist page).
 */
public class TrackFromItemTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = TrackFromItemTest.class.getClassLoader()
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

    private static Track byId(List<Track> tracks, String videoId) {
        for (Track track : tracks) {
            if (videoId != null && videoId.equals(track.videoId)) {
                return track;
            }
        }
        return null;
    }

    private static JSONObject tileAt(JSONObject root, int section, int index)
            throws Exception {
        JSONArray sections = root.getJSONObject("contents")
                .getJSONObject("tvBrowseRenderer").getJSONObject("content")
                .getJSONObject("tvSurfaceContentRenderer").getJSONObject("content")
                .getJSONObject("sectionListRenderer").getJSONArray("contents");
        JSONObject shelf = sections.getJSONObject(section)
                .getJSONObject("shelfRenderer");
        JSONArray items = shelf.getJSONObject("content")
                .getJSONObject("horizontalListRenderer").getJSONArray("items");
        return items.getJSONObject(index).getJSONObject("tileRenderer");
    }

    private static String tileWatchId(JSONObject tile) throws Exception {
        return tile.getJSONObject("onSelectCommand")
                .getJSONObject("watchEndpoint").getString("videoId");
    }

    /** First lockupViewModel body whose contentType contains the fragment. */
    private static JSONObject findLockup(Object node, String typeFragment) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject lockup = object.optJSONObject("lockupViewModel");
            if (lockup != null
                    && lockup.optString("contentType", "").contains(typeFragment)) {
                return lockup;
            }
            Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                JSONObject found = findLockup(object.opt(keys.next()), typeFragment);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findLockup(array.opt(i), typeFragment);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    @Test
    public void playlistAndChannelTilesExcluded() throws Exception {
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        JSONObject tile = tileAt(root, 0, 0);
        String watchId = tileWatchId(tile);
        tile.put("contentType", "TILE_CONTENT_TYPE_PLAYLIST");
        List<Track> tracks = YtMusic.parseHome(root);
        assertEquals(13, tracks.size());
        assertNull("playlist-labelled tile must not become a track",
                byId(tracks, watchId));

        JSONObject root2 = new JSONObject(readResource("tv-home.json"));
        JSONObject tile2 = tileAt(root2, 0, 1);
        String watchId2 = tileWatchId(tile2);
        tile2.put("contentType", "TILE_CONTENT_TYPE_CHANNEL");
        List<Track> tracks2 = YtMusic.parseHome(root2);
        assertEquals(13, tracks2.size());
        assertNull("channel-labelled tile must not become a track",
                byId(tracks2, watchId2));
    }

    @Test
    public void playlistTileMenuFallbackExcluded() throws Exception {
        // Playlist tile: tap opens the playlist, menu "Play" points at some
        // other video. Neither may turn the tile into that video's track.
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        JSONObject tile = tileAt(root, 0, 1);
        tile.put("contentType", "TILE_CONTENT_TYPE_PLAYLIST");
        tile.put("onSelectCommand", new JSONObject().put("watchPlaylistEndpoint",
                new JSONObject().put("playlistId", "RDdQw4w9WgXcQ")));
        JSONObject menuItem = new JSONObject()
                .put("menuNavigationItemRenderer", new JSONObject()
                        .put("navigationEndpoint", new JSONObject()
                                .put("watchEndpoint", new JSONObject()
                                        .put("videoId", "dQw4w9WgXcQ"))));
        tile.put("menu", new JSONObject().put("menuRenderer",
                new JSONObject().put("items", new JSONArray().put(menuItem))));
        List<Track> tracks = YtMusic.parseHome(root);
        assertEquals(13, tracks.size());
        assertNull("playlist tile must not become its menu video",
                byId(tracks, "dQw4w9WgXcQ"));

        // Same tile without any contentType: the menu fallback still must
        // not apply (only the tile's own watch endpoint counts).
        JSONObject root2 = new JSONObject(readResource("tv-home.json"));
        JSONObject tile2 = tileAt(root2, 0, 1);
        tile2.remove("contentType");
        tile2.put("onSelectCommand", new JSONObject().put("watchPlaylistEndpoint",
                new JSONObject().put("playlistId", "RDdQw4w9WgXcQ")));
        tile2.put("menu", new JSONObject().put("menuRenderer",
                new JSONObject().put("items", new JSONArray().put(menuItem))));
        List<Track> tracks2 = YtMusic.parseHome(root2);
        assertEquals(13, tracks2.size());
        assertNull(byId(tracks2, "dQw4w9WgXcQ"));
    }

    @Test
    public void typelessVideoTileKept() throws Exception {
        // No contentType but a real watch endpoint: still a video row.
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        JSONObject tile = tileAt(root, 0, 2);
        String watchId = tileWatchId(tile);
        tile.remove("contentType");
        List<Track> tracks = YtMusic.parseHome(root);
        assertEquals(14, tracks.size());
        assertNotNull(byId(tracks, watchId));
    }

    @Test
    public void shortsTileExcludedWithoutStyleBadge() throws Exception {
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        JSONObject tile = tileAt(root, 3, 0);
        String reelId = tile.getJSONObject("onSelectCommand")
                .getJSONObject("reelWatchEndpoint").getString("videoId");
        tile.put("style", "TILE_STYLE_YTLR_DEFAULT");
        List<Track> tracks = YtMusic.parseHome(root);
        assertEquals("shorts stay filtered on contentType alone",
                14, tracks.size());
        assertNull(byId(tracks, reelId));
    }

    @Test
    public void upcomingTileExcluded() throws Exception {
        JSONObject root = new JSONObject(readResource("tv-home.json"));
        JSONObject tile = tileAt(root, 0, 3);
        String watchId = tileWatchId(tile);
        JSONObject overlay = tile.getJSONObject("header")
                .getJSONObject("tileHeaderRenderer")
                .getJSONArray("thumbnailOverlays").getJSONObject(0)
                .getJSONObject("thumbnailOverlayTimeStatusRenderer");
        overlay.put("style", "UPCOMING");
        List<Track> tracks = YtMusic.parseHome(root);
        assertEquals(13, tracks.size());
        assertNull("upcoming premiere must not become a queue track",
                byId(tracks, watchId));
    }

    @Test
    public void musicPlaylistLockupExcluded() throws Exception {
        JSONObject base = new JSONObject(readResource("tv-search.json"));
        int baseline = YtMusic.parseTvSearch(base).size();
        assertTrue("baseline lockup videos", baseline > 0);

        JSONObject root = new JSONObject(readResource("tv-search.json"));
        JSONObject lockup = findLockup(root, "MUSIC");
        assertNotNull("music lockup fixture", lockup);
        String contentId = lockup.getString("contentId");
        lockup.put("contentType", "LOCKUP_CONTENT_TYPE_MUSIC_PLAYLIST");
        List<Track> tracks = YtMusic.parseTvSearch(root);
        assertEquals(baseline - 1, tracks.size());
        assertNull("music-playlist lockup must not become a track",
                byId(tracks, contentId));
    }

    @Test
    public void typelessLockupWithPlaylistIdExcluded() throws Exception {
        JSONObject base = new JSONObject(readResource("tv-search.json"));
        int baseline = YtMusic.parseTvSearch(base).size();

        JSONObject root = new JSONObject(readResource("tv-search.json"));
        JSONObject lockup = findLockup(root, "VIDEO");
        assertNotNull("video lockup fixture", lockup);
        lockup.remove("contentType");
        lockup.put("contentId", "VLPLtL2G6uONzuBNU-VjF3fWeFWCeUWD14yc");
        List<Track> tracks = YtMusic.parseTvSearch(root);
        assertEquals(baseline - 1, tracks.size());
        assertNull(byId(tracks, "VLPLtL2G6uONzuBNU-VjF3fWeFWCeUWD14yc"));
    }

    @Test
    public void browseRowExcludedFromMusicPlaylist() throws Exception {
        JSONObject base = new JSONObject(readResource("music-playlist.json"));
        List<Track> baseline = YtMusic.parseMusicPlaylist(base);
        assertEquals(81, baseline.size());
        String firstId = baseline.get(0).videoId;

        JSONObject root = new JSONObject(readResource("music-playlist.json"));
        JSONObject shelf = findByKey(root, "musicPlaylistShelfRenderer");
        assertNotNull("playlist shelf fixture", shelf);
        JSONObject item = shelf.getJSONArray("contents").getJSONObject(0)
                .getJSONObject("musicResponsiveListItemRenderer");
        item.put("navigationEndpoint", new JSONObject()
                .put("browseEndpoint", new JSONObject()
                        .put("browseId", "MPREb9qK8y2s0vN1rX4t7")));
        List<Track> tracks = YtMusic.parseMusicPlaylist(root);
        assertEquals(80, tracks.size());
        assertNull("browse row must not become a track", byId(tracks, firstId));
    }

    private static JSONObject findByKey(Object node, String key) {
        if (node instanceof JSONObject) {
            JSONObject object = (JSONObject) node;
            JSONObject value = object.optJSONObject(key);
            if (value != null) {
                return value;
            }
            Iterator<String> keys = object.keys();
            while (keys.hasNext()) {
                JSONObject found = findByKey(object.opt(keys.next()), key);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length(); i++) {
                JSONObject found = findByKey(array.opt(i), key);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}
