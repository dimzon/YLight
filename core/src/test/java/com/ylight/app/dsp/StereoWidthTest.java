package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class StereoWidthTest {

    private static StereoWidth configured() {
        StereoWidth s = new StereoWidth();
        s.configure(2);
        return s;
    }

    @Test
    public void identityWhenUntouched() {
        StereoWidth s = configured();
        s.set(1f, 0f);
        assertFalse(s.isActive());
        float[] buf = {0.1f, -0.2f, 0.3f, -0.4f};
        s.process(buf, 0, 2);
        assertEquals(0.1f, buf[0], 0f);
        assertEquals(-0.2f, buf[1], 0f);
    }

    @Test
    public void zeroWidthFoldsToMono() {
        StereoWidth s = configured();
        s.set(0f, 0f);
        float[] buf = {0.8f, 0.2f, -0.4f, 0.6f};
        s.process(buf, 0, 2);
        assertEquals(0.5f, buf[0], 1e-6f);
        assertEquals(0.5f, buf[1], 1e-6f);
        assertEquals(0.1f, buf[2], 1e-6f);
        assertEquals(0.1f, buf[3], 1e-6f);
    }

    @Test
    public void doubleWidthDoublesSide() {
        StereoWidth s = configured();
        s.set(2f, 0f);
        float[] buf = {0.5f, -0.5f};
        s.process(buf, 0, 1);
        assertEquals(1f, buf[0], 1e-6f);
        assertEquals(-1f, buf[1], 1e-6f);
    }

    @Test
    public void balanceMutesOneSide() {
        StereoWidth s = configured();
        s.set(1f, -1f);
        float[] buf = {0.5f, 0.5f};
        s.process(buf, 0, 1);
        assertEquals(0.5f, buf[0], 1e-6f);
        assertEquals(0f, buf[1], 0f);
    }

    @Test
    public void staysFinite() {
        StereoWidth s = configured();
        s.set(2f, 1f);
        float[] buf = new float[1024];
        for (int i = 0; i < buf.length; i++) {
            buf[i] = (i % 7) - 3;
        }
        s.process(buf, 0, buf.length / 2);
        for (float v : buf) {
            assertTrue(Float.isFinite(v));
        }
    }
}
