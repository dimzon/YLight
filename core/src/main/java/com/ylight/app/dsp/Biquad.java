package com.ylight.app.dsp;

/**
 * One RBJ biquad section in direct form II transposed.
 *
 * <p>One instance handles one channel; coefficients are stored as floats for
 * the audio path and as doubles for analytic response checks. The class is not
 * thread-safe: the audio thread owns it.
 */
public final class Biquad {

    private double db0 = 1.0, db1, db2, da1, da2;
    private float b0 = 1f, b1, b2, a1, a2;
    private float z1, z2;

    public Biquad() {
        setIdentity();
    }

    /** Resets coefficients to a pass-through filter. State is kept. */
    public void setIdentity() {
        db0 = 1.0;
        db1 = db2 = da1 = da2 = 0.0;
        b0 = 1f;
        b1 = b2 = a1 = a2 = 0f;
    }

    public void setPeaking(double sampleRate, double freqHz, double gainDb, double q) {
        double a = Math.pow(10.0, gainDb / 40.0);
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double alpha = Math.sin(w0) / (2.0 * clampQ(q));
        double a0 = 1.0 + alpha / a;
        setRaw((1.0 + alpha * a) / a0,
                (-2.0 * cos) / a0,
                (1.0 - alpha * a) / a0,
                (-2.0 * cos) / a0,
                (1.0 - alpha / a) / a0);
    }

    public void setLowShelf(double sampleRate, double freqHz, double gainDb) {
        double a = Math.pow(10.0, gainDb / 40.0);
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double sin = Math.sin(w0);
        // Shelf slope S = 1.
        double alpha = sin / 2.0 * Math.sqrt(2.0);
        double beta = 2.0 * Math.sqrt(a) * alpha;
        double a0 = (a + 1.0) + (a - 1.0) * cos + beta;
        setRaw(a * ((a + 1.0) - (a - 1.0) * cos + beta) / a0,
                2.0 * a * ((a - 1.0) - (a + 1.0) * cos) / a0,
                a * ((a + 1.0) - (a - 1.0) * cos - beta) / a0,
                -2.0 * ((a - 1.0) + (a + 1.0) * cos) / a0,
                ((a + 1.0) + (a - 1.0) * cos - beta) / a0);
    }

    public void setHighShelf(double sampleRate, double freqHz, double gainDb) {
        double a = Math.pow(10.0, gainDb / 40.0);
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double sin = Math.sin(w0);
        double alpha = sin / 2.0 * Math.sqrt(2.0);
        double beta = 2.0 * Math.sqrt(a) * alpha;
        double a0 = (a + 1.0) - (a - 1.0) * cos + beta;
        setRaw(a * ((a + 1.0) + (a - 1.0) * cos + beta) / a0,
                -2.0 * a * ((a - 1.0) + (a + 1.0) * cos) / a0,
                a * ((a + 1.0) + (a - 1.0) * cos - beta) / a0,
                2.0 * ((a - 1.0) - (a + 1.0) * cos) / a0,
                ((a + 1.0) - (a - 1.0) * cos - beta) / a0);
    }

    public void setHighPass(double sampleRate, double freqHz, double q) {
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double alpha = Math.sin(w0) / (2.0 * clampQ(q));
        double a0 = 1.0 + alpha;
        setRaw((1.0 + cos) / 2.0 / a0,
                -(1.0 + cos) / a0,
                (1.0 + cos) / 2.0 / a0,
                -2.0 * cos / a0,
                (1.0 - alpha) / a0);
    }

    public void setLowPass(double sampleRate, double freqHz, double q) {
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double alpha = Math.sin(w0) / (2.0 * clampQ(q));
        double a0 = 1.0 + alpha;
        setRaw((1.0 - cos) / 2.0 / a0,
                (1.0 - cos) / a0,
                (1.0 - cos) / 2.0 / a0,
                -2.0 * cos / a0,
                (1.0 - alpha) / a0);
    }

    public void setBandPass(double sampleRate, double freqHz, double q) {
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double alpha = Math.sin(w0) / (2.0 * clampQ(q));
        double a0 = 1.0 + alpha;
        setRaw(alpha / a0, 0.0, -alpha / a0, -2.0 * cos / a0, (1.0 - alpha) / a0);
    }

