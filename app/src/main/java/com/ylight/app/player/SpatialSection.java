package com.ylight.app.player;

import android.net.Uri;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Spatial processing: crossfeed or binaural, stereo tools, HRIR, head tracking. */
final class SpatialSection extends DspSection {

    private RadioGroup spatialGroup;
    private RadioButton spatialOff;
    private RadioButton spatialCrossfeed;
    private RadioButton spatialBinaural;
    private SeekBar crossfeedMix;
    private TextView crossfeedValue;
    private SeekBar width;
    private TextView widthValue;
    private SeekBar balance;
    private TextView balanceValue;
    private RadioGroup binauralEngineGroup;
    private RadioButton binauralParametric;
    private RadioButton hrirRadio;
    private SeekBar binauralMix;
    private TextView binauralValue;
    private Button hrirLoad;
    private TextView hrirName;
    private Switch headTrackingSwitch;

    private final boolean headTrackingAvailable;
    private String hrirPath;

    SpatialSection(DspActivity activity) {
        super(activity, activity);
        headTrackingAvailable = new HeadTracker(activity).available();
    }

    @Override
    void bindViews() {
        spatialGroup = root.findViewById(R.id.dsp_spatial_group);
        spatialOff = root.findViewById(R.id.dsp_spatial_off);
        spatialCrossfeed = root.findViewById(R.id.dsp_spatial_crossfeed);
        spatialBinaural = root.findViewById(R.id.dsp_spatial_binaural);
        crossfeedMix = root.findViewById(R.id.dsp_crossfeed_mix);
        crossfeedValue = root.findViewById(R.id.dsp_crossfeed_value);
        width = root.findViewById(R.id.dsp_width);
        widthValue = root.findViewById(R.id.dsp_width_value);
        balance = root.findViewById(R.id.dsp_balance);
        balanceValue = root.findViewById(R.id.dsp_balance_value);
        binauralEngineGroup = root.findViewById(R.id.dsp_binaural_engine_group);
        binauralParametric = root.findViewById(R.id.dsp_binaural_parametric);
        hrirRadio = root.findViewById(R.id.dsp_hrir);
        binauralMix = root.findViewById(R.id.dsp_binaural_mix);
        binauralValue = root.findViewById(R.id.dsp_binaural_value);
        hrirLoad = root.findViewById(R.id.dsp_hrir_load);
        hrirName = root.findViewById(R.id.dsp_hrir_name);
        headTrackingSwitch = root.findViewById(R.id.dsp_head_tracking);
    }

