package com.ylight.app.remux;

/** Metadata to embed into a remuxed audio container (no transcoding). */
public final class RemuxMetadata {

    public final String title;
    public final String artist;
    public final String album;
    /** JPEG or PNG cover bytes, or null. */
    public final byte[] cover;
    public final boolean coverIsPng;
    /** Original YouTube video id, written to extended tags. */
    public final String videoId;

    public RemuxMetadata(String title, String artist, String album,
                         byte[] cover, boolean coverIsPng, String videoId) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.cover = cover;
        this.coverIsPng = coverIsPng;
        this.videoId = videoId;
    }

    public boolean isEmpty() {
        return blank(title) && blank(artist) && blank(album) && blank(videoId)
                && (cover == null || cover.length == 0);
    }

    public static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
