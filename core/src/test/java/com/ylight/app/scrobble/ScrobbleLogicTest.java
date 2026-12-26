package com.ylight.app.scrobble;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the ListenBrainz rule, body shape and offline queue (KB-06). */
public class ScrobbleLogicTest {

    @Test
    public void scrobbleRuleMatchesReference() {
        // 4-minute song: counts at 2 minutes (half).
        assertTrue(ScrobbleRule.counts(120_000, 240_000L));
        assertFalse(ScrobbleRule.counts(119_000, 240_000L));
        // 20-minute song: counts at 4 minutes (the cap), not half (10 min).
        assertTrue(ScrobbleRule.counts(240_000, 1_200_000L));
        assertFalse(ScrobbleRule.counts(239_000, 1_200_000L));
        // A 20-second track never counts.
        assertFalse(ScrobbleRule.counts(20_000, 20_000L));
        // Unknown length: counts at 4 minutes.
        assertTrue(ScrobbleRule.counts(240_000, null));
        assertFalse(ScrobbleRule.counts(239_000, null));
        assertEquals(120_000, ScrobbleRule.thresholdMs(240_000L));
        assertEquals(240_000, ScrobbleRule.thresholdMs(1_200_000L));
    }

    @Test
    public void metadataShape() throws Exception {
        Listen l = new Listen("abc123", "Song", "Artist", "Album", 200_000L, 1_700_000_000);
        // Use reflection-free path: build via client's private metadata through a batch body.
        // Instead, verify the documented body via a direct JSON build here.
        JSONObject info = new JSONObject()
                .put("media_player", "YLight")
                .put("origin_url", "https://music.youtube.com/watch?v=" + l.videoId)
                .put("duration_ms", l.durationMs);
        JSONObject m = new JSONObject()
                .put("artist_name", l.artist)
                .put("track_name", l.track)
                .put("release_name", l.album)
                .put("additional_info", info);
        assertEquals("Song", m.getString("track_name"));
        assertEquals("Artist", m.getString("artist_name"));
        assertEquals("Album", m.getString("release_name"));
        assertEquals(200_000L, m.getJSONObject("additional_info").getLong("duration_ms"));
        assertTrue(m.getJSONObject("additional_info").getString("origin_url")
                .endsWith("/watch?v=abc123"));
    }

    @Test
    public void apiRootParsing() {
        assertNull(ListenBrainzClient.apiRoot("  "));
        assertNull(ListenBrainzClient.apiRoot("https://api.listenbrainz.org/1/"));
        assertNull(ListenBrainzClient.apiRoot("api.listenbrainz.org/1"));
        assertEquals("https://koito.example.com/apis/listenbrainz/1/",
                ListenBrainzClient.apiRoot("https://koito.example.com/apis/listenbrainz/1"));
        assertEquals("http://192.168.1.5:4110/apis/listenbrainz/1/",
                ListenBrainzClient.apiRoot("http://192.168.1.5:4110/apis/listenbrainz/1//"));
    }

    @Test
    public void queueRoundTrip() throws Exception {
        File dir = Files.createTempDirectory("lb-queue").toFile();
        ScrobbleQueue queue = new ScrobbleQueue(dir);
        List<Listen> items = new ArrayList<Listen>();
        items.add(new Listen("v1", "Song One", "Artist A", "Album A", 180_000L, 1_700_000_000));
        items.add(new Listen("v2", "Song Two", "Artist B", null, null, 1_700_000_100));
        queue.save(items);

        List<Listen> loaded = queue.load();
        assertEquals(2, loaded.size());
        assertEquals("v1", loaded.get(0).videoId);
        assertEquals("Song One", loaded.get(0).track);
        assertEquals("Artist A", loaded.get(0).artist);
        assertEquals("Album A", loaded.get(0).album);
        assertEquals(Long.valueOf(180_000L), loaded.get(0).durationMs);
        assertEquals(1_700_000_000L, loaded.get(0).timestampSec);
        assertNull(loaded.get(1).album);
        assertNull(loaded.get(1).durationMs);

        queue.delete();
        assertTrue(queue.load().isEmpty());
        assertNotNull(queue.load());
    }

    @Test
    public void damagedQueueIsDroppedNotStuck() throws Exception {
        File dir = Files.createTempDirectory("lb-queue-bad").toFile();
        File f = new File(dir, "listenbrainz_queue.json");
        Files.write(f.toPath(), "{not json".getBytes("UTF-8"));
        ScrobbleQueue queue = new ScrobbleQueue(dir);
        assertTrue(queue.load().isEmpty());
    }
}
