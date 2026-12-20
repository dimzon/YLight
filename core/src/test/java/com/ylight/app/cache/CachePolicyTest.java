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

    @Test
    public void formatCheckFollowsDownloadFormatSetting() {
        int m4a = com.ylight.app.core.UserSettings.DOWNLOAD_M4A;
        int mka = com.ylight.app.core.UserSettings.DOWNLOAD_MKA;
        CacheEntry mp4 = new CacheEntry("a", "t", null, null, "/tmp/a.m4a",
                "audio/mp4; codecs=\"mp4a.40.2\"", 140, 0, 1, 0, 0);
        CacheEntry webm = new CacheEntry("b", "t", null, null, "/tmp/b.webm",
                "audio/webm; codecs=\"opus\"", 251, 0, 1, 0, 0);
        assertTrue("mp4 matches M4A setting", CachePolicy.matchesFormat(mp4, m4a));
        assertFalse("mp4 is stale for MKA setting", CachePolicy.matchesFormat(mp4, mka));
        assertTrue("webm matches MKA setting", CachePolicy.matchesFormat(webm, mka));
        assertFalse("webm is stale for M4A setting", CachePolicy.matchesFormat(webm, m4a));
        assertFalse(CachePolicy.matchesFormat(null, m4a));
        CacheEntry unknown = new CacheEntry("c", "t", null, null, null, null,
                0, 0, 0, 0, 0);
        assertFalse(CachePolicy.matchesFormat(unknown, m4a));
        assertTrue(CachePolicy.matchesFormatMime("audio/mp4", m4a));
        assertFalse(CachePolicy.matchesFormatMime("audio/webm", m4a));
        assertTrue(CachePolicy.matchesFormatMime("audio/webm; codecs=\"opus\"", mka));
        assertFalse(CachePolicy.matchesFormatMime(null, mka));
        assertTrue("matching format and quality is usable",
                CachePolicy.usable(mp4, 0, m4a));
        assertFalse("stale container is not usable",
                CachePolicy.usable(mp4, 0, mka));
        CacheEntry mediumWebm = new CacheEntry("d", "t", null, null,
                "/tmp/d.webm", "audio/webm; codecs=\"opus\"", 251, 1, 1, 0, 0);
        assertFalse("lower quality is not usable for high",
                CachePolicy.usable(mediumWebm, 0, mka));
        assertTrue("lower quality is usable for medium",
                CachePolicy.usable(mediumWebm, 1, mka));
    }

    private static CacheEntry entry(String id, long size) {
        return new CacheEntry(id, id, null, null, "/tmp/" + id, "audio/mp4",
                251, 0, size, 0, 0);
    }
}
