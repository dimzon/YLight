package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Random;

/**
 * GL port of "Jay-Fatboy - Pieces of a Dead world" (bundle 4).
 *
 * <p>Root does not clear, but root[1] (persistent list, blendOut=1 replace)
 * replaces the frame each time: Fadeout 1 (subtract 1), three Starfields
 * (512 stars each, warpSpeed 25.93, additive colourised pixels, shared
 * engine RNG), Blitter FB zoom (fval 24/32, replace, wrapped subpixel) and a
 * 4-tap Blur. Root then adds two more Starfields, warps the frame with
 * Dynamic Movement F4 (65x49, rect, subpixel, wrap=0 replace, EEL F4|0..2)
 * and applies Brightness (factor 4709/4096, add blend, exclude sphere
 * RGB(0,0,1) radius 162).</p>
 */
final class DeadWorldViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Community Picks/Jay-Fatboy - Pieces of a Dead world.avs";

    private static final int DM_GX = 65;
    private static final int DM_GY = 49;
    private static final int STAR_COUNT = 512;
    private static final float STAR_WARP_SPEED =
            Float.intBitsToFloat(1104113828); // 25.93f from preset float bits
    private static final float ZOOM_SCALE = 24f / 32f;

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    // Fadeout 1 (colour 0): subtract 1 per channel, clamp zero.
    static final String FADEOUT1_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(c-1.0,vec3(0.0))/255.0,1.0);\n"
            + "}\n";

    // Additive star pass / list copy+add: out = min(255, a + b).
    static final String ADD_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA;\n"
            + "uniform sampler2D uB;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(a+b,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    // Blitter FB: wrapped bilinear zoom around centre, replace (blend=0).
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

    // 4-tap blur: (4c + 4 neighbours) / 8, edges clamp.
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

    // DM F4: 24-bit coords, clamped bilinear, replace.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uMapX;\n"
            + "uniform sampler2D uMapY;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec3 mx=floor(texture2D(uMapX,vUv).rgb*255.0+0.5);\n"
            + " vec3 my=floor(texture2D(uMapY,vUv).rgb*255.0+0.5);\n"
            + " float sx=(mx.r*65536.0+mx.g*256.0+mx.b)/16777215.0*uSize.x;\n"
            + " float sy=(my.r*65536.0+my.g*256.0+my.b)/16777215.0*uSize.y;\n"
            + " float x0=floor(sx);\n"
            + " float y0=floor(sy);\n"
            + " float tx=sx-x0;\n"
            + " float ty=sy-y0;\n"
            + " float ax0=clamp(x0,0.0,uSize.x-1.0);\n"
            + " float ax1=clamp(x0+1.0,0.0,uSize.x-1.0);\n"
            + " float ay0=clamp(y0,0.0,uSize.y-1.0);\n"
            + " float ay1=clamp(y0+1.0,0.0,uSize.y-1.0);\n"
            + " vec3 c00=floor(texture2D(uSrc,vec2((ax0+0.5)/uSize.x,1.0-(ay0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c10=floor(texture2D(uSrc,vec2((ax1+0.5)/uSize.x,1.0-(ay0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c01=floor(texture2D(uSrc,vec2((ax0+0.5)/uSize.x,1.0-(ay1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c11=floor(texture2D(uSrc,vec2((ax1+0.5)/uSize.x,1.0-(ay1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=c00*(1.0-tx)*(1.0-ty)+c10*tx*(1.0-ty)+c01*(1.0-tx)*ty+c11*tx*ty;\n"
            + " gl_FragColor=vec4(floor(v+0.5)/255.0,1.0);\n"
            + "}\n";

    // Brightness: enabled=1, blend=1 (add), fr=fg=fb=4709/4096, exclude
    // around colour avsToArgb(1)=RGB(0,0,1) radius 162; skipped pixels stay.
    static final String BRIGHTNESS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uF;\n"
            + "uniform float uDist2;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=floor(p*uF+0.5);\n"
            + " o=min(o,vec3(255.0));\n"
            + " float dr=o.r;\n"
            + " float dg=o.g;\n"
            + " float db=o.b-1.0;\n"
            + " if(dr*dr+dg*dg+db*db <= uDist2){\n"
            + "  gl_FragColor=vec4(p/255.0,1.0);\n"
            + "  return;\n"
            + " }\n"
            + " vec3 res=min(p+o,vec3(255.0));\n"
            + " gl_FragColor=vec4(res/255.0,1.0);\n"
            + "}\n";

    private static final class Starfield {
        final int color;
        final float[] x = new float[STAR_COUNT];
        final float[] y = new float[STAR_COUNT];
        final float[] z = new float[STAR_COUNT];
        final float[] speed = new float[STAR_COUNT];
        boolean inited;

        Starfield(int colorInt) {
            color = avsToArgb(colorInt);
        }

        void createStar(Random rnd, int i) {
            x[i] = (rnd.nextFloat() * 2f - 1f) * SRC_W;
            y[i] = (rnd.nextFloat() * 2f - 1f) * SRC_H;
            z[i] = 200f + rnd.nextFloat() * 55f;
            speed[i] = 0.5f + rnd.nextFloat();
        }

        void update(Random rnd, LineRaster out) {
            if (!inited) {
                for (int i = 0; i < STAR_COUNT; i++) {
                    createStar(rnd, i);
                }
                inited = true;
            }
            for (int i = 0; i < STAR_COUNT; i++) {
                if (z[i] <= 0f) {
                    createStar(rnd, i);
                    continue;
                }
                int nx = Math.round((x[i] * 128f) / z[i]) + SRC_W / 2;
                int ny = Math.round((y[i] * 128f) / z[i]) + SRC_H / 2;
                if (nx > 0 && nx < SRC_W && ny > 0 && ny < SRC_H) {
                    int gray = (int) ((255f - z[i]) * speed[i]);
                    int gclamp = clamp255(gray);
                    int c = 0xFF000000 | (gclamp << 16)
                            | (gclamp << 8) | gclamp;
                    if (color != 0xFFFFFFFF) {
                        c = blendAdj(c, color,
                                Math.max(0, Math.min(255, gray >> 4)));
                    }
                    out.plot(nx, ny, ((c >> 16) & 255) / 255f,
                            ((c >> 8) & 255) / 255f, (c & 255) / 255f);
                    z[i] -= speed[i] * STAR_WARP_SPEED;
                } else {
                    createStar(rnd, i);
                }
            }
        }
    }

    // Persistent list1 buffer.
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private final int[] outTex = new int[1];
    private final int[] outFbo = new int[1];
    private final int[] listStarTex = new int[1];
    private final int[] rootStarTex = new int[1];
    private final int[] listStarFbo = new int[1];
    private final int[] rootStarFbo = new int[1];
    private final int[] mapXTex = new int[1];
    private final int[] mapYTex = new int[1];
    private final int[] dmGridTex = new int[3];
    private final float[] gridA = new float[DM_GX * DM_GY];
    private final LineRaster starRaster = new LineRaster(true);
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final ByteBuffer starBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapXBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapYBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final int[] starAcc = new int[SRC_W * SRC_H];
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Random starRandom = new Random(1234);
    private final Starfield[] listStars = {
            new Starfield(2221094), new Starfield(15228958), new Starfield(13503243)};
    private final Starfield[] rootStars = {
            new Starfield(2221094), new Starfield(15228958)};

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private boolean dmInited;
    private final float[] gridX = new float[DM_GX * DM_GY];
    private final float[] gridY = new float[DM_GX * DM_GY];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private int fadeoutProgram, addProgram, zoomProgram, blurProgram;
    private int dmProgram, brightnessProgram;
    private int texPosition, texUv;
    private int fadeSource;
    private int addA, addB;
    private int zoomSource, zoomSize, zoomScale;
    private int blurSource, blurSize;
    private int dmSource, dmMapX, dmMapY, dmSize;
    private int brightSource, brightF, brightDist2;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    DeadWorldViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F4|0");
        dmFrame = GeneratedEel.program(PRESET + "|F4|1");
        dmBeat = GeneratedEel.program(PRESET + "|F4|2");
        Arrays.fill(gridA, 0.5f);
    }

    void init(int fadeout, int add, int zoom, int blur, int dm, int brightness) {
        fadeoutProgram = fadeout;
        addProgram = add;
        zoomProgram = zoom;
        blurProgram = blur;
        dmProgram = dm;
        brightnessProgram = brightness;
        if (!isReady()) {
            return;
        }
        texPosition = GLES20.glGetAttribLocation(fadeout, "aPos");
        texUv = GLES20.glGetAttribLocation(fadeout, "aUv");
        fadeSource = GLES20.glGetUniformLocation(fadeout, "uTex");
        addA = GLES20.glGetUniformLocation(add, "uA");
        addB = GLES20.glGetUniformLocation(add, "uB");
        zoomSource = GLES20.glGetUniformLocation(zoom, "uTex");
        zoomSize = GLES20.glGetUniformLocation(zoom, "uSize");
        zoomScale = GLES20.glGetUniformLocation(zoom, "uScale");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurSize = GLES20.glGetUniformLocation(blur, "uSize");
        dmSource = GLES20.glGetUniformLocation(dm, "uSrc");
        dmMapX = GLES20.glGetUniformLocation(dm, "uMapX");
        dmMapY = GLES20.glGetUniformLocation(dm, "uMapY");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        brightSource = GLES20.glGetUniformLocation(brightness, "uTex");
        brightF = GLES20.glGetUniformLocation(brightness, "uF");
        brightDist2 = GLES20.glGetUniformLocation(brightness, "uDist2");
    }

    boolean isReady() {
        if (fadeoutProgram == 0 || addProgram == 0 || zoomProgram == 0
                || blurProgram == 0 || dmProgram == 0
                || brightnessProgram == 0) {
            return false;
        }
        return dmPoint != null && dmFrame != null && dmBeat != null;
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

        // ---- root[1] persistent list: Fadeout 1, 3 Starfields, Blitter FB, Blur ----
        int next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fadeoutProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(fadeSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        computeStars(listStars, listStarFbo[0]);
        next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(addProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(addA, 0);
        bindTexture(GLES20.GL_TEXTURE1, listStarTex[0]);
        GLES20.glUniform1i(addB, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        lCur = next;

        // Blitter FB zoom (fval=24, scale=0.75, replace).
        next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(zoomProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(zoomSource, 0);
        GLES20.glUniform2f(zoomSize, SRC_W, SRC_H);
        GLES20.glUniform1f(zoomScale, ZOOM_SCALE);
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

        // ---- root[2]/[3] add two Starfields onto a copy of the list result ----
        computeStars(rootStars, rootStarFbo[0]);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(addProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(addA, 0);
        bindTexture(GLES20.GL_TEXTURE1, rootStarTex[0]);
        GLES20.glUniform1i(addB, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

        // ---- root[4] Dynamic Movement F4 (65x49, rect, subpixel, wrap=0) ----
        computeDmMap(beat);
        agl.dm(quad, rFbo[1], rTex[0], dmGridTex[0], dmGridTex[1], dmGridTex[2],
                DM_GX, DM_GY, true, false, false);

        // ---- root[5] Brightness ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, outFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(brightnessProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[1]);
        GLES20.glUniform1i(brightSource, 0);
        GLES20.glUniform1f(brightF, (4096f + 613) / 4096f);
        GLES20.glUniform1f(brightDist2, 162f * 162f);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);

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

    // ---- Starfields ----

    private void computeStars(Starfield[] fields, int fbo) {
        starRaster.clear();
        for (Starfield f : fields) {
            f.update(starRandom, starRaster);
        }
        agl.clear(fbo, 0x000000);
        agl.drawLines(quadVbo, fbo, starRaster, 1);
    }

    // ---- Dynamic Movement F4 ----

    private void computeDmMap(boolean beat) {
        dmCtx.set("alpha", 0.5f);
        if (!dmInited) {
            dmInited = true;
        }
        if (dmFrame != null) {
            dmFrame.exec(dmCtx);
        }
        if (beat && dmBeat != null) {
            dmBeat.exec(dmCtx);
        }
        float pxT = dmCtx.get("t");
        float pxC = dmCtx.get("c");
        int k = 0;
        for (int j = 0; j < DM_GY; j++) {
            for (int i = 0; i < DM_GX; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_GX - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_GY - 1);
                float x = xd * 2f / SRC_W;
                float y = yd * 2f / SRC_H;
                float hx = (pxT / 2f) - (x / 2f);
                float gx2 = (x / 2f) + (pxT / 2f);
                float hy = (pxC / 2f) - (y / 2f);
                float gy2 = (y / 2f) + (pxC / 2f);
                float ox = ((float) Math.sin(hx)) * ((float) Math.cos(gx2));
                float oy = ((float) Math.sin(hy)) * ((float) Math.cos(gy2));
                // rectcoords=1
                float sx = (ox + 1f) * SRC_W * 0.5f;
                float sy = (oy + 1f) * SRC_H * 0.5f;
                // wrap=0: clamp grid coordinates.
                gridX[k] = Math.max(0f, Math.min(SRC_W - 1, sx));
                gridY[k] = Math.max(0f, Math.min(SRC_H - 1, sy));
                k++;
            }
        }
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2],
                DM_GX, DM_GY, gridX, gridY, gridA);
    }

    private static int clamp24(long v) {
        if (v < 0) {
            return 0;
        }
        return v > 16777215L ? 16777215 : (int) v;
    }

    private static int clamp255(int v) {
        return v < 0 ? 0 : Math.min(255, v);
    }

    private static int avsToArgb(int c) {
        int b = c & 0xFF;
        int g = (c >> 8) & 0xFF;
        int r = (c >> 16) & 0xFF;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int blendAdj(int dst, int src, int alpha255) {
        int a = Math.max(0, Math.min(255, alpha255));
        int r = ((dst >> 16) & 0xFF) + ((((src >> 16) & 0xFF)
                - ((dst >> 16) & 0xFF)) * a) / 255;
        int g = ((dst >> 8) & 0xFF) + ((((src >> 8) & 0xFF)
                - ((dst >> 8) & 0xFF)) * a) / 255;
        int b = (dst & 0xFF) + (((src & 0xFF)
                - (dst & 0xFF)) * a) / 255;
        return 0xFF000000 | (clamp255(r) << 16) | (clamp255(g) << 8)
                | clamp255(b);
    }

    // ---- helpers ----

    private void uploadPlain(int tex, ByteBuffer data) {
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, SRC_W, SRC_H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, data);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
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

    private boolean ensureTargets() {
        GLES20.glGenTextures(2, lTex, 0);
        GLES20.glGenFramebuffers(2, lFbo, 0);
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(1, outTex, 0);
        GLES20.glGenFramebuffers(1, outFbo, 0);
        GLES20.glGenTextures(1, listStarTex, 0);
        GLES20.glGenTextures(1, rootStarTex, 0);
        GLES20.glGenFramebuffers(1, listStarFbo, 0);
        GLES20.glGenFramebuffers(1, rootStarFbo, 0);
        GLES20.glGenTextures(1, mapXTex, 0);
        GLES20.glGenTextures(1, mapYTex, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(lFbo[i], lTex[i])
                    || !makeTarget(rFbo[i], rTex[i])) {
                return false;
            }
        }
        if (!makeTarget(outFbo[0], outTex[0])
                || !makeTarget(listStarFbo[0], listStarTex[0])
                || !makeTarget(rootStarFbo[0], rootStarTex[0])) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        int[] plain = {mapXTex[0], mapYTex[0]};
        for (int tex : plain) {
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                    SRC_W, SRC_H, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                    starBytes);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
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
