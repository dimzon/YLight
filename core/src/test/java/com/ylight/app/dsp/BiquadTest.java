package com.ylight.app.dsp;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class BiquadTest {

    private static final double SR = 48000.0;

    @Test
    public void peakingBoostAtCenter() {
        Biquad b = new Biquad();
        b.setPeaking(SR, 1000, 6, 1.0);
        assertEquals(6.0, b.magnitudeDb(1000, SR), 0.05);
        assertEquals(0.0, b.magnitudeDb(20, SR), 0.15);
        assertEquals(0.0, b.magnitudeDb(20000, SR), 0.15);
    }

    @Test
    public void peakingCutAtCenter() {
        Biquad b = new Biquad();
        b.setPeaking(SR, 1000, -9, 1.4);
        assertEquals(-9.0, b.magnitudeDb(1000, SR), 0.05);
    }

    @Test
    public void lowShelfBoostsLowsOnly() {
        Biquad b = new Biquad();
        b.setLowShelf(SR, 200, 6);
        assertTrue(b.magnitudeDb(20, SR) > 5.5);
        assertEquals(0.0, b.magnitudeDb(10000, SR), 0.2);
    }

    @Test
    public void highShelfBoostsHighsOnly() {
        Biquad b = new Biquad();
        b.setHighShelf(SR, 4000, 6);
        assertTrue(b.magnitudeDb(16000, SR) > 5.5);
        assertEquals(0.0, b.magnitudeDb(50, SR), 0.2);
    }

    @Test
    public void highPassRejectsBelowCutoff() {
        Biquad b = new Biquad();
        b.setHighPass(SR, 100, 0.707);
        assertTrue(b.magnitudeDb(20, SR) < -20.0);
        assertEquals(0.0, b.magnitudeDb(10000, SR), 0.1);
    }

    @Test
    public void lowPassRejectsAboveCutoff() {
        Biquad b = new Biquad();
        b.setLowPass(SR, 8000, 0.707);
        assertTrue(b.magnitudeDb(20000, SR) < -20.0);
        assertEquals(0.0, b.magnitudeDb(100, SR), 0.1);
    }

    @Test
    public void zeroGainIsIdentity() {
        Biquad b = new Biquad();
        b.setPeaking(SR, 1000, 0, 1.0);
        for (int f = 20; f <= 20000; f *= 2) {
            assertEquals(0.0, b.magnitudeDb(f, SR), 1e-6);
        }
        float[] in = {0.1f, -0.5f, 0.25f, -0.75f};
        for (float x : in) {
            assertEquals(x, b.processSample(x), 1e-7);
        }
    }

    @Test
    public void allTypesStayStableAtExtremes() {
        double[] gains = {-24, -12, -1, 0, 1, 12, 24};
        for (double gain : gains) {
            Biquad b = new Biquad();
            b.setPeaking(SR, 30, gain, 20.0);
            assertTrue("peak " + gain, b.isStable());
            b.setLowShelf(SR, 30, gain);
            assertTrue("low shelf " + gain, b.isStable());
            b.setHighShelf(SR, 16000, gain);
            assertTrue("high shelf " + gain, b.isStable());
            b.setHighPass(SR, 20, 20.0);
            assertTrue("hp " + gain, b.isStable());
            b.setLowPass(SR, 20000, 20.0);
            assertTrue("lp " + gain, b.isStable());
            b.setBandPass(SR, 1000, 20.0);
            assertTrue("bp " + gain, b.isStable());
            b.setNotch(SR, 1000, 20.0);
            assertTrue("notch " + gain, b.isStable());
        }
    }

    @Test
    public void processBlockMatchesSingleSample() {
        Biquad block = new Biquad();
        block.setPeaking(SR, 2500, 7.5, 0.9);
        Biquad single = new Biquad();
        single.setPeaking(SR, 2500, 7.5, 0.9);

        float[] input = new float[512];
        Random random = new Random(42);
        for (int i = 0; i < input.length; i++) {
            input[i] = random.nextFloat() * 2f - 1f;
        }
        float[] buf = input.clone();
        block.processBlock(buf, 0, buf.length, 1);
        for (int i = 0; i < input.length; i++) {
            assertEquals(single.processSample(input[i]), buf[i], 1e-6);
        }
    }

    @Test
    public void noNaNOnLongNoise() {
        Biquad b = new Biquad();
        b.setHighShelf(SR, 12000, 12);
        Random random = new Random(7);
        for (int i = 0; i < 200_000; i++) {
            float y = b.processSample(random.nextFloat() * 2f - 1f);
            assertTrue("sample " + i, Float.isFinite(y));
        }
    }
}
