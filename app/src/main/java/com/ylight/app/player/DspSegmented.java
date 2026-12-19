package com.ylight.app.player;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;

import java.util.ArrayList;
import java.util.List;

/**
 * Small segmented selector used by the DSP page (EQ mode, spatial mode,
 * binaural engine). Framework-only, accent-aware, D-pad friendly.
 */
final class DspSegmented extends LinearLayout {

    interface OnChangeListener {
        void onChanged(int index);
    }

    private final List<TextView> items = new ArrayList<>();
    private final int accentColor;
    private final int accentTextColor;
    private final int secondaryColor;
    private int selected = 0;
    private OnChangeListener listener;

    DspSegmented(Context context) {
        super(context);
        accentColor = DspUi.accentColor(context);
        accentTextColor = DspUi.contrastTextColor(accentColor);
        secondaryColor = Themes.textSecondary(context);
        setOrientation(HORIZONTAL);
        setBackgroundResource(R.drawable.bg_dsp_segment_group);
        setPadding(DspUi.dp(context, 3), DspUi.dp(context, 3),
                DspUi.dp(context, 3), DspUi.dp(context, 3));
        setLayoutParams(new FrameLayout.LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
    }

    void setItems(String[] labels) {
        removeAllViews();
        items.clear();
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            TextView item = new TextView(getContext());
            item.setText(labels[i]);
            item.setGravity(Gravity.CENTER);
            item.setTypeface(Typeface.DEFAULT_BOLD);
            item.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            item.setMaxLines(2);
            item.setPadding(DspUi.dp(getContext(), 5), DspUi.dp(getContext(), 8),
                    DspUi.dp(getContext(), 5), DspUi.dp(getContext(), 8));
            LayoutParams lp = new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f);
            if (i > 0) {
                lp.setMarginStart(DspUi.dp(getContext(), 3));
            }
            item.setLayoutParams(lp);
            item.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!isEnabled() || index == selected) {
                        return;
                    }
                    selected = index;
                    updateVisuals();
                    if (listener != null) {
                        listener.onChanged(selected);
                    }
                }
            });
            addView(item);
            items.add(item);
        }
        updateVisuals();
    }

    void setSelectedIndex(int index) {
        if (index < 0 || index >= items.size()) {
            return;
        }
        selected = index;
        updateVisuals();
    }

    int getSelectedIndex() {
        return selected;
    }

    void setOnChangeListener(OnChangeListener value) {
        listener = value;
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1f : 0.4f);
        for (TextView item : items) {
            item.setEnabled(enabled);
            item.setClickable(enabled);
            item.setFocusable(enabled);
        }
        updateVisuals();
    }

    private void updateVisuals() {
        for (int i = 0; i < items.size(); i++) {
            TextView item = items.get(i);
            boolean active = i == selected;
            if (active) {
                item.setBackground(DspUi.roundedFill(accentColor, 8f, getContext()));
                item.setTextColor(accentTextColor);
            } else {
                item.setBackground(null);
                item.setTextColor(secondaryColor);
            }
        }
    }
}
