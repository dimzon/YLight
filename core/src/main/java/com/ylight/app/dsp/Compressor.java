package com.ylight.app.dsp;

/**
 * Linked-stereo soft-knee compressor.
 *
 * <p>The peak envelope runs per sample; the logarithmic gain law is evaluated
 * only every {@link #GAIN_INTERVAL} samples and then smoothed, so there is no
 * {@code log10}/{@code pow} in the inner loop.
 */
public final class Compressor {

    private static final int GAIN_INTERVAL = 16;
    private static final float KNEE_DB = 6f;

    private int channels = -1;
    private int sampleRate = -1;
    private boolean enabled;

    private float thresholdDb = -18f;
    private float ratio = 3f;
    private float attackMs = 10f;
    private float releaseMs = 200f;
    private float makeupDb;

    private float attackCoeff = 1f;
    private float releaseCoeff = 1f;

    private float envelope;
    private float gain = 1f;
    private float targetGain = 1f;
    private int counter;

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        sampleRate = sampleRateHz;
        channels = channelCount;
        updateCoeffs();
        reset();
    }

    public void set(boolean on, float threshold, float ratioValue,
                    float attack, float release, float makeup) {
        enabled = on;
        thresholdDb = Math.max(-60f, Math.min(0f, threshold));
        ratio = Math.max(1f, Math.min(20f, ratioValue));
        attackMs = Math.max(0.1f, Math.min(500f, attack));
        releaseMs = Math.max(1f, Math.min(2000f, release));
        makeupDb = Math.max(-24f, Math.min(24f, makeup));
        updateCoeffs();
    }

    public boolean isActive() {
        return enabled;
    }

    private void updateCoeffs() {
        if (sampleRate <= 0) {
            return;
        }
        attackCoeff = (float) Math.exp(-1.0 / (attackMs * 0.001 * sampleRate));
        releaseCoeff = (float) Math.exp(-1.0 / (releaseMs * 0.001 * sampleRate));
    }

    public void reset() {
        envelope = 0f;
        gain = 1f;
        targetGain = 1f;
        counter = 0;
    }

    public void process(float[] buf, int offset, int frames) {
        if (!enabled || channels <= 0) {
            return;
        }
        float ac = attackCoeff;
        float rc = releaseCoeff;
        float env = envelope;
        float g = gain;
        float tg = targetGain;
        int count = counter;
        int i = offset;
        for (int n = 0; n < frames; n++) {
            float peak = 0f;
            for (int c = 0; c < channels; c++) {
                float abs = Math.abs(buf[i + c]);
                if (abs > peak) {
                    peak = abs;
                }
            }
            if (peak > env) {
                env = ac * env + (1f - ac) * peak;
            } else {
                env = rc * env + (1f - rc) * peak;
            }
            if (count == 0) {
                tg = targetGain(env);
            }
            count++;
            if (count >= GAIN_INTERVAL) {
                count = 0;
            }
            // Smooth towards the target; the envelope already moves smoothly.
            g += 0.25f * (tg - g);
            for (int c = 0; c < channels; c++) {
                buf[i + c] *= g;
            }
            i += channels;
        }
        envelope = env;
        gain = g;
        targetGain = tg;
        counter = count;
    }

    private float targetGain(float env) {
        float levelDb = (float) (20.0 * Math.log10(Math.max(env, 1e-9f)));
        float over = levelDb - thresholdDb;
        float knee = KNEE_DB;
        float reductionDb;
        if (over <= -knee / 2f) {
            reductionDb = 0f;
        } else if (over >= knee / 2f) {
            reductionDb = over * (1f - 1f / ratio);
        } else {
            float t = over + knee / 2f;
            reductionDb = t * t / (2f * knee) * (1f - 1f / ratio);
        }
        float gainDb = makeupDb - reductionDb;
        return (float) Math.pow(10.0, gainDb / 20.0);
    }
}
