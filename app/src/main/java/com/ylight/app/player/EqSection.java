package com.ylight.app.player;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.ui.TokenDialogs;

/** Graphic 10-band EQ, presets and the parametric mode entry. */
final class EqSection extends DspSection {

    private static final int BANDS = 10;
    private static final int[] BAND_IDS = {
            R.id.dsp_band_0, R.id.dsp_band_1, R.id.dsp_band_2, R.id.dsp_band_3,
            R.id.dsp_band_4, R.id.dsp_band_5, R.id.dsp_band_6, R.id.dsp_band_7,
            R.id.dsp_band_8, R.id.dsp_band_9
    };
    private static final int[] BAND_VALUE_IDS = {
            R.id.dsp_band_value_0, R.id.dsp_band_value_1, R.id.dsp_band_value_2,
            R.id.dsp_band_value_3, R.id.dsp_band_value_4, R.id.dsp_band_value_5,
            R.id.dsp_band_value_6, R.id.dsp_band_value_7, R.id.dsp_band_value_8,
            R.id.dsp_band_value_9
    };
    private static final int[] BAND_FREQ_IDS = {
            R.id.dsp_band_freq_0, R.id.dsp_band_freq_1, R.id.dsp_band_freq_2,
            R.id.dsp_band_freq_3, R.id.dsp_band_freq_4, R.id.dsp_band_freq_5,
            R.id.dsp_band_freq_6, R.id.dsp_band_freq_7, R.id.dsp_band_freq_8,
            R.id.dsp_band_freq_9
    };
    private static final String[] PRESET_KEYS = {
            "flat", "bass", "vocal", "rock", "electronic", "podcast"
    };
    private static final int[] PRESET_NAMES = {
            R.string.dsp_preset_flat, R.string.dsp_preset_bass,
            R.string.dsp_preset_vocal, R.string.dsp_preset_rock,
            R.string.dsp_preset_electronic, R.string.dsp_preset_podcast
    };
    private static final float[][] PRESETS = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {6, 5, 3, 1, 0, 0, 0, 0, 0, 0},
            {-2, -1, 0, 2, 4, 4, 3, 1, 0, -1},
            {5, 4, 2, 0, -1, 0, 2, 3, 4, 4},
            {6, 5, 2, 0, -1, 1, 2, 3, 5, 5},
            {-4, -3, -1, 2, 4, 4, 3, 1, -1, -3}
    };

    private final SeekBar[] bands = new SeekBar[BANDS];
    private final TextView[] bandValues = new TextView[BANDS];
    private final TextView[] bandFreqs = new TextView[BANDS];

    private DspSegmented modeSeg;
    private FrameLayout modeContainer;
    private LinearLayout graphicGroup;
    private LinearLayout parametricGroup;
    private TextView offHint;
    private TextView parametricSummary;
    private Button presetButton;
    private Button parametricEdit;

    private boolean eqEnabled;
    private int eqMode = DspController.EQ_OFF;
    private int lastMode = DspController.EQ_GRAPHIC;
    private String presetKey = "user";

    EqSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_eq, detailMode, parent);
    }

    @Override
    void bindViews() {
        for (int i = 0; i < BANDS; i++) {
            bands[i] = root.findViewById(BAND_IDS[i]);
            bandValues[i] = root.findViewById(BAND_VALUE_IDS[i]);
            bandFreqs[i] = root.findViewById(BAND_FREQ_IDS[i]);
        }
        String[] labels = activity.getResources().getStringArray(R.array.dsp_band_labels);
        for (int i = 0; i < BANDS && i < labels.length; i++) {
            bandFreqs[i].setText(labels[i]);
        }
        modeContainer = root.findViewById(R.id.dsp_eq_mode_container);
        graphicGroup = root.findViewById(R.id.dsp_eq_graphic_group);
        parametricGroup = root.findViewById(R.id.dsp_eq_parametric_group);
        offHint = root.findViewById(R.id.dsp_eq_off_hint);
        parametricSummary = root.findViewById(R.id.dsp_parametric_summary);
        presetButton = root.findViewById(R.id.dsp_eq_preset);
        parametricEdit = root.findViewById(R.id.dsp_parametric_edit);

        modeSeg = new DspSegmented(activity);
        modeSeg.setItems(new String[]{
                activity.getString(R.string.dsp_eq_graphic),
                activity.getString(R.string.dsp_eq_parametric)
        });
        modeContainer.addView(modeSeg);
    }

    @Override
    void configureRanges() {
        for (SeekBar band : bands) {
            band.setMax(DspUi.DB_TENTHS_MAX);
        }
    }

    @Override
    void installListeners() {
        if (headerSwitch != null) {
            headerSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton button, boolean checked) {
                    if (binding) {
                        return;
                    }
                    int target = checked ? lastMode : DspController.EQ_OFF;
                    host.dsp().setEqMode(target);
                    host.syncFromController();
                }
            });
        }
        modeSeg.setOnChangeListener(new DspSegmented.OnChangeListener() {
            @Override
            public void onChanged(int index) {
                if (binding) {
                    return;
                }
                int mode = index == 0 ? DspController.EQ_GRAPHIC : DspController.EQ_PARAMETRIC;
                lastMode = mode;
                host.dsp().setEqMode(mode);
                host.syncFromController();
            }
        });

        SeekBar.OnSeekBarChangeListener seekListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateLabels();
                if (fromUser && !binding) {
                    presetKey = "user";
                    updatePresetButton();
                    host.publishThrottled();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                host.publishNow();
            }
        };
        for (SeekBar band : bands) {
            band.setOnSeekBarChangeListener(seekListener);
        }

        presetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPresetDialog();
            }
        });
        parametricEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(new Intent(activity, ParametricEqActivity.class));
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        int mode = host.dsp().eqMode();
        if (mode == DspController.EQ_PARAMETRIC) {
            lastMode = DspController.EQ_PARAMETRIC;
        } else if (mode == DspController.EQ_GRAPHIC) {
            lastMode = DspController.EQ_GRAPHIC;
        }
        eqMode = mode == DspController.EQ_PARAMETRIC ? DspController.EQ_PARAMETRIC
                : mode == DspController.EQ_GRAPHIC ? DspController.EQ_GRAPHIC
                : DspController.EQ_OFF;
        eqEnabled = eqMode != DspController.EQ_OFF;
        if (headerSwitch != null) {
            headerSwitch.setChecked(eqEnabled);
        }
        modeSeg.setSelectedIndex(eqMode == DspController.EQ_PARAMETRIC ? 1 : 0);
        float[] gains = host.dsp().gains();
        for (int i = 0; i < BANDS && i < gains.length; i++) {
            bands[i].setProgress(DspUi.dbToProgress(gains[i]));
        }
        presetKey = detectPreset(gains);
        binding = false;

        updateLabels();
        updatePresetButton();
        updateParametricSummary();
        updateModeVisibility();
        refreshSummary();
    }

    @Override
    protected boolean isBodyAvailable() {
        return eqEnabled || detailMode;
    }

    private void updateModeVisibility() {
        boolean graphic = eqEnabled && eqMode == DspController.EQ_GRAPHIC;
        boolean parametric = eqEnabled && eqMode == DspController.EQ_PARAMETRIC;
        offHint.setVisibility(eqEnabled ? View.GONE : View.VISIBLE);
        modeContainer.setVisibility(eqEnabled ? View.VISIBLE : View.GONE);
        graphicGroup.setVisibility(graphic ? View.VISIBLE : View.GONE);
        parametricGroup.setVisibility(parametric ? View.VISIBLE : View.GONE);
        refreshBodyVisibility();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        writeTo(builder, current, gains());
    }

    /** Same, with the gains read once by the caller. */
    void writeTo(DspSettings.Builder builder, DspSettings current, float[] gains) {
        builder.eqBands(host.dsp().activeEqBands(gains));
    }

    float[] gains() {
        float[] gains = new float[BANDS];
        for (int i = 0; i < BANDS; i++) {
            gains[i] = DspUi.progressToDb(bands[i].getProgress());
        }
        return gains;
    }

    @Override
    CharSequence summary() {
        if (!eqEnabled) {
            return activity.getString(R.string.dsp_off);
        }
        if (eqMode == DspController.EQ_PARAMETRIC) {
            int count = host.dsp().parametricBandCount();
            String bandsText = activity.getResources()
                    .getQuantityString(R.plurals.dsp_bands_count, count, count);
            return activity.getString(R.string.dsp_eq_summary_parametric, bandsText);
        }
        return activity.getString(R.string.dsp_eq_summary_graphic, presetLabel());
    }

    @Override
    void refreshDerivedState() {
        updateParametricSummary();
    }

    private void updateLabels() {
        for (int i = 0; i < BANDS; i++) {
            bandValues[i].setText(DspUi.signedDb(activity,
                    DspUi.progressToDb(bands[i].getProgress())));
        }
    }

    private void updatePresetButton() {
        presetButton.setText(activity.getString(R.string.dsp_preset_current, presetLabel()));
    }

    private void updateParametricSummary() {
        int count = host.dsp().parametricBandCount();
        String bandsText = activity.getResources()
                .getQuantityString(R.plurals.dsp_bands_count, count, count);
        parametricSummary.setText(activity.getString(R.string.dsp_parametric_row_hint, bandsText));
    }

    private String presetLabel() {
        if ("user".equals(presetKey)) {
            return activity.getString(R.string.dsp_preset_user);
        }
        for (int i = 0; i < PRESET_KEYS.length; i++) {
            if (PRESET_KEYS[i].equals(presetKey)) {
                return activity.getString(PRESET_NAMES[i]);
            }
        }
        return activity.getString(R.string.dsp_preset_user);
    }

    private static String detectPreset(float[] gains) {
        for (int p = 0; p < PRESETS.length; p++) {
            boolean match = true;
            for (int i = 0; i < BANDS; i++) {
                if (Math.abs(gains[i] - PRESETS[p][i]) > 0.06f) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return PRESET_KEYS[p];
            }
        }
        return "user";
    }

    private void showPresetDialog() {
        String[] labels = new String[PRESET_NAMES.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i] = activity.getString(PRESET_NAMES[i]);
        }
        int current = -1;
        for (int i = 0; i < PRESET_KEYS.length; i++) {
            if (PRESET_KEYS[i].equals(presetKey)) {
                current = i;
                break;
            }
        }
        TokenDialogs.options(activity, activity.getString(R.string.dsp_preset),
                labels, current, false, new TokenDialogs.OnPick() {
                    @Override
                    public void onPick(int which) {
                        applyPreset(which);
                    }
                });
    }

    private void applyPreset(int index) {
        binding = true;
        for (int i = 0; i < BANDS; i++) {
            bands[i].setProgress(DspUi.dbToProgress(PRESETS[index][i]));
        }
        presetKey = PRESET_KEYS[index];
        binding = false;
        updateLabels();
        updatePresetButton();
        host.publishNow();
    }
}
