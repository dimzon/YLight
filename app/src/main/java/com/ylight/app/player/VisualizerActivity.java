package com.ylight.app.player;

import android.app.Activity;
import android.graphics.Typeface;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;

/**
 * Fullscreen OpenGL audio visualizer with switchable views
 * (bars, spectrum curve, spectrogram, waterfall, oscilloscope,
 * VU meters) and color themes. Data comes from SpectrumSource
 * (PCM tap in the playback sink, HAL Visualizer as fallback).
 * Tap anywhere outside the side buttons to leave.
 */
public final class VisualizerActivity extends Activity
        implements PlaybackService.Listener {

    private GLSurfaceView glView;
    private TextView titleView;
    private SpectrumRenderer spectrumRenderer;
    private final SpectrumSource spectrumSource = new SpectrumSource();
    private final TextView[] modeButtons = new TextView[7];
    private TextView themeButton;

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
                Themes.accentColor(this), false, spectrumSource);
        spectrumRenderer.mode = com.ylight.app.AppWiring.vizMode();
        spectrumRenderer.theme = com.ylight.app.AppWiring.vizTheme();
        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
        glView.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        glView.setRenderer(spectrumRenderer);
        glView.setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
        glView.setOnTouchListener((v, e) -> {
            if (e.getAction() == MotionEvent.ACTION_DOWN) {
                finish();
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

        LinearLayout modes = new LinearLayout(this);
        modes.setOrientation(LinearLayout.VERTICAL);
        modes.setGravity(Gravity.CENTER_VERTICAL);
        int[] labelRes = {
                R.string.viz_mode_bars, R.string.viz_mode_flame,
                R.string.viz_mode_spectrum, R.string.viz_mode_spectro,
                R.string.viz_mode_waterfall, R.string.viz_mode_waveform,
                R.string.viz_mode_vu};
        for (int i = 0; i < labelRes.length; i++) {
            TextView b = modeButton(getString(labelRes[i]));
            final int idx = i;
            b.setOnClickListener(v -> selectMode(idx));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, 0, 0, dp(6));
            modes.addView(b, lp);
            modeButtons[i] = b;
        }
        themeButton = modeButton(themeLabel());
        themeButton.setOnClickListener(v -> {
            spectrumRenderer.theme =
                    (spectrumRenderer.theme + 1) % SpectrumRenderer.THEME_NAMES.length;
            com.ylight.app.AppWiring.setVizTheme(spectrumRenderer.theme);
            themeButton.setText(themeLabel());
        });
        LinearLayout.LayoutParams themeLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        themeLp.setMargins(0, dp(10), 0, 0);
        modes.addView(themeButton, themeLp);
        FrameLayout.LayoutParams modesLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER_VERTICAL | Gravity.END);
        modesLp.setMargins(0, 0, dp(10), 0);
        root.addView(modes, modesLp);

        TextView hint = new TextView(this);
        hint.setText(R.string.player_visualizer_hint);
        hint.setTextColor(0xB3FFFFFF);
        hint.setTextSize(12);
        hint.setShadowLayer(4, 0, 1, 0xFF000000);
        FrameLayout.LayoutParams hintLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        hintLp.setMargins(0, 0, 0, dp(22));
        root.addView(hint, hintLp);

        setContentView(root);
        hideSystemBars();
        refreshTitle();
        updateModeButtons();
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

    private String themeLabel() {
        return getString(R.string.settings_theme) + ": "
                + spectrumRenderer.THEME_NAMES[spectrumRenderer.theme];
    }

    private void selectMode(int mode) {
        spectrumRenderer.mode = mode;
        com.ylight.app.AppWiring.setVizMode(mode);
        updateModeButtons();
    }

    private void updateModeButtons() {
        int accent = Themes.accentColor(this);
        for (int i = 0; i < modeButtons.length; i++) {
            boolean active = i == spectrumRenderer.mode;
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
        spectrumSource.ensure();
    }

    @Override
    protected void onPause() {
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
