package com.ylight.app.scrobble;

/** One scrobble: a track the user heard, with the metadata ListenBrainz wants. */
public final class Listen {

    public final String videoId;
    public final String track;
    public final String artist;
    /** Album name, or null when unknown. */
    public final String album;
    /** Track length in ms, or null when unknown. */
    public final Long durationMs;
    /** Unix time the listen happened, in seconds. */
    public final long timestampSec;

    public Listen(String videoId, String track, String artist, String album,
                  Long durationMs, long timestampSec) {
        this.videoId = videoId;
        this.track = track;
        this.artist = artist;
        this.album = album;
        this.durationMs = durationMs;
        this.timestampSec = timestampSec;
    }
}
