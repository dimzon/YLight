package com.ylight.app.player;

/** Standard beat detection from Winamp AVS (vis_avs/main.cpp, render). */
final class WinampAvsBeatDetector implements AvsBeatDetector {
    private int thresholdPeak;
    private int backgroundPeak;
    private int lastBeatPeak;

    @Override
    public boolean update(float bass, float[] stereo, float[] mono, long nowMs) {
        int level = 0;
        if (stereo != null && stereo.length >= AvsEngine.SPEC_POINTS * 2) {
            int left = 0;
            int right = 0;
            for (int i = 0; i < AvsEngine.SPEC_POINTS * 2; i += 2) {
                left += magnitude(stereo[i]);
                right += magnitude(stereo[i + 1]);
            }
            level = Math.max(left, right);
        } else {
            for (int i = 0; i < AvsEngine.SPEC_POINTS; i++) {
                level += magnitude(mono[i]);
            }
        }

        // Standard mode passes the raw beat through refineBeat unchanged.
        // Winamp increments beat_cnt before testing it, so there is no cooldown.
        thresholdPeak = (thresholdPeak * 125 + backgroundPeak * 3) / 128;
        if (level >= thresholdPeak * 34 / 32 && level > AvsEngine.SPEC_POINTS * 16) {
            thresholdPeak = (level + lastBeatPeak) / 2;
            lastBeatPeak = level;
            return true;
        }
        backgroundPeak = level > backgroundPeak ? level : backgroundPeak * 14 / 16;
        return false;
    }

    private static int magnitude(float sample) {
        // Winamp passes the signed high byte of PCM, then AVS takes its magnitude.
        int highByte = (int) Math.floor(sample * 128f);
        return Math.abs(Math.max(-128, Math.min(127, highByte)));
    }
}
