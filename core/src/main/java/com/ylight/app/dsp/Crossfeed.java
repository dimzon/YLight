package com.ylight.app.dsp;

/**
 * Headphone crossfeed: a fraction of the low-passed opposite channel is mixed
 * into each ear, which moves the image out of the head. Bauer/bs2b-style with a
 * one-pole low-pass and a short interaural delay.
 *
 * <p>Stereo only; other channel counts are left untouched.
 */
public final class Crossfeed {

    private int sampleRate = -1;
    private int channels = -1;
    private float mix = 0.5f;
    private float cutoffHz = 700f;
    private float lpCoeff;

    private float lpL;
    private float lpR;
    private float[] delayL = new float[0];
    private float[] delayR = new float[0];
    private int delayFrames;
    private int pos;

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        this.sampleRate = sampleRateHz;
        this.channels = channelCount;
        // ~0.3 ms interaural delay.
        delayFrames = Math.max(1, Math.round(0.0003f * sampleRateHz));
        delayL = new float[delayFrames];
        delayR = new float[delayFrames];
        updateCoeffs();
        reset();
    }

    public void set(float mixValue, float cutoff) {
        mix = Math.max(0f, Math.min(1f, mixValue));
        cutoffHz = Math.max(100f, Math.min(cutoff, 5000f));
        updateCoeffs();
    }

    private void updateCoeffs() {
        if (sampleRate > 0) {
            lpCoeff = (float) (1.0 - Math.exp(-2.0 * Math.PI * cutoffHz / sampleRate));
        }
    }

    public boolean isActive() {
        return channels == 2 && mix > 0f;
    }

    public void reset() {
        lpL = 0f;
        lpR = 0f;
        pos = 0;
        for (int i = 0; i < delayFrames; i++) {
            delayL[i] = 0f;
            delayR[i] = 0f;
        }
    }

    /** Processes one interleaved block in place. */
    public void process(float[] buf, int offset, int frames) {
        if (!isActive()) {
            return;
        }
        float a = lpCoeff;
        float m = mix;
        float direct = 1f - m;
        float lpl = lpL;
        float lpr = lpR;
        int p = pos;
        int n = delayFrames;
        int i = offset;
        for (int f = 0; f < frames; f++, i += 2) {
            float l = buf[i];
            float r = buf[i + 1];
            lpl += a * (l - lpl);
            lpr += a * (r - lpr);
            float dl = delayL[p];
            float dr = delayR[p];
            delayL[p] = lpl;
            delayR[p] = lpr;
            p++;
            if (p >= n) {
                p = 0;
            }
            buf[i] = l * direct + dr * m;
            buf[i + 1] = r * direct + dl * m;
        }
        lpL = lpl;
        lpR = lpr;
        pos = p;
    }
}
