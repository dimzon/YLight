package com.ylight.app.download;

/**
 * One pinned download queued in the active in-memory queue. Completed
 * downloads live in their files (tags are the source of truth).
 */
public final class DownloadJob {

    public static final int STATE_QUEUED = 0;
    public static final int STATE_RUNNING = 1;
    public static final int STATE_PAUSED = 2;
    public static final int STATE_FAILED = 3;

    public final long id;
    public final String videoId;
    public final String title;
    public final String author;
    public final String album;
    public final String durationText;
    public final String thumbnailUrl;
    public final int state;
    public final String error;
    public final long writtenBytes;
    public final long totalBytes;
    public final long createdAtMs;

    public DownloadJob(long id, String videoId, String title, String author,
                       String album, String durationText, String thumbnailUrl,
                       int state, String error, long writtenBytes, long totalBytes,
                       long createdAtMs) {
        this.id = id;
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.album = album;
        this.durationText = durationText;
        this.thumbnailUrl = thumbnailUrl;
        this.state = state;
        this.error = error;
        this.writtenBytes = Math.max(0L, writtenBytes);
        this.totalBytes = totalBytes;
        this.createdAtMs = createdAtMs;
    }

    public DownloadJob(String videoId, String title, String author, String album,
                       String durationText, String thumbnailUrl, long createdAtMs) {
        this(0L, videoId, title, author, album, durationText, thumbnailUrl,
                STATE_QUEUED, null, 0L, -1L, createdAtMs);
    }

    public boolean isActive() {
        return state == STATE_QUEUED || state == STATE_RUNNING
                || state == STATE_PAUSED;
    }

    public boolean isRunning() {
        return state == STATE_RUNNING;
    }

    public boolean isPaused() {
        return state == STATE_PAUSED;
    }

    public boolean isFailed() {
        return state == STATE_FAILED;
    }
}
