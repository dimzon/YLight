package com.ylight.app.cache;

/**
 * Live progress of the automatic-cache worker: current batch position,
 * current track and byte progress. Not persisted; a restarted process starts
 * over from the queued jobs still in the store.
 */
public final class CacheProgress {

    public final boolean active;
    public final boolean paused;
    public final int current;
    public final int total;
    public final String videoId;
    public final String title;
    public final long writtenBytes;
    public final long totalBytes;

    public CacheProgress(boolean active, boolean paused, int current, int total,
                         String videoId, String title,
                         long writtenBytes, long totalBytes) {
        this.active = active;
        this.paused = paused;
        this.current = Math.max(0, current);
        this.total = Math.max(0, total);
        this.videoId = videoId;
        this.title = title;
        this.writtenBytes = Math.max(0L, writtenBytes);
        this.totalBytes = totalBytes;
    }

    public static CacheProgress idle() {
        return new CacheProgress(false, false, 0, 0, null, null, 0L, -1L);
    }

    /** -1 when the total size is unknown. */
    public int percent() {
        if (totalBytes <= 0L) {
            return -1;
        }
        return (int) Math.max(0L, Math.min(100L,
                writtenBytes * 100L / totalBytes));
    }
}
