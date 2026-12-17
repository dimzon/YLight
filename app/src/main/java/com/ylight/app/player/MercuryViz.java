package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GPU (shader) port of "UnConeD - Mercury" (bundle 62).
 *
 * <p>Persistent list1 in ping-pong FBO textures (ColorFade + avg point
 * scope), then root chain: Blur, DM 6x6, FastBright, subtract nested list,
 * FastBright, OneTone.</p>
 */
final class MercuryViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 128 * 1024;
    private static final String PRESET = "Winamp 5 Picks/UnConeD - Mercury.avs";
    private static final int SCOPE_COLOR = 0x7D7DAE;
    private static final int GRID = 6;

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Eel.Context ssCtx = new Eel.Context();
    private Eel.Program ssPoint, ssFrame, ssBeat, ssInit;
    private boolean ssInited;
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat, dmInit;
    private boolean dmInited;

    private final float[] gridX = new float[GRID * GRID];
    private final float[] gridY = new float[GRID * GRID];
    private final float[] gridA = new float[GRID * GRID];

    private final int[] listTex = new int[2], listFbo = new int[2];
    private final int[] rootTex = new int[2], rootFbo = new int[2];
    private final int[] innerTex = new int[1], innerFbo = new int[1];
    private final int[] dmGridTex = new int[3];
    private final LineRaster lineRaster = new LineRaster(true);
    private int listCur;
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        ssCtx.globals = globals;
        dmCtx.globals = globals;
        ssPoint = GeneratedEel.program(PRESET + "|F1.2|0");
        ssFrame = GeneratedEel.program(PRESET + "|F1.2|1");
        ssBeat = GeneratedEel.program(PRESET + "|F1.2|2");
        ssInit = GeneratedEel.program(PRESET + "|F1.2|3");
        dmPoint = GeneratedEel.program(PRESET + "|F3|0");
        dmFrame = GeneratedEel.program(PRESET + "|F3|1");
        dmBeat = GeneratedEel.program(PRESET + "|F3|2");
        dmInit = GeneratedEel.program(PRESET + "|F3|3");
    }

    boolean isReady() {
        return agl != null && agl.ready() && ssPoint != null && dmPoint != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(listTex, listFbo);
        agl.generateTargets(rootTex, rootFbo);
        agl.generateTargets(innerTex, innerFbo);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        listCur = 0;
        targetsReady = true;
        return true;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs, float[] bands) {
        if (!isReady() || (!targetsReady && !ensureTargets())) {
            return 0;
        }
        AvsCpu.computeWave(wave, wave576);
        AvsCpu.computeSpec(bands, spec576);
        boolean beat = beatDetector.update(0f, stereo, wave576, 0L);
        ssCtx.wave = wave576;
        ssCtx.spec = spec576;
        dmCtx.wave = wave576;
        dmCtx.spec = spec576;

        // ---- outer persistent list: ColorFade, avg point scope ----
        int next = 1 - listCur;
        agl.colorFade(quad, listFbo[next], listTex[listCur], 3, -2, -3);
        listCur = next;
        lineRaster.clear();
        runSuperScope(beat);
        agl.drawLinesMode(quad, listFbo[listCur], lineRaster, 3, 0x00010003);

        // ---- root tail ----
        // Blur from list -> rootTex[0].
        agl.blur4(quad, rootFbo[0], listTex[listCur]);
        int cur = 0;

        // DM 6x6 rect subpixel wrap replace.
        setCommon(dmCtx, beat);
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
        AvsCpu.dmGrid(dmCtx, dmPoint, GRID, GRID, 1, 1, gridX, gridY, gridA);
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], GRID, GRID,
                gridX, gridY, gridA);
        int dst = 1 - cur;
        agl.dm(quad, rootFbo[dst], rootTex[cur], dmGridTex[0], dmGridTex[1],
                dmGridTex[2], GRID, GRID, true, false, true);
        cur = dst;

        // FastBright double.
        dst = 1 - cur;
        agl.fastBright(quad, rootFbo[dst], rootTex[cur], 0);
        cur = dst;

        // Nested list: inner = fastbright(root); root = inner - root (mode 6).
        agl.fastBright(quad, innerFbo[0], rootTex[cur], 0);
        dst = 1 - cur;
        agl.blend(quad, rootFbo[dst], rootTex[cur], innerTex[0], rootTex[cur],
                6, 0, 0);
        cur = dst;

        // FastBright double.
        dst = 1 - cur;
        agl.fastBright(quad, rootFbo[dst], rootTex[cur], 0);
        cur = dst;

        // OneTone white inverted replace.
        dst = 1 - cur;
        agl.onetone(quad, rootFbo[dst], rootTex[cur], 0xFFFFFF, 0, 0, true);

        frameIndex++;
        return rootTex[dst];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", AvsCpu.W);
        ctx.set("h", AvsCpu.H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    private void runSuperScope(boolean beat) {
        Eel.Context ctx = ssCtx;
        setCommon(ctx, beat);
        int r = (SCOPE_COLOR >> 16) & 0xFF;
        int g = (SCOPE_COLOR >> 8) & 0xFF;
        int b = SCOPE_COLOR & 0xFF;
        ctx.set("skip", 0f);
        ctx.set("red", r / 255f);
        ctx.set("green", g / 255f);
        ctx.set("blue", b / 255f);
        ctx.set("linesize", 1f);
        ctx.set("drawmode", 0f);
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
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", AvsCpu.waveAt(wave576, frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (ssPoint != null) {
                ssPoint.exec(ctx);
            }
            int x = (int) ((ctx.get("x") + 1f) * AvsCpu.W * 0.5f);
            int y = (int) ((ctx.get("y") + 1f) * AvsCpu.H * 0.5f);
            if (ctx.get("skip") < 0.00001f) {
                int rr = AvsCpu.makeint(ctx.get("red"));
                int gg = AvsCpu.makeint(ctx.get("green"));
                int bb = AvsCpu.makeint(ctx.get("blue"));
                lineRaster.plot(x, y, rr / 255f, gg / 255f, bb / 255f);
            }
        }
    }
}
