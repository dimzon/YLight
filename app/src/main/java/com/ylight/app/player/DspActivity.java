package com.ylight.app.player;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.ui.BackButton;

/**
 * DSP settings page.
 *
 * <p>Two layouts: a scrolling list in portrait and a control console in
 * landscape. Both expose the same ids. The page is composed of four sections
 * ({@link EqSection}, {@link SpatialSection}, {@link DynamicsSection},
 * {@link OutputSection}); this activity wires them together, owns the
 * document pickers and the publish throttle.
 */
public final class DspActivity extends Activity implements DspPageHost {

    static final int REQUEST_IMPULSE_RESPONSE = 1001;
    static final int REQUEST_HRIR_PROFILE = 1002;

    // Slider drags fire dozens of times per second; publishing every tick
    // rebuilds settings and prefs for no audible benefit.
    private static final long PUBLISH_INTERVAL_MS = 100;
    /** Live loudness readout refresh; the meter window itself is 100 ms. */
    private static final long LUFS_POLL_MS = 300;

    private DspController dsp;
    private EqSection eqSection;
    private SpatialSection spatialSection;
    private DynamicsSection dynamicsSection;
    private OutputSection outputSection;

    private Switch directSwitch;
    private Button resetButton;
    private TextView stateSummary;
    private TextView lufsView;
    private boolean binding;

    private final android.os.Handler publishHandler =
            new android.os.Handler(android.os.Looper.getMainLooper());
    // IR/HRIR loading touches the disk; keep it off the main thread.
    private final java.util.concurrent.ExecutorService ioExecutor =
            java.util.concurrent.Executors.newSingleThreadExecutor();
    private final Runnable lufsPoll = new Runnable() {
        @Override
        public void run() {
            updateLufs();
            publishHandler.postDelayed(this, LUFS_POLL_MS);
        }
    };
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
        BackButton.bind(this);

        dsp = com.ylight.app.AppWiring.dsp();
        directSwitch = findViewById(R.id.dsp_direct);
        resetButton = findViewById(R.id.dsp_reset);
        stateSummary = findViewById(R.id.dsp_state);
        lufsView = findViewById(R.id.dsp_lufs);

        eqSection = new EqSection(this);
        spatialSection = new SpatialSection(this);
        dynamicsSection = new DynamicsSection(this);
        outputSection = new OutputSection(this);
        for (DspSection section : sections()) {
            section.bindViews();
            section.configureRanges();
            section.installListeners();
        }

        binding = true;
        directSwitch.setChecked(dsp.settings().direct);
        binding = false;
        directSwitch.setOnCheckedChangeListener(
                new android.widget.CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(android.widget.CompoundButton button,
                                                 boolean checked) {
                        if (binding) {
                            return;
                        }
                        updateEnabledState();
                        publishNow();
                    }
                });
        resetButton.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                resetAll();
            }
        });

        loadFromStore();
        restoreAudioFilesAsync();
        // Live loudness readout: metering runs while the page (or the player,
        // when it shows its own line) is visible.
        dsp.acquireLoudnessMetering();
        publishHandler.postDelayed(lufsPoll, LUFS_POLL_MS);
    }

    private DspSection[] sections() {
        return new DspSection[]{eqSection, spatialSection, dynamicsSection, outputSection};
    }

    private void loadFromStore() {
        DspSettings settings = dsp.settings();
        for (DspSection section : sections()) {
            section.load(settings);
            section.updateLabels();
        }
        updateEnabledState();
        updateSummary(settings);
    }

    private void publish() {
        DspSettings current = dsp.settings();
        DspSettings.Builder builder = new DspSettings.Builder()
                .direct(directSwitch.isChecked());
        // One gains read per publish: it feeds both the EQ bands and the
        // stored graphic sliders.
        float[] gains = eqSection.gains();
        eqSection.writeTo(builder, current, gains);
        spatialSection.writeTo(builder, current);
        dynamicsSection.writeTo(builder, current);
        outputSection.writeTo(builder, current);
        DspSettings settings = builder.build();
        dsp.publish(settings, gains);
        updateSummary(settings);
    }

    private void updateSummary(DspSettings settings) {
        stateSummary.setText(settings.isDirect()
                ? R.string.dsp_state_direct : R.string.dsp_state_active);
    }

    private void updateLufs() {
        float lufs = dsp.momentaryLufs();
        lufsView.setText(getString(R.string.dsp_lufs,
                Float.isNaN(lufs) ? "—"
                        : String.format(java.util.Locale.US, "%.1f", lufs)));
    }

    // ------------------------------------------------------------ DspPageHost

    @Override
    public DspController dsp() {
        return dsp;
    }

    @Override
    public void publishThrottled() {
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

    @Override
    public void publishNow() {
        publishHandler.removeCallbacks(deferredPublish);
        lastPublishMs = android.os.SystemClock.uptimeMillis();
        publish();
    }

    @Override
    public void updateEnabledState() {
        boolean master = !directSwitch.isChecked();
        for (DspSection section : sections()) {
            section.setEnabled(master);
        }
    }

    @Override
    public void openDocumentPicker(int requestCode) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        startActivityForResult(intent, requestCode);
    }

    @Override
    public void loadAudioFileAsync(final String uri, final boolean impulseResponse) {
        ioExecutor.execute(new Runnable() {
            @Override
            public void run() {
                if (impulseResponse) {
                    dsp.loadImpulseResponse(uri);
                } else {
                    dsp.loadHrirProfile(uri);
                }
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (impulseResponse) {
                            outputSection.updateIrLabel();
                        } else {
                            spatialSection.updateHrirLabel();
                        }
                        publishNow();
                    }
                });
            }
        });
    }

    @Override
    public void resetAll() {
        for (DspSection section : sections()) {
            section.resetDefaults();
        }
        binding = true;
        directSwitch.setChecked(true);
        binding = false;
        updateEnabledState();
        publishNow();
    }

    // ------------------------------------------------------------ lifecycle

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
            outputSection.onIrPicked(uri.toString());
        } else if (requestCode == REQUEST_HRIR_PROFILE) {
            spatialSection.onHrirPicked(uri.toString());
        }
    }

    private void restoreAudioFilesAsync() {
        ioExecutor.execute(new Runnable() {
            @Override
            public void run() {
                dsp.restoreImpulseResponse();
                dsp.restoreHrirProfile();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        outputSection.updateIrLabel();
                        spatialSection.updateHrirLabel();
                    }
                });
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        eqSection.onResume();
        updateEnabledState();
    }

    @Override
    protected void onDestroy() {
        dsp.releaseLoudnessMetering();
        publishHandler.removeCallbacks(deferredPublish);
        publishHandler.removeCallbacks(lufsPoll);
        ioExecutor.shutdownNow();
        super.onDestroy();
    }
}
