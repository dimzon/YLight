package com.ylight.app.dsp;

/**
 * Binaural renderer for headphones with two engines:
 *
 * <ul>
 *   <li><b>Parametric</b>: each stereo channel is a virtual speaker; per
 *   source-ear path it computes a Woodworth ITD, a head-shadow low-pass and a
 *   distance gain. Head yaw rotates the sources around the head.</li>
 *   <li><b>HRIR</b>: the same four source-ear paths use measured impulse
 *   responses (left/right ear WAV profile) through partitioned convolution.
 *   Head yaw adjusts the ipsilateral/contralateral weights.</li>
 * </ul>
 *
 * <p>Pure Java, stereo only. HRIR convolution adds one block of latency.
 */
public final class BinauralRenderer {

    private static final float HEAD_RADIUS_M = 0.0875f;
    private static final float SPEED_OF_SOUND_MPS = 343f;
    /** FFT block of the HRIR engine; exposed for control-thread prep. */
    public static final int HRIR_BLOCK = 64;

    private int sampleRate = -1;
    private int channels = -1;
    private boolean enabled;
    private float mix = 0.6f;
    private float speakerAzimuthDeg = 30f;
    private float headYawDeg;

    // Parametric engine.
    private float[] ringL = new float[0];
    private float[] ringR = new float[0];
    private int capacity;
    private int pos;
    private int dLL, dLR, dRL, dRR;
    private float cLL, cLR, cRL, cRR;
    private float gLL, gLR, gRL, gRR;
    private float lpLL, lpLR, lpRL, lpRR;
    private float lastYaw = Float.NaN;
    private float lastAzimuth = Float.NaN;
    private final float[] pathD = new float[4];
    private final float[] pathC = new float[4];
    private final float[] pathG = new float[4];

