package com.ylight.app.player;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;

import com.ylight.app.R;

import java.util.Locale;

/** Shared helpers for the DSP page widgets and formatting. */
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

    static final int NOTE_PLAIN = 0;
    static final int NOTE_INFO = 1;
    static final int NOTE_WARN = 2;
    static final int NOTE_OK = 3;

    private DspUi() {
    }

    static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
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

    static int accentColor(Context context) {
        TypedValue tv = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.colorAccent, tv, true)) {
            if (tv.resourceId != 0) {
                return context.getColor(tv.resourceId);
            }
            return tv.data;
        }
        return context.getColor(R.color.accent);
    }

    static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    static GradientDrawable roundedFill(int color, float radiusDp, Context context) {
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.RECTANGLE);
        shape.setColor(color);
        shape.setCornerRadius(dp(context, radiusDp));
        return shape;
    }

    private static String fixed(float value, int decimals) {
        return String.format(Locale.US, "%." + decimals + "f", value);
    }

    private static String signedNumber(float value, int decimals) {
        String body = fixed(Math.abs(value), decimals);
        return (value < -0.0001f ? "−" : "+") + body;
    }

    private static String negativeNumber(float value, int decimals) {
        String body = fixed(Math.abs(value), decimals);
        return (value < -0.0001f ? "−" : "") + body;
    }

    /** "+1.5 dB" / "−1.5 dB" localized. */
    static String signedDb(Context context, float db) {
        return context.getString(R.string.dsp_value_db, signedNumber(db, 1));
    }

    /** "−0.5 dB" (ceiling style, no plus). */
    static String ceilingDb(Context context, float db) {
        return context.getString(R.string.dsp_value_db, negativeNumber(db, 1));
    }

    /** "−18 dB" integer threshold style. */
    static String thresholdDb(Context context, float db) {
        int rounded = Math.round(db);
        String body = (rounded < 0 ? "−" : "") + Math.abs(rounded);
        return context.getString(R.string.dsp_value_db, body);
    }

    static String ratioLabel(Context context, float ratio) {
        return context.getString(R.string.dsp_value_ratio, fixed(ratio, 1));
    }

    static String msLabel(Context context, float ms, int decimals) {
        return context.getString(R.string.dsp_value_ms, fixed(ms, decimals));
    }

    static String widthLabel(Context context, float width) {
        return context.getString(R.string.dsp_value_width, fixed(width, 2));
    }

    static String widthNumber(float width) {
        return fixed(width, 2);
    }

    static String balanceLabel(float balance) {
        if (Math.abs(balance) < 0.005f) {
            return "0";
        }
        return (balance > 0 ? "+" : "−") + fixed(Math.abs(balance), 2);
    }

    static String percentLabel(float value) {
        return Math.round(value) + "%";
    }

    static String displayName(String path) {
        if (path == null || path.isEmpty()) {
            return "";
        }
        String name = Uri.parse(path).getLastPathSegment();
        return name == null ? path : name;
    }

    static void applyNote(TextView view, int kind) {
        Context context = view.getContext();
        int bgRes;
        int fgRes;
        if (kind == NOTE_INFO) {
            bgRes = R.color.dsp_note_info_bg;
            fgRes = R.color.dsp_note_info_text;
        } else if (kind == NOTE_WARN) {
            bgRes = R.color.dsp_note_warn_bg;
            fgRes = R.color.dsp_note_warn_text;
        } else if (kind == NOTE_OK) {
            bgRes = R.color.dsp_note_ok_bg;
            fgRes = R.color.dsp_note_ok_text;
        } else {
            view.setBackground(null);
            view.setTextColor(context.getColor(R.color.text_secondary));
            view.setPadding(dp(context, 2), dp(context, 4),
                    dp(context, 2), dp(context, 4));
            return;
        }
        view.setBackground(roundedFill(context.getColor(bgRes), 9f, context));
        view.setTextColor(context.getColor(fgRes));
        view.setPadding(dp(context, 10), dp(context, 8),
                dp(context, 10), dp(context, 8));
    }

    static int contrastTextColor(int accent) {
        double luminance = 0.299 * Color.red(accent)
                + 0.587 * Color.green(accent)
                + 0.114 * Color.blue(accent);
        return luminance > 186 ? 0xFF06201E : Color.WHITE;
    }
}
