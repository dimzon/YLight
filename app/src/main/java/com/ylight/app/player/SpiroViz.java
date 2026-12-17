package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GPU (shader) port of "justin - spiro" (bundle 74).
 *
 * <p>Persistent frame lives in ping-pong FBO textures. Per frame: custom
 * polar Trans (precomputed subpixel table sampled by GPU fragment shader),
 * then additive 2px SuperScope lines drawn through {@link AvsGl} line quads.</p>
 */
final class SpiroViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 128 * 1024;
    private static final String PRESET = "Winamp 5 Picks/justin - spiro.avs";
    private static final int LM_ADD_2 = 0x00020001;
    private static final int[] COLORS = {0x000D091C, 0x00281500, 0x00002200};

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context ssCtx = new Eel.Context();
    private Eel.Program ssPoint, ssFrame, ssBeat, ssInit;
    private boolean ssInited;
    private int colorPos;

    private final Eel.Context transCtx = new Eel.Context();
    private Eel.Program transProg;
    private boolean transBuilt;

    private final int[] lTex = new int[2], lFbo = new int[2];
    private final int[] transMapX = new int[1], transMapY = new int[1];
    private final LineRaster lineRaster = new LineRaster(true);
    private int cur;
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        ssCtx.globals = globals;
        ssPoint = GeneratedEel.program(PRESET + "|F2|0");
        ssFrame = GeneratedEel.program(PRESET + "|F2|1");
        ssBeat = GeneratedEel.program(PRESET + "|F2|2");
        ssInit = GeneratedEel.program(PRESET + "|F2|3");
        transCtx.globals = globals;
        transProg = GeneratedEel.program(PRESET + "|F0|0");
    }

    boolean isReady() {
        return agl != null && agl.ready() && ssPoint != null && transProg != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(lTex, lFbo);
        transMapX[0] = agl.newTexture();
        transMapY[0] = agl.newTexture();
        cur = 0;
        targetsReady = true;
        return true;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!isReady() || (!targetsReady && !ensureTargets())) {
            return 0;
        }
        AvsCpu.computeWave(wave, wave576);
        boolean beat = beatDetector.update(0f, stereo, wave576, 0L);

        if (!transBuilt) {
            int[] tab = AvsCpu.buildTransTable(transCtx, transProg, false, true, 0);
            agl.uploadTransMaps(transMapX[0], transMapY[0], tab, true);
            transBuilt = true;
        }
        int other = 1 - cur;
        agl.trans(quad, lFbo[other], lTex[cur], transMapX[0], transMapY[0], true, false);
        cur = other;

        lineRaster.clear();
        runSuperScope(beat);
        agl.drawLinesMode(quad, lFbo[cur], lineRaster, LM_ADD_2 & 0xFF, LM_ADD_2);

        frameIndex++;
        return lTex[cur];
    }

    private void runSuperScope(boolean beat) {
        Eel.Context ctx = ssCtx;
        ctx.wave = wave576;
        ctx.set("w", AvsCpu.W);
        ctx.set("h", AvsCpu.H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("time", frameIndex / 60f);
        int color = cycleColor();
        ctx.set("skip", 0f);
        ctx.set("red", ((color >> 16) & 0xFF) / 255f);
        ctx.set("green", ((color >> 8) & 0xFF) / 255f);
        ctx.set("blue", (color & 0xFF) / 255f);
        ctx.set("linesize", (LM_ADD_2 >> 16) & 0xFF);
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
        int n = Math.min((int) ctx.get("n"), MAX_POINTS);
        if (n <= 0) {
            return;
        }
        boolean candraw = false;
        int lx = 0, ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", AvsCpu.waveAt(wave576, frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (ssPoint != null) {
                ssPoint.exec(ctx);
            }
            int px = (int) ((ctx.get("x") + 1f) * AvsCpu.W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * AvsCpu.H * 0.5f);
            if (ctx.get("skip") < 0.00001f && candraw) {
                int r = AvsCpu.makeint(ctx.get("red"));
                int g = AvsCpu.makeint(ctx.get("green"));
                int b = AvsCpu.makeint(ctx.get("blue"));
                int lw = Math.max(1, (int) (ctx.get("linesize") + 0.5f));
                lineRaster.raster(lx, ly, px, py, lw, r / 255f, g / 255f, b / 255f);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    private int cycleColor() {
        colorPos++;
        int cycle = COLORS.length * 64;
        if (colorPos >= cycle) {
            colorPos = 0;
        }
        int p = colorPos / 64;
        int r = colorPos & 63;
        int c1 = COLORS[p];
        int c2 = COLORS[p + 1 < COLORS.length ? p + 1 : 0];
        int b1 = c1 & 0xFF, g1 = (c1 >> 8) & 0xFF, r1 = (c1 >> 16) & 0xFF;
        int b2 = c2 & 0xFF, g2 = (c2 >> 8) & 0xFF, r2 = (c2 >> 16) & 0xFF;
        int rr = (r1 * (63 - r) + r2 * r) / 64;
        int gg = (g1 * (63 - r) + g2 * r) / 64;
        int bb = (b1 * (63 - r) + b2 * r) / 64;
        return 0xFF000000 | (rr << 16) | (gg << 8) | bb;
    }
}
