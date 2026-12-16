package com.ylight.app.dsp;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class ResamplerTest {

    private static float[] sine(float amplitude, double freq, int rate, int frames) {
        float[] buf = new float[frames];
        for (int n = 0; n < frames; n++) {
            buf[n] = (float) (amplitude * Math.sin(2 * Math.PI * freq * n / rate));
        }
        return buf;
    }

    private static double estimateFreq(float[] buf, int from, int to, int rate) {
        int crossings = 0;
        for (int i = from + 1; i < to; i++) {
            if (buf[i - 1] <= 0 && buf[i] > 0) {
                crossings++;
            }
        }
        return crossings * (double) rate / (to - from);
    }

    private static double rms(float[] buf, int from, int to) {
        double sum = 0;
        for (int i = from; i < to; i++) {
            sum += buf[i] * buf[i];
        }
        return Math.sqrt(sum / (to - from));
    }

    @Test
    public void sameRateIsExact() {
        Resampler r = new Resampler();
        r.configure(48000, 48000, 1);
        Random random = new Random(1);
        float[] in = new float[1000];
        for (int i = 0; i < in.length; i++) {
            in[i] = random.nextFloat() * 2f - 1f;
        }
        float[] out = new float[r.maxOutputFrames(in.length)];
        int n = r.process(in, 0, in.length, out, 0);
        assertEquals(in.length, n);
        assertArrayEquals(in, java.util.Arrays.copyOf(out, n), 0f);
    }

    @Test
    public void downsamplingPreservesTone() {
        Resampler r = new Resampler();
        r.configure(48000, 44100, 1);
        float[] in = sine(0.5f, 1000, 48000, 48000);
        float[] out = new float[r.maxOutputFrames(in.length)];
        int n = r.process(in, 0, in.length, out, 0);
        // The last outputs need input beyond the block (causal filter tail).
        assertTrue("frames " + n, Math.abs(n - 44100) <= 40);
        int from = 4000;
        int to = n - 4000;
        assertEquals(1000.0, estimateFreq(out, from, to, 44100), 5.0);
        assertEquals(0.5 / Math.sqrt(2), rms(out, from, to), 0.02);
    }

    @Test
    public void upsamplingPreservesTone() {
        Resampler r = new Resampler();
        r.configure(44100, 48000, 1);
        float[] in = sine(0.4f, 2000, 44100, 44100);
        float[] out = new float[r.maxOutputFrames(in.length)];
        int n = r.process(in, 0, in.length, out, 0);
        assertTrue("frames " + n, Math.abs(n - 48000) <= 40);
        int from = 4000;
        int to = n - 4000;
        assertEquals(2000.0, estimateFreq(out, from, to, 48000), 8.0);
        assertEquals(0.4 / Math.sqrt(2), rms(out, from, to), 0.02);
    }

    @Test
    public void silenceStaysSilent() {
        Resampler r = new Resampler();
        r.configure(48000, 44100, 1);
        float[] in = new float[4800];
        float[] out = new float[r.maxOutputFrames(in.length)];
        int n = r.process(in, 0, in.length, out, 0);
        for (int i = 0; i < n; i++) {
            assertEquals(0f, out[i], 0f);
        }
    }

    @Test
    public void stereoChannelsAreIndependent() {
        Resampler r = new Resampler();
        r.configure(48000, 44100, 2);
        int frames = 48000;
        float[] in = new float[frames * 2];
        float[] left = sine(0.5f, 1000, 48000, frames);
        float[] right = sine(0.5f, 3000, 48000, frames);
        for (int n = 0; n < frames; n++) {
            in[n * 2] = left[n];
            in[n * 2 + 1] = right[n];
        }
        float[] out = new float[r.maxOutputFrames(frames) * 2];
        int produced = r.process(in, 0, frames, out, 0);
        int from = 4000;
        int to = produced - 4000;
        float[] l = new float[produced];
        float[] rr = new float[produced];
        for (int n = 0; n < produced; n++) {
            l[n] = out[n * 2];
            rr[n] = out[n * 2 + 1];
        }
        assertEquals(1000.0, estimateFreq(l, from, to, 44100), 5.0);
        assertEquals(3000.0, estimateFreq(rr, from, to, 44100), 12.0);
    }
}