    public void setNotch(double sampleRate, double freqHz, double q) {
        double w0 = angularFrequency(freqHz, sampleRate);
        double cos = Math.cos(w0);
        double alpha = Math.sin(w0) / (2.0 * clampQ(q));
        double a0 = 1.0 + alpha;
        setRaw(1.0 / a0, -2.0 * cos / a0, 1.0 / a0, -2.0 * cos / a0, (1.0 - alpha) / a0);
    }

    private void setRaw(double nb0, double nb1, double nb2, double na1, double na2) {
        db0 = nb0;
        db1 = nb1;
        db2 = nb2;
        da1 = na1;
        da2 = na2;
        b0 = (float) nb0;
        b1 = (float) nb1;
        b2 = (float) nb2;
        a1 = (float) na1;
        a2 = (float) na2;
    }

    private static double angularFrequency(double freqHz, double sampleRate) {
        double f = Math.max(10.0, Math.min(freqHz, sampleRate * 0.49));
        return 2.0 * Math.PI * f / sampleRate;
    }

    private static double clampQ(double q) {
        return Math.max(0.05, Math.min(q, 20.0));
    }

    /** Copies coefficients from another section; filter state is untouched. */
    public void copyCoefficientsFrom(Biquad other) {
        db0 = other.db0;
        db1 = other.db1;
        db2 = other.db2;
        da1 = other.da1;
        da2 = other.da2;
        b0 = other.b0;
        b1 = other.b1;
        b2 = other.b2;
        a1 = other.a1;
        a2 = other.a2;
    }

    public void reset() {
        z1 = 0f;
        z2 = 0f;
    }

    /** Single-sample path, used by tests and control code, not the audio loop. */
    public float processSample(float x) {
        float y = b0 * x + z1;
        z1 = b1 * x - a1 * y + z2;
        z2 = b2 * x - a2 * y;
        return y;
    }

    /**
     * Processes {@code frames} samples of one channel in an interleaved buffer.
     * State is kept in locals for the whole block (no field access per sample).
     */
    public void processBlock(float[] buf, int offset, int frames, int stride) {
        float lb0 = b0, lb1 = b1, lb2 = b2, la1 = a1, la2 = a2;
        float lz1 = z1, lz2 = z2;
        int i = offset;
        for (int n = 0; n < frames; n++, i += stride) {
            float x = buf[i];
            float y = lb0 * x + lz1;
            lz1 = lb1 * x - la1 * y + lz2;
            lz2 = lb2 * x - la2 * y;
            buf[i] = y;
        }
        z1 = lz1;
        z2 = lz2;
    }

    /** Analytic magnitude response in dB at {@code freqHz}. */
    public double magnitudeDb(double freqHz, double sampleRate) {
        double w = 2.0 * Math.PI * freqHz / sampleRate;
        double c1 = Math.cos(w);
        double s1 = -Math.sin(w);
        double c2 = Math.cos(2.0 * w);
        double s2 = -Math.sin(2.0 * w);
        double nr = db0 + db1 * c1 + db2 * c2;
        double ni = db1 * s1 + db2 * s2;
        double dr = 1.0 + da1 * c1 + da2 * c2;
        double di = da1 * s1 + da2 * s2;
        double mag = Math.hypot(nr, ni) / Math.hypot(dr, di);
        return 20.0 * Math.log10(Math.max(mag, 1e-12));
    }

    /** True when both poles lie strictly inside the unit circle. */
    public boolean isStable() {
        // Denominator z^2 + da1*z + da2.
        double discriminant = da1 * da1 - 4.0 * da2;
        if (discriminant >= 0.0) {
            double root = Math.sqrt(discriminant);
            double r1 = (-da1 + root) / 2.0;
            double r2 = (-da1 - root) / 2.0;
            return Math.abs(r1) < 1.0 - 1e-9 && Math.abs(r2) < 1.0 - 1e-9;
        }
        // Complex conjugate pair: |z|^2 = product of roots = da2.
        return da2 > 0.0 && Math.sqrt(da2) < 1.0 - 1e-9;
    }
}
