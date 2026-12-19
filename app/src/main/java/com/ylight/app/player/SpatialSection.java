package com.ylight.app.player;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.dsp.DspSettings;

/** Spatial processing (crossfeed / binaural), stereo tools, HRIR, head tracking. */
final class SpatialSection extends DspSection {

    private static final int MODE_OFF = 0;
    private static final int MODE_CROSSFEED = 1;
    private static final int MODE_BINAURAL = 2;

    private DspSegmented spatialModeSeg;
    private DspSegmented engineSeg;
    private View crossfeedGroup;
    private View binauralGroup;
    private View hrirGroup;
    private SeekBar crossfeedMix;
    private TextView crossfeedValue;
    private SeekBar width;
    private TextView widthValue;
    private SeekBar balance;
    private TextView balanceValue;
    private SeekBar binauralMix;
    private TextView binauralValue;
    private Button hrirLoad;
    private Button hrirClear;
    private TextView hrirStatus;
    private Switch headTrackingSwitch;
    private TextView headTrackingHint;

    private final boolean headTrackingAvailable;
    private int mode = MODE_OFF;
    private boolean engineHrir;
    private String hrirPath;

    SpatialSection(DspActivity activity, int layoutRes, boolean detailMode, ViewGroup parent) {
        super(activity, activity, layoutRes, R.string.dsp_spatial_section, detailMode, parent);
        headTrackingAvailable = new HeadTracker(activity).available();
    }

