package com.ylight.app.cache;

import com.ylight.app.core.UserSettings;

import java.util.ArrayList;
import java.util.List;

/**
 * Quality comparison and LRU eviction rules. Pure Java: the same rules apply
 * to playback, automatic caching and the settings screen.
 */
public final class CachePolicy {

    private CachePolicy() {
    }

    /**
     * A cached copy may be used when it is at least as good as requested.
     * Qualities use 0 = high, 1 = medium, 2 = low.
     */
    public static boolean sufficient(int cachedQuality, int requestedQuality) {
        return cachedQuality <= requestedQuality;
    }

    /**
     * True when the cached file is stored in the container the download format
     * setting asks for (M4A/AAC vs MKA/Opus). Quality alone cannot tell an old
     * M4A cache from the Opus copy the user switched the setting to.
     */
    public static boolean matchesFormat(CacheEntry entry, int downloadFormat) {
        if (entry == null || entry.mimeType == null) {
            return false;
        }
        String prefix = downloadFormat == UserSettings.DOWNLOAD_MKA
                ? "audio/webm" : "audio/mp4";
        return entry.mimeType.startsWith(prefix);
    }

    /**
     * Entries to delete so that {@code currentBytes + incomingBytes} fits the
     * limit. {@code lru} must be least-recently-used first. Pinned downloads
     * never appear in this list.
     */
    public static List<CacheEntry> selectForEviction(List<CacheEntry> lru,
                                                     long limitBytes,
                                                     long incomingBytes) {
        List<CacheEntry> evicted = new ArrayList<CacheEntry>();
        if (lru == null || lru.isEmpty()) {
            return evicted;
        }
        long total = 0;
        for (CacheEntry entry : lru) {
            total += Math.max(0, entry.sizeBytes);
        }
        for (CacheEntry entry : lru) {
            if (total + Math.max(0, incomingBytes) <= limitBytes) {
                break;
            }
            evicted.add(entry);
            total -= Math.max(0, entry.sizeBytes);
        }
        return evicted;
    }
}
