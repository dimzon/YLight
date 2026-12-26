package com.ylight.app.innertube;

import org.json.JSONObject;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/** JVM test for YTM search suggestions (KB-08d), live guest fixture. */
public class SearchSuggestionsParseTest {

    private static String readResource(String name) throws Exception {
        InputStream stream = SearchSuggestionsParseTest.class.getClassLoader()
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
    public void parsesTermsAndHits() throws Exception {
        JSONObject response = new JSONObject(readResource("search-suggestions.json"));
        YtMusic.SearchSuggestions suggestions = YtMusic.parseSearchSuggestions(response);

        // Live fixture for "daft": 6 terms (daft punk, ...) and 5 hit cards.
        assertFalse("terms", suggestions.terms.isEmpty());
        assertTrue("daft punk term", suggestions.terms.contains("daft punk"));
        assertFalse("hit cards", suggestions.hits.isEmpty());
        for (YtMusic.MixCard card : suggestions.hits) {
            assertNotNull("card browse id", card.browseId);
            assertFalse("card browse id", card.browseId.isEmpty());
        }
    }

    @Test
    public void toleratesEmpty() {
        YtMusic.SearchSuggestions suggestions =
                YtMusic.parseSearchSuggestions(new JSONObject());
        assertTrue(suggestions.terms.isEmpty());
        assertTrue(suggestions.hits.isEmpty());
    }
}
