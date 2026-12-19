package com.ylight.app.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.Design;
import com.ylight.app.Fonts;
import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * Shared shelf/section header: accent tick + bold title + optional meta
 * count + optional accent CTA ("Все →", "Play all"), plus the bordered
 * "Show more (N)" / "Show less" toggle pill used by collapsible feeds.
 * Mirrors the header component in docs/appearance-mockup.html.
 */
public final class SectionHeader {

    private static final String TAG_META = "yl_section_meta";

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

        // Kept in the hierarchy even when empty so updateMeta() can reveal it later.
        TextView metaView = new TextView(context);
        metaView.setTag(TAG_META);
        metaView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        metaView.setTextColor(Themes.textSecondary(context));
        metaView.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams metaLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        metaLp.leftMargin = dp(context, Design.SPACE_8);
        row.addView(metaView, metaLp);
        setMeta(metaView, meta);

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

    /** Updates (or hides) the meta count of a previously built header. */
    public static void updateMeta(LinearLayout header, CharSequence meta) {
        if (header == null) {
            return;
        }
        View metaView = header.findViewWithTag(TAG_META);
        if (metaView instanceof TextView) {
            setMeta((TextView) metaView, meta);
        }
    }

    private static void setMeta(TextView metaView, CharSequence meta) {
        if (meta == null || meta.length() == 0) {
            metaView.setText("");
            metaView.setVisibility(View.GONE);
        } else {
            metaView.setText(meta);
            metaView.setVisibility(View.VISIBLE);
        }
    }

    /** Full-width toggle pill for feeds: "Show more (N)" / "Show less". */
    public static TextView showMoreButton(Context context, boolean expanded, int hiddenCount) {
        return buildToggle(context,
                context.getString(R.string.show_more_count, hiddenCount),
                context.getString(R.string.show_less), expanded);
    }

    /** Bordered toggle pill; callers own the click listener and call updateToggle(). */
    public static TextView buildToggle(Context context, CharSequence moreLabel,
                                       CharSequence lessLabel, boolean expanded) {
        TextView button = new TextView(context);
        button.setGravity(Gravity.CENTER);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        button.setTypeface(Fonts.bold(context));
        button.setClickable(true);
        button.setFocusable(true);
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(dp(context, Design.RADIUS_PILL));
        shape.setColor(Color.TRANSPARENT);
        shape.setStroke(Math.max(1, dp(context, 1f)), Themes.dividerSolid(context));
        button.setBackground(shape);
        button.setPadding(dp(context, Design.SPACE_12), dp(context, Design.SPACE_8),
                dp(context, Design.SPACE_12), dp(context, Design.SPACE_8));
        button.setForeground(UiStyle.focusForeground(context, 999f));
        updateToggle(button, context, expanded, moreLabel, lessLabel);
        return button;
    }

    /** Refreshes the label/arrow of a toggle pill built with {@link #buildToggle}. */
    public static void updateToggle(TextView button, Context context, boolean expanded,
                                    CharSequence moreLabel, CharSequence lessLabel) {
        if (button == null) {
            return;
        }
        button.setTextColor(Themes.textSecondary(context));
        button.setText((expanded ? lessLabel : moreLabel) + (expanded ? "  ▴" : "  ▾"));
    }

    private static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
