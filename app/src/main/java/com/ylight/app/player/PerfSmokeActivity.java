package com.ylight.app.player;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.WindowManager;

import java.io.File;
import java.io.FileWriter;
import java.util.Locale;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * Performance smoke test: cycles every VizMode for ~2.2 s, measures
 * per-mode draw-call time and frame interval on the GL thread, then
 * writes /sdcard/ylight/perf-smoke.txt and mirrors lines to logcat
 * (tag PerfSmoke). Launch: am start -n <pkg>/.player.PerfSmokeActivity
 */
public final class PerfSmokeActivity extends Activity
        implements GLSurfaceView.Renderer {

    private static final String TAG = "PerfSmoke";
    private static final long MODE_MS = 2200;
    private static final int WARMUP_FRAMES = 20;

    private GLSurfaceView glView;
    private SpectrumRenderer renderer;
    private final SpectrumSource source = new SpectrumSource();
    private final Handler main = new Handler(Looper.getMainLooper());

    private int[] modes;
    private long modeMs = MODE_MS;
    private int modeIndex;
    private long measureStartNs;
    private long lastFrameNs;
    private int frameCount;
    private long drawTotalNs;
    private long drawMaxNs;
    private long intervalTotalNs;
    private final StringBuilder report = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.ylight.app.AppWiring.init(this);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        // Isolated perf-test settings: never touch the user's shared
        // visualizer settings/preferences.
        VizSettings perfSettings = new VizSettings(0, null);
        perfSettings.bloom = false;
        perfSettings.setPalette(0);
        renderer = new SpectrumRenderer(0x37E0FF, false, source, perfSettings);
        renderer.perfSmokeForce = true;
        modeMs = getIntent().getIntExtra("ms", (int) MODE_MS);
        String only = getIntent().getStringExtra("modes");
        if (only != null && !only.isEmpty()) {
            String[] parts = only.split(",");
            int[] tmp = new int[parts.length];
            int n = 0;
            for (String s : parts) {
                try {
                    int id = Integer.parseInt(s.trim());
                    if (VizMode.isValidId(id)) {
                        tmp[n++] = id;
                    }
                } catch (Exception ignored) {
                }
            }
            modes = java.util.Arrays.copyOf(tmp, n);
        }
        if (modes == null || modes.length == 0) {
            modes = new int[VizMode.values().length];
            for (int i = 0; i < modes.length; i++) {
                modes[i] = VizMode.values()[i].id;
            }
        }
        renderer.settings().setMode(modes[0]);
        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
        glView.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        glView.setRenderer(this);
        // RENDERMODE_CONTINUOUS (=1); the named constant is not
        // visible against this SDK's android.jar stubs here.
        glView.setRenderMode(1);
        setContentView(glView);
        measureStartNs = 0;
        Log.i(TAG, "start modes=" + VizMode.values().length);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        main.removeCallbacksAndMessages(null);
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        renderer.onSurfaceCreated(gl, config);
        // Uncap: with vsync the GL queue back-pressures onDrawFrame
        // to ~16.7 ms for every mode and hides real per-mode cost.
        try {
            android.opengl.EGL14.eglSwapInterval(
                    android.opengl.EGL14.eglGetCurrentDisplay(), 0);
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        renderer.onSurfaceChanged(gl, width, height);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        long frameStart = System.nanoTime();
        renderer.onDrawFrame(gl);
        long drawNs = System.nanoTime() - frameStart;
        boolean measured = frameCount >= WARMUP_FRAMES;
        if (measured) {
            if (measureStartNs == 0) {
                measureStartNs = frameStart;
                lastFrameNs = 0;
            }
            drawTotalNs += drawNs;
            drawMaxNs = Math.max(drawMaxNs, drawNs);
            if (lastFrameNs != 0) {
                intervalTotalNs += frameStart - lastFrameNs;
            }
        }
        lastFrameNs = frameStart;
        frameCount++;
        if (measured && System.nanoTime() - measureStartNs > modeMs * 1_000_000L) {
            finishMode();
        }
    }

    private void finishMode() {
        VizMode mode = VizMode.byId(modes[modeIndex]);
        int n = Math.max(1, frameCount - WARMUP_FRAMES);
        double drawMs = drawTotalNs / 1_000_000.0 / n;
        double intervalMs = intervalTotalNs / 1_000_000.0 / Math.max(1, n - 1);
        String line = String.format(Locale.US,
                "mode %2d %-12s draw=%7.3f ms/f max=%7.3f interval=%7.3f ms/f frames=%d",
                mode.id, mode.name(), drawMs, drawMaxNs / 1_000_000.0,
                intervalMs, frameCount);
        Log.i(TAG, line);
        report.append(line).append('\n');
        modeIndex++;
        frameCount = 0;
        drawTotalNs = 0;
        drawMaxNs = 0;
        intervalTotalNs = 0;
        lastFrameNs = 0;
        measureStartNs = 0;
        if (modeIndex >= modes.length) {
            writeReport();
            main.post(this::finish);
        } else {
            renderer.settings().setMode(modes[modeIndex]);
        }
    }

    private void writeReport() {
        File out = new File(Environment.getExternalStorageDirectory(),
                "ylight/perf-smoke.txt");
        try {
            File dir = out.getParentFile();
            if (dir != null) {
                dir.mkdirs();
            }
            FileWriter w = new FileWriter(out);
            w.write(report.toString());
            w.close();
            Log.i(TAG, "report written to " + out.getPath());
            return;
        } catch (Exception e) {
            Log.w(TAG, "external report failed: " + e);
        }
        out = new File(getFilesDir(), "perf-smoke.txt");
        try {
            FileWriter w = new FileWriter(out);
            w.write(report.toString());
            w.close();
            Log.i(TAG, "report written to " + out.getPath());
        } catch (Exception e) {
            Log.e(TAG, "write failed", e);
        }
    }
}