    @Override
    void configureRanges() {
        crossfeedMix.setMax(DspUi.PERCENT_MAX);
        width.setMax(DspUi.WIDTH_MAX);
        balance.setMax(DspUi.BALANCE_MAX);
        binauralMix.setMax(DspUi.PERCENT_MAX);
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
                    }
                };
        crossfeedMix.setOnSeekBarChangeListener(seekListener);
        width.setOnSeekBarChangeListener(seekListener);
        balance.setOnSeekBarChangeListener(seekListener);
        binauralMix.setOnSeekBarChangeListener(seekListener);

        RadioGroup.OnCheckedChangeListener radioListener =
                new RadioGroup.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(RadioGroup group, int checkedId) {
                        if (binding) {
                            return;
                        }
                        host.updateEnabledState();
                        host.publishNow();
                    }
                };
        spatialGroup.setOnCheckedChangeListener(radioListener);
        binauralEngineGroup.setOnCheckedChangeListener(radioListener);

        hrirLoad.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                host.openDocumentPicker(DspActivity.REQUEST_HRIR_PROFILE);
            }
        });
        headTrackingSwitch.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        if (!binding) {
                            host.publishNow();
                        }
                    }
                });
        if (!headTrackingAvailable) {
            headTrackingSwitch.setText(R.string.dsp_head_tracking_no_sensor);
        }
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        if (settings.crossfeedEnabled) {
            spatialCrossfeed.setChecked(true);
        } else if (settings.binauralEnabled) {
            spatialBinaural.setChecked(true);
        } else {
            spatialOff.setChecked(true);
        }
        crossfeedMix.setProgress(Math.round(settings.crossfeedMix * 100f));
        width.setProgress(Math.round(settings.stereoWidth * 100f));
        balance.setProgress(Math.round(settings.balance * 100f) + 100);
        binauralMix.setProgress(Math.round(settings.binauralMix * 100f));
        if (settings.binauralHrirEnabled) {
            hrirRadio.setChecked(true);
        } else {
            binauralParametric.setChecked(true);
        }
        headTrackingSwitch.setChecked(headTrackingAvailable
                && settings.headTrackingEnabled);
        hrirPath = settings.hrirPath;
        binding = false;
        updateHrirLabel();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.crossfeedEnabled(spatialCrossfeed.isChecked())
                .crossfeedMix(crossfeedMix.getProgress() / 100f)
                .crossfeedCutoffHz(current.crossfeedCutoffHz)
                .stereoWidth(width.getProgress() / 100f)
                .balance((balance.getProgress() - 100) / 100f)
                .binauralEnabled(spatialBinaural.isChecked())
                .binauralMix(binauralMix.getProgress() / 100f)
                .binauralAzimuthDeg(current.binauralAzimuthDeg)
                .binauralHrirEnabled(hrirRadio.isChecked())
                .hrirPath(hrirPath)
                .headTrackingEnabled(headTrackingSwitch.isChecked());
    }

    @Override
    void updateLabels() {
        crossfeedValue.setText(crossfeedMix.getProgress() + "%");
        widthValue.setText(DspUi.hundredthsLabel(width.getProgress(), false));
        balanceValue.setText(DspUi.hundredthsLabel(balance.getProgress() - 100, true));
        binauralValue.setText(binauralMix.getProgress() + "%");
    }

    @Override
    void setEnabled(boolean master) {
        DspUi.setEnabled(spatialGroup, master);
        DspUi.setEnabled(spatialOff, master);
        DspUi.setEnabled(spatialCrossfeed, master);
        DspUi.setEnabled(spatialBinaural, master);
        boolean crossfeed = master && spatialCrossfeed.isChecked();
        DspUi.setEnabled(crossfeedMix, crossfeed);
        DspUi.setEnabled(crossfeedValue, crossfeed);

        DspUi.setEnabled(width, master);
        DspUi.setEnabled(widthValue, master);
        DspUi.setEnabled(balance, master);
        DspUi.setEnabled(balanceValue, master);

        boolean binaural = master && spatialBinaural.isChecked();
        DspUi.setEnabled(binauralMix, binaural);
        DspUi.setEnabled(binauralValue, binaural);
        DspUi.setEnabled(binauralEngineGroup, binaural);
        DspUi.setEnabled(binauralParametric, binaural);
        DspUi.setEnabled(hrirRadio, binaural);
        DspUi.setEnabled(hrirLoad, binaural);
        DspUi.setEnabled(hrirName, binaural);
        DspUi.setEnabled(headTrackingSwitch, binaural && headTrackingAvailable);
    }

    @Override
    void resetDefaults() {
        binding = true;
        spatialOff.setChecked(true);
        crossfeedMix.setProgress(Math.round(DspController.DEFAULT_CROSSFEED_MIX * 100f));
        width.setProgress(100);
        balance.setProgress(100);
        binauralMix.setProgress(Math.round(DspController.DEFAULT_BINAURAL_MIX * 100f));
        binauralParametric.setChecked(true);
        headTrackingSwitch.setChecked(false);
        binding = false;
    }

    void onHrirPicked(String uri) {
        hrirPath = uri;
        host.loadAudioFileAsync(uri, false);
    }

    void updateHrirLabel() {
        if (hrirPath == null || hrirPath.isEmpty()) {
            hrirName.setText(R.string.dsp_hrir_none);
            return;
        }
        String name = Uri.parse(hrirPath).getLastPathSegment();
        if (name == null) {
            name = hrirPath;
        }
        hrirName.setText(activity.getString(host.dsp().hrirProfile() != null
                ? R.string.dsp_hrir_current : R.string.dsp_hrir_failed, name));
    }
}
