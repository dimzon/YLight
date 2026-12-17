package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GPU (shader) port of "NemoOrange vs el-vis - dreamtime2" (bundle 6).
 *
 * <p>Persistent list1/list2 in ping-pong FBO textures. XOR lines are
 * rendered as additive coverage quads plus an XOR parity shader (all
 * effective segments have the same colour), DM 3x3, Blur, Trans, Fadeout,
 * ColorFade, OneTone, FastBright and Invert are GPU passes.</p>
 */
final class DreamtimeViz {
    private static final int W = AvsCpu.W;
    private static final int H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int SCOPES = 30;
    private static final int MAX_POINTS = 128 * 1024;
    private static final String PRESET =
            "Community Picks/NemoOrange vs el-vis - dreamtime2.avs";
    private static final int LM_XOR_20 = 0x00140008;
    private static final float MAXD =
            (float) (Math.sqrt((double) W * W + (double) H * H) * 0.5);

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Scope[] scopes = new Scope[SCOPES];
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private boolean dmInited;
    private final float[] dmX = new float[9];
    private final float[] dmY = new float[9];
    private final float[] dmA = new float[9];
    private final Eel.Context transCtx = new Eel.Context();
    private Eel.Program transProg;
    private boolean transBuilt;

    private final int[] list1Tex = new int[2], list1Fbo = new int[2];
    private final int[] list2Tex = new int[2], list2Fbo = new int[2];
    private final int[] rootTex = new int[2], rootFbo = new int[2];
    private final int[] maskTex = new int[1], maskFbo = new int[1];
    private final int[] dmGridTex = new int[3];
    private final int[] transMapX = new int[1], transMapY = new int[1];
    private final LineRaster lineRaster = new LineRaster(true);
    private int list1Cur, list2Cur;
    private boolean clearedOnce;
    private boolean targetsReady;
    private int xorColor = 0x7F7FFF;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    private final class Scope {
        final Eel.Context ctx = new Eel.Context();
        final Eel.Program point, frame, beat, init;
        final int[] colors = {0};
        int colorPos;
        boolean inited;

        Scope(int index) {
            ctx.globals = globals;
            String base = PRESET + "|F2." + index + "|";
            point = GeneratedEel.program(base + "0");
            frame = GeneratedEel.program(base + "1");
            beat = GeneratedEel.program(base + "2");
            init = GeneratedEel.program(base + "3");
        }

        int cycleColor() {
            colorPos++;
            int cycle = colors.length * 64;
            if (colorPos >= cycle) {
                colorPos = 0;
            }
            int p = colorPos / 64;
            int r = colorPos & 63;
            int c1 = colors[p];
            int c2 = colors[p + 1 < colors.length ? p + 1 : 0];
            int b1 = c1 & 0xFF, g1 = (c1 >> 8) & 0xFF, r1 = (c1 >> 16) & 0xFF;
            int b2 = c2 & 0xFF, g2 = (c2 >> 8) & 0xFF, r2 = (c2 >> 16) & 0xFF;
            return 0xFF000000 | (((r1 * (63 - r) + r2 * r) / 64) << 16)
                    | (((g1 * (63 - r) + g2 * r) / 64) << 8)
                    | ((b1 * (63 - r) + b2 * r) / 64);
        }
    }

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        for (int i = 0; i < SCOPES; i++) {
            scopes[i] = new Scope(i + 3);
        }
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F2.33|0");
        dmFrame = GeneratedEel.program(PRESET + "|F2.33|1");
        dmBeat = GeneratedEel.program(PRESET + "|F2.33|2");
        transCtx.globals = globals;
        transProg = GeneratedEel.program(PRESET + "|F5.0|0");
    }

    boolean isReady() {
        return agl != null && agl.ready() && scopes[0].point != null
                && dmPoint != null && transProg != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(list1Tex, list1Fbo);
        agl.generateTargets(list2Tex, list2Fbo);
        agl.generateTargets(rootTex, rootFbo);
        agl.generateTargets(maskTex, maskFbo);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        transMapX[0] = agl.newTexture();
        transMapY[0] = agl.newTexture();
        list1Cur = 0;
        list2Cur = 0;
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
        for (Scope s : scopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
            s.ctx.spec = spec576;
        }
        setCommon(dmCtx, beat);
        dmCtx.wave = wave576;
        setCommon(transCtx, beat);
        transCtx.wave = wave576;

        // ---- list 1 persistent ----
        int next = 1 - list1Cur;
        agl.colorFade(quad, list1Fbo[next], list1Tex[list1Cur], -32, 8, -5);
        list1Cur = next;
        if (!clearedOnce) {
            agl.clear(list1Fbo[list1Cur], 0xFFFFFF);
            clearedOnce = true;
        }
        lineRaster.clear();
        for (Scope s : scopes) {
            runScope(s, beat);
        }
        if (lineRaster.floats > 0) {
            agl.clear(maskFbo[0], 0x000000);
            agl.drawLinesSolid(maskFbo[0], lineRaster, 0x010000, 1);
            next = 1 - list1Cur;
            agl.xorParity(quad, list1Fbo[next], list1Tex[list1Cur], maskTex[0], xorColor);
            list1Cur = next;
        }
        // DM 3x3 polar subpixel wrap replace
        dmCtx.set("alpha", 0.5f);
        if (dmFrame != null) {
            dmFrame.exec(dmCtx);
        }
        if (beat && dmBeat != null) {
            dmBeat.exec(dmCtx);
        }
        AvsCpu.dmGrid(dmCtx, dmPoint, 3, 3, 0, 1, dmX, dmY, dmA);
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], 3, 3, dmX, dmY, dmA);
        next = 1 - list1Cur;
        agl.dm(quad, list1Fbo[next], list1Tex[list1Cur], dmGridTex[0], dmGridTex[1],
                dmGridTex[2], 3, 3, true, false, true);
        list1Cur = next;
        // blur list1
        next = 1 - list1Cur;
        agl.blur4(quad, list1Fbo[next], list1Tex[list1Cur]);
        list1Cur = next;

        // ---- root tail ----
        agl.onetone(quad, rootFbo[0], list1Tex[list1Cur],
                AvsCpu.avsToArgb(16763522), 0, 0, true);
        agl.fastBright(quad, rootFbo[1], rootTex[0], 0);
        int rootCur = 1;

        // list2 persistent: max(old, root), custom Trans, Fadeout 15
        if (!transBuilt) {
            int[] tab = AvsCpu.buildTransTable(transCtx, transProg, false, true, 0);
            agl.uploadTransMaps(transMapX[0], transMapY[0], tab, true);
            transBuilt = true;
        }
        int a = list2Cur;
        int b = 1 - a;
        agl.blend(quad, list2Fbo[b], list2Tex[a], rootTex[rootCur], rootTex[rootCur],
                3, 0, 0);
        agl.trans(quad, list2Fbo[a], list2Tex[b], transMapX[0], transMapY[0],
                true, false);
        agl.fadeOut(quad, list2Fbo[b], list2Tex[a], 15, 0);
        list2Cur = b;

        // root tail: Invert(list2), FastBright double
        agl.invert(quad, rootFbo[0], list2Tex[list2Cur]);
        agl.fastBright(quad, rootFbo[1], rootTex[0], 0);

        frameIndex++;
        return rootTex[1];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", W);
        ctx.set("h", H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    private void runScope(Scope s, boolean beat) {
        Eel.Context ctx = s.ctx;
        int color = s.cycleColor();
        ctx.set("skip", 0f);
        ctx.set("red", ((color >> 16) & 0xFF) / 255f);
        ctx.set("green", ((color >> 8) & 0xFF) / 255f);
        ctx.set("blue", (color & 0xFF) / 255f);
        ctx.set("linesize", (LM_XOR_20 >> 16) & 0xFF);
        ctx.set("drawmode", 1f);
        if (!s.inited) {
            ctx.set("n", 100f);
            if (s.init != null) {
                s.init.exec(ctx);
            }
            s.inited = true;
        }
        if (s.frame != null) {
            s.frame.exec(ctx);
        }
        if (beat && s.beat != null) {
            s.beat.exec(ctx);
        }
        int n = Math.min((int) ctx.get("n"), MAX_POINTS);
        if (n <= 0) {
            return;
        }
        boolean candraw = false;
        int lx = 0, ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            float v = AvsCpu.specAt(spec576, frac) - 1f;
            ctx.set("v", v);
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (s.point != null) {
                s.point.exec(ctx);
            }
            int x = (int) ((ctx.get("x") + 1f) * W * 0.5f);
            int y = (int) ((ctx.get("y") + 1f) * H * 0.5f);
            if (ctx.get("skip") < 0.00001f && candraw) {
                int r = AvsCpu.makeint(ctx.get("red"));
                int g = AvsCpu.makeint(ctx.get("green"));
                int b2 = AvsCpu.makeint(ctx.get("blue"));
                if ((r | g | b2) != 0) {
                    xorColor = (r << 16) | (g << 8) | b2;
                    int lw = Math.max(1, (int) (ctx.get("linesize") + 0.5f));
                    lineRaster.raster(lx, ly, x, y, lw, r / 255f, g / 255f, b2 / 255f);
                }
            }
            candraw = true;
            lx = x;
            ly = y;
        }
    }
}
