package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for search top result and spelling (KB-08a), synthetic shapes. */
public class SearchLeadParseTest {

    private static JSONObject cardShelf(String title, String browseId) {
        return new JSONObject()
                .put("musicCardShelfRenderer", new JSONObject()
                        .put("title", new JSONObject().put("runs",
                                new org.json.JSONArray().put(new JSONObject()
                                        .put("text", title)
                                        .put("navigationEndpoint", new JSONObject()
                                                .put("browseEndpoint", new JSONObject()
                                                        .put("browseId", browseId))))))
                        .put("subtitle", new JSONObject().put("runs",
                                new org.json.JSONArray().put(new JSONObject()
                                        .put("text", "Artist")))));
    }

    @Test
    public void parsesTopResult() throws Exception {
        JSONObject response = new JSONObject()
                .put("contents", cardShelf("Daft Punk", "UC_kRDKYrUlrbtrSiyu5Tflg"));
        YtMusic.MixCard top = YtMusic.parseTopResult(response);
        assertNotNull("top result", top);
        assertEquals("Daft Punk", top.title);
        assertEquals("UC_kRDKYrUlrbtrSiyu5Tflg", top.browseId);
    }

    @Test
    public void parsesSpelling() throws Exception {
        JSONObject showing = new JSONObject()
                .put("contents", new JSONObject()
                        .put("itemSectionRenderer", new JSONObject()
                                .put("contents", new org.json.JSONArray()
                                        .put(new JSONObject()
                                                .put("showingResultsForRenderer", new JSONObject()
                                                        .put("correctedQuery", new JSONObject()
                                                                .put("runs", new org.json.JSONArray()
                                                                        .put(new JSONObject()
                                                                                .put("text", "metallica")))))))));
        assertEquals("metallica", YtMusic.parseSpelling(showing));

        JSONObject didYouMean = new JSONObject()
                .put("contents", new JSONObject()
                        .put("didYouMeanRenderer", new JSONObject()
                                .put("correctedQuery", new JSONObject()
                                        .put("runs", new org.json.JSONArray()
                                                .put(new JSONObject().put("text", "daft punk"))))));
        assertEquals("daft punk", YtMusic.parseSpelling(didYouMean));
    }

    @Test
    public void toleratesMissing() {
        assertNull(YtMusic.parseTopResult(new JSONObject()));
        assertNull(YtMusic.parseSpelling(new JSONObject()));
    }

    @Test
    public void parsesLiveTopResultAndSpelling() throws Exception {
        // Live guest fixtures captured on the wire.
        JSONObject lead = new JSONObject(readResource("search-lead.json"));
        YtMusic.MixCard top = YtMusic.parseTopResult(lead);
        assertNotNull("top result", top);
        assertEquals("Daft Punk", top.title);
        assertTrue("artist id", top.browseId != null && top.browseId.startsWith("UC"));

        JSONObject spelling = new JSONObject(readResource("search-spelling.json"));
        YtMusic.MixCard metalTop = YtMusic.parseTopResult(spelling);
        assertNotNull("top result", metalTop);
        assertEquals("Metallica", metalTop.title);
        assertEquals("metallica", YtMusic.parseSpelling(spelling));
    }

    private static String readResource(String name) throws Exception {
        java.io.InputStream stream = SearchLeadParseTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        byte[] buffer = new byte[16 * 1024];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), java.nio.charset.StandardCharsets.UTF_8);
    }
}
