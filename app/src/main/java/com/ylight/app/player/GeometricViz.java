package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Random;

/**
 * GL port of "Amphirion - Geometric Sustinance" (bundle 1).
 *
 * <p>Root clears every frame. List 1 (blendOut=max) drives a persistent
 * buffer L: SuperScope F1.0 plots 800 dots on the top row (constant colour
 * gradient, precomputed), then Trans F1.1 (rect, subpixel) shifts y by
 * -0.04. Root then applies Mirror (15; random mask on beats from the engine
 * RNG), Invert, Trans F4 (rect, subpixel, EEL x*x&amp;log(x*2)),
 * LineMode replace/6px with SuperScopes F6/F7 (white horizontal lines),
 * LineMode alpha/2px (kind 7, alpha 102) with F9/F10 (black lines),
 * Dynamic Movement F11 (17x17, rect, subpixel, wrap, replace), Dynamic
 * Movement F12 (2x2, polar, subpixel, wrap, alpha blend 0.5 grid; EEL
 * F12|0..3), Stack max into global buffer 0, then list 2 (blendIn/Out = mul
 * with parent; persistent buffer): Bump F14.0 (depth from buffer 0, moving
 * light from EEL F14.0) and Dynamic Movement F14.1 (17x17, rect, subpixel,
 * wrap, replace), and finally OneTone colour (0,128,255) add-blend with
 * inverted brightness.</p>
 */
