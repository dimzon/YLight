package com.ylight.app.player;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.GraphicEq;

/**
 * DSP settings page.
 *
 * <p>Two layouts: a scrolling list in portrait and a control console in
 * landscape. Both expose the same ids, so the activity binds once.
 */
public final class DspActivity extends Activity {

    private static final int BANDS = 10;
    private static final int GAIN_MAX = 240;          // -12..+12 dB, 0.1 dB steps
    private static final int PREAMP_MAX = 240;        // -12..+12 dB
    private static final int CEILING_MAX = 60;        // 0..-6 dB
    private static final int RELEASE_MAX = 480;       // 20..500 ms
    private static final int LOOKAHEAD_MAX = 10;      // 0..5 ms, 0.5 ms steps
    private static final int RELEASE_MIN_MS = 20;
    private static final int PERCENT_MAX = 100;
    private static final int WIDTH_MAX = 200;         // 0..2x
    private static final int BALANCE_MAX = 200;       // -1..+1
    private static final int COMP_THRESHOLD_MAX = 60; // -60..0 dB
    private static final int COMP_RATIO_MAX = 190;    // 1..20
    private static final int COMP_MAKEUP_MAX = 240;   // -12..+12 dB
    private static final int REQUEST_IMPULSE_RESPONSE = 1001;
    private static final int REQUEST_HRIR_PROFILE = 1002;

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
    private SeekBar ceiling;
    private SeekBar release;
    private SeekBar lookahead;
    private TextView preampValue;
    private TextView ceilingValue;
    private TextView releaseValue;
    private TextView lookaheadValue;
    private Switch directSwitch;
    private Switch autoHeadroomSwitch;
    private Switch limiterSwitch;
    private Button presetButton;
    private Button resetButton;
    private TextView stateSummary;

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
    private SeekBar binauralMix;
    private TextView binauralValue;
    private Switch compressorSwitch;
    private SeekBar compThreshold;
    private TextView compThresholdValue;
    private SeekBar compRatio;
    private TextView compRatioValue;
    private SeekBar compMakeup;
    private TextView compMakeupValue;
    private Switch ditherSwitch;
    private Switch replayGainSwitch;
    private RadioGroup eqModeGroup;
    private RadioButton eqOff;
    private RadioButton eqGraphic;
    private RadioButton eqParametric;
    private Button parametricEdit;
    private Switch convolverSwitch;
    private Button convolverLoad;
    private TextView convolverName;
    private Switch resamplerSwitch;
    private RadioButton hrirRadio;
    private Button hrirLoad;
    private TextView hrirName;
    private Switch headTrackingSwitch;

    private String convolverPath;
    private String hrirPath;
    private boolean headTrackingAvailable;
    private boolean binding;

