package com.ylight.app.cache;

import java.util.List;

/**
 * Persistent index of automatic cache entries and their download queue.
 * Implemented by the app's SQLite store; pure Java so the resolver and the
 * cache service share one contract.
 */
public interface CacheStore {

    CacheEntry findEntry(String videoId);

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
