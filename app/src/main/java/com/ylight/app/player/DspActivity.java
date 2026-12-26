package com.ylight.app.player;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

import com.ylight.app.AppWiring;
import com.ylight.app.R;
import com.ylight.app.Themes;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.ui.BackButton;
import com.ylight.app.ui.MiniPlayerBar;
import com.ylight.app.ui.TokenDialogs;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * DSP settings page.
 *
 * <p>Portrait shows collapsible section cards; landscape shows a master-detail
 * layout (section list on the left, the selected section on the right). The
 * top panel carries the positive master switch ("Audio processing" on =
 * processing, off = direct mode), the list of active modules and the live
 * loudness readout.
 */
public final class DspActivity extends Activity implements DspPageHost {

    static final int REQUEST_IMPULSE_RESPONSE = 1001;
    static final int REQUEST_HRIR_PROFILE = 1002;

    private static final String STATE_SELECTED = "dsp_selected";
    private static final String STATE_COLLAPSED = "dsp_collapsed";

    // Slider drags fire dozens of times per second; publishing every tick
    // rebuilds settings and prefs for no audible benefit.
    private static final long PUBLISH_INTERVAL_MS = 100;
    /** Live loudness readout refresh; the meter window itself is 100 ms. */
    private static final long LUFS_POLL_MS = 300;

    private DspController dsp;
    private boolean landscape;

    private EqSection eqSection;
    private SpatialSection spatialSection;
    private VolumeSection volumeSection;
    private DynamicsSection dynamicsSection;
    private CrossfadeSection crossfadeSection;
    private ExtraSection extraSection;
    private DspSection[] sections;

    private Switch processingSwitch;
    private TextView activeSummary;
    private TextView lufsView;
    private MiniPlayerBar miniPlayer;

    private LinearLayout portraitSections;
    private Button resetPortrait;
    private View directEmptyPortrait;

    private LinearLayout landNav;
    private LinearLayout landDetail;
    private ScrollView landRightScroll;
    private Button resetLandscape;
    private View directEmptyLandscape;
    private NavItem[] navItems;
    private int selectedIndex;

    private boolean chromeBinding;