    // Slider drags fire dozens of times per second; publishing every tick
    // rebuilds settings, prefs and FFT-adjacent state for no audible benefit.
    private static final long PUBLISH_INTERVAL_MS = 100;
    private final android.os.Handler publishHandler =
            new android.os.Handler(android.os.Looper.getMainLooper());
    // IR/HRIR loading touches the disk; keep it off the main thread.
    private final java.util.concurrent.ExecutorService ioExecutor =
            java.util.concurrent.Executors.newSingleThreadExecutor();
    private long lastPublishMs;
    private final Runnable deferredPublish = new Runnable() {
        @Override
        public void run() {
            if (!binding) {
                lastPublishMs = android.os.SystemClock.uptimeMillis();
                publish();
            }
        }
    };

    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setStatusBarColor(Themes.statusBarColor(this));
        com.ylight.app.AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_dsp);

        headTrackingAvailable = new HeadTracker(this).available();
        bindViews();
        configureRanges();
        installListeners();
        loadFromStore();
        restoreAudioFilesAsync();
        if (!headTrackingAvailable) {
            headTrackingSwitch.setText(R.string.dsp_head_tracking_no_sensor);
        }
    }

    private void bindViews() {
        for (int i = 0; i < BANDS; i++) {
            bands[i] = findViewById(BAND_IDS[i]);
            bandValues[i] = findViewById(BAND_VALUE_IDS[i]);
        }
        preamp = findViewById(R.id.dsp_preamp);
        ceiling = findViewById(R.id.dsp_ceiling);
        release = findViewById(R.id.dsp_release);
        lookahead = findViewById(R.id.dsp_lookahead);
        preampValue = findViewById(R.id.dsp_preamp_value);
        ceilingValue = findViewById(R.id.dsp_ceiling_value);
        releaseValue = findViewById(R.id.dsp_release_value);
        lookaheadValue = findViewById(R.id.dsp_lookahead_value);
        directSwitch = findViewById(R.id.dsp_direct);
        autoHeadroomSwitch = findViewById(R.id.dsp_auto_headroom);
        limiterSwitch = findViewById(R.id.dsp_limiter);
        presetButton = findViewById(R.id.dsp_preset);
        resetButton = findViewById(R.id.dsp_reset);
        stateSummary = findViewById(R.id.dsp_state);

        spatialGroup = findViewById(R.id.dsp_spatial_group);
        spatialOff = findViewById(R.id.dsp_spatial_off);
        spatialCrossfeed = findViewById(R.id.dsp_spatial_crossfeed);
        spatialBinaural = findViewById(R.id.dsp_spatial_binaural);
        crossfeedMix = findViewById(R.id.dsp_crossfeed_mix);
        crossfeedValue = findViewById(R.id.dsp_crossfeed_value);
        width = findViewById(R.id.dsp_width);
        widthValue = findViewById(R.id.dsp_width_value);
        balance = findViewById(R.id.dsp_balance);
        balanceValue = findViewById(R.id.dsp_balance_value);
        binauralEngineGroup = findViewById(R.id.dsp_binaural_engine_group);
        binauralParametric = findViewById(R.id.dsp_binaural_parametric);
        binauralMix = findViewById(R.id.dsp_binaural_mix);
        binauralValue = findViewById(R.id.dsp_binaural_value);
        compressorSwitch = findViewById(R.id.dsp_compressor);
        compThreshold = findViewById(R.id.dsp_comp_threshold);
        compThresholdValue = findViewById(R.id.dsp_comp_threshold_value);
        compRatio = findViewById(R.id.dsp_comp_ratio);
        compRatioValue = findViewById(R.id.dsp_comp_ratio_value);
        compMakeup = findViewById(R.id.dsp_comp_makeup);
        compMakeupValue = findViewById(R.id.dsp_comp_makeup_value);
        ditherSwitch = findViewById(R.id.dsp_dither);
        replayGainSwitch = findViewById(R.id.dsp_replay_gain);
        eqModeGroup = findViewById(R.id.dsp_eq_mode_group);
        eqOff = findViewById(R.id.dsp_eq_off);
        eqGraphic = findViewById(R.id.dsp_eq_graphic);
        eqParametric = findViewById(R.id.dsp_eq_parametric);
        parametricEdit = findViewById(R.id.dsp_parametric_edit);
        convolverSwitch = findViewById(R.id.dsp_convolver);
        convolverLoad = findViewById(R.id.dsp_convolver_load);
        convolverName = findViewById(R.id.dsp_convolver_name);
        resamplerSwitch = findViewById(R.id.dsp_resampler);
        hrirRadio = findViewById(R.id.dsp_hrir);
        hrirLoad = findViewById(R.id.dsp_hrir_load);
        hrirName = findViewById(R.id.dsp_hrir_name);
        headTrackingSwitch = findViewById(R.id.dsp_head_tracking);
    }

    private void configureRanges() {
        for (SeekBar band : bands) {
            band.setMax(GAIN_MAX);
        }
        preamp.setMax(PREAMP_MAX);
        ceiling.setMax(CEILING_MAX);
        release.setMax(RELEASE_MAX);
        lookahead.setMax(LOOKAHEAD_MAX);
        crossfeedMix.setMax(PERCENT_MAX);
        width.setMax(WIDTH_MAX);
        balance.setMax(BALANCE_MAX);
        binauralMix.setMax(PERCENT_MAX);
        compThreshold.setMax(COMP_THRESHOLD_MAX);
        compRatio.setMax(COMP_RATIO_MAX);
        compMakeup.setMax(COMP_MAKEUP_MAX);
    }

    private void installListeners() {
        SeekBar.OnSeekBarChangeListener seekListener =
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress,
                                                  boolean fromUser) {
                        updateLabels();
                        if (fromUser && !binding) {
                            long now = android.os.SystemClock.uptimeMillis();
                            long wait = PUBLISH_INTERVAL_MS - (now - lastPublishMs);
                            publishHandler.removeCallbacks(deferredPublish);
                            if (wait <= 0) {
                                lastPublishMs = now;
                                publish();
                            } else {
                                publishHandler.postDelayed(deferredPublish, wait);
                            }
                        }
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                        // Make sure the final position is applied.
                        publishHandler.removeCallbacks(deferredPublish);
                        lastPublishMs = android.os.SystemClock.uptimeMillis();
                        publish();
                        if (seekBar == preamp
                                && progressToDb(preamp.getProgress()) > 0f
                                && !limiterSwitch.isChecked()) {
                            android.widget.Toast.makeText(DspActivity.this,
                                    R.string.dsp_preamp_clip_warning,
                                    android.widget.Toast.LENGTH_SHORT).show();
                        }
                    }
                };
        for (SeekBar band : bands) {
            band.setOnSeekBarChangeListener(seekListener);
        }
        preamp.setOnSeekBarChangeListener(seekListener);
        ceiling.setOnSeekBarChangeListener(seekListener);
        release.setOnSeekBarChangeListener(seekListener);
        lookahead.setOnSeekBarChangeListener(seekListener);
        crossfeedMix.setOnSeekBarChangeListener(seekListener);
        width.setOnSeekBarChangeListener(seekListener);
        balance.setOnSeekBarChangeListener(seekListener);
        binauralMix.setOnSeekBarChangeListener(seekListener);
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
                        if (button == resamplerSwitch && PlaybackService.isPlaying()) {
                            android.widget.Toast.makeText(DspActivity.this,
                                    R.string.dsp_resampler_restart,
                                    android.widget.Toast.LENGTH_SHORT).show();
                        }
                        updateEnabledState();
                        publish();
                    }
                };
        directSwitch.setOnCheckedChangeListener(switchListener);
        autoHeadroomSwitch.setOnCheckedChangeListener(switchListener);
        limiterSwitch.setOnCheckedChangeListener(switchListener);
        compressorSwitch.setOnCheckedChangeListener(switchListener);
        ditherSwitch.setOnCheckedChangeListener(switchListener);
        replayGainSwitch.setOnCheckedChangeListener(switchListener);
        convolverSwitch.setOnCheckedChangeListener(switchListener);
        resamplerSwitch.setOnCheckedChangeListener(switchListener);
        headTrackingSwitch.setOnCheckedChangeListener(switchListener);

        RadioGroup.OnCheckedChangeListener radioListener =
                new RadioGroup.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(RadioGroup group, int checkedId) {
                        if (binding) {
                            return;
                        }
                        if (group == eqModeGroup) {
                            int mode = checkedId == R.id.dsp_eq_off
                                    ? DspController.EQ_OFF
                                    : checkedId == R.id.dsp_eq_parametric
                                    ? DspController.EQ_PARAMETRIC
                                    : DspController.EQ_GRAPHIC;
                            DspController.setEqMode(DspActivity.this, mode);
                            updateParametricButton();
                            updateEnabledState();
                            return;
                        }
                        updateEnabledState();
                        publish();
                    }
                };
        spatialGroup.setOnCheckedChangeListener(radioListener);
        eqModeGroup.setOnCheckedChangeListener(radioListener);
        binauralEngineGroup.setOnCheckedChangeListener(radioListener);

        convolverLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDocumentPicker(REQUEST_IMPULSE_RESPONSE);
            }
        });
        parametricEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DspActivity.this, ParametricEqActivity.class));
            }
        });
        hrirLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDocumentPicker(REQUEST_HRIR_PROFILE);
            }
        });

        presetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPresetDialog();
            }
        });
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetToDefaults();
            }
        });
    }

    private void loadFromStore() {
        DspSettings settings = DspController.settings(this);
        float[] gains = DspController.gains(this);
        binding = true;
        directSwitch.setChecked(settings.direct);
        autoHeadroomSwitch.setChecked(settings.autoHeadroom);
        limiterSwitch.setChecked(settings.limiterEnabled);
        preamp.setProgress(dbToProgress(settings.preampDb));
        for (int i = 0; i < BANDS; i++) {
            bands[i].setProgress(dbToProgress(gains[i]));
        }
        ceiling.setProgress(Math.round(-settings.limiterCeilingDb * 10f));
        release.setProgress(Math.round(settings.limiterReleaseMs) - RELEASE_MIN_MS);
        lookahead.setProgress(Math.round(settings.limiterLookaheadMs * 2f));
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
        compressorSwitch.setChecked(settings.compressorEnabled);
        compThreshold.setProgress(Math.round(settings.compressorThresholdDb) + 60);
        compRatio.setProgress(Math.round((settings.compressorRatio - 1f) * 10f));
        compMakeup.setProgress(Math.round(settings.compressorMakeupDb * 10f) + 120);
        ditherSwitch.setChecked(settings.ditherEnabled);
        replayGainSwitch.setChecked(settings.replayGainEnabled);
        int eqMode = DspController.eqMode(this);
        if (eqMode == DspController.EQ_OFF) {
            eqOff.setChecked(true);
        } else if (eqMode == DspController.EQ_PARAMETRIC) {
            eqParametric.setChecked(true);
        } else {
            eqGraphic.setChecked(true);
        }
        updateParametricButton();
        convolverSwitch.setChecked(settings.convolverEnabled);
        resamplerSwitch.setChecked(settings.resamplerEnabled);
        convolverPath = settings.convolverPath;
        if (settings.binauralHrirEnabled) {
            hrirRadio.setChecked(true);
        } else {
            binauralParametric.setChecked(true);
        }
        headTrackingSwitch.setChecked(headTrackingAvailable
                && settings.headTrackingEnabled);
        hrirPath = settings.hrirPath;
        binding = false;
        updateIrLabel();
        updateHrirLabel();
        updateLabels();
        updateEnabledState();
        updateSummary(settings);
    }

    private void publish() {
        float[] gains = new float[BANDS];
        for (int i = 0; i < BANDS; i++) {
            gains[i] = progressToDb(bands[i].getProgress());
        }
        DspSettings current = DspController.settings(this);
        DspSettings settings = new DspSettings.Builder()
                .direct(directSwitch.isChecked())
                .preampDb(progressToDb(preamp.getProgress()))
                .autoHeadroom(autoHeadroomSwitch.isChecked())
                .limiterEnabled(limiterSwitch.isChecked())
                .limiterCeilingDb(-ceiling.getProgress() / 10f)
                .limiterReleaseMs(RELEASE_MIN_MS + release.getProgress())
                .limiterLookaheadMs(lookahead.getProgress() / 2f)
                .eqBands(DspController.activeEqBands(this, gains))
                .crossfeedEnabled(spatialCrossfeed.isChecked())
                .crossfeedMix(crossfeedMix.getProgress() / 100f)
                .crossfeedCutoffHz(current.crossfeedCutoffHz)
                .stereoWidth(width.getProgress() / 100f)
                .balance((balance.getProgress() - 100) / 100f)
                .compressorEnabled(compressorSwitch.isChecked())
                .compressorThresholdDb(compThreshold.getProgress() - 60f)
                .compressorRatio(1f + compRatio.getProgress() / 10f)
                .compressorAttackMs(current.compressorAttackMs)
                .compressorReleaseMs(current.compressorReleaseMs)
                .compressorMakeupDb((compMakeup.getProgress() - 120) / 10f)
                .binauralEnabled(spatialBinaural.isChecked())
                .binauralMix(binauralMix.getProgress() / 100f)
                .binauralAzimuthDeg(current.binauralAzimuthDeg)
                .binauralHrirEnabled(hrirRadio.isChecked())
                .hrirPath(hrirPath)
                .headTrackingEnabled(headTrackingSwitch.isChecked())
                .ditherEnabled(ditherSwitch.isChecked())
                .convolverEnabled(convolverSwitch.isChecked())
                .convolverPath(convolverPath)
                .resamplerEnabled(resamplerSwitch.isChecked())
                .replayGainEnabled(replayGainSwitch.isChecked())
                .replayGainDb(current.replayGainDb)
                .replayGainPeak(current.replayGainPeak)
                .build();
        DspController.publish(this, settings, gains);
        updateSummary(settings);
    }

    private void showPresetDialog() {
        String[] labels = new String[PRESET_NAMES.length];
        for (int i = 0; i < labels.length; i++) {
            labels[i] = getString(PRESET_NAMES[i]);
        }
        new AlertDialog.Builder(this)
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
            bands[i].setProgress(dbToProgress(PRESETS[index][i]));
        }
        binding = false;
        updateLabels();
        publish();
    }

    private void resetToDefaults() {
        binding = true;
        directSwitch.setChecked(true);
        autoHeadroomSwitch.setChecked(true);
        limiterSwitch.setChecked(false);
        preamp.setProgress(dbToProgress(0f));
        for (SeekBar band : bands) {
            band.setProgress(dbToProgress(0f));
        }
        ceiling.setProgress(Math.round(-DspController.DEFAULT_CEILING_DB * 10f));
        release.setProgress(Math.round(DspController.DEFAULT_RELEASE_MS)
                - RELEASE_MIN_MS);
        lookahead.setProgress(Math.round(DspController.DEFAULT_LOOKAHEAD_MS * 2f));
        spatialOff.setChecked(true);
        crossfeedMix.setProgress(Math.round(DspController.DEFAULT_CROSSFEED_MIX * 100f));
        width.setProgress(100);
        balance.setProgress(100);
        binauralMix.setProgress(Math.round(DspController.DEFAULT_BINAURAL_MIX * 100f));
        binauralParametric.setChecked(true);
        headTrackingSwitch.setChecked(false);
        compressorSwitch.setChecked(false);
        compThreshold.setProgress(Math.round(DspController.DEFAULT_COMP_THRESHOLD_DB) + 60);
        compRatio.setProgress(Math.round((DspController.DEFAULT_COMP_RATIO - 1f) * 10f));
        compMakeup.setProgress(120);
        ditherSwitch.setChecked(false);
        replayGainSwitch.setChecked(false);
        convolverSwitch.setChecked(false);
        resamplerSwitch.setChecked(false);
        binding = false;
        updateLabels();
        updateEnabledState();
        publish();
    }

    private void openDocumentPicker(int requestCode) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        startActivityForResult(intent, requestCode);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) {
            return;
        }
        Uri uri = data.getData();
        try {
            getContentResolver().takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
        } catch (SecurityException ignored) {
            // Some providers grant only a one-shot read; playback still works
            // until the process restarts.
        }
        if (requestCode == REQUEST_IMPULSE_RESPONSE) {
            convolverPath = uri.toString();
            loadAudioFileAsync(convolverPath, true);
        } else if (requestCode == REQUEST_HRIR_PROFILE) {
            hrirPath = uri.toString();
            loadAudioFileAsync(hrirPath, false);
        }
    }

    private void restoreAudioFilesAsync() {
        ioExecutor.execute(new Runnable() {
            @Override
            public void run() {
                DspController.restoreImpulseResponse(getApplicationContext());
                DspController.restoreHrirProfile(getApplicationContext());
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        updateIrLabel();
                        updateHrirLabel();
                    }
                });
            }
        });
    }

    private void loadAudioFileAsync(final String uri, final boolean impulseResponse) {
        ioExecutor.execute(new Runnable() {
            @Override
            public void run() {
                if (impulseResponse) {
                    DspController.loadImpulseResponse(getApplicationContext(), uri);
                } else {
                    DspController.loadHrirProfile(getApplicationContext(), uri);
                }
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (impulseResponse) {
                            updateIrLabel();
                        } else {
                            updateHrirLabel();
                        }
                        publish();
                    }
                });
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // The parametric editor changes the mode behind our back.
        if (eqModeGroup != null) {
            binding = true;
            int mode = DspController.eqMode(this);
            if (mode == DspController.EQ_OFF) {
                eqOff.setChecked(true);
            } else if (mode == DspController.EQ_PARAMETRIC) {
                eqParametric.setChecked(true);
            } else {
                eqGraphic.setChecked(true);
            }
            binding = false;
            updateParametricButton();
            updateEnabledState();
        }
    }

    private void updateParametricButton() {
        int count = DspController.parametricBands(this).length;
        parametricEdit.setText(count == 0
                ? getString(R.string.dsp_parametric_edit_empty)
                : getString(R.string.dsp_parametric_edit, count));
    }

    @Override
    protected void onDestroy() {
        ioExecutor.shutdownNow();
        publishHandler.removeCallbacks(deferredPublish);
        super.onDestroy();
    }

    private void updateHrirLabel() {
        if (hrirPath == null || hrirPath.isEmpty()) {
            hrirName.setText(R.string.dsp_hrir_none);
            return;
        }
        String name = Uri.parse(hrirPath).getLastPathSegment();
        if (name == null) {
            name = hrirPath;
        }
        hrirName.setText(getString(DspController.hrirProfile() != null
                ? R.string.dsp_hrir_current : R.string.dsp_hrir_failed, name));
    }

    private void updateIrLabel() {
        if (convolverPath == null || convolverPath.isEmpty()) {
            convolverName.setText(R.string.dsp_convolver_none);
            return;
        }
        String name = Uri.parse(convolverPath).getLastPathSegment();
        if (name == null) {
            name = convolverPath;
        }
        convolverName.setText(getString(R.string.dsp_convolver_current, name));
    }

    private void updateLabels() {
        for (int i = 0; i < BANDS; i++) {
            bandValues[i].setText(dbLabel(progressToDb(bands[i].getProgress())));
        }
        preampValue.setText(dbLabel(progressToDb(preamp.getProgress())));
        ceilingValue.setText(dbLabel(-ceiling.getProgress() / 10f));
        releaseValue.setText((RELEASE_MIN_MS + release.getProgress()) + " ms");
        lookaheadValue.setText((lookahead.getProgress() / 2)
                + (lookahead.getProgress() % 2 == 0 ? ".0 ms" : ".5 ms"));
        crossfeedValue.setText(crossfeedMix.getProgress() + "%");
        widthValue.setText(hundredthsLabel(width.getProgress(), false));
        balanceValue.setText(hundredthsLabel(balance.getProgress() - 100, true));
        binauralValue.setText(binauralMix.getProgress() + "%");
        compThresholdValue.setText((compThreshold.getProgress() - 60) + " dB");
        compRatioValue.setText((1 + compRatio.getProgress() / 10)
                + "." + (compRatio.getProgress() % 10) + ":1");
        compMakeupValue.setText(dbLabel((compMakeup.getProgress() - 120) / 10f));
    }

    private void updateEnabledState() {
        boolean master = !directSwitch.isChecked();
        boolean graphic = master && eqGraphic.isChecked();
        for (int i = 0; i < BANDS; i++) {
            setEnabled(bands[i], graphic);
            setEnabled(bandValues[i], graphic);
        }
        setEnabled(eqModeGroup, master);
        setEnabled(eqOff, master);
        setEnabled(eqGraphic, master);
        setEnabled(eqParametric, master);
        setEnabled(parametricEdit, master && eqParametric.isChecked());
        setEnabled(preamp, master);
        setEnabled(preampValue, master);
        setEnabled(autoHeadroomSwitch, master);
        setEnabled(limiterSwitch, master);
        boolean limiter = master && limiterSwitch.isChecked();
        setEnabled(ceiling, limiter);
        setEnabled(ceilingValue, limiter);
        setEnabled(release, limiter);
        setEnabled(releaseValue, limiter);
        setEnabled(lookahead, limiter);
        setEnabled(lookaheadValue, limiter);
        setEnabled(presetButton, graphic);

        setEnabled(spatialGroup, master);
        setEnabled(spatialOff, master);
        setEnabled(spatialCrossfeed, master);
        setEnabled(spatialBinaural, master);
        boolean crossfeed = master && spatialCrossfeed.isChecked();
        setEnabled(crossfeedMix, crossfeed);
        setEnabled(crossfeedValue, crossfeed);

        setEnabled(width, master);
        setEnabled(widthValue, master);
        setEnabled(balance, master);
        setEnabled(balanceValue, master);

        boolean binaural = master && spatialBinaural.isChecked();
        setEnabled(binauralMix, binaural);
        setEnabled(binauralValue, binaural);
        setEnabled(binauralEngineGroup, binaural);
        setEnabled(binauralParametric, binaural);
        setEnabled(hrirRadio, binaural);
        setEnabled(hrirLoad, binaural);
        setEnabled(hrirName, binaural);
        setEnabled(headTrackingSwitch, binaural && headTrackingAvailable);

        setEnabled(compressorSwitch, master);
        boolean compressor = master && compressorSwitch.isChecked();
        setEnabled(compThreshold, compressor);
        setEnabled(compThresholdValue, compressor);
        setEnabled(compRatio, compressor);
        setEnabled(compRatioValue, compressor);
        setEnabled(compMakeup, compressor);
        setEnabled(compMakeupValue, compressor);

        setEnabled(ditherSwitch, master);
        setEnabled(replayGainSwitch, master);
        setEnabled(convolverSwitch, master);
        setEnabled(convolverLoad, master);
        setEnabled(convolverName, master);
        setEnabled(resamplerSwitch, master);
    }

    private static void setEnabled(View view, boolean enabled) {
        view.setEnabled(enabled);
        view.setAlpha(enabled ? 1f : 0.4f);
    }

    private void updateSummary(DspSettings settings) {
        stateSummary.setText(settings.isDirect()
                ? R.string.dsp_state_direct : R.string.dsp_state_active);
    }

    private static int dbToProgress(float db) {
        return Math.max(0, Math.min(GAIN_MAX, Math.round((db + 12f) * 10f)));
    }

    private static float progressToDb(int progress) {
        return (progress - 120) / 10f;
    }

    /** Allocation-light "+1.5 dB" without String.format/Locale. */
    private static String dbLabel(float db) {
        int tenths = Math.round(Math.abs(db) * 10f);
        return (db < 0 ? '-' : '+') + String.valueOf(tenths / 10)
                + "." + (tenths % 10) + " dB";
    }

    private static String hundredthsLabel(int value, boolean signed) {
        int abs = Math.abs(value);
        String sign = signed ? (value < 0 ? "-" : "+") : "";
        return sign + (abs / 100) + "." + (abs % 100 < 10 ? "0" : "")
                + (abs % 100);
    }
}
