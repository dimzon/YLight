package com.ylight.app.cache;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Persistent index of automatic cache entries and their download queue.
 * Implemented by the app's SQLite store; pure Java so the resolver and the
 * cache service share one contract.
 */
public interface CacheStore {

    CacheEntry findEntry(String videoId);

    /** Ids from the given set that have a usable cache file on disk. */
    default Set<String> cachedIds(Collection<String> videoIds) {
        Set<String> out = new HashSet<>();
        if (videoIds != null) {
            for (String id : videoIds) {
                CacheEntry e = id != null ? findEntry(id) : null;
                if (e != null && e.filePath != null
                        && new java.io.File(e.filePath).length() > 0) {
                    out.add(id);
                }
            }
        }
        return out;
    }

    /** Inserts or replaces the entry for its video id. */
    void putEntry(CacheEntry entry);

    void touchEntry(String videoId, long atMs);

    /** Least recently used first, for eviction. */
    List<CacheEntry> lruEntries();

    void removeEntry(String videoId);

    void clearEntries();

    long entryBytes();

    // ------------------------------------------------------------- jobs

    /** Inserts a queued job; an existing row for the same video is replaced. */
    void enqueueJob(CacheJob job);

    /** Oldest queued job, or null. */
    CacheJob nextJob();

    void setJobState(long id, int state, String error);

    /** A killed process leaves RUNNING rows; put them back in the queue. */
    void resetRunningJobs();

    void pauseQueuedJobs();

    void resumePausedJobs();

    void removeJob(long id);

    void clearJobs();

    List<CacheJob> jobs();
}
