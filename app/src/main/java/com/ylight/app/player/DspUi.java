package com.ylight.app.player;

import android.view.View;

/** Small shared helpers for the DSP page widgets. */
final class DspUi {

    static final int DB_TENTHS_MAX = 240;      // -12..+12 dB in 0.1 dB steps
    static final int CEILING_MAX = 60;          // 0..-6 dB
    static final int RELEASE_MAX = 480;         // 20..500 ms
    static final int RELEASE_MIN_MS = 20;
    static final int LOOKAHEAD_MAX = 10;        // 0..5 ms, 0.5 ms steps
    static final int PERCENT_MAX = 100;
    static final int WIDTH_MAX = 200;           // 0..2x
    static final int BALANCE_MAX = 200;         // -1..+1
    static final int COMP_THRESHOLD_MAX = 60;   // -60..0 dB
    static final int COMP_RATIO_MAX = 190;      // 1..20
    static final int COMP_MAKEUP_MAX = 240;     // -12..+12 dB

    private DspUi() {
    }

    static void setEnabled(View view, boolean enabled) {
        view.setEnabled(enabled);
        view.setAlpha(enabled ? 1f : 0.4f);
    }

    static int dbToProgress(float db) {
        return Math.max(0, Math.min(DB_TENTHS_MAX, Math.round((db + 12f) * 10f)));
    }

    static float progressToDb(int progress) {
        return (progress - 120) / 10f;
    }

    /** Allocation-light "+1.5 dB" without String.format/Locale. */
    static String dbLabel(float db) {
        int tenths = Math.round(Math.abs(db) * 10f);
        return (db < 0 ? '-' : '+') + String.valueOf(tenths / 10)
                + "." + (tenths % 10) + " dB";
    }

    static String hundredthsLabel(int value, boolean signed) {
        int abs = Math.abs(value);
        String sign = signed ? (value < 0 ? "-" : "+") : "";
        return sign + (abs / 100) + "." + (abs % 100 < 10 ? "0" : "")
                + (abs % 100);
    }
}