    private final Handler publishHandler = new Handler(Looper.getMainLooper());
    // IR/HRIR loading touches the disk; keep it off the main thread.
    private final ExecutorService ioExecutor = Executors.newSingleThreadExecutor();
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
            if (!isFinishing() && !isDestroyed()) {
                lastPublishMs = SystemClock.uptimeMillis();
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
        Themes.apply(this);
        AppWiring.applyOrientation(this);
        setContentView(R.layout.activity_dsp);
        BackButton.bind(this);
        miniPlayer = new MiniPlayerBar(this, findViewById(R.id.mini_player));
        View miniDsp = findViewById(R.id.mini_dsp);
        if (miniDsp != null) {
            // Already on the DSP page: the shortcut is redundant here.
            miniDsp.setVisibility(View.GONE);
        }

        dsp = AppWiring.dsp();
        landscape = findViewById(R.id.dsp_land_nav) != null;
        processingSwitch = findViewById(R.id.dsp_processing);
        activeSummary = findViewById(R.id.dsp_active_summary);
        lufsView = findViewById(R.id.dsp_lufs);

        ViewGroup sectionParent;
        if (landscape) {
            landNav = findViewById(R.id.dsp_land_nav);
            landDetail = findViewById(R.id.dsp_land_detail);
            landRightScroll = findViewById(R.id.dsp_land_right_scroll);
            resetLandscape = findViewById(R.id.dsp_reset_land);
            directEmptyLandscape = findViewById(R.id.dsp_land_direct_empty);
            sectionParent = landDetail;
        } else {
            portraitSections = findViewById(R.id.dsp_portrait_sections);
            resetPortrait = findViewById(R.id.dsp_reset);
            directEmptyPortrait = findViewById(R.id.dsp_direct_empty);
            sectionParent = portraitSections;
        }

        eqSection = new EqSection(this, R.layout.dsp_section_eq, landscape, sectionParent);
        spatialSection = new SpatialSection(this, R.layout.dsp_section_spatial, landscape, sectionParent);
        volumeSection = new VolumeSection(this, R.layout.dsp_section_volume, landscape, sectionParent);
        dynamicsSection = new DynamicsSection(this, R.layout.dsp_section_dynamics, landscape, sectionParent);
        crossfadeSection = new CrossfadeSection(this, R.layout.dsp_section_crossfade, landscape, sectionParent);
        extraSection = new ExtraSection(this, R.layout.dsp_section_extra, landscape, sectionParent);
        sections = new DspSection[]{
                crossfadeSection, eqSection, spatialSection, volumeSection,
                dynamicsSection, extraSection
        };
        for (DspSection section : sections) {
            section.init();
        }

        if (landscape) {
            buildNav();
        } else {
            for (DspSection section : sections) {
                portraitSections.addView(section.getRoot());
            }
            dynamicsSection.setCollapsed(true);
            extraSection.setCollapsed(true);
        }

        if (savedInstanceState != null) {
            boolean[] collapsed = savedInstanceState.getBooleanArray(STATE_COLLAPSED);
            if (!landscape && collapsed != null) {
                for (int i = 0; i < sections.length && i < collapsed.length; i++) {
                    sections[i].setCollapsed(collapsed[i]);
                }
            }
            selectedIndex = savedInstanceState.getInt(STATE_SELECTED, 0);
        }
        if (selectedIndex < 0 || selectedIndex >= sections.length) {
            selectedIndex = 0;
        }

        processingSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                if (chromeBinding) {
                    return;
                }
                publishNow();
            }
        });
        View.OnClickListener resetListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmReset();
            }
        };
        if (resetPortrait != null) {
            resetPortrait.setOnClickListener(resetListener);
        }
        if (resetLandscape != null) {
            resetLandscape.setOnClickListener(resetListener);
        }

        if (landscape) {
            selectSection(selectedIndex, false);
        }
        com.ylight.app.ui.UiStyle.tintControls(getWindow().getDecorView(), this);
        syncFromController();
        restoreAudioFilesAsync();
        // Live loudness readout: metering runs while the page is visible.
        dsp.acquireLoudnessMetering();
        publishHandler.postDelayed(lufsPoll, LUFS_POLL_MS);
    }

    // ------------------------------------------------------------ landscape nav

    private static final class NavItem {
        View root;
        TextView title;
        TextView summary;
        View dot;
    }

    private void buildNav() {
        LayoutInflater inflater = LayoutInflater.from(this);
        navItems = new NavItem[sections.length];
        for (int i = 0; i < sections.length; i++) {
            final int index = i;
            View item = inflater.inflate(R.layout.dsp_nav_item, landNav, false);
            NavItem nav = new NavItem();
            nav.root = item;
            nav.title = item.findViewById(R.id.dsp_nav_title);
            nav.summary = item.findViewById(R.id.dsp_nav_summary);
            nav.dot = item.findViewById(R.id.dsp_nav_dot);
            nav.title.setText(sections[i].getTitle());
            item.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectSection(index, true);
                }
            });
            landNav.addView(item);
            navItems[i] = nav;
        }
    }

    private void selectSection(int index, boolean scrollToTop) {
        if (index < 0 || index >= sections.length) {
            return;
        }
        selectedIndex = index;
        if (!landscape || landDetail == null) {
            return;
        }
        landDetail.removeAllViews();
        landDetail.addView(sections[index].getRoot());
        com.ylight.app.ui.UiStyle.tintControls(sections[index].getRoot(), this);
        if (scrollToTop && landRightScroll != null) {
            landRightScroll.scrollTo(0, 0);
        }
        updateNav(dsp.settings(), !dsp.settings().direct);
    }

    private void updateNav(DspSettings settings, boolean master) {
        if (navItems == null || settings == null) {
            return;
        }
        int accent = DspUi.accentColor(this);
        int selectedBg = DspUi.withAlpha(accent, 0x1F);
        GradientDrawable selectedShape = DspUi.roundedFill(selectedBg, 10f, this);
        for (int i = 0; i < navItems.length; i++) {
            NavItem nav = navItems[i];
            nav.title.setText(sections[i].getTitle());
            nav.summary.setText(sections[i].summary());
            if (i == selectedIndex) {
                nav.root.setBackground(selectedShape.getConstantState() != null
                        ? selectedShape.getConstantState().newDrawable() : selectedShape);
            } else {
                nav.root.setBackground(null);
            }
            boolean active = master && !settings.direct && sectionActive(i, settings);
            int dotColor = active ? accent : Themes.dividerColor(this);
            GradientDrawable dot = new GradientDrawable();
            dot.setShape(GradientDrawable.OVAL);
            dot.setColor(dotColor);
            nav.dot.setBackground(dot);
            nav.root.setEnabled(master);
            nav.root.setAlpha(master ? 1f : 0.45f);
        }
    }

    private boolean sectionActive(int index, DspSettings s) {
        if (s.direct) {
            return false;
        }
        switch (index) {
            case 0:
                return s.crossfadeMs > 0;
            case 1:
                return dsp.eqMode() != DspController.EQ_OFF;
            case 2:
                return s.crossfeedEnabled || s.binauralEnabled
                        || Math.abs(s.stereoWidth - 1f) > 0.001f
                        || Math.abs(s.balance) > 0.001f;
            case 3:
                return Math.abs(s.preampDb) > 0.001f || s.replayGainEnabled;
            case 4:
                return s.compressorEnabled || s.limiterEnabled;
            case 5:
                return s.convolverEnabled;
            default:
                return false;
        }
    }

    private List<String> activeModuleNames(DspSettings s) {
        List<String> names = new ArrayList<>();
        if (s.crossfadeMs > 0) {
            names.add(getString(R.string.dsp_crossfade));
        }
        if (dsp.eqMode() != DspController.EQ_OFF) {
            names.add(getString(dsp.eqMode() == DspController.EQ_PARAMETRIC
                    ? R.string.dsp_parametric : R.string.dsp_eq));
        }
        if (s.crossfeedEnabled) {
            names.add(getString(R.string.dsp_crossfeed));
        } else if (s.binauralEnabled) {
            names.add(getString(R.string.dsp_binaural));
        }
        if (Math.abs(s.stereoWidth - 1f) > 0.001f || Math.abs(s.balance) > 0.001f) {
            names.add(getString(R.string.dsp_stereo));
        }
        if (Math.abs(s.preampDb) > 0.001f) {
            names.add(getString(R.string.dsp_preamp));
        }
        if (s.replayGainEnabled) {
            names.add(getString(R.string.dsp_replay_gain));
        }
        if (s.compressorEnabled) {
            names.add(getString(R.string.dsp_compressor));
        }
        if (s.limiterEnabled) {
            names.add(getString(R.string.dsp_limiter));
        }
        if (s.convolverEnabled) {
            names.add(getString(R.string.dsp_convolver));
        }
        return names;
    }

    // ------------------------------------------------------------ state sync

    @Override
    public DspController dsp() {
        return dsp;
    }

    @Override
    public void syncFromController() {
        DspSettings settings = dsp.settings();
        boolean master = !settings.direct;
        if (processingSwitch.isChecked() != master) {
            chromeBinding = true;
            processingSwitch.setChecked(master);
            chromeBinding = false;
        }
        for (DspSection section : sections) {
            section.load(settings);
        }
        refreshChrome();
    }

    private void refreshChrome() {
        DspSettings settings = dsp.settings();
        boolean master = !settings.direct;
        if (processingSwitch.isChecked() != master) {
            chromeBinding = true;
            processingSwitch.setChecked(master);
            chromeBinding = false;
        }
        if (master) {
            List<String> active = activeModuleNames(settings);
            if (active.isEmpty()) {
                activeSummary.setText(R.string.dsp_active_none);
            } else {
                activeSummary.setText(getString(R.string.dsp_active_prefix,
                        TextUtils.join(" · ", active)));
            }
            activeSummary.setTextColor(Themes.textSecondary(this));
        } else {
            activeSummary.setText(R.string.dsp_direct_summary);
            activeSummary.setTextColor(Themes.accentColor(this));
        }
        for (DspSection section : sections) {
            section.refreshSummary();
            section.refreshDerivedState();
        }
        if (!landscape) {
            portraitSections.setVisibility(master ? View.VISIBLE : View.GONE);
            resetPortrait.setVisibility(master ? View.VISIBLE : View.GONE);
            directEmptyPortrait.setVisibility(master ? View.GONE : View.VISIBLE);
        } else {
            landNav.setVisibility(master ? View.VISIBLE : View.GONE);
            resetLandscape.setVisibility(master ? View.VISIBLE : View.GONE);
            landDetail.setVisibility(master ? View.VISIBLE : View.GONE);
            directEmptyLandscape.setVisibility(master ? View.GONE : View.VISIBLE);
            updateNav(settings, master);
        }
    }

    private void publish() {
        DspSettings current = dsp.settings();
        DspSettings.Builder builder = new DspSettings.Builder()
                .direct(!processingSwitch.isChecked())
                .normalizationDb(current.normalizationDb);
        float[] gains = eqSection.gains();
        eqSection.writeTo(builder, current, gains);
        spatialSection.writeTo(builder, current);
        volumeSection.writeTo(builder, current);
        dynamicsSection.writeTo(builder, current);
        crossfadeSection.writeTo(builder, current);
        extraSection.writeTo(builder, current);
        DspSettings settings = builder.build();
        dsp.publish(settings, gains);
        refreshChrome();
    }

    @Override
    public void publishThrottled() {
        long now = SystemClock.uptimeMillis();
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
        lastPublishMs = SystemClock.uptimeMillis();
        publish();
    }

    private void updateLufs() {
        float lufs = dsp.momentaryLufs();
        if (Float.isNaN(lufs)) {
            lufsView.setText(R.string.dsp_lufs_na);
        } else {
            String text = String.format(Locale.US, "%.1f", lufs).replace('-', '−');
            lufsView.setText(getString(R.string.dsp_lufs_value, text));
        }
    }

    // ------------------------------------------------------------ files, reset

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
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        if (impulseResponse) {
                            extraSection.updateConvolverStatus();
                        } else {
                            spatialSection.updateHrirStatus();
                        }
                        publishNow();
                    }
                });
            }
        });
    }

    private void confirmReset() {
        TokenDialogs.confirm(this,
                getString(R.string.dsp_reset_confirm_title),
                getString(R.string.dsp_reset_confirm_text),
                getString(R.string.dsp_reset_confirm_ok), true,
                new TokenDialogs.OnAction() {
                    @Override
                    public void onClick(TokenDialogs.DialogHandle dialog) {
                        dsp.resetAll();
                        syncFromController();
                    }
                });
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
            extraSection.onIrPicked(uri.toString());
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
                        if (isFinishing() || isDestroyed()) {
                            return;
                        }
                        extraSection.updateConvolverStatus();
                        spatialSection.updateHrirStatus();
                    }
                });
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (miniPlayer != null) {
            miniPlayer.start();
        }
    }

    @Override
    protected void onStop() {
        if (miniPlayer != null) {
            miniPlayer.stop();
        }
        super.onStop();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Settings may have changed in the parametric editor or playback
        // service; reload everything so the page never shows stale values.
        syncFromController();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SELECTED, selectedIndex);
        boolean[] collapsed = new boolean[sections.length];
        for (int i = 0; i < sections.length; i++) {
            collapsed[i] = sections[i].isCollapsed();
        }
        outState.putBooleanArray(STATE_COLLAPSED, collapsed);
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
