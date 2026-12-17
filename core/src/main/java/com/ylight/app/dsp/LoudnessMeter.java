package com.ylight.app.dsp;

/**
 * ITU-R BS.1770-4 loudness meter (K-weighting + gated 400 ms blocks with 75%
 * overlap), compatible with EBU R128 integrated loudness.
 *
 * <p>K-weighting coefficients follow the published libebur128 formulation.
 * The meter is meant for analysis/UI, not the audio hot path; it allocates the
 * block list lazily and never on a per-sample basis.
 */
public final class LoudnessMeter {

    private static final double ABSOLUTE_GATE_LUFS = -70.0;
    private static final double RELATIVE_GATE_LU = -10.0;
    /** ~2 hours at 10 gating blocks per second; bounds memory for long use. */
    private static final int MAX_ENERGY_BLOCKS = 72_000;

    private int sampleRate = -1;
    private int channels = -1;
    private int framesIn100ms;

    private KFilter[] filters;
    private int chunkPos;
    private final double[] chunkRing = new double[4];
    private int ringPos;
    private int chunkCount;

    private double[] energies = new double[1024];
    private int energyCount;
    private boolean truncated;
    private double lastMomentary = Double.NaN;

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        sampleRate = sampleRateHz;
        channels = channelCount;
        framesIn100ms = (sampleRate + 5) / 10;
        filters = new KFilter[channels];
        double[] b = new double[5];
        double[] a = new double[5];
        kWeightingCoefficients(sampleRate, b, a);
        for (int c = 0; c < channels; c++) {
            filters[c] = new KFilter(b, a);
        }
        reset();
    }

    public void reset() {
        if (filters != null) {
            for (KFilter filter : filters) {
                filter.reset();
            }
        }
        chunkPos = 0;
        ringPos = 0;
        chunkCount = 0;
        energyCount = 0;
        truncated = false;
        lastMomentary = Double.NaN;
        for (int i = 0; i < chunkRing.length; i++) {
            chunkRing[i] = 0;
        }
    }

    /** Feeds one interleaved block. */
    public void process(float[] buf, int offset, int frames) {
        if (filters == null) {
            throw new IllegalStateException("configure() first");
        }
        int i = offset;
        for (int n = 0; n < frames; n++) {
            double chunkSum = 0;
            for (int c = 0; c < channels; c++) {
                double y = filters[c].process(buf[i + c]);
                chunkSum += y * y;
            }
            i += channels;
            chunkRing[ringPos] += chunkSum;
            chunkPos++;
            if (chunkPos >= framesIn100ms) {
                closeChunk();
            }
        }
    }

    private void closeChunk() {
        chunkCount++;
        chunkPos = 0;
        if (chunkCount >= 4) {
            double window = chunkRing[0] + chunkRing[1] + chunkRing[2] + chunkRing[3];
            double energy = window / (4.0 * framesIn100ms);
            addEnergy(energy);
            lastMomentary = energy > 0
                    ? -0.691 + 10.0 * Math.log10(energy) : Double.NEGATIVE_INFINITY;
        }
        ringPos++;
        if (ringPos >= 4) {
            ringPos = 0;
        }
        chunkRing[ringPos] = 0;
    }

    private void addEnergy(double energy) {
        if (energyCount >= MAX_ENERGY_BLOCKS) {
            truncated = true;
            return;
        }
        if (energyCount == energies.length) {
            double[] grown = new double[energies.length * 2];
            System.arraycopy(energies, 0, grown, 0, energies.length);
            energies = grown;
        }
        energies[energyCount++] = energy;
    }

    /** Integrated (gated) loudness in LUFS, or NaN when nothing was measured. */
    public double integratedLufs() {
        double absoluteThreshold = Math.pow(10.0, (ABSOLUTE_GATE_LUFS + 0.691) / 10.0);
        double sum = 0;
        int count = 0;
        for (int i = 0; i < energyCount; i++) {
            double e = energies[i];
            if (e >= absoluteThreshold) {
                sum += e;
                count++;
            }
        }
        if (count == 0) {
            return Double.NaN;
        }
        double relativeThreshold = sum / count
                * Math.pow(10.0, RELATIVE_GATE_LU / 10.0);
        sum = 0;
        count = 0;
        for (int i = 0; i < energyCount; i++) {
            double e = energies[i];
            if (e >= absoluteThreshold && e >= relativeThreshold) {
                sum += e;
                count++;
            }
        }
        return count == 0 ? Double.NaN : -0.691 + 10.0 * Math.log10(sum / count);
    }

    /** Loudness of the last complete 400 ms window, or NaN. */
    public double momentaryLufs() {
        return lastMomentary;
    }

    public int blockCount() {
        return energyCount;
    }

    /** True when the block cap was hit and later audio was ignored. */
    public boolean truncated() {
        return truncated;
    }

    // ------------------------------------------------------------ K-weighting

    /**
     * BS.1770 K-weighting as a single 4th-order IIR, following libebur128:
     * a high shelf at 1681.97 Hz cascaded with a high-pass at 38.14 Hz.
     */
    static void kWeightingCoefficients(double sampleRate, double[] b, double[] a) {
        double f0 = 1681.974450955533;
        double g = 3.999843853973347;
        double q = 0.7071752369554196;
        double k = Math.tan(Math.PI * f0 / sampleRate);
        double vh = Math.pow(10.0, g / 20.0);
        double vb = Math.pow(vh, 0.4996667741545416);
        double a0 = 1.0 + k / q + k * k;
        double pb0 = (vh + vb * k / q + k * k) / a0;
        double pb1 = 2.0 * (k * k - vh) / a0;
        double pb2 = (vh - vb * k / q + k * k) / a0;
        double pa1 = 2.0 * (k * k - 1.0) / a0;
        double pa2 = (1.0 - k / q + k * k) / a0;

        f0 = 38.13547087602444;
        q = 0.5003270373238773;
        k = Math.tan(Math.PI * f0 / sampleRate);
        double ra1 = 2.0 * (k * k - 1.0) / (1.0 + k / q + k * k);
        double ra2 = (1.0 - k / q + k * k) / (1.0 + k / q + k * k);

        b[0] = pb0;
        b[1] = pb0 * -2.0 + pb1;
        b[2] = pb0 + pb1 * -2.0 + pb2;
        b[3] = pb1 + pb2 * -2.0;
        b[4] = pb2;
        a[0] = 1.0;
        a[1] = ra1 + pa1;
        a[2] = ra2 + pa1 * ra1 + pa2;
        a[3] = pa1 * ra2 + pa2 * ra1;
        a[4] = pa2 * ra2;
    }

    /** Fourth-order IIR in direct form II, one instance per channel. */
    private static final class KFilter {
        private final double[] b;
        private final double[] a;
        private final double[] v = new double[5];

        KFilter(double[] b, double[] a) {
            this.b = b.clone();
            this.a = a.clone();
        }

        void reset() {
            for (int i = 0; i < v.length; i++) {
                v[i] = 0;
            }
        }

        double process(double x) {
            double v0 = x - a[1] * v[1] - a[2] * v[2] - a[3] * v[3] - a[4] * v[4];
            double y = b[0] * v0 + b[1] * v[1] + b[2] * v[2] + b[3] * v[3] + b[4] * v[4];
            v[4] = v[3];
            v[3] = v[2];
            v[2] = v[1];
            v[1] = v0;
            return y;
        }
    }
}
