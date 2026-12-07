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