    // HRIR engine.
    private boolean hrirMode;
    private PartitionedConvolver convLL;
    private PartitionedConvolver convLR;
    private PartitionedConvolver convRL;
    private PartitionedConvolver convRR;
    private float[] scratchA = new float[0];
    private float[] scratchB = new float[0];
    private float[] scratchOutL = new float[0];

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        sampleRate = sampleRateHz;
        channels = channelCount;
        capacity = Math.max(8, Math.round(0.001f * sampleRateHz) + 2);
        ringL = new float[capacity];
        ringR = new float[capacity];
        lastYaw = Float.NaN;
        lastAzimuth = Float.NaN;
        reset();
        updatePaths();
    }

    public void set(boolean on, float mixValue, float azimuthDegrees) {
        enabled = on;
        mix = Math.max(0f, Math.min(1f, mixValue));
        speakerAzimuthDeg = Math.max(0f, Math.min(90f, azimuthDegrees));
        if (sampleRate > 0) {
            updatePaths();
        }
    }

    public void setHrirMode(boolean on) {
        hrirMode = on;
    }

    public boolean isHrirMode() {
        return hrirMode && convolversReady();
    }

    /**
     * Sets a measured HRIR profile: left-ear and right-ear impulse responses.
     * Treats the arrays as immutable; allocates convolver state, so call from
     * the control thread. {@code null} disables the HRIR engine.
     */
    public void setHrirProfile(float[] leftEar, float[] rightEar) {
        if (leftEar == null || rightEar == null
                || leftEar.length == 0 || rightEar.length == 0) {
            commitHrir(null, null, null, null);
            return;
        }
        // Two shared kernels: LL/RR use the left ear, LR/RL the right one.
        PartitionedConvolver.Kernel left =
                PartitionedConvolver.kernel(HRIR_BLOCK, leftEar);
        PartitionedConvolver.Kernel right =
                PartitionedConvolver.kernel(HRIR_BLOCK, rightEar);
        commitHrir(new PartitionedConvolver(left),   // L -> left
                new PartitionedConvolver(right),     // L -> right
                new PartitionedConvolver(right),     // R -> left
                new PartitionedConvolver(left));     // R -> right
    }

    /**
     * Installs pre-built HRIR convolvers (cheap reference swap, safe on the
     * audio thread). {@code null} disables the HRIR engine.
     */
    public void commitHrir(PartitionedConvolver ll, PartitionedConvolver lr,
                           PartitionedConvolver rl, PartitionedConvolver rr) {
        convLL = ll;
        convLR = lr;
        convRL = rl;
        convRR = rr;
    }

    public void setHeadYawDeg(float yawDegrees) {
        headYawDeg = Math.max(-80f, Math.min(80f, yawDegrees));
        if (sampleRate > 0) {
            updatePaths();
        }
    }

    public boolean isActive() {
        return enabled && channels == 2;
    }

    /** Latency of the HRIR convolution path, in frames. */
    public int latencyFrames() {
        return isActive() && isHrirMode() ? HRIR_BLOCK : 0;
    }

    /** Longest current path delay; pure accessor (paths update on set). */
    public int delayFrames() {
        return Math.max(dLL, Math.max(dLR, Math.max(dRL, dRR)));
    }

    private boolean convolversReady() {
        return convLL != null && convLR != null && convRL != null && convRR != null;
    }

    public void reset() {
        pos = 0;
        lpLL = lpLR = lpRL = lpRR = 0f;
        if (ringL.length > 0) {
            java.util.Arrays.fill(ringL, 0f);
            java.util.Arrays.fill(ringR, 0f);
        }
        if (convolversReady()) {
            convLL.reset();
            convLR.reset();
            convRL.reset();
            convRR.reset();
        }
    }

    /** Processes one interleaved stereo block in place. */
    public void process(float[] buf, int offset, int frames) {
        if (!isActive()) {
            return;
        }
        if (isHrirMode()) {
            processHrir(buf, offset, frames);
        } else {
            processParametric(buf, offset, frames);
        }
    }

    private void processParametric(float[] buf, int offset, int frames) {
        updatePaths();
        float lpll = lpLL, lplr = lpLR, lprl = lpRL, lprr = lpRR;
        float cll = cLL, clr = cLR, crl = cRL, crr = cRR;
        float gll = gLL, glr = gLR, grl = gRL, grr = gRR;
        int dll = dLL, dlr = dLR, drl = dRL, drr = dRR;
        int cap = capacity;
        int p = pos;
        float wet = mix;
        float dry = 1f - 0.5f * wet;
        int i = offset;
        for (int n = 0; n < frames; n++, i += 2) {
            float l = buf[i];
            float r = buf[i + 1];
            ringL[p] = l;
            ringR[p] = r;
            int ill = p - dll;
            if (ill < 0) {
                ill += cap;
            }
            int ilr = p - dlr;
            if (ilr < 0) {
                ilr += cap;
            }
            int irl = p - drl;
            if (irl < 0) {
                irl += cap;
            }
            int irr = p - drr;
            if (irr < 0) {
                irr += cap;
            }
            float xll = ringL[ill];
            float xlr = ringL[ilr];
            float xrl = ringR[irl];
            float xrr = ringR[irr];
            lpll += cll * (xll - lpll);
            lplr += clr * (xlr - lplr);
            lprl += crl * (xrl - lprl);
            lprr += crr * (xrr - lprr);
            buf[i] = l * dry + wet * (gll * lpll + grl * lprl);
            buf[i + 1] = r * dry + wet * (glr * lplr + grr * lprr);
            p++;
            if (p >= cap) {
                p = 0;
            }
        }
        pos = p;
        lpLL = lpll;
        lpLR = lplr;
        lpRL = lprl;
        lpRR = lprr;
    }

    private void updatePaths() {
        if (headYawDeg == lastYaw && speakerAzimuthDeg == lastAzimuth) {
            return;
        }
        lastYaw = headYawDeg;
        lastAzimuth = speakerAzimuthDeg;
        // 0: L->left, 1: L->right, 2: R->left, 3: R->right
        path(-speakerAzimuthDeg, -90f, 0);
        path(-speakerAzimuthDeg, 90f, 1);
        path(speakerAzimuthDeg, -90f, 2);
        path(speakerAzimuthDeg, 90f, 3);
        dLL = (int) pathD[0];
        dLR = (int) pathD[1];
        dRL = (int) pathD[2];
        dRR = (int) pathD[3];
        cLL = pathC[0];
        cLR = pathC[1];
        cRL = pathC[2];
        cRR = pathC[3];
        gLL = pathG[0];
        gLR = pathG[1];
        gRL = pathG[2];
        gRR = pathG[3];
    }

    private void path(float sourceDeg, float earDeg, int index) {
        double theta = normalizeDeg(sourceDeg - headYawDeg);
        double delta = normalizeDeg(theta - earDeg);
        double abs = Math.abs(Math.toRadians(delta));
        double seconds = (HEAD_RADIUS_M / SPEED_OF_SOUND_MPS)
                * (Math.sin(abs) + abs);
        pathD[index] = Math.min(capacity - 1,
                (float) Math.round(seconds * sampleRate));
        double cutoff = 18000.0 * Math.exp(-Math.abs(delta) / 45.0);
        cutoff = Math.max(300.0, Math.min(20000.0, cutoff));
        pathC[index] = (float) (1.0 - Math.exp(-2.0 * Math.PI * cutoff / sampleRate));
        pathG[index] = (float) (0.4 + 0.6 * Math.cos(Math.toRadians(delta) / 2.0));
    }

    private static double normalizeDeg(double deg) {
        double x = deg % 360.0;
        if (x > 180.0) {
            x -= 360.0;
        } else if (x < -180.0) {
            x += 360.0;
        }
        return x;
    }

    private void processHrir(float[] buf, int offset, int frames) {
        ensureScratch(frames);
        float yawNorm = headYawDeg / 90f;
        float gLL = Math.max(0.1f, 1f - 0.3f * yawNorm);
        float gRL = Math.max(0.1f, 1f + 0.3f * yawNorm);
        float gLR = Math.max(0.1f, 1f + 0.3f * yawNorm);
        float gRR = Math.max(0.1f, 1f - 0.3f * yawNorm);
        float wet = mix;
        float dry = 1f - 0.5f * wet;

        // Left ear.
        for (int n = 0; n < frames; n++) {
            scratchA[n] = buf[offset + n * 2];
            scratchB[n] = buf[offset + n * 2 + 1];
        }
        convLL.process(scratchA, 0, frames);
        convRL.process(scratchB, 0, frames);
        for (int n = 0; n < frames; n++) {
            scratchOutL[n] = scratchA[n] * gLL + scratchB[n] * gRL;
        }

        // Right ear.
        for (int n = 0; n < frames; n++) {
            scratchA[n] = buf[offset + n * 2];
            scratchB[n] = buf[offset + n * 2 + 1];
        }
        convLR.process(scratchA, 0, frames);
        convRR.process(scratchB, 0, frames);
        for (int n = 0; n < frames; n++) {
            float left = buf[offset + n * 2] * dry + wet * scratchOutL[n];
            float right = buf[offset + n * 2 + 1] * dry
                    + wet * (scratchA[n] * gLR + scratchB[n] * gRR);
            buf[offset + n * 2] = left;
            buf[offset + n * 2 + 1] = right;
        }
    }

    private void ensureScratch(int frames) {
        if (scratchA.length < frames) {
            scratchA = new float[frames];
            scratchB = new float[frames];
            scratchOutL = new float[frames];
        }
    }
}
