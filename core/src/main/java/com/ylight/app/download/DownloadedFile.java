package com.ylight.app.download;

/** Metadata read from one downloaded local media file. */
public final class DownloadedFile {

    public final String filePath;
    public final String videoId;
    public final String title;
    public final String author;
    public final String album;
    public final long durationMs;
    public final long sizeBytes;
    public final long modifiedMs;
    public final String mimeType;

    public DownloadedFile(String filePath, String videoId, String title,
                          String author, String album, long durationMs,
                          long sizeBytes, long modifiedMs, String mimeType) {
        this.filePath = filePath;
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.album = album;
        this.durationMs = Math.max(0L, durationMs);
        this.sizeBytes = Math.max(0L, sizeBytes);
        this.modifiedMs = modifiedMs;
        this.mimeType = mimeType;
    }

    public String durationText() {
        return LocalMediaTags.formatDuration(durationMs);
    }
}
