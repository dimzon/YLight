package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "UnConeD - Zero-G Maze II" (bundle 65).
 *
 * <p>Root clears nothing (mode=0), but every frame its persistent list
 * (blendIn/Out=0) is replaced by the nested beat-only list's colour: a
 * one-point additive SuperScope F2.0.0 at the centre adds a random hue, and
 * a Trans with code d=0 fills the whole buffer with that centre pixel; the
 * accumulated colour is uniform. Root list 1 is detached (blendOut=0):
 * persistent buffer L each frame loses 5 per channel (Fadeout 5), gets 20
 * additive 2px SuperScope F1.2 waveform points (EEL F1.2|0..3), then Stack
 * [0,0,1] averages L into global buffer 0; on beats a nested list copies L,
 * applies Trans y=0.1 (rect, non-subpixel, blend=1: each pixel becomes
 * avg(L[y,x], L[110,x])), Stack [0,0,2] adds that onto buffer 0 and
 * replaces L. Dynamic Movement F3 (33x33, rect, subpixel=0, blend=1, wrap,
 * source buffer 0, EEL F3|0..3 3D maze) blends the warped buffer 0 over the
 * uniform background colour.</p>
 */
final class ZeroGViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/UnConeD - Zero-G Maze II.avs";

    // LineMode: -2147352575 & 0x7FFFFFFF = 0x00020001 -> add, 2px lines.
    private static final int LINE_WIDTH = 2;

    // DM F3: subpixel=0, rectcoords=1, xres=32 (33), yres=32 (33),
    // blend=1, wrap=1, buffern=1 (buffer 0), nomove=0.
    private static final int DM_G = 33;

    // Trans y=0.1 (rect, subpixel=0, wrap=0): source row is always 110.
    private static final int TRANS_ROW = 110;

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
            + "uniform float uAlpha;\n"
            + "void main(){ gl_FragColor=vec4(vColor,uAlpha); }\n";

    // Fadeout 5 (colour 0): subtract 5 from each channel, clamp to zero.
    static final String FADEOUT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(c-5.0,vec3(0.0))/255.0,1.0);\n"
            + "}\n";

    // Stack blend 1: dst = avg(dst, src).
    static final String STACK_AVG_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uBuf;\n"
            + "uniform sampler2D uL;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uBuf,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uL,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((a+b)*0.5)/255.0,1.0);\n"
            + "}\n";

    // Stack blend 2: dst = min(255, dst + src).
    static final String STACK_ADD_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uBuf;\n"
            + "uniform sampler2D uT;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uBuf,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uT,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(a+b,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    // Trans F1.4.0 (y=0.1, rect, non-subpixel, wrap=0, blend=1):
    // out(x,y) = avg(in(x,y), in(x,110)).
    static final String TRANS_ROW_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " vec3 c=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 r=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(110.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((c+r)*0.5)/255.0,1.0);\n"
            + "}\n";

    // DM F3: CPU map holds wrapped nearest source pixel (16-bit index in RG)
    // and alpha (B); the shader samples buffer 0 there and blendAdj-blends it
    // over the uniform background colour.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uMap;\n"
            + "uniform vec3 uBg;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec3 m=floor(texture2D(uMap,vUv).rgb*255.0+0.5);\n"
            + " float idx=m.r*256.0+m.g;\n"
            + " float sx=mod(idx,uSize.x);\n"
            + " float sy=floor(idx/uSize.x);\n"
            + " vec3 src=floor(texture2D(uSrc,vec2((sx+0.5)/uSize.x,1.0-(sy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 dst=floor(uBg+0.5);\n"
            + " float a=m.b;\n"
            + " vec3 diff=(src-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    private static final class Scope {
        final Eel.Context ctx;
        final Eel.Program point;
        final Eel.Program frame;
        final Eel.Program beat;
        final Eel.Program init;
        boolean inited;

        Scope(Eel.Globals globals, String prefix) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            point = GeneratedEel.program(PRESET + "|" + prefix + "|0");
            frame = GeneratedEel.program(PRESET + "|" + prefix + "|1");
            beat = GeneratedEel.program(PRESET + "|" + prefix + "|2");
            init = GeneratedEel.program(PRESET + "|" + prefix + "|3");
        }
    }

    // Persistent list L (root[1]) and global buffer 0.
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    private final int[] b0Tex = new int[2];
    private final int[] b0Fbo = new int[2];
    private int b0Cur;
    // Per-frame output (DM result) and CPU map.
    private final int[] outTex = new int[1];
    private final int[] outFbo = new int[1];
    private final int[] mapTex = new int[1];
    private final int[] dmGridTex = new int[3];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final ByteBuffer mapBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster(true);
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope scopeLines = new Scope(globals, "F1.2");
    private final Scope scopeDot = new Scope(globals, "F2.0.0");
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat, dmInit;
    private boolean dmInited;
    private final float[] gridX = new float[DM_G * DM_G];
    private final float[] gridY = new float[DM_G * DM_G];
    private final float[] gridA = new float[DM_G * DM_G];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    // Uniform background colour C (root list B buffer: accumulated dot hue).
    private int bgR, bgG, bgB;

    private int lineProgram, fadeoutProgram, stackAvgProgram;
    private int stackAddProgram, transRowProgram, dmProgram;
    private int linePosition, lineColor, lineResolution, lineAlpha;
    private int texPosition, texUv;
    private int fadeSource;
    private int stackAvgBuf, stackAvgL;
    private int stackAddBuf, stackAddT;
    private int transRowSource, transRowSize;
    private int dmSrc, dmMap, dmBg, dmSize;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    ZeroGViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F3|0");
        dmFrame = GeneratedEel.program(PRESET + "|F3|1");
        dmBeat = GeneratedEel.program(PRESET + "|F3|2");
        dmInit = GeneratedEel.program(PRESET + "|F3|3");
    }

    void init(int line, int fadeout, int stackAvg, int stackAdd,
              int transRow, int dm) {
        lineProgram = line;
        fadeoutProgram = fadeout;
        stackAvgProgram = stackAvg;
        stackAddProgram = stackAdd;
        transRowProgram = transRow;
        dmProgram = dm;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        lineAlpha = GLES20.glGetUniformLocation(line, "uAlpha");
        texPosition = GLES20.glGetAttribLocation(fadeout, "aPos");
        texUv = GLES20.glGetAttribLocation(fadeout, "aUv");
        fadeSource = GLES20.glGetUniformLocation(fadeout, "uTex");
        stackAvgBuf = GLES20.glGetUniformLocation(stackAvg, "uBuf");
        stackAvgL = GLES20.glGetUniformLocation(stackAvg, "uL");
        stackAddBuf = GLES20.glGetUniformLocation(stackAdd, "uBuf");
        stackAddT = GLES20.glGetUniformLocation(stackAdd, "uT");
        transRowSource = GLES20.glGetUniformLocation(transRow, "uTex");
        transRowSize = GLES20.glGetUniformLocation(transRow, "uSize");
        dmSrc = GLES20.glGetUniformLocation(dm, "uSrc");
        dmMap = GLES20.glGetUniformLocation(dm, "uMap");
        dmBg = GLES20.glGetUniformLocation(dm, "uBg");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
    }

    boolean isReady() {
        if (lineProgram == 0 || fadeoutProgram == 0 || stackAvgProgram == 0
                || stackAddProgram == 0 || transRowProgram == 0
                || dmProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmBeat == null
                || dmInit == null) {
            return false;
        }
        return scopeLines.point != null && scopeLines.init != null
                && scopeLines.frame != null && scopeLines.beat != null
                && scopeDot.point != null && scopeDot.init != null
                && scopeDot.beat != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        setCommon(scopeLines.ctx, beat);
        scopeLines.ctx.wave = wave576;
        setCommon(scopeDot.ctx, beat);
        scopeDot.ctx.wave = wave576;
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;

        // ---- root[1] detached list: persistent L + Stack -> buffer 0 ----
        // Fadeout 5 (subtract 5 per channel).
        int next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fadeoutProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(fadeSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        // SuperScope F1.2: 20 points, additive 2px lines into L in place.
        lineRaster.clear();
        runLines(scopeLines, beat);
        drawLinesAdd(lFbo[lCur]);

        // Stack [0,0,1]: buffer0 = avg(buffer0, L).
        int nextB = 1 - b0Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, b0Fbo[nextB]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(stackAvgProgram);
        bindTexture(GLES20.GL_TEXTURE0, b0Tex[b0Cur]);
        GLES20.glUniform1i(stackAvgBuf, 0);
        bindTexture(GLES20.GL_TEXTURE1, lTex[lCur]);
        GLES20.glUniform1i(stackAvgL, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        b0Cur = nextB;

        // Nested beat list: Trans y=0.1 (blend 1) -> T; Stack add T into
        // buffer 0; blendOut replace L = T.
        if (beat) {
            next = 1 - lCur;
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(transRowProgram);
            bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
            GLES20.glUniform1i(transRowSource, 0);
            GLES20.glUniform2f(transRowSize, SRC_W, SRC_H);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            lCur = next;

            nextB = 1 - b0Cur;
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, b0Fbo[nextB]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(stackAddProgram);
            bindTexture(GLES20.GL_TEXTURE0, b0Tex[b0Cur]);
            GLES20.glUniform1i(stackAddBuf, 0);
            bindTexture(GLES20.GL_TEXTURE1, lTex[lCur]);
            GLES20.glUniform1i(stackAddT, 1);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            bindTexture(GLES20.GL_TEXTURE1, 0);
            b0Cur = nextB;
        }

        // ---- root[2] list B: beat-only dot + Trans d=0 -> uniform colour ----
        if (beat) {
            updateBackgroundColor(true);
        }

        // ---- root[3] Dynamic Movement F3 over uniform background ----
        computeDmMap(beat);
        int bgCol = ((bgR & 255) << 16) | ((bgG & 255) << 8) | (bgB & 255);
        agl.dmEx(quad, outFbo[0], b0Tex[b0Cur], b0Tex[b0Cur], bgCol,
                dmGridTex[0], dmGridTex[1], dmGridTex[2], DM_G, DM_G,
                false, true, true);

        frameIndex++;
        return outTex[0];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- SuperScope F1.2 (lines, additive 2px) ----

    private void runLines(Scope scope, boolean beat) {
        Eel.Context ctx = scope.ctx;
        ctx.set("skip", 0f);
        ctx.set("red", 251f / 255f);
        ctx.set("green", 251f / 255f);
        ctx.set("blue", 251f / 255f);
        ctx.set("linesize", (float) LINE_WIDTH);
        ctx.set("drawmode", 1f);
        if (!scope.inited) {
            ctx.set("n", 100f);
            if (scope.init != null) {
                scope.init.exec(ctx);
            }
            scope.inited = true;
        }
        if (scope.frame != null) {
            scope.frame.exec(ctx);
        }
        if (beat && scope.beat != null) {
            scope.beat.exec(ctx);
        }
        int n = (int) ctx.get("n");
        if (n > 128 * 1024) {
            n = 128 * 1024;
        }
        if (n <= 0 || scope.point == null) {
            return;
        }
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            scope.point.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                if (candraw) {
                    float r = makeint255(ctx.get("red")) / 255f;
                    float g = makeint255(ctx.get("green")) / 255f;
                    float b = makeint255(ctx.get("blue")) / 255f;
                    lineRaster.raster(lx, ly, px, py, LINE_WIDTH, r, g, b);
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    private void drawLinesAdd(int targetFbo) {
        agl.drawLines(quadVbo, targetFbo, lineRaster, 1);
    }

    // ---- SuperScope F2.0.0 (dot at centre) + Trans d=0 -> uniform colour ----

    private void updateBackgroundColor(boolean beat) {
        Eel.Context ctx = scopeDot.ctx;
        ctx.set("skip", 0f);
        ctx.set("red", 251f / 255f);
        ctx.set("green", 251f / 255f);
        ctx.set("blue", 251f / 255f);
        ctx.set("linesize", (float) LINE_WIDTH);
        ctx.set("drawmode", 0f);
        if (!scopeDot.inited) {
            ctx.set("n", 100f);
            if (scopeDot.init != null) {
                scopeDot.init.exec(ctx);
            }
            scopeDot.inited = true;
        }
        if (scopeDot.frame != null) {
            scopeDot.frame.exec(ctx);
        }
        if (beat && scopeDot.beat != null) {
            scopeDot.beat.exec(ctx);
        }
        int n = (int) ctx.get("n");
        if (n > 128 * 1024) {
            n = 128 * 1024;
        }
        if (n <= 0 || scopeDot.point == null) {
            return;
        }
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            scopeDot.point.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                int r = makeint255(ctx.get("red"));
                int g = makeint255(ctx.get("green"));
                int b = makeint255(ctx.get("blue"));
                // drawmode 0: plotBlend with lineBlendMode kind 1 (add) into
                // the persistent list buffer (uniform colour): centre pixel
                // is C, so it becomes clamp(C + colour); Trans d=0 then fills
                // the whole buffer with that centre pixel.
                bgR = Math.min(255, bgR + r);
                bgG = Math.min(255, bgG + g);
                bgB = Math.min(255, bgB + b);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    // ---- Dynamic Movement F3 ----

    private void computeDmMap(boolean beat) {
        dmCtx.set("alpha", 0.5f);
        if (!dmInited) {
            if (dmInit != null) {
                dmInit.exec(dmCtx);
            }
            dmInited = true;
        }
        if (dmFrame != null) {
            dmFrame.exec(dmCtx);
        }
        if (beat && dmBeat != null) {
            dmBeat.exec(dmCtx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM_G; j++) {
            for (int i = 0; i < DM_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_G - 1);
                dmCtx.set("x", xd * 2f / SRC_W);
                dmCtx.set("y", yd * 2f / SRC_H);
                dmCtx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                dmCtx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                dmPoint.exec(dmCtx);
                // rectcoords=1
                gridX[k] = (dmCtx.get("x") + 1f) * SRC_W * 0.5f;
                gridY[k] = (dmCtx.get("y") + 1f) * SRC_H * 0.5f;
                float a = dmCtx.get("alpha");
                gridA[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], DM_G, DM_G,
                gridX, gridY, gridA);
    }

    // ---- helpers ----

    private void sampleWave(float[] wave) {
        int length = wave != null ? wave.length : 0;
        for (int i = 0; i < WAVE_POINTS; i++) {
            if (length == 0) {
                wave576[i] = 0f;
                continue;
            }
            int idx = (int) ((long) i * length / WAVE_POINTS);
            float s = wave[Math.min(idx, length - 1)];
            wave576[i] = s < -1f ? -1f : Math.min(s, 1f);
        }
    }

    private float waveAt(float frac) {
        float pos = (frac < 0f ? 0f : Math.min(frac, 1f)) * (WAVE_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, WAVE_POINTS - 1);
        float f = pos - lo;
        return wave576[lo] * (1f - f) + wave576[hi] * f;
    }

    private static int makeint255(float t) {
        if (t <= 0f) {
            return 0;
        }
        if (t >= 1f) {
            return 255;
        }
        return (int) (t * 255f);
    }

    private boolean ensureTargets() {
        GLES20.glGenTextures(2, lTex, 0);
        GLES20.glGenFramebuffers(2, lFbo, 0);
        GLES20.glGenTextures(2, b0Tex, 0);
        GLES20.glGenFramebuffers(2, b0Fbo, 0);
        GLES20.glGenTextures(1, outTex, 0);
        GLES20.glGenFramebuffers(1, outFbo, 0);
        GLES20.glGenTextures(1, mapTex, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(lFbo[i], lTex[i])
                    || !makeTarget(b0Fbo[i], b0Tex[i])) {
                return false;
            }
        }
        if (!makeTarget(outFbo[0], outTex[0])) {
            return false;
        }
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mapTex[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, SRC_W, SRC_H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, mapBytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        lCur = 0;
        b0Cur = 0;
        targetsReady = true;
        return true;
    }

    private boolean makeTarget(int fbo, int tex) {
        SpectrumRenderer.setupFeedbackTarget(fbo, tex, SRC_W, SRC_H);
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
