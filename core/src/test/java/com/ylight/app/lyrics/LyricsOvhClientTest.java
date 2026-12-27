package com.ylight.app.lyrics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class LyricsOvhClientTest {

    @Test
    public void parsesPlainLines() throws Exception {
        LyricsClient.Document doc = LyricsOvhClient.parseResponse(
                new JSONObject("{\"lyrics\":\"Hello\\nWorld\\n\"}"));
        assertNotNull(doc);
        assertFalse(doc.isSynced());
        assertEquals("lyrics.ovh", doc.source);
        assertEquals(2, doc.plain.size());
        assertEquals("Hello", doc.plain.get(0));
        assertEquals("World", doc.plain.get(1));
    }

    @Test
    public void emptyLyricsIsNull() throws Exception {
        assertNull(LyricsOvhClient.parseResponse(new JSONObject("{\"lyrics\":\"\"}")));
        assertNull(LyricsOvhClient.parseResponse(null));
    }
}
