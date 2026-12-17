package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "Tuggummi - Odour Control" (bundle 52).
 *
 * <p>Root clears nothing, but root[1] (persistent list, blendOut=1 replace)
 * replaces the frame each time. Its buffer L loses 3 per channel (Fadeout 3),
 * gets SuperScope F1.2 (waveform, 68 points = (int)sqrt(w+h)*3, lines
 * replace/3px, white; frame code moves yt/rt and rebuilds n) and is then
 * warped by Dynamic Movement F1.3 (21x21, rect, subpixel, replace, EEL
 * vortex with rand in beat code). Root then runs 7x7 Convolution (bias 0,
 * scale 16), ColorMap 1 (key=min((r+g+b)/2,255), add blend, baked map 0),
 * a persistent list (blendIn=max with the parent, Fadeout 30/256 toward
 * RGB(0,0,255), Channel Shift GBR, blendOut=subtract from the parent) and
 * ColorMap 2 (key=max(r,g,b), add blend, baked map 0).</p>
 */
final class OdourViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/Tuggummi - Odour Control.avs";

    // LineMode inside list1: 0x00030000 -> replace, 3px lines.
    private static final int LINE_WIDTH = 3;

    // DM F1.3: subpixel=1, rectcoords=1, xres=20 (21), yres=20 (21),
    // blend=0, wrap=0, buffern=0, nomove=0.
    private static final int DM_G = 21;

    // Convolution: 7x7, bias 0, scale 16.
    private static final float[] CONV_KERNEL = {
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 2, 0, 0, 0, 0,
            0, 0, 0, 2, 0, 2, 0,
            0, 0, 2, 0, 2, 0, 0,
            0, 2, 0, 2, 0, 0, 0,
            0, 0, 0, 0, 2, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
    };
    private static final float CONV_BIAS256 = 0f;
    private static final float CONV_SCALE = 16f;

    // Fadeout in list2: length 30, colour int 255 -> raw 0x0000FF (blue).
    private static final float LIST2_FADE = 30f / 256f;

    // ColorMap 1 (key 3 = min((r+g+b)/2,255), add blend, map0).
    private static final int[] CMAP1 = {
0x800000, 0x800003, 0x810106, 0x820209, 0x83030c, 0x84030f, 0x850412, 0x860515, 
0x880619, 0x89071c, 0x8a071f, 0x8b0822, 0x8c0925, 0x8d0a28, 0x8e0a2b, 0x900b2f, 
0x910c32, 0x920d35, 0x930e38, 0x940e3b, 0x950f3e, 0x961041, 0x981145, 0x991248, 
0x9a124b, 0x9b134e, 0x9c1451, 0x9d1554, 0x9e1557, 0x9f165a, 0xa1175e, 0xa21861, 
0xa31964, 0xa41967, 0xa51a6a, 0xa61b6d, 0xa71c70, 0xa91d74, 0xaa1d77, 0xab1e7a, 
0xac1f7d, 0xad2080, 0xae2083, 0xaf2186, 0xb1228a, 0xb2238d, 0xb32490, 0xb42493, 
0xb52596, 0xb62699, 0xb7279c, 0xb928a0, 0xba28a3, 0xbb29a6, 0xbc2aa9, 0xbd2bac, 
0xbe2baf, 0xbf2cb2, 0xc02db5, 0xc22eb9, 0xc32fbc, 0xc42fbf, 0xc530c2, 0xc631c5, 
0xff4020, 0xfd3f1f, 0xfc3e1f, 0xfa3d1e, 0xf83c1e, 0xf73b1d, 0xf53b1d, 0xf43a1d, 
0xf2391c, 0xf0381c, 0xef371b, 0xed361b, 0xeb361b, 0xea351a, 0xe8341a, 0xe63319, 
0xe53219, 0xe33219, 0xe13118, 0xe03018, 0xde2f17, 0xdd2e17, 0xdb2d16, 0xd92d16, 
0xd82c16, 0xd62b15, 0xd42a15, 0xd32914, 0xd12914, 0xcf2814, 0xce2713, 0xcc2613, 
0xca2512, 0xc92412, 0xc72412, 0xc62311, 0xc42211, 0xc22110, 0xc12010, 0xbf1f0f, 
0xbd1f0f, 0xbc1e0f, 0xba1d0e, 0xb81c0e, 0xb71b0d, 0xb51b0d, 0xb41a0d, 0xb2190c, 
0xb0180c, 0xaf170b, 0xad160b, 0xab160b, 0xaa150a, 0xa8140a, 0xa61309, 0xa51209, 
0xa31209, 0xa11108, 0xa01008, 0x9e0f07, 0x9d0e07, 0x9b0d06, 0x990d06, 0x980c06, 
0x960b05, 0x940a05, 0x930904, 0x910904, 0x8f0804, 0x8e0703, 0x8c0603, 0x8a0502, 
0x890402, 0x870402, 0x860301, 0x840201, 0x820100, 0x810000, 0x000000, 0x050100, 
0x0b0201, 0x100402, 0x160502, 0x1b0603, 0x210804, 0x260904, 0x2c0b05, 0x320c06, 
0x370d06, 0x3d0f07, 0x421008, 0x481209, 0x4d1309, 0x53140a, 0x59160b, 0x5e170b, 
0x64190c, 0x691a0d, 0x6f1b0d, 0x741d0e, 0x7a1e0f, 0x802010, 0x852110, 0x8b2211, 
0x902412, 0x962512, 0x9b2613, 0xa12814, 0xa62914, 0xac2b15, 0xb22c16, 0xb72d16, 
0xbd2f17, 0xc23018, 0xc83219, 0xcd3319, 0xd3341a, 0xd9361b, 0xde371b, 0xe4391c, 
0xe93a1d, 0xef3b1d, 0xf43d1e, 0xfa3e1f, 0x00c8c8, 0x00c4c4, 0x00bfbf, 0x00baba, 
0x00b5b5, 0x00b1b1, 0x00adad, 0x00a8a8, 0x00a3a3, 0x009f9f, 0x009a9a, 0x009595, 
0x009191, 0x008d8d, 0x008888, 0x008383, 0x007f7f, 0x007b7b, 0x007676, 0x007171, 
0x006d6d, 0x006868, 0x006363, 0x005f5f, 0x005a5a, 0x005656, 0x005151, 0x004c4c, 
0x004848, 0x004444, 0x003f3f, 0x003a3a, 0x003636, 0x003131, 0x002d2d, 0x002828, 
0x002424, 0x001f1f, 0x001a1a, 0x001616, 0x001212, 0x000d0d, 0x000808, 0x000303, 
0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 
0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 
0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8, 0x00c8c8
    };
    // ColorMap 2 (key 4 = max(r,g,b), add blend, map0).
    private static final int[] CMAP2 = {
0xffff80, 0xfdfd7e, 0xfafa7d, 0xf7f77b, 0xf5f57a, 0xf2f279, 0xefef77, 0xeded76, 
0xeaea75, 0xe7e773, 0xe5e572, 0xe2e271, 0xdfdf6f, 0xdddd6e, 0xdada6d, 0xd7d76b, 
0xd5d56a, 0xd2d269, 0xcfcf67, 0xcdcd66, 0xcaca65, 0xc7c763, 0xc5c562, 0xc2c261, 
0xbfbf5f, 0xbdbd5e, 0xbaba5d, 0xb7b75b, 0xb5b55a, 0xb2b259, 0xafaf57, 0xadad56, 
0xaaaa55, 0xa7a753, 0xa5a552, 0xa2a251, 0x9f9f4f, 0x9d9d4e, 0x9a9a4d, 0x97974b, 
0x95954a, 0x929249, 0x8f8f47, 0x8d8d46, 0x8a8a45, 0x878743, 0x858542, 0x828241, 
0x7f7f3f, 0x7d7d3e, 0x7a7a3d, 0x77773b, 0x75753a, 0x727239, 0x6f6f37, 0x6d6d36, 
0x6a6a35, 0x676733, 0x656532, 0x626231, 0x5f5f2f, 0x5d5d2e, 0x5a5a2d, 0x57572b, 
0x55552a, 0x525229, 0x4f4f27, 0x4d4d26, 0x4a4a25, 0x474723, 0x454522, 0x424221, 
0x3f3f1f, 0x3d3d1e, 0x3a3a1d, 0x37371b, 0x35351a, 0x323219, 0x2f2f17, 0x2d2d16, 
0x2a2a15, 0x272713, 0x252512, 0x222211, 0x1f1f0f, 0x1d1d0e, 0x1a1a0d, 0x17170b, 
0x15150a, 0x121209, 0x0f0f07, 0x0d0d06, 0x0a0a05, 0x070703, 0x050502, 0x020201, 
0xffffff, 0xfffffd, 0xfffffb, 0xfffff9, 0xfffff7, 0xfffff6, 0xfffff4, 0xfffff2, 
0xfffff0, 0xffffee, 0xffffec, 0xffffea, 0xffffe8, 0xffffe7, 0xffffe5, 0xffffe3, 
0xffffe1, 0xffffdf, 0xffffdd, 0xffffdb, 0xffffd9, 0xffffd7, 0xffffd6, 0xffffd4, 
0xffffd2, 0xffffd0, 0xffffce, 0xffffcc, 0xffffca, 0xffffc8, 0xffffc7, 0xffffc5, 
0xffffc3, 0xffffc1, 0xffffbf, 0xffffbd, 0xffffbb, 0xffffb9, 0xffffb7, 0xffffb6, 
0xffffb4, 0xffffb2, 0xffffb0, 0xffffae, 0xffffac, 0xffffaa, 0xffffa8, 0xffffa7, 
0xffffa5, 0xffffa3, 0xffffa1, 0xffff9f, 0xffff9d, 0xffff9b, 0xffff99, 0xffff97, 
0xffff96, 0xffff94, 0xffff92, 0xffff90, 0xffff8e, 0xffff8c, 0xffff8a, 0xffff88, 
0xffff87, 0xffff85, 0xffff83, 0xffff81, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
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
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff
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
            + "uniform float uAlpha;\n"
            + "void main(){ gl_FragColor=vec4(vColor,uAlpha); }\n";

    // Fadeout 3 (colour 0): subtract 3 per channel, clamp to zero.
    static final String FADEOUT3_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(c-3.0,vec3(0.0))/255.0,1.0);\n"
            + "}\n";

    // DM F1.3: CPU maps hold clamped subpixel coords (24-bit x/y); the
    // shader does a clamped bilinear sample of L and replaces the frame.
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

    // ColorMap 1: key = min((r+g+b)/2, 255), add blend with baked map.
    static final String CMAP1_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float k=min(floor((p.r+p.g+p.b)*0.5),255.0);\n"
            + " vec3 m=floor(texture2D(uMap,vec2((k+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(p+m,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    // ColorMap 2: key = max(r,g,b), add blend with baked map.
    static final String CMAP2_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float k=max(p.r,max(p.g,p.b));\n"
            + " vec3 m=floor(texture2D(uMap,vec2((k+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(p+m,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    // List2 blendIn 3: P = max(P, parent).
    static final String P_MAX_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uP;\n"
            + "uniform sampler2D uParent;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uP,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uParent,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(a,b)/255.0,1.0);\n"
            + "}\n";

    // Fadeout 30 toward raw colour 255 (RGB 0,0,255): round(c+(t-c)*30/256).
    static final String P_FADE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 target=vec3(0.0,0.0,255.0);\n"
            + " vec3 v=c+(target-c)*(30.0/256.0);\n"
            + " gl_FragColor=vec4(clamp(floor(v+0.5),0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // Channel Shift GBR: newR=G, newG=B, newB=R.
    static final String P_SHIFT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(c.gbr/255.0,1.0);\n"
            + "}\n";

    // List2 blendOut 5: root = max(0, parent - list).
    static final String SUB_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uList;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uList,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(a-b,vec3(0.0))/255.0,1.0);\n"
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

    // Persistent list1 ping-pong.
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    // Persistent list2 buffer ping-pong.
    private final int[] pTex = new int[2];
    private final int[] pFbo = new int[2];
    private int pCur;
    private final int[] convTex = new int[1];
    private final int[] convFbo = new int[1];
    private final int[] rTex = new int[2];
    private final int[] rFbo = new int[2];
    private final int[] outTex = new int[1];
    private final int[] outFbo = new int[1];
    private final int[] mapXTex = new int[1];
    private final int[] mapYTex = new int[1];
    private final int[] dmGridTex = new int[3];
    private final float[] gridA = new float[DM_G * DM_G];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final int[] cmapTex1 = new int[1];
    private final int[] cmapTex2 = new int[1];
    private final ByteBuffer mapXBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapYBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster(true);
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope scopeLines = new Scope(globals, "F1.2");
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final float[] gridX = new float[DM_G * DM_G];
    private final float[] gridY = new float[DM_G * DM_G];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private int lineProgram, fadeoutProgram, dmProgram;
    private int cmap1Program, cmap2Program, pMaxProgram, pFadeProgram;
    private int pShiftProgram, subProgram, convProgram;
    private int linePosition, lineColor, lineResolution, lineAlpha;
    private int texPosition, texUv;
    private int fadeSource;
    private int dmSrc, dmMapX, dmMapY, dmSize;
    private int cmap1Source, cmap1Map, cmap2Source, cmap2Map;
    private int pMaxP, pMaxParent;
    private int pFadeSource;
    private int pShiftSource;
    private int subRoot, subList;
    private int convSource, convSize, convKernel, convScale, convBias;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    OdourViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F1.3|0");
        dmFrame = GeneratedEel.program(PRESET + "|F1.3|1");
        dmBeat = GeneratedEel.program(PRESET + "|F1.3|2");
        java.util.Arrays.fill(gridA, 0.5f);
    }

    void init(int line, int fadeout, int dm, int cmap1, int cmap2,
              int pMax, int pFade, int pShift, int sub, int conv) {
        lineProgram = line;
        fadeoutProgram = fadeout;
        dmProgram = dm;
        cmap1Program = cmap1;
        cmap2Program = cmap2;
        pMaxProgram = pMax;
        pFadeProgram = pFade;
        pShiftProgram = pShift;
        subProgram = sub;
        convProgram = conv;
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
        dmSrc = GLES20.glGetUniformLocation(dm, "uSrc");
        dmMapX = GLES20.glGetUniformLocation(dm, "uMapX");
        dmMapY = GLES20.glGetUniformLocation(dm, "uMapY");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        cmap1Source = GLES20.glGetUniformLocation(cmap1, "uTex");
        cmap1Map = GLES20.glGetUniformLocation(cmap1, "uMap");
        cmap2Source = GLES20.glGetUniformLocation(cmap2, "uTex");
        cmap2Map = GLES20.glGetUniformLocation(cmap2, "uMap");
        pMaxP = GLES20.glGetUniformLocation(pMax, "uP");
        pMaxParent = GLES20.glGetUniformLocation(pMax, "uParent");
        pFadeSource = GLES20.glGetUniformLocation(pFade, "uTex");
        pShiftSource = GLES20.glGetUniformLocation(pShift, "uTex");
        subRoot = GLES20.glGetUniformLocation(sub, "uRoot");
        subList = GLES20.glGetUniformLocation(sub, "uList");
        convSource = ConvGl.sourceLocation(conv);
        convSize = ConvGl.sizeLocation(conv);
        convKernel = ConvGl.kernelLocation(conv);
        convScale = ConvGl.scaleLocation(conv);
        convBias = ConvGl.biasLocation(conv);
    }

    boolean isReady() {
        if (lineProgram == 0 || fadeoutProgram == 0 || dmProgram == 0
                || cmap1Program == 0 || cmap2Program == 0 || pMaxProgram == 0
                || pFadeProgram == 0 || pShiftProgram == 0 || subProgram == 0
                || convProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmBeat == null) {
            return false;
        }
        return scopeLines.point != null && scopeLines.frame != null
                && scopeLines.beat != null && scopeLines.init != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs, float[] bands) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        AvsCpu.computeSpec(bands, spec576);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        setCommon(scopeLines.ctx, beat);
        scopeLines.ctx.wave = wave576;
        scopeLines.ctx.spec = spec576;
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;
        dmCtx.spec = spec576;

        // ---- root[1] persistent list: L -> root ----
        // Fadeout 3.
        int next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fadeoutProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(fadeSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        // SuperScope F1.2: 68 points, replace 3px lines into L in place.
        lineRaster.clear();
        runLines(scopeLines, beat);
        drawLinesReplace(lFbo[lCur]);

        // DM F1.3: warped copy of L (replace) — grid on CPU, warp on GPU.
        computeDmMap(beat);
        next = 1 - lCur;
        agl.dm(quad, lFbo[next], lTex[lCur], dmGridTex[0], dmGridTex[1],
                dmGridTex[2], DM_G, DM_G, true, false, false);
        lCur = next;

        // ---- root[2] 7x7 Convolution (bias 0, scale 16) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, convFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(convProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(convSource, 0);
        GLES20.glUniform2f(convSize, SRC_W, SRC_H);
        ConvGl.setKernel(convKernel, CONV_KERNEL);
        GLES20.glUniform1f(convScale, CONV_SCALE);
        GLES20.glUniform1f(convBias, CONV_BIAS256);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);

        // ---- root[3] ColorMap 1 (key 3, add, map0) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmap1Program);
        bindTexture(GLES20.GL_TEXTURE0, convTex[0]);
        GLES20.glUniform1i(cmap1Source, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapTex1[0]);
        GLES20.glUniform1i(cmap1Map, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

        // ---- root[4] list2: blendIn 3 (max), Fadeout 30/256 to blue,
        // ChannelShift GBR; blendOut 5 (subtract from parent) ----
        int nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(pMaxProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(pMaxP, 0);
        bindTexture(GLES20.GL_TEXTURE1, rTex[0]);
        GLES20.glUniform1i(pMaxParent, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        pCur = nextP;

        nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(pFadeProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(pFadeSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        pCur = nextP;

        nextP = 1 - pCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, pFbo[nextP]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(pShiftProgram);
        bindTexture(GLES20.GL_TEXTURE0, pTex[pCur]);
        GLES20.glUniform1i(pShiftSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        pCur = nextP;

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, rFbo[1]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(subProgram);
        bindTexture(GLES20.GL_TEXTURE0, rTex[0]);
        GLES20.glUniform1i(subRoot, 0);
        bindTexture(GLES20.GL_TEXTURE1, pTex[pCur]);
        GLES20.glUniform1i(subList, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

        // ---- root[5] ColorMap 2 (key 4, add, map0) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, outFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmap2Program);
        bindTexture(GLES20.GL_TEXTURE0, rTex[1]);
        GLES20.glUniform1i(cmap2Source, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapTex2[0]);
        GLES20.glUniform1i(cmap2Map, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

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

    // ---- SuperScope F1.2 (lines, replace 3px) ----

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

    private void drawLinesReplace(int targetFbo) {
        agl.drawLines(quadVbo, targetFbo, lineRaster, 0);
    }

    // ---- Dynamic Movement F1.3 ----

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
                float sx = (dmCtx.get("x") + 1f) * SRC_W * 0.5f;
                float sy = (dmCtx.get("y") + 1f) * SRC_H * 0.5f;
                // wrap=0: clamp grid coordinates.
                gridX[k] = Math.max(0f, Math.min(SRC_W - 1, sx));
                gridY[k] = Math.max(0f, Math.min(SRC_H - 1, sy));
                k++;
            }
        }
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], DM_G, DM_G,
                gridX, gridY, gridA);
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
        GLES20.glGenTextures(2, pTex, 0);
        GLES20.glGenFramebuffers(2, pFbo, 0);
        GLES20.glGenTextures(1, convTex, 0);
        GLES20.glGenFramebuffers(1, convFbo, 0);
        GLES20.glGenTextures(2, rTex, 0);
        GLES20.glGenFramebuffers(2, rFbo, 0);
        GLES20.glGenTextures(1, outTex, 0);
        GLES20.glGenFramebuffers(1, outFbo, 0);
        GLES20.glGenTextures(1, mapXTex, 0);
        GLES20.glGenTextures(1, mapYTex, 0);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        GLES20.glGenTextures(1, cmapTex1, 0);
        GLES20.glGenTextures(1, cmapTex2, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(lFbo[i], lTex[i])
                    || !makeTarget(pFbo[i], pTex[i])
                    || !makeTarget(rFbo[i], rTex[i])) {
                return false;
            }
        }
        if (!makeTarget(convFbo[0], convTex[0])
                || !makeTarget(outFbo[0], outTex[0])) {
            return false;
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
                    mapXBytes);
        }
        uploadLut(cmapTex1[0], CMAP1);
        uploadLut(cmapTex2[0], CMAP2);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        lCur = 0;
        pCur = 0;
        targetsReady = true;
        return true;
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
