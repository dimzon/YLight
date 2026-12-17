package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "NemoOrange - the Light of Speed" (bundle 5).
 *
 * <p>Root clears every frame: LineMode(replace, 2px), twenty SuperScopes,
 * Blur, Stack save to buffer 0. Two persistent effect lists then blend the
 * saved buffer back (max), warp it with their own Dynamic Movement and fade
 * it; the first list replaces the frame, the second max-blends over it, and
 * two FastBright doubles finish the frame.</p>
 */
final class SpeedViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int SCOPES = 20;
    private static final int MAX_POINTS = 1024;
    private static final int MAX_LINE_VERTS = MAX_POINTS * 6;
    private static final String PRESET =
            "Community Picks/NemoOrange - the Light of Speed.avs";
    private static final int GL_MAX_BLEND = 0x8008;

    private static final int[] SCOPE_COLORS = {
            0x00FFFF64, 0x00FF8040, 0x00FF8040, 0x00FFFF71, 0x00FFFF71,
            0x00FFFF6C, 0x00FF6C6C, 0x00FF6C6C, 0x00FF8040, 0x00FF7777,
            0x00FF4242, 0x00FF5E5E, 0x00FF4A4A, 0x00FF4A4A, 0x00FF8040,
            0x00FF8040, 0x00FF8040, 0x00FF8040, 0x00FFFF80, 0x00FFFF80};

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

    static final String BLUR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uTexel;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 s=floor(texture2D(uTex,vUv+vec2(0.0,-uTexel.y)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vUv+vec2(0.0,uTexel.y)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vUv+vec2(-uTexel.x,0.0)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vUv+vec2(uTexel.x,0.0)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((c*4.0+s)/8.0)/255.0,1.0);\n"
            + "}\n";

    static final String FASTBRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(c*2.0,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    static final String FADE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uFade;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " c=max(c-uFade,vec3(0.0));\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // Dynamic Movement of the preset (rect coords, replace): the two
    // per-pixel EEL statements translated, with the per-frame variables
    // evaluated by the generated frame/beat programs.
    static final String DM_ZOOM_IN_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uT,uG,uK,uF;\n"
            + "void main(){\n"
            + " float x=vUv.x*2.0-1.0;\n"
            + " float y=1.0-vUv.y*2.0;\n"
            + " x=x*.95+sin(uT)*.03+cos(uT*3.7)*.02-sin(uF)*uG;\n"
            + " y=y*.95+cos(uT*.7)*.03+sin(uT*4.1)*.02-cos(uF*1.34)*uK;\n"
            + " vec2 src=vec2((x+1.0)*uSize.x*0.5,(y+1.0)*uSize.y*0.5);\n"
            + " gl_FragColor=texture2D(uTex,vec2((src.x+0.5)/uSize.x,1.0-(src.y+0.5)/uSize.y));\n"
            + "}\n";

    static final String DM_ZOOM_OUT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uT,uG,uK,uF;\n"
            + "void main(){\n"
            + " float x=vUv.x*2.0-1.0;\n"
            + " float y=1.0-vUv.y*2.0;\n"
            + " x=x*1.05-sin(uT)*.03-cos(uT*3.7)*.02+sin(uF)*uG;\n"
            + " y=y*1.05-cos(uT*.7)*.03-sin(uT*4.1)*.02+cos(uF*1.34)*uK;\n"
            + " vec2 src=vec2((x+1.0)*uSize.x*0.5,(y+1.0)*uSize.y*0.5);\n"
            + " gl_FragColor=texture2D(uTex,vec2((src.x+0.5)/uSize.x,1.0-(src.y+0.5)/uSize.y));\n"
            + "}\n";

    private final int[] rootTex = new int[2];
    private final int[] rootFbo = new int[2];
    private int rootCurrent;
    private final int[] list1Tex = new int[2];
    private final int[] list1Fbo = new int[2];
    private int list1Current;
    private final int[] list2Tex = new int[2];
    private final int[] list2Fbo = new int[2];
    private int list2Current;
    private final int[] bufferTex = new int[1];
    private final int[] bufferFbo = new int[1];

    private final int[] lineVbo = new int[1];
    private final float[] lineData = new float[MAX_LINE_VERTS * 5];
    private int lineFloats;
    private final FloatBuffer lineUpload = ByteBuffer
            .allocateDirect(MAX_LINE_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context[] scopeCtx = new Eel.Context[SCOPES];
    private final Eel.Program[][] scopeProgs = new Eel.Program[SCOPES][4];
    private final boolean[] scopeInited = new boolean[SCOPES];
    private final Eel.Context dm1Ctx = new Eel.Context();
    private final Eel.Context dm2Ctx = new Eel.Context();
    private Eel.Program dm1Frame, dm1Beat, dm2Frame, dm2Beat;

    private int lineProgram, blurProgram, fastBrightProgram, fadeProgram;
    private int dm1Program, dm2Program;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int blurSource, blurTexel;
    private int fastBrightSource;
    private int fadeSource, fadeParam;
    private int dmZoomInSource, dmZoomInSize, dmZoomInT, dmZoomInG, dmZoomInK, dmZoomInF;
    private int dmZoomOutSource, dmZoomOutSize, dmZoomOutT, dmZoomOutG, dmZoomOutK;
    private int dmZoomOutF;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    void init(int line, int blur, int fastBright, int fade, int dmIn, int dmOut) {
        lineProgram = line;
        blurProgram = blur;
        fastBrightProgram = fastBright;
        fadeProgram = fade;
        dm1Program = dmIn;
        dm2Program = dmOut;
        for (int i = 0; i < SCOPES; i++) {
            scopeCtx[i] = new Eel.Context();
            scopeCtx[i].globals = globals;
            scopeProgs[i][0] = GeneratedEel.program(PRESET + "|F" + (i + 2) + "|0");
            scopeProgs[i][1] = GeneratedEel.program(PRESET + "|F" + (i + 2) + "|1");
            scopeProgs[i][3] = GeneratedEel.program(PRESET + "|F" + (i + 2) + "|3");
        }
        dm1Ctx.globals = globals;
        dm2Ctx.globals = globals;
        dm1Frame = GeneratedEel.program(PRESET + "|F24.1|1");
        dm1Beat = GeneratedEel.program(PRESET + "|F24.1|2");
        dm2Frame = GeneratedEel.program(PRESET + "|F26.1|1");
        dm2Beat = GeneratedEel.program(PRESET + "|F26.1|2");
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(blur, "aPos");
        texUv = GLES20.glGetAttribLocation(blur, "aUv");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurTexel = GLES20.glGetUniformLocation(blur, "uTexel");
        fastBrightSource = GLES20.glGetUniformLocation(fastBright, "uTex");
        fadeSource = GLES20.glGetUniformLocation(fade, "uTex");
        fadeParam = GLES20.glGetUniformLocation(fade, "uFade");
        dmZoomInSource = GLES20.glGetUniformLocation(dmIn, "uTex");
        dmZoomInSize = GLES20.glGetUniformLocation(dmIn, "uSize");
        dmZoomInT = GLES20.glGetUniformLocation(dmIn, "uT");
        dmZoomInG = GLES20.glGetUniformLocation(dmIn, "uG");
        dmZoomInK = GLES20.glGetUniformLocation(dmIn, "uK");
        dmZoomInF = GLES20.glGetUniformLocation(dmIn, "uF");
        dmZoomOutSource = GLES20.glGetUniformLocation(dmOut, "uTex");
        dmZoomOutSize = GLES20.glGetUniformLocation(dmOut, "uSize");
        dmZoomOutT = GLES20.glGetUniformLocation(dmOut, "uT");
        dmZoomOutG = GLES20.glGetUniformLocation(dmOut, "uG");
        dmZoomOutK = GLES20.glGetUniformLocation(dmOut, "uK");
        dmZoomOutF = GLES20.glGetUniformLocation(dmOut, "uF");
    }

    boolean isReady() {
        for (int i = 0; i < SCOPES; i++) {
            if (scopeProgs[i][0] == null || scopeProgs[i][1] == null
                    || scopeProgs[i][3] == null) {
                return false;
            }
        }
        return lineProgram != 0 && blurProgram != 0 && fastBrightProgram != 0
                && fadeProgram != 0 && dm1Program != 0 && dm2Program != 0
                && dm1Frame != null && dm1Beat != null && dm2Frame != null
                && dm2Beat != null;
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
        for (int i = 0; i < SCOPES; i++) {
            setCommon(scopeCtx[i], beat);
            scopeCtx[i].wave = wave576;
        }
        setCommon(dm1Ctx, beat);
        setCommon(dm2Ctx, beat);
        dm1Ctx.wave = wave576;
        dm2Ctx.wave = wave576;

        // ---- root ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCurrent]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        for (int i = 0; i < SCOPES; i++) {
            drawSuperScope(i);
        }
        runTexPass(blurProgram, rootTex[rootCurrent], rootFbo[1 - rootCurrent],
                blurSource, () -> GLES20.glUniform2f(blurTexel, 1f / SRC_W, 1f / SRC_H));
        rootCurrent = 1 - rootCurrent;
        copyToBuffer(rootTex[rootCurrent]);

        // ---- list 1: restore max, DM zoom-in, fade 2, replace frame ----
        blendFromBuffer(list1Fbo[list1Current]);
        dm1Frame.exec(dm1Ctx);
        if (beat) {
            dm1Beat.exec(dm1Ctx);
        }
        runDmPass(dm1Program, list1Tex[list1Current], list1Fbo[1 - list1Current],
                dmZoomInSource, dmZoomInSize, dmZoomInT, dmZoomInG, dmZoomInK,
                dmZoomInF, dm1Ctx);
        list1Current = 1 - list1Current;
        runTexPass(fadeProgram, list1Tex[list1Current], list1Fbo[1 - list1Current],
                fadeSource, () -> GLES20.glUniform1f(fadeParam, 2f));
        list1Current = 1 - list1Current;
        copyTexture(list1Tex[list1Current], rootFbo[rootCurrent]);

        // ---- root Stack restore (max) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCurrent]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GL_MAX_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        drawPlainQuad(bufferTex[0]);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glDisable(GLES20.GL_BLEND);

        // ---- list 2: restore max, DM zoom-out, max-blend frame ----
        blendFromBuffer(list2Fbo[list2Current]);
        dm2Frame.exec(dm2Ctx);
        if (beat) {
            dm2Beat.exec(dm2Ctx);
        }
        runDmPass(dm2Program, list2Tex[list2Current], list2Fbo[1 - list2Current],
                dmZoomOutSource, dmZoomOutSize, dmZoomOutT, dmZoomOutG,
                dmZoomOutK, dmZoomOutF, dm2Ctx);
        list2Current = 1 - list2Current;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCurrent]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GL_MAX_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        drawPlainQuad(list2Tex[list2Current]);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glDisable(GLES20.GL_BLEND);

        // ---- FastBright twice ----
        for (int i = 0; i < 2; i++) {
            runTexPass(fastBrightProgram, rootTex[rootCurrent], rootFbo[1 - rootCurrent],
                    fastBrightSource, null);
            rootCurrent = 1 - rootCurrent;
        }
        if (Boolean.getBoolean("speed.dumpBuffer0")) {
            return bufferTex[0];
        }
        return rootTex[rootCurrent];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- SuperScope: line mode, replace blend, 2px ----

    private void drawSuperScope(int index) {
        Eel.Context ctx = scopeCtx[index];
        if (!scopeInited[index]) {
            scopeProgs[index][3].exec(ctx);
            scopeInited[index] = true;
        }
        scopeProgs[index][1].exec(ctx);
        int n = Math.min((int) ctx.get("n"), MAX_POINTS);
        if (Boolean.getBoolean("speed.debug")) {
            System.out.printf("scope %d n=%d x=%.3f y=%.3f%n", index, n,
                    ctx.get("x"), ctx.get("y"));
        }
        int color = avsToArgb(SCOPE_COLORS[index]);
        lineFloats = 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            scopeProgs[index][0].exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f && candraw) {
                addThickSegment(lx, ly, px, py, color, 2);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        if (lineFloats == 0) {
            return;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCurrent]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineUpload.clear();
        lineUpload.put(lineData, 0, lineFloats).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineFloats * 4, lineUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, lineFloats / 5);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private void addThickSegment(int x1, int y1, int x2, int y2, int color, int lw) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float len = (float) Math.sqrt(dx * dx + dy * dy);
        if (len < 0.0001f) {
            return;
        }
        float half = lw / 2f;
        float ux = dx / len;
        float uy = dy / len;
        float ax = x1 - ux * half;
        float ay = y1 - uy * half;
        float bx = x2 + ux * half;
        float by = y2 + uy * half;
        float px = -uy * half;
        float py = ux * half;
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;
        addLineVert(ax + px, ay + py, r, g, b);
        addLineVert(ax - px, ay - py, r, g, b);
        addLineVert(bx + px, by + py, r, g, b);
        addLineVert(bx + px, by + py, r, g, b);
        addLineVert(ax - px, ay - py, r, g, b);
        addLineVert(bx - px, by - py, r, g, b);
    }

    private void addLineVert(float x, float y, int r, int g, int b) {
        if (lineFloats + 5 > lineData.length) {
            return;
        }
        lineData[lineFloats++] = x;
        lineData[lineFloats++] = y;
        lineData[lineFloats++] = r / 255f;
        lineData[lineFloats++] = g / 255f;
        lineData[lineFloats++] = b / 255f;
    }

    private static int avsToArgb(int c) {
        int b = c & 0xFF;
        int g = (c >> 8) & 0xFF;
        int r = (c >> 16) & 0xFF;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    // ---- passes ----

    private interface PassSetup {
        void apply();
    }

    private void runTexPass(int program, int sourceTex, int destFbo,
                            int sourceLocation, PassSetup setup) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(program);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(sourceLocation, 0);
        if (setup != null) {
            setup.apply();
        }
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void runDmPass(int program, int sourceTex, int destFbo, int sourceLocation,
                           int sizeLocation, int tLocation, int gLocation,
                           int kLocation, int fLocation, Eel.Context ctx) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(program);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(sourceLocation, 0);
        GLES20.glUniform2f(sizeLocation, SRC_W, SRC_H);
        GLES20.glUniform1f(tLocation, ctx.get("t"));
        GLES20.glUniform1f(gLocation, ctx.get("g"));
        GLES20.glUniform1f(kLocation, ctx.get("k"));
        GLES20.glUniform1f(fLocation, ctx.get("f"));
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void blendFromBuffer(int destFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GL_MAX_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        drawPlainQuad(bufferTex[0]);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private void copyToBuffer(int sourceTex) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bufferFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        drawPlainQuad(sourceTex);
    }

    private void copyTexture(int sourceTex, int destFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        drawPlainQuad(sourceTex);
    }

    /** Draws a texture 1:1 with the plain blit shader (no blending). */
    private void drawPlainQuad(int texture) {
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, texture);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurTexel, 0f, 0f);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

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

    private boolean ensureTargets() {
        GLES20.glGenTextures(2, rootTex, 0);
        GLES20.glGenFramebuffers(2, rootFbo, 0);
        GLES20.glGenTextures(2, list1Tex, 0);
        GLES20.glGenFramebuffers(2, list1Fbo, 0);
        GLES20.glGenTextures(2, list2Tex, 0);
        GLES20.glGenFramebuffers(2, list2Fbo, 0);
        GLES20.glGenTextures(1, bufferTex, 0);
        GLES20.glGenFramebuffers(1, bufferFbo, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(rootFbo[i], rootTex[i])
                    || !makeTarget(list1Fbo[i], list1Tex[i])
                    || !makeTarget(list2Fbo[i], list2Tex[i])) {
                return false;
            }
        }
        if (!makeTarget(bufferFbo[0], bufferTex[0])) {
            return false;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        rootCurrent = 0;
        list1Current = 0;
        list2Current = 0;
        targetsReady = true;
        return true;
    }

    private boolean makeTarget(int fbo, int tex) {
        SpectrumRenderer.setupFeedbackTarget(fbo, tex, SRC_W, SRC_H);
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
