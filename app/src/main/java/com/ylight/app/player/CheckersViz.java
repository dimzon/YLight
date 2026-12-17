package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "fck - checkers with metaballs (skupers remix)" (bundle 68).
 *
 * <p>Root clears every frame. A persistent list (behind a beat-only nested
 * list with a checkerboard Clear + Trans d/=25) supplies the background
 * pattern (replaced into the root each frame). Then: LineMode avg/15px with
 * SuperScope F4 (800 points, computed colours); Dynamic Movement with the
 * EEL metaballs warp (49x33 grid, polar subpixel, alpha blend); LineMode
 * replace/3px with SuperScopes F7 (500 points) and F8 (800 points); Blitter
 * FB zoom (scale 31, beat 2, avg blend); finally a list (replace in, add
 * out) with Trans d*=5, 4-tap Blur, Trans d*=0.2 and OneTone RGB(128,64,0).</p>
 */
final class CheckersViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs";

    // Dynamic Movement F5: subpixel=1, polar, xres=48 (49), yres=32 (33),
    // blend=1, wrap=0, buffern=0, nomove=0.
    private static final int DM_GX = 49;
    private static final int DM_GY = 33;
    private static final int DM_COUNT = DM_GX * DM_GY;
    private static final float DM_MAX_D = (float) (Math.sqrt((double) SRC_W * SRC_W
            + (double) SRC_H * SRC_H) * 0.5);
    private static final float[] DM_IN_X = new float[DM_COUNT];
    private static final float[] DM_IN_Y = new float[DM_COUNT];
    private static final float[] DM_IN_D = new float[DM_COUNT];
    private static final float[] DM_IN_R = new float[DM_COUNT];
    static {
        int k = 0;
        for (int j = 0; j < DM_GY; j++) {
            for (int i = 0; i < DM_GX; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_GX - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_GY - 1);
                DM_IN_X[k] = xd * 2f / SRC_W;
                DM_IN_Y[k] = yd * 2f / SRC_H;
                DM_IN_D[k] = (float) Math.sqrt(xd * xd + yd * yd) / DM_MAX_D;
                DM_IN_R[k] = (float) Math.atan2(yd, xd)
                        + (float) Math.PI * 0.5f;
                k++;
            }
        }
    }

    // LineMode preset values masked with 0x7FFFFFFF:
    //   -2146442493 -> 0x000FE303: blend kind 3 (avg), linesize 15.
    //   -2147287040 -> 0x00030000: blend kind 0 (replace), linesize 3.
    private static final int LINE_MODE_AVG15 = 0x000FE303;
    private static final int LINE_MODE_REPLACE3 = 0x00030000;

    // Blitter FB (root[9]): scale=31, scale2=2, blend=1, beatch=1, subpixel=1.
    private static final int BLITTER_SCALE = 31;
    private static final int BLITTER_SCALE2 = 2;
    private static final int BLITTER_BEATCH = 1;

    // Single white SuperScope colour through cycleColor: (255*63)/64 = 251.
    private static final float SCOPE_WHITE = 251f / 255f;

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

    static final String COPY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // Dynamic Movement (metaballs): grid 49x33 from CPU EEL point code,
    // bilinear interpolation, clamped subpixel sample, AVS blendAdj alpha
    // blend of the current frame with itself (buffern=0, blend=1).
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uXY;\n"
            + "uniform sampler2D uA;\n"
            + "uniform vec2 uSize;\n"
            + "uniform vec2 uGrid;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float gxf=px*(uGrid.x-1.0)/(uSize.x-1.0);\n"
            + " float gyf=py*(uGrid.y-1.0)/(uSize.y-1.0);\n"
            + " float i0=min(floor(gxf),uGrid.x-2.0);\n"
            + " float j0=min(floor(gyf),uGrid.y-2.0);\n"
            + " float fx=gxf-i0;\n"
            + " float fy=gyf-j0;\n"
            + " float ofx=1.0-fx;\n"
            + " float ofy=1.0-fy;\n"
            + " vec2 uv00=vec2((i0+0.5)/uGrid.x,(j0+0.5)/uGrid.y);\n"
            + " vec2 uv10=vec2((i0+1.5)/uGrid.x,(j0+0.5)/uGrid.y);\n"
            + " vec2 uv01=vec2((i0+0.5)/uGrid.x,(j0+1.5)/uGrid.y);\n"
            + " vec2 uv11=vec2((i0+1.5)/uGrid.x,(j0+1.5)/uGrid.y);\n"
            + " vec4 c00=floor(texture2D(uXY,uv00)*255.0+0.5);\n"
            + " vec4 c10=floor(texture2D(uXY,uv10)*255.0+0.5);\n"
            + " vec4 c01=floor(texture2D(uXY,uv01)*255.0+0.5);\n"
            + " vec4 c11=floor(texture2D(uXY,uv11)*255.0+0.5);\n"
            + " float sx00=(c00.r*256.0+c00.g)/65535.0*(uSize.x-1.0);\n"
            + " float sx10=(c10.r*256.0+c10.g)/65535.0*(uSize.x-1.0);\n"
            + " float sx01=(c01.r*256.0+c01.g)/65535.0*(uSize.x-1.0);\n"
            + " float sx11=(c11.r*256.0+c11.g)/65535.0*(uSize.x-1.0);\n"
            + " float sy00=(c00.b*256.0+c00.a)/65535.0*(uSize.y-1.0);\n"
            + " float sy10=(c10.b*256.0+c10.a)/65535.0*(uSize.y-1.0);\n"
            + " float sy01=(c01.b*256.0+c01.a)/65535.0*(uSize.y-1.0);\n"
            + " float sy11=(c11.b*256.0+c11.a)/65535.0*(uSize.y-1.0);\n"
            + " float a00=floor(texture2D(uA,uv00).r*255.0+0.5);\n"
            + " float a10=floor(texture2D(uA,uv10).r*255.0+0.5);\n"
            + " float a01=floor(texture2D(uA,uv01).r*255.0+0.5);\n"
            + " float a11=floor(texture2D(uA,uv11).r*255.0+0.5);\n"
            + " float sx=sx00*ofx*ofy+sx10*fx*ofy+sx01*ofx*fy+sx11*fx*fy;\n"
            + " float sy=sy00*ofx*ofy+sy10*fx*ofy+sy01*ofx*fy+sy11*fx*fy;\n"
            + " float al=(a00*ofx*ofy+a10*fx*ofy+a01*ofx*fy+a11*fx*fy)/255.0;\n"
            + " float X=clamp(sx,0.0,uSize.x-1.0);\n"
            + " float Y=clamp(sy,0.0,uSize.y-1.0);\n"
            + " float x0=floor(X);\n"
            + " float y0=floor(Y);\n"
            + " float tx=X-x0;\n"
            + " float ty=Y-y0;\n"
            + " float x1=min(x0+1.0,uSize.x-1.0);\n"
            + " float y1=min(y0+1.0,uSize.y-1.0);\n"
            + " vec3 q00=floor(texture2D(uTex,vec2((x0+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q10=floor(texture2D(uTex,vec2((x1+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q01=floor(texture2D(uTex,vec2((x0+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q11=floor(texture2D(uTex,vec2((x1+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=q00*(1.0-tx)*(1.0-ty)+q10*tx*(1.0-ty)+q01*(1.0-tx)*ty+q11*tx*ty;\n"
            + " vec3 src=floor(v+0.5);\n"
            + " vec3 dst=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float a=floor(al*255.0+0.5);\n"
            + " vec3 diff=(src-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // Blitter FB zoom: wrapped subpixel bilinear sampling around the centre,
    // averaged with the original frame (blend=1).
    static final String BLITTER_FRAGMENT = "precision highp float;\n"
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
            + " vec3 sampled=floor(v+0.5);\n"
            + " vec3 d=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(floor((d+sampled)*0.5)/255.0,1.0);\n"
            + "}\n";

    // Trans (custom EEL radial d *= uMul), subpixel, wrap=0, blend=0:
    // 1/32 quantised bilinear sample with clamped edges.
    static final String TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uMul;\n"
            + "uniform float uMaxD;\n"
            + "float jtrunc(float v){ return v < 0.0 ? -floor(-v) : floor(v); }\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float xd=px-uSize.x*0.5;\n"
            + " float yd=py-uSize.y*0.5;\n"
            + " float d=sqrt(xd*xd+yd*yd)/uMaxD;\n"
            + " d=d*uMul;\n"
            + " float dd=d*uMaxD;\n"
            + " float r=(xd==0.0 && yd==0.0) ? 0.0 : atan(yd,xd);\n"
            + " float tmp1=uSize.y*0.5+sin(r)*dd;\n"
            + " float tmp2=uSize.x*0.5+cos(r)*dd;\n"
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

    // OneTone colour 0x804000 (AVS BBGGRR): RGB(128,64,0), replace.
    static final String ONETONE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float d=max(c.r,max(c.g,c.b));\n"
            + " float r=floor(128.0*d/255.0);\n"
            + " float g=floor(64.0*d/255.0);\n"
            + " gl_FragColor=vec4(r/255.0,g/255.0,0.0,1.0);\n"
            + "}\n";

    // List blendOut 4 (add): root = min(255, root + list).
    static final String ADD_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot;\n"
            + "uniform sampler2D uList;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uList,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(min(a+b,vec3(255.0))/255.0,1.0);\n"
            + "}\n";

    private static final class Scope {
        final Eel.Context ctx;
        final Eel.Program point;
        final Eel.Program frame;
        final Eel.Program beat;
        final Eel.Program init;
        boolean inited;
        int slotV, slotI, slotSkip, slotX, slotY;
        int slotRed, slotGreen, slotBlue;
        boolean slotsReady;

        Scope(Eel.Globals globals, String prefix) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            point = GeneratedEel.program(PRESET + "|" + prefix + "|0");
            frame = GeneratedEel.program(PRESET + "|" + prefix + "|1");
            beat = GeneratedEel.program(PRESET + "|" + prefix + "|2");
            init = GeneratedEel.program(PRESET + "|" + prefix + "|3");
        }
    }

    private final int[] frameTex = new int[2];
    private final int[] frameFbo = new int[2];
    private final int[] dTex = new int[2];
    private final int[] dFbo = new int[2];
    private final int[] patternTex = new int[1];
    private final int[] gridXYTex = new int[1];
    private final int[] gridATex = new int[1];
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster();
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat, dmInit;
    private boolean dmInited;
    private final Scope scopeF4 = new Scope(globals, "F4");
    private final Scope scopeF7 = new Scope(globals, "F7");
    private final Scope scopeF8 = new Scope(globals, "F8");
    private final Scope[] scopes = {scopeF4, scopeF7, scopeF8};
    private final float[] gridX = new float[DM_COUNT];
    private final float[] gridY = new float[DM_COUNT];
    private final float[] gridA = new float[DM_COUNT];
    private final byte[] gridXYArray = new byte[DM_COUNT * 4];
    private final byte[] gridAArray = new byte[DM_COUNT * 4];
    private final float[] dmFx = new float[8];
    private final float[] dmFy = new float[8];
    private final ByteBuffer gridXYBytes = ByteBuffer
            .allocateDirect(DM_COUNT * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer gridABytes = ByteBuffer
            .allocateDirect(DM_COUNT * 4).order(ByteOrder.nativeOrder());
    private boolean dmSlotsReady;
    private int dmSlotK, dmSlotSs, dmSlotPs, dmSlotAm;
    private final int[] dmSlotFx = new int[8];
    private final int[] dmSlotFy = new int[8];

    private int lineProgram, copyProgram, dmProgram, blitterProgram;
    private int transProgram, blurProgram, onetoneProgram, addProgram;
    private int linePosition, lineColor, lineResolution, lineAlpha;
    private int texPosition, texUv;
    private int copySource;
    private int dmSource, dmXY, dmA, dmSize, dmGrid;
    private int blitterSource, blitterSize, blitterScale;
    private int transSource, transSize, transMul, transMaxD;
    private int blurSource, blurSize;
    private int onetoneSource;
    private int addRoot, addList;

    private int blitterCount;
    private int quadVbo;
    private int lineVboCapacity;
    private boolean targetsReady;
    private boolean aHasPattern;
    private long frameIndex;

    CheckersViz() {
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F5|0");
        dmFrame = GeneratedEel.program(PRESET + "|F5|1");
        dmBeat = GeneratedEel.program(PRESET + "|F5|2");
        dmInit = GeneratedEel.program(PRESET + "|F5|3");
    }

    void init(int line, int copy, int dm, int blitter, int trans, int blur,
              int onetone, int add) {
        lineProgram = line;
        copyProgram = copy;
        dmProgram = dm;
        blitterProgram = blitter;
        transProgram = trans;
        blurProgram = blur;
        onetoneProgram = onetone;
        addProgram = add;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        lineAlpha = GLES20.glGetUniformLocation(line, "uAlpha");
        texPosition = GLES20.glGetAttribLocation(copy, "aPos");
        texUv = GLES20.glGetAttribLocation(copy, "aUv");
        copySource = GLES20.glGetUniformLocation(copy, "uTex");
        dmSource = GLES20.glGetUniformLocation(dm, "uTex");
        dmXY = GLES20.glGetUniformLocation(dm, "uXY");
        dmA = GLES20.glGetUniformLocation(dm, "uA");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        dmGrid = GLES20.glGetUniformLocation(dm, "uGrid");
        blitterSource = GLES20.glGetUniformLocation(blitter, "uTex");
        blitterSize = GLES20.glGetUniformLocation(blitter, "uSize");
        blitterScale = GLES20.glGetUniformLocation(blitter, "uScale");
        transSource = GLES20.glGetUniformLocation(trans, "uTex");
        transSize = GLES20.glGetUniformLocation(trans, "uSize");
        transMul = GLES20.glGetUniformLocation(trans, "uMul");
        transMaxD = GLES20.glGetUniformLocation(trans, "uMaxD");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurSize = GLES20.glGetUniformLocation(blur, "uSize");
        onetoneSource = GLES20.glGetUniformLocation(onetone, "uTex");
        addRoot = GLES20.glGetUniformLocation(add, "uRoot");
        addList = GLES20.glGetUniformLocation(add, "uList");
    }

    boolean isReady() {
        if (lineProgram == 0 || copyProgram == 0 || dmProgram == 0
                || blitterProgram == 0 || transProgram == 0 || blurProgram == 0
                || onetoneProgram == 0 || addProgram == 0) {
            return false;
        }
        if (dmPoint == null || dmFrame == null || dmInit == null) {
            return false;
        }
        for (Scope s : scopes) {
            if (s.point == null || s.init == null) {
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
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;
        for (Scope s : scopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
        }

        // ---- list A: persistent checkerboard pattern, refreshed on beat ----
        // Clear(white, blend=2 → add) fills final stage C; blendOut=8 copies it
        // on the checkerboard pixels into the cleared beat list; Trans d/=25
        // (nearest, clamp) writes the final static pattern into list A, which
        // blendOut=1 replaces into the root every frame.
        if (beat) {
            aHasPattern = true;
        }
        int cur = 0;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[cur]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        if (aHasPattern) {
            drawCopy(patternTex[0], frameFbo[cur]);
        } else {
            GLES20.glClearColor(0f, 0f, 0f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }

        // ---- root[3] LineMode avg/15px; root[4] SuperScope F4 (800 pts) ----
        lineRaster.clear();
        runScope(scopeF4, LINE_MODE_AVG15, beat);
        drawLines(frameFbo[cur], LINE_MODE_AVG15);

        // ---- root[5] Dynamic Movement (EEL metaballs, 49x33, blend=1) ----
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
        computeDmGrid();
        int next = 1 - cur;
        drawDm(frameTex[cur], frameFbo[next]);
        cur = next;

        // ---- root[6] LineMode replace/3px; root[7] F7 (500), root[8] F8 (800) ----
        lineRaster.clear();
        runScope(scopeF7, LINE_MODE_REPLACE3, beat);
        runScope(scopeF8, LINE_MODE_REPLACE3, beat);
        drawLines(frameFbo[cur], LINE_MODE_REPLACE3);

        // ---- root[9] Blitter FB zoom (avg blend) ----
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
            next = 1 - cur;
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[next]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(blitterProgram);
            bindTexture(GLES20.GL_TEXTURE0, frameTex[cur]);
            GLES20.glUniform1i(blitterSource, 0);
            GLES20.glUniform2f(blitterSize, SRC_W, SRC_H);
            GLES20.glUniform1f(blitterScale, fval / 32f);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            cur = next;
        }

        // ---- root[10] list D: blendIn=1 (copy), blendOut=4 (add) ----
        drawCopy(frameTex[cur], dFbo[0]);
        int dcur = 0;
        next = 1 - dcur;
        drawTrans(dTex[dcur], dFbo[next], 5f);
        dcur = next;
        next = 1 - dcur;
        drawBlur(dTex[dcur], dFbo[next]);
        dcur = next;
        next = 1 - dcur;
        drawTrans(dTex[dcur], dFbo[next], 0.2f);
        dcur = next;
        next = 1 - dcur;
        drawOnetone(dTex[dcur], dFbo[next]);
        dcur = next;
        next = 1 - cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(addProgram);
        bindTexture(GLES20.GL_TEXTURE0, frameTex[cur]);
        GLES20.glUniform1i(addRoot, 0);
        bindTexture(GLES20.GL_TEXTURE1, dTex[dcur]);
        GLES20.glUniform1i(addList, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        cur = next;

        frameIndex++;
        return frameTex[cur];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- SuperScope ----

    private void runScope(Scope scope, int lineMode, boolean beat) {
        Eel.Context ctx = scope.ctx;
        ctx.set("skip", 0f);
        ctx.set("red", SCOPE_WHITE);
        ctx.set("green", SCOPE_WHITE);
        ctx.set("blue", SCOPE_WHITE);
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
        float p = ctx.get("p");
        int n = (int) ctx.get("n");
        if (n > 128 * 1024) {
            n = 128 * 1024;
        }
        if (n <= 0) {
            return;
        }
        int width = Math.max(1, (int) (ctx.get("linesize") + 0.5f));
        // Native equivalents of the F4/F7/F8 SuperScope point programs
        // (the init/frame/beat programs above still maintain their state).
        boolean radial = lineMode == LINE_MODE_AVG15;
        float ratio = radial ? 2f : (scope == scopeF7 ? 6f : 4f);
        float freq = radial ? 60f : (scope == scopeF7 ? 44f : 63f);
        float ligDiv = radial ? 3f : 2f;
        float band = radial ? 0f : EelRuntime.visBandAvg(wave576, 0f, 0f);
        float mx = radial ? 0f : ctx.get("mx");
        float my = radial ? 0f : ctx.get("my");
        float k = radial ? 1f : ctx.get("k");
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float i = n > 1 ? a / (float) (n - 1) : 0f;
            float d = radial ? i / 2f : (i / ratio) + ((band / 5f) * i);
            float r = (i * p) * freq;
            float sr = (float) Math.sin(r);
            float cr = (float) Math.cos(r);
            float x = cr * d;
            float y = sr * d;
            if (!radial) {
                x = (x + mx) * k;
                y = y + my;
            }
            int px = (int) ((x + 1f) * SRC_W * 0.5f);
            int py = (int) ((y + 1f) * SRC_H * 0.5f);
            if (a > 0) {
                float lig = sr * (sr > 0f ? 1f : 0f) / ligDiv;
                float blue = (1f - i) - lig;
                float green = blue;
                float red = ((float) Math.sqrt(Math.max(0f, blue)) * 2f) - lig;
                float rf = makeint255(red) / 255f;
                float gf = makeint255(green) / 255f;
                float bf = makeint255(blue) / 255f;
                lineRaster.raster(lx, ly, px, py, width, rf, gf, bf);
            }
            lx = px;
            ly = py;
        }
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
        float alpha;
        if (kind == 3) {
            alpha = 0.5f;
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        } else {
            alpha = 1f;
            GLES20.glDisable(GLES20.GL_BLEND);
        }
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineUpload.clear();
        lineUpload.put(lineRaster.data, 0, lineRaster.floats).flip();
        int bytes = lineRaster.floats * 4;
        if (bytes > lineVboCapacity) {
            lineVboCapacity = Math.max(bytes, lineVboCapacity * 2);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineVboCapacity, null,
                    GLES20.GL_DYNAMIC_DRAW);
        }
        GLES20.glBufferSubData(GLES20.GL_ARRAY_BUFFER, 0, bytes, lineUpload);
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

    // ---- Dynamic Movement grid ----

    private void computeDmGrid() {
        if (!dmSlotsReady) {
            dmSlotK = dmCtx.slotFor("k");
            dmSlotSs = dmCtx.slotFor("ss");
            dmSlotPs = dmCtx.slotFor("ps");
            dmSlotAm = dmCtx.slotFor("am");
            for (int i = 1; i <= 7; i++) {
                dmSlotFx[i] = dmCtx.slotFor("fx" + i);
                dmSlotFy[i] = dmCtx.slotFor("fy" + i);
            }
            dmSlotsReady = true;
        }
        // Native equivalent of the F5 point program (7 metaballs, radial
        // displacement). It runs once per 49x33 grid vertex every frame,
        // with the static grid inputs precomputed above.
        float[] vals = dmCtx.values;
        float kDiv = vals[dmSlotK];
        float ss = vals[dmSlotSs];
        float ps = vals[dmSlotPs];
        float am = vals[dmSlotAm];
        for (int i = 1; i <= 7; i++) {
            dmFx[i] = vals[dmSlotFx[i]];
            dmFy[i] = vals[dmSlotFy[i]];
        }
        // The generated point program reads fy3 for both y2 and y3.
        float fx1 = dmFx[1], fy1 = dmFy[1];
        float fx2 = dmFx[2], fy3 = dmFy[3];
        float fx3 = dmFx[3], fy4 = dmFy[4];
        float fx4 = dmFx[4], fy5 = dmFy[5];
        float fx5 = dmFx[5], fy6 = dmFy[6];
        float fx6 = dmFx[6], fy7 = dmFy[7];
        float fx7 = dmFx[7];
        boolean linear = ps == 1f;
        int b = 0;
        for (int n = 0; n < DM_COUNT; n++) {
            float x = kDiv != 0f ? DM_IN_X[n] / kDiv : 0f;
            float y = DM_IN_Y[n];
            float x1 = x + fx1, y1 = y + fy1;
            float x2 = x + fx2, y2 = y + fy3;
            float x3 = x + fx3, y3 = y + fy3;
            float x4 = x + fx4, y4 = y + fy4;
            float x5 = x + fx5, y5 = y + fy5;
            float x6 = x + fx6, y6 = y + fy6;
            float x7 = x + fx7, y7 = y + fy7;
            float d1 = metaball(x1, y1, ss, ps, linear);
            float d2 = metaball(x2, y2, ss, ps, linear);
            float d3 = metaball(x3, y3, ss, ps, linear);
            float d4 = metaball(x4, y4, ss, ps, linear);
            float d5 = metaball(x5, y5, ss, ps, linear);
            float d6 = metaball(x6, y6, ss, ps, linear);
            float d7 = metaball(x7, y7, ss, ps, linear);
            float prod = ((((((d1 * d2) * d3) * d4) * d5) * d6) * d7);
            float r = (float) Math.atan2(x1, -y1);
            float alpha = 1f - (((0.5f - prod) * am) * 2f);
            float d = prod * DM_MAX_D;
            float rr = r - (float) Math.PI * 0.5f;
            float sx = SRC_W / 2f + (float) Math.cos(rr) * d;
            float sy = SRC_H / 2f + (float) Math.sin(rr) * d;
            sx = Math.max(0f, Math.min(SRC_W - 1, sx));
            sy = Math.max(0f, Math.min(SRC_H - 1, sy));
            gridX[n] = sx;
            gridY[n] = sy;
            gridA[n] = alpha < 0f ? 0f : Math.min(alpha, 1f);
            int qx = Math.max(0, Math.min(65535,
                    Math.round(sx / (SRC_W - 1) * 65535f)));
            int qy = Math.max(0, Math.min(65535,
                    Math.round(sy / (SRC_H - 1) * 65535f)));
            gridXYArray[b] = (byte) ((qx >> 8) & 0xFF);
            gridXYArray[b + 1] = (byte) (qx & 0xFF);
            gridXYArray[b + 2] = (byte) ((qy >> 8) & 0xFF);
            gridXYArray[b + 3] = (byte) (qy & 0xFF);
            gridAArray[b] = (byte) Math.round(gridA[n] * 255f);
            gridAArray[b + 1] = 0;
            gridAArray[b + 2] = 0;
            gridAArray[b + 3] = (byte) 255;
            b += 4;
        }
        gridXYBytes.clear();
        gridXYBytes.put(gridXYArray).flip();
        gridABytes.clear();
        gridABytes.put(gridAArray).flip();
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridXYTex[0]);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, DM_GX, DM_GY,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, gridXYBytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridATex[0]);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, DM_GX, DM_GY,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, gridABytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private static float metaball(float x, float y, float ss, float ps, boolean linear) {
        float dist = (float) Math.sqrt(Math.max(0f, x * x + y * y));
        float v = Math.min(dist * ss, 1f);
        return linear ? v : (float) Math.pow(v, ps);
    }

    private void drawDm(int srcTex, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(dmProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(dmSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, gridXYTex[0]);
        GLES20.glUniform1i(dmXY, 1);
        bindTexture(GLES20.GL_TEXTURE2, gridATex[0]);
        GLES20.glUniform1i(dmA, 2);
        GLES20.glUniform2f(dmSize, SRC_W, SRC_H);
        GLES20.glUniform2f(dmGrid, DM_GX, DM_GY);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
    }

    // ---- full-screen helpers ----

    private void drawCopy(int srcTex, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(copyProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(copySource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void drawTrans(int srcTex, int dstFbo, float mul) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(transProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(transSource, 0);
        GLES20.glUniform2f(transSize, SRC_W, SRC_H);
        GLES20.glUniform1f(transMul, mul);
        GLES20.glUniform1f(transMaxD,
                (float) (Math.sqrt((double) SRC_W * SRC_W
                        + (double) SRC_H * SRC_H) / 2.0));
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void drawBlur(int srcTex, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void drawOnetone(int srcTex, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(onetoneProgram);
        bindTexture(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1i(onetoneSource, 0);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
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
        GLES20.glGenTextures(2, frameTex, 0);
        GLES20.glGenFramebuffers(2, frameFbo, 0);
        GLES20.glGenTextures(2, dTex, 0);
        GLES20.glGenFramebuffers(2, dFbo, 0);
        GLES20.glGenTextures(1, patternTex, 0);
        GLES20.glGenTextures(1, gridXYTex, 0);
        GLES20.glGenTextures(1, gridATex, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(frameFbo[i], frameTex[i])
                    || !makeTarget(dFbo[i], dTex[i])) {
                return false;
            }
        }
        for (int t = 0; t < 2; t++) {
            int tex = t == 0 ? gridXYTex[0] : gridATex[0];
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                    GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                    GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, DM_GX, DM_GY,
                    0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
        }
        // Static list A pattern: checkerboard warped by Trans d/=25.
        ByteBuffer pat = ByteBuffer.allocateDirect(SRC_W * SRC_H * 4)
                .order(ByteOrder.nativeOrder());
        buildPattern(pat);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, patternTex[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, SRC_W, SRC_H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, pat);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        targetsReady = true;
        return true;
    }

    // Mirrors AvsEngine.buildTransTable for F2.0.1 (effect 32767, code d/=25,
    // subpixel=0, wrap=0, blend=0) applied to the beat checkerboard list.
    private void buildPattern(ByteBuffer out) {
        Eel.Context ctx = new Eel.Context();
        ctx.globals = globals;
        Eel.Program prog = GeneratedEel.program(PRESET + "|F2.0.1|0");
        double maxd = Math.sqrt((double) SRC_W * SRC_W + (double) SRC_H * SRC_H) / 2.0;
        double w2 = SRC_W / 2.0;
        double h2 = SRC_H / 2.0;
        double xsc = 1.0 / w2;
        double ysc = 1.0 / h2;
        byte[] pix = new byte[SRC_W * SRC_H];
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
                if (prog != null) {
                    prog.exec(ctx);
                }
                double dd = ctx.get("d");
                double rr = ctx.get("r");
                dd *= maxd;
                rr -= Math.PI / 2.0;
                double tmp1 = (SRC_H / 2) + Math.sin(rr) * dd;
                double tmp2 = (SRC_W / 2) + Math.cos(rr) * dd;
                tmp1 += 0.5;
                tmp2 += 0.5;
                int oh = (int) tmp1;
                int ow = (int) tmp2;
                if (ow < 0) {
                    ow = 0;
                }
                if (ow >= SRC_W) {
                    ow = SRC_W - 1;
                }
                if (oh < 0) {
                    oh = 0;
                }
                if (oh >= SRC_H) {
                    oh = SRC_H - 1;
                }
                if ((ow & 1) == (oh & 1)) {
                    pix[y * SRC_W + x] = 1;
                }
            }
        }
        out.clear();
        for (int texRow = 0; texRow < SRC_H; texRow++) {
            int sy = SRC_H - 1 - texRow;
            for (int x = 0; x < SRC_W; x++) {
                byte v = pix[sy * SRC_W + x] != 0 ? (byte) 255 : 0;
                out.put(v);
                out.put(v);
                out.put(v);
                out.put((byte) 255);
            }
        }
        out.flip();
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
