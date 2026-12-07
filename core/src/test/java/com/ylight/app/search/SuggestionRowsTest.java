package com.ylight.app.search;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SuggestionRowsTest {

    @Test
    public void serverRowsFirstThenFilteredHistory() {
        List<SuggestionRows.Row> rows = SuggestionRows.merge(
                "Suggestions", "Recent",
                Arrays.asList("adele hello", "adele live"),
                Arrays.asList("adele hello", "adele slowed", "rihanna"),
                "adele");
        // header + 2 server suggestions + recent header + 1 history (dupe dropped,
        // rihanna filtered by prefix)
        assertEquals(5, rows.size());
        assertTrue(rows.get(0).header);
        assertEquals("Suggestions", rows.get(0).text);
        assertEquals("adele hello", rows.get(1).text);
        assertEquals("adele live", rows.get(2).text);
        assertTrue(rows.get(3).header);
        assertEquals("Recent", rows.get(3).text);
        assertEquals("adele slowed", rows.get(4).text);
    }

    @Test
    public void historyOnlyWhenServerEmpty() {
        List<SuggestionRows.Row> rows = SuggestionRows.merge(
                "Suggestions", "Recent", null,
                Arrays.asList("adele live", "rihanna"), "ade");
        // Prefix filter keeps "adele live" only; no server header at all.
        assertEquals(2, rows.size());
        assertTrue(rows.get(0).header);
        assertEquals("Recent", rows.get(0).text);
        assertEquals("adele live", rows.get(1).text);
    }

    @Test
    public void emptyWhenNothingMatches() {
        List<SuggestionRows.Row> rows = SuggestionRows.merge(
                "S", "R", Collections.<String>emptyList(),
                Collections.<String>emptyList(), "xyz");
        assertTrue(rows.isEmpty());
    }
}