    @Override
    void bindViews() {
        crossfeedGroup = root.findViewById(R.id.dsp_crossfeed_group);
        binauralGroup = root.findViewById(R.id.dsp_binaural_group);
        hrirGroup = root.findViewById(R.id.dsp_hrir_group);
        crossfeedMix = root.findViewById(R.id.dsp_crossfeed_mix);
        crossfeedValue = root.findViewById(R.id.dsp_crossfeed_value);
        width = root.findViewById(R.id.dsp_width);
        widthValue = root.findViewById(R.id.dsp_width_value);
        balance = root.findViewById(R.id.dsp_balance);
        balanceValue = root.findViewById(R.id.dsp_balance_value);
        binauralMix = root.findViewById(R.id.dsp_binaural_mix);
        binauralValue = root.findViewById(R.id.dsp_binaural_value);
        hrirLoad = root.findViewById(R.id.dsp_hrir_load);
        hrirClear = root.findViewById(R.id.dsp_hrir_clear);
        hrirStatus = root.findViewById(R.id.dsp_hrir_status);
        headTrackingSwitch = root.findViewById(R.id.dsp_head_tracking);
        headTrackingHint = root.findViewById(R.id.dsp_head_tracking_hint);

        spatialModeSeg = new DspSegmented(activity);
        spatialModeSeg.setItems(new String[]{
                activity.getString(R.string.dsp_off),
                activity.getString(R.string.dsp_crossfeed),
                activity.getString(R.string.dsp_binaural)
        });
        FrameLayout spatialHolder = root.findViewById(R.id.dsp_spatial_mode_container);
        spatialHolder.addView(spatialModeSeg);

        engineSeg = new DspSegmented(activity);
        engineSeg.setItems(new String[]{
                activity.getString(R.string.dsp_binaural_parametric_model),
                activity.getString(R.string.dsp_binaural_hrir_profile)
        });
        FrameLayout engineHolder = root.findViewById(R.id.dsp_binaural_engine_container);
        engineHolder.addView(engineSeg);

        if (!headTrackingAvailable) {
            headTrackingHint.setText(R.string.dsp_head_tracking_no_sensor);
            headTrackingSwitch.setEnabled(false);
            headTrackingSwitch.setAlpha(0.45f);
        }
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

        spatialModeSeg.setOnChangeListener(new DspSegmented.OnChangeListener() {
            @Override
            public void onChanged(int index) {
                if (binding) {
                    return;
                }
                mode = index;
                updateVisibility();
                refreshSummary();
                host.publishNow();
            }
        });
        engineSeg.setOnChangeListener(new DspSegmented.OnChangeListener() {
            @Override
            public void onChanged(int index) {
                if (binding) {
                    return;
                }
                engineHrir = index == 1;
                updateVisibility();
                updateHrirStatus();
                refreshSummary();
                host.publishNow();
            }
        });

        hrirLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                host.openDocumentPicker(DspActivity.REQUEST_HRIR_PROFILE);
            }
        });
        hrirClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hrirPath = null;
                host.dsp().loadHrirProfile(null);
                updateHrirStatus();
                host.publishNow();
            }
        });
        headTrackingSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                if (!binding) {
                    host.publishNow();
                }
            }
        });
    }

    @Override
    void load(DspSettings settings) {
        binding = true;
        if (settings.crossfeedEnabled) {
            mode = MODE_CROSSFEED;
        } else if (settings.binauralEnabled) {
            mode = MODE_BINAURAL;
        } else {
            mode = MODE_OFF;
        }
        spatialModeSeg.setSelectedIndex(mode);
        crossfeedMix.setProgress(Math.round(settings.crossfeedMix * 100f));
        width.setProgress(Math.round(settings.stereoWidth * 100f));
        balance.setProgress(Math.round(settings.balance * 100f) + 100);
        binauralMix.setProgress(Math.round(settings.binauralMix * 100f));
        engineHrir = settings.binauralHrirEnabled;
        engineSeg.setSelectedIndex(engineHrir ? 1 : 0);
        headTrackingSwitch.setChecked(headTrackingAvailable && settings.headTrackingEnabled);
        hrirPath = settings.hrirPath;
        binding = false;
        updateLabels();
        updateVisibility();
        updateHrirStatus();
        refreshSummary();
    }

    @Override
    void writeTo(DspSettings.Builder builder, DspSettings current) {
        builder.crossfeedEnabled(mode == MODE_CROSSFEED)
                .crossfeedMix(crossfeedMix.getProgress() / 100f)
                .crossfeedCutoffHz(current.crossfeedCutoffHz)
                .stereoWidth(width.getProgress() / 100f)
                .balance((balance.getProgress() - 100) / 100f)
                .binauralEnabled(mode == MODE_BINAURAL)
                .binauralMix(binauralMix.getProgress() / 100f)
                .binauralAzimuthDeg(current.binauralAzimuthDeg)
                .binauralHrirEnabled(engineHrir)
                .hrirPath(hrirPath)
                .headTrackingEnabled(headTrackingSwitch.isChecked()
                        && headTrackingAvailable);
    }

    @Override
    CharSequence summary() {
        float widthValue = width.getProgress() / 100f;
        float balanceValue = (balance.getProgress() - 100) / 100f;
        String widthPart = activity.getString(R.string.dsp_summary_width,
                DspUi.widthNumber(widthValue));
        String balancePart = activity.getString(R.string.dsp_summary_balance,
                DspUi.balanceLabel(balanceValue));
        String spatialPart;
        if (mode == MODE_CROSSFEED) {
            spatialPart = activity.getString(R.string.dsp_summary_crossfeed,
                    crossfeedMix.getProgress());
        } else if (mode == MODE_BINAURAL) {
            spatialPart = activity.getString(R.string.dsp_summary_binaural,
                    binauralMix.getProgress());
        } else {
            spatialPart = activity.getString(R.string.dsp_summary_spatial_off);
        }
        return widthPart + " · " + balancePart + " · " + spatialPart;
    }

    private void updateVisibility() {
        crossfeedGroup.setVisibility(mode == MODE_CROSSFEED ? View.VISIBLE : View.GONE);
        binauralGroup.setVisibility(mode == MODE_BINAURAL ? View.VISIBLE : View.GONE);
        hrirGroup.setVisibility(engineHrir ? View.VISIBLE : View.GONE);
    }

    private void updateLabels() {
        crossfeedValue.setText(DspUi.percentLabel(crossfeedMix.getProgress()));
        widthValue.setText(DspUi.widthLabel(activity, width.getProgress() / 100f));
        balanceValue.setText(DspUi.balanceLabel((balance.getProgress() - 100) / 100f));
        binauralValue.setText(DspUi.percentLabel(binauralMix.getProgress()));
    }

    void onHrirPicked(String uri) {
        hrirPath = uri;
        host.loadAudioFileAsync(uri, false);
    }

    void updateHrirStatus() {
        if (hrirPath == null || hrirPath.isEmpty()) {
            hrirClear.setVisibility(View.GONE);
            hrirStatus.setText(R.string.dsp_hrir_not_loaded);
            DspUi.applyNote(hrirStatus, DspUi.NOTE_WARN);
            return;
        }
        String name = DspUi.displayName(hrirPath);
        hrirClear.setVisibility(View.VISIBLE);
        if (host.dsp().hrirProfile() != null) {
            hrirStatus.setText(activity.getString(R.string.dsp_hrir_current, name));
            DspUi.applyNote(hrirStatus, DspUi.NOTE_OK);
        } else {
            hrirStatus.setText(activity.getString(R.string.dsp_hrir_failed_fallback, name));
            DspUi.applyNote(hrirStatus, DspUi.NOTE_WARN);
        }
    }
}
