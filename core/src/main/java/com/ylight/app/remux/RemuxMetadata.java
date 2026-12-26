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
    /** Lyrics text (synced LRC when available, else plain), or null. */
    public final String lyrics;

    public RemuxMetadata(String title, String artist, String album,
                         byte[] cover, boolean coverIsPng, String videoId) {
        this(title, artist, album, cover, coverIsPng, videoId, null);
    }

    public RemuxMetadata(String title, String artist, String album,
                         byte[] cover, boolean coverIsPng, String videoId,
                         String lyrics) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.cover = cover;
        this.coverIsPng = coverIsPng;
        this.videoId = videoId;
        this.lyrics = lyrics;
    }

    public boolean isEmpty() {
        return blank(title) && blank(artist) && blank(album) && blank(videoId)
                && blank(lyrics) && (cover == null || cover.length == 0);
    }

    public static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
