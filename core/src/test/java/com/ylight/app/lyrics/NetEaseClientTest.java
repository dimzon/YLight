package com.ylight.app.lyrics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.json.JSONObject;
import org.junit.Test;

public class NetEaseClientTest {

    @Test
    public void picksBestMatchingSong() throws Exception {
        JSONObject root = new JSONObject("{\"result\":{\"songs\":["
                + "{\"id\":222,\"name\":\"Yellow Submarine\",\"ar\":[{\"name\":\"The Beatles\"}]},"
                + "{\"id\":111,\"name\":\"Yellow\",\"ar\":[{\"name\":\"Coldplay\"}]},"
                + "{\"id\":333,\"name\":\"Yellow (Live)\",\"ar\":[{\"name\":\"Coldplay\"}]}"
                + "]}}");
        assertEquals(111L, NetEaseClient.parseSongId(root, "Yellow", "Coldplay"));
    }

    @Test
    public void picksRussianTitleAndArtist() throws Exception {
        JSONObject root = new JSONObject("{\"result\":{\"songs\":["
                + "{\"id\":24582817,\"name\":\"Группа крови\",\"ar\":[{\"name\":\"Кино\"}]}"
                + "]}}");
        assertEquals(24582817L, NetEaseClient.parseSongId(root, "Группа крови", "Кино"));
    }

    @Test
    public void noMatchingTitleReturnsNoId() throws Exception {
        JSONObject root = new JSONObject("{\"result\":{\"songs\":["
                + "{\"id\":1,\"name\":\"Another Song\",\"ar\":[{\"name\":\"Artist\"}]}"
                + "]}}");
        assertEquals(-1L, NetEaseClient.parseSongId(root, "Yellow", "Coldplay"));
    }

    @Test
    public void parsesSyncedLrc() throws Exception {
        JSONObject root = new JSONObject(
                "{\"lrc\":{\"lyric\":\"[00:01.00]Hello\\n[00:02.50]World\\n\"}}");
        LyricsClient.Document doc = NetEaseClient.parseLyric(root);
        assertNotNull(doc);
        assertTrue(doc.isSynced());
        assertEquals("NetEase", doc.source);
        List<Lyrics> lines = doc.synced;
        assertEquals(2, lines.size());
        assertEquals(1000L, lines.get(0).timeMs);
        assertEquals("Hello", lines.get(0).text);
        assertEquals(2500L, lines.get(1).timeMs);
    }

    @Test
    public void parsesPlainTextWhenNoTimestamps() throws Exception {
        JSONObject root = new JSONObject(
                "{\"lrc\":{\"lyric\":\"[ar:Artist]\\nHello\\nWorld\\n\"}}");
        LyricsClient.Document doc = NetEaseClient.parseLyric(root);
        assertNotNull(doc);
        assertTrue(!doc.isSynced());
        assertEquals("NetEase", doc.source);
        assertEquals(2, doc.plain.size());
        assertEquals("Hello", doc.plain.get(0));
    }

    @Test
    public void emptyLyricsIsNull() throws Exception {
        assertNull(NetEaseClient.parseLyric(new JSONObject("{\"lrc\":{\"lyric\":\"\"}}")));
        assertNull(NetEaseClient.parseLyric(null));
    }
}
