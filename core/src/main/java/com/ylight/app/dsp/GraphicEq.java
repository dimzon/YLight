package com.ylight.app.dsp;

/**
 * Helpers for the classic 10-band graphic equalizer.
 */
public final class GraphicEq {

    /** ISO octave centres used by the graphic EQ. */
    public static final float[] ISO_FREQS = {
            31.5f, 63f, 125f, 250f, 500f, 1_000f, 2_000f, 4_000f, 8_000f, 16_000f
    };

    private static final float PEAK_Q = 1.41f;

    private GraphicEq() {
    }

    /** Converts 10 slider gains into bands: shelves at the ends, peaks between. */
    public static EqBand[] toBands(float[] gainsDb) {
        if (gainsDb == null || gainsDb.length != ISO_FREQS.length) {
            throw new IllegalArgumentException("expected " + ISO_FREQS.length + " gains");
        }
        EqBand[] bands = new EqBand[gainsDb.length];
        for (int i = 0; i < gainsDb.length; i++) {
            EqBand.Type type = i == 0
                    ? EqBand.Type.LOW_SHELF
                    : i == gainsDb.length - 1 ? EqBand.Type.HIGH_SHELF : EqBand.Type.PEAK;
            bands[i] = new EqBand(type, ISO_FREQS[i], gainsDb[i], PEAK_Q);
        }
        return bands;
    }

    public static float[] flat() {
        return new float[ISO_FREQS.length];
    }
}
