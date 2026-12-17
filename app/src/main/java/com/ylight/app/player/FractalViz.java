package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "Degnic - Fractal (slo-mo metallic) (u)" (bundle 2).
 *
 * <p>Root never clears. Per frame: a persistent list accumulates a 5px
 * max-blended SuperScope line layer (nested list cleared each frame, max
 * blended in), saves itself to buffer 0 (Stack), then Blitter FB zooms the
 * frame around the centre (scale 19/32..29/32, stepping +3 on beats,
 * wrapped subpixel sampling), Dynamic Movement (19x20 grid, polar blend
 * with alpha from the EEL code, sampling buffer 0) and a 4-tap Blur.
 * Root then runs the 7x7 Convolution (scale 32, kernel has negative taps)
 * and the ColorMap (red key, replace) with map 0.</p>
 */
final class FractalViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs";
    private static final int GL_MAX_BLEND = 0x8008;

    // SuperScope / LineMode: blend kind 2 (max), 5px lines, waveform.
    private static final int LINE_WIDTH = 5;
    private static final int SS_MAX_POINTS = 4096;

    // Blitter FB: scale=29, scale2=19, blend=0, beatch=1, subpixel=1.
    private static final int BLITTER_SCALE = 29;
    private static final int BLITTER_SCALE2 = 19;
    private static final int BLITTER_BEATCH = 1;

    // Dynamic Movement: 19x20 grid (xres=18, yres=19), subpixel, polar,
    // blend=1, wrap=0, buffern=1 (source = global buffer 0).
    private static final int DM_GX = 19;
    private static final int DM_GY = 20;

    // Convolution: 7x7, bias 0, scale 32.
    private static final float[] CONV_KERNEL = {
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
            0, 2, 0, 6, 0, 2, 0,
            1, 0, 6, -2, 6, 0, 1,
            0, 2, 0, 6, 0, 2, 0,
            0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0,
    };
    private static final float CONV_SCALE = 32f;

    // ColorMap: cmKey=0 (red), cmBlend=0 (replace), cycle 0 -> map 0.
    private static final int[] CMAP = {
            0x363636, 0x373837, 0x3a3b3a, 0x3d3e3d, 0x404240, 0x444643, 0x474946, 0x4a4c49,
            0x4c504c, 0x50544f, 0x525651, 0x555954, 0x585d56, 0x5b6059, 0x5e645d, 0x616760,
            0x646b62, 0x676e65, 0x6b7269, 0x6e766b, 0x70786d, 0x737b70, 0x757e73, 0x798376,
            0x7c8679, 0x7f897c, 0x828c7f, 0x869182, 0x889485, 0x8b9788, 0x8d998a, 0x909d8c,
            0x94a190, 0x97a493, 0x9aa895, 0x9dab98, 0xa0af9c, 0xa3b29f, 0xa6b6a1, 0xa9b9a4,
            0xabbba6, 0xafbfa9, 0xb1c3ac, 0xb4c6af, 0xb7c9b2, 0xbbcdb5, 0xbed1b8, 0xc1d4bb,
            0xc4d7be, 0xc0c0c0, 0xbcbcbc, 0xb8b8b8, 0xb4b4b4, 0xb1b1b1, 0xadadad, 0xa9a9a9,
            0xa5a5a5, 0xa3a3a3, 0x9e9e9e, 0x9b9b9b, 0x979797, 0x939393, 0x909090, 0x8c8c8c,
            0x888888, 0x858585, 0x828282, 0x7d7d7d, 0x7a7a7a, 0x777777, 0x727272, 0x6f6f6f,
            0x6c6c6c, 0x686868, 0x646464, 0x616161, 0x5d5d5d, 0x595959, 0x565656, 0x515151,
            0x4f4f4f, 0x4b4b4b, 0x474747, 0x434343, 0x404040, 0x3c3c3c, 0x383838, 0xffffff,
            0xfdfdfd, 0xfcfcfc, 0xfbfbfb, 0xf9f9f9, 0xf8f8f8, 0xf7f7f7, 0xf5f5f5, 0xf4f4f4,
            0xf3f3f3, 0xf1f1f1, 0xf0f0f0, 0xefefef, 0xededed, 0xececec, 0xebebeb, 0xeaeaea,
            0xe8e8e8, 0xe7e7e7, 0xe6e6e6, 0xe4e4e4, 0xe3e3e3, 0xe2e2e2, 0xe0e0e0, 0xdfdfdf,
            0xdedede, 0xdcdcdc, 0xdbdbdb, 0xdadada, 0xd8d8d8, 0xd7d7d7, 0xd6d6d6, 0xd5d5d5,
            0xd3d3d3, 0xd2d2d2, 0xd1d1d1, 0xcfcfcf, 0xcecece, 0xcdcdcd, 0xcbcbcb, 0xcacaca,
            0xc9c9c9, 0xc7c7c7, 0xc6c6c6, 0xc5c5c5, 0xc3c3c3, 0xc2c2c2, 0xc1c1c1, 0x000000,
            0x040404, 0x080808, 0x0c0c0c, 0x101010, 0x141414, 0x191919, 0x1d1d1d, 0x212121,
            0x252525, 0x292929, 0x2e2e2e, 0x323232, 0x363636, 0x3a3a3a, 0x3e3e3e, 0x434343,
            0x474747, 0x4b4b4b, 0x4f4f4f, 0x535353, 0x585858, 0x5c5c5c, 0x606060, 0x646464,
            0x686868, 0x6d6d6d, 0x717171, 0x757575, 0x797979, 0x7d7d7d, 0x828282, 0x868686,
            0x8a8a8a, 0x8e8e8e, 0x929292, 0x979797, 0x9b9b9b, 0x9f9f9f, 0xa3a3a3, 0xa7a7a7,
            0xacacac, 0xb0b0b0, 0xb4b4b4, 0xb8b8b8, 0xbcbcbc, 0xc1c1c1, 0xc5c5c5, 0xc9c9c9,
            0xcdcdcd, 0xd1d1d1, 0xd6d6d6, 0xdadada, 0xdedede, 0xe2e2e2, 0xe6e6e6, 0xebebeb,
            0xefefef, 0xf3f3f3, 0xf7f7f7, 0xfbfbfb, 0xffffbf, 0xfbfbbc, 0xf7f7b9, 0xf2f2b5,
            0xeeeeb2, 0xe9e9ae, 0xe5e5ab, 0xe0e0a7, 0xdcdca4, 0xd7d7a1, 0xd3d39e, 0xcece9a,
            0xcaca97, 0xc5c593, 0xc1c190, 0xbcbc8c, 0xb8b889, 0xb3b386, 0xafaf83, 0xaaaa7f,
            0xa6a67c, 0xa1a178, 0x9d9d75, 0x989871, 0x94946e, 0x8f8f6b, 0x8b8b68, 0x868664,
            0x828261, 0x7d7d5d, 0x79795a, 0x747456, 0x707053, 0x6b6b50, 0x67674d, 0x626249,
            0x5e5e46, 0x595942, 0x55553f, 0x50503b, 0x4c4c38, 0x474735, 0x434332, 0x3e3e2e,
            0x3a3a2b, 0x353527, 0x313124, 0x2c2c20, 0x28281d, 0x23231a, 0x1f1f17, 0x1a1a13,
            0x161610, 0x11110c, 0x0d0d09, 0x080805, 0x040402, 0xc0c0c0, 0xdfdfbe, 0xc0c0c0,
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

    // max(a, b) combine for the list max blendOut=3.
    static final String MAX_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA;\n"
            + "uniform sampler2D uB;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(max(a,b)/255.0,1.0);\n"
            + "}\n";

    // Blitter FB zoom: wrapped subpixel bilinear sampling around centre.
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

    // Dynamic Movement: grid 19x20 from CPU EEL point code (encoded in two
    // NEAREST textures), bilinear interpolation, clamped subpixel sample of
    // buffer 0, AVS blendAdj alpha blend with the current frame.
    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform sampler2D uDst;\n"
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
            + " vec3 q00=floor(texture2D(uSrc,vec2((x0+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q10=floor(texture2D(uSrc,vec2((x1+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q01=floor(texture2D(uSrc,vec2((x0+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 q11=floor(texture2D(uSrc,vec2((x1+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 v=q00*(1.0-tx)*(1.0-ty)+q10*tx*(1.0-ty)+q01*(1.0-tx)*ty+q11*tx*ty;\n"
            + " vec3 src=floor(v+0.5);\n"
            + " vec3 dst=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float a=floor(al*255.0+0.5);\n"
            + " vec3 diff=(src-dst)*a;\n"
            + " vec3 q=sign(diff)*floor(abs(diff)/255.0);\n"
            + " gl_FragColor=vec4(clamp(dst+q,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // 4-tap blur: out = (4c + neighbours) / 8, edges clamp.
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

    // ColorMap: key = red channel, replace with map0[key].
    static final String CMAP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform sampler2D uMap;\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 m=floor(texture2D(uMap,vec2((p.r+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(m/255.0,1.0);\n"
            + "}\n";

    private final int[] l1Tex = new int[2];
    private final int[] l1Fbo = new int[2];
    private int l1Cur;
    private final int[] l2Tex = new int[1];
    private final int[] l2Fbo = new int[1];
    private final int[] zoomTex = new int[1];
    private final int[] zoomFbo = new int[1];
    private final int[] dmTex = new int[1];
    private final int[] dmFbo = new int[1];
    private final int[] convTex = new int[1];
    private final int[] convFbo = new int[1];
    private final int[] finalTex = new int[1];
    private final int[] finalFbo = new int[1];
    private final int[] gridXYTex = new int[1];
    private final int[] gridATex = new int[1];
    private final int[] cmapLutTex = new int[1];
    private final int[] lineVbo = new int[1];
    private final LineRaster lineRaster = new LineRaster();
    private FloatBuffer lineUpload;
    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context ssCtx = new Eel.Context();
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program ssPoint, ssFrame, ssBeat, ssInit;
    private boolean ssInited;
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final float[] gridX = new float[DM_GX * DM_GY];
    private final float[] gridY = new float[DM_GX * DM_GY];
    private final float[] gridA = new float[DM_GX * DM_GY];
    private final ByteBuffer gridXYBytes = ByteBuffer
            .allocateDirect(DM_GX * DM_GY * 4).order(ByteOrder.nativeOrder());
    private final ByteBuffer gridABytes = ByteBuffer
            .allocateDirect(DM_GX * DM_GY * 4).order(ByteOrder.nativeOrder());

    private int lineProgram, maxProgram, zoomProgram, dmProgram, blurProgram;
    private int convProgram, cmapProgram;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int maxA, maxB;
    private int zoomSource, zoomSize, zoomScale;
    private int dmSource, dmDst, dmXY, dmA, dmSize, dmGrid;
    private int blurSource, blurSize;
    private int convSource, convSize, convKernel, convScale;
    private int cmapSource, cmapMap;

    private int blitterCount;
    private int quadVbo;
    private boolean targetsReady;
    private long frameIndex;

    void init(int line, int max, int zoom, int dm, int blur, int conv, int cmap) {
        lineProgram = line;
        maxProgram = max;
        zoomProgram = zoom;
        dmProgram = dm;
        blurProgram = blur;
        convProgram = conv;
        cmapProgram = cmap;
        ssCtx.globals = globals;
        dmCtx.globals = globals;
        ssPoint = GeneratedEel.program(PRESET + "|F1.0.1|0");
        ssFrame = GeneratedEel.program(PRESET + "|F1.0.1|1");
        ssBeat = GeneratedEel.program(PRESET + "|F1.0.1|2");
        ssInit = GeneratedEel.program(PRESET + "|F1.0.1|3");
        dmPoint = GeneratedEel.program(PRESET + "|F1.3|0");
        dmFrame = GeneratedEel.program(PRESET + "|F1.3|1");
        dmBeat = GeneratedEel.program(PRESET + "|F1.3|2");
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(max, "aPos");
        texUv = GLES20.glGetAttribLocation(max, "aUv");
        maxA = GLES20.glGetUniformLocation(max, "uA");
        maxB = GLES20.glGetUniformLocation(max, "uB");
        zoomSource = GLES20.glGetUniformLocation(zoom, "uTex");
        zoomSize = GLES20.glGetUniformLocation(zoom, "uSize");
        zoomScale = GLES20.glGetUniformLocation(zoom, "uScale");
        dmSource = GLES20.glGetUniformLocation(dm, "uSrc");
        dmDst = GLES20.glGetUniformLocation(dm, "uDst");
        dmXY = GLES20.glGetUniformLocation(dm, "uXY");
        dmA = GLES20.glGetUniformLocation(dm, "uA");
        dmSize = GLES20.glGetUniformLocation(dm, "uSize");
        dmGrid = GLES20.glGetUniformLocation(dm, "uGrid");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurSize = GLES20.glGetUniformLocation(blur, "uSize");
        convSource = ConvGl.sourceLocation(conv);
        convSize = ConvGl.sizeLocation(conv);
        convKernel = ConvGl.kernelLocation(conv);
        convScale = ConvGl.scaleLocation(conv);
        cmapSource = GLES20.glGetUniformLocation(cmap, "uTex");
        cmapMap = GLES20.glGetUniformLocation(cmap, "uMap");
    }

    boolean isReady() {
        return lineProgram != 0 && maxProgram != 0 && zoomProgram != 0
                && dmProgram != 0 && blurProgram != 0 && convProgram != 0
                && cmapProgram != 0 && ssPoint != null && ssFrame != null
                && ssBeat != null && ssInit != null && dmPoint != null
                && dmFrame != null && dmBeat != null;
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
        setCommon(ssCtx, beat);
        ssCtx.wave = wave576;
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;

        // ---- nested list: clear to black, SuperScope 5px max-blend lines ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, l2Fbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        drawSuperScope(beat);

        // ---- outer list: max-blend the line layer into the persistent buffer ----
        int next = 1 - l1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, l1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(maxProgram);
        bindTexture(GLES20.GL_TEXTURE0, l1Tex[l1Cur]);
        GLES20.glUniform1i(maxA, 0);
        bindTexture(GLES20.GL_TEXTURE1, l2Tex[0]);
        GLES20.glUniform1i(maxB, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        l1Cur = next;

        // Stack [0,0,0]: buffer 0 = snapshot of the outer list buffer. We
        // keep reading l1Tex[l1Cur] directly; it is not modified until blur.

        // ---- Blitter FB zoom (reads outer list buffer) ----
        int fval = blitterFval(beat);
        int fbTex;
        if (fval == 32) {
            fbTex = l1Tex[l1Cur];
        } else {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, zoomFbo[0]);
            GLES20.glViewport(0, 0, SRC_W, SRC_H);
            GLES20.glUseProgram(zoomProgram);
            bindTexture(GLES20.GL_TEXTURE0, l1Tex[l1Cur]);
            GLES20.glUniform1i(zoomSource, 0);
            GLES20.glUniform2f(zoomSize, SRC_W, SRC_H);
            GLES20.glUniform1f(zoomScale, fval / 32f);
            drawQuad();
            bindTexture(GLES20.GL_TEXTURE0, 0);
            fbTex = zoomTex[0];
        }

        // ---- Dynamic Movement (samples the saved buffer 0) ----
        dmCtx.set("alpha", 0.5f);
        dmFrame.exec(dmCtx);
        if (beat) {
            dmBeat.exec(dmCtx);
        }
        computeDmGrid();
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dmFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(dmProgram);
        bindTexture(GLES20.GL_TEXTURE0, l1Tex[l1Cur]);
        GLES20.glUniform1i(dmSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, fbTex);
        GLES20.glUniform1i(dmDst, 1);
        bindTexture(GLES20.GL_TEXTURE2, gridXYTex[0]);
        GLES20.glUniform1i(dmXY, 2);
        bindTexture(GLES20.GL_TEXTURE3, gridATex[0]);
        GLES20.glUniform1i(dmA, 3);
        GLES20.glUniform2f(dmSize, SRC_W, SRC_H);
        GLES20.glUniform2f(dmGrid, DM_GX, DM_GY);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE2, 0);
        bindTexture(GLES20.GL_TEXTURE3, 0);

        // ---- Blur into the outer list buffer ----
        next = 1 - l1Cur;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, l1Fbo[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(blurProgram);
        bindTexture(GLES20.GL_TEXTURE0, dmTex[0]);
        GLES20.glUniform1i(blurSource, 0);
        GLES20.glUniform2f(blurSize, SRC_W, SRC_H);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        l1Cur = next;

        // ---- root: 7x7 convolution ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, convFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(convProgram);
        bindTexture(GLES20.GL_TEXTURE0, l1Tex[l1Cur]);
        GLES20.glUniform1i(convSource, 0);
        GLES20.glUniform2f(convSize, SRC_W, SRC_H);
        ConvGl.setKernel(convKernel, CONV_KERNEL);
        GLES20.glUniform1f(convScale, CONV_SCALE);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);

        // ---- root: ColorMap (red key, replace, map 0) ----
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, finalFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(cmapProgram);
        bindTexture(GLES20.GL_TEXTURE0, convTex[0]);
        GLES20.glUniform1i(cmapSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, cmapLutTex[0]);
        GLES20.glUniform1i(cmapMap, 1);
        drawQuad();
        bindTexture(GLES20.GL_TEXTURE0, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        return finalTex[0];
    }

    private int blitterFval(boolean beat) {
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
        return Math.max(0, fval);
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- SuperScope ----

    private void drawSuperScope(boolean beat) {
        Eel.Context ctx = ssCtx;
        ctx.set("skip", 0f);
        // cycleColor for a single 0xFFFFFF colour: (255*63 + 255*r)/64 == 251.
        ctx.set("red", 251f / 255f);
        ctx.set("green", 251f / 255f);
        ctx.set("blue", 251f / 255f);
        ctx.set("linesize", (float) LINE_WIDTH);
        ctx.set("drawmode", 1f);
        if (!ssInited) {
            ctx.set("n", 100f);
            if (ssInit != null) {
                ssInit.exec(ctx);
            }
            ssInited = true;
        }
        if (ssFrame != null) {
            ssFrame.exec(ctx);
        }
        if (beat && ssBeat != null) {
            ssBeat.exec(ctx);
        }
        int n = Math.min((int) ctx.get("n"), SS_MAX_POINTS);
        if (n <= 0) {
            return;
        }
        lineRaster.clear();
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (ssPoint != null) {
                ssPoint.exec(ctx);
            }
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                float r = makeint(ctx.get("red")) / 255f;
                float g = makeint(ctx.get("green")) / 255f;
                float b = makeint(ctx.get("blue")) / 255f;
                if (candraw) {
                    lineRaster.raster(lx, ly, px, py, LINE_WIDTH, r, g, b);
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        drawLines();
    }

    private void drawLines() {
        if (lineRaster.floats == 0) {
            return;
        }
        if (lineUpload == null || lineUpload.capacity() < lineRaster.floats) {
            lineUpload = ByteBuffer.allocateDirect(lineRaster.floats * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, l2Fbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GL_MAX_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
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
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    // ---- Dynamic Movement grid ----

    private void computeDmGrid() {
        float maxD = (float) (Math.sqrt((double) SRC_W * SRC_W
                + (double) SRC_H * SRC_H) * 0.5);
        int k = 0;
        for (int j = 0; j < DM_GY; j++) {
            for (int i = 0; i < DM_GX; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (DM_GX - 1);
                float yd = -SRC_H / 2f + j * (float) SRC_H / (DM_GY - 1);
                dmCtx.set("x", xd * 2f / SRC_W);
                dmCtx.set("y", yd * 2f / SRC_H);
                dmCtx.set("d", maxD > 0
                        ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f);
                dmCtx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                dmPoint.exec(dmCtx);
                float d = dmCtx.get("d") * maxD;
                float r = dmCtx.get("r") - (float) Math.PI * 0.5f;
                float sx = SRC_W / 2f + (float) Math.cos(r) * d;
                float sy = SRC_H / 2f + (float) Math.sin(r) * d;
                sx = Math.max(0f, Math.min(SRC_W - 1, sx));
                sy = Math.max(0f, Math.min(SRC_H - 1, sy));
                gridX[k] = sx;
                gridY[k] = sy;
                float a = dmCtx.get("alpha");
                gridA[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
        gridXYBytes.clear();
        gridABytes.clear();
        for (int n = 0; n < DM_GX * DM_GY; n++) {
            int qx = Math.max(0, Math.min(65535,
                    Math.round(gridX[n] / (SRC_W - 1) * 65535f)));
            int qy = Math.max(0, Math.min(65535,
                    Math.round(gridY[n] / (SRC_H - 1) * 65535f)));
            gridXYBytes.put((byte) ((qx >> 8) & 0xFF));
            gridXYBytes.put((byte) (qx & 0xFF));
            gridXYBytes.put((byte) ((qy >> 8) & 0xFF));
            gridXYBytes.put((byte) (qy & 0xFF));
            gridABytes.put((byte) Math.round(gridA[n] * 255f));
            gridABytes.put((byte) 0);
            gridABytes.put((byte) 0);
            gridABytes.put((byte) 255);
        }
        gridXYBytes.flip();
        gridABytes.flip();
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridXYTex[0]);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, DM_GX, DM_GY,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, gridXYBytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, gridATex[0]);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, DM_GX, DM_GY,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, gridABytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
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
        GLES20.glGenTextures(2, l1Tex, 0);
        GLES20.glGenFramebuffers(2, l1Fbo, 0);
        GLES20.glGenTextures(1, l2Tex, 0);
        GLES20.glGenFramebuffers(1, l2Fbo, 0);
        GLES20.glGenTextures(1, zoomTex, 0);
        GLES20.glGenFramebuffers(1, zoomFbo, 0);
        GLES20.glGenTextures(1, dmTex, 0);
        GLES20.glGenFramebuffers(1, dmFbo, 0);
        GLES20.glGenTextures(1, convTex, 0);
        GLES20.glGenFramebuffers(1, convFbo, 0);
        GLES20.glGenTextures(1, finalTex, 0);
        GLES20.glGenFramebuffers(1, finalFbo, 0);
        GLES20.glGenTextures(1, gridXYTex, 0);
        GLES20.glGenTextures(1, gridATex, 0);
        GLES20.glGenTextures(1, cmapLutTex, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < 2; i++) {
            if (!makeTarget(l1Fbo[i], l1Tex[i])) {
                return false;
            }
        }
        if (!makeTarget(l2Fbo[0], l2Tex[0])
                || !makeTarget(zoomFbo[0], zoomTex[0])
                || !makeTarget(dmFbo[0], dmTex[0])
                || !makeTarget(convFbo[0], convTex[0])
                || !makeTarget(finalFbo[0], finalTex[0])) {
            return false;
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
        }
        // ColorMap map 0 LUT: 256x1 RGB.
        ByteBuffer lut = ByteBuffer.allocateDirect(256 * 4 * 4)
                .order(ByteOrder.nativeOrder());
        lut.clear();
        for (int i = 0; i < 256; i++) {
            int c = CMAP[i];
            lut.put((byte) ((c >> 16) & 0xFF));
            lut.put((byte) ((c >> 8) & 0xFF));
            lut.put((byte) (c & 0xFF));
            lut.put((byte) 255);
        }
        lut.flip();
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, cmapLutTex[0]);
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
        l1Cur = 0;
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
