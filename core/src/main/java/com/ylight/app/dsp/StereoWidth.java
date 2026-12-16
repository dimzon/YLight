package com.ylight.app.dsp;

/**
 * Mid/side stereo width, mono fold-down and balance.
 *
 * <p>width 0 = mono, 1 = unchanged, 2 = doubled side signal. balance -1 puts
 * everything on the left, +1 on the right. Mono input is only affected by
 * balance.
 */
public final class StereoWidth {

    private int channels = -1;
    private float width = 1f;
    private float balance;

    public void configure(int channelCount) {
        if (channelCount <= 0) {
            throw new IllegalArgumentException("channels: " + channelCount);
        }
        channels = channelCount;
    }

    public void set(float widthValue, float balanceValue) {
        width = Math.max(0f, Math.min(2f, widthValue));
        balance = Math.max(-1f, Math.min(1f, balanceValue));
    }

    public boolean isActive() {
        return channels == 2 && (width != 1f || balance != 0f);
    }

    public void reset() {
        // Stateless.
    }

    public void process(float[] buf, int offset, int frames) {
        if (!isActive()) {
            return;
        }
        float w = width;
        float b = balance;
        float leftGain = b > 0f ? 1f - b : 1f;
        float rightGain = b < 0f ? 1f + b : 1f;
        int i = offset;
        for (int f = 0; f < frames; f++, i += 2) {
            float l = buf[i];
            float r = buf[i + 1];
            float m = (l + r) * 0.5f;
            float s = (l - r) * 0.5f * w;
            buf[i] = (m + s) * leftGain;
            buf[i + 1] = (m - s) * rightGain;
        }
    }
}
