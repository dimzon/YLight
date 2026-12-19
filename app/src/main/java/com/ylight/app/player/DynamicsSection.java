package com.ylight.app.player;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Compressor and safety limiter controls. */
final class DynamicsSection extends DspSection {

    private Switch compressorSwitch;
    private View compressorBody;
    private SeekBar compThreshold;
    private TextView compThresholdValue;
    private SeekBar compRatio;
    private TextView compRatioValue;
    private SeekBar compMakeup;
    private TextView compMakeupValue;

    private Switch limiterSwitch;
    private View limiterBody;
    private SeekBar ceiling;
    private TextView ceilingValue;
    private SeekBar release;
    private TextView releaseValue;
    private SeekBar lookahead;
    private TextView lookaheadValue;

    DynamicsSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_dynamics, detailMode, parent);
    }

    @Override
    void bindViews() {
        compressorSwitch = root.findViewById(R.id.dsp_compressor);
        compressorBody = root.findViewById(R.id.dsp_compressor_body);
        compThreshold = root.findViewById(R.id.dsp_comp_threshold);
        compThresholdValue = root.findViewById(R.id.dsp_comp_threshold_value);
        compRatio = root.findViewById(R.id.dsp_comp_ratio);
        compRatioValue = root.findViewById(R.id.dsp_comp_ratio_value);
        compMakeup = root.findViewById(R.id.dsp_comp_makeup);
        compMakeupValue = root.findViewById(R.id.dsp_comp_makeup_value);

        limiterSwitch = root.findViewById(R.id.dsp_limiter);
        limiterBody = root.findViewById(R.id.dsp_limiter_body);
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
                        updateVisibility();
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
        updateVisibility();
        updateLabels();
        refreshSummary();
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
    CharSequence summary() {
        String comp = activity.getString(compressorSwitch.isChecked()
                ? R.string.dsp_toggle_on : R.string.dsp_toggle_off);
        String lim = activity.getString(limiterSwitch.isChecked()
                ? R.string.dsp_toggle_on : R.string.dsp_toggle_off);
        return activity.getString(R.string.dsp_summary_dynamics, comp, lim);
    }

    private void updateVisibility() {
        compressorBody.setVisibility(compressorSwitch.isChecked() ? View.VISIBLE : View.GONE);
        limiterBody.setVisibility(limiterSwitch.isChecked() ? View.VISIBLE : View.GONE);
    }

    private void updateLabels() {
        ceilingValue.setText(DspUi.ceilingDb(activity, -ceiling.getProgress() / 10f));
        releaseValue.setText(DspUi.msLabel(activity,
                DspUi.RELEASE_MIN_MS + release.getProgress(), 0));
        lookaheadValue.setText(DspUi.msLabel(activity,
                lookahead.getProgress() / 2f, 1));
        compThresholdValue.setText(DspUi.thresholdDb(activity,
                compThreshold.getProgress() - 60f));
        compRatioValue.setText(DspUi.ratioLabel(activity,
                1f + compRatio.getProgress() / 10f));
        compMakeupValue.setText(DspUi.signedDb(activity,
                (compMakeup.getProgress() - 120) / 10f));
    }
}
