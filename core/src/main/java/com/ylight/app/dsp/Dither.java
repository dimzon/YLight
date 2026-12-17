package com.ylight.app.dsp;

/**
 * TPDF dither, applied in the float domain right before quantisation.
 * No noise shaping: it is deliberately simple and predictable.
 *
 * <p>The noise source is a 32-bit xorshift instead of {@code java.util.Random}
 * (a 48-bit LCG costing two seed scrambles per sample): five times cheaper
 * with the same +/- 1 LSB triangular distribution.
 */
public final class Dither {

    private int seed;

    public Dither() {
        this(0x2545F491);
    }

    public Dither(long seed) {
        this.seed = (int) seed | 1;
    }

    private int next() {
        int x = seed;
        x ^= x << 13;
        x ^= x >>> 17;
        x ^= x << 5;
        seed = x;
        return x;
    }

    /**
     * Adds triangular noise of +/- 1 LSB to one interleaved block.
     * {@code lsb} is the quantisation step in float units (for 16-bit output
     * this is 1/32768).
     */
    public void process(float[] buf, int offset, int frames, int channels, float lsb) {
        // Two top-byte-truncated uniforms give the same (0,1) range
        // nextFloat() had; their difference stays within one LSB.
        float step = lsb * (1f / (1 << 24));
        int end = offset + frames * channels;
        for (int i = offset; i < end; i++) {
            buf[i] += ((next() >>> 8) - (next() >>> 8)) * step;
        }
    }
}
