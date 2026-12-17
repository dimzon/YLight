package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Random;

/**
 * GL port of "UnConeD - Retrosquares" (bundle 66).
 *
 * <p>Root clears every frame. Dynamic Movement F1 (17x17 grid, nomove=1,
 * source global buffer 0) builds an alpha field from EEL state and blends
 * the current frame (black) with global buffer 0 (grey 0x515151, produced by
 * a beat-only nested list's Clear+Stack: it exists from frame 1 on). Then:
 * Multiplier 0 turns non-black pixels white; Clear with average blend adds
 * colour 0xF96400; Channel Shift permutes channels, picking a random
 * permutation from the engine RNG on true beats; Stack copies the frame into
 * global buffer 1; Clear white; Dynamic Movement F7 (21x21, rectangular,
 * subpixel, wrap, alpha blend, source buffer 1, EEL F7 with random init)
 * warps the previous frame back over white; Convolution 7x7 (center 21,
 * ring -1, bias -1, scale 1, clamp) added to the frame; finally the beat-only
 * list also resets the constant buffer 0 colour. The BPM effect's arbitrary
 * 500 ms beat only gates that list, whose buffer 0 content is always the
 * same grey; it fires on frame 0 (epoch clock > 500 ms) and never changes
 * the picture afterwards.</p>
 */
