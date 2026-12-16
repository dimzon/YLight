package com.ylight.app.player;

/** Supplies the input beat for one AVS engine. Each engine owns its detector state. */
interface AvsBeatDetector {
    /** Bass is unsmoothed. PCM windows have 576 samples per channel; stereo is optional and interleaved. */
    boolean update(float bass, float[] stereo, float[] mono, long nowMs);
}
