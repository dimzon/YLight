package com.ylight.app.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;

import com.ylight.app.Themes;

/** Shared visual helpers for cards, focus states and accent buttons. */
final class UiStyle {

    private UiStyle() {
    }

    static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    static int withAlpha(int color, int alpha) {
        return (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
    }

    static int contrastTextColor(int color) {
        double luminance = 0.299 * Color.red(color)
                + 0.587 * Color.green(color)
                + 0.114 * Color.blue(color);
        return luminance > 186 ? 0xFF06201E : Color.WHITE;
    }

    static void clipRounded(View view, final float radiusDp) {
        view.setClipToOutline(true);
        view.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View v, Outline outline) {
                outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(),
                        dp(v.getContext(), radiusDp));
            }
        });
    }

    static StateListDrawable focusForeground(Context context, float radiusDp) {
        int accent = Themes.accentColor(context);
        StateListDrawable states = new StateListDrawable();
        GradientDrawable focused = new GradientDrawable();
        focused.setCornerRadius(dp(context, radiusDp));
        focused.setColor(withAlpha(accent, 0x1A));
        focused.setStroke(Math.max(1, dp(context, 2f)), accent);
        states.addState(new int[]{android.R.attr.state_focused}, focused);
        GradientDrawable pressed = new GradientDrawable();
        pressed.setCornerRadius(dp(context, radiusDp));
        pressed.setColor(withAlpha(accent, 0x22));
        states.addState(new int[]{android.R.attr.state_pressed}, pressed);
        return states;
    }

    static void styleAccentButton(TextView view, int padH, int padV) {
        Context context = view.getContext();
        int accent = Themes.accentColor(context);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(context, 10f));
        bg.setColor(accent);
        view.setBackground(bg);
        view.setTextColor(contrastTextColor(accent));
        view.setGravity(Gravity.CENTER);
        view.setPadding(dp(context, padH), dp(context, padV),
                dp(context, padH), dp(context, padV));
        view.setMinimumWidth(0);
        view.setMinimumHeight(0);
    }
}
