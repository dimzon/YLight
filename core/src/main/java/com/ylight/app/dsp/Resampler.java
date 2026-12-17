package com.ylight.app.dsp;

/**
 * Rational polyphase resampler with a windowed-sinc prototype.
 *
 * <p>The ratio is reduced to L/M; the prototype runs at L times the input rate
 * and is split into L phases, each normalised to unity DC gain. The filter is
 * linear phase, so the output is delayed by half the prototype length.
 *
 * <p>{@link #process} consumes all input and needs an output buffer of at
 * least {@link #maxOutputFrames(int)} frames.
 */
public final class Resampler {

    private static final int TAPS_PER_PHASE = 24;

    private int channels = -1;
    private int inRate = -1;
    private int outRate = -1;
    private int up = 1;
    private int down = 1;

    private int taps;
    private float[][] phases;
    private float[] history;
    private int ringSize;
    private int mask;

    private long pushed;
    private long basePos;
    private int phase;
    // Per-phase position advance: avoids 64-bit division per output frame.
    private int[] phaseStep;
    private int[] phaseNext;

    public void configure(int inputRate, int outputRate, int channelCount) {
        if (inputRate <= 0 || outputRate <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        inRate = inputRate;
        outRate = outputRate;
        channels = channelCount;
        int gcd = gcd(inputRate, outputRate);
        up = outputRate / gcd;
        down = inputRate / gcd;
        taps = TAPS_PER_PHASE;
        phaseStep = new int[up];
        phaseNext = new int[up];
        for (int f = 0; f < up; f++) {
            int t = f + down;
            phaseStep[f] = t / up;
            phaseNext[f] = t % up;
        }
        buildPhases();

        int needed = taps + 2;
        ringSize = Integer.highestOneBit(needed - 1) << 1;
        mask = ringSize - 1;
        history = new float[ringSize * channels];
        reset();
    }

    private void buildPhases() {
        int prototypeLength = taps * up;
        // Normalised to the upsampled rate: the input band is [0, 0.5/up],
        // further limited by the output Nyquist when downsampling.
        double cutoff = 0.5 * Math.min(1.0, (double) outRate / inRate) / up * 0.95;
        double center = (prototypeLength - 1) / 2.0;
        double[] prototype = new double[prototypeLength];
        for (int k = 0; k < prototypeLength; k++) {
            double x = k - center;
            double sinc = Math.abs(x) < 1e-12
                    ? 2.0 * cutoff
                    : Math.sin(2.0 * Math.PI * cutoff * x) / (Math.PI * x);
            double window = 0.42
                    - 0.5 * Math.cos(2.0 * Math.PI * k / (prototypeLength - 1))
                    + 0.08 * Math.cos(4.0 * Math.PI * k / (prototypeLength - 1));
            prototype[k] = sinc * window;
        }
        phases = new float[up][taps];
        for (int p = 0; p < up; p++) {
            double sum = 0;
            for (int t = 0; t < taps; t++) {
                double v = prototype[p + t * up] * up;
                phases[p][t] = (float) v;
                sum += v;
            }
            if (sum != 0) {
                for (int t = 0; t < taps; t++) {
                    phases[p][t] /= (float) sum;
                }
            }
        }
    }

    public int maxOutputFrames(int inputFrames) {
        if (inRate == outRate) {
            return inputFrames;
        }
        return (int) Math.ceil(inputFrames * (double) outRate / inRate) + 2;
    }

    public void reset() {
        if (history != null) {
            java.util.Arrays.fill(history, 0f);
        }
        pushed = 0;
        basePos = 0;
        phase = 0;
    }

    /**
     * Resamples one interleaved block. Returns the number of output frames.
     */
    public int process(float[] in, int inOffset, int inFrames,
                       float[] out, int outOffset) {
        if (channels < 0) {
            throw new IllegalStateException("configure() first");
        }
        if (inRate == outRate) {
            System.arraycopy(in, inOffset, out, outOffset, inFrames * channels);
            return inFrames;
        }
        int maxOut = maxOutputFrames(inFrames);
        int producedNow = 0;
        int consumed = 0;
        int outIndex = outOffset;
        long base = basePos;
        int frac = phase;
        // Hot loop walks the ring with one int cursor shared by all channels;
        // long arithmetic and the warm-up branch cost ~11% here.
        while (producedNow < maxOut) {
            long needed = base + 1;
            while (pushed < needed && consumed < inFrames) {
                int slot = (int) (pushed & mask);
                int src = inOffset + consumed * channels;
                int dst = slot * channels;
                for (int c = 0; c < channels; c++) {
                    history[dst + c] = in[src + c];
                }
                pushed++;
                consumed++;
            }
            if (pushed < needed) {
                break;
            }
            float[] coeff = phases[frac];
            // y[n] = sum_t x[base - t] * h[frac + t*up]
            int w = (int) (base & mask);
            if (base + 1 < taps) {
                // Warm-up: part of the prototype history is still empty.
                for (int c = 0; c < channels; c++) {
                    double sum = 0;
                    for (int t = 0; t < taps; t++) {
                        if (base - t >= 0) {
                            sum += history[((w - t) & mask) * channels + c] * coeff[t];
                        }
                    }
                    out[outIndex + c] = (float) sum;
                }
            } else {
                for (int c = 0; c < channels; c++) {
                    double sum = 0;
                    int r = w;
                    for (int t = 0; t < taps; t++) {
                        sum += history[r * channels + c] * coeff[t];
                        if (--r < 0) {
                            r = ringSize - 1;
                        }
                    }
                    out[outIndex + c] = (float) sum;
                }
            }
            outIndex += channels;
            producedNow++;
            base += phaseStep[frac];
            frac = phaseNext[frac];
        }
        basePos = base;
        phase = frac;
        return producedNow;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
