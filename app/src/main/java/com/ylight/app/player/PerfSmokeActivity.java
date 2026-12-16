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

    private int modeIndex;
    private long modeStartNs;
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
        com.ylight.app.AppWiring.vizSettings().bloom = false;
        renderer = new SpectrumRenderer(0x37E0FF, false, source,
                com.ylight.app.AppWiring.vizSettings());
        renderer.perfSmokeForce = true;
        int avsPreset = getIntent().getIntExtra("avs_preset", -1);
        if (avsPreset >= 0) {
            renderer.avsAutoCycle = false;
            renderer.stepAvsPreset(avsPreset);
            Log.i(TAG, "avs preset pinned to " + avsPreset);
        }
        glView = new GLSurfaceView(this);
        glView.setEGLContextClientVersion(2);
        glView.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
        glView.setRenderer(this);
        // RENDERMODE_CONTINUOUS (=1); the named constant is not
        // visible against this SDK's android.jar stubs here.
        glView.setRenderMode(1);
        setContentView(glView);
        modeStartNs = System.nanoTime();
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
        if (frameCount >= WARMUP_FRAMES) {
            drawTotalNs += drawNs;
            drawMaxNs = Math.max(drawMaxNs, drawNs);
            if (lastFrameNs != 0) {
                intervalTotalNs += frameStart - lastFrameNs;
            }
        }
        lastFrameNs = frameStart;
        frameCount++;
        if (System.nanoTime() - modeStartNs > MODE_MS * 1_000_000L) {
            finishMode();
        }
    }

    private void finishMode() {
        VizMode mode = VizMode.values()[modeIndex];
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
        modeStartNs = System.nanoTime();
        if (modeIndex >= VizMode.values().length) {
            writeReport();
            main.post(this::finish);
        } else {
            renderer.settings().setMode(VizMode.values()[modeIndex].id);
        }
    }

    private void writeReport() {
        try {
            File dir = new File(Environment.getExternalStorageDirectory(),
                    "ylight");
            dir.mkdirs();
            File out = new File(dir, "perf-smoke.txt");
            FileWriter w = new FileWriter(out);
            w.write(report.toString());
            w.close();
            Log.i(TAG, "report written to " + out.getPath());
        } catch (Exception e) {
            Log.e(TAG, "write failed", e);
        }
    }
}
