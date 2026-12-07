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
 * JVM tests for the vendored SectionTab-based parsers over captured TV
 * responses: Home ("default" browse, 3 shelves / 17 tiles) and one channel
 * feed (15 tiles).
 */
public class HomeChannelParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = HomeChannelParseTest.class.getClassLoader()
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
    public void parsesHomeFeed() throws Exception {
        JSONObject root = new JSONObject(readResource("home.json"));
        List<Track> videos = YtMusic.parseHome(root);

        // 17 tiles on the home shelf set; 3 are channel tiles without video ids.
        assertEquals("home videos", 14, videos.size());
        for (Track track : videos) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
            assertNotNull("author", track.author);
        }
    }

    @Test
    public void parsesChannelFeed() throws Exception {
        JSONObject root = new JSONObject(readResource("channel.json"));
        List<Track> videos = YtMusic.parseChannelFeed(root);

        assertEquals("channel videos", 15, videos.size());
        for (Track track : videos) {
            assertNotNull("videoId", track.videoId);
            assertFalse("videoId empty", track.videoId.isEmpty());
            assertNotNull("title", track.title);
        }
        Track first = videos.get(0);
        assertTrue("title non-empty", first.title.length() > 0);
    }
}
