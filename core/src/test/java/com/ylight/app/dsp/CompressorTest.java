package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public final class CompressorTest {

    private static final int SR = 48000;

    private static float rms(float[] buf, int fromFrame, int toFrame) {
        double sum = 0;
        for (int n = fromFrame; n < toFrame; n++) {
            float l = buf[n * 2];
            float r = buf[n * 2 + 1];
            sum += l * l + r * r;
        }
        return (float) Math.sqrt(sum / ((toFrame - fromFrame) * 2));
    }

    private static float[] sine(float amplitude, int frames) {
        float[] buf = new float[frames * 2];
        for (int n = 0; n < frames; n++) {
            float x = (float) (amplitude * Math.sin(2 * Math.PI * 1000 * n / SR));
            buf[n * 2] = x;
            buf[n * 2 + 1] = x;
        }
        return buf;
    }

    @Test
    public void belowThresholdPassesThrough() {
        Compressor c = new Compressor();
        c.configure(SR, 2);
        c.set(true, -20f, 4f, 10f, 200f, 0f);
        float[] buf = sine(0.01f, 9600);
        float in = rms(buf, 0, 9600);
        c.process(buf, 0, 9600);
        float out = rms(buf, 4800, 9600);
        assertTrue("in " + in + " out " + out, Math.abs(out - in) / in < 0.05f);
    }

    @Test
    public void aboveThresholdIsReduced() {
        Compressor c = new Compressor();
        c.configure(SR, 2);
        c.set(true, -20f, 4f, 10f, 200f, 0f);
        float[] buf = sine(0.5f, 9600);
        float in = rms(buf, 0, 9600);
        c.process(buf, 0, 9600);
        float out = rms(buf, 4800, 9600);
        assertTrue("in " + in + " out " + out, out < in * 0.5f);
    }

    @Test
    public void makeupRestoresLevel() {
        Compressor c = new Compressor();
        c.configure(SR, 2);
        // ~10.5 dB of expected reduction at -6 dBFS.
        c.set(true, -20f, 4f, 10f, 200f, 10.5f);
        float[] buf = sine(0.5f, 9600);
        float in = rms(buf, 0, 9600);
        c.process(buf, 0, 9600);
        float out = rms(buf, 4800, 9600);
        assertTrue("in " + in + " out " + out, out > in * 0.7f);
    }

    @Test
    public void staysFinite() {
        Compressor c = new Compressor();
        c.configure(SR, 2);
        c.set(true, -30f, 20f, 0.1f, 1f, 24f);
        float[] buf = new float[4096];
        for (int i = 0; i < buf.length; i++) {
            buf[i] = (i % 11) - 5;
        }
        c.process(buf, 0, buf.length / 2);
        for (float v : buf) {
            assertTrue(Float.isFinite(v));
        }
    }
}
