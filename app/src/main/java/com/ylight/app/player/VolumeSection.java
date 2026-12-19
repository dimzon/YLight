package com.ylight.app.player;

import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

import java.util.Locale;

/** Gain stage: preamp, automatic headroom and ReplayGain. */
final class VolumeSection extends DspSection {

    private SeekBar preamp;
    private TextView preampValue;
    private TextView preampWarning;
    private Switch autoHeadroomSwitch;
    private TextView autoHeadroomHint;
    private Switch replayGainSwitch;
    private TextView replayGainInfo;

    VolumeSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_volume, detailMode, parent);
    }

    @Override
    void bindViews() {
        preamp = root.findViewById(R.id.dsp_preamp);
        preampValue = root.findViewById(R.id.dsp_preamp_value);
        preampWarning = root.findViewById(R.id.dsp_preamp_warning);
        autoHeadroomSwitch = root.findViewById(R.id.dsp_auto_headroom);
        autoHeadroomHint = root.findViewById(R.id.dsp_auto_headroom_hint);
        replayGainSwitch = root.findViewById(R.id.dsp_replay_gain);
        replayGainInfo = root.findViewById(R.id.dsp_replay_gain_info);
    }

    @Override
    void configureRanges() {
        preamp.setMax(DspUi.DB_TENTHS_MAX);
    }

    @Override
    void installListeners() {
        preamp.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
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
        });
        CompoundButton.OnCheckedChangeListener switchListener =
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (binding) {
                            return;
                        }
                        host.publishNow();
                    }
                };
        autoHeadroomSwitch.setOnCheckedChangeListener(switchListener);
        replayGainSwitch.setOnCheckedChangeListener(switchListener);
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        preamp.setProgress(DspUi.dbToProgress(settings.preampDb));
        autoHeadroomSwitch.setChecked(settings.autoHeadroom);
        replayGainSwitch.setChecked(settings.replayGainEnabled);
        binding = false;
        updateLabels();
        refreshDerivedState();
        refreshSummary();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.preampDb(DspUi.progressToDb(preamp.getProgress()))
                .autoHeadroom(autoHeadroomSwitch.isChecked())
                .replayGainEnabled(replayGainSwitch.isChecked())
                .replayGainDb(current.replayGainDb)
                .replayGainPeak(current.replayGainPeak);
    }

    @Override
    CharSequence summary() {
        String rgState = activity.getString(replayGainSwitch.isChecked()
                ? R.string.dsp_toggle_on : R.string.dsp_toggle_off);
        return activity.getString(R.string.dsp_summary_volume,
                DspUi.signedDb(activity, DspUi.progressToDb(preamp.getProgress())),
                rgState);
    }

    @Override
    void refreshDerivedState() {
        DspSettings settings = host.dsp().settings();
        boolean eqOn = host.dsp().eqMode() != DspController.EQ_OFF;
        autoHeadroomSwitch.setEnabled(eqOn);
        autoHeadroomHint.setText(eqOn
                ? R.string.dsp_auto_headroom_hint : R.string.dsp_auto_headroom_unavailable);
        autoHeadroomHint.setAlpha(eqOn ? 1f : 0.65f);

        float preampDb = DspUi.progressToDb(preamp.getProgress());
        if (preampDb > 0.05f && !settings.limiterEnabled) {
            preampWarning.setVisibility(android.view.View.VISIBLE);
            preampWarning.setText(R.string.dsp_preamp_clip_warning);
            DspUi.applyNote(preampWarning, DspUi.NOTE_WARN);
        } else {
            preampWarning.setVisibility(android.view.View.GONE);
        }

        if (replayGainSwitch.isChecked()) {
            replayGainInfo.setVisibility(android.view.View.VISIBLE);
            replayGainInfo.setText(activity.getString(R.string.dsp_replay_gain_current,
                    DspUi.signedDb(activity, settings.replayGainDb),
                    String.format(Locale.US, "%.2f", settings.replayGainPeak)));
            DspUi.applyNote(replayGainInfo, DspUi.NOTE_INFO);
        } else {
            replayGainInfo.setVisibility(android.view.View.GONE);
        }
    }

    private void updateLabels() {
        preampValue.setText(DspUi.signedDb(activity,
                DspUi.progressToDb(preamp.getProgress())));
    }
}
