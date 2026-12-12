package com.ylight.app.player;

import android.app.Activity;
import android.graphics.Typeface;
import android.media.audiofx.Visualizer;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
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

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Fullscreen OpenGL audio visualizer with five views (spectrum
 * curve, spectrogram, waterfall, oscilloscope, VU meters) and
 * switchable color themes, ported from the open-source JUCE
 * SpectrumAnalyzer plugin's feature set. Fed by the real playback
 * audio: primarily the PCM tap processor in the playback sink,
 * with android.media.audiofx.Visualizer as fallback. Tap anywhere
 * (outside the side buttons) to leave.
 */
public final class VisualizerActivity extends Activity
        implements PlaybackService.Listener {

    private static final String TAG = "VisualizerActivity";
    private static final int BARS = SpectrumAudioProcessor.BARS;

    private GLSurfaceView glView;
    private TextView titleView;
    private SpectrumRenderer spectrumRenderer;
    private final TextView[] modeButtons = new TextView[6];
    private TextView themeButton;

    private final Object vizLock = new Object();
    private Visualizer visualizer;
    private int visualizerSession = -1;
    private byte[] fft;
    private float peakRef = 1f;
    private final float[] scratch = new float[BARS];
    private final float[] waveScratch = new float[2048];
    private final float[] vuScratch = new float[4];

    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(Themes.wrap(base));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(Themes.accentThemeRes(this));
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0xFF0A100E);

        spectrumRenderer = new SpectrumRenderer(Themes.accentColor(this));
        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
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

        // Side toolbar: view modes + color theme.
        LinearLayout modes = new LinearLayout(this);
        modes.setOrientation(LinearLayout.VERTICAL);
        modes.setGravity(Gravity.CENTER_VERTICAL);
        int[] labelRes = {
                R.string.viz_mode_bars,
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
                    (spectrumRenderer.theme + 1) % spectrumRenderer.THEME_NAMES.length;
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
        updateModeButtons();
    }

    private void updateModeButtons() {
        int accent = Themes.accentColor(this);
        for (int i = 0; i < modeButtons.length; i++) {
            boolean active = i == spectrumRenderer.mode;
            modeButtons[i].setTextColor(active ? accent : 0xFFE8E8E8);
            modeButtons[i].setTypeface(active
                    ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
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
        ensureVisualizer();
    }

    @Override
    protected void onPause() {
        glView.onPause();
        releaseVisualizer();
        super.onPause();
    }

    @Override
    public void onChanged() {
        refreshTitle();
        ensureVisualizer();
    }

    private void refreshTitle() {
        String title = PlaybackService.currentTitle();
        titleView.setText(title != null && !"null".equals(title) ? title : "");
    }

    /** (Re)creates the HAL Visualizer when the audio session changes. */
    private void ensureVisualizer() {
        if (PlaybackService.spectrumUpdatedMs() > 0) {
            return; // PCM tap works; do not fight the broken HAL.
        }
        synchronized (vizLock) {
            int session = PlaybackService.audioSessionId();
            if (visualizer != null && session == visualizerSession) {
                return;
            }
            releaseVisualizerLocked();
            try {
                visualizer = createVisualizer(session);
                visualizerSession = session;
            } catch (Exception e) {
                try {
                    visualizer = createVisualizer(0);
                    visualizerSession = 0;
                } catch (Exception e2) {
                    Log.w(TAG, "visualizer unavailable: " + e2);
                    visualizer = null;
                    visualizerSession = -1;
                }
            }
        }
    }

    private Visualizer createVisualizer(int session) throws Exception {
        Visualizer viz = new Visualizer(session);
        try {
            int[] range = viz.getCaptureSizeRange();
            int size = Math.min(range[1], 1024);
            if (size < range[0]) {
                size = range[0];
            }
            viz.setCaptureSize(size);
            fft = new byte[size];
        } catch (Exception e) {
            fft = new byte[512];
        }
        viz.setEnabled(true);
        return viz;
    }

    private void releaseVisualizer() {
        synchronized (vizLock) {
            releaseVisualizerLocked();
        }
    }

    private void releaseVisualizerLocked() {
        if (visualizer != null) {
            try {
                visualizer.setEnabled(false);
            } catch (Exception ignored) {
            }
            try {
                visualizer.release();
            } catch (Exception ignored) {
            }
            visualizer = null;
            visualizerSession = -1;
        }
    }

    /** Fills out[0..BARS) with normalized log-band magnitudes. */
    private void fillLevels(float[] out) {
        // Primary source: the PCM tap in the playback sink (works on
        // devices whose audiofx HAL refuses the Visualizer engine).
        long updated = PlaybackService.spectrumUpdatedMs();
        if (updated > 0 && SystemClock.elapsedRealtime() - updated < 600
                && PlaybackService.copySpectrumLevels(scratch)) {
            System.arraycopy(scratch, 0, out, 0, BARS);
            return;
        }
        synchronized (vizLock) {
            if (visualizer == null || fft == null) {
                decay(out);
                return;
            }
            try {
                if (visualizer.getFft(fft) != Visualizer.SUCCESS) {
                    decay(out);
                    return;
                }
            } catch (Exception e) {
                decay(out);
                return;
            }
            int srMilli = visualizer.getSamplingRate();
            float sampleRate = srMilli > 200_000 ? srMilli / 1000f : srMilli;
            if (sampleRate < 1000f) {
                sampleRate = 44100f;
            }
            int bins = fft.length / 2 - 1;
            float freqPerBin = sampleRate / fft.length;
            float maxAvg = 0f;
            for (int b = 0; b < BARS; b++) {
                double f0 = 30.0 * Math.pow(400.0, (double) b / BARS);
                double f1 = 30.0 * Math.pow(400.0, (double) (b + 1) / BARS);
                int lo = Math.max(1, (int) (f0 / freqPerBin));
                int hi = Math.min(bins - 1, (int) (f1 / freqPerBin));
                if (hi < lo) {
                    hi = lo;
                }
                double sum = 0;
                int n = 0;
                for (int i = lo; i <= hi; i++) {
                    double re = fft[2 * i];
                    double im = fft[2 * i + 1];
                    sum += Math.sqrt(re * re + im * im);
                    n++;
                }
                float avg = n > 0 ? (float) (sum / n) : 0f;
                scratch[b] = avg;
                if (avg > maxAvg) {
                    maxAvg = avg;
                }
            }
            peakRef = Math.max(peakRef * 0.97f, Math.max(maxAvg, 1f));
            float ref = peakRef * 1.4f;
            for (int b = 0; b < BARS; b++) {
                float v = scratch[b] / ref;
                if (v > 1f) {
                    v = 1f;
                }
                out[b] = (float) Math.pow(v, 0.65);
            }
        }
    }

    private static void decay(float[] out) {
        for (int i = 0; i < out.length; i++) {
            out[i] *= 0.9f;
        }
    }

    private final class SpectrumRenderer implements GLSurfaceView.Renderer {
        static final int MODE_BARS = 0;
        static final int MODE_CURVE = 1;
        static final int MODE_SPECTRO = 2;
        static final int MODE_WATERFALL = 3;
        static final int MODE_WAVEFORM = 4;
        static final int MODE_VU = 5;

        final String[] THEME_NAMES = {
                "MIDNIGHT", "PHOSPHOR", "EMBER", "VAPOR", "ARCTIC"};
        private final int[][] PALETTES = {
                {0x0B1026, 0x274B9F, 0x37E0FF},
                {0x03150A, 0x0A7A33, 0x7DFF9A},
                {0x160503, 0x9A2408, 0xFFB347},
                {0x12051F, 0x7B2FF7, 0xFF5FD2},
                {0x04121A, 0x1F7A8C, 0xC8F4FF}};
        private final float[] ZONE_GREEN = {0.12f, 0.85f, 0.35f};
        private final float[] ZONE_YELLOW = {0.95f, 0.80f, 0.15f};
        private final float[] ZONE_RED = {0.92f, 0.22f, 0.18f};

        private static final String VERT =
                "attribute vec2 aPos;\n"
                        + "attribute vec4 aCol;\n"
                        + "varying vec4 vCol;\n"
                        + "void main(){ vCol=aCol; gl_Position=vec4(aPos,0.0,1.0); }\n";
        private static final String FRAG =
                "precision mediump float;\n"
                        + "varying vec4 vCol;\n"
                        + "void main(){ gl_FragColor=vCol; }\n";
        private static final String VERT_TEX =
                "attribute vec2 aPos;\n"
                        + "attribute vec2 aUv;\n"
                        + "varying vec2 vUv;\n"
                        + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";
        private static final String FRAG_TEX =
                "precision mediump float;\n"
                        + "varying vec2 vUv;\n"
                        + "uniform sampler2D uTex;\n"
                        + "void main(){ gl_FragColor=texture2D(uTex,vUv); }\n";

        private static final int STRIDE = 6;
        private static final int HIST_W = 512;
        private static final int HIST_H = 64;
        private static final int FALL_K = 64;
        private static final int MAX_VERTS = 80000;

        volatile int mode = MODE_BARS;
        volatile int theme;

        private int lastTheme = -1;
        private final float[][] stops = new float[3][3];
        private final byte[] lut = new byte[256 * 4];
        private final float[] grad = new float[3];
        private final float[] gradB = new float[3];
        private final float[] colLow = new float[4];
        private final float[] colHigh = new float[4];

        SpectrumRenderer(int accent) {
            float r = ((accent >> 16) & 0xFF) / 255f;
            float g = ((accent >> 8) & 0xFF) / 255f;
            float b = (accent & 0xFF) / 255f;
            colLow[0] = r * 0.45f;
            colLow[1] = g * 0.45f;
            colLow[2] = b * 0.45f;
            colLow[3] = 1f;
            colHigh[0] = r + (1f - r) * 0.45f;
            colHigh[1] = g + (1f - g) * 0.45f;
            colHigh[2] = b + (1f - b) * 0.45f;
            colHigh[3] = 1f;
        }

        private final float[] smooth = new float[BARS];
        private final float[] peaks = new float[BARS];
        private final float[] target = new float[BARS];
        private final float[] curvePts = new float[(BARS - 1) * 4 + 1];

        private final float[] hist = new float[BARS * HIST_W];
        private long histCount;
        private long lastHistUpd;

        private final float[] vuDispPeak = {-60f, -60f};
        private final float[] vuDispRms = {-60f, -60f};
        private final float[] vuTarget = new float[4];

        private final float[] verts = new float[MAX_VERTS * STRIDE];
        private final FloatBuffer buffer = ByteBuffer
                .allocateDirect(MAX_VERTS * STRIDE * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        private final ByteBuffer texData = ByteBuffer
                .allocateDirect(HIST_W * HIST_H * 4)
                .order(ByteOrder.nativeOrder());
        private final byte[] texArr = new byte[HIST_W * HIST_H * 4];

        private int progColor;
        private int progTex;
        private int aPosC = -1;
        private int aColC = -1;
        private int aPosT = -1;
        private int aUvT = -1;
        private int uTexLoc = -1;
        private int vbo;
        private int texVbo;
        private int ibo;
        private int texId;
        private int waterfallIndexCount;

        private int compile(int type, String src) {
            int shader = GLES20.glCreateShader(type);
            GLES20.glShaderSource(shader, src);
            GLES20.glCompileShader(shader);
            int[] ok = new int[1];
            GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, ok, 0);
            if (ok[0] == 0) {
                Log.w(TAG, "shader compile failed: "
                        + GLES20.glGetShaderInfoLog(shader));
                GLES20.glDeleteShader(shader);
                return 0;
            }
            return shader;
        }

        private int linkProgram(String vertSrc, String fragSrc) {
            int vert = compile(GLES20.GL_VERTEX_SHADER, vertSrc);
            int frag = compile(GLES20.GL_FRAGMENT_SHADER, fragSrc);
            int prog = 0;
            if (vert != 0 && frag != 0) {
                prog = GLES20.glCreateProgram();
                GLES20.glAttachShader(prog, vert);
                GLES20.glAttachShader(prog, frag);
                GLES20.glLinkProgram(prog);
                int[] ok = new int[1];
                GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, ok, 0);
                if (ok[0] == 0) {
                    Log.w(TAG, "program link failed: "
                            + GLES20.glGetProgramInfoLog(prog));
                    GLES20.glDeleteProgram(prog);
                    prog = 0;
                }
            }
            if (vert != 0) {
                GLES20.glDeleteShader(vert);
            }
            if (frag != 0) {
                GLES20.glDeleteShader(frag);
            }
            return prog;
        }

        @Override
        public void onSurfaceCreated(GL10 gl, EGLConfig config) {
            progColor = linkProgram(VERT, FRAG);
            if (progColor != 0) {
                aPosC = GLES20.glGetAttribLocation(progColor, "aPos");
                aColC = GLES20.glGetAttribLocation(progColor, "aCol");
            }
            progTex = linkProgram(VERT_TEX, FRAG_TEX);
            if (progTex != 0) {
                aPosT = GLES20.glGetAttribLocation(progTex, "aPos");
                aUvT = GLES20.glGetAttribLocation(progTex, "aUv");
                uTexLoc = GLES20.glGetUniformLocation(progTex, "uTex");
            }
            int[] ids = new int[3];
            GLES20.glGenBuffers(3, ids, 0);
            vbo = ids[0];
            texVbo = ids[1];
            ibo = ids[2];

            // Static fullscreen quad for the spectrogram texture.
            float[] quad = {
                    -1f, -1f, 0f, 0f,
                    1f, -1f, 1f, 0f,
                    1f, 1f, 1f, 1f,
                    -1f, -1f, 0f, 0f,
                    1f, 1f, 1f, 1f,
                    -1f, 1f, 0f, 1f};
            FloatBuffer quadBuf = ByteBuffer.allocateDirect(quad.length * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
            quadBuf.put(quad);
            quadBuf.position(0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4, quadBuf,
                    GLES20.GL_STATIC_DRAW);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

            // Waterfall indices (static grid topology).
            int idxCount = (FALL_K - 1) * (BARS - 1) * 6;
            short[] indices = new short[idxCount];
            int ii = 0;
            for (int k = 0; k < FALL_K - 1; k++) {
                for (int f = 0; f < BARS - 1; f++) {
                    int a = k * BARS + f;
                    int b = a + BARS;
                    indices[ii++] = (short) a;
                    indices[ii++] = (short) b;
                    indices[ii++] = (short) (a + 1);
                    indices[ii++] = (short) (b);
                    indices[ii++] = (short) (b + 1);
                    indices[ii++] = (short) (a + 1);
                }
            }
            waterfallIndexCount = idxCount;
            ShortBuffer idxBuf = ByteBuffer.allocateDirect(idxCount * 2)
                    .order(ByteOrder.nativeOrder()).asShortBuffer();
            idxBuf.put(indices);
            idxBuf.position(0);
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
            GLES20.glBufferData(GLES20.GL_ELEMENT_ARRAY_BUFFER, idxCount * 2, idxBuf,
                    GLES20.GL_STATIC_DRAW);
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);

            // Spectrogram texture storage.
            int[] texIds = new int[1];
            GLES20.glGenTextures(1, texIds, 0);
            texId = texIds[0];
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            texData.position(0);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                    HIST_W, HIST_H, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        }

        @Override
        public void onSurfaceChanged(GL10 gl, int width, int height) {
            GLES20.glViewport(0, 0, width, height);
        }

        private void buildStops() {
            int[] pal = PALETTES[theme % PALETTES.length];
            for (int s = 0; s < 3; s++) {
                stops[s][0] = ((pal[s] >> 16) & 0xFF) / 255f;
                stops[s][1] = ((pal[s] >> 8) & 0xFF) / 255f;
                stops[s][2] = (pal[s] & 0xFF) / 255f;
            }
            for (int i = 0; i < 256; i++) {
                gradient(i / 255f, grad);
                lut[i * 4] = (byte) (grad[0] * 255f);
                lut[i * 4 + 1] = (byte) (grad[1] * 255f);
                lut[i * 4 + 2] = (byte) (grad[2] * 255f);
                lut[i * 4 + 3] = (byte) 0xFF;
            }
        }

        private void gradient(float t, float[] out) {
            float c = t < 0f ? 0f : t > 1f ? 1f : t;
            float[] a;
            float[] b;
            float f;
            if (c < 0.5f) {
                a = stops[0];
                b = stops[1];
                f = c * 2f;
            } else {
                a = stops[1];
                b = stops[2];
                f = (c - 0.5f) * 2f;
            }
            out[0] = a[0] + (b[0] - a[0]) * f;
            out[1] = a[1] + (b[1] - a[1]) * f;
            out[2] = a[2] + (b[2] - a[2]) * f;
        }

        private void pushHist(float[] levels) {
            int col = (int) (histCount % HIST_W);
            for (int f = 0; f < BARS; f++) {
                hist[f * HIST_W + col] = levels[f];
            }
            histCount++;
        }

        private float histAt(int freq, long frame) {
            if (frame < 0) {
                return 0f;
            }
            int col = (int) (frame % HIST_W);
            return hist[freq * HIST_W + col];
        }

        private void rebuildTex() {
            for (int f = 0; f < HIST_H; f++) {
                for (int t = 0; t < HIST_W; t++) {
                    float lvl = f < BARS ? hist[f * HIST_W + t] : 0f;
                    int idx = (int) (clamp01(lvl) * 255.99f);
                    int o = (f * HIST_W + t) * 4;
                    texArr[o] = lut[idx * 4];
                    texArr[o + 1] = lut[idx * 4 + 1];
                    texArr[o + 2] = lut[idx * 4 + 2];
                    texArr[o + 3] = lut[idx * 4 + 3];
                }
            }
            texData.clear();
            texData.put(texArr);
            texData.position(0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
            GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, HIST_W, HIST_H,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        }

        private float clamp01(float v) {
            return v < 0f ? 0f : v > 1f ? 1f : v;
        }

        @Override
        public void onDrawFrame(GL10 gl) {
            if (theme != lastTheme) {
                buildStops();
                lastTheme = theme;
            }
            GLES20.glClearColor(stops[0][0], stops[0][1], stops[0][2], 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            int m = mode;
            if (m == MODE_SPECTRO) {
                if (progTex == 0) {
                    return;
                }
            } else if (progColor == 0) {
                return;
            }
            fillLevels(target);
            long upd = PlaybackService.spectrumUpdatedMs();
            if (upd > 0 && upd != lastHistUpd) {
                pushHist(target);
                lastHistUpd = upd;
                if (m == MODE_SPECTRO) {
                    rebuildTex();
                }
            }
            for (int i = 0; i < BARS; i++) {
                smooth[i] += (target[i] > smooth[i] ? 0.45f : 0.16f)
                        * (target[i] - smooth[i]);
                if (target[i] > peaks[i]) {
                    peaks[i] = target[i];
                } else {
                    peaks[i] *= 0.985f;
                }
            }
            switch (m) {
                case MODE_SPECTRO:
                    drawSpectro();
                    break;
                case MODE_WATERFALL:
                    drawWaterfall();
                    break;
                case MODE_WAVEFORM:
                    drawWaveform();
                    break;
                case MODE_VU:
                    drawVu();
                    break;
                case MODE_BARS:
                    drawBars();
                    break;
                default:
                    drawCurve();
                    break;
            }
        }

        private void drawColored(int vi, int indexCount) {
            buffer.position(0);
            buffer.put(verts, 0, vi);
            buffer.position(0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, vi * 4, buffer,
                    GLES20.GL_DYNAMIC_DRAW);
            int stride = STRIDE * 4;
            GLES20.glEnableVertexAttribArray(aPosC);
            GLES20.glVertexAttribPointer(aPosC, 2, GLES20.GL_FLOAT, false, stride, 0);
            GLES20.glEnableVertexAttribArray(aColC);
            GLES20.glVertexAttribPointer(aColC, 4, GLES20.GL_FLOAT, false, stride, 8);
            GLES20.glUseProgram(progColor);
            if (indexCount > 0) {
                GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
                GLES20.glDrawElements(GLES20.GL_TRIANGLES, indexCount,
                        GLES20.GL_UNSIGNED_SHORT, 0);
                GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);
            } else {
                GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vi / STRIDE);
            }
            GLES20.glDisableVertexAttribArray(aPosC);
            GLES20.glDisableVertexAttribArray(aColC);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
            GLES20.glUseProgram(0);
        }

        private int quad(int vi, float x0, float y0, float x1, float y1,
                         float r0, float g0, float b0, float a0,
                         float r1, float g1, float b1, float a1) {
            verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            verts[vi++] = x0; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            return vi;
        }

        private void drawBars() {
            float x0All = -0.94f;
            float step = 1.88f / BARS;
            float baseY = -0.78f;
            float maxH = 1.42f;
            int vi = 0;
            for (int i = 0; i < BARS; i++) {
                float h = Math.max(smooth[i] * maxH, 0.012f);
                float x0 = x0All + i * step + step * 0.09f;
                float x1 = x0All + (i + 1) * step - step * 0.09f;
                float mix = smooth[i] * 0.55f;
                float tr = colHigh[0] * (1 - mix) + 1f * mix;
                float tg = colHigh[1] * (1 - mix) + 1f * mix;
                float tb = colHigh[2] * (1 - mix) + 1f * mix;
                vi = quad(vi, x0, baseY, x1, baseY + h,
                        colLow[0], colLow[1], colLow[2], 1f, tr, tg, tb, 1f);
                float ra = 0.05f + smooth[i] * 0.25f;
                vi = quad(vi, x0, baseY - h * 0.38f, x1, baseY,
                        colLow[0], colLow[1], colLow[2], ra, tr, tg, tb, ra);
                float py = baseY + peaks[i] * maxH;
                vi = quad(vi, x0, py, x1, py + 0.014f,
                        1f, 1f, 1f, 0.85f, 1f, 1f, 1f, 0.85f);
            }
            drawColored(vi, -1);
        }

        private void drawCurve() {
            int sub = 4;
            int pts = (BARS - 1) * sub + 1;
            for (int i = 0; i < pts; i++) {
                float pos = i / (float) sub;
                int idx = (int) pos;
                float frac = pos - idx;
                float p0 = smooth[Math.max(idx - 1, 0)];
                float p1 = smooth[idx];
                float p2 = smooth[Math.min(idx + 1, BARS - 1)];
                float p3 = smooth[Math.min(idx + 2, BARS - 1)];
                float v = 0.5f * (2 * p1 + (-p0 + p2) * frac
                        + (2 * p0 - 5 * p1 + 4 * p2 - p3) * frac * frac
                        + (-p0 + 3 * p1 - 3 * p2 + p3) * frac * frac * frac);
                curvePts[i] = clamp01(v);
            }
            float baseY = -0.78f;
            float maxH = 1.42f;
            gradient(0f, gradB);
            float botR = gradB[0] * 0.7f;
            float botG = gradB[1] * 0.7f;
            float botB = gradB[2] * 0.7f;
            int vi = 0;
            for (int i = 0; i < pts - 1; i++) {
                float x0 = -0.94f + 1.88f * i / (pts - 1);
                float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
                float h0 = curvePts[i];
                float h1 = curvePts[i + 1];
                gradient(h1, grad);
                vi = quad(vi, x0, baseY, x1, baseY + h1 * maxH,
                        botR, botG, botB, 1f,
                        grad[0], grad[1], grad[2], 1f);
            }
            // Bright top edge ribbon.
            for (int i = 0; i < pts - 1; i++) {
                float x0 = -0.94f + 1.88f * i / (pts - 1);
                float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
                float y0 = baseY + curvePts[i] * maxH;
                float y1 = baseY + curvePts[i + 1] * maxH;
                gradient(curvePts[i], grad);
                float r0 = grad[0] + (1f - grad[0]) * 0.5f;
                float g0 = grad[1] + (1f - grad[1]) * 0.5f;
                float b0 = grad[2] + (1f - grad[2]) * 0.5f;
                gradient(curvePts[i + 1], grad);
                float r1 = grad[0] + (1f - grad[0]) * 0.5f;
                float g1 = grad[1] + (1f - grad[1]) * 0.5f;
                float b1 = grad[2] + (1f - grad[2]) * 0.5f;
                vi = quad(vi, x0, y0 - 0.005f, x1, y1 + 0.005f,
                        r0, g0, b0, 0.85f, r1, g1, b1, 0.85f);
            }
            drawColored(vi, -1);
        }

        private void drawSpectro() {
            GLES20.glUseProgram(progTex);
            GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
            GLES20.glUniform1i(uTexLoc, 0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
            GLES20.glEnableVertexAttribArray(aPosT);
            GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
            GLES20.glEnableVertexAttribArray(aUvT);
            GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            GLES20.glDisableVertexAttribArray(aPosT);
            GLES20.glDisableVertexAttribArray(aUvT);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
            GLES20.glUseProgram(0);
        }

        private void drawWaterfall() {
            int vi = 0;
            for (int k = 0; k < FALL_K; k++) {
                long frame = histCount - 1 - k;
                float yOff = k * 0.0175f;
                float xOff = k * 0.010f;
                float sc = 1f - k * 0.005f;
                for (int f = 0; f < BARS; f++) {
                    float lvl = histAt(f, frame);
                    gradient(lvl, grad);
                    verts[vi++] = -0.92f + (f / (float) (BARS - 1)) * 1.72f + xOff;
                    verts[vi++] = -0.82f + yOff + lvl * 1.15f * sc;
                    verts[vi++] = grad[0];
                    verts[vi++] = grad[1];
                    verts[vi++] = grad[2];
                    verts[vi++] = 0.92f;
                }
            }
            drawColored(vi, waterfallIndexCount);
        }

        private void drawWaveform() {
            boolean ok = PlaybackService.copyWaveform(waveScratch);
            if (!ok) {
                Arrays.fill(waveScratch, 0f);
            }
            int n = 1024;
            float midY = 0.02f;
            int vi = 0;
            vi = quad(vi, -0.96f, midY - 0.0025f, 0.96f, midY + 0.0025f,
                    1f, 1f, 1f, 0.18f, 1f, 1f, 1f, 0.18f);
            for (int pass = 0; pass < 2; pass++) {
                float thick = pass == 0 ? 0.020f : 0.0075f;
                float alpha = pass == 0 ? 0.16f : 0.95f;
                for (int i = 0; i < n - 1; i++) {
                    float x0 = -0.96f + 1.92f * i / (n - 1);
                    float x1 = -0.96f + 1.92f * (i + 1) / (n - 1);
                    float s0 = clamp01(Math.abs(waveScratch[2 * i]));
                    float s1 = clamp01(Math.abs(waveScratch[2 * i + 2]));
                    float y0 = midY + clampUnit(waveScratch[2 * i]) * 0.66f;
                    float y1 = midY + clampUnit(waveScratch[2 * i + 2]) * 0.66f;
                    gradient(s0, grad);
                    float r0 = grad[0], g0 = grad[1], b0 = grad[2];
                    gradient(s1, grad);
                    vi = quad(vi, x0, y0 - thick, x1, y1 + thick,
                            r0, g0, b0, alpha, grad[0], grad[1], grad[2], alpha);
                }
            }
            drawColored(vi, -1);
        }

        private float clampUnit(float v) {
            return v < -1f ? -1f : v > 1f ? 1f : v;
        }

        private void drawVu() {
            long upd = PlaybackService.vuUpdatedMs();
            boolean fresh = upd > 0 && SystemClock.elapsedRealtime() - upd < 600;
            if (fresh) {
                PlaybackService.copyVuDb(vuTarget);
            } else {
                Arrays.fill(vuTarget, -60f);
            }
            for (int ch = 0; ch < 2; ch++) {
                float tRms = vuTarget[2 + ch];
                float tPeak = vuTarget[ch];
                vuDispRms[ch] += (tRms > vuDispRms[ch] ? 0.5f : 0.08f)
                        * (tRms - vuDispRms[ch]);
                vuDispPeak[ch] = Math.max(tPeak, vuDispPeak[ch] - 0.5f);
            }
            int vi = 0;
            vi = drawMeter(vi, 0.20f, vuDispPeak[0], vuDispRms[0]);
            vi = drawMeter(vi, -0.16f, vuDispPeak[1], vuDispRms[1]);
            drawColored(vi, -1);
        }

        private int drawMeter(int vi, float centerY, float peakDb, float rmsDb) {
            float x0 = -0.92f;
            float x1 = 0.45f;
            float h = 0.17f;
            float y0 = centerY - h / 2;
            float y1 = centerY + h / 2;
            vi = quad(vi, x0, y0, x1, y1,
                    0.07f, 0.07f, 0.07f, 1f, 0.07f, 0.07f, 0.07f, 1f);
            int segs = 28;
            float rmsFrac = clamp01((rmsDb + 60f) / 60f);
            for (int s = 0; s < segs; s++) {
                float segW = (x1 - x0) / segs;
                float sx0 = x0 + s * segW + segW * 0.12f;
                float sx1 = x0 + (s + 1) * segW - segW * 0.12f;
                float dbLow = -60f + 60f * s / segs;
                float[] col = dbLow < -12f ? ZONE_GREEN
                        : dbLow < -3f ? ZONE_YELLOW : ZONE_RED;
                float midFrac = (s + 0.5f) / segs;
                float a = midFrac <= rmsFrac ? 1f : 0.15f;
                vi = quad(vi, sx0, y0 + 0.012f, sx1, y1 - 0.012f,
                        col[0], col[1], col[2], a, col[0], col[1], col[2], a);
            }
            float px = x0 + (x1 - x0) * clamp01((peakDb + 60f) / 60f);
            vi = quad(vi, px - 0.004f, y0 - 0.03f, px + 0.004f, y1 + 0.03f,
                    1f, 1f, 1f, 0.95f, 1f, 1f, 1f, 0.95f);
            return vi;
        }
    }
}
