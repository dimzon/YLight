package com.ylight.app.player;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
 * starts clean (artwork title only): tapping it shows two icon
 * buttons - visualizer settings and exit fullscreen. The settings
 * icon opens the OSD panel with the visualizer list plus only the
 * options the current visualizer supports (global accent palette,
 * classic Winamp style, bloom). Tap again outside the panel, the
 * "close visualizer settings" button, or Back dismisses OSD layers
 * one by one; Back on the clean screen leaves the visualizer.
 * Data comes from SpectrumSource (PCM tap in the playback sink, HAL
 * Visualizer as fallback).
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
            glView.requestRender();
            main.postDelayed(this, spectrumRenderer.isIdle() ? 250 : 16);
        }
    };

    private LinearLayout iconBar;
    private ScrollView settingsPanel;
    private TextView[] modeButtons;
    private TextView paletteButton;
    private TextView styleButton;
    private TextView bloomButton;

    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.ylight.app.AppWiring.init(this);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setStatusBarColor(Themes.statusBarColor(this));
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
        glView.setOnTouchListener((v, e) -> {
            if (e.getAction() == MotionEvent.ACTION_DOWN) {
                onScreenTap();
                return true;
            }
            return false;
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

        // Two-icon OSD bar, hidden until the screen is tapped.
        iconBar = new LinearLayout(this);
        iconBar.setOrientation(LinearLayout.HORIZONTAL);
        ImageView settingsIcon = iconButton(R.drawable.ic_tab_settings,
                R.string.viz_settings, v -> showSettings());
        LinearLayout.LayoutParams settingsIconLp =
                new LinearLayout.LayoutParams(dp(48), dp(48));
        settingsIconLp.setMargins(0, 0, dp(8), 0);
        iconBar.addView(settingsIcon, settingsIconLp);
        ImageView exitIcon = iconButton(R.drawable.ic_fullscreen_exit,
                R.string.viz_exit_fullscreen, v -> finish());
        iconBar.addView(exitIcon,
                new LinearLayout.LayoutParams(dp(48), dp(48)));
        FrameLayout.LayoutParams iconBarLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.TOP | Gravity.END);
        iconBarLp.setMargins(0, dp(12), dp(12), 0);
        iconBar.setVisibility(View.GONE);
        root.addView(iconBar, iconBarLp);

        // Settings OSD: visualizer list plus the options supported
        // by the current visualizer. Hidden until opened.
        LinearLayout panelBox = new LinearLayout(this);
        panelBox.setOrientation(LinearLayout.VERTICAL);
        panelBox.setPadding(dp(10), dp(10), dp(10), dp(10));
        panelBox.setBackgroundColor(0xCC050505);
        VizMode[] modesList = VizMode.values();
        modeButtons = new TextView[modesList.length];
        for (VizMode modeDef : modesList) {
            String label = getString(modeDef.labelRes);
            if (modeDef.usesAnchorPalette()) {
                label = getString(R.string.viz_mode_anchor_palette, label);
            }
            TextView b = modeButton(label);
            b.setOnClickListener(v -> selectMode(modeDef));
            LinearLayout.LayoutParams lp = panelButtonLp();
            lp.bottomMargin = dp(6);
            panelBox.addView(b, lp);
            modeButtons[modeDef.id] = b;
        }
        paletteButton = modeButton(paletteLabel());
        paletteButton.setOnClickListener(v -> {
            VizSettings settings = spectrumRenderer.settings();
            VizMode current = VizMode.byId(settings.mode);
            if (current.isSeedMode() || current.isPaletteSeedMode()) {
                glView.queueEvent(() -> spectrumRenderer.reseedIndexedPalette(current));
            } else {
                int count = SpectrumRenderer.PALETTE_NAMES.length;
                if (settings.palette == count - 1) {
                    spectrumRenderer.randomizePalette();
                } else {
                    settings.setPalette((settings.palette + 1) % count);
                }
            }
            updateSettingsPanel();
            glView.requestRender();
        });
        panelBox.addView(paletteButton, panelButtonLp());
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
        panelBox.addView(styleButton, panelButtonLp());
        bloomButton = modeButton(bloomLabel());
        bloomButton.setOnClickListener(v -> {
            VizSettings settings = spectrumRenderer.settings();
            settings.setBloom(!settings.bloom);
            bloomButton.setText(bloomLabel());
            glView.requestRender();
        });
        panelBox.addView(bloomButton, panelButtonLp());
        TextView closeButton = modeButton(
                getString(R.string.viz_close_settings));
        closeButton.setTextColor(Themes.accentColor(this));
        closeButton.setOnClickListener(v -> closeSettings());
        LinearLayout.LayoutParams closeLp = panelButtonLp();
        closeLp.topMargin = dp(10);
        panelBox.addView(closeButton, closeLp);

        settingsPanel = new ScrollView(this);
        settingsPanel.setVerticalScrollBarEnabled(false);
        settingsPanel.addView(panelBox);
        FrameLayout.LayoutParams panelLp = new FrameLayout.LayoutParams(
                dp(210), FrameLayout.LayoutParams.MATCH_PARENT,
                Gravity.END);
        settingsPanel.setVisibility(View.GONE);
        root.addView(settingsPanel, panelLp);

        setContentView(root);
        hideSystemBars();
        refreshTitle();
        updateModeButtons();
        updateSettingsPanel();
    }

    private LinearLayout.LayoutParams panelButtonLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(6);
        return lp;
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
        if (settingsPanel.getVisibility() == View.VISIBLE) {
            closeSettings();
        } else if (iconBar.getVisibility() == View.VISIBLE) {
            iconBar.setVisibility(View.GONE);
        } else {
            iconBar.setVisibility(View.VISIBLE);
        }
    }

    private void showSettings() {
        updateSettingsPanel();
        iconBar.setVisibility(View.GONE);
        settingsPanel.setVisibility(View.VISIBLE);
    }

    private void closeSettings() {
        settingsPanel.setVisibility(View.GONE);
        iconBar.setVisibility(View.GONE);
    }

    @Override
    public void onBackPressed() {
        if (settingsPanel.getVisibility() == View.VISIBLE) {
            closeSettings();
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
        b.setPadding(dp(10), dp(5), dp(10), dp(5));
        b.setBackgroundColor(0x66000000);
        b.setSingleLine(true);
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

    private void updateModeButtons() {
        int accent = Themes.accentColor(this);
        for (int i = 0; i < modeButtons.length; i++) {
            boolean active = i == spectrumRenderer.settings().mode;
            modeButtons[i].setTextColor(active ? accent : 0xFFE8E8E8);
            modeButtons[i].setTypeface(active
                    ? com.ylight.app.Fonts.bold(this) : com.ylight.app.Fonts.regular(this));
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
        spectrumSource.ensure();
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
    }

    private void refreshTitle() {
        String title = PlaybackService.currentTitle();
        titleView.setText(title != null && !"null".equals(title) ? title : "");
    }
}
