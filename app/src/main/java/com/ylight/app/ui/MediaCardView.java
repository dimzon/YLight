package com.ylight.app.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.ylight.app.Fonts;
import com.ylight.app.ImageLoader;
import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * The single media card used by Home shelves and Library shelves.
 *
 * <p>Card background wraps the cover and the title/subtitle so the text is
 * visually attached to its card. All dimensions, typography, focus states and
 * loading overlay live here; callers only choose width, cover aspect and
 * whether to show the play badge.
 */
final class MediaCardView extends LinearLayout {

    private static final int PAD_DP = 8;

    private final FrameLayout cover;
    private final TextView placeholder;
    private final ImageView image;
    private final TextView titleView;
    private final TextView subtitleView;
    private final boolean playBadge;
    private View loadingView;

    MediaCardView(Context context, int widthDp, boolean squareCover, boolean playBadge) {
        super(context);
        this.playBadge = playBadge;
        setOrientation(VERTICAL);
        setPadding(dp(PAD_DP), dp(PAD_DP), dp(PAD_DP), dp(PAD_DP));
        setBackgroundResource(R.drawable.bg_dsp_card);
        setFocusable(true);
        setClickable(true);
        setForeground(UiStyle.focusForeground(context, 14f));
        LayoutParams lp = new LayoutParams(dp(widthDp), LayoutParams.WRAP_CONTENT);
        lp.rightMargin = dp(8);
        setLayoutParams(lp);

        int innerWidthDp = Math.max(1, widthDp - 2 * PAD_DP);
        int coverHeightDp = squareCover
                ? innerWidthDp
                : Math.round(innerWidthDp * 9f / 16f);

        cover = new FrameLayout(context);
        cover.setBackgroundColor(Themes.tabBg(context));
        UiStyle.clipRounded(cover, 10f);
        addView(cover, new LayoutParams(LayoutParams.MATCH_PARENT, dp(coverHeightDp)));

        placeholder = new TextView(context);
        placeholder.setTextSize(TypedValue.COMPLEX_UNIT_SP, 24f);
        placeholder.setTypeface(Fonts.bold(context));
        placeholder.setTextColor(Themes.textSecondary(context));
        placeholder.setGravity(Gravity.CENTER);
        cover.addView(placeholder, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        image = new ImageView(context);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        image.setVisibility(GONE);
        cover.addView(image, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        if (playBadge) {
            addPlayBadge();
        }

        titleView = new TextView(context);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        titleView.setTypeface(Fonts.bold(context));
        titleView.setTextColor(Themes.textPrimary(context));
        titleView.setMaxLines(2);
        titleView.setMinLines(2);
        titleView.setEllipsize(TextUtils.TruncateAt.END);
        titleView.setPadding(dp(2), dp(6), dp(2), 0);
        addView(titleView, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        subtitleView = new TextView(context);
        subtitleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        subtitleView.setTextColor(Themes.textSecondary(context));
        subtitleView.setMaxLines(1);
        subtitleView.setMinLines(1);
        subtitleView.setEllipsize(TextUtils.TruncateAt.END);
        subtitleView.setPadding(dp(2), dp(2), dp(2), 0);
        addView(subtitleView, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
    }

    static int shelfWidth(boolean wide) {
        return wide ? 190 : 158;
    }

    static int recentWidth(boolean wide) {
        return wide ? 124 : 102;
    }

    void setContent(CharSequence title, CharSequence subtitle,
                    String thumbUrl, String placeholderText) {
        String t = title != null ? title.toString() : "";
        String s = subtitle != null ? subtitle.toString() : "";
        titleView.setText(t);
        subtitleView.setText(s);
        String glyph = placeholderText != null && !placeholderText.isEmpty()
                ? placeholderText : glyphFor(t);
        placeholder.setText(glyph);
        boolean symbol = glyph.length() == 1
                && !Character.isLetterOrDigit(glyph.charAt(0));
        placeholder.setTypeface(symbol ? Typeface.DEFAULT_BOLD
                : Fonts.bold(getContext()));
        if (thumbUrl != null && !thumbUrl.isEmpty()) {
            image.setVisibility(VISIBLE);
            image.setImageDrawable(null);
            ImageLoader.load(thumbUrl, image);
        } else {
            image.setVisibility(GONE);
            image.setImageDrawable(null);
        }
        setContentDescription(s.isEmpty() ? t : t + ", " + s);
    }

    void setLoading(boolean loading) {
        if (loading) {
            if (loadingView != null) {
                return;
            }
            LinearLayout overlay = new LinearLayout(getContext());
            overlay.setOrientation(VERTICAL);
            overlay.setGravity(Gravity.CENTER);
            overlay.setBackgroundColor(Color.argb(140, 0, 0, 0));
            ProgressBar progress = new ProgressBar(getContext(), null,
                    android.R.attr.progressBarStyleSmall);
            progress.setIndeterminateTintList(
                    ColorStateList.valueOf(Color.WHITE));
            overlay.addView(progress, new LayoutParams(
                    LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
            TextView label = new TextView(getContext());
            label.setText(R.string.home_mix_loading);
            label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f);
            label.setTextColor(Color.WHITE);
            LayoutParams tlp = new LayoutParams(
                    LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
            tlp.topMargin = dp(4);
            overlay.addView(label, tlp);
            loadingView = overlay;
            cover.addView(overlay, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT));
        } else if (loadingView != null) {
            cover.removeView(loadingView);
            loadingView = null;
        }
    }

    private void addPlayBadge() {
        ImageView badge = new ImageView(getContext());
        badge.setImageResource(R.drawable.ic_card_play_badge);
        badge.setColorFilter(Color.WHITE);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                dp(26), dp(26), Gravity.END | Gravity.BOTTOM);
        lp.setMargins(0, 0, dp(7), dp(7));
        cover.addView(badge, lp);
    }

    private static String glyphFor(String title) {
        if (title == null || title.trim().isEmpty()) {
            return "♪";
        }
        return title.trim().substring(0, 1).toUpperCase(java.util.Locale.getDefault());
    }

    private int dp(float value) {
        return UiStyle.dp(getContext(), value);
    }
}
