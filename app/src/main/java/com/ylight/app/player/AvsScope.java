package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * Reusable exact SuperScope runner for the CPU-rendered preset ports.
 * Mirrors AvsEngine.fxSuperScope: per-effect context with own RNG,
 * cycleColor seeding, init/frame/beat programs, point loop and Bresenham
 * line blocks or point plots via {@link AvsCpu}.
 */
final class AvsScope {
    private static final int MAX_POINTS = 128 * 1024;

    final Eel.Context ctx = new Eel.Context();
    final Eel.Program point, frame, beat, init;
    final int whichCh;
    final int drawMode;
    final int[] colors;
    int colorPos;
    boolean inited;

    AvsScope(Eel.Globals globals, String preset, String path, int whichCh,
             int drawMode, int... colors) {
        this.ctx.globals = globals;
        this.whichCh = whichCh;
        this.drawMode = drawMode;
        this.colors = colors == null ? new int[0] : colors;
        String base = preset + "|F" + path + "|";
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
        int b1 = c1 & 0xFF;
        int g1 = (c1 >> 8) & 0xFF;
        int r1 = (c1 >> 16) & 0xFF;
        int b2 = c2 & 0xFF;
        int g2 = (c2 >> 8) & 0xFF;
        int r2 = (c2 >> 16) & 0xFF;
        int rr = (r1 * (63 - r) + r2 * r) / 64;
        int gg = (g1 * (63 - r) + g2 * r) / 64;
        int bb = (b1 * (63 - r) + b2 * r) / 64;
        return 0xFF000000 | (rr << 16) | (gg << 8) | bb;
    }

    /**
     * Same SuperScope evaluation as {@link #run}, but emits Bresenham line
     * rectangles / point quads into {@code out} for GPU rendering instead
     * of blending pixels on the CPU. One raster() call is recorded per line
     * segment (segment boundaries stay in LineRaster for XOR passes).
     */
    void runQuads(LineRaster out, float[] wave576, float[] spec576,
                  int lineBlendMode, boolean beatNow, long frameIndex,
                  float[] audio6) {
        Eel.Context c = ctx;
        c.wave = wave576;
        c.spec = spec576;
        AvsCpu.setCommonVars(c, beatNow, (float) frameIndex, frameIndex / 60f, audio6);
        int color = cycleColor();
        c.set("skip", 0f);
        c.set("red", ((color >> 16) & 0xFF) / 255f);
        c.set("green", ((color >> 8) & 0xFF) / 255f);
        c.set("blue", (color & 0xFF) / 255f);
        c.set("linesize", (lineBlendMode >> 16) & 0xFF);
        c.set("drawmode", drawMode != 0 ? 1f : 0f);
        if (!inited) {
            c.set("n", 100f);
            if (init != null) {
                init.exec(c);
            }
            inited = true;
        }
        if (frame != null) {
            frame.exec(c);
        }
        if (beatNow && beat != null) {
            beat.exec(c);
        }
        int n = (int) c.get("n");
        if (n > MAX_POINTS) {
            n = MAX_POINTS;
        }
        if (n <= 0) {
            return;
        }
        boolean waveform = (whichCh & 4) == 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            float v = waveform ? AvsCpu.waveAt(wave576, frac)
                    : AvsCpu.specAt(spec576, frac) - 1f;
            c.set("v", v);
            c.set("i", frac);
            c.set("skip", 0f);
            if (point != null) {
                point.exec(c);
            }
            int x = (int) ((c.get("x") + 1f) * AvsCpu.W * 0.5f);
            int y = (int) ((c.get("y") + 1f) * AvsCpu.H * 0.5f);
            if (c.get("skip") < 0.00001f) {
                float r = makeint(c.get("red")) / 255f;
                float g = makeint(c.get("green")) / 255f;
                float b = makeint(c.get("blue")) / 255f;
                if (drawMode == 0) {
                    out.plot(x, y, r, g, b);
                } else if (candraw) {
                    int lw = Math.max(1, (int) (c.get("linesize") + 0.5f));
                    out.rasterSeg(lx, ly, x, y, lw, r, g, b);
                }
            }
            candraw = true;
            lx = x;
            ly = y;
        }
    }

    private static int makeint(float t) {
        if (t <= 0f) {
            return 0;
        }
        if (t >= 1f) {
            return 255;
        }
        return (int) (t * 255f);
    }

    void run(int[] fb, float[] wave576, float[] spec576, int lineBlendMode,
             boolean beatNow, long frameIndex, float[] audio6) {
        Eel.Context c = ctx;
        c.wave = wave576;
        c.spec = spec576;
        AvsCpu.setCommonVars(c, beatNow, (float) frameIndex, frameIndex / 60f, audio6);
        int color = cycleColor();
        c.set("skip", 0f);
        c.set("red", ((color >> 16) & 0xFF) / 255f);
        c.set("green", ((color >> 8) & 0xFF) / 255f);
        c.set("blue", (color & 0xFF) / 255f);
        c.set("linesize", (lineBlendMode >> 16) & 0xFF);
        c.set("drawmode", drawMode != 0 ? 1f : 0f);
        if (!inited) {
            c.set("n", 100f);
            if (init != null) {
                init.exec(c);
            }
            inited = true;
        }
        if (frame != null) {
            frame.exec(c);
        }
        if (beatNow && beat != null) {
            beat.exec(c);
        }
        int n = (int) c.get("n");
        if (n > MAX_POINTS) {
            n = MAX_POINTS;
        }
        if (n <= 0) {
            return;
        }
        boolean waveform = (whichCh & 4) == 0;
        int kind = lineBlendMode & 0xFF;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            float v = waveform ? AvsCpu.waveAt(wave576, frac)
                    : AvsCpu.specAt(spec576, frac) - 1f;
            c.set("v", v);
            c.set("i", frac);
            c.set("skip", 0f);
            if (point != null) {
                point.exec(c);
            }
            int x = (int) ((c.get("x") + 1f) * AvsCpu.W * 0.5f);
            int y = (int) ((c.get("y") + 1f) * AvsCpu.H * 0.5f);
            if (c.get("skip") < 0.00001f) {
                int r = AvsCpu.makeint(c.get("red"));
                int g = AvsCpu.makeint(c.get("green"));
                int b = AvsCpu.makeint(c.get("blue"));
                int thisColor = 0xFF000000 | (r << 16) | (g << 8) | b;
                if (drawMode == 0) {
                    AvsCpu.plotBlend(fb, x, y, thisColor, kind, lineBlendMode);
                } else if (candraw) {
                    AvsCpu.drawLine(fb, lx, ly, x, y, thisColor,
                            Math.max(1, (int) (c.get("linesize") + 0.5f)),
                            kind, lineBlendMode);
                }
            }
            candraw = true;
            lx = x;
            ly = y;
        }
    }
}
