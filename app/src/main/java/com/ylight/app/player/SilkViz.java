package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "UnConeD - Silk Strings" (bundle 14).
 *
 * <p>Root clears every frame. A control SuperScope (n=0) updates the global
 * camera registers; LineMode selects max blend with 1px lines; eighteen
 * SuperScopes draw a 3D silk ribbon each (90 points, lines). A nested list
 * (replace in, subtract out) applies two 7x7 convolutions (scale 8 and 4)
 * to a copy of the frame and the root gets frame - list. Finally a ColorMap
 * (red key, add blend) adds the constant colour 0x521237.</p>
 */
final class SilkViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int SCOPES = 18;
    private static final String PRESET = "Community Picks/UnConeD - Silk Strings.avs";

    private static final int GL_MAX_BLEND = 0x8008;

    // Convolution #1: 7x7, bias 0, scale 8.
    private static final float[] KERNEL1 = {
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 0, 0, 0,
            0, 0, 1, 0, 1, 0, 0,
            0, 1, 0, 0, 0, 1, 0,
            0, 0, 1, 0, 1, 0, 0,
            0, 0, 0, 1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
    };
    private static final float SCALE1 = 8f;

    // Convolution #2: 7x7, bias 0, scale 4.
    private static final float[] KERNEL2 = {
            0, 0, 0, 1, 0, 0, 0,
            0, 0, 1, 0, 1, 0, 0,
            0, 1, 1, 0, 1, 1, 0,
            1, 0, 0, 0, 0, 0, 1,
            0, 1, 1, 0, 1, 1, 0,
            0, 0, 1, 0, 1, 0, 0,
            0, 0, 0, 1, 0, 0, 0,
    };
    private static final float SCALE2 = 4f;

    // ColorMap on the root: red key, add blend, constant map 0x521237.
    private static final float ADD_R = 0x52 / 255f;
    private static final float ADD_G = 0x12 / 255f;
    private static final float ADD_B = 0x37 / 255f;

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    static final String LINE_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec3 aColor;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " vColor=aColor;\n"
            + "}\n";

    static final String LINE_FRAGMENT = "precision mediump float;\n"
            + "varying vec3 vColor;\n"
            + "void main(){ gl_FragColor=vec4(vColor,1.0); }\n";

    // 7x7 convolution fragment lives in ConvGl (shared helper).

    // Root = clamp(max(0, root - list) + cmap, 0, 255).
    static final String FINAL_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uList;\n"
            + "uniform vec3 uAdd;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uList,vUv).rgb*255.0+0.5);\n"
            + " vec3 d=max(a-b,vec3(0.0));\n"
            + " vec3 o=min(d+uAdd*255.0,vec3(255.0));\n"
            + " gl_FragColor=vec4(floor(o)/255.0,1.0);\n"
            + "}\n";

    private static final class Scope {
        final Eel.Context ctx;
        final Eel.Program point;
        final Eel.Program frame;
        final Eel.Program beat;
        final Eel.Program init;
        boolean inited;

        Scope(Eel.Globals globals, String preset, String prefix, boolean drawing) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            point = GeneratedEel.program(preset + "|" + prefix + "|0");
            frame = GeneratedEel.program(preset + "|" + prefix + "|1");
            beat = GeneratedEel.program(preset + "|" + prefix + "|2");
            init = GeneratedEel.program(preset + "|" + prefix + "|3");
        }
    }

    private final int[] rootTex = new int[2];
    private final int[] rootFbo = new int[2];
    private int rootCur;
    private final int[] listTex = new int[2];
    private final int[] listFbo = new int[2];
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster();
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope control;
    private final Scope[] scopes = new Scope[SCOPES];

    private int lineProgram, convProgram, finalProgram;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int convSource, convSize, convKernel, convScale;
    private int finalRoot, finalList, finalAdd;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    SilkViz() {
        control = new Scope(globals, PRESET, "F1", false);
        for (int i = 0; i < SCOPES; i++) {
            scopes[i] = new Scope(globals, PRESET, "F" + (i + 3), true);
        }
    }

    void init(int line, int conv, int fin) {
        lineProgram = line;
        convProgram = conv;
        finalProgram = fin;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(conv, "aPos");
        texUv = GLES20.glGetAttribLocation(conv, "aUv");
        convSource = ConvGl.sourceLocation(conv);
        convSize = ConvGl.sizeLocation(conv);
        convKernel = ConvGl.kernelLocation(conv);
        convScale = ConvGl.scaleLocation(conv);
        finalRoot = GLES20.glGetUniformLocation(fin, "uRoot");
        finalList = GLES20.glGetUniformLocation(fin, "uList");
        finalAdd = GLES20.glGetUniformLocation(fin, "uAdd");
    }

    boolean isReady() {
        if (lineProgram == 0 || convProgram == 0 || finalProgram == 0) {
            return false;
        }
        if (control.frame == null || control.beat == null || control.init == null) {
            return false;
        }
        for (Scope s : scopes) {
            if (s.point == null || s.frame == null || s.init == null) {
                return false;
            }
        }
        return true;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        frameIndex++;
        setCommon(control.ctx, beat);
        control.ctx.wave = wave576;
        for (Scope s : scopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
        }

        // 1. ROOT clears the frame (mode&1).
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCur]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        // 2. Control SuperScope updates the camera registers (n=0).
        runScope(control, false, beat);

        // 3. LineMode max, 1px: eighteen drawing SuperScopes.
        lineRaster.clear();
        for (int i = 0; i < SCOPES; i++) {
            runScope(scopes[i], true, beat);
        }
        drawLines();

        // 4. List (replace in, subtract out): two 7x7 convolutions.
        runConv(rootTex[rootCur], listFbo[0], KERNEL1, SCALE1);
        runConv(listTex[0], listFbo[1], KERNEL2, SCALE2);

        // 5. Root = clamp(max(0, root - list) + ColorMap add, 0, 255).
        int next = 1 - rootCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(finalProgram);
        bindTexture(GLES20.GL_TEXTURE0, rootTex[rootCur]);
        GLES20.glUniform1i(finalRoot, 0);
        bindTexture(GLES20.GL_TEXTURE1, listTex[1]);
        GLES20.glUniform1i(finalList, 1);
        GLES20.glUniform3f(finalAdd, ADD_R, ADD_G, ADD_B);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        rootCur = next;
        return rootTex[rootCur];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    private void runScope(Scope s, boolean drawing, boolean beat) {
        Eel.Context ctx = s.ctx;
        ctx.set("skip", 0f);
        ctx.set("red", 1f);
        ctx.set("green", 1f);
        ctx.set("blue", 1f);
        ctx.set("linesize", 1f);
        ctx.set("drawmode", drawing ? 1f : 0f);
        if (!s.inited) {
            ctx.set("n", 100f);
            if (s.init != null) {
                s.init.exec(ctx);
            }
            s.inited = true;
        }
        if (s.frame != null) {
            s.frame.exec(ctx);
        }
        if (beat && s.beat != null) {
            s.beat.exec(ctx);
        }
        if (!drawing) {
            return;
        }
        int n = Math.min((int) ctx.get("n"), 4096);
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (s.point != null) {
                s.point.exec(ctx);
            }
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                float r = makeint(ctx.get("red")) / 255f;
                float g = makeint(ctx.get("green")) / 255f;
                float b = makeint(ctx.get("blue")) / 255f;
                if (candraw) {
                    lineRaster.raster(lx, ly, px, py, 1, r, g, b);
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    private void drawLines() {
        if (lineRaster.floats == 0) {
            return;
        }
        if (lineUpload == null || lineUpload.capacity() < lineRaster.floats) {
            lineUpload = ByteBuffer.allocateDirect(lineRaster.floats * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCur]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GL_MAX_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineUpload.clear();
        lineUpload.put(lineRaster.data, 0, lineRaster.floats).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineRaster.floats * 4, lineUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, lineRaster.floats / 5);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private void runConv(int sourceTex, int destFbo, float[] kernel, float scale) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(convProgram);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(convSource, 0);
        GLES20.glUniform2f(convSize, SRC_W, SRC_H);
        ConvGl.setKernel(convKernel, kernel);
        GLES20.glUniform1f(convScale, scale);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    // ---- helpers ----

    private void sampleWave(float[] wave) {
        int length = wave != null ? wave.length : 0;
        for (int i = 0; i < WAVE_POINTS; i++) {
            int idx = length > 0 ? (int) ((long) i * length / WAVE_POINTS) : 0;
            wave576[i] = length > 0 ? wave[Math.min(idx, length - 1)] : 0f;
        }
    }

    private float waveAt(float frac) {
        float pos = (frac < 0f ? 0f : Math.min(frac, 1f)) * (WAVE_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, WAVE_POINTS - 1);
        float f = pos - lo;
        return wave576[lo] * (1f - f) + wave576[hi] * f;
    }

    private static int makeint(float v) {
        if (v <= 0f) {
            return 0;
        }
        if (v >= 1f) {
            return 255;
        }
        return (int) (v * 255f);
    }

    private boolean ensureTargets() {
        GLES20.glGenTextures(2, rootTex, 0);
        GLES20.glGenFramebuffers(2, rootFbo, 0);
        GLES20.glGenTextures(2, listTex, 0);
        GLES20.glGenFramebuffers(2, listFbo, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(rootFbo[i], rootTex[i])
                    || !makeTarget(listFbo[i], listTex[i])) {
                return false;
            }
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        rootCur = 0;
        targetsReady = true;
        return true;
    }

    private boolean makeTarget(int fbo, int tex) {
        SpectrumRenderer.setupFeedbackTarget(fbo, tex, SRC_W, SRC_H);
        // Exact texel fetches for the convolution and combine passes.
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, fbo);
        if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER)
                != GLES20.GL_FRAMEBUFFER_COMPLETE) {
            return false;
        }
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        return true;
    }

    private void drawQuad() {
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quadVbo);
        GLES20.glEnableVertexAttribArray(texPosition);
        GLES20.glEnableVertexAttribArray(texUv);
        GLES20.glVertexAttribPointer(texPosition, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(texUv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(texPosition);
        GLES20.glDisableVertexAttribArray(texUv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private static void bindTexture(int unit, int texture) {
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
    }
}
