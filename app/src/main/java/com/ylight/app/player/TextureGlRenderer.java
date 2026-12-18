package com.ylight.app.player;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLSurfaceView;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;

/**
 * Drives a GLSurfaceView.Renderer on a TextureView through a raw
 * EGL14 render thread. Unlike GLSurfaceView, a TextureView is a
 * normal view in the hierarchy, so transparent texels genuinely
 * blend with the views below (used for the artwork overlay).
 */
public final class TextureGlRenderer implements TextureView.SurfaceTextureListener {

    private static final String TAG = "TextureGlRenderer";

    private final GLSurfaceView.Renderer renderer;
    private final Object lock = new Object();

    private Thread thread;
    private boolean resumed;
    private boolean surfaceAlive;
    private boolean stopRequested;
    private SurfaceTexture surfaceTexture;
    private int width;
    private int height;

    public TextureGlRenderer(GLSurfaceView.Renderer renderer) {
        this.renderer = renderer;
    }

    public void resume() {
        synchronized (lock) {
            resumed = true;
            startThreadLocked();
            lock.notifyAll();
        }
    }

    public void pause() {
        synchronized (lock) {
            resumed = false;
            lock.notifyAll();
        }
    }

    /** Terminal stop for owner teardown: thread exits even when the
     *  surface is already gone (onSurfaceTextureDestroyed only joins
     *  with a timeout and cannot wake a parked thread by itself). */
    public void shutdown() {
        synchronized (lock) {
            stopRequested = true;
            resumed = false;
            lock.notifyAll();
        }
    }

    private void startThreadLocked() {
        if (thread == null || !thread.isAlive()) {
            stopRequested = false;
            thread = new Thread(this::runLoop, "viz-gl");
            thread.start();
        }
    }

