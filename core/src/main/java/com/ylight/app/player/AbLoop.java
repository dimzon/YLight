package com.ylight.app.player;

/**
 * A-B repeat: a stretch of the playing track, played over and over. Belongs
 * to that track and goes when another one plays. Pure rules, no UI state.
 *
 * <p>The loop is a start and an end in ms; either can be set first. Playback
 * checks the position each tick and seeks back to the start past the end.
 */
public final class AbLoop {

    /** Minimum loop length: a shorter stretch is no loop at all. */
    public static final long MIN_LEN_MS = 250;

    private final String videoId;
    private Long startMs;
    private Long endMs;

    public AbLoop(String videoId) {
        this.videoId = videoId;
    }

    public String videoId() {
        return videoId;
    }

    public Long startMs() {
        return startMs;
    }

    public Long endMs() {
        return endMs;
    }

    public boolean isComplete() {
        return startMs != null && endMs != null && endMs - startMs >= MIN_LEN_MS;
    }

    /** Sets the start; clears an end that would make the loop too short. */
    public void setStart(long ms) {
        startMs = Math.max(0, ms);
        if (endMs != null && endMs - startMs < MIN_LEN_MS) {
            endMs = null;
        }
    }

    /** Sets the end; clears a start that would make the loop too short. */
    public void setEnd(long ms) {
        endMs = Math.max(0, ms);
        if (startMs != null && endMs - startMs < MIN_LEN_MS) {
            startMs = null;
        }
    }

    public void clear() {
        startMs = null;
        endMs = null;
    }

    /**
     * Where playback should go for the current position: back to the start
     * when the position reached the end of a complete loop, else -1.
     */
    public long seekTargetMs(long positionMs) {
        if (!isComplete()) {
            return -1;
        }
        return positionMs >= endMs ? startMs : -1;
    }
}
