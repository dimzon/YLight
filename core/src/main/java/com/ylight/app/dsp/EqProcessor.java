package com.ylight.app.dsp;

/**
 * Serial cascade of biquad bands for all channels.
 *
 * <p>All biquads are allocated in {@link #configure(int)}; {@link #setBands}
 * only updates coefficients. {@link #process} does no allocation and keeps no
 * locks. Not thread-safe: configure/setBands from the control thread, process
 * from the audio thread, with a block-boundary handoff.
 */
public final class EqProcessor {

    /** Upper bound keeps the worst-case CPU predictable on old devices. */
    public static final int MAX_BANDS = 16;

    private final Biquad[][] stages = new Biquad[MAX_BANDS][];
    private int channels = -1;
    private int bandCount;
    private int droppedBands;

    public void configure(int channelCount) {
        if (channelCount <= 0 || channelCount > 8) {
            throw new IllegalArgumentException("channels: " + channelCount);
        }
        if (this.channels == channelCount) {
            return;
        }
        this.channels = channelCount;
        for (int s = 0; s < MAX_BANDS; s++) {
            Biquad[] row = new Biquad[channelCount];
            for (int c = 0; c < channelCount; c++) {
                row[c] = new Biquad();
            }
            stages[s] = row;
        }
        bandCount = 0;
        droppedBands = 0;
    }

    public int bandCount() {
        return bandCount;
    }

    /** Bands ignored by the last {@link #setBands} call because of the cap. */
    public int droppedBands() {
        return droppedBands;
    }

    /**
     * Replaces the active bands. Extra bands beyond {@link #MAX_BANDS} are
     * ignored. Coefficients change in place and the filter state is kept, so
     * small slider moves do not click; call between blocks, not mid-stream.
     */
    public void setBands(EqBand[] bands, double sampleRate) {
        if (channels < 0) {
            throw new IllegalStateException("configure() first");
        }
        int requested = bands == null ? 0 : bands.length;
        int n = Math.min(requested, MAX_BANDS);
        droppedBands = requested - n;
        for (int s = 0; s < n; s++) {
            Biquad proto = stages[s][0];
            bands[s].applyTo(proto, sampleRate);
            for (int c = 1; c < channels; c++) {
                // Keep the filter state: a 0.1 dB slider move must not click.
                stages[s][c].copyCoefficientsFrom(proto);
            }
        }
        bandCount = n;
    }

    /**
     * Processes one interleaved block in place. Stage-major order keeps each
     * biquad's coefficients hot while walking the whole block.
     */
    public void process(float[] buf, int offset, int frames) {
        for (int s = 0; s < bandCount; s++) {
            Biquad[] row = stages[s];
            for (int c = 0; c < channels; c++) {
                row[c].processBlock(buf, offset + c, frames, channels);
            }
        }
    }

    public void reset() {
        for (int s = 0; s < bandCount; s++) {
            for (int c = 0; c < channels; c++) {
                stages[s][c].reset();
            }
        }
    }
}
