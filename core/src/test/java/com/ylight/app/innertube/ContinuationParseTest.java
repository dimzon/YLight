package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for continuation token extraction and continuation page parsers
 * over the captured TV/MUSIC fixtures and continuation layouts observed on
 * the wire (legacy continuationContents and modern append actions).
 */
public class ContinuationParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = ContinuationParseTest.class.getClassLoader()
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

    private static JSONObject json(String name) throws Exception {
        return new JSONObject(readResource(name));
    }

    private static JSONObject copy(JSONObject source) throws Exception {
        return new JSONObject(source.toString());
    }

    private static JSONObject legacyNext(String token) {
        return new JSONObject().put("nextContinuationData",
                new JSONObject().put("continuation", token));
    }

    private static JSONObject modernAction(JSONArray items) {
        return new JSONObject().put("onResponseReceivedActions",
                new JSONArray().put(new JSONObject()
                        .put("appendContinuationItemsAction",
                                new JSONObject().put("continuationItems", items))));
    }

    @Test
    public void musicPlaylistIgnoresRelatedSectionContinuation() throws Exception {
        JSONObject root = json("music-playlist.json");
        JSONObject sectionList = root.getJSONObject("contents")
                .getJSONObject("twoColumnBrowseResultsRenderer")
                .getJSONObject("secondaryContents")
                .getJSONObject("sectionListRenderer");
        // The fixture's only token is the sectionList "related playlists"
        // continuation, not more tracks.
        assertNotNull(sectionList.getJSONArray("continuations"));
        assertNull("must not treat related-list token as track pages",
                YtMusic.musicShelfNextToken(root));
        assertNull("continuation loop must stop after the 81 tracks",
                YtMusic.musicContinuationNextToken(root));

        JSONObject shelf = sectionList.getJSONArray("contents")
                .getJSONObject(0).getJSONObject("musicPlaylistShelfRenderer");
        shelf.getJSONArray("contents").put(new JSONObject()
                .put("continuationItemRenderer", new JSONObject()
                        .put("continuationEndpoint", new JSONObject()
                                .put("continuationCommand", new JSONObject()
                                        .put("token", "NEXT-SHELF")))));
        assertEquals("NEXT-SHELF", YtMusic.musicShelfNextToken(root));
        assertEquals("parser still yields first page tracks", 81,
                YtMusic.parseMusicPlaylist(root).size());
    }

    @Test
    public void parsesModernMusicContinuationAction() throws Exception {
        JSONObject root = json("music-playlist.json");
        JSONArray contents = root.getJSONObject("contents")
                .getJSONObject("twoColumnBrowseResultsRenderer")
                .getJSONObject("secondaryContents")
                .getJSONObject("sectionListRenderer")
                .getJSONArray("contents").getJSONObject(0)
                .getJSONObject("musicPlaylistShelfRenderer")
                .getJSONArray("contents");
        JSONArray items = new JSONArray()
                .put(copy(contents.getJSONObject(0)))
                .put(copy(contents.getJSONObject(1)))
                .put(new JSONObject().put("continuationItemRenderer",
                        new JSONObject().put("continuationEndpoint",
                                new JSONObject().put("continuationCommand",
                                        new JSONObject().put("token", "NEXT-2")))));
        JSONObject page = modernAction(items);

        List<Track> tracks = new ArrayList<Track>();
        Set<String> seen = new HashSet<String>();
        YtMusic.collectMusicContinuation(page, tracks, seen);
        assertEquals(2, tracks.size());
        assertNotNull(tracks.get(0).videoId);
        assertEquals("NEXT-2", YtMusic.musicContinuationNextToken(page));

        YtMusic.collectMusicContinuation(page, tracks, seen);
        assertEquals("duplicate page does not duplicate tracks", 2, tracks.size());
    }

    @Test
    public void parsesLegacyMusicContinuation() throws Exception {
        JSONObject root = json("music-playlist.json");
        JSONArray contents = root.getJSONObject("contents")
                .getJSONObject("twoColumnBrowseResultsRenderer")
                .getJSONObject("secondaryContents")
                .getJSONObject("sectionListRenderer")
                .getJSONArray("contents").getJSONObject(0)
                .getJSONObject("musicPlaylistShelfRenderer")
                .getJSONArray("contents");
        JSONObject shelf = new JSONObject()
                .put("contents", new JSONArray()
                        .put(copy(contents.getJSONObject(2)))
                        .put(copy(contents.getJSONObject(3))))
                .put("continuations", new JSONArray().put(legacyNext("NEXT-3")));
        JSONObject page = new JSONObject().put("continuationContents",
                new JSONObject().put("musicPlaylistShelfContinuation", shelf));

        List<Track> tracks = new ArrayList<Track>();
        YtMusic.collectMusicContinuation(page, tracks, new HashSet<String>());
        assertEquals(2, tracks.size());
        assertEquals("NEXT-3", YtMusic.musicContinuationNextToken(page));
    }

    @Test
    public void tvPlaylistFollowsContinuationTiles() throws Exception {
        JSONObject root = json("my-youtube-mymusic.json");
        JSONObject grid = root.getJSONObject("contents")
                .getJSONObject("tvBrowseRenderer")
                .getJSONObject("content")
                .getJSONObject("tvSurfaceContentRenderer")
                .getJSONObject("content")
                .getJSONObject("gridRenderer");
        String firstToken = grid.getJSONArray("continuations")
                .getJSONObject(0).getJSONObject("nextContinuationData")
                .getString("continuation");
        assertEquals(firstToken, YtMusic.tvNextToken(root));

        JSONArray gridItems = grid.getJSONArray("items");
        JSONArray pageItems = new JSONArray()
                .put(copy(gridItems.getJSONObject(0)))
                .put(copy(gridItems.getJSONObject(1)));
        JSONObject page = new JSONObject().put("continuationContents",
                new JSONObject().put("playlistVideoListContinuation",
                        new JSONObject()
                                .put("contents", pageItems)
                                .put("continuations", new JSONArray()
                                        .put(legacyNext("NEXT-TV-PL")))));

        List<Track> tracks = new ArrayList<Track>();
        Set<String> seen = new HashSet<String>();
        YtMusic.collectPlaylistVideos(page, tracks, seen, 0);
        assertEquals(2, tracks.size());
        assertEquals("NEXT-TV-PL", YtMusic.tvContinuationToken(page));
        assertEquals("NEXT-TV-PL", YtMusic.tvNextToken(page));
    }

    @Test
    public void accountTabFollowsGridContinuation() throws Exception {
        JSONObject root = json("my-youtube-mymusic.json");
        JSONArray gridItems = root.getJSONObject("contents")
                .getJSONObject("tvBrowseRenderer")
                .getJSONObject("content")
                .getJSONObject("tvSurfaceContentRenderer")
                .getJSONObject("content")
                .getJSONObject("gridRenderer")
                .getJSONArray("items");
        JSONObject nested = new JSONObject().put("continuationContents",
                new JSONObject().put("tvSurfaceContentContinuation",
                        new JSONObject().put("content", new JSONObject()
                                .put("gridRenderer", new JSONObject()
                                        .put("items", new JSONArray()
                                                .put(copy(gridItems.getJSONObject(2)))
                                                .put(copy(gridItems.getJSONObject(3))))
                                        .put("continuations", new JSONArray()
                                                .put(legacyNext("NEXT-TAB")))))));
        List<Track> tracks = new ArrayList<Track>();
        Set<String> seen = new HashSet<String>();
        YtMusic.collectAccountTabContinuation(nested, tracks, seen);
        assertEquals(2, tracks.size());
        assertEquals("NEXT-TAB", YtMusic.tvNextToken(nested));

        JSONObject legacy = new JSONObject().put("continuationContents",
                new JSONObject().put("gridContinuation", new JSONObject()
                        .put("items", new JSONArray()
                                .put(copy(gridItems.getJSONObject(4))))
                        .put("continuations", new JSONArray()
                                .put(legacyNext("NEXT-GRID")))));
        YtMusic.collectAccountTabContinuation(legacy, tracks, seen);
        assertEquals(3, tracks.size());
        assertEquals("NEXT-GRID", YtMusic.tvNextToken(legacy));
    }

    @Test
    public void channelFollowsSectionListContinuation() throws Exception {
        JSONObject root = json("channel.json");
        JSONObject sectionList = root.getJSONObject("contents")
                .getJSONObject("tvBrowseRenderer")
                .getJSONObject("content")
                .getJSONObject("tvSecondaryNavRenderer")
                .getJSONArray("sections").getJSONObject(0)
                .getJSONObject("tvSecondaryNavSectionRenderer")
                .getJSONArray("tabs").getJSONObject(0)
                .getJSONObject("tabRenderer")
                .getJSONObject("content")
                .getJSONObject("tvSurfaceContentRenderer")
                .getJSONObject("content")
                .getJSONObject("sectionListRenderer");
        String firstToken = sectionList.getJSONArray("continuations")
                .getJSONObject(0).getJSONObject("nextContinuationData")
                .getString("continuation");
        assertEquals(firstToken, YtMusic.tvNextToken(root));

        JSONObject shelf = sectionList.getJSONArray("contents")
                .getJSONObject(0).getJSONObject("shelfRenderer");
        JSONObject page = new JSONObject().put("continuationContents",
                new JSONObject().put("sectionListContinuation",
                        new JSONObject()
                                .put("contents", new JSONArray().put(
                                        new JSONObject().put("shelfRenderer",
                                                copy(shelf))))
                                .put("continuations", new JSONArray()
                                        .put(legacyNext("NEXT-CH")))));
        List<Track> tracks = new ArrayList<Track>();
        Set<String> seen = new HashSet<String>();
        YtMusic.collectSectionContinuation(page, tracks, seen);
        assertEquals(3, tracks.size());
        assertEquals("NEXT-CH", YtMusic.tvNextToken(page));
        assertTrue("section list token is not a shelf row token",
                firstToken.length() > 0);
    }
}
