package com.ylight.app.cache;

/** A queued, running, paused or failed automatic-cache download. */
public final class CacheJob {

    public static final int STATE_QUEUED = 0;
    public static final int STATE_RUNNING = 1;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_FAILED = 3;

    public final long id;
    public final String videoId;
    public final String title;
    public final String author;
    public final String thumbnailUrl;
    /** 0 = high, 1 = medium, 2 = low (lower is better). */
    public final int quality;
    public final int state;
    public final String error;
    public final long createdAtMs;
    /** Live byte progress; 0/-1 unless the job is currently downloading. */
    public final long writtenBytes;
    public final long totalBytes;

    public CacheJob(long id, String videoId, String title, String author,
                    String thumbnailUrl, int quality, int state, String error,
                    long createdAtMs) {
        this(id, videoId, title, author, thumbnailUrl, quality, state, error,
                createdAtMs, 0L, -1L);
    }

    public CacheJob(long id, String videoId, String title, String author,
                    String thumbnailUrl, int quality, int state, String error,
                    long createdAtMs, long writtenBytes, long totalBytes) {
        this.id = id;
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.thumbnailUrl = thumbnailUrl;
        this.quality = quality;
        this.state = state;
        this.error = error;
        this.createdAtMs = createdAtMs;
        this.writtenBytes = Math.max(0L, writtenBytes);
        this.totalBytes = totalBytes;
    }

    public CacheJob withProgress(long written, long total) {
        return new CacheJob(id, videoId, title, author, thumbnailUrl, quality,
                state, error, createdAtMs, written, total);
    }

    public CacheJob(long id, String videoId, String title, String author,
                    String thumbnailUrl, int quality) {
        this(id, videoId, title, author, thumbnailUrl, quality,
                STATE_QUEUED, null, System.currentTimeMillis());
    }
}
