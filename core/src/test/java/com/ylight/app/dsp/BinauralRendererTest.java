package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class BinauralRendererTest {

    private static final int SR = 48000;

    private static BinauralRenderer configured() {
        BinauralRenderer b = new BinauralRenderer();
        b.configure(SR, 2);
        b.set(true, 0.6f, 30f);
        return b;
    }

    private static float energy(float[] buf, int fromFrame, int toFrame, int channel) {
        double sum = 0;
        for (int n = fromFrame; n < toFrame; n++) {
            float v = buf[n * 2 + channel];
            sum += v * v;
        }
        return (float) sum;
    }

    @Test
    public void delaysAreBounded() {
        BinauralRenderer b = configured();
        assertTrue(b.delayFrames() > 0);
        assertTrue(b.delayFrames() < 64);
    }

    @Test
    public void monoInputStaysSymmetricWithoutYaw() {
        BinauralRenderer b = configured();
        int frames = 4096;
        float[] buf = new float[frames * 2];
        for (int n = 0; n < frames; n++) {
            float x = (float) Math.sin(2 * Math.PI * 440 * n / SR);
            buf[n * 2] = x;
            buf[n * 2 + 1] = x;
        }
        b.process(buf, 0, frames);
        for (int n = 0; n < frames; n++) {
            assertEquals(buf[n * 2], buf[n * 2 + 1], 1e-6f);
        }
    }

    @Test
    public void headYawMovesEnergyToTheExposedEar() {
        BinauralRenderer b = configured();
        b.setHeadYawDeg(60f);
        int frames = 8192;
        float[] buf = new float[frames * 2];
        for (int n = 0; n < frames; n++) {
            float x = (float) Math.sin(2 * Math.PI * 440 * n / SR);
            buf[n * 2] = x;
            buf[n * 2 + 1] = x;
        }
        b.process(buf, 0, frames);
        float left = energy(buf, frames / 2, frames, 0);
        float right = energy(buf, frames / 2, frames, 1);
        assertTrue("left " + left + " right " + right, left > right * 1.2f);
    }

    @Test
    public void hrirProfileShapesBothEars() {
        BinauralRenderer b = configured();
        b.setHrirProfile(new float[]{1f}, new float[]{0.5f});
        b.setHrirMode(true);
        assertTrue(b.isHrirMode());
        assertEquals(64, b.latencyFrames());

        int frames = 512;
        float[] buf = new float[frames * 2];
        buf[0] = 1f;
        b.process(buf, 0, frames);
        int peak = 64;
        float left = Math.abs(buf[peak * 2]);
        float right = Math.abs(buf[peak * 2 + 1]);
        assertTrue("left " + left + " right " + right, left > right * 1.5f);
    }

    @Test
    public void hrirModeFallsBackWithoutProfile() {
        BinauralRenderer b = configured();
        b.setHrirMode(true);
        assertFalse(b.isHrirMode());
    }

    @Test
    public void disabledLeavesSamplesUntouched() {
        BinauralRenderer b = new BinauralRenderer();
        b.configure(SR, 2);
        b.set(false, 0.6f, 30f);
        assertFalse(b.isActive());
        float[] buf = {0.1f, -0.2f, 0.3f, -0.4f};
        b.process(buf, 0, 2);
        assertEquals(0.1f, buf[0], 0f);
        assertEquals(-0.2f, buf[1], 0f);
    }

    @Test
    public void staysFinite() {
        BinauralRenderer b = configured();
        b.setHeadYawDeg(-80f);
        float[] buf = new float[4096];
        for (int i = 0; i < buf.length; i++) {
            buf[i] = (float) Math.cos(i * 0.07);
        }
        b.process(buf, 0, buf.length / 2);
        for (float v : buf) {
            assertTrue(Float.isFinite(v));
        }
    }
}
