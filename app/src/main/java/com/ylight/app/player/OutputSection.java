package com.ylight.app.player;

import android.net.Uri;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Output-stage options: convolver, resampler, dither, ReplayGain. */
final class OutputSection extends DspSection {

    private Switch ditherSwitch;
    private Switch replayGainSwitch;
    private Switch convolverSwitch;
    private Button convolverLoad;
    private TextView convolverName;
    private Switch resamplerSwitch;

    private String convolverPath;

    OutputSection(DspActivity activity) {
        super(activity, activity);
    }

    @Override
    void bindViews() {
        ditherSwitch = root.findViewById(R.id.dsp_dither);
        replayGainSwitch = root.findViewById(R.id.dsp_replay_gain);
        convolverSwitch = root.findViewById(R.id.dsp_convolver);
        convolverLoad = root.findViewById(R.id.dsp_convolver_load);
        convolverName = root.findViewById(R.id.dsp_convolver_name);
        resamplerSwitch = root.findViewById(R.id.dsp_resampler);
    }

    @Override
    void configureRanges() {
    }

    @Override
    void installListeners() {
        CompoundButton.OnCheckedChangeListener switchListener =
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton button, boolean checked) {
                        if (binding) {
                            return;
                        }
                        if (button == resamplerSwitch && PlaybackService.isPlaying()) {
                            android.widget.Toast.makeText(activity,
                                    R.string.dsp_resampler_restart,
                                    android.widget.Toast.LENGTH_SHORT).show();
                        }
                        host.updateEnabledState();
                        host.publishNow();
                    }
                };
        ditherSwitch.setOnCheckedChangeListener(switchListener);
        replayGainSwitch.setOnCheckedChangeListener(switchListener);
        convolverSwitch.setOnCheckedChangeListener(switchListener);
        resamplerSwitch.setOnCheckedChangeListener(switchListener);

        convolverLoad.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                host.openDocumentPicker(DspActivity.REQUEST_IMPULSE_RESPONSE);
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        ditherSwitch.setChecked(settings.ditherEnabled);
        replayGainSwitch.setChecked(settings.replayGainEnabled);
        convolverSwitch.setChecked(settings.convolverEnabled);
        resamplerSwitch.setChecked(settings.resamplerEnabled);
        convolverPath = settings.convolverPath;
        binding = false;
        updateIrLabel();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.ditherEnabled(ditherSwitch.isChecked())
                .replayGainEnabled(replayGainSwitch.isChecked())
                .replayGainDb(current.replayGainDb)
                .replayGainPeak(current.replayGainPeak)
                .convolverEnabled(convolverSwitch.isChecked())
                .convolverPath(convolverPath)
                .resamplerEnabled(resamplerSwitch.isChecked());
    }

    @Override
    void updateLabels() {
    }

    @Override
    void setEnabled(boolean master) {
        DspUi.setEnabled(ditherSwitch, master);
        DspUi.setEnabled(replayGainSwitch, master);
        DspUi.setEnabled(convolverSwitch, master);
        DspUi.setEnabled(convolverLoad, master);
        DspUi.setEnabled(convolverName, master);
        DspUi.setEnabled(resamplerSwitch, master);
    }

    @Override
    void resetDefaults() {
        binding = true;
        ditherSwitch.setChecked(false);
        replayGainSwitch.setChecked(false);
        convolverSwitch.setChecked(false);
        resamplerSwitch.setChecked(false);
        binding = false;
    }

    void onIrPicked(String uri) {
        convolverPath = uri;
        host.loadAudioFileAsync(uri, true);
    }

    void updateIrLabel() {
        if (convolverPath == null || convolverPath.isEmpty()) {
            convolverName.setText(R.string.dsp_convolver_none);
            return;
        }
        String name = Uri.parse(convolverPath).getLastPathSegment();
        if (name == null) {
            name = convolverPath;
        }
        convolverName.setText(activity.getString(R.string.dsp_convolver_current, name));
    }
}
