package com.ylight.app.player;

/** YLight's original AVS detector: a bass spike over a moving average. */
final class BassAvsBeatDetector implements AvsBeatDetector {
    private static final long MIN_BEAT_INTERVAL_MS = 150L;

    private float bassEma;
    private long lastBeatMs;

    @Override
    public boolean update(float bass, float[] stereo, float[] mono, long nowMs) {
        float ema = bassEma;
        bassEma = ema * 0.9f + bass * 0.1f;
        if (ema > 0.01f && bass > ema * 1.25f + 0.04f
                && nowMs - lastBeatMs >= MIN_BEAT_INTERVAL_MS) {
            lastBeatMs = nowMs;
            return true;
        }
        return false;
    }
}
