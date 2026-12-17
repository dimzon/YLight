package com.ylight.app.player;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Graphic 10-band EQ, preamp/headroom and the parametric mode entry. */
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
    private SeekBar preamp;
    private TextView preampValue;
    private Switch autoHeadroomSwitch;
    private Button presetButton;
    private Button parametricEdit;
    private RadioGroup eqModeGroup;
    private RadioButton eqOff;
    private RadioButton eqGraphic;
    private RadioButton eqParametric;

    EqSection(DspActivity activity) {
        super(activity, activity);
    }

    @Override
    void bindViews() {
        for (int i = 0; i < BANDS; i++) {
            bands[i] = root.findViewById(BAND_IDS[i]);
            bandValues[i] = root.findViewById(BAND_VALUE_IDS[i]);
        }
        preamp = root.findViewById(R.id.dsp_preamp);
        preampValue = root.findViewById(R.id.dsp_preamp_value);
        autoHeadroomSwitch = root.findViewById(R.id.dsp_auto_headroom);
        presetButton = root.findViewById(R.id.dsp_preset);
        parametricEdit = root.findViewById(R.id.dsp_parametric_edit);
        eqModeGroup = root.findViewById(R.id.dsp_eq_mode_group);
        eqOff = root.findViewById(R.id.dsp_eq_off);
        eqGraphic = root.findViewById(R.id.dsp_eq_graphic);
        eqParametric = root.findViewById(R.id.dsp_eq_parametric);
    }

    @Override
    void configureRanges() {
        for (SeekBar band : bands) {
            band.setMax(DspUi.DB_TENTHS_MAX);
        }
        preamp.setMax(DspUi.DB_TENTHS_MAX);
    }

    @Override
    void installListeners() {
        SeekBar.OnSeekBarChangeListener seekListener =
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress,
                                                  boolean fromUser) {
                        updateLabels();
                        if (fromUser && !binding) {
                            host.publishThrottled();
                        }
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                        host.publishNow();
                        if (seekBar == preamp
                                && DspUi.progressToDb(preamp.getProgress()) > 0f
                                && !host.dsp().settings().limiterEnabled) {
                            android.widget.Toast.makeText(activity,
                                    R.string.dsp_preamp_clip_warning,
                                    android.widget.Toast.LENGTH_SHORT).show();
                        }
                    }
                };
        for (SeekBar band : bands) {
            band.setOnSeekBarChangeListener(seekListener);
        }
        preamp.setOnSeekBarChangeListener(seekListener);

        eqModeGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (binding) {
                    return;
                }
                int mode = checkedId == R.id.dsp_eq_off
                        ? DspController.EQ_OFF
                        : checkedId == R.id.dsp_eq_parametric
                        ? DspController.EQ_PARAMETRIC
                        : DspController.EQ_GRAPHIC;
                host.dsp().setEqMode(mode);
                updateParametricButton();
                host.updateEnabledState();
            }
        });
        parametricEdit.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                activity.startActivity(new Intent(activity, ParametricEqActivity.class));
            }
        });
        presetButton.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                showPresetDialog();
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        preamp.setProgress(DspUi.dbToProgress(settings.preampDb));
        autoHeadroomSwitch.setChecked(settings.autoHeadroom);
        float[] gains = host.dsp().gains();
        for (int i = 0; i < BANDS; i++) {
            bands[i].setProgress(DspUi.dbToProgress(gains[i]));
        }
        int mode = host.dsp().eqMode();
        if (mode == DspController.EQ_OFF) {
            eqOff.setChecked(true);
        } else if (mode == DspController.EQ_PARAMETRIC) {
            eqParametric.setChecked(true);
        } else {
            eqGraphic.setChecked(true);
        }
        binding = false;
        updateParametricButton();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        writeTo(builder, current, gains());
    }

    /** Same, with the gains read once by the caller. */
    void writeTo(DspSettings.Builder builder, DspSettings current, float[] gains) {
        builder.preampDb(DspUi.progressToDb(preamp.getProgress()))
                .autoHeadroom(autoHeadroomSwitch.isChecked())
                .eqBands(host.dsp().activeEqBands(gains));
    }

    float[] gains() {
        float[] gains = new float[BANDS];
        for (int i = 0; i < BANDS; i++) {
            gains[i] = DspUi.progressToDb(bands[i].getProgress());
        }
        return gains;
    }

    @Override
    void updateLabels() {
        for (int i = 0; i < BANDS; i++) {
            bandValues[i].setText(DspUi.dbLabel(
                    DspUi.progressToDb(bands[i].getProgress())));
        }
        preampValue.setText(DspUi.dbLabel(DspUi.progressToDb(preamp.getProgress())));
    }

    @Override
    void setEnabled(boolean master) {
        boolean graphic = master && eqGraphic.isChecked();
        for (int i = 0; i < BANDS; i++) {
            DspUi.setEnabled(bands[i], graphic);
            DspUi.setEnabled(bandValues[i], graphic);
        }
        DspUi.setEnabled(eqModeGroup, master);
        DspUi.setEnabled(eqOff, master);
        DspUi.setEnabled(eqGraphic, master);
        DspUi.setEnabled(eqParametric, master);
        DspUi.setEnabled(parametricEdit, master && eqParametric.isChecked());
        DspUi.setEnabled(preamp, master);
        DspUi.setEnabled(preampValue, master);
        DspUi.setEnabled(autoHeadroomSwitch, master);
        DspUi.setEnabled(presetButton, graphic);
    }

    @Override
    void resetDefaults() {
        binding = true;
        preamp.setProgress(DspUi.dbToProgress(0f));
        for (SeekBar band : bands) {
            band.setProgress(DspUi.dbToProgress(0f));
        }
        autoHeadroomSwitch.setChecked(true);
        binding = false;
    }

    @Override
    void onResume() {
        // The parametric editor changes the mode behind our back.
        binding = true;
        int mode = host.dsp().eqMode();
        if (mode == DspController.EQ_OFF) {
            eqOff.setChecked(true);
        } else if (mode == DspController.EQ_PARAMETRIC) {
            eqParametric.setChecked(true);
        } else {
            eqGraphic.setChecked(true);
        }
        binding = false;
        updateParametricButton();
    }

    private void updateParametricButton() {
        int count = host.dsp().parametricBandCount();
        parametricEdit.setText(count == 0
                ? activity.getString(R.string.dsp_parametric_edit_empty)
                : activity.getString(R.string.dsp_parametric_edit, count));
    }

    private void showPresetDialog() {
        String[] labels = new String[PRESET_NAMES.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i] = activity.getString(PRESET_NAMES[i]);
        }
        new AlertDialog.Builder(activity)
                .setTitle(R.string.dsp_preset)
                .setItems(labels, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        applyPreset(which);
                    }
                })
                .show();
    }

    private void applyPreset(int index) {
        binding = true;
        for (int i = 0; i < BANDS; i++) {
            bands[i].setProgress(DspUi.dbToProgress(PRESETS[index][i]));
        }
        binding = false;
        updateLabels();
        host.publishNow();
    }
}
