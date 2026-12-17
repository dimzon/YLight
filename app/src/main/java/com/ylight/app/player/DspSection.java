package com.ylight.app.player;

import android.app.Activity;
import android.view.View;

import com.ylight.app.dsp.DspSettings;

/**
 * One section of the DSP settings page. Each section binds its own views
 * from the shared layout, maps them to and from {@link DspSettings} and
 * enables/disables its controls. The activity only composes the sections and
 * owns the document pickers.
 */
abstract class DspSection {

    protected final Activity activity;
    protected final DspPageHost host;
    protected final View root;
    /** Guards listeners while views are set programmatically. */
    protected boolean binding;

    DspSection(Activity activity, DspPageHost host) {
        this.activity = activity;
        this.host = host;
        this.root = activity.findViewById(android.R.id.content);
    }

    abstract void bindViews();

    abstract void configureRanges();

    abstract void installListeners();

    abstract void load(DspSettings settings);

    /** Writes this section's fields into a new settings snapshot. */
    abstract void writeTo(DspSettings.Builder builder, DspSettings current);

    abstract void updateLabels();

    abstract void setEnabled(boolean master);

    /** Restores defaults in this section's views (no publish). */
    abstract void resetDefaults();

    /** Called when returning to the page (settings may have changed). */
    void onResume() {
    }
}
