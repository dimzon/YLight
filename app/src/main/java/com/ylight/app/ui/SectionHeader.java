package com.ylight.app.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.Design;
import com.ylight.app.Fonts;
import com.ylight.app.Themes;

/**
 * Shared shelf/section header: accent tick + bold title + optional meta
 * count + optional accent action ("Все", "Play all"). Mirrors the token
 * header component in docs/appearance-mockup.html.
 */
public final class SectionHeader {

    private SectionHeader() {
    }

    public static LinearLayout build(Context context, CharSequence title,
                                     CharSequence meta, CharSequence action,
                                     View.OnClickListener actionClick) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(context, Design.SPACE_2), dp(context, Design.SPACE_12),
                dp(context, Design.SPACE_2), dp(context, Design.SPACE_8));

        View tick = new View(context);
        tick.setBackground(UiStyle.accentTick(context));
        LinearLayout.LayoutParams tickLp = new LinearLayout.LayoutParams(
                dp(context, Design.SPACE_4), dp(context, Design.SPACE_16));
        tickLp.rightMargin = dp(context, Design.SPACE_8);
        row.addView(tick, tickLp);

        TextView titleView = new TextView(context);
        titleView.setText(title);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
        titleView.setTypeface(Fonts.bold(context));
        titleView.setTextColor(Themes.textPrimary(context));
        titleView.setMaxLines(1);
        titleView.setEllipsize(TextUtils.TruncateAt.END);
        row.addView(titleView, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        if (meta != null && meta.length() > 0) {
            TextView metaView = new TextView(context);
            metaView.setText(meta);
            metaView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
            metaView.setTextColor(Themes.textSecondary(context));
            LinearLayout.LayoutParams metaLp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            metaLp.leftMargin = dp(context, Design.SPACE_8);
            row.addView(metaView, metaLp);
        }

        if (action != null && action.length() > 0 && actionClick != null) {
            TextView actionView = new TextView(context);
            actionView.setText(action);
            actionView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            actionView.setTypeface(Fonts.bold(context));
            actionView.setTextColor(Themes.accentColor(context));
            actionView.setPadding(dp(context, Design.SPACE_8), dp(context, Design.SPACE_4),
                    dp(context, Design.SPACE_2), dp(context, Design.SPACE_4));
            actionView.setClickable(true);
            actionView.setFocusable(true);
            actionView.setForeground(UiStyle.focusForeground(context, 8f));
            actionView.setOnClickListener(actionClick);
            row.addView(actionView, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
        }
        return row;
    }

    private static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
