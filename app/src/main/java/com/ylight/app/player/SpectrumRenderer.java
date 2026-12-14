package com.ylight.app.player;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Environment;
import android.os.SystemClock;
import android.util.Log;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * GLES2 renderer for the visualizer views: accent bars (the
 * original mode), spectrum curve, spectrogram, waterfall,
 * oscilloscope and VU meters, with switchable color themes.
 * With transparent=true the clear color has alpha 0 so the
 * artwork underneath shows through (player overlay mode).
 */
public final class SpectrumRenderer implements GLSurfaceView.Renderer {

    // Mode ids live in VizMode (persisted preferences; never renumber).

    public static final String[] CLASSIC_SPEC_STYLE_NAMES = {
            "GRADIENT", "FIRE", "SOLID", "GRADIENT 75", "FIRE 75", "SOLID 75"};
    public static final String[] CLASSIC_SCOPE_STYLE_NAMES = {
            "DOTS", "LINE", "SOLID"};

    // Classic Winamp vis palette (draw.cpp ppal2 / skin viscolor.txt override).
    private static final int[] WINAMP_PALETTE = {
            0x000000, 0x181829, 0xEF3110, 0xCE2910,
            0xD65A00, 0xD66600, 0xD67300, 0xC67B08,
            0xDEA518, 0xD6B521, 0xBDDE29, 0x94DE21,
            0x29CE10, 0x32BE10, 0x39B510, 0x319C08,
            0x299400, 0x188408, 0xFFFFFF, 0xD6D6DE,
            0xB5BDBD, 0xA0AAAF, 0x949CA5, 0x969696};

    public static final String[] THEME_NAMES = {
            "MIDNIGHT", "PHOSPHOR", "EMBER", "VAPOR", "ARCTIC"};
    private static final int[][] PALETTES = {
            {0x0B1026, 0x274B9F, 0x37E0FF},
            {0x03150A, 0x0A7A33, 0x7DFF9A},
            {0x160503, 0x9A2408, 0xFFB347},
            {0x12051F, 0x7B2FF7, 0xFF5FD2},
            {0x04121A, 0x1F7A8C, 0xC8F4FF}};
    private static final float[] ZONE_GREEN = {0.12f, 0.85f, 0.35f};
    private static final float[] ZONE_YELLOW = {0.95f, 0.80f, 0.15f};
    private static final float[] ZONE_RED = {0.92f, 0.22f, 0.18f};

    private static final String VERT =
            "attribute vec2 aPos;\n"
                    + "attribute vec4 aCol;\n"
                    + "attribute vec2 aUv;\n"
                    + "varying vec4 vCol;\n"
                    + "varying vec2 vUv;\n"
                    + "void main(){ vCol=aCol; vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";
    private static final String FRAG =
            "precision mediump float;\n"
                    + "varying vec4 vCol;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uSoft;\n"
                    + "void main(){ vec4 c=vCol;"
                    + " if(uSoft>0.5){ float d=distance(vUv,vec2(0.5));"
                    + " c.a*=smoothstep(0.5,0.1,d); }"
                    + " gl_FragColor=c; }\n";
    private static final String VERT_TEX =
            "attribute vec2 aPos;\n"
                    + "attribute vec2 aUv;\n"
                    + "varying vec2 vUv;\n"
                    + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";
    private static final String FRAG_TEX =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "uniform float uDim;\n"
                    + "void main(){ gl_FragColor=texture2D(uTex,vUv)*uDim; }\n";

    private static final String TAG = "SpectrumRenderer";
    private static final int BARS = SpectrumAudioProcessor.BARS;
    private static final int STRIDE = 8; // pos2 + col4 + uv2
    private static final int HIST_W = 512;
    private static final int HIST_H = 64;
    private static final int FALL_K = 64;
    private static final int MAX_VERTS = 80000;

    private final VizSettings settings;

    private static final float CLASSIC_X0 = -0.94f;
    private static final float CLASSIC_W = 1.88f;
    private static final float CLASSIC_BASE_Y = -0.78f;
    private static final float CLASSIC_H = 1.42f;
    private static final int CLASSIC_COLS = 76;
    private static final int CLASSIC_ROWS = 16;
    private static final int CLASSIC_GROUP_WIDTH = 4;
    private static final int CLASSIC_GROUPS = CLASSIC_COLS / CLASSIC_GROUP_WIDTH;
    private static final int CLASSIC_SCOPE_POINTS = CLASSIC_COLS - 1;
    private static final int CLASSIC_WAVE_FULL_SCALE = 32;
    // TinyVis (vis_nsfs): voiceprint palette stops and analyzer defaults.
    private static final int TINY_COLUMNS = 128;
    private static final float TINY_FALLOFF_STEP = 16f / 127f;
    private static final float TINY_PEAK_TIMER_RATE = 8f;
    private static final float TINY_SCOPE_FRACTION = 0.33f;
    // TinyVis reference formulas consume linear FFT bytes, while our
    // levels carry SpectrumAudioProcessor's display curve (ratio^EXP).
    // Inverting it here avoids double gamma = hard saturation at the top.
    private static final float LEVEL_RESTORE_EXP =
            1f / SpectrumAudioProcessor.LEVEL_CURVE_EXP;
    private static final int LEVEL_STEPS = 256;
    private static final float LEVEL_STEP_MAX = 255.99f;
    private static final int[][] TINY_PRINT_STOPS = {
            {34, 29, 54}, {251, 125, 0}, {255, 160, 66},
            {242, 237, 21}, {255, 255, 0}};
    private static final int[][] TINY_ANALYZER_STOPS = {
            {200, 0, 0}, {250, 0, 25}, {243, 65, 5},
            {237, 163, 7}, {250, 250, 0}, {255, 255, 255}};
    // AVS/MilkDrop CPU engines: preset folders on shared storage and the
    // preset auto-cycle interval (matches MilkDrop's 12 s cycle).
    private static final String AVS_PRESET_DIR = "ylight/avspresets";
    private static final String MILK_PRESET_DIR = "ylight/milkpresets";
    private static final long FX_PRESET_CYCLE_MS = 12_000L;
    private static final int RGBA_CHANNELS = 4;
    private static final int FX_TEX_MAX_BYTES =
            AvsEngine.WIDTH * AvsEngine.HEIGHT * RGBA_CHANNELS;
    // Winamp defaults: fo[2] bar falloff, pfo[2] peak falloff multiplier.
    private static final int CLASSIC_FALLOFF = 12;
    private static final float CLASSIC_PEAK_FALLOFF = 1.2f;
    private static final float CLASSIC_PEAK_VELOCITY = 3f;
    // Palette roles (draw.cpp ppal2): spectrum bottom, fire top, peak dot, oscilloscope base.
    private static final int WINAMP_PALETTE_SPEC_BOTTOM = 17;
    private static final int WINAMP_PALETTE_FIRE_TOP = 3;
    private static final int WINAMP_PALETTE_OSC_BASE = 18;
    private static final int WINAMP_PALETTE_PEAK = WINAMP_PALETTE.length - 1;

