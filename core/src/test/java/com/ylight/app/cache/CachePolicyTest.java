package com.ylight.app.cache;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class CachePolicyTest {

    @Test
    public void qualityComparisonUsesLowerAsBetter() {
        assertTrue(CachePolicy.sufficient(0, 0));
        assertTrue(CachePolicy.sufficient(0, 1));
        assertTrue(CachePolicy.sufficient(0, 2));
        assertTrue(CachePolicy.sufficient(1, 1));
        assertTrue(CachePolicy.sufficient(1, 2));
        assertTrue(CachePolicy.sufficient(2, 2));
        assertFalse(CachePolicy.sufficient(1, 0));
        assertFalse(CachePolicy.sufficient(2, 0));
        assertFalse(CachePolicy.sufficient(2, 1));
    }

    @Test
    public void evictsLeastRecentlyUsedFirst() {
        List<CacheEntry> entries = new ArrayList<CacheEntry>(Arrays.asList(
                entry("a", 40), entry("b", 40), entry("c", 40)));
        List<CacheEntry> evicted = CachePolicy.selectForEviction(entries, 100, 0);
        assertEquals(1, evicted.size());
        assertEquals("a", evicted.get(0).videoId);
    }

    @Test
    public void reservesRoomForIncomingFile() {
        List<CacheEntry> entries = new ArrayList<CacheEntry>(Arrays.asList(
                entry("a", 40), entry("b", 40), entry("c", 40)));
        List<CacheEntry> evicted = CachePolicy.selectForEviction(entries, 100, 40);
        assertEquals(2, evicted.size());
        assertEquals("a", evicted.get(0).videoId);
        assertEquals("b", evicted.get(1).videoId);
    }

    @Test
    public void emptyCacheNeedsNothing() {
        assertTrue(CachePolicy.selectForEviction(
                new ArrayList<CacheEntry>(), 0, 10).isEmpty());
    }

    private static CacheEntry entry(String id, long size) {
        return new CacheEntry(id, id, null, null, "/tmp/" + id, "audio/mp4",
                251, 0, size, 0, 0);
    }
}
