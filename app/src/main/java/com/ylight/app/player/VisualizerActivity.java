package com.ylight.app.player;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * Fullscreen OpenGL audio visualizer with OSD controls. The screen
 * starts clean (artwork title only): tapping it shows three icon
 * buttons - visualizer picker, settings and exit fullscreen. The
 * picker is a multi-column grid of the available GL visualizers (the
 * native AVS engine is not listed); the settings panel shows only the
 * options the current visualizer supports (palette/reseed, classic
 * Winamp style, bloom). Tap outside a panel, its close button, or Back
 * dismisses OSD layers one by one; Back on the clean screen leaves the
 * visualizer. Data comes from SpectrumSource (PCM tap in the playback
 * sink, HAL Visualizer as fallback).
 */
public final class VisualizerActivity extends Activity
        implements PlaybackService.Listener {

    private GLSurfaceView glView;
    private TextView titleView;
    private SpectrumRenderer spectrumRenderer;
    private final SpectrumSource spectrumSource = new SpectrumSource();
    private final Handler main = new Handler(Looper.getMainLooper());
    private final Runnable renderTick = new Runnable() {
        @Override
        public void run() {
            boolean idle = spectrumRenderer.isIdle();
            if (!idle) {
                glView.requestRender();
            }
            main.postDelayed(this, idle ? 250 : 16);
        }
    };

    private LinearLayout iconBar;
    private ScrollView settingsPanel;
    private View pickerPanel;
    private ScrollView pickerScroll;
    private TextView[] modeButtons;
    private TextView paletteButton;
    private TextView styleButton;
    private TextView bloomButton;
    private float touchDownX;
    private float touchDownY;
    private int swipeThreshold;

    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.ylight.app.AppWiring.init(this);
        Themes.apply(this);
        com.ylight.app.AppWiring.applyOrientation(this);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0A100E);

        spectrumRenderer = new SpectrumRenderer(
                Themes.accentColor(this), false, spectrumSource,
                com.ylight.app.AppWiring.vizSettings());
        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
        glView.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        glView.setRenderer(spectrumRenderer);
        glView.setRenderMode(GLSurfaceView.RENDERMODE_WHEN_DIRTY);
        swipeThreshold = Math.max(dp(48),
                android.view.ViewConfiguration.get(this).getScaledTouchSlop() * 2);
        glView.setOnTouchListener((v, e) -> {
            switch (e.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    touchDownX = e.getX();
                    touchDownY = e.getY();
                    return true;
                case MotionEvent.ACTION_UP:
                    float dx = e.getX() - touchDownX;
                    float dy = e.getY() - touchDownY;
                    float adx = Math.abs(dx);
                    float ady = Math.abs(dy);
                    int slop = android.view.ViewConfiguration.get(this)
                            .getScaledTouchSlop();
                    if (adx < slop && ady < slop) {
                        onScreenTap();
                    } else if (adx >= swipeThreshold && adx > ady) {
                        cycleVisualizer(dx < 0f);
                    } else if (ady >= swipeThreshold && ady > adx) {
                        cyclePalette(dy < 0f);
                    }
                    return true;
                case MotionEvent.ACTION_CANCEL:
                    return true;
                default:
                    return true;
            }
        });
        root.addView(glView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        titleView = new TextView(this);
        titleView.setTextColor(0xFFFFFFFF);
        titleView.setTextSize(16);
        titleView.setSingleLine(true);
        titleView.setShadowLayer(6, 0, 1, 0xFF000000);
        FrameLayout.LayoutParams titleLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.TOP);
        titleLp.setMargins(dp(16), dp(28), dp(16), 0);
        titleView.setGravity(Gravity.CENTER);
        root.addView(titleView, titleLp);

        // OSD icon bar, hidden until the screen is tapped.
        iconBar = new LinearLayout(this);
        iconBar.setOrientation(LinearLayout.HORIZONTAL);
        ImageView pickerIcon = iconButton(R.drawable.ic_viz_picker,
                R.string.viz_picker_title, v -> showPicker());
        iconBar.addView(pickerIcon, iconButtonLp(true));
        ImageView settingsIcon = iconButton(R.drawable.ic_viz_settings,
                R.string.viz_settings, v -> showSettings());
        iconBar.addView(settingsIcon, iconButtonLp(true));
        ImageView exitIcon = iconButton(R.drawable.ic_fullscreen_exit,
                R.string.viz_exit_fullscreen, v -> finish());
        iconBar.addView(exitIcon, iconButtonLp(false));
        FrameLayout.LayoutParams iconBarLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.END);
        iconBarLp.setMargins(0, dp(12), dp(12), 0);
        iconBar.setVisibility(View.GONE);
        root.addView(iconBar, iconBarLp);

        settingsPanel = buildSettingsPanel();
        FrameLayout.LayoutParams panelLp = new FrameLayout.LayoutParams(
                dp(260), FrameLayout.LayoutParams.MATCH_PARENT,
                Gravity.END);
        settingsPanel.setVisibility(View.GONE);
        root.addView(settingsPanel, panelLp);

        pickerPanel = buildPickerPanel();
        FrameLayout.LayoutParams pickerLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT);
        pickerPanel.setVisibility(View.GONE);
        root.addView(pickerPanel, pickerLp);

        setContentView(root);
        hideSystemBars();
        refreshTitle();
        updateModeButtons();
        updateSettingsPanel();
    }

    private ScrollView buildSettingsPanel() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(12), dp(12), dp(12));
        box.setBackgroundColor(0xCC050505);
        box.addView(panelTitle(getString(R.string.viz_settings)));

        paletteButton = modeButton(paletteLabel());
        paletteButton.setOnClickListener(v -> cyclePalette(true));
        box.addView(paletteButton, panelButtonLp());

        styleButton = modeButton(styleLabel());
        styleButton.setOnClickListener(v -> {
            VizSettings settings = spectrumRenderer.settings();
            VizMode current = VizMode.byId(settings.mode);
            if (current.hasStyles()) {
                settings.setStyleOf(current,
                        (settings.styleOf(current) + 1) % current.styleCount());
            }
            updateSettingsPanel();
            glView.requestRender();
        });
        box.addView(styleButton, panelButtonLp());

        bloomButton = modeButton(bloomLabel());
        bloomButton.setOnClickListener(v -> {
            VizSettings settings = spectrumRenderer.settings();
            settings.setBloom(!settings.bloom);
            bloomButton.setText(bloomLabel());
            glView.requestRender();
        });
        box.addView(bloomButton, panelButtonLp());

        TextView closeButton = modeButton(
                getString(R.string.viz_close_settings));
        closeButton.setTextColor(Themes.accentColor(this));
        closeButton.setOnClickListener(v -> closePanels());
        LinearLayout.LayoutParams closeLp = panelButtonLp();
        closeLp.topMargin = dp(10);
        box.addView(closeButton, closeLp);

        ScrollView scroll = new ScrollView(this);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.addView(box, new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT));
        return scroll;
    }

    private View buildPickerPanel() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(10), dp(12), dp(10));
        box.setBackgroundColor(0xE6050505);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView title = panelTitle(getString(R.string.viz_picker_title));
        header.addView(title, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        TextView close = modeButton(getString(R.string.viz_close_picker));
        close.setTextColor(Themes.accentColor(this));
        close.setOnClickListener(v -> closePanels());
        header.addView(close, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        box.addView(header, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        pickerScroll = new ScrollView(this);
        pickerScroll.setVerticalScrollBarEnabled(true);
        LinearLayout grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);

        DisplayMetrics dm = getResources().getDisplayMetrics();
        int widthDp = Math.round(dm.widthPixels / dm.density);
        int columns = Math.max(2, Math.min(5, widthDp / 170));

        VizMode[] modesList = VizMode.values();
        modeButtons = new TextView[VizMode.maxId() + 1];
        int index = 0;
        LinearLayout row = null;
        for (VizMode modeDef : modesList) {
            if (index % columns == 0) {
                row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setBaselineAligned(false);
                grid.addView(row, new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT));
            }
            String label = getString(modeDef.labelRes);
            if (modeDef.usesAnchorPalette()) {
                label = getString(R.string.viz_mode_anchor_palette, label);
            }
            TextView b = pickerButton(label);
            final VizMode def = modeDef;
            b.setOnClickListener(v -> selectMode(def));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            row.addView(b, lp);
            modeButtons[modeDef.id] = b;
            index++;
        }
        if (row != null && index % columns != 0) {
            for (int i = index % columns; i < columns; i++) {
                View spacer = new View(this);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(1), 1f);
                lp.setMargins(dp(3), dp(3), dp(3), dp(3));
                row.addView(spacer, lp);
            }
        }
        pickerScroll.addView(grid, new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT));
        box.addView(pickerScroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        return box;
    }

    private LinearLayout.LayoutParams iconButtonLp(boolean gap) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(48), dp(48));
        if (gap) {
            lp.setMargins(0, 0, dp(8), 0);
        }
        return lp;
    }

    private LinearLayout.LayoutParams panelButtonLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        return lp;
    }

    private TextView panelTitle(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextSize(15);
        t.setTextColor(0xFFFFFFFF);
        t.setTypeface(com.ylight.app.Fonts.bold(this));
        t.setPadding(dp(4), dp(2), dp(4), dp(10));
        t.setSingleLine(true);
        return t;
    }

    private ImageView iconButton(int drawableRes, int descriptionRes,
                                 View.OnClickListener listener) {
        ImageView icon = new ImageView(this);
        icon.setImageResource(drawableRes);
        icon.setContentDescription(getString(descriptionRes));
        icon.setPadding(dp(11), dp(11), dp(11), dp(11));
        GradientDrawable bg = new GradientDrawable();
        bg.setShape(GradientDrawable.OVAL);
        bg.setColor(0x66000000);
        icon.setBackground(bg);
        icon.setOnClickListener(listener);
        return icon;
    }

    private void onScreenTap() {
        if (isPanelVisible()) {
            closePanels();
        } else if (iconBar.getVisibility() == View.VISIBLE) {
            iconBar.setVisibility(View.GONE);
        } else {
            iconBar.setVisibility(View.VISIBLE);
        }
    }

    private boolean isPanelVisible() {
        return settingsPanel.getVisibility() == View.VISIBLE
                || pickerPanel.getVisibility() == View.VISIBLE;
    }

    private void showSettings() {
        updateSettingsPanel();
        pickerPanel.setVisibility(View.GONE);
        iconBar.setVisibility(View.GONE);
        settingsPanel.setVisibility(View.VISIBLE);
    }

    private void showPicker() {
        updateModeButtons();
        settingsPanel.setVisibility(View.GONE);
        iconBar.setVisibility(View.GONE);
        pickerPanel.setVisibility(View.VISIBLE);
        scrollActiveModeIntoView();
    }

    private void closePanels() {
        settingsPanel.setVisibility(View.GONE);
        pickerPanel.setVisibility(View.GONE);
        iconBar.setVisibility(View.GONE);
    }

    @Override
    public void onBackPressed() {
        if (isPanelVisible()) {
            closePanels();
        } else if (iconBar.getVisibility() == View.VISIBLE) {
            iconBar.setVisibility(View.GONE);
        } else {
            super.onBackPressed();
        }
    }

    private TextView modeButton(String text) {
        TextView b = new TextView(this);
        b.setText(text);
        b.setTextSize(11);
        b.setTextColor(0xFFE8E8E8);
        b.setPadding(dp(10), dp(7), dp(10), dp(7));
        b.setBackgroundColor(0x66000000);
        b.setSingleLine(true);
        return b;
    }

    private TextView pickerButton(String text) {
        TextView b = modeButton(text);
        b.setSingleLine(false);
        b.setMaxLines(2);
        b.setEllipsize(TextUtils.TruncateAt.END);
        b.setGravity(Gravity.CENTER);
        b.setMinHeight(dp(40));
        b.setPadding(dp(8), dp(6), dp(8), dp(6));
        return b;
    }

    private String bloomLabel() {
        return getString(spectrumRenderer.settings().bloom
                ? R.string.viz_bloom_on : R.string.viz_bloom_off);
    }

    private String paletteLabel() {
        VizMode currentMode = VizMode.byId(spectrumRenderer.settings().mode);
        if (currentMode.isPaletteSeedMode()) {
            return getString(R.string.viz_palette_random);
        }
        VizSettings settings = spectrumRenderer.settings();
        int palette = Math.max(0, Math.min(
                SpectrumRenderer.PALETTE_NAMES.length - 1, settings.palette));
        return getString(R.string.viz_palette) + ": "
                + SpectrumRenderer.PALETTE_NAMES[palette];
    }

    private String styleLabel() {
        VizSettings settings = spectrumRenderer.settings();
        VizMode current = VizMode.byId(settings.mode);
        return getString(R.string.viz_classic_style) + ": "
                + current.styleName(settings.styleOf(current));
    }

    /** Shows only the options the current visualizer supports. */
    private void updateSettingsPanel() {
        VizMode current = VizMode.byId(spectrumRenderer.settings().mode);
        paletteButton.setText(current.isSeedMode()
                ? getString(R.string.viz_reseed) : paletteLabel());
        paletteButton.setVisibility(current.supportsPalette()
                || current.isSeedMode() || current.isPaletteSeedMode()
                ? View.VISIBLE : View.GONE);
        styleButton.setText(styleLabel());
        styleButton.setVisibility(current.hasStyles()
                ? View.VISIBLE : View.GONE);
        bloomButton.setText(bloomLabel());
    }

    private void selectMode(VizMode modeDef) {
        spectrumRenderer.settings().setMode(modeDef.id);
        updateModeButtons();
        updateSettingsPanel();
        glView.requestRender();
    }

    /** Horizontal fullscreen swipe: next/previous picker visualizer. */
    private void cycleVisualizer(boolean forward) {
        VizMode[] all = VizMode.values();
        int n = all.length;
        int currentId = spectrumRenderer.settings().mode;
        int idx = 0;
        for (int i = 0; i < n; i++) {
            if (all[i].id == currentId) {
                idx = i;
                break;
            }
        }
        idx = forward ? (idx + 1) % n : (idx + n - 1) % n;
        VizMode candidate = all[idx];
        closePanels();
        selectMode(candidate);
    }

    /** Vertical fullscreen swipe / palette button: cycle palette or reseed. */
    private void cyclePalette(boolean forward) {
        VizSettings settings = spectrumRenderer.settings();
        VizMode current = VizMode.byId(settings.mode);
        if (current.isSeedMode() || current.isPaletteSeedMode()) {
            glView.queueEvent(() -> spectrumRenderer.reseedIndexedPalette(current));
        } else if (current.supportsPalette()) {
            if (forward) {
                settings.nextPalette();
            } else {
                settings.previousPalette();
            }
        } else {
            return;
        }
        updateSettingsPanel();
        glView.requestRender();
    }

    private void scrollActiveModeIntoView() {
        TextView active = modeButtons[spectrumRenderer.settings().mode];
        if (active == null) {
            return;
        }
        pickerScroll.post(() -> {
            int y = active.getTop();
            View parent = (View) active.getParent();
            if (parent != null) {
                y += parent.getTop();
            }
            pickerScroll.smoothScrollTo(0, Math.max(0, y - dp(24)));
        });
    }

    private void updateModeButtons() {
        int accent = Themes.accentColor(this);
        int activeBg = (accent & 0x00FFFFFF) | 0x44000000;
        for (int i = 0; i < modeButtons.length; i++) {
            TextView b = modeButtons[i];
            if (b == null) {
                continue;
            }
            boolean active = i == spectrumRenderer.settings().mode;
            b.setTextColor(active ? accent : 0xFFE8E8E8);
            b.setTypeface(active
                    ? com.ylight.app.Fonts.bold(this)
                    : com.ylight.app.Fonts.regular(this));
            b.setBackgroundColor(active ? activeBg : 0x66000000);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void hideSystemBars() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
                controller.hide(WindowInsets.Type.statusBars()
                        | WindowInsets.Type.navigationBars());
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        PlaybackService.addListener(this);
        refreshTitle();
    }

    @Override
    protected void onStop() {
        PlaybackService.removeListener(this);
        super.onStop();
    }

    @Override
    protected void onResume() {
        super.onResume();
        glView.onResume();
        hideSystemBars();
        // App theme/accent may have changed while paused: the
        // accent-derived palette regenerates from the new accent.
        spectrumRenderer.setAccent(Themes.accentColor(this));
        updateModeButtons();
        updateSettingsPanel();
        spectrumSource.ensure();
        glView.requestRender();
        main.post(renderTick);
    }

    @Override
    protected void onPause() {
        main.removeCallbacks(renderTick);
        glView.onPause();
        spectrumSource.release();
        super.onPause();
    }

    @Override
    public void onChanged() {
        refreshTitle();
        spectrumSource.ensure();
        if (!spectrumRenderer.isIdle()) {
            glView.requestRender();
        }
    }

    private void refreshTitle() {
        String title = PlaybackService.currentTitle();
        titleView.setText(title != null && !"null".equals(title) ? title : "");
    }
}