    private final int[] classicBarPos = new int[BARS]; // 1/16 units
    private final int[] classicPeakPos = new int[BARS]; // 1/256 units
    private final float[] classicPeakVel = new float[BARS];
    private final float[] tinyBarPos = new float[TINY_COLUMNS];
    private final float[] tinyPeak = new float[TINY_COLUMNS];
    private final float[] tinyPeakTimer = new float[TINY_COLUMNS];
    private boolean tinyLutActive;
    // Display-level index -> linear-ratio index (built with the tiny LUT).
    private final byte[] tinyRestore = new byte[LEVEL_STEPS];
    private AvsEngine avsEngine;
    private MilkEngine milkEngine;
    private int lastAvsPreset = -1;
    private long lastAvsCycleMs;
    private int fxTexId;
    private int fxVbo;
    private int fxTexW;
    private int fxTexH;
    private final ByteBuffer fxTexData = ByteBuffer.allocateDirect(FX_TEX_MAX_BYTES)
            .order(ByteOrder.nativeOrder());
    private final byte[] fxArr = new byte[FX_TEX_MAX_BYTES];
    private boolean classicWasFull;
    private long lastClassicMs;

    // Mode dispatch lives in the VizMode registry.

    private final boolean transparent;
    private final SpectrumSource source;

    private int lastTheme = -1;
    private final float[][] stops = new float[3][3];
    private final byte[] lut = new byte[256 * 4];
    private final float[] grad = new float[3];
    private final float[] gradB = new float[3];
    private final float[] colLow = new float[4];
    private final float[] colHigh = new float[4];

    private final float[] smooth = new float[BARS];
    private final float[] peaks = new float[BARS];
    private final float[] target = new float[BARS];
    private final float[] curvePts = new float[(BARS - 1) * 4 + 1];

    private final float[] hist = new float[BARS * HIST_W];
    private long histCount;
    private long lastHistUpd;

    private final float[] waveScratch = new float[2048];
    private final float[] vuScratch = new float[4];
    private final float[] vuDispPeak = {-60f, -60f};
    private final float[] vuDispRms = {-60f, -60f};
    private final float[] vuTarget = new float[4];

    // Flame particle simulation (bars as tongues of flame).
    private static final int FLAME_MAX = 1400;
    private final float[] fX = new float[FLAME_MAX];
    private final float[] fY = new float[FLAME_MAX];
    private final float[] fVx = new float[FLAME_MAX];
    private final float[] fVy = new float[FLAME_MAX];
    private final float[] fLife = new float[FLAME_MAX];
    private final float[] fMaxLife = new float[FLAME_MAX];
    private final float[] fSize = new float[FLAME_MAX];
    private final float[] emitAcc = new float[BARS];
    private int flameAlive;
    private long lastFlameMs;
    private final java.util.Random flameRand = new java.util.Random(1234);

