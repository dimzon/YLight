package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class CrossfeedTest {

    private static Crossfeed configured() {
        Crossfeed c = new Crossfeed();
        c.configure(48000, 2);
        c.set(0.5f, 700f);
        return c;
    }

    @Test
    public void monoStaysSymmetricAndBounded() {
        Crossfeed c = configured();
        int frames = 4800;
        float[] buf = new float[frames * 2];
        for (int n = 0; n < frames; n++) {
            buf[n * 2] = 0.5f;
            buf[n * 2 + 1] = 0.5f;
        }
        c.process(buf, 0, frames);
        for (int n = 0; n < frames; n++) {
            assertEquals(buf[n * 2], buf[n * 2 + 1], 1e-6f);
            assertTrue(Math.abs(buf[n * 2]) < 1.0f);
        }
    }

    @Test
    public void oppositeChannelsAreAttenuated() {
        Crossfeed c = configured();
        int frames = 4800;
        float[] buf = new float[frames * 2];
        for (int n = 0; n < frames; n++) {
            buf[n * 2] = 0.5f;
            buf[n * 2 + 1] = -0.5f;
        }
        c.process(buf, 0, frames);
        float sum = 0f;
        for (int n = frames / 2; n < frames; n++) {
            sum += Math.abs(buf[n * 2]);
        }
        assertTrue(sum / (frames / 2) < 0.3f);
    }

    @Test
    public void monoInputIsUntouched() {
        Crossfeed c = new Crossfeed();
        c.configure(48000, 1);
        c.set(0.5f, 700f);
        assertFalse(c.isActive());
        float[] buf = {0.1f, 0.2f, 0.3f};
        c.process(buf, 0, 3);
        assertEquals(0.1f, buf[0], 0f);
    }

    @Test
    public void staysFinite() {
        Crossfeed c = configured();
        float[] buf = new float[4096];
        for (int i = 0; i < buf.length; i++) {
            buf[i] = (float) Math.sin(i * 0.13);
        }
        c.process(buf, 0, buf.length / 2);
        for (float v : buf) {
            assertTrue(Float.isFinite(v));
        }
    }
}
