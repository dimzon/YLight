package com.ylight.app.pcm;

import com.ylight.app.dsp.Resampler;

/**
 * Converts a source's native float PCM (its sample rate and 1-2 channels)
 * into the engine's canonical format: 48 kHz stereo interleaved float.
 * Resampling is applied only when the source rate differs from 48 kHz and
 * uses the high-quality polyphase {@link Resampler}.
 *
 * <p>Streaming: feed {@link #process} blocks of arbitrary size; at end of
 * stream call {@link #finish} once to drain the resampler filter tail.
 */
public final class PcmNormalizer {

    public static final int TARGET_RATE = PcmBuffer.SAMPLE_RATE;
    public static final int TARGET_CHANNELS = PcmBuffer.CHANNELS;
    private static final int FLUSH_CHUNK_FRAMES = 32;

    private final int sourceRate;
    private final int sourceChannels;
    private final Resampler resampler;
    private final float[] zeroChunk = new float[FLUSH_CHUNK_FRAMES * TARGET_CHANNELS];
    private float[] stereo = new float[0];
    private float[] tailScratch = new float[0];
    private long totalInputFrames;
    private long totalOutputFrames;

    public PcmNormalizer(int sourceRate, int sourceChannels) {
        if (sourceRate <= 0 || (sourceChannels != 1 && sourceChannels != 2)) {
            throw new IllegalArgumentException("unsupported source format: "
                    + sourceRate + " Hz, " + sourceChannels + " ch");
        }
        this.sourceRate = sourceRate;
        this.sourceChannels = sourceChannels;
        if (sourceRate != TARGET_RATE) {
            this.resampler = new Resampler();
            this.resampler.configure(sourceRate, TARGET_RATE, TARGET_CHANNELS);
        } else {
            this.resampler = null;
        }
    }

    public int sourceRate() {
        return sourceRate;
    }

    public int sourceChannels() {
        return sourceChannels;
    }

    /** Upper bound of frames written by {@link #process} for this input size. */
    public int maxOutputFrames(int inputFrames) {
        if (resampler != null) {
            return resampler.maxOutputFrames(inputFrames);
        }
        return inputFrames;
    }

    /** Extra frames {@link #finish} may write. */
    public int flushMaxFrames() {
        return resampler == null ? 0 : 256;
    }

    /**
     * Converts one block. {@code output} must have room for at least
     * {@code maxOutputFrames(inputFrames) * 2} floats. Returns output frames.
     */
    public int process(float[] input, int inputFrames, float[] output) {
        if (inputFrames <= 0) {
            return 0;
        }
        int samples = inputFrames * TARGET_CHANNELS;
        if (stereo.length < samples) {
            stereo = new float[samples];
        }
        if (sourceChannels == 1) {
            for (int i = 0; i < inputFrames; i++) {
                float s = input[i];
                stereo[i * 2] = s;
                stereo[i * 2 + 1] = s;
            }
        } else {
            System.arraycopy(input, 0, stereo, 0, samples);
        }
        totalInputFrames += inputFrames;
        int produced;
        if (resampler != null) {
            produced = resampler.process(stereo, 0, inputFrames, output, 0);
        } else {
            System.arraycopy(stereo, 0, output, 0, samples);
            produced = inputFrames;
        }
        totalOutputFrames += produced;
        return produced;
    }

    /**
     * End of stream: emits the remaining resampler tail so the total output
     * frame count equals the duration implied by the source rate. Returns
     * frames written to {@code output} (starting at index 0).
     */
    public int finish(float[] output) {
        if (resampler == null || totalInputFrames == 0) {
            return 0;
        }
        long target = Math.round(totalInputFrames * (double) TARGET_RATE / sourceRate);
        long remaining = target - totalOutputFrames;
        if (remaining <= 0) {
            return 0;
        }
        long maxFrames = output.length / TARGET_CHANNELS;
        if (remaining > maxFrames) {
            remaining = maxFrames;
        }
        int produced = 0;
        int guard = 0;
        while (produced < remaining && guard++ < 64) {
            int need = resampler.maxOutputFrames(FLUSH_CHUNK_FRAMES) * TARGET_CHANNELS;
            if (tailScratch.length < need) {
                tailScratch = new float[need];
            }
            int got = resampler.process(zeroChunk, 0, FLUSH_CHUNK_FRAMES, tailScratch, 0);
            int take = (int) Math.min(got, remaining - produced);
            if (take > 0) {
                System.arraycopy(tailScratch, 0, output,
                        produced * TARGET_CHANNELS, take * TARGET_CHANNELS);
                produced += take;
                totalOutputFrames += take;
            }
            if (got == 0) {
                break;
            }
        }
        return produced;
    }

    public long totalInputFrames() {
        return totalInputFrames;
    }

    public long totalOutputFrames() {
        return totalOutputFrames;
    }
}
