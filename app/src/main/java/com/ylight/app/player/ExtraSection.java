package com.ylight.app.player;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Advanced / output-stage options: convolver, resampler, dither. */
final class ExtraSection extends DspSection {

    private Switch convolverSwitch;
    private View convolverBody;
    private Button convolverLoad;
    private Button convolverClear;
    private TextView convolverStatus;
    private Switch resamplerSwitch;
    private TextView resamplerNote;
    private Switch ditherSwitch;

    private String convolverPath;

    ExtraSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_extra, detailMode, parent);
    }

    @Override
    void bindViews() {
        convolverSwitch = root.findViewById(R.id.dsp_convolver);
        convolverBody = root.findViewById(R.id.dsp_convolver_body);
        convolverLoad = root.findViewById(R.id.dsp_convolver_load);
        convolverClear = root.findViewById(R.id.dsp_convolver_clear);
        convolverStatus = root.findViewById(R.id.dsp_convolver_status);
        resamplerSwitch = root.findViewById(R.id.dsp_resampler);
        resamplerNote = root.findViewById(R.id.dsp_resampler_note);
        ditherSwitch = root.findViewById(R.id.dsp_dither);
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
                        updateVisibility();
                        updateConvolverStatus();
                        updateResamplerNote();
                        host.publishNow();
                    }
                };
        convolverSwitch.setOnCheckedChangeListener(switchListener);
        resamplerSwitch.setOnCheckedChangeListener(switchListener);
        ditherSwitch.setOnCheckedChangeListener(switchListener);

        convolverLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.openDocumentPicker(DspActivity.REQUEST_IMPULSE_RESPONSE);
            }
        });
        convolverClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convolverPath = null;
                host.dsp().loadImpulseResponse(null);
                updateConvolverStatus();
                host.publishNow();
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        convolverSwitch.setChecked(settings.convolverEnabled);
        resamplerSwitch.setChecked(settings.resamplerEnabled);
        ditherSwitch.setChecked(settings.ditherEnabled);
        convolverPath = settings.convolverPath;
        binding = false;
        updateVisibility();
        updateConvolverStatus();
        updateResamplerNote();
        refreshSummary();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.ditherEnabled(ditherSwitch.isChecked())
                .convolverEnabled(convolverSwitch.isChecked())
                .convolverPath(convolverPath)
                .resamplerEnabled(resamplerSwitch.isChecked());
    }

    @Override
    CharSequence summary() {
        StringBuilder sb = new StringBuilder();
        if (convolverSwitch.isChecked()) {
            sb.append(activity.getString(R.string.dsp_convolver));
        }
        if (resamplerSwitch.isChecked()) {
            appendPart(sb, activity.getString(R.string.dsp_resampler));
        }
        if (ditherSwitch.isChecked()) {
            appendPart(sb, activity.getString(R.string.dsp_dither));
        }
        return sb.length() == 0
                ? activity.getString(R.string.dsp_summary_extra_none)
                : sb.toString();
    }

    private static void appendPart(StringBuilder sb, String part) {
        if (sb.length() > 0) {
            sb.append(" · ");
        }
        sb.append(part);
    }

    private void updateVisibility() {
        convolverBody.setVisibility(convolverSwitch.isChecked()
                ? View.VISIBLE : View.GONE);
    }

    private void updateResamplerNote() {
        resamplerNote.setText(R.string.dsp_resampler_restart);
        DspUi.applyNote(resamplerNote, resamplerSwitch.isChecked()
                ? DspUi.NOTE_INFO : DspUi.NOTE_PLAIN);
    }

    void onIrPicked(String uri) {
        convolverPath = uri;
        host.loadAudioFileAsync(uri, true);
    }

    void updateConvolverStatus() {
        if (convolverPath == null || convolverPath.isEmpty()) {
            convolverClear.setVisibility(View.GONE);
            convolverStatus.setText(R.string.dsp_convolver_not_loaded);
            DspUi.applyNote(convolverStatus, DspUi.NOTE_WARN);
            return;
        }
        String name = DspUi.displayName(convolverPath);
        convolverClear.setVisibility(View.VISIBLE);
        if (host.dsp().impulseResponse() != null) {
            convolverStatus.setText(activity.getString(R.string.dsp_convolver_current, name));
            DspUi.applyNote(convolverStatus, DspUi.NOTE_OK);
        } else {
            convolverStatus.setText(activity.getString(R.string.dsp_convolver_failed, name));
            DspUi.applyNote(convolverStatus, DspUi.NOTE_WARN);
        }
    }
}