final class RetrosquaresViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/UnConeD -Retrosquares.avs";

    // DM F1: subpixel=0, polar, xres=16 (17), yres=16 (17), blend=0,
    // wrap=1, buffern=1 (buffer 0), nomove=1.
    private static final int DM1_G = 17;
    // DM F7: subpixel=1, rect, xres=20 (21), yres=20 (21), blend=1,
    // wrap=1, buffern=2 (buffer 1), nomove=0.
    private static final int DM7_G = 21;

    // Root Clear 0xF96400 (AVS ints are 0x00RRGGBB): average blend.
    private static final int CLEAR_R = 0xF9;
    private static final int CLEAR_G = 0x64;
    private static final int CLEAR_B = 0x00;

    // Global buffer 0 content (Clear 0x515151 from the beat-only list).
    private static final float BUF0_GRAY = 0x51;

    // Convolution: enabled=1, wrap=0, absolute=0, twoPass=0; 7x7 kernel
    // center 21 with a radius-3 -1 ring; bias=-1 (scaled x256), scale=1.
    private static final float[] CONV_KERNEL = {
            0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -1, -1, 0, 0,
            0, -1, -1, -1, -1, -1, 0,
            0, -1, -1, 21, -1, -1, 0,
            0, -1, -1, -1, -1, -1, 0,
            0, 0, -1, -1, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
    };
    private static final float CONV_BIAS256 = -1f * 256f;
    private static final float CONV_SCALE = 1f;

    // Channel Shift modes (resource.h ids) and permutations {source R,G,B}.
    private static final int CHAN_RGB = 1183;
    private static final int CHAN_RBG = 1020;
    private static final int CHAN_GBR = 1018;
    private static final int CHAN_GRB = 1022;
    private static final int CHAN_BRG = 1019;
    private static final int CHAN_BGR = 1021;
    private static final int[] CHAN_MODES = {
            CHAN_RGB, CHAN_RBG, CHAN_GBR, CHAN_GRB, CHAN_BRG, CHAN_BGR};
    private static final int[][] CHAN_PERMS = {
            null, {0, 2, 1}, {1, 2, 0}, {1, 0, 2}, {2, 0, 1}, {2, 1, 0}};
    private static final int CHAN_INITIAL = 1023; // not a shift id -> no-op

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    static final String COPY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // DM F1 (nomove): dst=black, src=buffer 0 grey: blendAdj = (buf*a)/255.
    static final String F1_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uAlpha;\n"
            + "uniform float uBufVal;\n"
            + "void main(){\n"
            + " float a=floor(texture2D(uAlpha,vUv).r*255.0+0.5);\n"
            + " float v=floor(uBufVal*a/255.0);\n"
            + " gl_FragColor=vec4(vec3(v)/255.0,1.0);\n"
            + "}\n";

    // Multiplier 0: any non-black pixel becomes white, black stays black.
    static final String MULTIPLIER_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float v=(c.r+c.g+c.b)>0.5 ? 255.0 : 0.0;\n"
            + " gl_FragColor=vec4(vec3(v)/255.0,1.0);\n"
            + "}\n";

    // Clear with average blend: (dst + colour) / 2 integer division.
    static final String CLEAR_AVG_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uColor;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((c+uColor)*0.5)/255.0,1.0);\n"
            + "}\n";

    // Channel Shift permutation.
    static final String CHANNEL_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uPerm;\n"
            + "float pick(vec3 c,float p){ return p<0.5 ? c.r : (p<1.5 ? c.g : c.b); }\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=vec3(pick(c,uPerm.x),pick(c,uPerm.y),pick(c,uPerm.z));\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    // DM F7: CPU map holds wrapped subpixel coords (24-bit x/y) and alpha;
    // bilinear sample of buffer 1 (clamped neighbours) blended with white.
    static final String DM7_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uMapX;\n"
            + "uniform sampler2D uMapY;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec4 tx4=texture2D(uMapX,vUv);\n"
            + " vec3 mx=floor(tx4.rgb*255.0+0.5);\n"
            + " float a=floor(tx4.a*255.0+0.5);\n"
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
            + " vec3 sampled=floor(v+0.5);\n"
            + " vec3 dst=vec3(255.0);\n"
            + " vec3 diff=(sampled-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // List blendOut 4 (add): root = min(255, root + conv(root)).
    static final String ADD_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uConv;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uConv,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(a+b,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private final int[] buf1Tex = new int[1];
    private final int[] buf1Fbo = new int[1];
    private final int[] convTex = new int[1];
    private final int[] convFbo = new int[1];
    private final int[] alphaTex = new int[1];
    private final int[] mapXTex = new int[1];
    private final int[] mapYTex = new int[1];
    private final int[] dm1Tex = new int[3];
    private final int[] dm7Tex = new int[3];
    private final float[] gridX1 = new float[DM1_G * DM1_G];
    private final float[] gridY1 = new float[DM1_G * DM1_G];
    private int constGray, constBlack;
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final ByteBuffer alphaBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapXBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapYBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context dm1Ctx = new Eel.Context();
    private Eel.Program dm1Point, dm1Frame, dm1Beat;
    private final Eel.Context dm7Ctx = new Eel.Context();
    private Eel.Program dm7Point, dm7Frame, dm7Beat, dm7Init;
    private boolean dm7Inited;
    private final float[] gridA1 = new float[DM1_G * DM1_G];
    private final float[] gridX7 = new float[DM7_G * DM7_G];
    private final float[] gridY7 = new float[DM7_G * DM7_G];
    private final float[] gridA7 = new float[DM7_G * DM7_G];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private final Random chanRandom = new Random(1234);
    private int chanMode = CHAN_INITIAL;
    private boolean buf0Exists;

    private int copyProgram, f1Program, multProgram, clearAvgProgram;
    private int channelProgram, dm7Program, convProgram, addProgram;
    private int texPosition, texUv;
    private int copySource;
    private int f1Alpha, f1BufVal;
    private int multSource;
    private int clearAvgSource, clearAvgColor;
    private int channelSource, channelPerm;
    private int dm7Src, dm7MapX, dm7MapY, dm7Size;
    private int convSource, convSize, convKernel, convScale, convBias;
    private int addRoot, addConv;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    RetrosquaresViz() {
        dm1Ctx.globals = globals;
        dm1Point = GeneratedEel.program(PRESET + "|F1|0");
        dm1Frame = GeneratedEel.program(PRESET + "|F1|1");
        dm1Beat = GeneratedEel.program(PRESET + "|F1|2");
        dm7Ctx.globals = globals;
        dm7Point = GeneratedEel.program(PRESET + "|F7|0");
        dm7Frame = GeneratedEel.program(PRESET + "|F7|1");
        dm7Beat = GeneratedEel.program(PRESET + "|F7|2");
        dm7Init = GeneratedEel.program(PRESET + "|F7|3");
    }

    void init(int copy, int f1, int mult, int clearAvg, int channel,
              int dm7, int conv, int add) {
        copyProgram = copy;
        f1Program = f1;
        multProgram = mult;
        clearAvgProgram = clearAvg;
        channelProgram = channel;
        dm7Program = dm7;
        convProgram = conv;
        addProgram = add;
        if (!isReady()) {
            return;
        }
        texPosition = GLES20.glGetAttribLocation(copy, "aPos");
        texUv = GLES20.glGetAttribLocation(copy, "aUv");
        copySource = GLES20.glGetUniformLocation(copy, "uTex");
        f1Alpha = GLES20.glGetUniformLocation(f1, "uAlpha");
        f1BufVal = GLES20.glGetUniformLocation(f1, "uBufVal");
        multSource = GLES20.glGetUniformLocation(mult, "uTex");
        clearAvgSource = GLES20.glGetUniformLocation(clearAvg, "uTex");
        clearAvgColor = GLES20.glGetUniformLocation(clearAvg, "uColor");
        channelSource = GLES20.glGetUniformLocation(channel, "uTex");
        channelPerm = GLES20.glGetUniformLocation(channel, "uPerm");
        dm7Src = GLES20.glGetUniformLocation(dm7, "uSrc");
        dm7MapX = GLES20.glGetUniformLocation(dm7, "uMapX");
        dm7MapY = GLES20.glGetUniformLocation(dm7, "uMapY");
        dm7Size = GLES20.glGetUniformLocation(dm7, "uSize");
        convSource = ConvGl.sourceLocation(conv);
        convSize = ConvGl.sizeLocation(conv);
        convKernel = ConvGl.kernelLocation(conv);
        convScale = ConvGl.scaleLocation(conv);
        convBias = ConvGl.biasLocation(conv);
        addRoot = GLES20.glGetUniformLocation(add, "uRoot");
        addConv = GLES20.glGetUniformLocation(add, "uConv");
    }

    boolean isReady() {
        if (copyProgram == 0 || f1Program == 0 || multProgram == 0
                || clearAvgProgram == 0 || channelProgram == 0
                || dm7Program == 0 || convProgram == 0 || addProgram == 0) {
            return false;
        }
        return dm1Point != null && dm1Frame != null && dm1Beat != null
                && dm7Point != null && dm7Frame != null && dm7Beat != null
                && dm7Init != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        setCommon(dm1Ctx, beat);
        dm1Ctx.wave = wave576;
        setCommon(dm7Ctx, beat);
        dm7Ctx.wave = wave576;

        // ---- root[1] DM F1 (nomove, 17x17 alpha field) ----
        computeDm1AlphaMap(beat);
        int srcConst = buf0Exists ? constGray : constBlack;
        agl.dmEx(quad, rFbo[0], srcConst, srcConst, 0x000000,
                dm1Tex[0], dm1Tex[1], dm1Tex[2], DM1_G, DM1_G,
                true, true, false);

        // ---- root[2] Multiplier 0 (non-black -> white) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[1]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(multProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[0]);
        GLES20.glUniform1i(multSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        int cur = 1;

        // ---- root[3] Clear 0xF96400 with average blend ----
        int next = 1 - cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(clearAvgProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[cur]);
        GLES20.glUniform1i(clearAvgSource, 0);
        GLES20.glUniform3f(clearAvgColor, CLEAR_R, CLEAR_G, CLEAR_B);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        cur = next;

        // ---- root[4] Channel Shift (random permutation on true beats) ----
        if (beat) {
            chanMode = CHAN_MODES[chanRandom.nextInt(CHAN_MODES.length)];
        }
        int[] perm = chanPerm(chanMode);
        if (perm != null) {
            next = 1 - cur;
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(channelProgram);
            bindTexture(GLES20.GL_TEXTURE0, rTex[cur]);
            GLES20.glUniform1i(channelSource, 0);
            GLES20.glUniform3f(channelPerm, perm[0], perm[1], perm[2]);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            cur = next;
        }

        // ---- root[5] Stack [0,1,0]: copy frame to global buffer 1 ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, buf1Fbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(copyProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[cur]);
        GLES20.glUniform1i(copySource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);

        // ---- root[6] Clear white + root[7] DM F7 (source buffer 1) ----
        computeDm7Maps(beat);
        next = 1 - cur;
        agl.dmEx(quad, rFbo[next], buf1Tex[0], buf1Tex[0], 0xFFFFFF,
                dm7Tex[0], dm7Tex[1], dm7Tex[2], DM7_G, DM7_G,
                true, true, true);
        cur = next;

        // ---- root[8] BPM arbitrary 500 ms: only gates the beat-only list
        // whose buffer 0 colour is always the same grey. It fires on frame 0,
        // creating buffer 0 for subsequent frames. ----

        // ---- root[9] List A (copy in, add out): 7x7 convolution + add ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, convFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(convProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[cur]);
        GLES20.glUniform1i(convSource, 0);
        GLES20.glUniform2f(convSize, SRC_W, SRC_H);
        ConvGl.setKernel(convKernel, CONV_KERNEL);
        GLES20.glUniform1f(convScale, CONV_SCALE);
        GLES20.glUniform1f(convBias, CONV_BIAS256);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        next = 1 - cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(addProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[cur]);
        GLES20.glUniform1i(addRoot, 0);
        bindTexture(GLES20.GL_TEXTURE1, convTex[0]);
        GLES20.glUniform1i(addConv, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        cur = next;

        // ---- root[10] beat-only list: Clear 0x515151 + Stack buffer 0 ----
        buf0Exists = true;

        frameIndex++;
        return rTex[cur];
    }

    private static int[] chanPerm(int mode) {
        switch (mode) {
            case CHAN_RBG:
                return CHAN_PERMS[1];
            case CHAN_GBR:
                return CHAN_PERMS[2];
            case CHAN_GRB:
                return CHAN_PERMS[3];
            case CHAN_BRG:
                return CHAN_PERMS[4];
            case CHAN_BGR:
                return CHAN_PERMS[5];
            default:
                return null; // CHAN_RGB / invalid: identity
        }
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- DM F1: alpha field (17x17) -> per-pixel alpha map ----

    private void computeDm1AlphaMap(boolean beat) {
        dm1Ctx.set("alpha", 0.5f);
        if (dm1Frame != null) {
            dm1Frame.exec(dm1Ctx);
        }
        if (beat && dm1Beat != null) {
            dm1Beat.exec(dm1Ctx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM1_G; j++) {
            for (int i = 0; i < DM1_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM1_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM1_G - 1);
                dm1Ctx.set("x", xd * 2f / SRC_W);
                dm1Ctx.set("y", yd * 2f / SRC_H);
                dm1Ctx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                dm1Ctx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                dm1Point.exec(dm1Ctx);
                float a = dm1Ctx.get("alpha");
                gridA1[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        agl.uploadDmGrid(dm1Tex[0], dm1Tex[1], dm1Tex[2], DM1_G, DM1_G,
                gridX1, gridY1, gridA1);
    }

    // ---- DM F7: 21x21 rectangular warp -> per-pixel x/y/alpha maps ----

    private void computeDm7Maps(boolean beat) {
        dm7Ctx.set("alpha", 0.5f);
        if (!dm7Inited) {
            if (dm7Init != null) {
                dm7Init.exec(dm7Ctx);
            }
            dm7Inited = true;
        }
        if (dm7Frame != null) {
            dm7Frame.exec(dm7Ctx);
        }
        if (beat && dm7Beat != null) {
            dm7Beat.exec(dm7Ctx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM7_G; j++) {
            for (int i = 0; i < DM7_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM7_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM7_G - 1);
                dm7Ctx.set("x", xd * 2f / SRC_W);
                dm7Ctx.set("y", yd * 2f / SRC_H);
                dm7Ctx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                dm7Ctx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                dm7Point.exec(dm7Ctx);
                // rectcoords=1
                float sx = (dm7Ctx.get("x") + 1f) * SRC_W * 0.5f;
                float sy = (dm7Ctx.get("y") + 1f) * SRC_H * 0.5f;
                gridX7[k] = sx;
                gridY7[k] = sy;
                float a = dm7Ctx.get("alpha");
                gridA7[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        agl.uploadDmGrid(dm7Tex[0], dm7Tex[1], dm7Tex[2], DM7_G, DM7_G,
                gridX7, gridY7, gridA7);
    }

    private void prepareColumns(int g) {
        for (int x = 0; x < SRC_W; x++) {
            float gxf = x * (float) (g - 1) / (SRC_W - 1);
            int i0 = Math.min((int) gxf, g - 2);
            float fx = gxf - i0;
            colI0[x] = i0;
            colFx[x] = fx;
            colOneFx[x] = 1f - fx;
        }
    }

    private static int clamp24(long v) {
        if (v < 0) {
            return 0;
        }
        return v > 16777215L ? 16777215 : (int) v;
    }

    // ---- helpers ----

    private void uploadTexture(int tex, ByteBuffer data) {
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
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(1, buf1Tex, 0);
        GLES20.glGenFramebuffers(1, buf1Fbo, 0);
        GLES20.glGenTextures(1, convTex, 0);
        GLES20.glGenFramebuffers(1, convFbo, 0);
        GLES20.glGenTextures(1, alphaTex, 0);
        GLES20.glGenTextures(1, mapXTex, 0);
        GLES20.glGenTextures(1, mapYTex, 0);
        for (int i = 0; i < 3; i++) {
            dm1Tex[i] = agl.newTexture();
            dm7Tex[i] = agl.newTexture();
        }
        constGray = agl.createSolidTexture(0x515151);
        constBlack = agl.createSolidTexture(0x000000);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(rFbo[i], rTex[i])) {
                return false;
            }
        }
        if (!makeTarget(buf1Fbo[0], buf1Tex[0])
                || !makeTarget(convFbo[0], convTex[0])) {
            return false;
        }
        int[] plain = {alphaTex[0], mapXTex[0], mapYTex[0]};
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
                    alphaBytes);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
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
