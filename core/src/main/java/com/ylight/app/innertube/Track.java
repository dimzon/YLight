package com.ylight.app.innertube;

/** A playable YouTube track as shown in lists (search results, queue, playlists). */
public final class Track {

    public final String videoId;
    public final String title;
    public final String author;
    public final String durationText;
    public final String thumbnailUrl;
    /**
     * Album name when the source states it structurally (an album page's own
     * title, or an album column); null in lists that carry no album context.
     * Never guessed from the title text.
     */
    public final String album;

    public Track(String videoId, String title, String author, String durationText,
                 String thumbnailUrl) {
        this(videoId, title, author, durationText, thumbnailUrl, null);
    }

    public Track(String videoId, String title, String author, String durationText,
                 String thumbnailUrl, String album) {
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.durationText = durationText;
        this.thumbnailUrl = thumbnailUrl;
        this.album = album;
    }

    /** Same track with album context attached (Track is immutable). */
    public Track withAlbum(String value) {
        return new Track(videoId, title, author, durationText, thumbnailUrl, value);
    }

    /** Same track with a duration label attached (Track is immutable). */
    public Track withDuration(String value) {
        return new Track(videoId, title, author, value, thumbnailUrl, album);
    }

    @Override
    public String toString() {
        return title + " — " + author;
    }
}
