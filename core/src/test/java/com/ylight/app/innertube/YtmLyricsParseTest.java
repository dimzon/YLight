package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/**
 * JVM tests for the YouTube Music lyrics tab (KB-02): the MPLY tab id in
 * watch-next and the plain text of its browse page. Fixtures are live guest
 * responses captured on the wire (Rick Astley - Never Gonna Give You Up).
 */
public class YtmLyricsParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = YtmLyricsParseTest.class.getClassLoader()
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
    public void findsLyricsTabBrowseId() throws Exception {
        JSONObject next = new JSONObject(readResource("next-related.json"));
        String browseId = YtMusic.lyricsBrowseId(next);
        assertNotNull("MPLY tab", browseId);
        assertTrue("browse id", browseId.startsWith("MPLY"));
    }

    @Test
    public void parsesLyricsText() throws Exception {
        JSONObject page = new JSONObject(readResource("lyrics-ytm.json"));
        String text = YtMusic.parseLyricsText(page);
        assertNotNull("lyrics", text);
        assertTrue("first line", text.startsWith("We're no strangers to love"));
        assertTrue("chorus", text.contains("Never gonna give you up"));
        // Plain text, line breaks preserved between runs.
        assertTrue("multiline", text.contains("\n"));
    }

    @Test
    public void toleratesMissingShelf() {
        assertNull(YtMusic.parseLyricsText(new JSONObject()));
    }
}
