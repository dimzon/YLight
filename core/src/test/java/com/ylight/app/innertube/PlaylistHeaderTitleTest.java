package com.ylight.app.innertube;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

/** JVM tests for the playlist page header title parse (tvPlaylistTitle). */
public class PlaylistHeaderTitleTest {

    private static JSONObject obj(String json) throws Exception {
        return new JSONObject(json);
    }

    @Test
    public void responsiveHeaderRuns() throws Exception {
        JSONObject page = obj("{\"header\":{" +
                "\"musicResponsiveHeaderRenderer\":{" +
                "\"title\":{\"runs\":[{\"text\":\"My \"},{\"text\":\"Mix\"}]}}}}");
        assertEquals("My Mix", YtMusic.playlistHeaderTitle(page, 0));
    }

    @Test
    public void detailHeaderSimpleText() throws Exception {
        JSONObject page = obj("{\"contents\":{" +
                "\"musicDetailHeaderRenderer\":{" +
                "\"title\":{\"simpleText\":\"Liked videos\"}}}}");
        assertEquals("Liked videos", YtMusic.playlistHeaderTitle(page, 0));
    }

    @Test
    public void deepNestedTree() throws Exception {
        // page.contents[0].singleColumnBrowseResultsRenderer.tabs[0]
        //   .tabRenderer.content.sectionListRenderer.contents[0]
        //   .itemSectionRenderer.musicPlaylistHeaderRenderer.title
        JSONObject header = new JSONObject()
                .put("musicPlaylistHeaderRenderer",
                        new JSONObject().put("title",
                                new JSONObject().put("simpleText", "Deep")));
        JSONObject itemSection = new JSONObject().put("itemSectionRenderer", header);
        JSONObject sectionList = new JSONObject().put("contents",
                new JSONArray().put(itemSection));
        JSONObject tabContent = new JSONObject().put("sectionListRenderer", sectionList);
        JSONObject singleColumn = new JSONObject().put("tabs",
                new JSONArray().put(new JSONObject().put("tabRenderer",
                        new JSONObject().put("content", tabContent))));
        JSONObject page = new JSONObject().put("contents",
                new JSONArray().put(singleColumn));
        assertEquals("Deep", YtMusic.playlistHeaderTitle(page, 0));
    }

    @Test
    public void pageTitleFallback() throws Exception {
        JSONObject page = obj("{\"pageHeaderRenderer\":{\"pageTitle\":\"Fallback\"}}");
        assertEquals("Fallback", YtMusic.playlistHeaderTitle(page, 0));
    }

    @Test
    public void noHeaderYieldsNull() throws Exception {
        JSONObject page = obj("{\"contents\":{\"sectionListRenderer\":{}}}");
        assertNull(YtMusic.playlistHeaderTitle(page, 0));
        assertNull(YtMusic.playlistHeaderTitle(new JSONObject(), 0));
        assertNull(YtMusic.playlistHeaderTitle(null, 0));
    }

    @Test
    public void emptyTitleFallsThrough() throws Exception {
        // An empty header title must not win over a deeper real one.
        JSONObject page = obj("{\"header\":{\"musicDetailHeaderRenderer\":{" +
                "\"title\":{\"simpleText\":\"\"}}}," +
                "\"contents\":{\"musicResponsiveHeaderRenderer\":{" +
                "\"title\":{\"simpleText\":\"Real\"}}}}");
        assertEquals("Real", YtMusic.playlistHeaderTitle(page, 0));
    }
}
