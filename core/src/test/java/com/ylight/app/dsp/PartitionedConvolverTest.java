package com.ylight.app.dsp;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class PartitionedConvolverTest {

    private static float[] randomSignal(int frames, long seed) {
        float[] buf = new float[frames];
        Random random = new Random(seed);
        for (int i = 0; i < frames; i++) {
            buf[i] = random.nextFloat() * 2f - 1f;
        }
        return buf;
    }

    private static float[] randomIr(int taps, long seed) {
        float[] ir = new float[taps];
        Random random = new Random(seed);
        for (int i = 0; i < taps; i++) {
            ir[i] = (random.nextFloat() * 2f - 1f) * (float) Math.exp(-i / 40.0);
        }
        return ir;
    }

    @Test
    public void identityIrDelaysByOneBlock() {
        int block = 64;
        PartitionedConvolver convolver = new PartitionedConvolver(block, new float[]{1f});
        float[] input = randomSignal(1000, 1);
        float[] out = input.clone();
        convolver.process(out, 0, out.length);
        for (int n = 0; n < out.length; n++) {
            float expected = n >= block ? input[n - block] : 0f;
            assertEquals("n " + n, expected, out[n], 1e-6f);
        }
    }

    @Test
    public void matchesDirectConvolutionForShortIr() {
        int block = 128;
        float[] ir = randomIr(300, 2);
        PartitionedConvolver convolver = new PartitionedConvolver(block, ir);
        float[] input = randomSignal(4000, 3);
        float[] out = input.clone();
        // Odd chunk sizes exercise the internal queue.
        int pos = 0;
        int[] chunks = {37, 51, 128, 13};
        int ci = 0;
        while (pos < out.length) {
            int n = Math.min(chunks[ci++ % chunks.length], out.length - pos);
            convolver.process(out, pos, n);
            pos += n;
        }
        for (int n = block; n < 2000; n++) {
            double expected = 0;
            int origin = n - block;
            for (int k = 0; k < ir.length && k <= origin; k++) {
                expected += ir[k] * input[origin - k];
            }
            assertEquals("n " + n, expected, out[n], 2e-4);
        }
    }

    @Test
    public void handlesLongIr() {
        int block = 256;
        float[] ir = randomIr(4096, 4);
        PartitionedConvolver convolver = new PartitionedConvolver(block, ir);
        float[] input = randomSignal(3000, 5);
        float[] out = input.clone();
        convolver.process(out, 0, out.length);
        for (int n = block; n < 1200; n++) {
            double expected = 0;
            int origin = n - block;
            for (int k = 0; k < ir.length && k <= origin; k++) {
                expected += ir[k] * input[origin - k];
            }
            assertEquals("n " + n, expected, out[n], 1e-3);
        }
    }

    @Test
    public void staysFinite() {
        PartitionedConvolver convolver = new PartitionedConvolver(64, randomIr(500, 6));
        float[] input = randomSignal(2048, 7);
        convolver.process(input, 0, input.length);
        for (float v : input) {
            assertTrue(Float.isFinite(v));
        }
    }
}
