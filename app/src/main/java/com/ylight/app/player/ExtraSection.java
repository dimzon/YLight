package com.ylight.app.player;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.Reverb;

import java.util.Locale;

/** Advanced / output-stage options: convolver and reverb. */
final class ExtraSection extends DspSection {

    private Switch convolverSwitch;
    private View convolverBody;
    private Button convolverLoad;
    private Button convolverClear;
    private TextView convolverStatus;

    private Switch reverbSwitch;
    private View reverbBody;
    private SeekBar reverbAmount;
    private TextView reverbAmountValue;
    private Button reverbRoom;
    private int reverbRoomIndex = Reverb.ROOM;

    private Switch vinylSwitch;
    private View vinylBody;
    private SeekBar vinylAmount;
    private TextView vinylAmountValue;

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
        reverbSwitch = root.findViewById(R.id.dsp_reverb);
        reverbBody = root.findViewById(R.id.dsp_reverb_body);
        reverbAmount = root.findViewById(R.id.dsp_reverb_amount);
        reverbAmountValue = root.findViewById(R.id.dsp_reverb_amount_value);
        reverbRoom = root.findViewById(R.id.dsp_reverb_room);
        vinylSwitch = root.findViewById(R.id.dsp_vinyl);
        vinylBody = root.findViewById(R.id.dsp_vinyl_body);
        vinylAmount = root.findViewById(R.id.dsp_vinyl_amount);
        vinylAmountValue = root.findViewById(R.id.dsp_vinyl_amount_value);
    }

    @Override
    void configureRanges() {
        reverbAmount.setMax(Reverb.AMOUNT_MAX);
        vinylAmount.setMax(com.ylight.app.dsp.Vinyl.AMOUNT_MAX);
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
                        host.publishNow();
                    }
                };
        convolverSwitch.setOnCheckedChangeListener(switchListener);
        reverbSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                if (binding) {
                    return;
                }
                updateVisibility();
                host.publishNow();
            }
        });
        reverbAmount.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateReverbLabels();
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
        reverbRoom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reverbRoomIndex = (reverbRoomIndex + 1) % 3;
                updateReverbLabels();
                host.publishNow();
            }
        });
        vinylSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                if (binding) {
                    return;
                }
                updateVisibility();
                host.publishNow();
            }
        });
        vinylAmount.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateVinylLabels();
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
        convolverPath = settings.convolverPath;
        reverbSwitch.setChecked(settings.reverbEnabled);
        reverbAmount.setProgress(Reverb.clampAmount(settings.reverbAmount));
        reverbRoomIndex = Reverb.clampRoom(settings.reverbRoom);
        vinylSwitch.setChecked(settings.vinylEnabled);
        vinylAmount.setProgress(com.ylight.app.dsp.Vinyl.clampAmount(settings.vinylAmount));
        binding = false;
        updateVisibility();
        updateReverbLabels();
        updateVinylLabels();
        updateConvolverStatus();
        refreshSummary();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.convolverEnabled(convolverSwitch.isChecked())
                .convolverPath(convolverPath)
                .reverbEnabled(reverbSwitch.isChecked())
                .reverbAmount(reverbAmount.getProgress())
                .reverbRoom(reverbRoomIndex)
                .vinylEnabled(vinylSwitch.isChecked())
                .vinylAmount(vinylAmount.getProgress());
    }

    @Override
    CharSequence summary() {
        StringBuilder sb = new StringBuilder();
        if (convolverSwitch.isChecked()) {
            sb.append(activity.getString(R.string.dsp_convolver));
        }
        if (reverbSwitch.isChecked()) {
            if (sb.length() > 0) {
                sb.append(" · ");
            }
            sb.append(activity.getString(R.string.dsp_reverb))
                    .append(' ')
                    .append(String.format(Locale.US, "%d%%",
                            reverbAmount.getProgress()));
        }
        if (vinylSwitch.isChecked()) {
            if (sb.length() > 0) {
                sb.append(" · ");
            }
            sb.append(activity.getString(R.string.dsp_vinyl))
                    .append(' ')
                    .append(String.format(Locale.US, "%d%%",
                            vinylAmount.getProgress()));
        }
        return sb.length() == 0
                ? activity.getString(R.string.dsp_summary_extra_none)
                : sb.toString();
    }

    private void updateVisibility() {
        convolverBody.setVisibility(convolverSwitch.isChecked()
                ? View.VISIBLE : View.GONE);
        reverbBody.setVisibility(reverbSwitch.isChecked()
                ? View.VISIBLE : View.GONE);
        vinylBody.setVisibility(vinylSwitch.isChecked()
                ? View.VISIBLE : View.GONE);
    }

    private void updateVinylLabels() {
        vinylAmountValue.setText(String.format(Locale.US, "%d%%",
                vinylAmount.getProgress()));
    }

    private void updateReverbLabels() {
        reverbAmountValue.setText(String.format(Locale.US, "%d%%",
                reverbAmount.getProgress()));
        int roomRes = reverbRoomIndex == Reverb.HALL
                ? R.string.dsp_reverb_room_hall
                : reverbRoomIndex == Reverb.BIG_HALL
                ? R.string.dsp_reverb_room_big
                : R.string.dsp_reverb_room_small;
        reverbRoom.setText(activity.getString(R.string.dsp_reverb_room_label,
                activity.getString(roomRes)));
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
