package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class LimiterTest {

    private static final int SR = 48000;

    private static Limiter limiter(float ceilingDb) {
        Limiter limiter = new Limiter();
        limiter.configure(SR, 2);
        limiter.setCeilingDb(ceilingDb);
        limiter.setReleaseMs(150);
        limiter.setLookaheadMs(2);
        limiter.setEnabled(true);
        return limiter;
    }

    private static float ceilingLinear(float db) {
        return (float) Math.pow(10.0, db / 20.0);
    }

    @Test
    public void latencyEqualsLookahead() {
        Limiter limiter = limiter(-0.5f);
        assertEquals(Math.round(2f * 0.001f * SR), limiter.latencyFrames());
    }

    @Test
    public void neverExceedsCeilingOnFullScaleSine() {
        Limiter limiter = limiter(-0.5f);
        float ceiling = ceilingLinear(-0.5f);
        float[] buf = new float[1024 * 2];
        double phase = 0;
        for (int block = 0; block < 100; block++) {
            for (int n = 0; n < 1024; n++) {
                float x = (float) Math.sin(phase);
                phase += 2 * Math.PI * 997.0 / SR;
                buf[n * 2] = x;
                buf[n * 2 + 1] = x;
            }
            limiter.process(buf, 0, 1024);
            for (float v : buf) {
                assertTrue("peak " + Math.abs(v) + " > " + ceiling,
                        Math.abs(v) <= ceiling + 1e-5f);
            }
        }
    }

    @Test
    public void neverExceedsCeilingOnSquareWave() {
        Limiter limiter = limiter(-1.0f);
        float ceiling = ceilingLinear(-1.0f);
        float[] buf = new float[512 * 2];
        for (int block = 0; block < 40; block++) {
            for (int n = 0; n < 512; n++) {
                float x = ((block * 512 + n) % 64) < 32 ? 1f : -1f;
                buf[n * 2] = x;
                buf[n * 2 + 1] = x;
            }
            limiter.process(buf, 0, 512);
            for (float v : buf) {
                assertTrue(Math.abs(v) <= ceiling + 1e-5f);
            }
        }
    }

    @Test
    public void impulseIsDelayedByLookahead() {
        Limiter limiter = limiter(-0.5f);
        int frames = 512;
        float[] buf = new float[frames * 2];
        buf[0] = 1f;
        buf[1] = 1f;
        limiter.process(buf, 0, frames);
        for (int i = 0; i < limiter.latencyFrames() * 2; i++) {
            assertEquals(0f, buf[i], 0f);
        }
        boolean any = false;
        for (int i = limiter.latencyFrames() * 2; i < buf.length; i++) {
            any |= buf[i] != 0f;
        }
        assertTrue(any);
    }

    @Test
    public void releaseRestoresGainAfterLoudBurst() {
        Limiter limiter = limiter(-0.5f);
        float[] loud = new float[256 * 2];
        for (int i = 0; i < loud.length; i++) {
            loud[i] = 1f;
        }
        for (int block = 0; block < 40; block++) {
            float[] copy = loud.clone();
            limiter.process(copy, 0, 256);
        }
        assertTrue("gain " + limiter.currentGain(), limiter.currentGain() < 0.95f);

        float[] silence = new float[256 * 2];
        for (int block = 0; block < 400; block++) {
            limiter.process(silence, 0, 256);
        }
        assertTrue("gain " + limiter.currentGain(), limiter.currentGain() > 0.99f);
    }

    @Test
    public void quietSignalPassesUnchangedAfterLatency() {
        Limiter limiter = limiter(-0.5f);
        int frames = 2048;
        float[] buf = new float[frames * 2];
        float amplitude = 0.1f;
        for (int n = 0; n < frames; n++) {
            float x = (float) (amplitude * Math.sin(2 * Math.PI * 440 * n / SR));
            buf[n * 2] = x;
            buf[n * 2 + 1] = x;
        }
        limiter.process(buf, 0, frames);
        float max = 0f;
        for (int n = limiter.latencyFrames(); n < frames; n++) {
            max = Math.max(max, Math.abs(buf[n * 2]));
        }
        assertTrue(max <= amplitude + 1e-4f);
        assertTrue(max > amplitude * 0.95f);
    }
}