    private final float[] verts = new float[MAX_VERTS * STRIDE];
    private final FloatBuffer buffer = ByteBuffer
            .allocateDirect(MAX_VERTS * STRIDE * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final ByteBuffer texData = ByteBuffer
            .allocateDirect(HIST_W * HIST_H * 4)
            .order(ByteOrder.nativeOrder());
    private final byte[] texArr = new byte[HIST_W * HIST_H * 4];

    private int progColor;
    private int progTex;
    private int aPosC = -1;
    private int aColC = -1;
    private int aUvC = -1;
    private int uSoftLoc = -1;
    private int viewW;
    private int viewH;
    private int aPosT = -1;
    private int aUvT = -1;
    private int uTexLoc = -1;
    private int vbo;
    private int texVbo;
    private int ibo;
    private int texId;
    private int artTex;
    private int artVbo;
    private int artBmpW;
    private int artBmpH;
    private boolean artQuadDirty;
    private int uDimLoc = -1;
    private volatile android.graphics.Bitmap pendingArtwork;
    private volatile boolean artTexReady;
    private int waterfallIndexCount;
    private float lastMaxSmooth = 1f;
    private int drawnMode = -1;
    private int drawnStyle = -1;
    private int vboCapacity;

    public SpectrumRenderer(int accent, boolean transparent, SpectrumSource source) {
        this(accent, transparent, source, null);
    }

    public SpectrumRenderer(int accent, boolean transparent, SpectrumSource source,
                            VizSettings settings) {
        this.transparent = transparent;
        this.source = source;
        this.settings = settings != null ? settings : new VizSettings(0, null);
        float r = ((accent >> 16) & 0xFF) / 255f;
        float g = ((accent >> 8) & 0xFF) / 255f;
        float b = (accent & 0xFF) / 255f;
        colLow[0] = r * 0.45f;
        colLow[1] = g * 0.45f;
        colLow[2] = b * 0.45f;
        colLow[3] = 1f;
        colHigh[0] = r + (1f - r) * 0.45f;
        colHigh[1] = g + (1f - g) * 0.45f;
        colHigh[2] = b + (1f - b) * 0.45f;
        colHigh[3] = 1f;
    }

    public VizSettings settings() {
        return settings;
    }

    private int compile(int type, String src) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, src);
        GLES20.glCompileShader(shader);
        int[] ok = new int[1];
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, ok, 0);
        if (ok[0] == 0) {
            Log.w(TAG, "shader compile failed: "
                    + GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    private int linkProgram(String vertSrc, String fragSrc) {
        int vert = compile(GLES20.GL_VERTEX_SHADER, vertSrc);
        int frag = compile(GLES20.GL_FRAGMENT_SHADER, fragSrc);
        int prog = 0;
        if (vert != 0 && frag != 0) {
            prog = GLES20.glCreateProgram();
            GLES20.glAttachShader(prog, vert);
            GLES20.glAttachShader(prog, frag);
            GLES20.glLinkProgram(prog);
            int[] ok = new int[1];
            GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, ok, 0);
            if (ok[0] == 0) {
                Log.w(TAG, "program link failed: "
                        + GLES20.glGetProgramInfoLog(prog));
                GLES20.glDeleteProgram(prog);
                prog = 0;
            }
        }
        if (vert != 0) {
            GLES20.glDeleteShader(vert);
        }
        if (frag != 0) {
            GLES20.glDeleteShader(frag);
        }
        return prog;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        progColor = linkProgram(VERT, FRAG);
        if (progColor != 0) {
            aPosC = GLES20.glGetAttribLocation(progColor, "aPos");
            aColC = GLES20.glGetAttribLocation(progColor, "aCol");
            aUvC = GLES20.glGetAttribLocation(progColor, "aUv");
            uSoftLoc = GLES20.glGetUniformLocation(progColor, "uSoft");
        }
        progTex = linkProgram(VERT_TEX, FRAG_TEX);
        if (progTex != 0) {
            aPosT = GLES20.glGetAttribLocation(progTex, "aPos");
            aUvT = GLES20.glGetAttribLocation(progTex, "aUv");
            uTexLoc = GLES20.glGetUniformLocation(progTex, "uTex");
            uDimLoc = GLES20.glGetUniformLocation(progTex, "uDim");
        }
        int[] ids = new int[5];
        GLES20.glGenBuffers(5, ids, 0);
        vbo = ids[0];
        vboCapacity = 0;
        texVbo = ids[1];
        ibo = ids[2];
        artVbo = ids[3];
        fxVbo = ids[4];

        float[] quad = {
                -1f, -1f, 0f, 0f,
                1f, -1f, 1f, 0f,
                1f, 1f, 1f, 1f,
                -1f, -1f, 0f, 0f,
                1f, 1f, 1f, 1f,
                -1f, 1f, 0f, 1f};
        FloatBuffer quadBuf = ByteBuffer.allocateDirect(quad.length * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        quadBuf.put(quad);
        quadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4, quadBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

        float[] fxQuad = {
                -1f, -1f, 0f, 1f,
                1f, -1f, 1f, 1f,
                1f, 1f, 1f, 0f,
                -1f, -1f, 0f, 1f,
                1f, 1f, 1f, 0f,
                -1f, 1f, 0f, 0f};
        FloatBuffer fxQuadBuf = ByteBuffer.allocateDirect(fxQuad.length * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        fxQuadBuf.put(fxQuad);
        fxQuadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, fxVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, fxQuad.length * 4, fxQuadBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

        int idxCount = (FALL_K - 1) * (BARS - 1) * 6;
        short[] indices = new short[idxCount];
        int ii = 0;
        for (int k = 0; k < FALL_K - 1; k++) {
            for (int f = 0; f < BARS - 1; f++) {
                int a = k * BARS + f;
                int b = a + BARS;
                indices[ii++] = (short) a;
                indices[ii++] = (short) b;
                indices[ii++] = (short) (a + 1);
                indices[ii++] = (short) b;
                indices[ii++] = (short) (b + 1);
                indices[ii++] = (short) (a + 1);
            }
        }
        waterfallIndexCount = idxCount;
        ShortBuffer idxBuf = ByteBuffer.allocateDirect(idxCount * 2)
                .order(ByteOrder.nativeOrder()).asShortBuffer();
        idxBuf.put(indices);
        idxBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
        GLES20.glBufferData(GLES20.GL_ELEMENT_ARRAY_BUFFER, idxCount * 2, idxBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);

        int[] texIds = new int[1];
        GLES20.glGenTextures(1, texIds, 0);
        texId = texIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        texData.position(0);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                HIST_W, HIST_H, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        int[] artIds = new int[1];
        GLES20.glGenTextures(1, artIds, 0);
        artTex = artIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 1, 1, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                ByteBuffer.allocateDirect(4));
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        // FX framebuffer texture (AVS/MilkDrop): reallocated (glTexImage2D)
        // when the engine frame size changes, sub-imaged otherwise.
        int[] fxIds = new int[1];
        GLES20.glGenTextures(1, fxIds, 0);
        fxTexId = fxIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 1, 1, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                ByteBuffer.allocateDirect(RGBA_CHANNELS));
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        fxTexW = 0;
        fxTexH = 0;

        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        viewW = width;
        viewH = height;
        artQuadDirty = true;
        GLES20.glViewport(0, 0, width, height);
    }

    private void buildStops(int style) {
        int[] pal = PALETTES[style % PALETTES.length];
        for (int s = 0; s < 3; s++) {
            stops[s][0] = ((pal[s] >> 16) & 0xFF) / 255f;
            stops[s][1] = ((pal[s] >> 8) & 0xFF) / 255f;
            stops[s][2] = (pal[s] & 0xFF) / 255f;
        }
        for (int i = 0; i < 256; i++) {
            gradient(i / 255f, grad);
            lut[i * 4] = (byte) (grad[0] * 255f);
            lut[i * 4 + 1] = (byte) (grad[1] * 255f);
            lut[i * 4 + 2] = (byte) (grad[2] * 255f);
            lut[i * 4 + 3] = (byte) 0xFF;
        }
    }

    private void gradient(float t, float[] out) {
        float c = t < 0f ? 0f : t > 1f ? 1f : t;
        float[] a;
        float[] b;
        float f;
        if (c < 0.5f) {
            a = stops[0];
            b = stops[1];
            f = c * 2f;
        } else {
            a = stops[1];
            b = stops[2];
            f = (c - 0.5f) * 2f;
        }
        out[0] = a[0] + (b[0] - a[0]) * f;
        out[1] = a[1] + (b[1] - a[1]) * f;
        out[2] = a[2] + (b[2] - a[2]) * f;
    }

    private void pushHist(float[] levels) {
        int col = (int) (histCount % HIST_W);
        for (int f = 0; f < BARS; f++) {
            hist[f * HIST_W + col] = levels[f];
        }
        histCount++;
    }

    private float histAt(int freq, long frame) {
        if (frame < 0) {
            return 0f;
        }
        int col = (int) (frame % HIST_W);
        return hist[freq * HIST_W + col];
    }

    private void rebuildTex() {
        int startCol = (int) (histCount % HIST_W);
        for (int f = 0; f < HIST_H; f++) {
            int srcCol = startCol;
            for (int t = 0; t < HIST_W; t++) {
                if (srcCol >= HIST_W) {
                    srcCol -= HIST_W;
                }
                float lvl = f < BARS ? hist[f * HIST_W + srcCol] : 0f;
                int idx = (int) (clamp01(lvl) * LEVEL_STEP_MAX);
                if (tinyLutActive) {
                    idx = tinyRestore[idx] & 0xFF;
                }
                int o = (f * HIST_W + t) * 4;
                texArr[o] = lut[idx * 4];
                texArr[o + 1] = lut[idx * 4 + 1];
                texArr[o + 2] = lut[idx * 4 + 2];
                texArr[o + 3] = lut[idx * 4 + 3];
                srcCol++;
            }
        }
        texData.clear();
        texData.put(texArr);
        texData.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, HIST_W, HIST_H,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private static float clamp01(float v) {
        return v < 0f ? 0f : v > 1f ? 1f : v;
    }

    /** Sets the artwork bitmap shown dimmed behind the overlay. */
    public void setArtwork(android.graphics.Bitmap bitmap) {
        pendingArtwork = bitmap;
        if (bitmap == null) {
            artTexReady = false;
        }
    }

    private void uploadArtworkIfPending() {
        android.graphics.Bitmap bmp = pendingArtwork;
        if (bmp == null) {
            return;
        }
        pendingArtwork = null;
        // GL textures sample v=0 at the first uploaded row (bitmap top), so
        // an unflipped bitmap renders upside down on the quad. Upload a
        // vertically flipped copy (one-time, artwork-sized).
        android.graphics.Matrix flip = new android.graphics.Matrix();
        flip.postScale(1f, -1f);
        android.graphics.Bitmap flipped = android.graphics.Bitmap.createBitmap(
                bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), flip, false);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        android.opengl.GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, flipped, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        if (flipped != bmp) {
            flipped.recycle();
        }
        artBmpW = bmp.getWidth();
        artBmpH = bmp.getHeight();
        artTexReady = true;
        artQuadDirty = true;
    }

    /** Rebuilds the artwork quad UVs as a center-crop (cover) of the bitmap
     *  into the current surface aspect, matching ImageView centerCrop. */
    private void updateArtworkQuad() {
        if (artBmpW <= 0 || artBmpH <= 0 || viewW <= 0 || viewH <= 0) {
            return;
        }
        float surfaceAspect = (float) viewW / viewH;
        float bitmapAspect = (float) artBmpW / artBmpH;
        float u0 = 0f;
        float v0 = 0f;
        float u1 = 1f;
        float v1 = 1f;
        if (surfaceAspect > bitmapAspect) {
            float visible = bitmapAspect / surfaceAspect;
            v0 = (1f - visible) / 2f;
            v1 = 1f - v0;
        } else {
            float visible = surfaceAspect / bitmapAspect;
            u0 = (1f - visible) / 2f;
            u1 = 1f - u0;
        }
        float[] quad = {
                -1f, -1f, u0, v0,
                1f, -1f, u1, v0,
                1f, 1f, u1, v1,
                -1f, -1f, u0, v0,
                1f, 1f, u1, v1,
                -1f, 1f, u0, v1};
        java.nio.FloatBuffer quadBuf = java.nio.ByteBuffer
                .allocateDirect(quad.length * 4)
                .order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer();
        quadBuf.put(quad);
        quadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, artVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4,
                quadBuf, GLES20.GL_DYNAMIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        artQuadDirty = false;
    }

    void drawArtworkBackground() {
        if (!transparent || !artTexReady || progTex == 0 || aPosT < 0) {
            return;
        }
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.32f);
        if (artQuadDirty) {
            updateArtworkQuad();
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, artVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    /**
     * True when nothing needs redrawing: playback is stopped/paused,
     * the spectrum tap is stale and the smoothed levels have decayed
     * to silence. Mode/style changes and pending artwork force a
     * frame so the UI stays responsive while paused.
     */
    public boolean isIdle() {
        if (pendingArtwork != null) {
            return false;
        }
        VizMode current = VizMode.byId(settings.mode);
        if (drawnMode != current.id || drawnStyle != settings.styleOf(current)) {
            return false;
        }
        // No PlaybackService.isPlaying() here: ExoPlayer may only be
        // touched on the application thread, and this runs on viz-gl.
        // Tap freshness is enough: while playing it updates every hop.
        long upd = PlaybackService.spectrumUpdatedMs();
        boolean stale = upd == 0
                || SystemClock.elapsedRealtime() - upd > 700;
        return stale && lastMaxSmooth < 0.02f;
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        VizMode vizMode = VizMode.byId(settings.mode);
        int styleParam = settings.styleOf(vizMode);
        boolean histTextureMode = vizMode == VizMode.SPECTRO
                || vizMode == VizMode.TINYPRINT;
        boolean textureMode = histTextureMode
                || vizMode == VizMode.AVS || vizMode == VizMode.MILK;
        if (vizMode == VizMode.TINYPRINT) {
            if (!tinyLutActive) {
                buildTinyLut();
                tinyLutActive = true;
            }
        } else {
            if (tinyLutActive) {
                tinyLutActive = false;
                lastTheme = -1;
            }
            if (styleParam != lastTheme) {
                buildStops(styleParam);
                lastTheme = styleParam;
            }
        }
        if (transparent) {
            GLES20.glClearColor(0f, 0f, 0f, 0f);
        } else if (vizMode.isClassic()) {
            GLES20.glClearColor(0f, 0f, 0f, 1f);
        } else {
            GLES20.glClearColor(stops[0][0], stops[0][1], stops[0][2], 1f);
        }
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        if (textureMode) {
            if (progTex == 0) {
                return;
            }
        } else if (progColor == 0) {
            return;
        }
        source.fillLevels(target);
        long upd = PlaybackService.spectrumUpdatedMs();
        if (upd > 0 && upd != lastHistUpd) {
            pushHist(target);
            lastHistUpd = upd;
            if (histTextureMode) {
                rebuildTex();
            }
        }
        float maxSmooth = 0f;
        for (int i = 0; i < BARS; i++) {
            smooth[i] += (target[i] > smooth[i] ? 0.45f : 0.16f)
                    * (target[i] - smooth[i]);
            if (smooth[i] > maxSmooth) {
                maxSmooth = smooth[i];
            }
            if (target[i] > peaks[i]) {
                peaks[i] = target[i];
            } else {
                peaks[i] *= 0.985f;
            }
        }
        lastMaxSmooth = maxSmooth;
        if (isIdle()) {
            drawnMode = vizMode.id;
            drawnStyle = styleParam;
            return;
        }
        uploadArtworkIfPending();
        if (!textureMode) {
            drawArtworkBackground();
        }
        drawnMode = vizMode.id;
        drawnStyle = styleParam;
        vizMode.draw(this);
    }

    void drawColored(int vi, int indexCount) {
        drawColored(vi, indexCount, false);
    }

    void drawColored(int vi, int indexCount, boolean soft) {
        buffer.position(0);
        buffer.put(verts, 0, vi);
        buffer.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        int bytes = vi * 4;
        if (bytes <= vboCapacity) {
            GLES20.glBufferSubData(GLES20.GL_ARRAY_BUFFER, 0, bytes, buffer);
        } else {
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, bytes, buffer,
                    GLES20.GL_DYNAMIC_DRAW);
            vboCapacity = bytes;
        }
        int stride = STRIDE * 4;
        GLES20.glEnableVertexAttribArray(aPosC);
        GLES20.glVertexAttribPointer(aPosC, 2, GLES20.GL_FLOAT, false, stride, 0);
        GLES20.glEnableVertexAttribArray(aColC);
        GLES20.glVertexAttribPointer(aColC, 4, GLES20.GL_FLOAT, false, stride, 8);
        if (aUvC >= 0) {
            GLES20.glEnableVertexAttribArray(aUvC);
            GLES20.glVertexAttribPointer(aUvC, 2, GLES20.GL_FLOAT, false, stride, 24);
        }
        GLES20.glUseProgram(progColor);
        if (uSoftLoc >= 0) {
            GLES20.glUniform1f(uSoftLoc, soft ? 1f : 0f);
        }
        if (indexCount > 0) {
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
            GLES20.glDrawElements(GLES20.GL_TRIANGLES, indexCount,
                    GLES20.GL_UNSIGNED_SHORT, 0);
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);
        } else {
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vi / STRIDE);
        }
        GLES20.glDisableVertexAttribArray(aPosC);
        GLES20.glDisableVertexAttribArray(aColC);
        if (aUvC >= 0) {
            GLES20.glDisableVertexAttribArray(aUvC);
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glUseProgram(0);
    }

    private int quad(int vi, float x0, float y0, float x1, float y1,
                     float r0, float g0, float b0, float a0,
                     float r1, float g1, float b1, float a1) {
        verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 1f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++] = 1f; verts[vi++] = 1f;
        verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++]= 1f; verts[vi++] = 1f;
        verts[vi++] = x0; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++] = 0f; verts[vi++] = 1f;
        return vi;
    }

    void drawBars() {
        float x0All = -0.94f;
        float step = 1.88f / BARS;
        float baseY = -0.78f;
        float maxH = 1.42f;
        int vi = 0;
        for (int i = 0; i < BARS; i++) {
            float h = Math.max(smooth[i] * maxH, 0.012f);
            float x0 = x0All + i * step + step * 0.09f;
            float x1 = x0All + (i + 1) * step - step * 0.09f;
            float mix = smooth[i] * 0.55f;
            float tr = colHigh[0] * (1 - mix) + 1f * mix;
            float tg = colHigh[1] * (1 - mix) + 1f * mix;
            float tb = colHigh[2] * (1 - mix) + 1f * mix;
            vi = quad(vi, x0, baseY, x1, baseY + h,
                    colLow[0], colLow[1], colLow[2], 1f, tr, tg, tb, 1f);
            float ra = 0.05f + smooth[i] * 0.25f;
            vi = quad(vi, x0, baseY - h * 0.38f, x1, baseY,
                    colLow[0], colLow[1], colLow[2], ra, tr, tg, tb, ra);
            float py = baseY + peaks[i] * maxH;
            vi = quad(vi, x0, py, x1, py + 0.014f,
                    1f, 1f, 1f, 0.85f, 1f, 1f, 1f, 0.85f);
        }
        drawColored(vi, -1);
    }

    void drawFlame() {
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = lastFlameMs == 0 ? 0.016f
                : Math.min((nowMs - lastFlameMs) / 1000f, 0.05f);
        lastFlameMs = nowMs;
        float baseY = -0.78f;
        float maxH = 1.42f;
        float step = 1.88f / BARS;
        // Spawn from bar tops, rate proportional to level.
        for (int i = 0; i < BARS; i++) {
            emitAcc[i] += smooth[i] * dt * 7f;
            while (emitAcc[i] >= 1f && flameAlive < FLAME_MAX) {
                emitAcc[i] -= 1f;
                int p = flameAlive++;
                float cx = -0.94f + (i + 0.5f) * step;
                float top = baseY + smooth[i] * maxH;
                fX[p] = cx + (flameRand.nextFloat() - 0.5f) * step * 0.7f;
                fY[p] = top;
                fVx[p] = (flameRand.nextFloat() - 0.5f) * 0.06f;
                fVy[p] = 0.38f + flameRand.nextFloat() * 0.30f + smooth[i] * 0.25f;
                fMaxLife[p] = 0.55f + flameRand.nextFloat() * 0.85f;
                fLife[p] = fMaxLife[p];
                fSize[p] = 0.013f + flameRand.nextFloat() * 0.017f;
            }
            if (emitAcc[i] > 4f) {
                emitAcc[i] = 4f;
            }
        }
        // Simulate: rise, buoyant acceleration, sinusoidal wander, drag.
        for (int p = flameAlive - 1; p >= 0; p--) {
            fLife[p] -= dt;
            if (fLife[p] <= 0f) {
                int last = --flameAlive;
                fX[p] = fX[last];
                fY[p] = fY[last];
                fVx[p] = fVx[last];
                fVy[p] = fVy[last];
                fLife[p] = fLife[last];
                fMaxLife[p] = fMaxLife[last];
                fSize[p] = fSize[last];
                continue;
            }
            fVy[p] += 0.55f * dt;
            fVx[p] += (float) Math.sin(nowMs * 0.004 + p * 1.7) * 0.35f * dt;
            fVx[p] *= Math.max(0f, 1f - 1.8f * dt);
            fX[p] += fVx[p] * dt;
            fY[p] += fVy[p] * dt;
        }
        int vi = 0;
        // Dim bars under the flames for structure.
        for (int i = 0; i < BARS; i++) {
            float h = Math.max(smooth[i] * maxH, 0.012f);
            float x0 = -0.94f + i * step + step * 0.09f;
            float x1 = -0.94f + (i + 1) * step - step * 0.09f;
            vi = quad(vi, x0, baseY, x1, baseY + h,
                    colLow[0], colLow[1], colLow[2], 0.35f,
                    colHigh[0], colHigh[1], colHigh[2], 0.35f);
        }
        drawColored(vi, -1);
        vi = 0;
        float aspect = viewW > 0 ? (float) viewH / viewW : 1f;
        // Particles: glow pass, then core pass. Fire ramp by age:
        // white -> yellow -> orange -> deep red.
        for (int pass = 0; pass < 2; pass++) {
            float scalePass = pass == 0 ? 2.0f : 1f;
            float alphaPass = pass == 0 ? 0.10f : 0.95f;
            for (int p = 0; p < flameAlive; p++) {
                float ageFrac = 1f - fLife[p] / fMaxLife[p];
                float lifeCurve = (float) Math.sin(Math.PI * clamp01(ageFrac * 1.05f));
                float sizeGrow = (float) Math.pow(Math.sin(Math.PI
                        * clamp01(ageFrac * 1.1f)), 0.7);
                float s = fSize[p] * (0.4f + sizeGrow) * scalePass;
                float r;
                float g;
                float b;
                if (ageFrac < 0.35f) {
                    float t = ageFrac / 0.35f;
                    r = 1f;
                    g = 0.96f - 0.18f * t;
                    b = 0.85f - 0.60f * t;
                } else if (ageFrac < 0.7f) {
                    float t = (ageFrac - 0.35f) / 0.35f;
                    r = 1f;
                    g = 0.78f - 0.36f * t;
                    b = 0.25f - 0.17f * t;
                } else {
                    float t = (ageFrac - 0.7f) / 0.3f;
                    r = 1f - 0.45f * t;
                    g = 0.42f - 0.34f * t;
                    b = 0.08f - 0.06f * t;
                }
                float a = alphaPass * lifeCurve;
                float sx = s * aspect;
                vi = quad(vi, fX[p] - sx, fY[p] - s, fX[p] + sx, fY[p] + s,
                        r, g, b, a, r, g, b, a);
            }
        }
        drawColored(vi, -1, true);
    }

    void drawCurve() {
        int sub = 4;
        int pts = (BARS - 1) * sub + 1;
        for (int i = 0; i < pts; i++) {
            float pos = i / (float) sub;
            int idx = (int) pos;
            float frac = pos - idx;
            float p0 = smooth[Math.max(idx - 1, 0)];
            float p1 = smooth[idx];
            float p2 = smooth[Math.min(idx + 1, BARS - 1)];
            float p3 = smooth[Math.min(idx + 2, BARS - 1)];
            float v = 0.5f * (2 * p1 + (-p0 + p2) * frac
                    + (2 * p0 - 5 * p1 + 4 * p2 - p3) * frac * frac
                    + (-p0 + 3 * p1 - 3 * p2 + p3) * frac * frac * frac);
            curvePts[i] = clamp01(v);
        }
        float baseY = -0.78f;
        float maxH = 1.42f;
        gradient(0f, gradB);
        float botR = gradB[0] * 0.7f;
        float botG = gradB[1] * 0.7f;
        float botB = gradB[2] * 0.7f;
        int vi = 0;
        for (int i = 0; i < pts - 1; i++) {
            float x0 = -0.94f + 1.88f * i / (pts - 1);
            float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
            float h1 = curvePts[i + 1];
            gradient(h1, grad);
            vi = quad(vi, x0, baseY, x1, baseY + h1 * maxH,
                    botR, botG, botB, 1f,
                    grad[0], grad[1], grad[2], 1f);
        }
        for (int i = 0; i < pts - 1; i++) {
            float x0 = -0.94f + 1.88f * i / (pts - 1);
            float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
            float y0 = baseY + curvePts[i] * maxH;
            float y1 = baseY + curvePts[i + 1] * maxH;
            gradient(curvePts[i], grad);
            float r0 = grad[0] + (1f - grad[0]) * 0.5f;
            float g0 = grad[1] + (1f - grad[1]) * 0.5f;
            float b0 = grad[2] + (1f - grad[2]) * 0.5f;
            gradient(curvePts[i + 1], grad);
            float r1 = grad[0] + (1f - grad[0]) * 0.5f;
            float g1 = grad[1] + (1f - grad[1]) * 0.5f;
            float b1 = grad[2] + (1f - grad[2]) * 0.5f;
            vi = quad(vi, x0, y0 - 0.005f, x1, y1 + 0.005f,
                    r0, g0, b0, 0.85f, r1, g1, b1, 0.85f);
        }
        drawColored(vi, -1);
    }

    void drawSpectro() {
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    void drawWaterfall() {
        int vi = 0;
        for (int k = 0; k < FALL_K; k++) {
            long frame = histCount - 1 - k;
            float yOff = k * 0.0175f;
            float xOff = k * 0.010f;
            float sc = 1f - k * 0.005f;
            for (int f = 0; f < BARS; f++) {
                float lvl = histAt(f, frame);
                gradient(lvl, grad);
                verts[vi++] = -0.92f + (f / (float) (BARS - 1)) * 1.72f + xOff;
                verts[vi++] = -0.82f + yOff + lvl * 1.15f * sc;
                verts[vi++] = grad[0];
                verts[vi++] = grad[1];
                verts[vi++] = grad[2];
                verts[vi++] = 0.92f;
                verts[vi++] = 0f;
                verts[vi++] = 0f;
            }
        }
        drawColored(vi, waterfallIndexCount);
    }

    void drawWaveform() {
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int n = 1024;
        float midY = 0.02f;
        int vi = 0;
        vi = quad(vi, -0.96f, midY - 0.0025f, 0.96f, midY + 0.0025f,
                1f, 1f, 1f, 0.18f, 1f, 1f, 1f, 0.18f);
        for (int pass = 0; pass < 2; pass++) {
            float thick = pass == 0 ? 0.020f : 0.0075f;
            float alpha = pass == 0 ? 0.16f : 0.95f;
            for (int i = 0; i < n - 1; i++) {
                float x0 = -0.96f + 1.92f * i / (n - 1);
                float x1 = -0.96f + 1.92f * (i + 1) / (n - 1);
                float s0 = clamp01(Math.abs(waveScratch[2 * i]));
                float s1 = clamp01(Math.abs(waveScratch[2 * i + 2]));
                float y0 = midY + clampUnit(waveScratch[2 * i]) * 0.66f;
                float y1 = midY + clampUnit(waveScratch[2 * i + 2]) * 0.66f;
                gradient(s0, grad);
                float r0 = grad[0], g0 = grad[1], b0 = grad[2];
                gradient(s1, grad);
                vi = quad(vi, x0, y0 - thick, x1, y1 + thick,
                        r0, g0, b0, alpha, grad[0], grad[1], grad[2], alpha);
            }
        }
        drawColored(vi, -1);
    }

    private static float clampUnit(float v) {
        return v < -1f ? -1f : v > 1f ? 1f : v;
    }

    private int palQuad(int vi, float x0, float y0, float x1, float y1, int palIdx) {
        int rgb = WINAMP_PALETTE[Math.max(0, Math.min(WINAMP_PALETTE.length - 1, palIdx))];
        float r = ((rgb >> 16) & 0xFF) / 255f;
        float g = ((rgb >> 8) & 0xFF) / 255f;
        float b = (rgb & 0xFF) / 255f;
        return quad(vi, x0, y0, x1, y1, r, g, b, 1f, r, g, b, 1f);
    }

    private int drawClassicBackground(int vi) {
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        if (!transparent) {
            vi = palQuad(vi, CLASSIC_X0, CLASSIC_BASE_Y,
                    CLASSIC_X0 + CLASSIC_W, CLASSIC_BASE_Y + CLASSIC_H, 0);
        }
        for (int row = 0; row < CLASSIC_ROWS; row += 2) {
            for (int col = 0; col < CLASSIC_COLS; col += 2) {
                float x0 = CLASSIC_X0 + col * cw;
                float y0 = CLASSIC_BASE_Y + row * chf;
                vi = palQuad(vi, x0, y0, x0 + cw, y0 + chf, 1);
            }
        }
        return vi;
    }

    private float classicDtScale() {
        long nowMs = System.nanoTime() / 1_000_000L;
        if (lastClassicMs == 0) {
            lastClassicMs = nowMs;
            return 1f;
        }
        float s = (nowMs - lastClassicMs) / 16.6667f;
        lastClassicMs = nowMs;
        return s < 0f ? 0f : Math.min(s, 4f);
    }

    private static int classicCellIndex(int baseStyle, int row, int v) {
        int idx;
        if (baseStyle == 1) {
            idx = WINAMP_PALETTE_FIRE_TOP + (v - 1 - row);
        } else if (baseStyle == 2) {
            idx = WINAMP_PALETTE_SPEC_BOTTOM - v;
        } else {
            idx = WINAMP_PALETTE_SPEC_BOTTOM - row;
        }
        return Math.max(0, Math.min(WINAMP_PALETTE.length - 1, idx));
    }

    void drawWinampSpec() {
        int style = settings.styleOf(VizMode.WINAMP_SPEC);
        boolean full = style >= 3;
        int baseStyle = style % 3;
        if (full != classicWasFull) {
            Arrays.fill(classicBarPos, 0);
            Arrays.fill(classicPeakPos, 0);
            Arrays.fill(classicPeakVel, 0f);
            classicWasFull = full;
        }
        float scale = classicDtScale();
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        int bars = full ? BARS : CLASSIC_GROUPS;
        int vi = drawClassicBackground(0);
        for (int i = 0; i < bars; i++) {
            int vRaw;
            if (full) {
                vRaw = Math.round(clamp01(target[i]) * (CLASSIC_ROWS - 1));
            } else {
                int lo = i * BARS / CLASSIC_GROUPS;
                int hi = (i + 1) * BARS / CLASSIC_GROUPS;
                float sum = 0f;
                for (int b = lo; b < hi; b++) {
                    sum += target[b];
                }
                float avg = hi > lo ? sum / (hi - lo) : 0f;
                vRaw = Math.round(clamp01(avg) * (CLASSIC_ROWS - 1));
            }
            if (vRaw < 0) {
                vRaw = 0;
            } else if (vRaw > CLASSIC_ROWS - 1) {
                vRaw = CLASSIC_ROWS - 1;
            }
            int pos = classicBarPos[i];
            if ((vRaw << 4) < pos) {
                pos -= (int) (CLASSIC_FALLOFF * scale);
                if (pos < 0) {
                    pos = 0;
                }
            } else {
                pos = vRaw << 4;
            }
            classicBarPos[i] = pos;
            int v = pos >> 4;
            if (v > CLASSIC_ROWS - 1) {
                v = CLASSIC_ROWS - 1;
            }
            int peak = classicPeakPos[i];
            float vel = classicPeakVel[i];
            if (v * 256 >= peak) {
                peak = v * 256;
                vel = CLASSIC_PEAK_VELOCITY;
            }
            float x0;
            float x1;
            if (full) {
                float step = CLASSIC_W / BARS;
                x0 = CLASSIC_X0 + i * step;
                x1 = x0 + step;
            } else {
                int col0 = i * CLASSIC_GROUP_WIDTH;
                x0 = CLASSIC_X0 + col0 * cw;
                x1 = CLASSIC_X0 + (col0 + CLASSIC_GROUP_WIDTH - 1) * cw;
            }
            for (int row = 0; row < v; row++) {
                float y0 = CLASSIC_BASE_Y + row * chf;
                vi = palQuad(vi, x0, y0, x1, y0 + chf,
                        classicCellIndex(baseStyle, row, v));
            }
            int peakRow = peak >> 8;
            if (peakRow >= 0 && peakRow <= CLASSIC_ROWS - 1) {
                float py = CLASSIC_BASE_Y + peakRow * chf;
                vi = palQuad(vi, x0, py, x1, py + chf, WINAMP_PALETTE_PEAK);
            }
            peak -= (int) (vel * scale);
            vel *= (float) Math.pow(CLASSIC_PEAK_FALLOFF, scale);
            if (peak < 0) {
                peak = 0;
            }
            classicPeakPos[i] = peak;
            classicPeakVel[i] = vel;
        }
        drawColored(vi, -1);
    }

    void drawWinampScope() {
        int vi = drawClassicBackground(0);
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int style = settings.styleOf(VizMode.WINAMP_SCOPE) % 3;
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        int lastV = -1;
        for (int i = 0; i < CLASSIC_SCOPE_POINTS; i++) {
            int idx = (int) ((long) i * waveScratch.length / CLASSIC_SCOPE_POINTS);
            float s = idx < waveScratch.length ? waveScratch[idx] : 0f;
            int b = Math.round(clampUnit(s) * CLASSIC_WAVE_FULL_SCALE);
            if (b < -CLASSIC_WAVE_FULL_SCALE) {
                b = -CLASSIC_WAVE_FULL_SCALE;
            } else if (b > CLASSIC_WAVE_FULL_SCALE - 1) {
                b = CLASSIC_WAVE_FULL_SCALE - 1;
            }
            int v = b + CLASSIC_ROWS / 2;
            if (v < 0) {
                v = 0;
            } else if (v > CLASSIC_ROWS - 1) {
                v = CLASSIC_ROWS - 1;
            }
            int cIdx = WINAMP_PALETTE_OSC_BASE
                    + Math.abs(v / 2 - CLASSIC_ROWS / 4);
            float x0 = CLASSIC_X0 + i * cw;
            float x1 = x0 + cw;
            if (style == 0 || lastV < 0) {
                float y0 = CLASSIC_BASE_Y + v * chf;
                vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
            } else if (style == 1) {
                int lo = Math.min(lastV, v);
                int hi = Math.max(lastV, v);
                for (int r = lo; r <= hi; r++) {
                    float y0 = CLASSIC_BASE_Y + r * chf;
                    vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
                }
            } else {
                int lo = v >= CLASSIC_ROWS / 2 ? CLASSIC_ROWS / 2 : v;
                int hi = v >= CLASSIC_ROWS / 2 ? v : CLASSIC_ROWS / 2 - 1;
                for (int r = lo; r <= hi; r++) {
                    float y0 = CLASSIC_BASE_Y + r * chf;
                    vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
                }
            }
            lastV = v;
        }
        drawColored(vi, -1);
    }

    private void buildTinyLut() {
        for (int i = 0; i < 256; i++) {
            float r;
            float g;
            float b;
            if (i == 0) {
                r = 0f;
                g = 0f;
                b = 0f;
            } else if (i > 240) {
                r = 1f;
                g = 1f;
                b = 1f;
            } else {
                int seg = Math.min((i - 1) / 60, TINY_PRINT_STOPS.length - 2);
                float f = (i - 1 - seg * 60) / 60f;
                int[] a = TINY_PRINT_STOPS[seg];
                int[] c = TINY_PRINT_STOPS[seg + 1];
                r = (a[0] + (c[0] - a[0]) * f) / 255f;
                g = (a[1] + (c[1] - a[1]) * f) / 255f;
                b = (a[2] + (c[2] - a[2]) * f) / 255f;
            }
            lut[i * 4] = (byte) (r * 255f);
            lut[i * 4 + 1] = (byte) (g * 255f);
            lut[i * 4 + 2] = (byte) (b * 255f);
            lut[i * 4 + 3] = (byte) 0xFF;
            float restored = (float) Math.pow(i / LEVEL_STEP_MAX,
                    LEVEL_RESTORE_EXP);
            tinyRestore[i] = (byte) Math.round(restored * LEVEL_STEP_MAX);
        }
    }

    private static float tinyStop(int[][] stops, float t, int ch) {
        float c = clamp01(t) * (stops.length - 1);
        int i = Math.min((int) c, stops.length - 2);
        float f = c - i;
        return (stops[i][ch] + (stops[i + 1][ch] - stops[i][ch]) * f) / 255f;
    }

    void drawTinyPrint() {
        drawSpectro();
    }

    void drawTinyCombo() {
        float scale = classicDtScale();
        float step = CLASSIC_W / TINY_COLUMNS;
        float botR = tinyStop(TINY_ANALYZER_STOPS, 0f, 0);
        float botG = tinyStop(TINY_ANALYZER_STOPS, 0f, 1);
        float botB = tinyStop(TINY_ANALYZER_STOPS, 0f, 2);
        int vi = 0;
        for (int col = 0; col < TINY_COLUMNS; col++) {
            float frac = TINY_COLUMNS > 1 ? col / (float) (TINY_COLUMNS - 1) : 0f;
            float bandPos = frac * (BARS - 1);
            int b0 = (int) bandPos;
            int b1 = Math.min(b0 + 1, BARS - 1);
            float bf = bandPos - b0;
            float level = target[b0] * (1f - bf) + target[b1] * bf;
            float linear = (float) Math.pow(clamp01(level),
                    LEVEL_RESTORE_EXP);
            float tilt = 0.5f + 5f * frac;
            float hNorm = clamp01(linear * 255f * tilt / 127f);
            float fallen = Math.max(hNorm,
                    tinyBarPos[col] - TINY_FALLOFF_STEP * scale);
            tinyBarPos[col] = fallen;
            tinyPeakTimer[col] = Math.min(255f,
                    tinyPeakTimer[col] + TINY_PEAK_TIMER_RATE * scale);
            float peak2 = tinyPeak[col];
            if (peak2 < tinyPeakTimer[col] / 32f) {
                peak2 = 0f;
            } else {
                peak2 -= (tinyPeakTimer[col] / 32f) * scale;
            }
            float lUnits = fallen * 127f;
            if (lUnits * 2 > peak2) {
                tinyPeakTimer[col] = 0f;
                peak2 = lUnits * 2;
            }
            tinyPeak[col] = peak2;
            float x0 = CLASSIC_X0 + col * step;
            float x1 = x0 + step * 0.9f;
            float topR = tinyStop(TINY_ANALYZER_STOPS, fallen, 0);
            float topG = tinyStop(TINY_ANALYZER_STOPS, fallen, 1);
            float topB = tinyStop(TINY_ANALYZER_STOPS, fallen, 2);
            vi = quad(vi, x0, CLASSIC_BASE_Y, x1,
                    CLASSIC_BASE_Y + fallen * CLASSIC_H,
                    botR, botG, botB, 1f, topR, topG, topB, 1f);
            float peakNorm = (peak2 / 2f) / 127f;
            if (peakNorm >= fallen && peakNorm <= 1f) {
                float py = CLASSIC_BASE_Y + peakNorm * CLASSIC_H;
                vi = quad(vi, x0, py, x1, py + 0.012f,
                        1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f);
            }
        }
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        float centerY = CLASSIC_BASE_Y + CLASSIC_H * 0.5f;
        float amp = CLASSIC_H * TINY_SCOPE_FRACTION * 0.5f;
        int points = TINY_COLUMNS * 2;
        float prevX = CLASSIC_X0;
        float prevY = centerY;
        boolean first = true;
        for (int i = 0; i < points; i++) {
            float fx = CLASSIC_X0 + CLASSIC_W * i / (float) (points - 1);
            int idx = (int) ((long) i * waveScratch.length / points);
            float s = idx < waveScratch.length ? clampUnit(waveScratch[idx]) : 0f;
            float y = centerY + s * amp;
            if (!first) {
                float y0 = Math.min(prevY, y) - 0.004f;
                float y1 = Math.max(prevY, y) + 0.004f;
                vi = quad(vi, prevX, y0, fx, y1,
                        1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f);
            }
            prevX = fx;
            prevY = y;
            first = false;
        }
        drawColored(vi, -1);
    }

    private void ensureAvsEngine() {
        if (avsEngine != null) {
            return;
        }
        avsEngine = new AvsEngine();
        avsEngine.loadPresetDir(new File(
                Environment.getExternalStorageDirectory(), AVS_PRESET_DIR));
        lastAvsPreset = 0;
        avsEngine.loadPreset(lastAvsPreset);
        lastAvsCycleMs = SystemClock.elapsedRealtime();
    }

    private void ensureMilkEngine() {
        if (milkEngine != null) {
            return;
        }
        milkEngine = new MilkEngine();
        milkEngine.loadPresetDir(new File(
                Environment.getExternalStorageDirectory(), MILK_PRESET_DIR));
    }

    void drawAvs() {
        ensureAvsEngine();
        if (avsEngine.presetCount() > 1) {
            long now = SystemClock.elapsedRealtime();
            if (now - lastAvsCycleMs >= FX_PRESET_CYCLE_MS) {
                lastAvsCycleMs = now;
                lastAvsPreset = (lastAvsPreset + 1) % avsEngine.presetCount();
                avsEngine.loadPreset(lastAvsPreset);
            }
        }
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int[] frame = avsEngine.frame(target, waveScratch);
        uploadFxTexture(frame, avsEngine.width(), avsEngine.height());
        drawFxTexture();
    }

    void drawMilk() {
        ensureMilkEngine();
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int[] frame = milkEngine.frame(target, waveScratch);
        uploadFxTexture(frame, milkEngine.width(), milkEngine.height());
        drawFxTexture();
    }

    private void uploadFxTexture(int[] argb, int w, int h) {
        int pixels = Math.min(argb.length, w * h);
        for (int i = 0; i < pixels; i++) {
            int c = argb[i];
            int o = i * RGBA_CHANNELS;
            fxArr[o] = (byte) ((c >> 16) & 0xFF);
            fxArr[o + 1] = (byte) ((c >> 8) & 0xFF);
            fxArr[o + 2] = (byte) (c & 0xFF);
            fxArr[o + 3] = (byte) 0xFF;
        }
        int bytes = pixels * RGBA_CHANNELS;
        fxTexData.clear();
        fxTexData.put(fxArr, 0, bytes);
        fxTexData.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        if (w != fxTexW || h != fxTexH) {
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                    w, h, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, fxTexData);
            fxTexW = w;
            fxTexH = h;
        } else {
            GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, w, h,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, fxTexData);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private void drawFxTexture() {
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, fxVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    void drawVu() {
        long upd = PlaybackService.vuUpdatedMs();
        boolean fresh = upd > 0 && SystemClock.elapsedRealtime() - upd < 600;
        if (fresh) {
            PlaybackService.copyVuDb(vuTarget);
        } else {
            Arrays.fill(vuTarget, -60f);
        }
        for (int ch = 0; ch < 2; ch++) {
            float tRms = vuTarget[2 + ch];
            float tPeak = vuTarget[ch];
            vuDispRms[ch] += (tRms > vuDispRms[ch] ? 0.5f : 0.08f)
                    * (tRms - vuDispRms[ch]);
            vuDispPeak[ch] = Math.max(tPeak, vuDispPeak[ch] - 0.5f);
        }
        int vi = 0;
        vi = drawMeter(vi, 0.20f, vuDispPeak[0], vuDispRms[0]);
        vi = drawMeter(vi, -0.16f, vuDispPeak[1], vuDispRms[1]);
        drawColored(vi, -1);
    }

    private int drawMeter(int vi, float centerY, float peakDb, float rmsDb) {
        float x0 = -0.92f;
        float x1 = 0.45f;
        float h = 0.17f;
        float y0 = centerY - h / 2;
        float y1 = centerY + h / 2;
        vi = quad(vi, x0, y0, x1, y1,
                0.07f, 0.07f, 0.07f, 1f, 0.07f, 0.07f, 0.07f, 1f);
        int segs = 28;
        float rmsFrac = clamp01((rmsDb + 60f) / 60f);
        for (int s = 0; s < segs; s++) {
            float segW = (x1 - x0) / segs;
            float sx0 = x0 + s * segW + segW * 0.12f;
            float sx1 = x0 + (s + 1) * segW - segW * 0.12f;
            float dbLow = -60f + 60f * s / segs;
            float[] col = dbLow < -12f ? ZONE_GREEN
                    : dbLow < -3f ? ZONE_YELLOW : ZONE_RED;
            float midFrac = (s + 0.5f) / segs;
            float a = midFrac <= rmsFrac ? 1f : 0.15f;
            vi = quad(vi, sx0, y0 + 0.012f, sx1, y1 - 0.012f,
                    col[0], col[1], col[2], a, col[0], col[1], col[2], a);
        }
        float px = x0 + (x1 - x0) * clamp01((peakDb + 60f) / 60f);
        vi = quad(vi, px - 0.004f, y0 - 0.03f, px + 0.004f, y1 + 0.03f,
                1f, 1f, 1f, 0.95f, 1f, 1f, 1f, 0.95f);
        return vi;
    }
}
