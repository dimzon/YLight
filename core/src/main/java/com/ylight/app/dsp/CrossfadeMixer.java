package com.ylight.app.dsp;

/**
 * Equal-power crossfade gain curves (constant perceived loudness): at
 * progress p in [0,1] the outgoing gain is cos(p*pi/2) and the incoming
 * gain is sin(p*pi/2), so gainOut^2 + gainIn^2 = 1. Pure Java, shared by
 * the playback engine and its JVM tests.
 */
public final class CrossfadeMixer {

    private CrossfadeMixer() {
    }

    /** Outgoing (fading out) gain at progress p in [0,1]. */
    public static float gainOut(double p) {
        return (float) Math.cos(clamp01(p) * Math.PI / 2.0);
    }

    /** Incoming (fading in) gain at progress p in [0,1]. */
    public static float gainIn(double p) {
        return (float) Math.sin(clamp01(p) * Math.PI / 2.0);
    }

    private static double clamp01(double p) {
        if (p < 0.0) {
            return 0.0;
        }
        return Math.min(p, 1.0);
    }
}
