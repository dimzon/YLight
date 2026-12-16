package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public final class DitherTest {

    @Test
    public void tpdfStaysWithinOneLsb() {
        Dither dither = new Dither(1234);
        float lsb = 1f / 32768f;
        int frames = 50000;
        float[] buf = new float[frames * 2];
        dither.process(buf, 0, frames, 2, lsb);
        double sum = 0;
        boolean nonzero = false;
        for (float v : buf) {
            assertTrue(Math.abs(v) <= lsb + 1e-9f);
            sum += v;
            nonzero |= v != 0f;
        }
        assertTrue(nonzero);
        double mean = sum / buf.length;
        assertTrue("mean " + mean, Math.abs(mean) < 0.05 * lsb);
    }
}
