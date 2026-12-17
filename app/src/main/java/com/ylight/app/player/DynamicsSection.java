package com.ylight.app.player;

import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Compressor and safety limiter controls. */
final class DynamicsSection extends DspSection {

    private Switch compressorSwitch;
    private SeekBar compThreshold;
    private TextView compThresholdValue;
    private SeekBar compRatio;
    private TextView compRatioValue;
    private SeekBar compMakeup;
    private TextView compMakeupValue;
    private Switch limiterSwitch;
    private SeekBar ceiling;
    private TextView ceilingValue;
    private SeekBar release;
    private TextView releaseValue;
    private SeekBar lookahead;
    private TextView lookaheadValue;

    DynamicsSection(DspActivity activity) {
        super(activity, activity);
    }

    @Override
    void bindViews() {
        compressorSwitch = root.findViewById(R.id.dsp_compressor);
        compThreshold = root.findViewById(R.id.dsp_comp_threshold);
        compThresholdValue = root.findViewById(R.id.dsp_comp_threshold_value);
        compRatio = root.findViewById(R.id.dsp_comp_ratio);
        compRatioValue = root.findViewById(R.id.dsp_comp_ratio_value);
        compMakeup = root.findViewById(R.id.dsp_comp_makeup);
        compMakeupValue = root.findViewById(R.id.dsp_comp_makeup_value);
        limiterSwitch = root.findViewById(R.id.dsp_limiter);
        ceiling = root.findViewById(R.id.dsp_ceiling);
        ceilingValue = root.findViewById(R.id.dsp_ceiling_value);
        release = root.findViewById(R.id.dsp_release);
        releaseValue = root.findViewById(R.id.dsp_release_value);
        lookahead = root.findViewById(R.id.dsp_lookahead);
        lookaheadValue = root.findViewById(R.id.dsp_lookahead_value);
    }

    @Override
    void configureRanges() {
        ceiling.setMax(DspUi.CEILING_MAX);
        release.setMax(DspUi.RELEASE_MAX);
        lookahead.setMax(DspUi.LOOKAHEAD_MAX);
        compThreshold.setMax(DspUi.COMP_THRESHOLD_MAX);
        compRatio.setMax(DspUi.COMP_RATIO_MAX);
        compMakeup.setMax(DspUi.COMP_MAKEUP_MAX);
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
        ceiling.setOnSeekBarChangeListener(seekListener);
        release.setOnSeekBarChangeListener(seekListener);
        lookahead.setOnSeekBarChangeListener(seekListener);
        compThreshold.setOnSeekBarChangeListener(seekListener);
        compRatio.setOnSeekBarChangeListener(seekListener);
        compMakeup.setOnSeekBarChangeListener(seekListener);

        CompoundButton.OnCheckedChangeListener switchListener =
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (binding) {
                            return;
                        }
                        host.updateEnabledState();
                        host.publishNow();
                    }
                };
        compressorSwitch.setOnCheckedChangeListener(switchListener);
        limiterSwitch.setOnCheckedChangeListener(switchListener);
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        limiterSwitch.setChecked(settings.limiterEnabled);
        ceiling.setProgress(Math.round(-settings.limiterCeilingDb * 10f));
        release.setProgress(Math.round(settings.limiterReleaseMs) - DspUi.RELEASE_MIN_MS);
        lookahead.setProgress(Math.round(settings.limiterLookaheadMs * 2f));
        compressorSwitch.setChecked(settings.compressorEnabled);
        compThreshold.setProgress(Math.round(settings.compressorThresholdDb) + 60);
        compRatio.setProgress(Math.round((settings.compressorRatio - 1f) * 10f));
        compMakeup.setProgress(Math.round(settings.compressorMakeupDb * 10f) + 120);
        binding = false;
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.limiterEnabled(limiterSwitch.isChecked())
                .limiterCeilingDb(-ceiling.getProgress() / 10f)
                .limiterReleaseMs(DspUi.RELEASE_MIN_MS + release.getProgress())
                .limiterLookaheadMs(lookahead.getProgress() / 2f)
                .compressorEnabled(compressorSwitch.isChecked())
                .compressorThresholdDb(compThreshold.getProgress() - 60f)
                .compressorRatio(1f + compRatio.getProgress() / 10f)
                .compressorAttackMs(current.compressorAttackMs)
                .compressorReleaseMs(current.compressorReleaseMs)
                .compressorMakeupDb((compMakeup.getProgress() - 120) / 10f);
    }

    @Override
    void updateLabels() {
        ceilingValue.setText(DspUi.dbLabel(-ceiling.getProgress() / 10f));
        releaseValue.setText((DspUi.RELEASE_MIN_MS + release.getProgress()) + " ms");
        lookaheadValue.setText((lookahead.getProgress() / 2)
                + (lookahead.getProgress() % 2 == 0 ? ".0 ms" : ".5 ms"));
        compThresholdValue.setText((compThreshold.getProgress() - 60) + " dB");
        compRatioValue.setText((1 + compRatio.getProgress() / 10)
                + "." + (compRatio.getProgress() % 10) + ":1");
        compMakeupValue.setText(DspUi.dbLabel((compMakeup.getProgress() - 120) / 10f));
    }

    @Override
    void setEnabled(boolean master) {
        DspUi.setEnabled(limiterSwitch, master);
        boolean limiter = master && limiterSwitch.isChecked();
        DspUi.setEnabled(ceiling, limiter);
        DspUi.setEnabled(ceilingValue, limiter);
        DspUi.setEnabled(release, limiter);
        DspUi.setEnabled(releaseValue, limiter);
        DspUi.setEnabled(lookahead, limiter);
        DspUi.setEnabled(lookaheadValue, limiter);

        DspUi.setEnabled(compressorSwitch, master);
        boolean compressor = master && compressorSwitch.isChecked();
        DspUi.setEnabled(compThreshold, compressor);
        DspUi.setEnabled(compThresholdValue, compressor);
        DspUi.setEnabled(compRatio, compressor);
        DspUi.setEnabled(compRatioValue, compressor);
        DspUi.setEnabled(compMakeup, compressor);
        DspUi.setEnabled(compMakeupValue, compressor);
    }

    @Override
    void resetDefaults() {
        binding = true;
        limiterSwitch.setChecked(false);
        ceiling.setProgress(Math.round(-DspController.DEFAULT_CEILING_DB * 10f));
        release.setProgress(Math.round(DspController.DEFAULT_RELEASE_MS)
                - DspUi.RELEASE_MIN_MS);
        lookahead.setProgress(Math.round(DspController.DEFAULT_LOOKAHEAD_MS * 2f));
        compressorSwitch.setChecked(false);
        compThreshold.setProgress(Math.round(DspController.DEFAULT_COMP_THRESHOLD_DB) + 60);
        compRatio.setProgress(Math.round((DspController.DEFAULT_COMP_RATIO - 1f) * 10f));
        compMakeup.setProgress(120);
        binding = false;
    }
}
