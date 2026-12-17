package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;

/**
 * GL port of "s_kupers - gace" (bundle 28).
 *
 * <p>Root never clears and is replaced by the persistent outer list. Order:
 * ColorMap 1 (max-channel key, replace, random map on beat, tweened),
 * Dynamic Movement on a 33x25 grid sampling global buffer 0 (saved by the
 * previous frame's inner list) with alpha blend, FastBright double, then the
 * inner list (cleared + averaged with the outer frame, Mirror, FastBright
 * halve, seven 10px replace SuperScope lines, Blur, Stack save to buffer 0),
 * two Blurs, Invert and ColorMap 2 (max-channel key, map - pixel).</p>
 */
final class GaceViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int SCOPES = 7;
    private static final int GRID_X = 33;
    private static final int GRID_Y = 25;
    private static final String PRESET = "Community Picks/s_kupers - gace.avs";

    // ColorMap 1: cmKey=4 (max channel), blend 0 (replace), cycle 1 (random
    // enabled map on beat), speed 8. Maps 0..3 are enabled single colours.
    private static final int CM1_SPEED = 8;
    private static final int[] CM1_COLORS = {0x7aea15, 0xf06f0f, 0x7a14eb, 0xe41b7a};
    private static final boolean[] CM1_ENABLED = {
            true, true, true, true, false, false, false, false};

    // ColorMap 2: cmKey=4, blend 6 (mapped - pixel), cycle 0, map 0.
    private static final int[] CM2_GRAY = {
            255,250,244,238,232,226,221,215,209,203,197,191,186,180,174,168,
            162,157,151,145,139,133,127,122,116,110,104,98,93,87,81,75,
            69,63,58,52,46,40,34,29,23,17,11,5,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,0,4,9,14,
            19,24,29,34,39,44,49,54,59,64,68,73,78,83,88,93,
            98,103,108,113,118,123,128,132,137,142,147,152,157,162,167,172,
            177,182,187,192,196,201,206,211,216,221,226,231,236,241,246,251,
            255,250,245,239,234,228,223,217,212,206,201,196,190,185,179,174,
            168,163,157,152,147,141,136,130,125,119,114,108,103,98,92,87,
            81,76,70,65,59,54,49,43,38,32,27,21,16,10,5,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
            255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,255,
    };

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

    static final String CM1_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform vec3 uColor;\n"
            + "void main(){ gl_FragColor=vec4(uColor,1.0); }\n";

    static final String CM2_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float key=max(p.r,max(p.g,p.b));\n"
            + " float u=(key+0.5)/256.0;\n"
            + " vec3 m=floor(texture2D(uMap,vec2(u,0.5)).rgb*255.0+0.5);\n"
            + " vec3 o=max(m-p,vec3(0.0));\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String FASTBRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uDir;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " if (uDir>0.5) c=floor(c*0.5);\n"
            + " else c=min(c*2.0,vec3(255.0));\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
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

    static final String INVERT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4((255.0-c)/255.0,1.0);\n"
            + "}\n";

    // List clear (black) blended with the parent by average = parent / 2.
    static final String HALF_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor(c*0.5)/255.0,1.0);\n"
            + "}\n";

    static final String COPY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){ gl_FragColor=texture2D(uTex,vUv); }\n";

    // Dynamic Movement (r_dmove): 33x25 grid computed on the CPU from the
    // preset EEL point code and passed as two RGBA textures (24-bit sx and
    // sy in RGB, alpha in uGX.a). Bilinear grid interpolation, wrap,
    // subpixel bilinear sampling of buffer 0, then alpha blend with the
    // current pixel using AVS' truncating integer arithmetic.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uGX;\n"
            + "uniform sampler2D uGY;\n"
            + "uniform vec2 uSize;\n"
            + "uniform vec2 uCell;\n"
            + "float dec24(vec3 c){\n"
            + " vec3 b=floor(c*255.0+0.5);\n"
            + " return (b.r+b.g*256.0+b.b*65536.0)/16777215.0*65536.0-32768.0;\n"
            + "}\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float gxf=px*32.0/(uSize.x-1.0);\n"
            + " float gyf=py*24.0/(uSize.y-1.0);\n"
            + " float i0=min(floor(gxf),31.0);\n"
            + " float j0=min(floor(gyf),23.0);\n"
            + " float fx=gxf-i0;\n"
            + " float fy=gyf-j0;\n"
            + " vec2 t00=vec2((i0+0.5)*uCell.x,(j0+0.5)*uCell.y);\n"
            + " vec2 t10=vec2((i0+1.5)*uCell.x,(j0+0.5)*uCell.y);\n"
            + " vec2 t01=vec2((i0+0.5)*uCell.x,(j0+1.5)*uCell.y);\n"
            + " vec2 t11=vec2((i0+1.5)*uCell.x,(j0+1.5)*uCell.y);\n"
            + " float sx=((dec24(texture2D(uGX,t00).rgb)*(1.0-fx)+dec24(texture2D(uGX,t10).rgb)*fx)*(1.0-fy)\n"
            + "  +(dec24(texture2D(uGX,t01).rgb)*(1.0-fx)+dec24(texture2D(uGX,t11).rgb)*fx)*fy);\n"
            + " float sy=((dec24(texture2D(uGY,t00).rgb)*(1.0-fx)+dec24(texture2D(uGY,t10).rgb)*fx)*(1.0-fy)\n"
            + "  +(dec24(texture2D(uGY,t01).rgb)*(1.0-fx)+dec24(texture2D(uGY,t11).rgb)*fx)*fy);\n"
            + " float al=((floor(texture2D(uGX,t00).a*255.0+0.5)*(1.0-fx)+floor(texture2D(uGX,t10).a*255.0+0.5)*fx)*(1.0-fy)\n"
            + "  +(floor(texture2D(uGX,t01).a*255.0+0.5)*(1.0-fx)+floor(texture2D(uGX,t11).a*255.0+0.5)*fx)*fy)/255.0;\n"
            + " sx=mod(sx,uSize.x);\n"
            + " sy=mod(sy,uSize.y);\n"
            + " vec3 src=floor(texture2D(uSrc,vec2((sx+0.5)/uSize.x,1.0-(sy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 dst=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float a=floor(al*255.0+0.5);\n"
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

        Scope(Eel.Globals globals, String preset, int index) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            point = GeneratedEel.program(preset + "|F1.3." + index + "|0");
            frame = GeneratedEel.program(preset + "|F1.3." + index + "|1");
            beat = GeneratedEel.program(preset + "|F1.3." + index + "|2");
            init = GeneratedEel.program(preset + "|F1.3." + index + "|3");
        }
    }

    private final int[] list1Tex = new int[2];
    private final int[] list1Fbo = new int[2];
    private int list1Cur;
    private final int[] list2Tex = new int[2];
    private final int[] list2Fbo = new int[2];
    private int list2Cur;
    private final int[] buf0Tex = new int[1];
    private final int[] buf0Fbo = new int[1];
    private final int[] gridTex = new int[2];
    private final int[] cm2LutTex = new int[1];
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster();
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Random random = new Random(1234);

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope[] scopes = new Scope[SCOPES];
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final float[] gridX = new float[GRID_X * GRID_Y];
    private final float[] gridY = new float[GRID_X * GRID_Y];
    private final float[] gridA = new float[GRID_X * GRID_Y];
    private final ByteBuffer gridBytes = ByteBuffer
            .allocateDirect(GRID_X * GRID_Y * 4 * 2)
            .order(ByteOrder.nativeOrder());

    private int lineProgram, cm1Program, cm2Program, mirrorProgram, fastBrightProgram;
    private int blurProgram, invertProgram, halfProgram, copyProgram, dmProgram;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int cm1Color;
    private int cm2Source, cm2Map;
    private int mirrorSource, mirrorBits;
    private int fastBrightSource, fastBrightDir;
    private int blurSource, blurTexel;
    private int invertSource;
    private int halfSource;
    private int copySource;
    private int dmSource, dmSrc2, dmGX, dmGY, dmSize, dmCell;

    private int cmStep, cmCurrent, cmNext;
    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    void init(int line, int cm1, int cm2, int mirror, int fastBright, int blur,
              int invert, int half, int copy, int dm) {
        lineProgram = line;
        cm1Program = cm1;
        cm2Program = cm2;
        mirrorProgram = mirror;
        fastBrightProgram = fastBright;
        blurProgram = blur;
        invertProgram = invert;
        halfProgram = half;
        copyProgram = copy;
        dmProgram = dm;
        for (int i = 0; i < SCOPES; i++) {
            scopes[i] = new Scope(globals, PRESET, i + 3);
        }
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F1.1|0");
        dmFrame = GeneratedEel.program(PRESET + "|F1.1|1");
        dmBeat = GeneratedEel.program(PRESET + "|F1.1|2");
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(blur, "aPos");
        texUv = GLES20.glGetAttribLocation(blur, "aUv");
        cm1Color = GLES20.glGetUniformLocation(cm1, "uColor");
        cm2Source = GLES20.glGetUniformLocation(cm2, "uTex");
        cm2Map = GLES20.glGetUniformLocation(cm2, "uMap");
        mirrorSource = GLES20.glGetUniformLocation(mirror, "uTex");
        mirrorBits = GLES20.glGetUniformLocation(mirror, "uBits");
        fastBrightSource = GLES20.glGetUniformLocation(fastBright, "uTex");
        fastBrightDir = GLES20.glGetUniformLocation(fastBright, "uDir");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurTexel = GLES20.glGetUniformLocation(blur, "uTexel");
        invertSource = GLES20.glGetUniformLocation(invert, "uTex");
        halfSource = GLES20.glGetUniformLocation(half, "uTex");
        copySource = GLES20.glGetUniformLocation(copy, "uTex");
        dmSource = GLES20.glGetUniformLocation(dm, "uTex");
        dmSrc2 = GLES20.glGetUniformLocation(dm, "uSrc");
        dmGX = GLES20.glGetUniformLocation(dm, "uGX");
        dmGY = GLES20.glGetUniformLocation(dm, "uGY");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        dmCell = GLES20.glGetUniformLocation(dm, "uCell");
    }

    boolean isReady() {
        if (lineProgram == 0 || cm1Program == 0 || cm2Program == 0
                || mirrorProgram == 0 || fastBrightProgram == 0 || blurProgram == 0
                || invertProgram == 0 || halfProgram == 0 || copyProgram == 0
                || dmProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmBeat == null) {
            return false;
        }
        for (Scope s : scopes) {
            if (s.point == null && s.init == null) {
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
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;
        for (Scope s : scopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
        }

        // 1. ColorMap 1 on the persistent outer list (replace with solid colour).
        int color = stepColorMap1(beat);
        runCm1(color);

        // 2. Dynamic Movement: EEL frame/beat, 33x25 grid, samples buffer 0.
        dmFrame.exec(dmCtx);
        if (beat) {
            dmBeat.exec(dmCtx);
        }
        computeGrid();
        runDm();

        // 3. FastBright double.
        runFastBright(0);

        // 4. Nested list: half of parent, Mirror(5), FastBright halve,
        //    seven 10px replace SuperScope lines, Blur, Stack save to buffer 0.
        runList2();

        // 5. Outer list tail: Blur, Blur, Invert, ColorMap 2.
        runBlur();
        runBlur();
        runInvert();
        runCm2();
        return list1Tex[list1Cur];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- ColorMap 1 (animateColormap from r_colormap.cpp) ----

    private int stepColorMap1(boolean beat) {
        cmStep = Math.min(cmStep + CM1_SPEED, 256);
        if (beat) {
            do {
                cmNext = random.nextInt(8);
            } while (!CM1_ENABLED[cmNext]);
            cmStep = 0;
        }
        if (cmStep == 256) {
            cmCurrent = cmNext;
            return CM1_COLORS[cmCurrent];
        }
        if (cmStep == 0 || cmCurrent == cmNext) {
            return CM1_COLORS[cmCurrent];
        }
        return tween(CM1_COLORS[cmCurrent], CM1_COLORS[cmNext], cmStep);
    }

    private static int tween(int c1, int c2, int param) {
        int v = param & 0xFF;
        int iv = 0xFF - v;
        int r = (((c1 >> 16) & 0xFF) * v) / 255 + (((c2 >> 16) & 0xFF) * iv) / 255;
        int g = (((c1 >> 8) & 0xFF) * v) / 255 + (((c2 >> 8) & 0xFF) * iv) / 255;
        int b = ((c1 & 0xFF) * v) / 255 + ((c2 & 0xFF) * iv) / 255;
        return (r << 16) | (g << 8) | b;
    }

    private void runCm1(int color) {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cm1Program);
        GLES20.glUniform3f(cm1Color, ((color >> 16) & 0xFF) / 255f,
                ((color >> 8) & 0xFF) / 255f, (color & 0xFF) / 255f);
        drawQuad();
        list1Cur = next;
    }

    // ---- Dynamic Movement ----

    private void computeGrid() {
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < GRID_Y; j++) {
            for (int i = 0; i < GRID_X; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (GRID_X - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (GRID_Y - 1);
                dmCtx.set("x", xd * 2f / SRC_W);
                dmCtx.set("y", yd * 2f / SRC_H);
                dmCtx.set("d", maxD > 0 ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f);
                dmCtx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                dmPoint.exec(dmCtx);
                gridX[k] = (dmCtx.get("x") + 1f) * SRC_W * 0.5f;
                gridY[k] = (dmCtx.get("y") + 1f) * SRC_H * 0.5f;
                float a = dmCtx.get("alpha");
                gridA[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        gridBytes.clear();
        for (int j = 0; j < GRID_Y; j++) {
            for (int i = 0; i < GRID_X; i++) {
                k = j * GRID_X + i;
                int rawX = pack24(gridX[k]);
                gridBytes.put((byte) (rawX & 0xFF));
                gridBytes.put((byte) ((rawX >> 8) & 0xFF));
                gridBytes.put((byte) ((rawX >> 16) & 0xFF));
                gridBytes.put((byte) Math.round(gridA[k] * 255f));
            }
        }
        for (int j = 0; j < GRID_Y; j++) {
            for (int i = 0; i < GRID_X; i++) {
                k = j * GRID_X + i;
                int rawY = pack24(gridY[k]);
                gridBytes.put((byte) (rawY & 0xFF));
                gridBytes.put((byte) ((rawY >> 8) & 0xFF));
                gridBytes.put((byte) ((rawY >> 16) & 0xFF));
                gridBytes.put((byte) 255);
            }
        }
        gridBytes.flip();
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridTex[0]);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, GRID_X, GRID_Y,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, gridBytes);
        ByteBuffer yBuf = gridBytes.duplicate();
        yBuf.position(GRID_X * GRID_Y * 4);
        yBuf.limit(GRID_X * GRID_Y * 8);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridTex[1]);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, GRID_X, GRID_Y,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, yBuf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private static int pack24(float v) {
        float clamped = Math.max(-32768f, Math.min(32768f, v));
        int raw = Math.round((clamped + 32768f) / 65536f * 16777215f);
        return Math.max(0, Math.min(16777215, raw));
    }

    private void runDm() {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(dmProgram);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(dmSource, 0);
        // On its first frame AVS has no buffer 0 yet and samples the frame.
        bindTexture(GLES20.GL_TEXTURE1, frameIndex == 1 ? list1Tex[list1Cur] : buf0Tex[0]);
        GLES20.glUniform1i(dmSrc2, 1);
        bindTexture(GLES20.GL_TEXTURE2, gridTex[0]);
        GLES20.glUniform1i(dmGX, 2);
        bindTexture(GLES20.GL_TEXTURE3, gridTex[1]);
        GLES20.glUniform1i(dmGY, 3);
        GLES20.glUniform2f(dmSize, SRC_W, SRC_H);
        GLES20.glUniform2f(dmCell, 1f / GRID_X, 1f / GRID_Y);
        drawQuad();
        bindAllOff();
        list1Cur = next;
    }

    // ---- passes on list 1 ----

    private void runFastBright(int dir) {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fastBrightProgram);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(fastBrightSource, 0);
        GLES20.glUniform1f(fastBrightDir, dir != 0 ? 1f : 0f);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list1Cur = next;
    }

    private void runBlur() {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurTexel, 1f / SRC_W, 1f / SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list1Cur = next;
    }

    private void runInvert() {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(invertProgram);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(invertSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list1Cur = next;
    }

    private void runCm2() {
        int next = 1 - list1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cm2Program);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(cm2Source, 0);
        bindTexture(GLES20.GL_TEXTURE1, cm2LutTex[0]);
        GLES20.glUniform1i(cm2Map, 1);
        drawQuad();
        bindAllOff();
        list1Cur = next;
    }

    // ---- nested list 2 ----

    private void runList2() {
        // Cleared to black then average-blended with the parent: parent / 2.
        int next = 1 - list2Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list2Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(halfProgram);
        bindTexture(GLES20.GL_TEXTURE0, list1Tex[list1Cur]);
        GLES20.glUniform1i(halfSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list2Cur = next;

        // Mirror mode 5 (bits 1 and 4).
        next = 1 - list2Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list2Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(mirrorProgram);
        bindTexture(GLES20.GL_TEXTURE0, list2Tex[list2Cur]);
        GLES20.glUniform1i(mirrorSource, 0);
        MirrorGl.setBits(mirrorBits, 5);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list2Cur = next;

        // FastBright halve.
        next = 1 - list2Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list2Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fastBrightProgram);
        bindTexture(GLES20.GL_TEXTURE0, list2Tex[list2Cur]);
        GLES20.glUniform1i(fastBrightSource, 0);
        GLES20.glUniform1f(fastBrightDir, 1f);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list2Cur = next;

        // LineMode replace, 10px: seven SuperScope lines.
        for (int i = 0; i < SCOPES; i++) {
            drawScope(i);
        }

        // Blur.
        next = 1 - list2Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list2Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, list2Tex[list2Cur]);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurTexel, 1f / SRC_W, 1f / SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        list2Cur = next;

        // Stack [0,0,0,128]: save list 2 into global buffer 0.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, buf0Fbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(copyProgram);
        bindTexture(GLES20.GL_TEXTURE0, list2Tex[list2Cur]);
        GLES20.glUniform1i(copySource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    // ---- SuperScope lines ----

    private void drawScope(int index) {
        Scope s = scopes[index];
        Eel.Context ctx = s.ctx;
        ctx.set("red", 1f);
        ctx.set("green", 1f);
        ctx.set("blue", 1f);
        if (!s.inited) {
            ctx.set("n", 100f);
            if (s.init != null) {
                s.init.exec(ctx);
                s.inited = true;
            }
        }
        if (s.frame != null) {
            s.frame.exec(ctx);
        }
        int n = Math.min((int) ctx.get("n"), 64);
        lineRaster.clear();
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
            if (ctx.get("skip") < 0.00001f && candraw) {
                lineRaster.raster(lx, ly, px, py, 10, 1f, 1f, 1f);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        if (lineRaster.floats == 0) {
            return;
        }
        if (lineUpload == null || lineUpload.capacity() < lineRaster.floats) {
            lineUpload = ByteBuffer.allocateDirect(lineRaster.floats * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, list2Fbo[list2Cur]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glDisable(GLES20.GL_BLEND);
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
        GLES20.glGenTextures(2, list1Tex, 0);
        GLES20.glGenFramebuffers(2, list1Fbo, 0);
        GLES20.glGenTextures(2, list2Tex, 0);
        GLES20.glGenFramebuffers(2, list2Fbo, 0);
        GLES20.glGenTextures(1, buf0Tex, 0);
        GLES20.glGenFramebuffers(1, buf0Fbo, 0);
        GLES20.glGenTextures(2, gridTex, 0);
        GLES20.glGenTextures(1, cm2LutTex, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(list1Fbo[i], list1Tex[i])
                    || !makeTarget(list2Fbo[i], list2Tex[i])) {
                return false;
            }
        }
        if (!makeTarget(buf0Fbo[0], buf0Tex[0])) {
            return false;
        }
        for (int t = 0; t < 2; t++) {
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridTex[t]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, GRID_X, GRID_Y,
                    0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
        }
        // ColorMap 2 LUT: 256x1 grayscale table.
        ByteBuffer lut = ByteBuffer.allocateDirect(256 * 4 * 2)
                .order(ByteOrder.nativeOrder());
        lut.clear();
        for (int i = 0; i < 256; i++) {
            int g = CM2_GRAY[i];
            lut.put((byte) g);
            lut.put((byte) g);
            lut.put((byte) g);
            lut.put((byte) 255);
        }
        lut.flip();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, cm2LutTex[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 256, 1, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, lut);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        list1Cur = 0;
        list2Cur = 0;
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

    private static void bindAllOff() {
        for (int unit = GLES20.GL_TEXTURE0; unit <= GLES20.GL_TEXTURE3; unit++) {
            GLES20.glActiveTexture(unit);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        }
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    }
}
