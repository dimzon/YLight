package com.ylight.app.player;

import android.app.Activity;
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
import android.widget.TextView;

import com.ylight.app.R;
import com.ylight.app.Themes;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Fullscreen OpenGL spectrum visualizer fed by the real playback
 * audio: primarily the PCM tap processor in the playback sink
 * (see SpectrumAudioProcessor), with android.media.audiofx.
 * Visualizer on the ExoPlayer audio session as fallback. Tap
 * anywhere to leave.
 */
public final class VisualizerActivity extends Activity
        implements PlaybackService.Listener {

    private static final String TAG = "VisualizerActivity";
    private static final int BARS = 56;

    private GLSurfaceView glView;
    private TextView titleView;

    private final Object vizLock = new Object();
    private Visualizer visualizer;
    private int visualizerSession = -1;
    private byte[] fft;
    private float peakRef = 1f;
    private final float[] scratch = new float[BARS];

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

        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
        glView.setRenderer(new SpectrumRenderer(Themes.accentColor(this)));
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

        TextView hint = new TextView(this);
        hint.setText(R.string.player_visualizer_hint);
        hint.setTextColor(0xB3FFFFFF);
        hint.setTextSize(12);
        FrameLayout.LayoutParams hintLp = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT,
                Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL);
        hintLp.setMargins(0, 0, 0, dp(22));
        root.addView(hint, hintLp);

        setContentView(root);
        hideSystemBars();
        refreshTitle();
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

    /** (Re)creates the Visualizer when the audio session changes. */
    private void ensureVisualizer() {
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
                // Session may be stale mid-track-change; global mix is a
                // legal fallback and still shows our playback.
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
        private static final String VERT =
                "attribute vec2 aPos;\n"
                        + "attribute vec4 aCol;\n"
                        + "varying vec4 vCol;\n"
                        + "void main(){ vCol=aCol; gl_Position=vec4(aPos,0.0,1.0); }\n";
        private static final String FRAG =
                "precision mediump float;\n"
                        + "varying vec4 vCol;\n"
                        + "void main(){ gl_FragColor=vCol; }\n";
        private static final int VERTS_PER_BAR = 18; // bar + reflection + peak cap
        private static final int STRIDE = 6;

        private final float[] colLow = new float[4];
        private final float[] colHigh = new float[4];
        private final float[] smooth = new float[BARS];
        private final float[] peaks = new float[BARS];
        private final float[] target = new float[BARS];
        private final float[] verts = new float[BARS * VERTS_PER_BAR * STRIDE];
        private final FloatBuffer buffer = ByteBuffer
                .allocateDirect(BARS * VERTS_PER_BAR * STRIDE * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        private int program;
        private int aPos = -1;
        private int aCol = -1;
        private int vbo;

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

        @Override
        public void onSurfaceCreated(GL10 gl, EGLConfig config) {
            int vert = compile(GLES20.GL_VERTEX_SHADER, VERT);
            int frag = compile(GLES20.GL_FRAGMENT_SHADER, FRAG);
            if (vert != 0 && frag != 0) {
                program = GLES20.glCreateProgram();
                GLES20.glAttachShader(program, vert);
                GLES20.glAttachShader(program, frag);
                GLES20.glLinkProgram(program);
                int[] ok = new int[1];
                GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, ok, 0);
                if (ok[0] != 0) {
                    aPos = GLES20.glGetAttribLocation(program, "aPos");
                    aCol = GLES20.glGetAttribLocation(program, "aCol");
                } else {
                    Log.w(TAG, "program link failed: "
                            + GLES20.glGetProgramInfoLog(program));
                    program = 0;
                }
            }
            if (vert != 0) {
                GLES20.glDeleteShader(vert);
            }
            if (frag != 0) {
                GLES20.glDeleteShader(frag);
            }
            int[] ids = new int[1];
            GLES20.glGenBuffers(1, ids, 0);
            vbo = ids[0];
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        }

        @Override
        public void onSurfaceChanged(GL10 gl, int width, int height) {
            GLES20.glViewport(0, 0, width, height);
        }

        @Override
        public void onDrawFrame(GL10 gl) {
            GLES20.glClearColor(0.03f, 0.055f, 0.05f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            if (program == 0 || aPos < 0 || aCol < 0) {
                return;
            }
            fillLevels(target);
            int vi = 0;
            float x0All = -0.94f;
            float step = 1.88f / BARS;
            float baseY = -0.78f;
            float maxH = 1.42f;
            for (int i = 0; i < BARS; i++) {
                float t = target[i];
                smooth[i] += (t > smooth[i] ? 0.45f : 0.16f) * (t - smooth[i]);
                if (t > peaks[i]) {
                    peaks[i] = t;
                } else {
                    peaks[i] *= 0.985f;
                }
                float h = Math.max(smooth[i] * maxH, 0.012f);
                float x0 = x0All + i * step + step * 0.09f;
                float x1 = x0All + (i + 1) * step - step * 0.09f;
                float mix = smooth[i] * 0.55f;
                float tr = colHigh[0] * (1 - mix) + 1f * mix;
                float tg = colHigh[1] * (1 - mix) + 1f * mix;
                float tb = colHigh[2] * (1 - mix) + 1f * mix;
                // main bar
                vi = quad(vi, x0, baseY, x1, baseY + h,
                        colLow[0], colLow[1], colLow[2], 1f,
                        tr, tg, tb, 1f);
                // reflection
                float ra = 0.05f + smooth[i] * 0.25f;
                vi = quad(vi, x0, baseY - h * 0.38f, x1, baseY,
                        colLow[0], colLow[1], colLow[2], ra,
                        tr, tg, tb, ra);
                // peak cap
                float py = baseY + peaks[i] * maxH;
                vi = quad(vi, x0, py, x1, py + 0.014f,
                        1f, 1f, 1f, 0.85f, 1f, 1f, 1f, 0.85f);
            }
            buffer.position(0);
            buffer.put(verts, 0, vi);
            buffer.position(0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, vi * 4, buffer,
                    GLES20.GL_DYNAMIC_DRAW);
            int stride = STRIDE * 4;
            GLES20.glEnableVertexAttribArray(aPos);
            GLES20.glVertexAttribPointer(aPos, 2, GLES20.GL_FLOAT, false, stride, 0);
            GLES20.glEnableVertexAttribArray(aCol);
            GLES20.glVertexAttribPointer(aCol, 4, GLES20.GL_FLOAT, false, stride, 8);
            GLES20.glUseProgram(program);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vi / STRIDE);
            GLES20.glDisableVertexAttribArray(aPos);
            GLES20.glDisableVertexAttribArray(aCol);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        }

        private int quad(int vi, float x0, float y0, float x1, float y1,
                         float r0, float g0, float b0, float a0,
                         float r1, float g1, float b1, float a1) {
            // two triangles: bottom-left, bottom-right, top-right / bl, tr, tl
            verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
            verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            verts[vi++] = x0; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
            return vi;
        }
    }
}