final class GeometricViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Community Picks/Amphirion - Geometric Sustinance.avs";

    private static final int DM_RECT_G = 17; // F11 and F14.1
    private static final int DM_POLAR_G = 2; // F12

    // Mirror bits (fxMirror code semantics).
    private static final int MIRROR_H1 = 1; // top half -> bottom half
    private static final int MIRROR_H2 = 2; // bottom half -> top half
    private static final int MIRROR_V1 = 4; // left half -> right half
    private static final int MIRROR_V2 = 8; // right half -> left half

    // LineMode 1: 0x00060000 -> replace, 6px white lines (F6/F7).
    private static final int LINE1_WIDTH = 6;
    // LineMode 2: 0x00029907 -> kind 7 (blendAdj), 2px; alpha = 255 - 0x99 = 102.
    private static final int LINE2_WIDTH = 2;
    private static final float LINE2_ALPHA = 102f;

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    // Trans (rect, subpixel, wrap=0): CPU map holds ow/xp and oh/yp
    // (1/32 subpixel quantisation like packTrans); clamped bilinear sample.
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

    // Mirror: H passes (from snapshot orig) overwrite full rows, so they
    // take precedence over the V passes for the affected half.
    static final String MIRROR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uV1;\n"
            + "uniform float uV2;\n"
            + "uniform float uH1;\n"
            + "uniform float uH2;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float sx=px;\n"
            + " float sy=py;\n"
            + " bool hAff=(py<floor(uSize.y*0.5)) ? (uH2>0.5) : (uH1>0.5);\n"
            + " if(hAff){\n"
            + "  sy=uSize.y-1.0-py;\n"
            + " } else {\n"
            + "  bool vAff=(px<floor(uSize.x*0.5)) ? (uV2>0.5) : (uV1>0.5);\n"
            + "  if(vAff){ sx=uSize.x-1.0-px; }\n"
            + " }\n"
            + " vec3 c=floor(texture2D(uSrc,vec2((sx+0.5)/uSize.x,1.0-(sy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    static final String INVERT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4((255.0-c)/255.0,1.0);\n"
            + "}\n";

    // Replace white 251 on group1 line coverage.
    static final String LINE1_APPLY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst;\n"
            + "uniform sampler2D uMask;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float m=floor(texture2D(uMask,vUv).r*255.0+0.5);\n"
            + " if(m>0.5){ c=vec3(251.0); }\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // blendAdj towards black with alpha 102, applied k (group2 coverage) times.
    static final String LINE2_APPLY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst;\n"
            + "uniform sampler2D uMask;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float k=floor(texture2D(uMask,vUv).g*255.0+0.5);\n"
            + " for(int i=0;i<8;i++){\n"
            + "  if(float(i)<k){ c=c-floor(c*102.0/255.0); }\n"
            + " }\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // DM rect (F11/F14.1): 24-bit wrapped coords, clamped bilinear, replace.
    static final String DM_RECT_FRAGMENT = "precision highp float;\n"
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

    // DM polar (F12): 24-bit wrapped coords in RGB, alpha in mapX.a;
    // blended with the current pixel via AVS blendAdj.
    static final String DM12_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uMapX;\n"
            + "uniform sampler2D uMapY;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " vec4 x4=texture2D(uMapX,vUv);\n"
            + " vec3 mx=floor(x4.rgb*255.0+0.5);\n"
            + " float a=floor(x4.a*255.0+0.5);\n"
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
            + " vec3 dst=floor(texture2D(uSrc,vUv).rgb*255.0+0.5);\n"
            + " vec3 diff=(sampled-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // Stack blend 7: max.
    static final String STACK_MAX_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA;\n"
            + "uniform sampler2D uB;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(a,b)/255.0,1.0);\n"
            + "}\n";

    // List blend 11: blendMul(a,b) = a*b/255 per channel.
    static final String MUL_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA;\n"
            + "uniform sampler2D uB;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor(a*b/255.0)/255.0,1.0);\n"
            + "}\n";

    // Bump F14.0: base = list buffer, depth = global buffer 0, buffern=1
    // (curbuf=false -> every interior pixel written; 1px black border).
    static final String BUMP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uBase;\n"
            + "uniform sampler2D uDepth;\n"
            + "uniform vec2 uSize;\n"
            + "uniform vec2 uCenter;\n"
            + "uniform float uDepthScaled;\n"
            + "float depthOf(vec3 c){ return max(c.r,max(c.g,c.b)); }\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " if(px<1.0 || px>uSize.x-2.0 || py<1.0 || py>uSize.y-2.0){\n"
            + "  gl_FragColor=vec4(0.0,0.0,0.0,1.0);\n"
            + "  return;\n"
            + " }\n"
            + " vec3 base=floor(texture2D(uBase,vUv).rgb*255.0+0.5);\n"
            + " vec3 m1=floor(texture2D(uDepth,vec2((px-0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 p1=floor(texture2D(uDepth,vec2((px+1.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 mw=floor(texture2D(uDepth,vec2((px+0.5)/uSize.x,1.0-(py-0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 pw=floor(texture2D(uDepth,vec2((px+0.5)/uSize.x,1.0-(py+1.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " float coul1=depthOf(p1)-depthOf(m1)-(px-uCenter.x);\n"
            + " float coul2=depthOf(pw)-depthOf(mw)-(py-uCenter.y);\n"
            + " float c1=127.0-abs(coul1);\n"
            + " float c2=127.0-abs(coul2);\n"
            + " vec3 outv;\n"
            + " if(c1<=0.0 || c2<=0.0){\n"
            + "  outv=min(base,vec3(254.0));\n"
            + " } else {\n"
            + "  float shade=floor(c1*c2*uDepthScaled/16384.0);\n"
            + "  outv=min(base+vec3(shade),vec3(254.0));\n"
            + " }\n"
            + " gl_FragColor=vec4(outv/255.0,1.0);\n"
            + "}\n";

    // OneTone colour ints[1]=33023=0x0080FF -> RGB(0,128,255),
    // blend=1 (add), invert=1: depth=255-max, out=(0,128*depth/255,depth),
    // result = fb + out clamped.
    static final String ONETONE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float d=255.0-max(c.r,max(c.g,c.b));\n"
            + " vec3 o=vec3(0.0,floor(128.0*d/255.0),d);\n"
            + " gl_FragColor=vec4(min(c+o,vec3(255.0))/255.0,1.0);\n"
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

    // Persistent buffers: list1 L, list2 P, global buffer 220? no: buf0.
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private final int[] pTex = new int[2];
    private final int[] pFbo = new int[2];
    private int pCur;
    private final int[] b0Tex = new int[2];
    private final int[] b0Fbo = new int[2];
    private int b0Cur;
    // Static trans maps.
    private final int[] t1MapX = new int[1];
    private final int[] t1MapY = new int[1];
    private final int[] t4MapX = new int[1];
    private final int[] t4MapY = new int[1];
    // Per-frame DM and line mask textures.
    private final int[] f11MapX = new int[1];
    private final int[] f11MapY = new int[1];
    private final int[] f12MapX = new int[1];
    private final int[] f12MapY = new int[1];
    private final int[] f141MapX = new int[1];
    private final int[] f141MapY = new int[1];
    private final int[] maskTex = new int[1];
    private final ByteBuffer mapXBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapYBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer maskBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer rowBytes = ByteBuffer
            .allocateDirect(SRC_W * 4).order(ByteOrder.nativeOrder());
    private final byte[] cov1 = new byte[SRC_W * SRC_H];
    private final byte[] cov2 = new byte[SRC_W * SRC_H];
    private final LineRaster lineRaster = new LineRaster();
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope scopeF6 = new Scope(globals, "F6");
    private final Scope scopeF7 = new Scope(globals, "F7");
    private final Scope scopeF9 = new Scope(globals, "F9");
    private final Scope scopeF10 = new Scope(globals, "F10");
    private final Scope[] lineScopes = {scopeF6, scopeF7, scopeF9, scopeF10};

    private final Eel.Context dm11Ctx = new Eel.Context();
    private Eel.Program dm11Point, dm11Frame, dm11Beat;
    private final Eel.Context dm12Ctx = new Eel.Context();
    private Eel.Program dm12Point, dm12Frame, dm12Beat, dm12Init;
    private boolean dm12Inited;
    private final Eel.Context bumpCtx = new Eel.Context();
    private Eel.Program bumpFrame, bumpBeat, bumpInit;
    private boolean bumpInited;
    private final Eel.Context dm141Ctx = new Eel.Context();
    private Eel.Program dm141Point, dm141Frame, dm141Beat;
    private final float[] gridX = new float[DM_RECT_G * DM_RECT_G];
    private final float[] gridY = new float[DM_RECT_G * DM_RECT_G];
    private final float[] gridA = new float[DM_RECT_G * DM_RECT_G];
    private final int[] maskFbo = new int[1];
    private final int[] dm11Grid = new int[3];
    private final int[] dm12Grid = new int[3];
    private final int[] dm141Grid = new int[3];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private final Random mirrorRandom = new Random(1234);

    private int transProgram, mirrorProgram, invertProgram;
    private int line1Program, line2Program, dmRectProgram, dm12Program;
    private int stackMaxProgram, mulProgram, bumpProgram, onetoneProgram;
    private int texPosition, texUv;
    private int transSrc, transMapX, transMapY, transSize;
    private int mirrorSrc, mirrorSize, mirrorV1, mirrorV2, mirrorH1, mirrorH2;
    private int invertSource;
    private int line1Dst, line1Mask, line2Dst, line2Mask;
    private int dmRectSrc, dmRectMapX, dmRectMapY, dmRectSize;
    private int dm12Src, dm12MapX, dm12MapY, dm12Size;
    private int stackMaxA, stackMaxB;
    private int mulA, mulB;
    private int bumpBase, bumpDepthTex, bumpSize, bumpCenter, bumpDepthScaled;
    private int onetoneSource;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    GeometricViz() {
        dm11Ctx.globals = globals;
        dm11Point = GeneratedEel.program(PRESET + "|F11|0");
        dm11Frame = GeneratedEel.program(PRESET + "|F11|1");
        dm11Beat = GeneratedEel.program(PRESET + "|F11|2");
        dm12Ctx.globals = globals;
        dm12Point = GeneratedEel.program(PRESET + "|F12|0");
        dm12Frame = GeneratedEel.program(PRESET + "|F12|1");
        dm12Beat = GeneratedEel.program(PRESET + "|F12|2");
        dm12Init = GeneratedEel.program(PRESET + "|F12|3");
        bumpCtx.globals = globals;
        bumpFrame = GeneratedEel.program(PRESET + "|F14.0|0");
        bumpBeat = GeneratedEel.program(PRESET + "|F14.0|1");
        bumpInit = GeneratedEel.program(PRESET + "|F14.0|2");
        dm141Ctx.globals = globals;
        dm141Point = GeneratedEel.program(PRESET + "|F14.1|0");
        dm141Frame = GeneratedEel.program(PRESET + "|F14.1|1");
        dm141Beat = GeneratedEel.program(PRESET + "|F14.1|2");
        java.util.Arrays.fill(gridA, 0.5f);
    }

    void init(int trans, int mirror, int invert, int line1, int line2,
              int dmRect, int dm12, int stackMax, int mul, int bump,
              int onetone) {
        transProgram = trans;
        mirrorProgram = mirror;
        invertProgram = invert;
        line1Program = line1;
        line2Program = line2;
        dmRectProgram = dmRect;
        dm12Program = dm12;
        stackMaxProgram = stackMax;
        mulProgram = mul;
        bumpProgram = bump;
        onetoneProgram = onetone;
        if (!isReady()) {
            return;
        }
        texPosition = GLES20.glGetAttribLocation(trans, "aPos");
        texUv = GLES20.glGetAttribLocation(trans, "aUv");
        transSrc = GLES20.glGetUniformLocation(trans, "uSrc");
        transMapX = GLES20.glGetUniformLocation(trans, "uMapX");
        transMapY = GLES20.glGetUniformLocation(trans, "uMapY");
        transSize = GLES20.glGetUniformLocation(trans, "uSize");
        mirrorSrc = GLES20.glGetUniformLocation(mirror, "uSrc");
        mirrorSize = GLES20.glGetUniformLocation(mirror, "uSize");
        mirrorV1 = GLES20.glGetUniformLocation(mirror, "uV1");
        mirrorV2 = GLES20.glGetUniformLocation(mirror, "uV2");
        mirrorH1 = GLES20.glGetUniformLocation(mirror, "uH1");
        mirrorH2 = GLES20.glGetUniformLocation(mirror, "uH2");
        invertSource = GLES20.glGetUniformLocation(invert, "uTex");
        line1Dst = GLES20.glGetUniformLocation(line1, "uDst");
        line1Mask = GLES20.glGetUniformLocation(line1, "uMask");
        line2Dst = GLES20.glGetUniformLocation(line2, "uDst");
        line2Mask = GLES20.glGetUniformLocation(line2, "uMask");
        dmRectSrc = GLES20.glGetUniformLocation(dmRect, "uSrc");
        dmRectMapX = GLES20.glGetUniformLocation(dmRect, "uMapX");
        dmRectMapY = GLES20.glGetUniformLocation(dmRect, "uMapY");
        dmRectSize = GLES20.glGetUniformLocation(dmRect, "uSize");
        dm12Src = GLES20.glGetUniformLocation(dm12, "uSrc");
        dm12MapX = GLES20.glGetUniformLocation(dm12, "uMapX");
        dm12MapY = GLES20.glGetUniformLocation(dm12, "uMapY");
        dm12Size = GLES20.glGetUniformLocation(dm12, "uSize");
        stackMaxA = GLES20.glGetUniformLocation(stackMax, "uA");
        stackMaxB = GLES20.glGetUniformLocation(stackMax, "uB");
        mulA = GLES20.glGetUniformLocation(mul, "uA");
        mulB = GLES20.glGetUniformLocation(mul, "uB");
        bumpBase = GLES20.glGetUniformLocation(bump, "uBase");
        bumpDepthTex = GLES20.glGetUniformLocation(bump, "uDepth");
        bumpSize = GLES20.glGetUniformLocation(bump, "uSize");
        bumpCenter = GLES20.glGetUniformLocation(bump, "uCenter");
        bumpDepthScaled = GLES20.glGetUniformLocation(bump, "uDepthScaled");
        onetoneSource = GLES20.glGetUniformLocation(onetone, "uTex");
        initRow0();
    }

    boolean isReady() {
        if (transProgram == 0 || mirrorProgram == 0
                || invertProgram == 0 || line1Program == 0 || line2Program == 0
                || dmRectProgram == 0 || dm12Program == 0
                || stackMaxProgram == 0 || mulProgram == 0
                || bumpProgram == 0 || onetoneProgram == 0) {
            return false;
        }
        if (dm11Point == null || dm11Frame == null || dm11Beat == null
                || dm12Point == null || dm12Frame == null || dm12Beat == null
                || dm12Init == null || bumpFrame == null || bumpInit == null
                || dm141Point == null || dm141Frame == null
                || dm141Beat == null) {
            return false;
        }
        for (Scope s : lineScopes) {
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
        for (Scope s : lineScopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
        }
        setCommon(dm11Ctx, beat);
        dm11Ctx.wave = wave576;
        setCommon(dm12Ctx, beat);
        dm12Ctx.wave = wave576;
        setCommon(bumpCtx, beat);
        bumpCtx.wave = wave576;
        setCommon(dm141Ctx, beat);
        dm141Ctx.wave = wave576;

        // ---- root[1] list1: persistent L: dots row0 + Trans F1.1 ----
        uploadTopRow(lTex[lCur]);
        int next = 1 - lCur;
        drawTrans(lTex[lCur], lFbo[next], t1MapX[0], t1MapY[0]);
        lCur = next;

        // ---- root[2] Mirror (random mask on true beats) ----
        int mirrorMode = 15;
        if (beat) {
            mirrorMode = mirrorRandom.nextInt(16) & 15;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(mirrorProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(mirrorSrc, 0);
        GLES20.glUniform2f(mirrorSize, SRC_W, SRC_H);
        GLES20.glUniform1f(mirrorV1, (mirrorMode & MIRROR_V1) != 0 ? 1f : 0f);
        GLES20.glUniform1f(mirrorV2, (mirrorMode & MIRROR_V2) != 0 ? 1f : 0f);
        GLES20.glUniform1f(mirrorH1, (mirrorMode & MIRROR_H1) != 0 ? 1f : 0f);
        GLES20.glUniform1f(mirrorH2, (mirrorMode & MIRROR_H2) != 0 ? 1f : 0f);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        int rCur = 0;

        // ---- root[3] Invert ----
        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(invertProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(invertSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        rCur = next;

        // ---- root[4] Trans F4 (fixed map) ----
        next = 1 - rCur;
        drawTrans(rTex[rCur], rFbo[next], t4MapX[0], t4MapY[0]);
        rCur = next;

        // ---- root[5..10] LineModes + F6/F7 (white) + F9/F10 (black) ----
        buildLineMasks(beat);
        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(line1Program);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(line1Dst, 0);
        bindTexture(GLES20.GL_TEXTURE1, maskTex[0]);
        GLES20.glUniform1i(line1Mask, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        rCur = next;

        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(line2Program);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(line2Dst, 0);
        bindTexture(GLES20.GL_TEXTURE1, maskTex[0]);
        GLES20.glUniform1i(line2Mask, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        rCur = next;

        // ---- root[11] Dynamic Movement F11 (rect, 17x17, wrap) ----
        computeDmRect(dm11Ctx, dm11Point, dm11Frame, dm11Beat,
                dm11Grid, beat);
        next = 1 - rCur;
        agl.dm(quad, rFbo[next], rTex[rCur], dm11Grid[0], dm11Grid[1],
                dm11Grid[2], DM_RECT_G, DM_RECT_G, true, false, true);
        rCur = next;

        // ---- root[12] Dynamic Movement F12 (polar, 2x2, wrap, blend) ----
        computeDm12(beat);
        next = 1 - rCur;
        agl.dmEx(quad, rFbo[next], rTex[rCur], rTex[rCur], -1,
                dm12Grid[0], dm12Grid[1], dm12Grid[2], DM_POLAR_G, DM_POLAR_G,
                true, true, true);
        rCur = next;

        // ---- root[13] Stack [0,0,7]: buffer0 = max(buffer0, root) ----
        int nextB = 1 - b0Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, b0Fbo[nextB]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(stackMaxProgram);
        bindTexture(GLES20.GL_TEXTURE0, b0Tex[b0Cur]);
        GLES20.glUniform1i(stackMaxA, 0);
        bindTexture(GLES20.GL_TEXTURE1, rTex[rCur]);
        GLES20.glUniform1i(stackMaxB, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        b0Cur = nextB;

        // ---- root[14] list2 (blendIn=11 mul, blendOut=11 mul) ----
        // blendIn: P = mul(P, parent root).
        int nextP = 1 - pCur;
        drawMul(pTex[pCur], rTex[rCur], pFbo[nextP]);
        pCur = nextP;

        // Bump F14.0 (depth from buffer 0).
        updateBump(beat);
        nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(bumpProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(bumpBase, 0);
        bindTexture(GLES20.GL_TEXTURE1, b0Tex[b0Cur]);
        GLES20.glUniform1i(bumpDepthTex, 1);
        GLES20.glUniform2f(bumpSize, SRC_W, SRC_H);
        GLES20.glUniform2f(bumpCenter, bumpCx, bumpCy);
        GLES20.glUniform1f(bumpDepthScaled, bumpDepthScaledValue);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        pCur = nextP;

        // DM F14.1 (rect, 17x17, wrap, replace).
        computeDmRect(dm141Ctx, dm141Point, dm141Frame, dm141Beat,
                dm141Grid, beat);
        nextP = 1 - pCur;
        agl.dm(quad, pFbo[nextP], pTex[pCur], dm141Grid[0], dm141Grid[1],
                dm141Grid[2], DM_RECT_G, DM_RECT_G, true, false, true);
        pCur = nextP;

        // blendOut: root = mul(parent root, P).
        next = 1 - rCur;
        drawMul(rTex[rCur], pTex[pCur], rFbo[next]);
        rCur = next;

        // ---- root[15] OneTone add-blend with inverted brightness ----
        next = 1 - rCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(onetoneProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[rCur]);
        GLES20.glUniform1i(onetoneSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        rCur = next;

        frameIndex++;
        return rTex[rCur];
    }

    private int bumpCx, bumpCy;
    private int bumpDepthScaledValue;

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- list1 static row0 dots + Trans maps ----

    private void initRow0() {
        for (int i = 0; i < SRC_W; i++) {
            rowBytes.put(i * 4, (byte) 0);
            rowBytes.put(i * 4 + 1, (byte) 0);
            rowBytes.put(i * 4 + 2, (byte) 0);
            rowBytes.put(i * 4 + 3, (byte) 255);
        }
        Eel.Program prog = GeneratedEel.program(PRESET + "|F1.0|0");
        if (prog == null) {
            return;
        }
        Eel.Context ctx = new Eel.Context();
        ctx.globals = globals;
        ctx.set("red", 251f / 255f);
        ctx.set("green", 251f / 255f);
        ctx.set("blue", 251f / 255f);
        ctx.set("skip", 0f);
        int n = 800;
        for (int a = 0; a < n; a++) {
            float frac = a / (float) (n - 1);
            ctx.set("i", frac);
            ctx.set("v", 0f);
            ctx.set("skip", 0f);
            prog.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f
                    && px >= 0 && px < SRC_W && py >= 0 && py < SRC_H) {
                rowBytes.put(px * 4, (byte) makeint255(ctx.get("red")));
                rowBytes.put(px * 4 + 1, (byte) makeint255(ctx.get("green")));
                rowBytes.put(px * 4 + 2, (byte) makeint255(ctx.get("blue")));
                rowBytes.put(px * 4 + 3, (byte) 255);
            }
        }
    }

    private void uploadTopRow(int lTexId) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, lTexId);
        rowBytes.position(0);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, SRC_H - 1,
                SRC_W, 1, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, rowBytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private void buildTransTables() {
        buildTransTableInto(GeneratedEel.program(PRESET + "|F1.1|0"),
                t1MapX[0], t1MapY[0]);
        buildTransTableInto(GeneratedEel.program(PRESET + "|F4|0"),
                t4MapX[0], t4MapY[0]);
    }

    private void buildTransTableInto(Eel.Program prog, int texX, int texY) {
        if (prog == null) {
            return;
        }
        Eel.Context ctx = new Eel.Context();
        ctx.globals = globals;
        double maxd = Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) / 2.0;
        double w2 = SRC_W / 2.0;
        double h2 = SRC_H / 2.0;
        double xsc = 1.0 / w2;
        double ysc = 1.0 / h2;
        ctx.set("sw", SRC_W);
        ctx.set("sh", SRC_H);
        mapXBytes.clear();
        mapYBytes.clear();
        for (int y = 0; y < SRC_H; y++) {
            for (int x = 0; x < SRC_W; x++) {
                double xd = x - w2;
                double yd = y - h2;
                ctx.set("x", (float) (xd * xsc));
                ctx.set("y", (float) (yd * ysc));
                double d = Math.sqrt(xd * xd + yd * yd) / maxd;
                double r = Math.atan2(yd, xd) + Math.PI * 0.5;
                ctx.set("d", (float) d);
                ctx.set("r", (float) r);
                prog.exec(ctx);
                double tmp1 = (ctx.get("y") + 1.0) * h2;
                double tmp2 = (ctx.get("x") + 1.0) * w2;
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
                // Mirror AvsEngine.packTrans bit packing and the fxTrans
                // unpack masks exactly: a negative ypartial spills into the
                // 27..31 bit field and ORs into the extracted xpartial.
                int packed = (ow + oh * SRC_W) | (yp << 22) | (xp << 27);
                int offs = packed & ((1 << 22) - 1);
                ow = offs % SRC_W;
                oh = offs / SRC_W;
                xp = (packed >> 27) & 31;
                yp = (packed >> 22) & 31;
                int off = ((SRC_H - 1 - y) * SRC_W + x) * 4;
                mapXBytes.put(off, (byte) ((ow >> 8) & 0xFF));
                mapXBytes.put(off + 1, (byte) (ow & 0xFF));
                mapXBytes.put(off + 2, (byte) (xp & 0xFF));
                mapXBytes.put(off + 3, (byte) 255);
                mapYBytes.put(off, (byte) ((oh >> 8) & 0xFF));
                mapYBytes.put(off + 1, (byte) (oh & 0xFF));
                mapYBytes.put(off + 2, (byte) (yp & 0xFF));
                mapYBytes.put(off + 3, (byte) 255);
            }
        }
        mapXBytes.position(0);
        mapYBytes.position(0);
        uploadTextureFromBuffer(texX, mapXBytes);
        uploadTextureFromBuffer(texY, mapYBytes);
        mapXBytes.clear();
        mapYBytes.clear();
    }

    // ---- root SuperScopes F6/F7/F9/F10 -> coverage masks ----

    private void buildLineMasks(boolean beat) {
        agl.clear(maskFbo[0], 0x000000);
        // group 1: F6, F7 (white replace 6px) -> R channel coverage marker.
        lineRaster.clear();
        runScope(scopeF6, LINE1_WIDTH, beat);
        runScope(scopeF7, LINE1_WIDTH, beat);
        agl.drawLinesSolid(maskFbo[0], lineRaster, 0x010000, 1);
        // group 2: F9, F10 (black blendAdj alpha102, 2px) -> G channel count.
        lineRaster.clear();
        runScope(scopeF9, LINE2_WIDTH, beat);
        runScope(scopeF10, LINE2_WIDTH, beat);
        agl.drawLinesSolid(maskFbo[0], lineRaster, 0x000100, 1);
    }

    private void runScope(Scope scope, int width, boolean beat) {
        Eel.Context ctx = scope.ctx;
        ctx.set("skip", 0f);
        ctx.set("drawmode", 1f);
        ctx.set("linesize", (float) width);
        ctx.set("red", 1f);
        ctx.set("green", 1f);
        ctx.set("blue", 1f);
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
                    lineRaster.raster(lx, ly, px, py, width, 1f, 1f, 1f);
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    private void rasterizeCov(byte[] cov, boolean increment) {
        float[] d = lineRaster.data;
        int n = lineRaster.floats;
        for (int v = 0; v + 30 <= n; v += 30) {
            int x0 = (int) d[v];
            int y0 = (int) d[v + 1];
            int x1 = (int) d[v + 5];
            int y1 = (int) d[v + 11];
            if (x0 < 0) {
                x0 = 0;
            }
            if (x1 > SRC_W) {
                x1 = SRC_W;
            }
            if (y0 < 0) {
                y0 = 0;
            }
            if (y1 > SRC_H) {
                y1 = SRC_H;
            }
            for (int yy = y0; yy < y1; yy++) {
                int row = yy * SRC_W;
                for (int xx = x0; xx < x1; xx++) {
                    int idx = row + xx;
                    if (increment) {
                        int c = cov[idx] & 0xFF;
                        if (c < 8) {
                            cov[idx] = (byte) (c + 1);
                        }
                    } else {
                        cov[idx] = 1;
                    }
                }
            }
        }
    }

    // ---- Dynamic Movements ----

    private void computeDmRect(Eel.Context ctx, Eel.Program point,
                               Eel.Program frame, Eel.Program beat,
                               int[] gridTex, boolean isBeat) {
        ctx.set("alpha", 0.5f);
        if (frame != null) {
            frame.exec(ctx);
        }
        if (isBeat && beat != null) {
            beat.exec(ctx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM_RECT_G; j++) {
            for (int i = 0; i < DM_RECT_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_RECT_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_RECT_G - 1);
                ctx.set("x", xd * 2f / SRC_W);
                ctx.set("y", yd * 2f / SRC_H);
                ctx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                ctx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                point.exec(ctx);
                gridX[k] = (ctx.get("x") + 1f) * SRC_W * 0.5f;
                gridY[k] = (ctx.get("y") + 1f) * SRC_H * 0.5f;
                k++;
            }
        }
        agl.uploadDmGrid(gridTex[0], gridTex[1], gridTex[2],
                DM_RECT_G, DM_RECT_G, gridX, gridY, gridA);
    }

    private void computeDm12(boolean isBeat) {
        dm12Ctx.set("alpha", 0.5f);
        if (!dm12Inited) {
            if (dm12Init != null) {
                dm12Init.exec(dm12Ctx);
            }
            dm12Inited = true;
        }
        if (dm12Frame != null) {
            dm12Frame.exec(dm12Ctx);
        }
        if (isBeat && dm12Beat != null) {
            dm12Beat.exec(dm12Ctx);
        }
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM_POLAR_G; j++) {
            for (int i = 0; i < DM_POLAR_G; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_POLAR_G - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_POLAR_G - 1);
                dm12Ctx.set("x", xd * 2f / SRC_W);
                dm12Ctx.set("y", yd * 2f / SRC_H);
                dm12Ctx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                dm12Ctx.set("r", (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f);
                dm12Point.exec(dm12Ctx);
                // rectcoords=0 (polar)
                float d = dm12Ctx.get("d") * maxD;
                float r = dm12Ctx.get("r") - (float) Math.PI * 0.5f;
                gridX[k] = SRC_W / 2f + (float) Math.cos(r) * d;
                gridY[k] = SRC_H / 2f + (float) Math.sin(r) * d;
                float a = dm12Ctx.get("alpha");
                gridA[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        agl.uploadDmGrid(dm12Grid[0], dm12Grid[1], dm12Grid[2],
                DM_POLAR_G, DM_POLAR_G, gridX, gridY, gridA);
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

    // ---- Bump F14.0 ----

    private void updateBump(boolean beat) {
        if (!bumpInited) {
            bumpCtx.set("bi", 1f);
            if (bumpInit != null) {
                bumpInit.exec(bumpCtx);
            }
            bumpInited = true;
        }
        if (bumpFrame != null) {
            bumpFrame.exec(bumpCtx);
        }
        if (beat && bumpBeat != null) {
            bumpBeat.exec(bumpCtx);
        }
        bumpCtx.set("isbeat", beat ? -1f : 1f);
        bumpCtx.set("islbeat", 1f);
        int cx = (int) (bumpCtx.get("x") * SRC_W);
        int cy = (int) (bumpCtx.get("y") * SRC_H);
        bumpCx = Math.max(0, Math.min(SRC_W, cx));
        bumpCy = Math.max(0, Math.min(SRC_H, cy));
        float bi = bumpCtx.get("bi");
        bi = bi < 0f ? 0f : Math.min(bi, 1f);
        // depth == depth2 == 100, so bumpDepth stays 100.
        int depthNow = (int) (100 * bi);
        bumpDepthScaledValue = (depthNow << 8) / 100;
    }

    // ---- passes ----

    private void drawTrans(int srcTex, int dstFbo, int mapXTexId, int mapYTexId) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(transProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(transSrc, 0);
        bindTexture(GLES20.GL_TEXTURE1, mapXTexId);
        GLES20.glUniform1i(transMapX, 1);
        bindTexture(GLES20.GL_TEXTURE2, mapYTexId);
        GLES20.glUniform1i(transMapY, 2);
        GLES20.glUniform2f(transSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
    }

    private void drawDmRect(int srcTex, int dstFbo, int mapXTexId, int mapYTexId) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(dmRectProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(dmRectSrc, 0);
        bindTexture(GLES20.GL_TEXTURE1, mapXTexId);
        GLES20.glUniform1i(dmRectMapX, 1);
        bindTexture(GLES20.GL_TEXTURE2, mapYTexId);
        GLES20.glUniform1i(dmRectMapY, 2);
        GLES20.glUniform2f(dmRectSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
    }

    private void drawMul(int texA, int texB, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(mulProgram);
        bindTexture(GLES20.GL_TEXTURE0, texA);
        GLES20.glUniform1i(mulA, 0);
        bindTexture(GLES20.GL_TEXTURE1, texB);
        GLES20.glUniform1i(mulB, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
    }

    // ---- helpers ----

    private void uploadTextureFromBuffer(int tex, ByteBuffer data) {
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
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(2, pTex, 0);
        GLES20.glGenFramebuffers(2, pFbo, 0);
        GLES20.glGenTextures(2, b0Tex, 0);
        GLES20.glGenFramebuffers(2, b0Fbo, 0);
        GLES20.glGenTextures(1, t1MapX, 0);
        GLES20.glGenTextures(1, t1MapY, 0);
        GLES20.glGenTextures(1, t4MapX, 0);
        GLES20.glGenTextures(1, t4MapY, 0);
        GLES20.glGenTextures(1, f11MapX, 0);
        GLES20.glGenTextures(1, f11MapY, 0);
        GLES20.glGenTextures(1, f12MapX, 0);
        GLES20.glGenTextures(1, f12MapY, 0);
        GLES20.glGenTextures(1, f141MapX, 0);
        GLES20.glGenTextures(1, f141MapY, 0);
        GLES20.glGenTextures(1, maskTex, 0);
        GLES20.glGenFramebuffers(1, maskFbo, 0);
        for (int i = 0; i < 3; i++) {
            dm11Grid[i] = agl.newTexture();
            dm12Grid[i] = agl.newTexture();
            dm141Grid[i] = agl.newTexture();
        }
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(lFbo[i], lTex[i])
                    || !makeTarget(rFbo[i], rTex[i])
                    || !makeTarget(pFbo[i], pTex[i])
                    || !makeTarget(b0Fbo[i], b0Tex[i])) {
                return false;
            }
        }
        int[] plain = {
                t1MapX[0], t1MapY[0], t4MapX[0], t4MapY[0],
                f11MapX[0], f11MapY[0], f12MapX[0], f12MapY[0],
                f141MapX[0], f141MapY[0], maskTex[0]};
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
                    mapXBytes);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        if (!makeTarget(maskFbo[0], maskTex[0])) {
            return false;
        }
        buildTransTables();
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        lCur = 0;
        pCur = 0;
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