    @Override
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int w, int h) {
        synchronized (lock) {
            surfaceTexture = surface;
            width = w;
            height = h;
            surfaceAlive = true;
            startThreadLocked();
            lock.notifyAll();
        }
    }

    @Override
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int w, int h) {
        synchronized (lock) {
            width = w;
            height = h;
        }
    }

    @Override
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Thread t;
        synchronized (lock) {
            surfaceAlive = false;
            stopRequested = true;
            lock.notifyAll();
            t = thread;
        }
        if (t != null && t != Thread.currentThread()) {
            try {
                t.join(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return true;
    }

    @Override
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    private void runLoop() {
        EGLDisplay display = EGL14.EGL_NO_DISPLAY;
        EGLContext context = EGL14.EGL_NO_CONTEXT;
        EGLSurface surface = EGL14.EGL_NO_SURFACE;
        Surface windowSurface = null;
        try {
            while (true) {
                SurfaceTexture st;
                int w;
                int h;
                synchronized (lock) {
                    while (!stopRequested
                            && !(resumed && surfaceAlive && surfaceTexture != null)) {
                        lock.wait();
                    }
                    if (stopRequested) {
                        return;
                    }
                    st = surfaceTexture;
                    w = width;
                    h = height;
                }
                // Init EGL for this SurfaceTexture.
                display = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY);
                if (display == EGL14.EGL_NO_DISPLAY) {
                    Log.w(TAG, "no EGL display");
                    synchronized (lock) {
                        lock.wait(200);
                    }
                    continue;
                }
                int[] version = new int[2];
                if (!EGL14.eglInitialize(display, version, 0, version, 1)) {
                    Log.w(TAG, "eglInitialize failed");
                    synchronized (lock) {
                        lock.wait(200);
                    }
                    continue;
                }
                int[] configAttribs = {
                        EGL14.EGL_RED_SIZE, 8,
                        EGL14.EGL_GREEN_SIZE, 8,
                        EGL14.EGL_BLUE_SIZE, 8,
                        EGL14.EGL_ALPHA_SIZE, 8,
                        EGL14.EGL_RENDERABLE_TYPE, EGL14.EGL_OPENGL_ES2_BIT,
                        EGL14.EGL_NONE};
                EGLConfig[] configs = new EGLConfig[1];
                int[] numConfigs = new int[1];
                if (!EGL14.eglChooseConfig(display, configAttribs, 0, configs, 0, 1,
                        numConfigs, 0) || numConfigs[0] == 0) {
                    Log.w(TAG, "no EGL config");
                    EGL14.eglTerminate(display);
                    synchronized (lock) {
                        lock.wait(200);
                    }
                    continue;
                }
                int[] ctxAttribs = {
                        EGL14.EGL_CONTEXT_CLIENT_VERSION, 2,
                        EGL14.EGL_NONE};
                context = EGL14.eglCreateContext(display, configs[0],
                        EGL14.EGL_NO_CONTEXT, ctxAttribs, 0);
                windowSurface = new Surface(st);
                surface = EGL14.eglCreateWindowSurface(display, configs[0],
                        windowSurface, null, 0);
                if (surface == EGL14.EGL_NO_SURFACE
                        || context == EGL14.EGL_NO_CONTEXT
                        || !EGL14.eglMakeCurrent(display, surface, surface, context)) {
                    Log.w(TAG, "EGL surface/context failed");
                    destroyEgl(display, context, surface, windowSurface);
                    display = EGL14.EGL_NO_DISPLAY;
                    context = EGL14.EGL_NO_CONTEXT;
                    surface = EGL14.EGL_NO_SURFACE;
                    windowSurface = null;
                    synchronized (lock) {
                        lock.wait(200);
                    }
                    continue;
                }
                renderer.onSurfaceCreated(null, null);
                renderer.onSurfaceChanged(null, w, h);
                while (true) {
                    synchronized (lock) {
                        // Pausing the view (e.g. opening fullscreen
                        // visualizer) keeps the EGL context alive so
                        // both surfaces share identical settings and
                        // visualizer state; only surface loss/teardown
                        // destroys the context.
                        while (!stopRequested && surfaceAlive && !resumed) {
                            lock.wait();
                        }
                        if (stopRequested) {
                            return;
                        }
                        if (!surfaceAlive) {
                            break;
                        }
                    }
                    int cw;
                    int ch;
                    synchronized (lock) {
                        cw = width;
                        ch = height;
                    }
                    if (cw != w || ch != h) {
                        w = cw;
                        h = ch;
                        renderer.onSurfaceChanged(null, w, h);
                    }
                    if (renderer instanceof SpectrumRenderer
                            && ((SpectrumRenderer) renderer).isIdle()) {
                        synchronized (lock) {
                            lock.wait(100);
                        }
                        continue;
                    }
                    long frameStartNs = System.nanoTime();
                    renderer.onDrawFrame(null);
                    if (!EGL14.eglSwapBuffers(display, surface)) {
                        break;
                    }
                    // Pace at ~16 ms like the fullscreen surface's render
                    // tick. Free-running swap on a high-refresh display
                    // rendered every frame-count-based animation faster in
                    // the player than in fullscreen (the EEL preset ports
                    // assume 60 fps; smoothing/decay constants are per
                    // frame), and burned GPU at 120 Hz for nothing.
                    long spentNs = System.nanoTime() - frameStartNs;
                    long waitMs = (16_000_000L - spentNs) / 1_000_000L;
                    if (waitMs > 0) {
                        synchronized (lock) {
                            lock.wait(waitMs);
                        }
                    }
                }
                destroyEgl(display, context, surface, windowSurface);
                display = EGL14.EGL_NO_DISPLAY;
                context = EGL14.EGL_NO_CONTEXT;
                surface = EGL14.EGL_NO_SURFACE;
                windowSurface = null;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            destroyEgl(display, context, surface, windowSurface);
        }
    }

    private static void destroyEgl(EGLDisplay display, EGLContext context,
                                   EGLSurface surface, Surface windowSurface) {
        if (display != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglMakeCurrent(display, EGL14.EGL_NO_SURFACE,
                    EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            if (surface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(display, surface);
            }
            if (context != EGL14.EGL_NO_CONTEXT) {
                EGL14.eglDestroyContext(display, context);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(display);
        }
        if (windowSurface != null) {
            windowSurface.release();
        }
    }
}
