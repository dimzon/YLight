package com.ylight.app.player;

import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Crossfade duration selector (off / 3 s / 6 s / 10 s). */
final class CrossfadeSection extends DspSection {

    static final int[] PRESETS_MS = {0, 3000, 6000, 10000};

    private DspSegmented segmented;
    private int selectedMs;

    CrossfadeSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_crossfade, detailMode, parent);
    }

    @Override
    void bindViews() {
        FrameLayout container = root.findViewById(R.id.dsp_crossfade_container);
        segmented = new DspSegmented(activity);
        segmented.setItems(new String[]{
                activity.getString(R.string.crossfade_off),
                activity.getString(R.string.crossfade_seconds, 3),
                activity.getString(R.string.crossfade_seconds, 6),
                activity.getString(R.string.crossfade_seconds, 10)
        });
        container.addView(segmented);
    }

    @Override
    void configureRanges() {
    }

    @Override
    void installListeners() {
        segmented.setOnChangeListener(new DspSegmented.OnChangeListener() {
            @Override
            public void onChanged(int index) {
                if (binding) {
                    return;
                }
                selectedMs = PRESETS_MS[Math.max(0, Math.min(PRESETS_MS.length - 1, index))];
                host.publishNow();
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        selectedMs = settings.crossfadeMs;
        int best = 0;
        int bestDiff = Integer.MAX_VALUE;
        for (int i = 0; i < PRESETS_MS.length; i++) {
            int diff = Math.abs(PRESETS_MS[i] - selectedMs);
            if (diff < bestDiff) {
                bestDiff = diff;
                best = i;
            }
        }
        selectedMs = PRESETS_MS[best];
        segmented.setSelectedIndex(best);
        binding = false;
        refreshSummary();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.crossfadeMs(selectedMs);
    }

    @Override
    CharSequence summary() {
        int index = 0;
        for (int i = 0; i < PRESETS_MS.length; i++) {
            if (PRESETS_MS[i] == selectedMs) {
                index = i;
                break;
            }
        }
        return labelFor(index);
    }

    private CharSequence labelFor(int index) {
        switch (index) {
            case 1:
                return activity.getString(R.string.crossfade_seconds, 3);
            case 2:
                return activity.getString(R.string.crossfade_seconds, 6);
            case 3:
                return activity.getString(R.string.crossfade_seconds, 10);
            default:
                return activity.getString(R.string.crossfade_off);
        }
    }
}
