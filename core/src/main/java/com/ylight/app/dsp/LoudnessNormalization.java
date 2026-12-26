package com.ylight.app.dsp;

/**
 * Volume normalization for YouTube streams, from the loudness YouTube measured
 * for the track (playerConfig.audioConfig / format.loudnessDb, relative to its
 * -14 LUFS target).
 *
 * <p>Ported from ytm-rs/Aeri (Kinada) audio.rs Normalize: Off, Loud (-11 LUFS,
 * 3 dB above YouTube's target), Normal (-14 LUFS), Quiet (-19 LUFS, 5 dB
 * below). Quiet songs are turned up at most by MAX_BOOST_DB so a nearly silent
 * track does not get an extreme boost.
 */
public final class LoudnessNormalization {

    public static final int OFF = 0;
    public static final int LOUD = 1;
    public static final int NORMAL = 2;
    public static final int QUIET = 3;

    /** The most normalization turns a quiet song up, in dB. */
    public static final float MAX_BOOST_DB = 6f;

    private LoudnessNormalization() {
    }

    public static int clampMode(int mode) {
        return mode < OFF || mode > QUIET ? OFF : mode;
    }

    /** The chosen level, in dB from YouTube's -14 LUFS target. */
    public static float offsetDb(int mode) {
        switch (clampMode(mode)) {
            case LOUD:
                return 3f;
            case QUIET:
                return -5f;
            default:
                return 0f;
        }
    }

    /**
     * Gain in dB to bring a track measured at {@code loudnessDb} (relative to
     * YouTube's -14 LUFS target; positive = louder) to the chosen level:
     * loud songs are turned down, quiet ones up (at most MAX_BOOST_DB).
     * NaN when normalization is off or the loudness is unknown.
     */
    public static float gainDb(float loudnessDb, int mode) {
        int m = clampMode(mode);
        if (m == OFF || Float.isNaN(loudnessDb)) {
            return Float.NaN;
        }
        float gain = offsetDb(m) - loudnessDb;
        return Math.min(gain, MAX_BOOST_DB);
    }
}
