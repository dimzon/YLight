package com.ylight.app.innertube;

/** A playable YouTube track as shown in lists (search results, queue, playlists). */
public final class Track {

    public final String videoId;
    public final String title;
    public final String author;
    public final String durationText;
    public final String thumbnailUrl;

    public Track(String videoId, String title, String author, String durationText,
                 String thumbnailUrl) {
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.durationText = durationText;
        this.thumbnailUrl = thumbnailUrl;
    }

    @Override
    public String toString() {
        return title + " — " + author;
    }
}
