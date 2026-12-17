package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "S_KuPeRS - Chinook" (bundle 41).
 *
 * <p>The list buffer persists and is never blended back to the root; the
 * preset instead moves images through AVS global buffers: Stack restores
 * buffer 0 into the list, the list renders (OneTone, two 10px SuperScope
 * lines, Mirror, a custom Trans warp, Blur) and saves to buffer 1. The root
 * is then cleared to orange, warped by a 61x41 Dynamic Movement that samples
 * buffer 1, saved back to buffer 0 and doubled by FastBright.</p>
 */
final class ChinookViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET = "Winamp 5 Picks/S_KuPeRS - Chinook.avs";
    private static final int MAX_SEGMENTS = 512;
    private static final int MAX_LINE_VERTS = MAX_SEGMENTS * 6;
    private static final int GLOBAL_BUFFERS = 2;

    private static final int[] SS1_COLORS = {
            0x000080FF, 0x00FFFFFF, 0x00FF8000, 0x00FFFFFF};
    private static final int[] SS2_COLORS = {
            0x00FFFFFF, 0x00FF8000, 0x00FFFFFF, 0x000080FF};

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

    // Trans custom (effect 32767, subpixel, no wrap, blend=average):
    //   d=sqr(sin(d*2+2));
    static final String TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uMaxd;\n"
            + "void main(){\n"
            + " vec2 avs=vec2(vUv.x*uSize.x,(1.0-vUv.y)*uSize.y);\n"
            + " vec2 d0=avs-uSize*0.5;\n"
            + " float dn=length(d0)/uMaxd;\n"
            + " float r=atan(d0.y,d0.x)+1.5707963;\n"
            + " float s=sin(dn*2.0+2.0);\n"
            + " dn=s*s;\n"
            + " float dd=dn*uMaxd;\n"
            + " float rr=r-1.5707963;\n"
            + " vec2 src=uSize*0.5+vec2(cos(rr),sin(rr))*dd;\n"
            + " vec3 sampled=floor(texture2D(uTex,vec2((src.x+0.5)/uSize.x,1.0-(src.y+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 dst=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((dst+sampled)*0.5)/255.0,1.0);\n"
            + "}\n";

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

    // Dynamic Movement of the preset: rect coords, 61x41 grid, wrap,
    // alpha blend. The per-pixel EEL is translated below, the per-frame
    // variables come from the generated frame/beat programs.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uDst;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uMaxd;\n"
            + "uniform float uD1,uD2,uR1,uR2,uR3,uR4,uXm,uYm;\n"
            + "void main(){\n"
            + " float x=vUv.x*2.0-1.0;\n"
            + " float y=1.0-vUv.y*2.0;\n"
            + " x=x+uXm; y=y+uYm;\n"
            + " float d=sqrt(x*x+y*y);\n"
            + " float r=atan(x,y);\n"
            + " r=r+uR1;\n"
            + " d=d/(1.0+d)*2.0;\n"
            + " x=cos(r+uR2)*sin(d*2.0+uD1);\n"
            + " y=sin(r*2.0+uR3)*cos(d+uD2);\n"
            + " float alpha=0.66+sin(r*4.0+uR4+sin(d*2.0+uR2))*0.33;\n"
            + " vec2 src=mod(vec2((x+1.0)*uSize.x*0.5,(y+1.0)*uSize.y*0.5),uSize);\n"
            + " vec3 s=floor(texture2D(uTex,vec2((src.x+0.5)/uSize.x,1.0-(src.y+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 dst=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float a=floor(clamp(alpha,0.0,1.0)*255.0+0.5);\n"
            + " vec3 diff=(s-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    private final int[] listTex = new int[2];
    private final int[] listFbo = new int[2];
    private int listCurrent;
    private final int[] rootTex = new int[2];
    private final int[] rootFbo = new int[2];
    private int rootCurrent;
    private final int[] bufTex = new int[GLOBAL_BUFFERS];
    private final int[] bufFbo = new int[GLOBAL_BUFFERS];
    private boolean buffer0Valid;

    private final int[] lineVbo = new int[1];
    private final float[] lineData = new float[MAX_LINE_VERTS * 5];
    private int lineFloats;
    private final FloatBuffer lineUpload = ByteBuffer
            .allocateDirect(MAX_LINE_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();

    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context ss1Ctx = new Eel.Context();
    private final Eel.Context ss2Ctx = new Eel.Context();
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program ss1Point, ss1Frame, ss1Init;
    private Eel.Program ss2Point, ss2Frame, ss2Init;
    private Eel.Program dmFrame, dmBeat;
    private boolean ss1Inited, ss2Inited;
    private final int[] ss1ColorPos = new int[1];
    private final int[] ss2ColorPos = new int[1];

    private int lineProgram, mirrorProgram, transProgram, blurProgram;
    private int oneToneProgram, fastBrightProgram, dmProgram;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int mirrorSource, mirrorBits;
    private int transSource, transSize, transMaxd;
    private int blurSource, blurTexel;
    private int oneToneSource, oneToneColor, oneToneInvert, oneToneBlend, oneToneBlendAvg;
    private int fastBrightSource;
    private int dmSource, dmDst, dmSize, dmMaxd;
    private int dmD1, dmD2, dmR1, dmR2, dmR3, dmR4, dmXm, dmYm;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    void init(int line, int mirror, int trans, int blur, int oneTone, int fastBright,
              int dm) {
        lineProgram = line;
        mirrorProgram = mirror;
        transProgram = trans;
        blurProgram = blur;
        oneToneProgram = oneTone;
        fastBrightProgram = fastBright;
        dmProgram = dm;
        ss1Point = GeneratedEel.program(PRESET + "|F1.3|0");
        ss1Frame = GeneratedEel.program(PRESET + "|F1.3|1");
        ss1Init = GeneratedEel.program(PRESET + "|F1.3|3");
        ss2Point = GeneratedEel.program(PRESET + "|F1.4|0");
        ss2Frame = GeneratedEel.program(PRESET + "|F1.4|1");
        ss2Init = GeneratedEel.program(PRESET + "|F1.4|3");
        dmFrame = GeneratedEel.program(PRESET + "|F3|1");
        dmBeat = GeneratedEel.program(PRESET + "|F3|2");
        ss1Ctx.globals = globals;
        ss2Ctx.globals = globals;
        dmCtx.globals = globals;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(mirror, "aPos");
        texUv = GLES20.glGetAttribLocation(mirror, "aUv");
        mirrorSource = GLES20.glGetUniformLocation(mirror, "uTex");
        mirrorBits = GLES20.glGetUniformLocation(mirror, "uBits");
        transSource = GLES20.glGetUniformLocation(trans, "uTex");
        transSize = GLES20.glGetUniformLocation(trans, "uSize");
        transMaxd = GLES20.glGetUniformLocation(trans, "uMaxd");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurTexel = GLES20.glGetUniformLocation(blur, "uTexel");
        oneToneSource = GLES20.glGetUniformLocation(oneTone, "uTex");
        oneToneColor = GLES20.glGetUniformLocation(oneTone, "uColor");
        oneToneInvert = GLES20.glGetUniformLocation(oneTone, "uInvert");
        oneToneBlend = GLES20.glGetUniformLocation(oneTone, "uBlend");
        oneToneBlendAvg = GLES20.glGetUniformLocation(oneTone, "uBlendAvg");
        fastBrightSource = GLES20.glGetUniformLocation(fastBright, "uTex");
        dmSource = GLES20.glGetUniformLocation(dm, "uTex");
        dmDst = GLES20.glGetUniformLocation(dm, "uDst");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        dmMaxd = GLES20.glGetUniformLocation(dm, "uMaxd");
        dmD1 = GLES20.glGetUniformLocation(dm, "uD1");
        dmD2 = GLES20.glGetUniformLocation(dm, "uD2");
        dmR1 = GLES20.glGetUniformLocation(dm, "uR1");
        dmR2 = GLES20.glGetUniformLocation(dm, "uR2");
        dmR3 = GLES20.glGetUniformLocation(dm, "uR3");
        dmR4 = GLES20.glGetUniformLocation(dm, "uR4");
        dmXm = GLES20.glGetUniformLocation(dm, "uXm");
        dmYm = GLES20.glGetUniformLocation(dm, "uYm");
    }

    boolean isReady() {
        return lineProgram != 0 && mirrorProgram != 0 && transProgram != 0
                && blurProgram != 0 && oneToneProgram != 0 && fastBrightProgram != 0
                && dmProgram != 0 && ss1Point != null && ss1Frame != null
                && ss1Init != null && ss2Point != null && ss2Frame != null
                && ss2Init != null && dmFrame != null && dmBeat != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        ss1Ctx.wave = wave576;
        ss2Ctx.wave = wave576;
        dmCtx.wave = wave576;
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        frameIndex++;
        setCommon(ss1Ctx, beat);
        setCommon(ss2Ctx, beat);
        setCommon(dmCtx, beat);

        // ---- inner list (persistent buffer) ----
        // Stack [1,0,1]: restore buffer 0 with average blend.
        if (buffer0Valid) {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, listFbo[listCurrent]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendColor(0f, 0f, 0f, 0.5f);
            GLES20.glBlendFunc(GLES20.GL_CONSTANT_ALPHA,
                    GLES20.GL_ONE_MINUS_CONSTANT_ALPHA);
            drawTexQuad(bufTex[0]);
            GLES20.glDisable(GLES20.GL_BLEND);
        }
        // OneTone [1,0x808080,0,0,0] in place is not possible; ping-pong.
        int next = 1 - listCurrent;
        runTexPass(oneToneProgram, listTex[listCurrent], listFbo[next],
                oneToneSource, () -> {
                    ToneFadeGl.setOnetone(oneToneColor, oneToneInvert, oneToneBlend,
                            oneToneBlendAvg, new int[]{1, 8421504, 0, 0, 0});
                });
        listCurrent = next;
        // Two SuperScopes with 10px replace-blended lines.
        drawSuperScope(ss1Ctx, ss1Point, ss1Frame, ss1Init, ss1ColorPos,
                SS1_COLORS, ss1Inited);
        ss1Inited = true;
        drawSuperScope(ss2Ctx, ss2Point, ss2Frame, ss2Init, ss2ColorPos,
                SS2_COLORS, ss2Inited);
        ss2Inited = true;
        // Mirror mode 5 (bits 1 and 4).
        next = 1 - listCurrent;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, listFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(mirrorProgram);
        bindTexture(GLES20.GL_TEXTURE0, listTex[listCurrent]);
        GLES20.glUniform1i(mirrorSource, 0);
        MirrorGl.setBits(mirrorBits, 5);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        listCurrent = next;
        // Trans custom warp with average blend.
        next = 1 - listCurrent;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, listFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(transProgram);
        bindTexture(GLES20.GL_TEXTURE0, listTex[listCurrent]);
        GLES20.glUniform1i(transSource, 0);
        GLES20.glUniform2f(transSize, SRC_W, SRC_H);
        GLES20.glUniform1f(transMaxd, maxDist());
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        listCurrent = next;
        // Blur.
        next = 1 - listCurrent;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, listFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, listTex[listCurrent]);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurTexel, 1f / SRC_W, 1f / SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        listCurrent = next;
        // Stack [0,1,0]: save the list to buffer 1.
        copyToBuffer(1, listTex[listCurrent]);

        // ---- root ----
        // Clear [1,orange,0,0,0]: replace the frame with orange.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[rootCurrent]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(255 / 255f, 128 / 255f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        // Dynamic Movement sampling buffer 1.
        dmFrame.exec(dmCtx);
        if (beat) {
            dmBeat.exec(dmCtx);
        }
        next = 1 - rootCurrent;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rootFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(dmProgram);
        bindTexture(GLES20.GL_TEXTURE0, bufTex[1]);
        GLES20.glUniform1i(dmSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, rootTex[rootCurrent]);
        GLES20.glUniform1i(dmDst, 1);
        GLES20.glUniform2f(dmSize, SRC_W, SRC_H);
        GLES20.glUniform1f(dmMaxd, maxDist());
        GLES20.glUniform1f(dmD1, dmCtx.get("d1"));
        GLES20.glUniform1f(dmD2, dmCtx.get("d2"));
        GLES20.glUniform1f(dmR1, dmCtx.get("r1"));
        GLES20.glUniform1f(dmR2, dmCtx.get("r2"));
        GLES20.glUniform1f(dmR3, dmCtx.get("r3"));
        GLES20.glUniform1f(dmR4, dmCtx.get("r4"));
        GLES20.glUniform1f(dmXm, dmCtx.get("xm"));
        GLES20.glUniform1f(dmYm, dmCtx.get("ym"));
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        rootCurrent = next;
        // Stack [0,0,0]: save the root to buffer 0.
        copyToBuffer(0, rootTex[rootCurrent]);
        buffer0Valid = true;
        // FastBright(0): double.
        next = 1 - rootCurrent;
        runTexPass(fastBrightProgram, rootTex[rootCurrent], rootFbo[next],
                fastBrightSource, null);
        rootCurrent = next;
        if (Boolean.getBoolean("chinook.debug") && frameIndex % 10 == 0) {
            System.out.printf("chinook f=%d d1=%.4f d2=%.4f r1=%.4f r2=%.4f r3=%.4f r4=%.4f xm=%.4f ym=%.4f%n",
                    frameIndex, dmCtx.get("d1"), dmCtx.get("d2"), dmCtx.get("r1"),
                    dmCtx.get("r2"), dmCtx.get("r3"), dmCtx.get("r4"),
                    dmCtx.get("xm"), dmCtx.get("ym"));
        }
        if (Boolean.getBoolean("chinook.dumpList")) {
            return listTex[listCurrent];
        }
        if (Boolean.getBoolean("chinook.dumpBuffer0")) {
            return bufTex[0];
        }
        if (Boolean.getBoolean("chinook.dumpBuffer1")) {
            return bufTex[1];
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

    // ---- SuperScope: n=2 crosshair lines, 10px, replace blend ----

    private void drawSuperScope(Eel.Context ctx, Eel.Program point,
                                Eel.Program frame, Eel.Program init,
                                int[] colorPos, int[] colors, boolean inited) {
        if (!inited) {
            init.exec(ctx);
        }
        frame.exec(ctx);
        int color = cycleColor(colors, colorPos);
        int n = Math.min((int) ctx.get("n"), MAX_SEGMENTS);
        lineFloats = 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            point.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f && candraw) {
                addThickSegment(lx, ly, px, py, color, 10);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        if (lineFloats == 0) {
            return;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, listFbo[listCurrent]);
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

    /** One segment expanded to a quad of the given width (AVS draws lw blocks). */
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

    /** r_sscope color cycle: one step per frame, 64 steps between colors. */
    private static int cycleColor(int[] colors, int[] pos) {
        pos[0]++;
        int cycle = colors.length * 64;
        if (pos[0] >= cycle) {
            pos[0] = 0;
        }
        int p = pos[0] / 64;
        int rem = pos[0] & 63;
        int c1 = colors[p];
        int c2 = colors[p + 1 < colors.length ? p + 1 : 0];
        int b1 = c1 & 0xFF;
        int g1 = (c1 >> 8) & 0xFF;
        int r1 = (c1 >> 16) & 0xFF;
        int b2 = c2 & 0xFF;
        int g2 = (c2 >> 8) & 0xFF;
        int r2 = (c2 >> 16) & 0xFF;
        int rr = (r1 * (63 - rem) + r2 * rem) / 64;
        int gg = (g1 * (63 - rem) + g2 * rem) / 64;
        int bb = (b1 * (63 - rem) + b2 * rem) / 64;
        return 0xFF000000 | (rr << 16) | (gg << 8) | bb;
    }

    // ---- helpers ----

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

    private void copyToBuffer(int slot, int sourceTex) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bufFbo[slot]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        // Plain texture copy: the mirror pass with an empty bitmask.
        GLES20.glUseProgram(mirrorProgram);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(mirrorSource, 0);
        MirrorGl.setBits(mirrorBits, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void drawTexQuad(int texture) {
        GLES20.glUseProgram(mirrorProgram);
        bindTexture(GLES20.GL_TEXTURE0, texture);
        GLES20.glUniform1i(mirrorSource, 0);
        MirrorGl.setBits(mirrorBits, 0);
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

    private static float maxDist() {
        return (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
    }

    private boolean ensureTargets() {
        GLES20.glGenTextures(2, listTex, 0);
        GLES20.glGenFramebuffers(2, listFbo, 0);
        GLES20.glGenTextures(2, rootTex, 0);
        GLES20.glGenFramebuffers(2, rootFbo, 0);
        GLES20.glGenTextures(GLOBAL_BUFFERS, bufTex, 0);
        GLES20.glGenFramebuffers(GLOBAL_BUFFERS, bufFbo, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(listFbo[i], listTex[i]) || !makeTarget(rootFbo[i], rootTex[i])) {
                return false;
            }
        }
        for (int i = 0; i < GLOBAL_BUFFERS; i++) {
            if (!makeTarget(bufFbo[i], bufTex[i])) {
                return false;
            }
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        listCurrent = 0;
        rootCurrent = 0;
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
