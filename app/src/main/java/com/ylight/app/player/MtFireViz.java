package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

import java.util.Random;

/**
 * GPU (shader) port of "el-vis - rittaufdemfeuerstrahl" (bundle 25).
 *
 * <p>Persistent root in ping-pong FBO textures; per frame: copy root into
 * list buffers, max-blend 2px SuperScope lines, Contrast/Fadeout shaders,
 * six additive starfields (CPU star state -> GL point quads), DM 2x2,
 * OneTone add and Blur.</p>
 */
final class MtFireViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 128 * 1024;
    private static final int STARFIELDS = 6;
    private static final int MAX_STARS = 512;
    private static final String PRESET =
            "Community Picks/el-vis - rittaufdemfeuerstrahl.avs";

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Scope ss1 = new Scope("1.2", 0);
    private final Scope ss2 = new Scope("1.3", 0);
    private final Eel.Context dmCtx = new Eel.Context();
    private Eel.Program dmPoint, dmFrame, dmBeat;
    private final float[] gridX = new float[4];
    private final float[] gridY = new float[4];
    private final float[] gridA = new float[4];

    private final int[] rootTex = new int[2], rootFbo = new int[2];
    private final int[] listTex = new int[2], listFbo = new int[2];
    private final int[] dmGridTex = new int[3];
    private final LineRaster lineRaster = new LineRaster(true);
    private final LineRaster starRaster = new LineRaster(true);
    private int rootCur;
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Random random = new Random(1234);
    private final Starfield[] stars = new Starfield[STARFIELDS];
    private final int[] starColor = new int[STARFIELDS];
    private final float[] starWarp = new float[STARFIELDS];
    private final int[] starDur = new int[STARFIELDS];

    private int lineBlendMode;
    private boolean clearedOnce;
    private long frameIndex;

    private static final class Scope {
        final Eel.Context ctx = new Eel.Context();
        final Eel.Program point, frame, beat, init;
        boolean inited;

        Scope(String path, int color) {
            String base = PRESET + "|F" + path + "|";
            point = GeneratedEel.program(base + "0");
            frame = GeneratedEel.program(base + "1");
            beat = GeneratedEel.program(base + "2");
            init = GeneratedEel.program(base + "3");
        }
    }

    private static final class Starfield {
        float[] x, y, z, speed;
        float currentSpeed;
        float incBeat;
        int beatFrames;
    }

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        ss1.ctx.globals = globals;
        ss2.ctx.globals = globals;
        dmCtx.globals = globals;
        dmPoint = GeneratedEel.program(PRESET + "|F1.12|0");
        dmFrame = GeneratedEel.program(PRESET + "|F1.12|1");
        dmBeat = GeneratedEel.program(PRESET + "|F1.12|2");
        int[] colors = {16776960, 16777088, 16777088, 16777088, 16777088, 16777088};
        int[] durs = {1, 1, 1, 1, 1, 12};
        for (int i = 0; i < STARFIELDS; i++) {
            starColor[i] = AvsCpu.avsToArgb(colors[i]);
            starWarp[i] = Float.intBitsToFloat(1008981770);
            starDur[i] = durs[i];
            stars[i] = new Starfield();
        }
    }

    boolean isReady() {
        return agl != null && agl.ready() && ss1.point != null && ss2.point != null
                && dmPoint != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(rootTex, rootFbo);
        agl.generateTargets(listTex, listFbo);
        for (int i = 0; i < 3; i++) {
            dmGridTex[i] = agl.newTexture();
        }
        rootCur = 0;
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
        ss1.ctx.wave = wave576;
        ss2.ctx.wave = wave576;
        dmCtx.wave = wave576;

        // list = copy of persistent root
        agl.blend(quad, listFbo[0], rootTex[rootCur], rootTex[rootCur],
                rootTex[rootCur], 1, 0, 0);
        if (!clearedOnce) {
            agl.clear(listFbo[0], 0x000000);
            clearedOnce = true;
        }

        lineBlendMode = 0x00020002; // max, 2px
        lineRaster.clear();
        runScope(ss1, beat);
        runScope(ss2, beat);
        agl.drawLinesMode(quad, listFbo[0], lineRaster, 2, lineBlendMode);

        // Contrast (distance key, yellow clip -> black) and Fadeout 71.
        agl.contrast(quad, listFbo[1], listTex[0], 3,
                AvsCpu.avsToArgb(16776960), AvsCpu.avsToArgb(0), 36 * 2);
        agl.fadeOut(quad, listFbo[0], listTex[1], 71, 0);

        // six additive starfields
        starRaster.clear();
        for (int i = 0; i < STARFIELDS; i++) {
            runStarfield(starRaster, stars[i], starColor[i], starWarp[i], starDur[i]);
        }
        agl.drawLines(quad, listFbo[0], starRaster, 1);

        // 2x2 polar subpixel replace DM
        setCommon(dmCtx, beat);
        dmCtx.set("alpha", 0.5f);
        if (dmFrame != null) {
            dmFrame.exec(dmCtx);
        }
        if (beat && dmBeat != null) {
            dmBeat.exec(dmCtx);
        }
        AvsCpu.dmGrid(dmCtx, dmPoint, 2, 2, 0, 0, gridX, gridY, gridA);
        agl.uploadDmGrid(dmGridTex[0], dmGridTex[1], dmGridTex[2], 2, 2,
                gridX, gridY, gridA);
        agl.dm(quad, listFbo[1], listTex[0], dmGridTex[0], dmGridTex[1],
                dmGridTex[2], 2, 2, true, false, false);

        // root tail: OneTone add, Blur; new persistent root in other slot.
        int oldCur = rootCur;
        agl.onetone(quad, rootFbo[oldCur], listTex[1],
                AvsCpu.avsToArgb(16744512), 1, 0, false);
        int other = 1 - oldCur;
        agl.blur4(quad, rootFbo[other], rootTex[oldCur]);
        rootCur = other;

        frameIndex++;
        return rootTex[rootCur];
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
        ctx.set("skip", 0f);
        ctx.set("red", 0f);
        ctx.set("green", 0f);
        ctx.set("blue", 0f);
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
        int n = Math.min((int) ctx.get("n"), MAX_POINTS);
        if (n <= 0) {
            return;
        }
        float xp = ctx.get("xp");
        float yp = ctx.get("yp");
        float rr = ctx.get("r");
        float p2 = ctx.get("p2");
        boolean second = s == ss2;
        boolean candraw = false;
        int lx = 0, ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            float ang = (p2 * frac) * 30f;
            float rfi = rr * frac;
            float x = xp + (rfi * ((float) Math.sin(ang)));
            float y = yp + (rfi * ((float) Math.cos(ang)));
            int px = (int) ((x + 1f) * AvsCpu.W * 0.5f);
            int py = (int) ((y + 1f) * AvsCpu.H * 0.5f);
            if (candraw) {
                float red, green, blue;
                if (second) {
                    red = 0f;
                    blue = 0.8f - frac;
                    green = 1f - (0.6f * frac);
                } else {
                    red = 0.8f - frac;
                    green = 0f;
                    blue = 1f - (0.6f * frac);
                }
                int r = AvsCpu.makeint(red);
                int g = AvsCpu.makeint(green);
                int b = AvsCpu.makeint(blue);
                lineRaster.raster(lx, ly, px, py, 2, r / 255f, g / 255f, b / 255f);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
    }

    private void runStarfield(LineRaster out, Starfield sf, int color,
                              float warpSpeed, int durFrames) {
        if (sf.x == null) {
            sf.x = new float[MAX_STARS];
            sf.y = new float[MAX_STARS];
            sf.z = new float[MAX_STARS];
            sf.speed = new float[MAX_STARS];
            for (int i = 0; i < MAX_STARS; i++) {
                createStar(sf, i);
            }
            sf.currentSpeed = warpSpeed;
            sf.beatFrames = 0;
        }
        for (int i = 0; i < MAX_STARS; i++) {
            if (sf.z[i] <= 0f) {
                createStar(sf, i);
                continue;
            }
            int nx = Math.round((sf.x[i] * 128f) / sf.z[i]) + AvsCpu.W / 2;
            int ny = Math.round((sf.y[i] * 128f) / sf.z[i]) + AvsCpu.H / 2;
            if (nx > 0 && nx < AvsCpu.W && ny > 0 && ny < AvsCpu.H) {
                int gray = (int) ((255f - sf.z[i]) * sf.speed[i]);
                int c = 0xFF000000 | (AvsCpu.clamp255(gray) << 16)
                        | (AvsCpu.clamp255(gray) << 8) | AvsCpu.clamp255(gray);
                if (color != 0xFFFFFFFF) {
                    c = AvsCpu.blendAdj(c, color, Math.max(0, Math.min(255, gray >> 4)));
                }
                out.plot(nx, ny, ((c >> 16) & 255) / 255f,
                        ((c >> 8) & 255) / 255f, (c & 255) / 255f);
                sf.z[i] -= sf.speed[i] * sf.currentSpeed;
            } else {
                createStar(sf, i);
            }
        }
        if (sf.beatFrames == 0) {
            sf.currentSpeed = warpSpeed;
        } else {
            sf.currentSpeed = Math.max(0f, sf.currentSpeed + sf.incBeat);
            sf.beatFrames--;
        }
    }

    private void createStar(Starfield sf, int i) {
        sf.x[i] = (random.nextFloat() * 2f - 1f) * AvsCpu.W;
        sf.y[i] = (random.nextFloat() * 2f - 1f) * AvsCpu.H;
        sf.z[i] = 200f + random.nextFloat() * 55f;
        sf.speed[i] = 0.5f + random.nextFloat();
    }
}
