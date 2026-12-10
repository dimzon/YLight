package com.ylight.app.cache;

/**
 * One automatically cached track. Pinned downloads live in the library's
 * downloads table instead and are never touched by cache eviction.
 */
public final class CacheEntry {

    public final String videoId;
    public final String title;
    public final String author;
    public final String thumbnailUrl;
    public final String filePath;
    public final String mimeType;
    public final int itag;
    /** 0 = high, 1 = medium, 2 = low (lower is better). */
    public final int quality;
    public final long sizeBytes;
    public final long lastUsedMs;
    public final long addedAtMs;

    public CacheEntry(String videoId, String title, String author,
                      String thumbnailUrl, String filePath, String mimeType,
                      int itag, int quality, long sizeBytes,
                      long lastUsedMs, long addedAtMs) {
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.thumbnailUrl = thumbnailUrl;
        this.filePath = filePath;
        this.mimeType = mimeType;
        this.itag = itag;
        this.quality = quality;
        this.sizeBytes = sizeBytes;
        this.lastUsedMs = lastUsedMs;
        this.addedAtMs = addedAtMs;
    }

    public CacheEntry withLastUsed(long atMs) {
        return new CacheEntry(videoId, title, author, thumbnailUrl, filePath,
                mimeType, itag, quality, sizeBytes, atMs, addedAtMs);
    }
}
