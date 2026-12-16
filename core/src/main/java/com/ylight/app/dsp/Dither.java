package com.ylight.app.dsp;

import java.util.Random;

/**
 * TPDF dither, applied in the float domain right before quantisation.
 * No noise shaping: it is deliberately simple and predictable.
 */
public final class Dither {

    private final Random random;

    public Dither() {
        this.random = new Random();
    }

    public Dither(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Adds triangular noise of +/- 1 LSB to one interleaved block.
     * {@code lsb} is the quantisation step in float units (for 16-bit output
     * this is 1/32768).
     */
    public void process(float[] buf, int offset, int frames, int channels, float lsb) {
        int end = offset + frames * channels;
        for (int i = offset; i < end; i++) {
            buf[i] += (random.nextFloat() - random.nextFloat()) * lsb;
        }
    }
}
