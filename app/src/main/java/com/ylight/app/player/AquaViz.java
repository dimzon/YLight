package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/**
 * GL port of "Tuggummi - Aqua-fumes" (bundle 50).
 *
 * <p>Root clears nothing but root[1] (persistent list, blendOut=1 replace)
 * replaces the frame every time. Its persistent buffer L is warped each
 * frame by Dynamic Movement F1.0 (21x21 polar, subpixel, replace; EEL
 * ripples driven by rand-free frame/beat code), loses 4 per channel
 * (Fadeout 4), then a SuperScope F1.3 (n=sqrt(w)*5 -> 89 points, lines
 * avg/4px, white) draws over it. Root then runs 7x7 Convolution (bias 0,
 * scale 16), ColorMap (key=R, replace blend, baked map 0) and Bump
 * (enabled, depth 58, light position from EEL F4, no blend): border stays
 * black, interior gets directional shading from the colour-depth
 * gradient, clamped to 254.</p>
 */
final class AquaViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/Tuggummi - Aqua-fumes.avs";

    // LineMode 0x00040003 -> blend kind 3 (avg), linesize 4.
    private static final int LINE_WIDTH = 4;

    // DM F1.0: subpixel=1, polar, xres=20 (21), yres=20 (21), blend=0,
    // wrap=0, buffern=0, nomove=0.
    private static final int DM_G = 21;

    // Convolution: 7x7, bias 0, scale 16.
    private static final float[] CONV_KERNEL = {
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 1, 2, 1, 0, 0,
            0, 0, 2, 4, 2, 0, 0,
            0, 0, 1, 2, 1, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
    };
    private static final float CONV_BIAS256 = 0f;
    private static final float CONV_SCALE = 16f;

    // Bump: enabled=1, onbeat=0, depth=58, depth2=100, blend=0, avg=0,
    // showlight=0, invert=0, oldstyle=0, buffern=0.
    private static final int BUMP_DEPTH = 58;

    // ColorMap: key=R (0), replace blend, static baked map 0.
    private static final int[] CMAP = {
0x000000, 0x120900, 0x241200, 0x361b00, 0x492400, 0x5b2d00, 0x6d3600, 0x804000, 
0x924900, 0xa45200, 0xb65b00, 0xc96400, 0xdb6d00, 0xed7600, 0x8080ff, 0x7f7ffe, 
0x7e7efc, 0x7d7dfa, 0x7c7cf8, 0x7b7bf6, 0x7a7af4, 0x7979f2, 0x7878f0, 0x7777ee, 
0x7676ec, 0x7575ea, 0x7474e9, 0x7373e7, 0x7272e5, 0x7171e3, 0x7070e1, 0x6f6fdf, 
0x6e6edd, 0x6d6ddb, 0x6c6cd9, 0x6b6bd7, 0x6a6ad5, 0x6a6ad4, 0x6969d2, 0x6868d0, 
0x6767ce, 0x6666cc, 0x6565ca, 0x6464c8, 0x6363c6, 0x6262c4, 0x6161c2, 0x6060c0, 
0x5f5fbf, 0x5e5ebd, 0x5d5dbb, 0x5c5cb9, 0x5b5bb7, 0x5a5ab5, 0x5959b3, 0x5858b1, 
0x5757af, 0x5656ad, 0x5555ab, 0x5555aa, 0x5454a8, 0x5353a6, 0x5252a4, 0x5151a2, 
0x5050a0, 0x4f4f9e, 0x4e4e9c, 0x4d4d9a, 0x4c4c98, 0x4b4b96, 0x4a4a95, 0x494993, 
0x484891, 0x47478f, 0x46468d, 0x45458b, 0x444489, 0x434387, 0x424285, 0x414183, 
0x404081, 0x3f3f7f, 0x3f3f7e, 0x3e3e7c, 0x3d3d7a, 0x3c3c78, 0x3b3b76, 0x3a3a74, 
0x393972, 0x383870, 0x37376e, 0x36366c, 0x35356a, 0x343469, 0x333367, 0x323265, 
0x313163, 0x303061, 0x2f2f5f, 0x2e2e5d, 0x2d2d5b, 0x2c2c59, 0x2b2b57, 0x2a2a55, 
0x2a2a54, 0x292952, 0x282850, 0x27274e, 0x26264c, 0x25254a, 0x242448, 0x232346, 
0x222244, 0x212142, 0x202040, 0x1f1f3f, 0x1e1e3d, 0x1d1d3b, 0x1c1c39, 0x1b1b37, 
0x1a1a35, 0x191933, 0x181831, 0x17172f, 0x16162d, 0x15152b, 0x15152a, 0x141428, 
0x131326, 0x121224, 0x111122, 0x101020, 0x0f0f1e, 0x0e0e1c, 0x0d0d1a, 0x0c0c18, 
0x0b0b16, 0x0a0a15, 0x090913, 0x080811, 0x07070f, 0x06060d, 0x05050b, 0x040409, 
0x030307, 0x020205, 0x010103, 0x000001, 0xffffff, 0xfdfdff, 0xfcfcff, 0xfafaff, 
0xf8f8ff, 0xf7f7ff, 0xf5f5ff, 0xf3f3ff, 0xf2f2ff, 0xf0f0ff, 0xeeeeff, 0xededff, 
0xebebff, 0xe9e9ff, 0xe8e8ff, 0xe6e6ff, 0xe4e4ff, 0xe3e3ff, 0xe1e1ff, 0xdfdfff, 
0xdedeff, 0xdcdcff, 0xdadaff, 0xd9d9ff, 0xd7d7ff, 0xd5d5ff, 0xd4d4ff, 0xd2d2ff, 
0xd0d0ff, 0xcfcfff, 0xcdcdff, 0xcbcbff, 0xcacaff, 0xc8c8ff, 0xc6c6ff, 0xc5c5ff, 
0xc3c3ff, 0xc1c1ff, 0xc0c0ff, 0xbebeff, 0xbdbdff, 0xbbbbff, 0xb9b9ff, 0xb8b8ff, 
0xb6b6ff, 0xb4b4ff, 0xb3b3ff, 0xb1b1ff, 0xafafff, 0xaeaeff, 0xacacff, 0xaaaaff, 
0xa9a9ff, 0xa7a7ff, 0xa5a5ff, 0xa4a4ff, 0xa2a2ff, 0xa0a0ff, 0x9f9fff, 0x9d9dff, 
0x9b9bff, 0x9a9aff, 0x9898ff, 0x9696ff, 0x9595ff, 0x9393ff, 0x9191ff, 0x9090ff, 
0x8e8eff, 0x8c8cff, 0x8b8bff, 0x8989ff, 0x8787ff, 0x8686ff, 0x8484ff, 0x8282ff, 
0x8181ff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 
0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff, 0xffffff
    };

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    // Exact average blend with constant line colour 251: applying
    // floor((c+251)/2) once per covering segment (k times) is equivalent to
    // the sequential blendAvg of the reference. For any 0..255 value the
    // iteration reaches a fixed point (250/251) within 8 steps, so k is
    // capped at 8.
    static final String LINE_AVG_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst;\n"
            + "uniform sampler2D uCov;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float k=floor(texture2D(uCov,vUv).r*255.0+0.5);\n"
            + " for(int i=0;i<8;i++){\n"
            + "  if(float(i)<k){ c=floor((c+vec3(251.0))*0.5); }\n"
            + " }\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // Fadeout 4 (colour 0): subtract 4 per channel, clamp to zero.
    static final String FADEOUT4_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(c-4.0,vec3(0.0))/255.0,1.0);\n"
            + "}\n";

    // DM F1.0: CPU maps hold clamped subpixel coords (24-bit x/y); the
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

    // ColorMap key=R, replace blend with baked map 0.
    static final String CMAP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float k=p.r;\n"
            + " vec3 m=floor(texture2D(uMap,vec2((k+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(m/255.0,1.0);\n"
            + "}\n";

    // Bump: 1px black border, then directional shading from depth
    // (max channel) gradients of the 4 neighbours, light at uCenter; adds
    // shade to all channels and clamps to 254.
    static final String BUMP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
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
            + " vec3 base=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 m1=floor(texture2D(uTex,vec2((px-0.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 p1=floor(texture2D(uTex,vec2((px+1.5)/uSize.x,1.0-(py+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 mw=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(py-0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 pw=floor(texture2D(uTex,vec2((px+0.5)/uSize.x,1.0-(py+1.5)/uSize.y)).rgb*255.0+0.5);\n"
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

    // Persistent list1 buffer (ping-pong across frames).
    private final int[] lTex = new int[2];
    private final int[] lFbo = new int[2];
    private int lCur;
    private final int[] convTex = new int[1];
    private final int[] convFbo = new int[1];
    private final int[] cmTex = new int[1];
    private final int[] cmFbo = new int[1];
    private final int[] outTex = new int[1];
    private final int[] outFbo = new int[1];
    private final int[] mapXTex = new int[1];
    private final int[] mapYTex = new int[1];
    private final int[] dmGridTex = new int[3];
    private final int[] covFbo = new int[1];
    private final float[] gridA = new float[DM_G * DM_G];
    private AvsGl agl;

    void setAvsGl(AvsGl g) {
        agl = g;
    }
    private final int[] cmapTex = new int[1];
    private final int[] covTex = new int[1];
    private final ByteBuffer mapXBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer mapYBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer covBytes = ByteBuffer
            .allocateDirect(SRC_W * SRC_H * 4).order(ByteOrder.nativeOrder());
    private final byte[] covCount = new byte[SRC_W * SRC_H];
    private final LineRaster lineRaster = new LineRaster();
    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Scope scopeLines = new Scope(globals, "F1.3");
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final Eel.Context bumpCtx = new Eel.Context();
    private Eel.Program bumpFrame, bumpBeat;
    private boolean bumpInited;
    private int bumpDepth = BUMP_DEPTH;
    private float[] gridX = new float[DM_G * DM_G];
    private float[] gridY = new float[DM_G * DM_G];
    private final int[] colI0 = new int[SRC_W];
    private final float[] colFx = new float[SRC_W];
    private final float[] colOneFx = new float[SRC_W];

    private int lineAvgProgram, fadeoutProgram, dmProgram, cmapProgram;
    private int bumpProgram, convProgram;
    private int texPosition, texUv;
    private int lineAvgDst, lineAvgCov;
    private int fadeSource;
    private int dmSrc, dmMapX, dmMapY, dmSize;
    private int cmapSource, cmapMap;
    private int bumpSource, bumpSize, bumpCenter, bumpDepthScaled;
    private int convSource, convSize, convKernel, convScale, convBias;

    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    AquaViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F1.0|0");
        dmFrame = GeneratedEel.program(PRESET + "|F1.0|1");
        dmBeat = GeneratedEel.program(PRESET + "|F1.0|2");
        bumpCtx.globals = globals;
        bumpFrame = GeneratedEel.program(PRESET + "|F4|0");
        bumpBeat = GeneratedEel.program(PRESET + "|F4|1");
        java.util.Arrays.fill(gridA, 0.5f);
    }

    void init(int lineAvg, int fadeout, int dm, int cmap, int bump, int conv) {
        lineAvgProgram = lineAvg;
        fadeoutProgram = fadeout;
        dmProgram = dm;
        cmapProgram = cmap;
        bumpProgram = bump;
        convProgram = conv;
        if (!isReady()) {
            return;
        }
        texPosition = GLES20.glGetAttribLocation(fadeout, "aPos");
        texUv = GLES20.glGetAttribLocation(fadeout, "aUv");
        lineAvgDst = GLES20.glGetUniformLocation(lineAvg, "uDst");
        lineAvgCov = GLES20.glGetUniformLocation(lineAvg, "uCov");
        fadeSource = GLES20.glGetUniformLocation(fadeout, "uTex");
        dmSrc = GLES20.glGetUniformLocation(dm, "uSrc");
        dmMapX = GLES20.glGetUniformLocation(dm, "uMapX");
        dmMapY = GLES20.glGetUniformLocation(dm, "uMapY");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        cmapSource = GLES20.glGetUniformLocation(cmap, "uTex");
        cmapMap = GLES20.glGetUniformLocation(cmap, "uMap");
        bumpSource = GLES20.glGetUniformLocation(bump, "uTex");
        bumpSize = GLES20.glGetUniformLocation(bump, "uSize");
        bumpCenter = GLES20.glGetUniformLocation(bump, "uCenter");
        bumpDepthScaled = GLES20.glGetUniformLocation(bump, "uDepthScaled");
        convSource = ConvGl.sourceLocation(conv);
        convSize = ConvGl.sizeLocation(conv);
        convKernel = ConvGl.kernelLocation(conv);
        convScale = ConvGl.scaleLocation(conv);
        convBias = ConvGl.biasLocation(conv);
    }

    boolean isReady() {
        if (lineAvgProgram == 0 || fadeoutProgram == 0 || dmProgram == 0
                || cmapProgram == 0 || bumpProgram == 0 || convProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmBeat == null
                || bumpFrame == null || bumpBeat == null) {
            return false;
        }
        return scopeLines.point != null && scopeLines.frame != null;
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
        setCommon(bumpCtx, beat);
        bumpCtx.wave = wave576;
        bumpCtx.spec = spec576;

        // ---- root[1] persistent list: DM -> Fadeout -> SS lines ----
        // DM F1.0 (polar, subpixel, replace): grid on CPU, warp on GPU.
        computeDmMap(beat);
        int next = 1 - lCur;
        agl.dm(quad, lFbo[next], lTex[lCur], dmGridTex[0], dmGridTex[1],
                dmGridTex[2], DM_G, DM_G, true, false, false);
        lCur = next;

        // Fadeout 4.
        next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(fadeoutProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(fadeSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        lCur = next;

        // SuperScope F1.3: 89 points, avg 4px lines applied to L exactly.
        lineRaster.clear();
        runLines(scopeLines, beat);
        // GPU coverage: draw line quads additively into R channel (1 per hit).
        agl.clear(covFbo[0], 0x000000);
        agl.drawLinesSolid(covFbo[0], lineRaster, 0x010000, 1);
        next = 1 - lCur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, lFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(lineAvgProgram);
        bindTexture(GLES20.GL_TEXTURE0, lTex[lCur]);
        GLES20.glUniform1i(lineAvgDst, 0);
        bindTexture(GLES20.GL_TEXTURE1, covTex[0]);
        GLES20.glUniform1i(lineAvgCov, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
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

        // ---- root[3] ColorMap (key R, replace, map0) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, cmFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmapProgram);
        bindTexture(GLES20.GL_TEXTURE0, convTex[0]);
        GLES20.glUniform1i(cmapSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapTex[0]);
        GLES20.glUniform1i(cmapMap, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);

        // ---- root[4] Bump ----
        updateBump(beat);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, outFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(bumpProgram);
        bindTexture(GLES20.GL_TEXTURE0, cmTex[0]);
        GLES20.glUniform1i(bumpSource, 0);
        GLES20.glUniform2f(bumpSize, SRC_W, SRC_H);
        GLES20.glUniform2f(bumpCenter, bumpCx, bumpCy);
        GLES20.glUniform1f(bumpDepthScaled, bumpDepthScaledValue);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);

        frameIndex++;
        return outTex[0];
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

    // ---- SuperScope F1.3 (lines, avg 4px) ----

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

    // Each LineRaster quad is an axis-aligned block; the blocks of one
    // segment are disjoint, so the number of quads covering a pixel equals
    // the number of line segments (applications of blendAvg) for it.
    private void buildCoverage() {
        Arrays.fill(covCount, (byte) 0);
        float[] d = lineRaster.data;
        int n = lineRaster.floats;
        for (int v = 0; v + 30 <= n; v += 30) {
            int x0 = (int) d[v];
            int y0 = (int) d[v + 1];
            int x1 = (int) d[v + 5];
            int y1 = (int) d[v + 10 + 1];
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
                    int c = covCount[idx] & 0xFF;
                    if (c < 8) {
                        covCount[idx] = (byte) (c + 1);
                    }
                }
            }
        }
        for (int y = 0; y < SRC_H; y++) {
            int srcRow = y * SRC_W;
            int dstRow = ((SRC_H - 1 - y) * SRC_W) * 4;
            for (int x = 0; x < SRC_W; x++) {
                int off = dstRow + x * 4;
                covBytes.put(off, covCount[srcRow + x]);
                covBytes.put(off + 1, (byte) 0);
                covBytes.put(off + 2, (byte) 0);
                covBytes.put(off + 3, (byte) 255);
            }
        }
        uploadTexture(covTex[0], covBytes);
    }

    // ---- Dynamic Movement F1.0 (polar) ----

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
                // rectcoords=0 (polar)
                float d = dmCtx.get("d") * maxD;
                float r = dmCtx.get("r") - (float) Math.PI * 0.5f;
                float sx = SRC_W / 2f + (float) Math.cos(r) * d;
                float sy = SRC_H / 2f + (float) Math.sin(r) * d;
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

    // ---- Bump ----

    private void updateBump(boolean beat) {
        if (!bumpInited) {
            bumpCtx.set("bi", 1f);
            bumpDepth = BUMP_DEPTH;
            // codeProgs[2] is empty in the preset (no init state).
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
        int depthNow = (int) (bumpDepth * bi);
        bumpDepthScaledValue = (depthNow << 8) / 100;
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
        GLES20.glGenTextures(1, convTex, 0);
        GLES20.glGenFramebuffers(1, convFbo, 0);
        GLES20.glGenTextures(1, cmTex, 0);
        GLES20.glGenFramebuffers(1, cmFbo, 0);
        GLES20.glGenTextures(1, outTex, 0);
        GLES20.glGenFramebuffers(1, outFbo, 0);
        GLES20.glGenTextures(1, mapXTex, 0);
        GLES20.glGenTextures(1, mapYTex, 0);
        GLES20.glGenTextures(1, cmapTex, 0);
        GLES20.glGenTextures(1, covTex, 0);
        GLES20.glGenFramebuffers(1, covFbo, 0);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(lFbo[i], lTex[i])) {
                return false;
            }
        }
        if (!makeTarget(convFbo[0], convTex[0])
                || !makeTarget(cmFbo[0], cmTex[0])
                || !makeTarget(outFbo[0], outTex[0])
                || !makeTarget(covFbo[0], covTex[0])) {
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
        uploadLut(cmapTex[0], CMAP);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        lCur = 0;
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
