package com.ylight.app.search;

import com.ylight.app.core.Storage;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/** JVM tests for the recent-search store. */
public class SearchHistoryStoreTest {

    private static final class MapStorage implements Storage {
        final Map<String, String> map = new HashMap<String, String>();

        @Override
        public String get(String key) {
            return map.get(key);
        }

        @Override
        public void put(String key, String value) {
            map.put(key, value);
        }

        @Override
        public void remove(String key) {
            map.remove(key);
        }
    }

    @Test
    public void addsDeduplicatesAndPersists() {
        MapStorage storage = new MapStorage();
        SearchHistoryStore history = new SearchHistoryStore(storage);

        history.add("Riptide");
        history.add("Vance Joy");
        history.add("Riptide"); // moves back to the front, no duplicate

        assertEquals(2, history.queries().size());
        assertEquals("Riptide", history.queries().get(0));

        SearchHistoryStore reloaded = new SearchHistoryStore(storage);
        assertEquals(2, reloaded.queries().size());
        assertEquals("Riptide", reloaded.queries().get(0));

        reloaded.remove("Riptide");
        assertEquals(1, reloaded.queries().size());

        reloaded.clear();
        assertTrue(new SearchHistoryStore(storage).queries().isEmpty());
    }

    @Test
    public void capsAndSkipsBlanks() {
        SearchHistoryStore history = new SearchHistoryStore(new MapStorage());
        history.add("   ");
        history.add(null);
        assertTrue(history.queries().isEmpty());

        for (int i = 0; i < 30; i++) {
            history.add("query " + i);
        }
        assertEquals(20, history.queries().size());
        assertEquals("query 29", history.queries().get(0));
    }
}
