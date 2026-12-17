package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;

/**
 * GL port of "duo - alien intercourse 4" (bundle 22).
 *
 * <p>Root persists (mode=0, no clear). Per frame: Clear halves every channel
 * (blendAvg towards black); Blitter FB zooms (scale 30, beat 20, subpixel,
 * replace); a detached nested list (blendIn/Out=0, persistent buffer) draws
 * LineMode replace/5px SuperScopes F3.1 (8-colour cycle, beat-driven n) and
 * F3.2 (waveform, beat-gated white), a beat-pulsing Parts circle, NFClear
 * every 34th beat, then Trans rect (y=|y|+0.02, subpixel 1/32), a 4-tap Blur
 * and Stack into global buffer 0. Root then runs Dynamic Movement 29x29
 * (EEL F4 metaball-ish warp, polar, wrap, nearest, source buffer 0, alpha
 * blend), OneTone 0xFF8000 with average blend and FastBright x2.</p>
 */
final class AlienViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Community Picks/duo - alien intercourse 4.avs";

    // LineMode inside the list: -2147138560 & 0x7FFFFFFF = 0x00054400
    // (blend kind 0 replace, linesize (mode>>16)&0xFF = 5).
    private static final int LINE_MODE = 0x00054400;

    // Blitter FB: scale=30, scale2=20, blend=0, beatch=1, subpixel=1.
    private static final int BLITTER_SCALE = 30;
    private static final int BLITTER_SCALE2 = 20;
    private static final int BLITTER_BEATCH = 1;

    // NFClear: clear after every 34th beat.
    private static final int NF_CLEAR_BEATS = 34;

    // Parts: enabled=3, colour=white, maxdist=1, size=1, size2=117, blend=0.
    private static final int PART_SIZE = 1;
    private static final int PART_SIZE2 = 117;
    private static final int PART_MAXDIST = 1;

    // Dynamic Movement F4: subpixel=0, polar, xres=28 (29), yres=28 (29),
    // blend=1, wrap=1, buffern=1 (global buffer 0), nomove=0.
    private static final int DM_GX = 29;
    private static final int DM_GY = 29;

    // SuperScope F3.1 colour cycle (8 colours) and F3.2 (white).
    private static final int[] COLORS1 = {
            0x0080ff, 0xff80ff, 0xff8000, 0xffff80,
            0x00ff40, 0xffffff, 0x0080c0, 0xff0080,
    };
    private static final int[] COLORS2 = {0xffffff};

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

    // Clear (blendAvg towards black): each channel / 2.
    static final String HALVE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor(c*0.5)/255.0,1.0);\n"
            + "}\n";

    // Blitter FB zoom: wrapped bilinear subpixel sampling around centre,
    // replace (blend=0).
    static final String ZOOM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uScale;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float cx=uSize.x*0.5;\n"
            + " float cy=uSize.y*0.5;\n"
            + " float sx=cx+(px-cx)*uScale;\n"
            + " float sy=cy+(py-cy)*uScale;\n"
            + " float wx=mod(sx,uSize.x);\n"
            + " float wy=mod(sy,uSize.y);\n"
            + " float x0=floor(wx);\n"
            + " float y0=floor(wy);\n"
            + " float tx=wx-x0;\n"
            + " float ty=wy-y0;\n"
            + " float x1=mod(x0+1.0,uSize.x);\n"
            + " float y1=mod(y0+1.0,uSize.y);\n"
            + " vec3 c00=floor(texture2D(uTex,vec2((x0+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c10=floor(texture2D(uTex,vec2((x1+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c01=floor(texture2D(uTex,vec2((x0+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c11=floor(texture2D(uTex,vec2((x1+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=c00*(1.0-tx)*(1.0-ty)+c10*tx*(1.0-ty)+c01*(1.0-tx)*ty+c11*tx*ty;\n"
            + " gl_FragColor=vec4(floor(v+0.5)/255.0,1.0);\n"
            + "}\n";

    // Dynamic Movement: CPU computes for every pixel the wrapped nearest
    // source pixel (16-bit index in RG) and alpha (B); the shader samples
    // buffer 0 there and blendAdj-blends with the current root pixel.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uMap;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec3 m=floor(texture2D(uMap,vUv).rgb*255.0+0.5);\n"
            + " float idx=m.r*256.0+m.g;\n"
            + " float sx=mod(idx,uSize.x);\n"
            + " float sy=floor(idx/uSize.x);\n"
            + " vec3 src=floor(texture2D(uSrc,vec2((sx+0.5)/uSize.x,1.0-(sy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 dst=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " float a=m.b;\n"
            + " vec3 diff=(src-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // Trans F3.5 (rect, subpixel, wrap=0, blend=0): y = |y| + 0.02,
    // 1/32-quantised bilinear sample with clamped edges.
    static final String RECT_TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "float jtrunc(float v){ return v < 0.0 ? -floor(-v) : floor(v); }\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float xd=px-uSize.x*0.5;\n"
            + " float yd=py-uSize.y*0.5;\n"
            + " float x=xd/(uSize.x*0.5);\n"
            + " float y=yd/(uSize.y*0.5);\n"
            + " y=abs(y)+0.02;\n"
            + " float tmp1=(y+1.0)*(uSize.y*0.5);\n"
            + " float tmp2=(x+1.0)*(uSize.x*0.5);\n"
            + " float oh=jtrunc(tmp1);\n"
            + " float ow=jtrunc(tmp2);\n"
            + " float xp=jtrunc(32.0*(tmp2-ow));\n"
            + " float yp=jtrunc(32.0*(tmp1-oh));\n"
            + " if(ow<0.0){ xp=0.0; ow=0.0; }\n"
            + " if(ow>=uSize.x-1.0){ xp=31.0; ow=uSize.x-2.0; }\n"
            + " if(oh<0.0){ yp=0.0; oh=0.0; }\n"
            + " if(oh>=uSize.y-1.0){ yp=31.0; oh=uSize.y-2.0; }\n"
            + " float sx=ow+xp/32.0;\n"
            + " float sy=oh+yp/32.0;\n"
            + " float x0=floor(sx);\n"
            + " float y0=floor(sy);\n"
            + " float tx=sx-x0;\n"
            + " float ty=sy-y0;\n"
            + " float ax0=min(max(x0,0.0),uSize.x-1.0);\n"
            + " float ax1=min(max(x0+1.0,0.0),uSize.x-1.0);\n"
            + " float ay0=min(max(y0,0.0),uSize.y-1.0);\n"
            + " float ay1=min(max(y0+1.0,0.0),uSize.y-1.0);\n"
            + " vec3 c00=floor(texture2D(uTex,vec2((ax0+0.5)/uSize.x,1.0-(ay0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c10=floor(texture2D(uTex,vec2((ax1+0.5)/uSize.x,1.0-(ay0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c01=floor(texture2D(uTex,vec2((ax0+0.5)/uSize.x,1.0-(ay1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c11=floor(texture2D(uTex,vec2((ax1+0.5)/uSize.x,1.0-(ay1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=c00*(1.0-tx)*(1.0-ty)+c10*tx*(1.0-ty)+c01*(1.0-tx)*ty+c11*tx*ty;\n"
            + " gl_FragColor=vec4(floor(v+0.5)/255.0,1.0);\n"
            + "}\n";

    // 4-tap blur: out = (4c + 4 neighbours) / 8, edges clamp.
    static final String BLUR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float xm=clamp(px-1.0,0.0,uSize.x-1.0);\n"
            + " float xp=clamp(px+1.0,0.0,uSize.x-1.0);\n"
            + " float ym=clamp(py-1.0,0.0,uSize.y-1.0);\n"
            + " float yp=clamp(py+1.0,0.0,uSize.y-1.0);\n"
            + " vec3 c=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 s=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(ym+0.5)/uSize.y)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(yp+0.5)/uSize.y)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vec2((xm+0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5)\n"
            + "  +floor(texture2D(uTex,vec2((xp+0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((c*4.0+s)/8.0)/255.0,1.0);\n"
            + "}\n";

    // OneTone colour 0xFF8000 (RGB 255,128,0), average blend with dst.
    static final String ONETONE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float d=max(c.r,max(c.g,c.b));\n"
            + " vec3 o=vec3(d,floor(128.0*d/255.0),0.0);\n"
            + " vec3 v=floor((c+o)*0.5);\n"
            + " gl_FragColor=vec4(v/255.0,1.0);\n"
            + "}\n";

    // FastBright dir=0: double, clamp.
    static final String FASTBRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(c*2.0,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    private static final class Scope {
        final Eel.Context ctx;
        final Eel.Program point;
        final Eel.Program frame;
        final Eel.Program beat;
        final Eel.Program init;
        final int[] colors;
        int colorPos;
        boolean inited;

        Scope(Eel.Globals globals, String prefix, int[] colors) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            this.colors = colors;
            point = GeneratedEel.program(PRESET + "|" + prefix + "|0");
            frame = GeneratedEel.program(PRESET + "|" + prefix + "|1");
            beat = GeneratedEel.program(PRESET + "|" + prefix + "|2");
            init = GeneratedEel.program(PRESET + "|" + prefix + "|3");
        }
    }

    // Root persistent ping-pong.
    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private int rCur;
    // Detached list persistent ping-pong (global buffer 0 generator).
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    private final int[] mapTex = new int[1];
    private final int[] dmGridTex = new int[3];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster();
    private FloatBuffer lineUpload;
    private final ByteBuffer mapBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope scope1 = new Scope(globals, "F3.1", COLORS1);
    private final Scope scope2 = new Scope(globals, "F3.2", COLORS2);
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final float[] gridX = new float[DM_GX * DM_GY];
    private final float[] gridY = new float[DM_GX * DM_GY];
    private final float[] gridA = new float[DM_GX * DM_GY];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private final Random partsRandom = new Random(1234);
    private boolean partsInited;
    private int partSizePos;
    private float partX, partY, partVx, partVy, partCx, partCy;
    private int nfCounter;

    private int lineProgram, halveProgram, zoomProgram, dmProgram;
    private int onetoneProgram, fastbrightProgram, rectTransProgram, blurProgram;
    private int linePosition, lineColor, lineResolution, lineAlpha;
    private int texPosition, texUv;
    private int halveSource;
    private int zoomSource, zoomSize, zoomScale;
    private int dmSrc, dmRoot, dmMap, dmSize;
    private int onetoneSource, fastbrightSource;
    private int rectTransSource, rectTransSize;
    private int blurSource, blurSize;

    private int blitterCount;
    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    AlienViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F4|0");
        dmFrame = GeneratedEel.program(PRESET + "|F4|1");
        dmBeat = GeneratedEel.program(PRESET + "|F4|2");
    }

    void init(int line, int halve, int zoom, int dm, int onetone,
              int fastbright, int rectTrans, int blur) {
        lineProgram = line;
        halveProgram = halve;
        zoomProgram = zoom;
        dmProgram = dm;
        onetoneProgram = onetone;
        fastbrightProgram = fastbright;
        rectTransProgram = rectTrans;
        blurProgram = blur;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        lineAlpha = GLES20.glGetUniformLocation(line, "uAlpha");
        texPosition = GLES20.glGetAttribLocation(halve, "aPos");
        texUv = GLES20.glGetAttribLocation(halve, "aUv");
        halveSource = GLES20.glGetUniformLocation(halve, "uTex");
        zoomSource = GLES20.glGetUniformLocation(zoom, "uTex");
        zoomSize = GLES20.glGetUniformLocation(zoom, "uSize");
        zoomScale = GLES20.glGetUniformLocation(zoom, "uScale");
        dmSrc = GLES20.glGetUniformLocation(dm, "uSrc");
        dmRoot = GLES20.glGetUniformLocation(dm, "uRoot");
        dmMap = GLES20.glGetUniformLocation(dm, "uMap");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        onetoneSource = GLES20.glGetUniformLocation(onetone, "uTex");
        fastbrightSource = GLES20.glGetUniformLocation(fastbright, "uTex");
        rectTransSource = GLES20.glGetUniformLocation(rectTrans, "uTex");
        rectTransSize = GLES20.glGetUniformLocation(rectTrans, "uSize");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurSize = GLES20.glGetUniformLocation(blur, "uSize");
    }

    boolean isReady() {
        if (lineProgram == 0 || halveProgram == 0 || zoomProgram == 0
                || dmProgram == 0 || onetoneProgram == 0
                || fastbrightProgram == 0 || rectTransProgram == 0
                || blurProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmBeat == null) {
            return false;
        }
        return scope1.point != null && scope1.init != null
                && scope2.point != null && scope2.frame != null
                && scope2.beat != null && scope2.init != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;
        setCommon(scope1.ctx, beat);
        scope1.ctx.wave = wave576;
        setCommon(scope2.ctx, beat);
        scope2.ctx.wave = wave576;

        // ---- root[1] Clear: blendAvg(dst, black) = dst / 2 per channel ----
        int next = 1 - rCur;
        drawHalve(rTex[rCur], rFbo[next]);
        rCur = next;

        // ---- root[2] Blitter FB zoom (replace) ----
        if (beat && BLITTER_BEATCH != 0) {
            blitterCount = BLITTER_SCALE2;
        }
        int fval;
        if (BLITTER_SCALE < BLITTER_SCALE2) {
            fval = Math.max(blitterCount, BLITTER_SCALE);
            blitterCount -= 3;
        } else {
            fval = Math.min(blitterCount, BLITTER_SCALE);
            blitterCount += 3;
        }
        if (fval < 0) {
            fval = 0;
        }
        if (fval != 32) {
            next = 1 - rCur;
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(zoomProgram);
            bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
            GLES20.glUniform1i(zoomSource, 0);
            GLES20.glUniform2f(zoomSize, SRC_W, SRC_H);
            GLES20.glUniform1f(zoomScale, fval / 32f);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            rCur = next;
        }

        // ---- root[3] detached list -> global buffer 0 (Stack) ----
        renderList(beat);

        // ---- root[4] Dynamic Movement (source buffer 0 = list result) ----
        computeDmMap(beat);
        next = 1 - rCur;
        agl.dmEx(quad, rFbo[next], lTex[lCur], rTex[rCur], -1,
                dmGridTex[0], dmGridTex[1], dmGridTex[2],
                DM_GX, DM_GY, false, true, true);
        rCur = next;

        // ---- root[5] OneTone 0xFF8000 (avg blend) ----
        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(onetoneProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(onetoneSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        rCur = next;

        // ---- root[6] FastBright dir=0 (x2) ----
        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fastbrightProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(fastbrightSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        rCur = next;

        frameIndex++;
        return rTex[rCur];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- nested list ----

    private void renderList(boolean beat) {
        // LineMode sets blend replace / 5px lines for the two SuperScopes.
        lineRaster.clear();
        runScope(scope1, LINE_MODE, beat);
        runScope(scope2, LINE_MODE, beat);
        appendParts(beat);
        drawLines(lFbo[lCur], LINE_MODE);

        // NFClear: after every 34th beat fill the list buffer white.
        if (beat) {
            nfCounter++;
            if (nfCounter >= NF_CLEAR_BEATS) {
                nfCounter = 0;
                GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[lCur]);
                GLES20.glViewport(0, 0, SRC_W, SRC_H);
                GLES20.glClearColor(1f, 1f, 1f, 1f);
                GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            }
        }

        // Trans F3.5: y = |y| + 0.02 (rect, subpixel, wrap=0, replace).
        int next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(rectTransProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(rectTransSource, 0);
        GLES20.glUniform2f(rectTransSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        // Blur 4-tap (roundmode=0).
        next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        // Stack [dir=0, which=0, blend=0] copies the list buffer into global
        // buffer 0; DM reads lTex[lCur] directly.
    }

    private int cycleColor(Scope scope) {
        scope.colorPos++;
        int cycle = scope.colors.length * 64;
        if (scope.colorPos >= cycle) {
            scope.colorPos = 0;
        }
        int p = scope.colorPos / 64;
        int r = scope.colorPos & 63;
        int c1 = scope.colors[p];
        int c2 = scope.colors[p + 1 < scope.colors.length ? p + 1 : 0];
        int b1 = c1 & 0xFF;
        int g1 = (c1 >> 8) & 0xFF;
        int r1 = (c1 >> 16) & 0xFF;
        int b2 = c2 & 0xFF;
        int g2 = (c2 >> 8) & 0xFF;
        int r2 = (c2 >> 16) & 0xFF;
        int rr = (r1 * (63 - r) + r2 * r) / 64;
        int gg = (g1 * (63 - r) + g2 * r) / 64;
        int bb = (b1 * (63 - r) + b2 * r) / 64;
        return 0xFF000000 | (rr << 16) | (gg << 8) | bb;
    }

    private void runScope(Scope scope, int lineMode, boolean beat) {
        Eel.Context ctx = scope.ctx;
        int color = cycleColor(scope);
        ctx.set("skip", 0f);
        ctx.set("red", ((color >> 16) & 0xFF) / 255f);
        ctx.set("green", ((color >> 8) & 0xFF) / 255f);
        ctx.set("blue", (color & 0xFF) / 255f);
        ctx.set("linesize", (float) ((lineMode >> 16) & 0xFF));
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
        int width = Math.max(1, (int) (ctx.get("linesize") + 0.5f));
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
                    lineRaster.raster(lx, ly, px, py, width, r, g, b);
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    // Parts: white filled circle, beat-reset size, moving pendulum position.
    // Rendered as replace-blended rectangles appended after the line quads.
    private void appendParts(boolean beat) {
        if (!partsInited) {
            partSizePos = PART_SIZE;
            partsInited = true;
        }
        if (beat) {
            partCx = (partsRandom.nextInt(33) - 16) / 48f;
            partCy = (partsRandom.nextInt(33) - 16) / 48f;
        }
        partVx -= 0.004f * (partX - partCx);
        partVy -= 0.004f * (partY - partCy);
        partX += partVx;
        partY += partVy;
        partVx *= 0.991f;
        partVy *= 0.991f;
        int ss = Math.min(SRC_H / 2, (SRC_W * 3) / 8);
        int xp = Math.round(partX * ss * (PART_MAXDIST / 32f)) + SRC_W / 2;
        int yp = Math.round(partY * ss * (PART_MAXDIST / 32f)) + SRC_H / 2;
        if (beat) {
            partSizePos = PART_SIZE2;
        }
        int sz = partSizePos;
        partSizePos = (partSizePos + PART_SIZE) / 2;
        if (sz <= 1) {
            if (xp >= 0 && yp >= 0 && xp < SRC_W && yp < SRC_H) {
                appendRect(xp, yp, xp + 1, yp + 1, 1f, 1f, 1f);
            }
            return;
        }
        if (sz > 128) {
            sz = 128;
        }
        double md = sz * sz * 0.25;
        int top = yp - sz / 2;
        for (int yy = 0; yy < sz; yy++) {
            if (top + yy < 0 || top + yy >= SRC_H) {
                continue;
            }
            double yd = yy - sz * 0.5;
            double inside = md - yd * yd;
            if (inside < 0) {
                continue;
            }
            int xs = (int) (Math.sqrt(inside) + 0.99);
            if (xs < 1) {
                xs = 1;
            }
            int xst = Math.max(0, xp - xs);
            int xe = Math.min(SRC_W, xp + xs);
            if (xst < xe) {
                appendRect(xst, top + yy, xe, top + yy + 1, 1f, 1f, 1f);
            }
        }
    }

    private void appendRect(int x0, int y0, int x1, int y1, float r, float g, float b) {
        if (lineRaster.floats + 30 > lineRaster.data.length) {
            float[] grown = new float[lineRaster.data.length * 2];
            System.arraycopy(lineRaster.data, 0, grown, 0, lineRaster.floats);
            lineRaster.data = grown;
        }
        addVert(x0, y0, r, g, b);
        addVert(x1, y0, r, g, b);
        addVert(x1, y1, r, g, b);
        addVert(x0, y0, r, g, b);
        addVert(x1, y1, r, g, b);
        addVert(x0, y1, r, g, b);
    }

    private void addVert(int x, int y, float r, float g, float b) {
        float[] d = lineRaster.data;
        int i = lineRaster.floats;
        d[i] = x;
        d[i + 1] = y;
        d[i + 2] = r;
        d[i + 3] = g;
        d[i + 4] = b;
        lineRaster.floats = i + 5;
    }

    private void drawLines(int targetFbo, int lineMode) {
        if (lineRaster.floats == 0) {
            return;
        }
        if (lineUpload == null || lineUpload.capacity() < lineRaster.floats) {
            lineUpload = ByteBuffer.allocateDirect(lineRaster.floats * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, targetFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        int kind = lineMode & 0xFF;
        float alpha = kind == 3 ? 0.5f : 1f;
        if (kind == 3) {
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        } else {
            GLES20.glDisable(GLES20.GL_BLEND);
        }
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
        GLES20.glUniform1f(lineAlpha, alpha);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, lineRaster.floats / 5);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    // ---- Dynamic Movement ----

    private void computeDmMap(boolean beat) {
        dmCtx.set("alpha", 0.5f);
        if (dmFrame != null) {
            dmFrame.exec(dmCtx);
        }
        if (beat && dmBeat != null) {
            dmBeat.exec(dmCtx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int gi = 0;
        for (int j = 0; j < DM_GY; j++) {
            for (int i = 0; i < DM_GX; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_GX - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_GY - 1);
                dmCtx.set("x", xd * 2f / SRC_W);
                dmCtx.set("y", yd * 2f / SRC_H);
                dmCtx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                dmCtx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                dmPoint.exec(dmCtx);
                float d = dmCtx.get("d") * maxD;
                float r = dmCtx.get("r") - (float) Math.PI * 0.5f;
                gridX[gi] = SRC_W / 2f + (float) Math.cos(r) * d;
                gridY[gi] = SRC_H / 2f + (float) Math.sin(r) * d;
                float a = dmCtx.get("alpha");
                gridA[gi] = a < 0f ? 0f : Math.min(a, 1f);
                gi++;
            }
        }
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], DM_GX, DM_GY,
                gridX, gridY, gridA);
    }

    // ---- helpers ----

    private void drawHalve(int srcTex, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(halveProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(halveSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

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
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(2, lTex, 0);
        GLES20.glGenFramebuffers(2, lFbo, 0);
        GLES20.glGenTextures(1, mapTex, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(rFbo[i], rTex[i])
                    || !makeTarget(lFbo[i], lTex[i])) {
                return false;
            }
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
        rCur = 0;
        lCur = 0;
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
