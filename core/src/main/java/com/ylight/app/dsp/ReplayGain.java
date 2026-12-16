package com.ylight.app.dsp;

/**
 * ReplayGain tag parsing and peak protection. Tags are plain strings such as
 * {@code "-7.23 dB"} (sometimes with a Unicode minus) and peaks are linear.
 */
public final class ReplayGain {

    private ReplayGain() {
    }

    /** Parses a gain tag; returns NaN when the value is missing or invalid. */
    public static float parseGainDb(String value) {
        if (value == null) {
            return Float.NaN;
        }
        String s = value.replace('\u2212', '-').trim();
        if (s.toLowerCase(java.util.Locale.US).endsWith("db")) {
            s = s.substring(0, s.length() - 2).trim();
        }
        try {
            return Float.parseFloat(s);
        } catch (NumberFormatException e) {
            return Float.NaN;
        }
    }

    /** Parses a peak tag; returns NaN when missing or invalid. */
    public static float parsePeak(String value) {
        if (value == null) {
            return Float.NaN;
        }
        try {
            return Float.parseFloat(value.trim());
        } catch (NumberFormatException e) {
            return Float.NaN;
        }
    }

    /**
     * Lowers a positive gain so that {@code peak * gain} stays under the
     * ceiling. Negative gains are never raised.
     */
    public static float protectGain(float gainDb, float peak, float ceilingDb) {
        if (Float.isNaN(gainDb)) {
            return 0f;
        }
        if (peak <= 0f || Float.isNaN(peak)) {
            return gainDb;
        }
        float ceiling = (float) Math.pow(10.0, ceilingDb / 20.0);
        float maxGainDb = (float) (20.0 * Math.log10(ceiling / peak));
        return Math.min(gainDb, maxGainDb);
    }
}
