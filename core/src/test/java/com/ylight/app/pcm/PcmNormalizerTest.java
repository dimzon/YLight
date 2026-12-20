package com.ylight.app.pcm;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public final class PcmNormalizerTest {

    @Test
    public void sameRateStereoPassesThroughExactly() {
        PcmNormalizer normalizer = new PcmNormalizer(48000, 2);
        float[] input = {0.1f, -0.2f, 0.3f, -0.4f, 0.5f, -0.6f};
        float[] output = new float[normalizer.maxOutputFrames(3) * 2];
        int frames = normalizer.process(input, 3, output);
        assertEquals(3, frames);
        assertEquals(0.1f, output[0], 0f);
        assertEquals(-0.2f, output[1], 0f);
        assertEquals(0.5f, output[4], 0f);
        assertEquals(-0.6f, output[5], 0f);
        assertEquals(0, normalizer.finish(output));
    }

    @Test
    public void monoIsDuplicatedToStereo() {
        PcmNormalizer normalizer = new PcmNormalizer(48000, 1);
        float[] input = {0.25f, -0.5f};
        float[] output = new float[normalizer.maxOutputFrames(2) * 2];
        assertEquals(2, normalizer.process(input, 2, output));
        assertEquals(0.25f, output[0], 0f);
        assertEquals(0.25f, output[1], 0f);
        assertEquals(-0.5f, output[2], 0f);
        assertEquals(-0.5f, output[3], 0f);
    }

    @Test
    public void resampling44100To48kHasExactFrameCountAcrossBlocks() {
        PcmNormalizer normalizer = new PcmNormalizer(44100, 1);
        int totalIn = 44100; // one second
        float[] output = new float[Math.max(normalizer.maxOutputFrames(4096),
                normalizer.flushMaxFrames()) * 2];
        float[] all = new float[48000 * 2];
        int produced = 0;
        float[] block = new float[1000];
        int done = 0;
        while (done < totalIn) {
            int n = Math.min(block.length, totalIn - done);
            for (int i = 0; i < n; i++) {
                block[i] = 0.5f;
            }
            int got = normalizer.process(block, n, output);
            System.arraycopy(output, 0, all, produced * 2, got * 2);
            produced += got;
            done += n;
        }
        int tail = normalizer.finish(output);
        System.arraycopy(output, 0, all, produced * 2, tail * 2);
        produced += tail;
        assertEquals(48000, produced);
        assertEquals(totalIn, normalizer.totalInputFrames());
        assertEquals(48000, normalizer.totalOutputFrames());
        // Constant signal stays constant after the filter warm-up.
        for (int i = 4800 * 2; i < (48000 - 4800) * 2; i++) {
            assertEquals(0.5f, all[i], 0.002f);
        }
    }

    @Test
    public void resamplingStereoPreservesChannels() {
        PcmNormalizer normalizer = new PcmNormalizer(44100, 2);
        float[] output = new float[normalizer.maxOutputFrames(4410) * 2];
        float[] input = new float[4410 * 2];
        for (int i = 0; i < 4410; i++) {
            input[i * 2] = 0.25f;
            input[i * 2 + 1] = -0.5f;
        }
        int frames = normalizer.process(input, 4410, output);
        frames += normalizer.finish(output);
        assertEquals(4800, frames);
        for (int i = 480 * 2; i < (4800 - 480) * 2; i += 2) {
            assertEquals(0.25f, output[i], 0.002f);
            assertEquals(-0.5f, output[i + 1], 0.002f);
        }
    }
}
