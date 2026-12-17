package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

import java.util.Random;

/**
 * GPU (shader) port of "el-vis - golden" (bundle 24).
 *
 * <p>Persistent outer list in ping-pong FBO textures; line groups are
 * rendered as GL line quads with blend equations (avg/replace/sub-rev/mul),
 * DM 33x33 and 41x41 run in the DM shader from CPU grids, root tail
 * OneTone/Stack/DM/FastBright/Mirror/Blur is a chain of full-screen passes.</p>
 */
final class GoldenViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET = "Community Picks/el-vis - golden.avs";
    private static final int BLEND_REPLACE = 0;
    private static final int BLEND_AVG = 3;
    private static final int BLEND_SUB_REV = 5;
    private static final int BLEND_MUL = 6;

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Scope s11 = new Scope("1.1", 0);
    private final Scope s12 = new Scope("1.2", 0);
    private final Scope[] s4to12 = new Scope[9];
    private final Scope[] s14to22 = new Scope[9];
    private final Scope s24 = new Scope("1.24", 0);
    private final Scope s27 = new Scope("1.27", 0xFFFFFF);
    private final Scope s28 = new Scope("1.28", 0xFFFFFF);
    private final Scope s29 = new Scope("1.29", 0xFFFFFF);

    private final Eel.Context dm1Ctx = new Eel.Context();
    private Eel.Program dm1Point, dm1Beat;
    private final Eel.Context dm2Ctx = new Eel.Context();
    private Eel.Program dm2Point, dm2Frame, dm2Beat;
    private final float[] dm1X = new float[33 * 33];
    private final float[] dm1Y = new float[33 * 33];
    private final float[] dm1A = new float[33 * 33];
    private final float[] dm2X = new float[41 * 41];
    private final float[] dm2Y = new float[41 * 41];
    private final float[] dm2A = new float[41 * 41];

    private final int[] listTex = new int[2], listFbo = new int[2];
    private final int[] rootTex = new int[2], rootFbo = new int[2];
    private final int[] stackTex = new int[1], stackFbo = new int[1];
    private final int[] dm1Grid = new int[3], dm2Grid = new int[3];
    private final LineRaster lineRaster = new LineRaster(true);
    private int listCur;
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Random random = new Random(1234);

    private int lineBlendKind = BLEND_REPLACE;
    private int lineWidth = 1;
    private int lineBlendMode = 0;
    private int bpmSkip;
    private boolean dm1Built;
    private long frameIndex;

    private final class Scope {
        final Eel.Context ctx = new Eel.Context();
        final Eel.Program point, frame, beat, init;
        final int[] colors;
        int colorPos;
        boolean inited;

        Scope(String path, int color) {
            colors = new int[]{color};
            ctx.globals = globals;
            String base = PRESET + "|F" + path + "|";
            point = GeneratedEel.program(base + "0");
            frame = GeneratedEel.program(base + "1");
            beat = GeneratedEel.program(base + "2");
            init = GeneratedEel.program(base + "3");
        }

        int cycleColor() {
            if (colors.length == 0) {
                return 0xFFFFFFFF;
            }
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
        for (int i = 0; i < 9; i++) {
            s4to12[i] = new Scope("1." + (i + 4), 0);
            s14to22[i] = new Scope("1." + (i + 14), 0);
        }
        dm1Ctx.globals = globals;
        dm2Ctx.globals = globals;
        dm1Point = GeneratedEel.program(PRESET + "|F1.25|0");
        dm1Beat = GeneratedEel.program(PRESET + "|F1.25|2");
        dm2Point = GeneratedEel.program(PRESET + "|F5|0");
        dm2Frame = GeneratedEel.program(PRESET + "|F5|1");
        dm2Beat = GeneratedEel.program(PRESET + "|F5|2");
    }

    boolean isReady() {
        return agl != null && agl.ready() && s11.point != null
                && dm1Point != null && dm2Point != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(listTex, listFbo);
        agl.generateTargets(rootTex, rootFbo);
        agl.generateTargets(stackTex, stackFbo);
        for (int i = 0; i < 3; i++) {
            dm1Grid[i] = agl.newTexture();
            dm2Grid[i] = agl.newTexture();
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
        boolean beat = beatDetector.update(0f, stereo, wave576, 0L);

        // ---- persistent outer list ----
        setLineMode(BLEND_AVG, 2);
        lineRaster.clear();
        runScope(s11, beat);
        runScope(s12, beat);
        agl.drawLinesMode(quad, listFbo[listCur], lineRaster, BLEND_AVG, lineBlendMode);

        setLineMode(BLEND_REPLACE, 10);
        lineRaster.clear();
        for (Scope s : s4to12) {
            runScope(s, beat);
        }
        for (Scope s : s14to22) {
            runScope(s, beat);
        }
        agl.drawLinesMode(quad, listFbo[listCur], lineRaster, BLEND_REPLACE, lineBlendMode);

        setLineMode(BLEND_SUB_REV, 50);
        lineRaster.clear();
        runScope(s24, beat);
        agl.drawLinesMode(quad, listFbo[listCur], lineRaster, BLEND_SUB_REV, lineBlendMode);

        // DM 33x33 rect, nearest sampling, replace.
        setCommon(dm1Ctx, beat);
        dm1Ctx.wave = wave576;
        dm1Ctx.set("alpha", 0.5f);
        if (beat && dm1Beat != null) {
            dm1Beat.exec(dm1Ctx);
        }
        if (!dm1Built || beat) {
            AvsCpu.dmGrid(dm1Ctx, dm1Point, 33, 33, 1, 0, dm1X, dm1Y, dm1A);
            agl.uploadDmGrid(dm1Grid[0], dm1Grid[1], dm1Grid[2], 33, 33, dm1X, dm1Y, dm1A);
            dm1Built = true;
        }
        int next = 1 - listCur;
        agl.dm(quad, listFbo[next], listTex[listCur], dm1Grid[0], dm1Grid[1],
                dm1Grid[2], 33, 33, false, false, false);
        listCur = next;

        setLineMode(BLEND_MUL, 20);
        lineRaster.clear();
        runScope(s27, beat);
        runScope(s28, beat);
        runScope(s29, beat);
        agl.drawLinesMode(quad, listFbo[listCur], lineRaster, BLEND_MUL, lineBlendMode);

        // list blur
        next = 1 - listCur;
        agl.blur4(quad, listFbo[next], listTex[listCur]);
        listCur = next;

        // ---- root tail ----
        agl.onetone(quad, rootFbo[0], listTex[listCur],
                AvsCpu.avsToArgb(16744448), 0, 0, true);
        agl.blend(quad, stackFbo[0], rootTex[0], rootTex[0], rootTex[0], 1, 0, 0);
        agl.onetone(quad, rootFbo[1], rootTex[0],
                AvsCpu.avsToArgb(8421504), 0, 0, true);
        int cur = 1;

        // DM 41x41 rect subpixel wrap blend=1, source stack buffer.
        setCommon(dm2Ctx, beat);
        dm2Ctx.wave = wave576;
        dm2Ctx.set("alpha", 0.5f);
        if (dm2Frame != null) {
            dm2Frame.exec(dm2Ctx);
        }
        if (beat && dm2Beat != null) {
            dm2Beat.exec(dm2Ctx);
        }
        computeDm2Grid();
        agl.uploadDmGrid(dm2Grid[0], dm2Grid[1], dm2Grid[2], 41, 41, dm2X, dm2Y, dm2A);
        int dst = 1 - cur;
        agl.dmEx(quad, rootFbo[dst], stackTex[0], rootTex[cur], -1,
                dm2Grid[0], dm2Grid[1], dm2Grid[2], 41, 41, true, true, true);
        cur = dst;

        dst = 1 - cur;
        agl.fastBright(quad, rootFbo[dst], rootTex[cur], 0);
        cur = dst;

        boolean beatNow = runBpm(beat);
        int mirror = 15;
        if (beatNow) {
            mirror = random.nextInt(16) & 15;
        }
        dst = 1 - cur;
        agl.mirror(quad, rootFbo[dst], rootTex[cur], mirror);
        cur = dst;

        dst = 1 - cur;
        agl.blur4(quad, rootFbo[dst], rootTex[cur]);
        cur = dst;

        frameIndex++;
        return rootTex[cur];
    }

    private void computeDm2Grid() {
        int W = AvsCpu.W;
        int H = AvsCpu.H;
        int gx = 41;
        int gy = 41;
        float cz = dm2Ctx.get("cz");
        float sz = dm2Ctx.get("sz");
        float dx = dm2Ctx.get("dx");
        float fx = dm2Ctx.get("fx");
        float dy = dm2Ctx.get("dy");
        float fy = dm2Ctx.get("fy");
        float maxD = (float) (Math.sqrt((double) W * W + (double) H * H) * 0.5);
        int k = 0;
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                float xd = -W / 2f + i * (float) W / (gx - 1);
                float yd = -H / 2f + j * (float) H / (gy - 1);
                float x = xd * 2f / W;
                float y = yd * 2f / H;
                float d = maxD > 0 ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f;
                float x1 = x;
                float y1 = y;
                float x2 = (((x1 * cz) - (y1 * sz)) * dx)
                        + ((float) Math.sin((d * 3f) + fx));
                float y2 = (((y1 * cz) + (x1 * sz)) * dy)
                        + ((float) Math.cos((d * 3f) + fy));
                float z = Math.abs(d) - 0.5f;
                float den = 1f + z;
                float ox = den != 0f ? x2 / den : 0f;
                float oy = den != 0f ? y2 / den : 0f;
                dm2X[k] = (ox + 1f) * W * 0.5f;
                dm2Y[k] = (oy + 1f) * H * 0.5f;
                float a = x2 * 5f;
                dm2A[k] = a < 0f ? 0f : Math.min(a, 1f);
                k++;
            }
        }
    }

    private void setLineMode(int kind, int width) {
        lineBlendKind = kind;
        lineWidth = width;
        lineBlendMode = (((kind & 0xFF) | (width << 16)) & 0x7FFFFFFF);
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", AvsCpu.W);
        ctx.set("h", AvsCpu.H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", (float) frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    private void runScope(Scope s, boolean beat) {
        Eel.Context ctx = s.ctx;
        setCommon(ctx, beat);
        ctx.wave = wave576;
        int color = s.cycleColor();
        ctx.set("red", ((color >> 16) & 0xFF) / 255f);
        ctx.set("green", ((color >> 8) & 0xFF) / 255f);
        ctx.set("blue", (color & 0xFF) / 255f);
        ctx.set("skip", 0f);
        ctx.set("linesize", (lineBlendMode >> 16) & 0xFF);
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
        int n = Math.min((int) ctx.get("n"), 1024);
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
            if (s.point != null) {
                s.point.exec(ctx);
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

    private boolean runBpm(boolean beat) {
        if (!beat) {
            return false;
        }
        if (++bpmSkip >= 8) {
            bpmSkip = 0;
            return true;
        }
        return false;
    }
}
