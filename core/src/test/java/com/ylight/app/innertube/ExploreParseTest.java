package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the Explore surfaces (KB-07): moods/genres buttons, charts.
 * Fixtures are live guest responses captured on the wire.
 */
public class ExploreParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = ExploreParseTest.class.getClassLoader()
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
    public void parsesMoodButtons() throws Exception {
        JSONObject page = new JSONObject(readResource("moods.json"));
        List<YtMusic.MoodGroup> groups = YtMusic.parseMoods(page);

        // Live fixture: 2 grid sections (11 + 26 buttons).
        assertEquals("groups", 2, groups.size());
        assertEquals("first group", 11, groups.get(0).buttons.size());
        assertEquals("second group", 26, groups.get(1).buttons.size());

        YtMusic.MoodButton first = groups.get(0).buttons.get(0);
        assertNotNull("button title", first.title);
        assertFalse("button title", first.title.isEmpty());
        assertNotNull("button params", first.params);
        assertFalse("button params", first.params.isEmpty());
        // A known button from the live page.
        boolean hasChill = false;
        for (YtMusic.MoodGroup group : groups) {
            for (YtMusic.MoodButton button : group.buttons) {
                if ("Chill".equals(button.title)) {
                    hasChill = true;
                }
            }
        }
        assertTrue("Chill present", hasChill);
    }

    @Test
    public void parsesCharts() throws Exception {
        JSONObject page = new JSONObject(readResource("charts.json"));
        YtMusic.Charts charts = YtMusic.parseCharts(page);

        // Live fixture: Video charts/Genres cards and Top artists/podcast rows.
        // This particular answer has no playable top-song rows, so top may be
        // empty; the point is cards and tracks parse without a crash.
        assertFalse("playlist cards", charts.playlists.isEmpty());
        for (YtMusic.MixCard card : charts.playlists) {
            assertNotNull("card browse id", card.browseId);
            assertFalse("card browse id", card.browseId.isEmpty());
        }
        for (Track track : charts.top) {
            assertNotNull("track id", track.videoId);
            assertFalse("track id", track.videoId.isEmpty());
        }
    }

    @Test
    public void toleratesGeoBlocked() throws Exception {
        // The "isn't available in your country" message has no grids/shelves.
        JSONObject run = new JSONObject()
                .put("text", "YouTube Music isn't available in your country");
        JSONObject message = new JSONObject()
                .put("text", new JSONObject().put("runs", new org.json.JSONArray().put(run)));
        JSONObject itemContent = new JSONObject()
                .put("messageRenderer", message);
        JSONObject itemSection = new JSONObject()
                .put("contents", new org.json.JSONArray().put(itemContent));
        JSONObject section = new JSONObject()
                .put("itemSectionRenderer", itemSection);
        JSONObject sectionList = new JSONObject()
                .put("contents", new org.json.JSONArray().put(section));
        JSONObject tabContent = new JSONObject()
                .put("sectionListRenderer", sectionList);
        JSONObject tabRenderer = new JSONObject()
                .put("content", tabContent);
        JSONObject tab = new JSONObject()
                .put("tabRenderer", tabRenderer);
        JSONObject single = new JSONObject()
                .put("tabs", new org.json.JSONArray().put(tab));
        JSONObject page = new JSONObject()
                .put("contents", new JSONObject()
                        .put("singleColumnBrowseResultsRenderer", single));

        assertTrue(YtMusic.parseMoods(page).isEmpty());
        YtMusic.Charts charts = YtMusic.parseCharts(page);
        assertTrue(charts.top.isEmpty());
        assertTrue(charts.playlists.isEmpty());
    }

    @Test
    public void toleratesMissingSections() {
        assertTrue(YtMusic.parseMoods(new JSONObject()).isEmpty());
        assertTrue(YtMusic.parseCharts(new JSONObject()).top.isEmpty());
    }
}
