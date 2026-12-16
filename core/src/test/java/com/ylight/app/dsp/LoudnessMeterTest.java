package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class LoudnessMeterTest {

    private static final int SR = 48000;

    private static double measure(float amplitude, double freq, double seconds,
                                  int blockFrames, double silenceSeconds) {
        LoudnessMeter meter = new LoudnessMeter();
        meter.configure(SR, 2);
        int total = (int) (SR * seconds);
        float[] buf = new float[blockFrames * 2];
        double phase = 0;
        int done = 0;
        while (done < total) {
            int n = Math.min(blockFrames, total - done);
            for (int i = 0; i < n; i++) {
                float x = (float) (amplitude * Math.sin(phase));
                phase += 2 * Math.PI * freq / SR;
                buf[i * 2] = x;
                buf[i * 2 + 1] = x;
            }
            meter.process(buf, 0, n);
            done += n;
        }
        int silence = (int) (SR * silenceSeconds);
        int left = silence;
        while (left > 0) {
            int n = Math.min(blockFrames, left);
            java.util.Arrays.fill(buf, 0, n * 2, 0f);
            meter.process(buf, 0, n);
            left -= n;
        }
        return meter.integratedLufs();
    }

    @Test
    public void oneKhzIsInAPlausibleRange() {
        double lufs = measure(0.1f, 1000, 2, 480, 0);
        assertTrue("lufs " + lufs, lufs > -25 && lufs < -15);
    }

    @Test
    public void twentyDbLouderIsTwentyLuLouder() {
        double loud = measure(0.1f, 1000, 2, 480, 0);
        double quiet = measure(0.01f, 1000, 2, 480, 0);
        assertEquals(20.0, loud - quiet, 0.5);
    }

    @Test
    public void silenceHasNoLoudness() {
        LoudnessMeter meter = new LoudnessMeter();
        meter.configure(SR, 2);
        float[] silence = new float[1024 * 2];
        for (int i = 0; i < 40; i++) {
            meter.process(silence, 0, 1024);
        }
        assertTrue(Double.isNaN(meter.integratedLufs()));
    }

    @Test
    public void highFrequencyIsWeightedUp() {
        double mid = measure(0.05f, 1000, 2, 480, 0);
        double high = measure(0.05f, 10000, 2, 480, 0);
        assertTrue("mid " + mid + " high " + high, high > mid + 2.0);
    }

    @Test
    public void trailingSilenceDoesNotDragLoudnessDown() {
        double only = measure(0.1f, 1000, 1, 480, 0);
        double withSilence = measure(0.1f, 1000, 1, 480, 5);
        // Without gating six times more audio would drop this by ~7.8 LU;
        // the gated meter only absorbs the filter tail and partial blocks.
        assertEquals(only, withSilence, 1.5);
        assertTrue(withSilence > only - 1.5);
    }

    @Test
    public void blockSizeDoesNotChangeTheResult() {
        double a = measure(0.1f, 1000, 2, 137, 0);
        double b = measure(0.1f, 1000, 2, 1024, 0);
        assertEquals(a, b, 1e-9);
    }
}
