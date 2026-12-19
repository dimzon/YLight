package com.ylight.app.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.Design;
import com.ylight.app.Themes;

/** Shared visual helpers for cards, focus states, accent controls and tokens. */
public final class UiStyle {

    private UiStyle() {
    }

    static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    static int withAlpha(int color, int alpha) {
        return Design.withAlpha(color, alpha);
    }

    /** Small vertical accent bar used by section headers. */
    static GradientDrawable accentTick(Context context) {
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(dp(context, 2f));
        shape.setColor(Themes.accentColor(context));
        return shape;
    }

    /** Best-contrast text color for an accent-filled control. */
    static int contrastTextColor(int color) {
        return Design.onColor(color);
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

    /** Accent-tinted ring + fill for keyboard/touch focus, using design tokens. */
    static StateListDrawable focusForeground(Context context, float radiusDp) {
        int accent = Themes.accentColor(context);
        StateListDrawable states = new StateListDrawable();
        GradientDrawable focused = new GradientDrawable();
        focused.setCornerRadius(dp(context, radiusDp));
        focused.setColor(withAlpha(accent, 0x1F));
        focused.setStroke(Math.max(1, dp(context, 1.5f)), accent);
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
        bg.setCornerRadius(dp(context, Design.RADIUS_BUTTON));
        bg.setColor(accent);
        view.setBackground(bg);
        view.setTextColor(contrastTextColor(accent));
        view.setGravity(Gravity.CENTER);
        view.setPadding(dp(context, padH), dp(context, padV),
                dp(context, padH), dp(context, padV));
        view.setMinimumWidth(0);
        view.setMinimumHeight(0);
    }

    /**
     * Tints framework switches, checks, seek bars, progress and text fields
     * with the resolved accent (including custom colors) so framework widgets
     * don't fall back to the nearest-preset theme accent.
     */
    public static void tintControls(View root, Context context) {
        if (root == null) {
            return;
        }
        int accent = Themes.accentColor(context);
        int onAccent = Design.onColor(accent);
        int track = Themes.trackColor(context);
        tintControls(root, accent, onAccent, track, Themes.textSecondary(context));
    }

    private static void tintControls(View view, int accent, int onAccent, int track,
                                     int inactive) {
        if (view instanceof Switch) {
            Switch sw = (Switch) view;
            sw.setThumbTintList(new ColorStateList(
                    new int[][]{new int[]{android.R.attr.state_checked}, new int[]{}},
                    new int[]{onAccent, 0xFFF5F5F5}));
            sw.setTrackTintList(new ColorStateList(
                    new int[][]{new int[]{android.R.attr.state_checked}, new int[]{}},
                    new int[]{accent, track}));
        } else if (view instanceof CompoundButton) {
            ((CompoundButton) view).setButtonTintList(new ColorStateList(
                    new int[][]{new int[]{android.R.attr.state_checked}, new int[]{}},
                    new int[]{accent, inactive}));
        } else if (view instanceof SeekBar) {
            SeekBar bar = (SeekBar) view;
            bar.setProgressTintList(ColorStateList.valueOf(accent));
            bar.setThumbTintList(ColorStateList.valueOf(accent));
            bar.setProgressBackgroundTintList(ColorStateList.valueOf(track));
        } else if (view instanceof ProgressBar) {
            ((ProgressBar) view).setIndeterminateTintList(ColorStateList.valueOf(accent));
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                tintControls(group.getChildAt(i), accent, onAccent, track, inactive);
            }
        }
    }
}
