package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * GL port of "Degnic - Fury (extreme remix) by fsk" (bundle 3).
 *
 * <p>Root clears every frame: Invert white; Dynamic Movement F2 (51x51,
 * polar, nomove=1, buffern=0, EEL F2|0..2) modifies fb in place by blending
 * towards black with the interpolated alpha field, i.e. white becomes
 * 255 - round(alpha*255) (computed on CPU and uploaded as a grey texture);
 * Stack [0,0,0] copies that frame to global buffer 0; ColorMap 1 (key=R,
 * blend 6 = map0[p.r] - pixel clamped) ; list 2 (blendIn=12 / blendOut=12
 * depth blends using buffer 0, ininvert=0 / outinvert=1, persistent list
 * buffer): blendIn = blendAdj(list, parent, depth(buf0)), ColorMap 2 (key=R,
 * replace, map0), Trans F5.1 (polar, subpixel, code d*=0.95, replace),
 * blendOut = blendAdj(parent, list, 255 - depth(buf0)); final Invert.</p>
 */
final class FuryViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Community Picks/Degnic - Fury (extreme remix) by fsk.avs";

    private static final int DM_G = 51;

    private static final int[] CMAP1 = {
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0x808080, 
0x828282, 0x868686, 0x898989, 0x8c8c8c, 0x8f8f8f, 0x939393, 0x969696, 0x999999, 
0x9d9d9d, 0xa0a0a0, 0xa3a3a3, 0xa6a6a6, 0xaaaaaa, 0xadadad, 0xb0b0b0, 0xb4b4b4, 
0xb7b7b7, 0xbababa, 0xbdbdbd, 0xc1c1c1, 0xc4c4c4, 0xc7c7c7, 0xcacaca, 0xcecece, 
0xd1d1d1, 0xd4d4d4, 0xd8d8d8, 0xdbdbdb, 0xdedede, 0xe1e1e1, 0xe5e5e5, 0xe8e8e8, 
0xebebeb, 0xefefef, 0xf2f2f2, 0xf5f5f5, 0xf8f8f8, 0xfcfcfc, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 
0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080, 0x808080
    };
    private static final int[] CMAP2 = {
0x401500, 0x401400, 0x411500, 0x411600, 0x421600, 0x421600, 0x431700, 0x431800, 
0x441800, 0x441900, 0x461900, 0x461900, 0x471a00, 0x481b00, 0x481b00, 0x491c00, 
0x491c00, 0x4a1d00, 0x4a1d00, 0x4c1e00, 0x4c1f00, 0x4d1e00, 0x4d1f00, 0x4e2000, 
0x4f2100, 0x4f2100, 0x502100, 0x502200, 0x522200, 0x522300, 0x532400, 0x532400, 
0x542400, 0x542500, 0x552600, 0x552600, 0x562700, 0x582700, 0x582700, 0x592800, 
0x592900, 0x5a2900, 0x5a2900, 0x5b2a00, 0x5b2b00, 0x5c2b00, 0x5d2c00, 0x5e2c00, 
0x5f2d00, 0x5f2d00, 0x602e00, 0x602f00, 0x612e00, 0x612f00, 0x623000, 0x633000, 
0x643100, 0x643100, 0x653200, 0x653200, 0x663300, 0x673400, 0x673400, 0x683400, 
0x693500, 0x6a3500, 0x6a3600, 0x6b3700, 0x6b3700, 0x6c3700, 0x6c3800, 0x6d3900, 
0xffac84, 0xfdaa82, 0xfba881, 0xf9a780, 0xf7a57e, 0xf6a37d, 0xf3a27c, 0xf2a17b, 
0xf09f79, 0xee9e78, 0xec9d77, 0xea9b76, 0xe89974, 0xe79873, 0xe49671, 0xe39670, 
0xe1946f, 0xdf926e, 0xdd906c, 0xdb8f6b, 0xd98e6a, 0xd88c69, 0xd58a67, 0xd48966, 
0xd28764, 0xd08763, 0xce8562, 0xcc8361, 0xca815f, 0xc9805e, 0xc67f5d, 0xc57e5c, 
0xc37c5a, 0xc17a59, 0xbf7958, 0xbd7856, 0xbb7655, 0xba7454, 0xb77252, 0xb67151, 
0xb47050, 0xb26f4f, 0xb06d4d, 0xae6b4c, 0xac6a4b, 0xab694a, 0xa86748, 0xa76647, 
0xa56445, 0xa36344, 0xa16143, 0x9f5f41, 0x9d5e40, 0x9b5c3f, 0x995b3e, 0x97593c, 
0x96583b, 0x935639, 0x925538, 0x905437, 0x8e5236, 0x8c5034, 0x8a4f33, 0x884e32, 
0x874d31, 0x844b2f, 0x83492e, 0x81472d, 0x7f472c, 0x7d452a, 0x7b4329, 0x794127, 
0x784026, 0x753f25, 0x743e24, 0x723c22, 0x703a21, 0x6e3820, 0x6c381f, 0x6a361d, 
0x69351c, 0x66331a, 0x653119, 0x633018, 0x612f17, 0x5f2d15, 0x5d2b14, 0x5b2913, 
0x5a2912, 0x572710, 0x56260f, 0x54240d, 0x52220c, 0x50210b, 0x4e200a, 0x4c1e08, 
0x4b1d07, 0x481c06, 0x471a05, 0x451803, 0x431702, 0x411501, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 
0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84, 0xffac84
    };

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    // Trans F5.1 map decode (ow/xp/oh/yp packed by packTrans, spill included).
    static final String TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uMapX;\n"
            + "uniform sampler2D uMapY;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec4 mx=texture2D(uMapX,vUv);\n"
            + " vec3 mxq=floor(mx.rgb*255.0+0.5);\n"
            + " vec4 my=texture2D(uMapY,vUv);\n"
            + " vec3 myq=floor(my.rgb*255.0+0.5);\n"
            + " float ow=mxq.r*256.0+mxq.g;\n"
            + " float xp=mxq.b;\n"
            + " float oh=myq.r*256.0+myq.g;\n"
            + " float yp=myq.b;\n"
            + " float tx=xp/32.0;\n"
            + " float ty=yp/32.0;\n"
            + " vec3 c00=floor(texture2D(uSrc,vec2((ow+0.5)/uSize.x,1.0-(oh+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c10=floor(texture2D(uSrc,vec2((ow+1.5)/uSize.x,1.0-(oh+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c01=floor(texture2D(uSrc,vec2((ow+0.5)/uSize.x,1.0-(oh+1.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c11=floor(texture2D(uSrc,vec2((ow+1.5)/uSize.x,1.0-(oh+1.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=c00*(1.0-tx)*(1.0-ty)+c10*tx*(1.0-ty)+c01*(1.0-tx)*ty+c11*tx*ty;\n"
            + " gl_FragColor=vec4(floor(v+0.5)/255.0,1.0);\n"
            + "}\n";

    // ColorMap 1: key=R, blend 6 = max(0, map0[key] - pixel).
    static final String CMAP1_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float k=p.r;\n"
            + " vec3 m=floor(texture2D(uMap,vec2((k+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(m-p,vec3(0.0))/255.0,1.0);\n"
            + "}\n";

    // List2 blendIn 12: dst(list) = blendAdj(dst, src(parent), depth(buf0)),
    // depth = max(r,g,b) of buffer 0 (ininvert=0).
    static final String BLENDIN_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uDepth;\n"
            + "void main(){\n"
            + " vec3 d=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " vec3 s=floor(texture2D(uSrc,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uDepth,vUv).rgb*255.0+0.5);\n"
            + " float a=max(b.r,max(b.g,b.b));\n"
            + " vec3 diff=(s-d)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(d+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // ColorMap 2: key=R, replace with map0[key].
    static final String CMAP2_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float k=p.r;\n"
            + " vec3 m=floor(texture2D(uMap,vec2((k+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(m/255.0,1.0);\n"
            + "}\n";

    // List2 blendOut 12: root = blendAdj(root, list, depth(buf0)) with
    // outinvert=1 -> depth = 255 - max(r,g,b).
    static final String BLENDOUT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uList;\n"
            + "uniform sampler2D uDepth;\n"
            + "void main(){\n"
            + " vec3 d=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 s=floor(texture2D(uList,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uDepth,vUv).rgb*255.0+0.5);\n"
            + " float a=255.0-max(b.r,max(b.g,b.b));\n"
            + " vec3 diff=(s-d)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(d+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    static final String INVERT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4((255.0-c)/255.0,1.0);\n"
            + "}\n";

    // Persistent list2 buffer ping-pong.
    private final int[] pTex = new int[2];
    private final int[] pFbo = new int[2];
    private int pCur;
    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private final int[] outTex = new int[1];
    private final int[] outFbo = new int[1];
    private final int[] dmTex = new int[1];
    private final int[] dmFbo = new int[1];
    private final int[] dmGridTex = new int[3];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final int[] transMapX = new int[1];
    private final int[] transMapY = new int[1];
    private final int[] cmapTex1 = new int[1];
    private final int[] cmapTex2 = new int[1];
    private final ByteBuffer dmBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private boolean dmInited;
    private final float[] gridA = new float[DM_G * DM_G];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private int transProgram, cmap1Program, blendInProgram, cmap2Program;
    private int blendOutProgram, invertProgram;
    private int texPosition, texUv;
    private int transSrc, transMapXLoc, transMapYLoc, transSize;
    private int cmap1Source, cmap1Map;
    private int blendInDst, blendInSrc, blendInDepth;
    private int cmap2Source, cmap2Map;
    private int blendOutRoot, blendOutList, blendOutDepth;
    private int invertSource;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    FuryViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F2|0");
        dmFrame = GeneratedEel.program(PRESET + "|F2|1");
        dmBeat = GeneratedEel.program(PRESET + "|F2|2");
    }

    void init(int trans, int cmap1, int blendIn, int cmap2, int blendOut,
              int invert) {
        transProgram = trans;
        cmap1Program = cmap1;
        blendInProgram = blendIn;
        cmap2Program = cmap2;
        blendOutProgram = blendOut;
        invertProgram = invert;
        if (!isReady()) {
            return;
        }
        texPosition = GLES20.glGetAttribLocation(trans, "aPos");
        texUv = GLES20.glGetAttribLocation(trans, "aUv");
        transSrc = GLES20.glGetUniformLocation(trans, "uSrc");
        transMapXLoc = GLES20.glGetUniformLocation(trans, "uMapX");
        transMapYLoc = GLES20.glGetUniformLocation(trans, "uMapY");
        transSize = GLES20.glGetUniformLocation(trans, "uSize");
        cmap1Source = GLES20.glGetUniformLocation(cmap1, "uTex");
        cmap1Map = GLES20.glGetUniformLocation(cmap1, "uMap");
        blendInDst = GLES20.glGetUniformLocation(blendIn, "uDst");
        blendInSrc = GLES20.glGetUniformLocation(blendIn, "uSrc");
        blendInDepth = GLES20.glGetUniformLocation(blendIn, "uDepth");
        cmap2Source = GLES20.glGetUniformLocation(cmap2, "uTex");
        cmap2Map = GLES20.glGetUniformLocation(cmap2, "uMap");
        blendOutRoot = GLES20.glGetUniformLocation(blendOut, "uRoot");
        blendOutList = GLES20.glGetUniformLocation(blendOut, "uList");
        blendOutDepth = GLES20.glGetUniformLocation(blendOut, "uDepth");
        invertSource = GLES20.glGetUniformLocation(invert, "uTex");
    }

    boolean isReady() {
        if (transProgram == 0 || cmap1Program == 0 || blendInProgram == 0
                || cmap2Program == 0 || blendOutProgram == 0
                || invertProgram == 0) {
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

        // ---- root[2] DM F2 (nomove, buffern=0) ----
        computeDmFrame(beat);

        // ---- root[4] ColorMap 1 (key R, blend 6, map0) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmap1Program);
        bindTexture(GLES20.GL_TEXTURE0, dmTex[0]);
        GLES20.glUniform1i(cmap1Source, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapTex1[0]);
        GLES20.glUniform1i(cmap1Map, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

        // ---- root[5] list 2 (persistent buffer, blendIn/out = 12) ----
        // blendIn: list = blendAdj(list, parent(root1), depth(buf0=dmTex)).
        int nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blendInProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(blendInDst, 0);
        bindTexture(GLES20.GL_TEXTURE1, rTex[0]);
        GLES20.glUniform1i(blendInSrc, 1);
        bindTexture(GLES20.GL_TEXTURE2, dmTex[0]);
        GLES20.glUniform1i(blendInDepth, 2);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
        pCur = nextP;

        // ColorMap 2: replace with map0[red].
        nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmap2Program);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(cmap2Source, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapTex2[0]);
        GLES20.glUniform1i(cmap2Map, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        pCur = nextP;

        // Trans F5.1: polar d*=0.95, subpixel, replace.
        nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(transProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(transSrc, 0);
        bindTexture(GLES20.GL_TEXTURE1, transMapX[0]);
        GLES20.glUniform1i(transMapXLoc, 1);
        bindTexture(GLES20.GL_TEXTURE2, transMapY[0]);
        GLES20.glUniform1i(transMapYLoc, 2);
        GLES20.glUniform2f(transSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
        pCur = nextP;

        // blendOut: root = blendAdj(parent(root1), list, 255 - depth(buf0)).
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[1]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blendOutProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[0]);
        GLES20.glUniform1i(blendOutRoot, 0);
        bindTexture(GLES20.GL_TEXTURE1, pTex[pCur]);
        GLES20.glUniform1i(blendOutList, 1);
        bindTexture(GLES20.GL_TEXTURE2, dmTex[0]);
        GLES20.glUniform1i(blendOutDepth, 2);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);

        // ---- root[6] Invert ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, outFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(invertProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[1]);
        GLES20.glUniform1i(invertSource, 0);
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

    // ---- DM F2 nomove: alpha field 51x51 -> grey frame (255 - round(al*255)) ----

    private void computeDmFrame(boolean beat) {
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
        float sb = dmCtx.get("sb");
        float sz = dmCtx.get("sz");
        float tg = dmCtx.get("tg");
        float g = dmCtx.get("g");
        float s = dmCtx.get("s");
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM_G; j++) {
            for (int i = 0; i < DM_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_G - 1);
                float x = (xd * 2f / SRC_W) - sb;
                float y = (yd * 2f / SRC_H) + sz;
                float d = maxD > 0
                        ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f;
                float d1 = (float) Math.sqrt(Math.max(0f, (x * x) + (y * y)));
                float r1 = (((float) Math.atan2(x, y))
                        - (((d1 * tg) * 3f))) + (g * 0.7f);
                float sinR = (float) Math.sin(r1 * 2f);
                float cosD = (float) Math.cos(d * d);
                float dd = ((d1 * d1) / 1.2f)
                        * ((float) Math.sin(d - (Math.abs(sinR) * cosD)));
                float a = ((dd * 3f) + s);
                gridA[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        agl.uploadDmAlpha(dmGridTex[0], DM_G, DM_G, gridA);
        agl.dmAlpha(quadVbo, dmFbo[0], dmGridTex[0], DM_G, DM_G, true);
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

    // ---- static Trans F5.1 map (polar, subpixel, wrap=0, code d*=0.95) ----

    private void buildTransTable() {
        Eel.Program prog = GeneratedEel.program(PRESET + "|F5.1|0");
        if (prog == null) {
            return;
        }
        Eel.Context ctx = new Eel.Context();
        ctx.globals = globals;
        ctx.set("sw", SRC_W);
        ctx.set("sh", SRC_H);
        double maxd = Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) / 2.0;
        double w2 = SRC_W / 2.0;
        double h2 = SRC_H / 2.0;
        double xsc = 1.0 / w2;
        double ysc = 1.0 / h2;
        ByteBuffer bx = ByteBuffer.allocateDirect(SRC_W * SRC_H * 4)
                .order(ByteOrder.nativeOrder());
        ByteBuffer by = ByteBuffer.allocateDirect(SRC_W * SRC_H * 4)
                .order(ByteOrder.nativeOrder());
        for (int y = 0; y < SRC_H; y++) {
            for (int x = 0; x < SRC_W; x++) {
                double xd = x - w2;
                double yd = y - h2;
                ctx.set("x", (float) (xd * xsc));
                ctx.set("y", (float) (yd * ysc));
                double d0 = Math.sqrt(xd * xd + yd * yd) / maxd;
                double r0 = Math.atan2(yd, xd) + Math.PI * 0.5;
                ctx.set("d", (float) d0);
                ctx.set("r", (float) r0);
                prog.exec(ctx);
                double dd = ctx.get("d");
                double rr = ctx.get("r");
                // rect=false (polar)
                dd *= maxd;
                rr -= Math.PI / 2.0;
                double tmp1 = (SRC_H / 2) + Math.sin(rr) * dd;
                double tmp2 = (SRC_W / 2) + Math.cos(rr) * dd;
                int oh = (int) tmp1;
                int ow = (int) tmp2;
                int xp = (int) (32.0 * (tmp2 - ow));
                int yp = (int) (32.0 * (tmp1 - oh));
                if (ow < 0) {
                    xp = 0;
                    ow = 0;
                }
                if (ow >= SRC_W - 1) {
                    xp = 31;
                    ow = SRC_W - 2;
                }
                if (oh < 0) {
                    yp = 0;
                    oh = 0;
                }
                if (oh >= SRC_H - 1) {
                    yp = 31;
                    oh = SRC_H - 2;
                }
                int packed = (ow + oh * SRC_W) | (yp << 22) | (xp << 27);
                int offs = packed & ((1 << 22) - 1);
                ow = offs % SRC_W;
                oh = offs / SRC_W;
                xp = (packed >> 27) & 31;
                yp = (packed >> 22) & 31;
                int off = ((SRC_H - 1 - y) * SRC_W + x) * 4;
                bx.put(off, (byte) ((ow >> 8) & 0xFF));
                bx.put(off + 1, (byte) (ow & 0xFF));
                bx.put(off + 2, (byte) (xp & 0xFF));
                bx.put(off + 3, (byte) 255);
                by.put(off, (byte) ((oh >> 8) & 0xFF));
                by.put(off + 1, (byte) (oh & 0xFF));
                by.put(off + 2, (byte) (yp & 0xFF));
                by.put(off + 3, (byte) 255);
            }
        }
        bx.position(0);
        by.position(0);
        uploadPlain(transMapX[0], bx);
        uploadPlain(transMapY[0], by);
    }

    // ---- helpers ----

    private void uploadPlain(int tex, ByteBuffer data) {
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, SRC_W, SRC_H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, data);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private void uploadLut(int tex, int[] table) {
        ByteBuffer lut = ByteBuffer.allocateDirect(256 * 4)
                .order(ByteOrder.nativeOrder());
        for (int i = 0; i < 256; i++) {
            int c = table[i];
            lut.put((byte) ((c >> 16) & 0xFF));
            lut.put((byte) ((c >> 8) & 0xFF));
            lut.put((byte) (c & 0xFF));
            lut.put((byte) 255);
        }
        lut.flip();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 256, 1,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, lut);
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
        GLES20.glGenTextures(2, pTex, 0);
        GLES20.glGenFramebuffers(2, pFbo, 0);
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(1, outTex, 0);
        GLES20.glGenFramebuffers(1, outFbo, 0);
        GLES20.glGenTextures(1, dmTex, 0);
        GLES20.glGenFramebuffers(1, dmFbo, 0);
        GLES20.glGenTextures(1, transMapX, 0);
        GLES20.glGenTextures(1, transMapY, 0);
        GLES20.glGenTextures(1, cmapTex1, 0);
        GLES20.glGenTextures(1, cmapTex2, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(pFbo[i], pTex[i])
                    || !makeTarget(rFbo[i], rTex[i])) {
                return false;
            }
        }
        if (!makeTarget(outFbo[0], outTex[0])
                || !makeTarget(dmFbo[0], dmTex[0])) {
            return false;
        }
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        int[] plain = {transMapX[0], transMapY[0]};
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
                    dmBytes);
        }
        uploadLut(cmapTex1[0], CMAP1);
        uploadLut(cmapTex2[0], CMAP2);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        buildTransTable();
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        pCur = 0;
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
