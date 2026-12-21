package com.ylight.app.player;

import android.app.Activity;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.ui.SectionHeader;

/**
 * One card/section of the rebuilt DSP page. Every section owns its inflated
 * view (one layout per section, reused by portrait cards and the landscape
 * detail pane), maps views to {@link DspSettings} and keeps its header
 * summary in sync.
 */
abstract class DspSection {

    protected final Activity activity;
    protected final DspPageHost host;
    protected final boolean detailMode;
    protected final View root;
    protected final View header;
    protected final TextView titleView;
    protected final TextView summaryView;
    protected final View body;
    protected final TextView chevron;
    protected final Switch headerSwitch;

    /** Guards listeners while views are set programmatically. */
    protected boolean binding;

    private final String title;
    private boolean collapsed;
    private TextView collapsePill;

    DspSection(Activity activity, DspPageHost host, int layoutRes, int titleRes,
               boolean detailMode, ViewGroup parent) {
        this.activity = activity;
        this.host = host;
        this.detailMode = detailMode;
        this.title = activity.getString(titleRes);
        LayoutInflater inflater = LayoutInflater.from(activity);
        root = inflater.inflate(layoutRes, parent, false);
        header = root.findViewById(R.id.dsp_section_header);
        chevron = root.findViewById(R.id.dsp_section_chevron);
        chevron.setTypeface(Typeface.DEFAULT_BOLD);
        titleView = root.findViewById(R.id.dsp_section_title);
        summaryView = root.findViewById(R.id.dsp_section_summary);
        body = root.findViewById(R.id.dsp_section_body);
        headerSwitch = root.findViewById(R.id.dsp_section_switch);
        titleView.setText(title);
        View tick = root.findViewById(R.id.dsp_section_tick);
        if (tick != null) {
            tick.setBackground(DspUi.roundedFill(DspUi.accentColor(activity), 2f, activity));
        }

        if (detailMode) {
            chevron.setVisibility(View.GONE);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19f);
            header.setClickable(false);
            header.setFocusable(false);
            header.setBackground(null);
            header.setPadding(DspUi.dp(activity, 12), header.getPaddingTop(),
                    header.getPaddingRight(), header.getPaddingBottom());
        } else {
            header.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    toggleCollapsed();
                }
            });
            if (root instanceof ViewGroup) {
                collapsePill = SectionHeader.buildToggle(activity,
                        activity.getString(R.string.show_more_params),
                        activity.getString(R.string.show_less), false);
                collapsePill.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        toggleCollapsed();
                    }
                });
                LinearLayout.LayoutParams pillLp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                int inset = DspUi.dp(activity, 12);
                pillLp.setMargins(inset, DspUi.dp(activity, 4),
                        inset, DspUi.dp(activity, 12));
                ((ViewGroup) root).addView(collapsePill, pillLp);
            }
        }
    }

    /** Called once after construction. */
    final void init() {
        bindViews();
        configureRanges();
        installListeners();
        refreshBodyVisibility();
    }

    final View getRoot() {
        return root;
    }

    final String getTitle() {
        return title;
    }

    final boolean isCollapsed() {
        return collapsed;
    }

    final void setCollapsed(boolean value) {
        if (detailMode) {
            collapsed = false;
        } else {
            collapsed = value;
        }
        refreshBodyVisibility();
    }

    private void toggleCollapsed() {
        if (detailMode) {
            return;
        }
        collapsed = !collapsed;
        refreshBodyVisibility();
    }

    protected void refreshBodyVisibility() {
        if (body == null) {
            return;
        }
        boolean available = isBodyAvailable();
        boolean show = !collapsed && available;
        body.setVisibility(show ? View.VISIBLE : View.GONE);
        if (chevron != null && !detailMode) {
            chevron.setText(collapsed ? "▸" : "▾");
        }
        if (collapsePill != null) {
            collapsePill.setVisibility(available ? View.VISIBLE : View.GONE);
            if (available) {
                SectionHeader.updateToggle(collapsePill, activity, !collapsed,
                        activity.getString(R.string.show_more_params),
                        activity.getString(R.string.show_less));
            }
        }
    }

    protected boolean isBodyAvailable() {
        return true;
    }

    abstract void bindViews();

    abstract void configureRanges();

    abstract void installListeners();

    abstract void load(DspSettings settings);

    abstract void writeTo(DspSettings.Builder builder, DspSettings current);

    /** One-line header summary describing the current state of the section. */
    abstract CharSequence summary();

    /** Cross-section derived state (warnings, dependent enablement). */
    void refreshDerivedState() {
    }

    void refreshSummary() {
        summaryView.setText(summary());
    }
}
