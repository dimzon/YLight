package com.ylight.app.scrobble;

/**
 * Whether a play counts as a scrobble, the Last.fm/ListenBrainz rule: a track
 * of at least 30 seconds, heard for half its length or four minutes, whichever
 * is less. One of unknown length counts after four minutes. Tracks under 30
 * seconds never count.
 *
 * <p>Matches ytm-rs/Aeri (Kinada) history.rs counts().
 */
public final class ScrobbleRule {

    private static final long MIN_LEN_MS = 30_000;
    private static final long ENOUGH_MS = 240_000;

    private ScrobbleRule() {
    }

    public static boolean counts(long heardMs, Long lengthMs) {
        if (lengthMs != null && lengthMs > 0) {
            if (lengthMs < MIN_LEN_MS) {
                return false;
            }
            long need = Math.min(lengthMs / 2, ENOUGH_MS);
            return heardMs >= need;
        }
        return heardMs >= ENOUGH_MS;
    }

    /**
     * The heard time at which a track of {@code lengthMs} counts, in ms; the
     * value a progress check compares against.
     */
    public static long thresholdMs(Long lengthMs) {
        if (lengthMs != null && lengthMs > 0) {
            return Math.min(lengthMs / 2, ENOUGH_MS);
        }
        return ENOUGH_MS;
    }
}
