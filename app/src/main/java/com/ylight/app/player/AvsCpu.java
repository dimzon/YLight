package com.ylight.app.player;

/**
 * CPU framebuffer helpers for the GL preset ports that need exact
 * integer pixel arithmetic matching the AVS reference (line blending,
 * average/multiply blends, feedback loops, dynamic movement grids).
 *
 * <p>Every method mirrors the corresponding reference AVS engine code
 * operation for operation and uses the same 0xFFRRGGBB pixels on the
 * fixed 320x200 canvas. Preset ports upload the resulting frame to a
 * GL texture for presentation.</p>
 */
final class AvsCpu {
    static final int W = 320;
    static final int H = 200;
    static final int N = W * H;
    static final int SPEC_POINTS = 576;
    static final int GLOBAL_BUFFERS = 8;

    private static final int[][] BLUR_TAPS_4 = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
    private static final int[][] BLUR_TAPS_8 = {
            {-1, -1}, {0, -1}, {1, -1}, {-1, 0}, {1, 0}, {-1, 1}, {0, 1}, {1, 1}};

    private AvsCpu() {
    }

    // ---- basic conversions ----

    static int avsToArgb(int c) {
        int b = c & 0xFF;
        int g = (c >> 8) & 0xFF;
        int r = (c >> 16) & 0xFF;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    static int clamp255(int v) {
        return v < 0 ? 0 : Math.min(v, 255);
    }

    static float clamp01(float v) {
        return v < 0f ? 0f : Math.min(v, 1f);
    }

    /** r_sscope makeint(): truncating 0..1 -> 0..255 conversion. */
    static int makeint(float t) {
        if (t <= 0f) {
            return 0;
        }
        if (t >= 1f) {
            return 255;
        }
        return (int) (t * 255f);
    }

    // ---- blending primitives (exact copies of AvsEngine) ----

    static int blendAdd(int a, int b) {
        int r = Math.min(255, ((a >> 16) & 0xFF) + ((b >> 16) & 0xFF));
        int g = Math.min(255, ((a >> 8) & 0xFF) + ((b >> 8) & 0xFF));
        int bl = Math.min(255, (a & 0xFF) + (b & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int blendAvg(int a, int b) {
        int r = (((a >> 16) & 0xFF) + ((b >> 16) & 0xFF)) / 2;
        int g = (((a >> 8) & 0xFF) + ((b >> 8) & 0xFF)) / 2;
        int bl = ((a & 0xFF) + (b & 0xFF)) / 2;
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int blendAdj(int dst, int src, int alpha255) {
        int a = Math.max(0, Math.min(255, alpha255));
        int r = ((dst >> 16) & 0xFF) + ((((src >> 16) & 0xFF) - ((dst >> 16) & 0xFF)) * a) / 255;
        int g = ((dst >> 8) & 0xFF) + ((((src >> 8) & 0xFF) - ((dst >> 8) & 0xFF)) * a) / 255;
        int b = (dst & 0xFF) + (((src & 0xFF) - (dst & 0xFF)) * a) / 255;
        return 0xFF000000 | (clamp255(r) << 16) | (clamp255(g) << 8) | clamp255(b);
    }

    static int blendSub(int a, int b) {
        int r = Math.max(0, ((a >> 16) & 0xFF) - ((b >> 16) & 0xFF));
        int g = Math.max(0, ((a >> 8) & 0xFF) - ((b >> 8) & 0xFF));
        int bl = Math.max(0, (a & 0xFF) - (b & 0xFF));
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int blendMax(int a, int b) {
        int r = Math.max((a >> 16) & 0xFF, (b >> 16) & 0xFF);
        int g = Math.max((a >> 8) & 0xFF, (b >> 8) & 0xFF);
        int bl = Math.max(a & 0xFF, b & 0xFF);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int blendMin(int a, int b) {
        int r = Math.min((a >> 16) & 0xFF, (b >> 16) & 0xFF);
        int g = Math.min((a >> 8) & 0xFF, (b >> 8) & 0xFF);
        int bl = Math.min(a & 0xFF, b & 0xFF);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int blendMul(int a, int b) {
        int r = (((a >> 16) & 0xFF) * ((b >> 16) & 0xFF)) / 255;
        int g = (((a >> 8) & 0xFF) * ((b >> 8) & 0xFF)) / 255;
        int bl = ((a & 0xFF) * (b & 0xFF)) / 255;
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    /** applyBlend: blend 1/2 = add, blendavg = average, else replace. */
    static int applyBlend(int dst, int src, int blend, int blendavg) {
        if (blend == 1 || blend == 2) {
            return blendAdd(dst, src);
        }
        if (blendavg != 0) {
            return blendAvg(dst, src);
        }
        return src;
    }

    /** BLEND_LINE switch (r_defs.h): line blend modes 0..9. */
    static int blendLinePixel(int dst, int src, int kind, int lineBlendMode) {
        switch (kind) {
            case 1:
                return blendAdd(dst, src);
            case 2:
                return blendMax(dst, src);
            case 3:
                return blendAvg(dst, src);
            case 4:
                return blendSub(dst, src);
            case 5:
                return blendSub(src, dst);
            case 6:
                return blendMul(dst, src);
            case 7:
                return blendAdj(dst, src, 255 - ((lineBlendMode >> 8) & 0xFF));
            case 8:
                return ((dst ^ src) & 0xFFFFFF) | 0xFF000000;
            case 9:
                return blendMin(dst, src);
            default:
                return src;
        }
    }

    static void plotBlend(int[] fb, int x, int y, int argb, int kind, int lineBlendMode) {
        if (x < 0 || y < 0 || x >= W || y >= H) {
            return;
        }
        int i = y * W + x;
        fb[i] = blendLinePixel(fb[i], argb, kind, lineBlendMode);
    }

    /**
     * Faithful copy of AvsEngine.drawLine (linedraw.cpp line()): Bresenham
     * with clipping and width blocks, blending each covered pixel.
     */
    static void drawLine(int[] fb, int x1, int y1, int x2, int y2,
                         int color, int lw, int blendKind, int lineBlendMode) {
        if ((color & 0xFFFFFF) == 0 && blendKind == 1) {
            return;
        }
        int dy = Math.abs(y2 - y1);
        int dx = Math.abs(x2 - x1);
        if (lw < 1) {
            lw = 1;
        } else if (lw > 255) {
            lw = 255;
        }
        int lw2 = lw / 2;
        if (dx == 0) {
            x1 -= lw2;
            if (x1 + lw >= 0 && x1 < W) {
                int d = Math.max(Math.min(y1, y2), 0);
                int ye = Math.min(Math.max(y1, y2), H - 1);
                if (x1 < 0) {
                    lw += x1;
                    x1 = 0;
                }
                if (x1 + lw >= W) {
                    lw = W - x1;
                }
                int offs = d * W + x1;
                int stride = W - lw;
                if (lw > 0) {
                    while (d++ < ye) {
                        int x = lw;
                        while (x-- > 0) {
                            fb[offs] = blendLinePixel(fb[offs], color, blendKind, lineBlendMode);
                            offs++;
                        }
                        offs += stride;
                    }
                }
            }
            return;
        }
        if (y1 == y2) {
            y1 -= lw2;
            if (y1 + lw >= 0 && y1 < H) {
                int d = Math.max(Math.min(x1, x2), 0);
                int xe = Math.min(Math.max(x1, x2), W - 1);
                if (y1 < 0) {
                    lw += y1;
                    y1 = 0;
                }
                if (y1 + lw >= H) {
                    lw = H - y1;
                }
                int offs = y1 * W + d;
                int stride = W - (xe - d);
                int y = lw;
                while (y-- > 0) {
                    int lt = d;
                    while (lt++ < xe) {
                        fb[offs] = blendLinePixel(fb[offs], color, blendKind, lineBlendMode);
                        offs++;
                    }
                    offs += stride;
                }
            }
            return;
        }
        if (dy <= dx) {
            if (x2 < x1) {
                int t = x1; x1 = x2; x2 = t;
                t = y1; y1 = y2; y2 = t;
            }
            int yincr = y2 > y1 ? 1 : -1;
            int offsincr = y2 > y1 ? W : -W;
            y1 -= lw2;
            int offs = y1 * W + x1;
            int d = dy + dy - dx;
            int eincr = dy + dy;
            int neincr = d - dx;
            if (x2 >= 0 && x1 < W) {
                if (x1 < 0) {
                    int v = yincr * -x1;
                    if (dx != 0) {
                        v = (v * dy) / dx;
                    }
                    y1 += v;
                    offs += v * W - x1;
                    x1 = 0;
                }
                if (x2 > W) {
                    x2 = W;
                }
                while (x1 < x2) {
                    int yp = y1;
                    int ype = y1 + lw;
                    int noffs = offs;
                    if (yp < 0) {
                        noffs -= yp * W;
                        yp = 0;
                    }
                    if (ype > H) {
                        ype = H;
                    }
                    while (yp++ < ype) {
                        fb[noffs] = blendLinePixel(fb[noffs], color, blendKind, lineBlendMode);
                        noffs += W;
                    }
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        y1 += yincr;
                        offs += offsincr;
                    }
                    offs++;
                    x1++;
                }
            }
        } else {
            if (y2 < y1) {
                int t = x1; x1 = x2; x2 = t;
                t = y1; y1 = y2; y2 = t;
            }
            int yincr = x2 > x1 ? 1 : -1;
            int d = dx + dx - dy;
            int eincr = dx + dx;
            int neincr = d - dy;
            x1 -= lw2;
            int offs = y1 * W + x1;
            if (y2 >= 0 && y1 < H) {
                if (y1 < 0) {
                    int v = yincr * -y1;
                    if (dy != 0) {
                        v = (v * dx) / dy;
                    }
                    x1 += v;
                    offs += v - y1 * W;
                    y1 = 0;
                }
                if (y2 > H) {
                    y2 = H;
                }
                while (y1 < y2) {
                    int xp = x1;
                    int xpe = x1 + lw;
                    int noffs = offs;
                    if (xp < 0) {
                        noffs -= xp;
                        xp = 0;
                    }
                    if (xpe > W) {
                        xpe = W;
                    }
                    while (xp++ < xpe) {
                        fb[noffs] = blendLinePixel(fb[noffs], color, blendKind, lineBlendMode);
                        noffs++;
                    }
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        x1 += yincr;
                        offs += yincr;
                    }
                    offs += W;
                    y1++;
                }
            }
        }
    }

    // ---- sampling ----

    static int sampleClamp(int[] src, int x, int y) {
        int cx = Math.max(0, Math.min(W - 1, x));
        int cy = Math.max(0, Math.min(H - 1, y));
        return src[cy * W + cx];
    }

    static int sampleBilinear(int[] src, float fx, float fy) {
        int x0 = (int) fx;
        if (fx < 0f && fx > -2147483648f && fx < x0) {
            x0--;
        }
        int y0 = (int) fy;
        if (fy < 0f && fy > -2147483648f && fy < y0) {
            y0--;
        }
        float tx = fx - x0;
        float ty = fy - y0;
        int x1 = x0 + 1;
        int y1 = y0 + 1;
        int c00 = sampleClamp(src, x0, y0);
        int c10 = sampleClamp(src, x1, y0);
        int c01 = sampleClamp(src, x0, y1);
        int c11 = sampleClamp(src, x1, y1);
        int r = bilinearChannel(c00, c10, c01, c11, 16, tx, ty);
        int g = bilinearChannel(c00, c10, c01, c11, 8, tx, ty);
        int b = bilinearChannel(c00, c10, c01, c11, 0, tx, ty);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    private static int bilinearChannel(int c00, int c10, int c01, int c11,
                                       int shift, float tx, float ty) {
        float v00 = (c00 >> shift) & 0xFF;
        float v10 = (c10 >> shift) & 0xFF;
        float v01 = (c01 >> shift) & 0xFF;
        float v11 = (c11 >> shift) & 0xFF;
        float v = v00 * (1 - tx) * (1 - ty) + v10 * tx * (1 - ty)
                + v01 * (1 - tx) * ty + v11 * tx * ty;
        return clamp255(Math.round(v));
    }

    // ---- whole-frame effects ----

    static void clear(int[] fb, int color) {
        for (int i = 0; i < fb.length; i++) {
            fb[i] = color;
        }
    }

    /** Blur; writes into fbout and returns fbout (the new current frame). */
    static int[] blur(int[] fb, int[] fbout, int roundmode) {
        int[][] taps = roundmode == 0 ? BLUR_TAPS_4 : BLUR_TAPS_8;
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                int c = fb[y * W + x];
                int r = (c >> 16) & 0xFF;
                int g = (c >> 8) & 0xFF;
                int b = c & 0xFF;
                int wr = 0;
                int wg = 0;
                int wb = 0;
                boolean interior = x > 0 && x < W - 1 && y > 0 && y < H - 1;
                int base = y * W + x;
                for (int[] tap : taps) {
                    int cc = interior ? fb[base + tap[1] * W + tap[0]]
                            : sampleClamp(fb, x + tap[0], y + tap[1]);
                    wr += (cc >> 16) & 0xFF;
                    wg += (cc >> 8) & 0xFF;
                    wb += cc & 0xFF;
                }
                int div = taps.length + 4;
                r = (r * 4 + wr) / div;
                g = (g * 4 + wg) / div;
                b = (b * 4 + wb) / div;
                fbout[y * W + x] = 0xFF000000 | (r << 16) | (g << 8) | b;
            }
        }
        return fbout;
    }

    /** OneTone as in AvsEngine.fxOnetone. */
    static void onetone(int[] fb, int colorArgb, int blend, int blendavg, boolean invert) {
        int cr = (colorArgb >> 16) & 0xFF;
        int cg = (colorArgb >> 8) & 0xFF;
        int cb = colorArgb & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int depth = Math.max(r, Math.max(g, b));
            if (invert) {
                depth = 255 - depth;
            }
            int out = 0xFF000000 | (((cr * depth) / 255) << 16)
                    | (((cg * depth) / 255) << 8) | ((cb * depth) / 255);
            fb[i] = applyBlend(c, out, blend, blendavg);
        }
    }

    static void fastbright(int[] fb, int dir) {
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            if (dir == 0) {
                r = Math.min(255, r * 2);
                g = Math.min(255, g * 2);
                b = Math.min(255, b * 2);
            } else {
                r /= 2;
                g /= 2;
                b /= 2;
            }
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
    }

    /** Mirror (r_mirror.cpp) in place; orig is a scratch array of length N. */
    static void mirror(int[] fb, int[] orig, int mirrorMode) {
        int halfW = W / 2;
        int halfH = H / 2;
        System.arraycopy(fb, 0, orig, 0, N);
        if ((mirrorMode & 4) != 0) {
            for (int y = 0; y < H; y++) {
                for (int x = 0; x < halfW; x++) {
                    fb[y * W + (W - 1 - x)] = orig[y * W + x];
                }
            }
        }
        if ((mirrorMode & 8) != 0) {
            for (int y = 0; y < H; y++) {
                for (int x = halfW; x < W; x++) {
                    fb[y * W + (W - 1 - x)] = orig[y * W + x];
                }
            }
        }
        if ((mirrorMode & 1) != 0) {
            for (int y = 0; y < halfH; y++) {
                System.arraycopy(orig, y * W, fb, (H - 1 - y) * W, W);
            }
        }
        if ((mirrorMode & 2) != 0) {
            for (int y = halfH; y < H; y++) {
                System.arraycopy(orig, y * W, fb, (H - 1 - y) * W, W);
            }
        }
    }

    /** ColorFade with fixed fader positions (enabled without beat smoothing). */
    static void colorFade(int[] fb, int fs1, int fs2, int fs3) {
        int[][] ft = {
                {fs3, fs2, fs1},
                {fs2, fs1, fs3},
                {fs1, fs3, fs2},
                {fs3, fs3, fs3}};
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int xp = g - b;
            int yp = b - r;
            int region;
            if (xp > 0 && xp > -yp) {
                region = 0;
            } else if (yp < 0 && xp < -yp) {
                region = 1;
            } else if (xp < 0 && yp > 0) {
                region = 2;
            } else {
                region = 3;
            }
            int[] t = ft[region];
            r = clamp255(r + t[0]);
            g = clamp255(g + t[1]);
            b = clamp255(b + t[2]);
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
    }

    /** Contrast as in AvsEngine.fxContrast. */
    static void contrast(int[] fb, int enabled, int clipArgb, int clipOutArgb, int dist) {
        long lim = (long) dist * dist;
        int cr = (clipArgb >> 16) & 0xFF;
        int cg = (clipArgb >> 8) & 0xFF;
        int cb = clipArgb & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            boolean hit;
            if (enabled == 1) {
                hit = r <= cr && g <= cg && b <= cb;
            } else if (enabled == 2) {
                hit = r >= cr && g >= cg && b >= cb;
            } else {
                long dr = r - cr;
                long dg = g - cg;
                long db = b - cb;
                hit = dr * dr + dg * dg + db * db <= lim;
            }
            if (hit) {
                fb[i] = clipOutArgb;
            }
        }
    }

    /** Fadeout as in AvsEngine.fxFadeOut (color 0: channel subtraction). */
    static void fadeOut(int[] fb, int fadelen, int color) {
        if (fadelen == 0) {
            return;
        }
        if (color != 0) {
            int tr = (color >> 16) & 0xFF;
            int tg = (color >> 8) & 0xFF;
            int tb = color & 0xFF;
            float f = fadelen / 256f;
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i];
                int r = (c >> 16) & 0xFF;
                int g = (c >> 8) & 0xFF;
                int b = c & 0xFF;
                r = Math.round(r + (tr - r) * f);
                g = Math.round(g + (tg - g) * f);
                b = Math.round(b + (tb - b) * f);
                fb[i] = 0xFF000000 | (clamp255(r) << 16) | (clamp255(g) << 8)
                        | clamp255(b);
            }
        } else {
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i];
                int r = Math.max(0, ((c >> 16) & 0xFF) - fadelen);
                int g = Math.max(0, ((c >> 8) & 0xFF) - fadelen);
                int b = Math.max(0, (c & 0xFF) - fadelen);
                fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
            }
        }
    }

    /**
     * List blend as in AvsEngine.applyListBlend (blend modes 1..12). The
     * global buffers array is passed for mode 12.
     */
    static void applyListBlend(int[] dst, int[] src, int mode, int alphaVal,
                               int bufferIndex, int invert, int[][] globalBuffers) {
        int n = Math.min(dst.length, src.length);
        switch (mode) {
            case 1:
                System.arraycopy(src, 0, dst, 0, n);
                break;
            case 2:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAvg(dst[i], src[i]);
                }
                break;
            case 3:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMax(dst[i], src[i]);
                }
                break;
            case 4:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAdd(dst[i], src[i]);
                }
                break;
            case 5:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendSub(dst[i], src[i]);
                }
                break;
            case 6:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendSub(src[i], dst[i]);
                }
                break;
            case 7:
                for (int y = 0; y < H; y += 2) {
                    System.arraycopy(src, y * W, dst, y * W,
                            Math.min(W, n - y * W));
                }
                break;
            case 8:
                for (int i = 0; i < n; i++) {
                    if (((i % W) & 1) == ((i / W) & 1)) {
                        dst[i] = src[i];
                    }
                }
                break;
            case 9:
                for (int i = 0; i < n; i++) {
                    dst[i] = (dst[i] ^ src[i]) | 0xFF000000;
                }
                break;
            case 10: {
                int a = Math.max(0, Math.min(255, alphaVal));
                for (int i = 0; i < n; i++) {
                    dst[i] = blendAdj(dst[i], src[i], a);
                }
                break;
            }
            case 11:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMul(dst[i], src[i]);
                }
                break;
            case 12: {
                int idx = Math.max(0, Math.min(GLOBAL_BUFFERS - 1, bufferIndex));
                int[] buf = globalBuffers[idx];
                if (buf != null) {
                    for (int i = 0; i < n; i++) {
                        int c = buf[i];
                        int r = (c >> 16) & 0xFF;
                        int g = (c >> 8) & 0xFF;
                        int b = c & 0xFF;
                        int m = Math.max(r, Math.max(g, b));
                        int depth = invert != 0 ? 255 - m : m;
                        dst[i] = blendAdj(dst[i], src[i], depth);
                    }
                }
                break;
            }
            case 13:
                for (int i = 0; i < n; i++) {
                    dst[i] = blendMin(dst[i], src[i]);
                }
                break;
            default:
                break;
        }
    }

    // ---- Dynamic Movement grid + render ----

    static void dmGrid(Eel.Context ctx, Eel.Program point, int gx, int gy,
                       int rectcoords, int wrap,
                       float[] gridX, float[] gridY, float[] gridA) {
        float maxD = (float) (Math.sqrt((double) W * W + (double) H * H) * 0.5);
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                float xd = -W / 2f + (gx > 1 ? i * (float) W / (gx - 1) : 0f);
                float yd = -H / 2f + (gy > 1 ? j * (float) H / (gy - 1) : 0f);
                ctx.set("x", gx > 1 ? (xd * 2f / W) : 0f);
                ctx.set("y", gy > 1 ? (yd * 2f / H) : 0f);
                ctx.set("d", maxD > 0 ? (float) Math.sqrt(xd * xd + yd * yd) / maxD : 0f);
                ctx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                if (point != null) {
                    point.exec(ctx);
                }
                float sx;
                float sy;
                if (rectcoords == 0) {
                    float d = ctx.get("d") * maxD;
                    float r = ctx.get("r") - (float) Math.PI * 0.5f;
                    sx = W / 2f + (float) Math.cos(r) * d;
                    sy = H / 2f + (float) Math.sin(r) * d;
                } else {
                    sx = (ctx.get("x") + 1f) * W * 0.5f;
                    sy = (ctx.get("y") + 1f) * H * 0.5f;
                }
                if (wrap == 0) {
                    sx = Math.max(0f, Math.min(W - 1, sx));
                    sy = Math.max(0f, Math.min(H - 1, sy));
                }
                int gi = j * gx + i;
                gridX[gi] = sx;
                gridY[gi] = sy;
                gridA[gi] = clamp01(ctx.get("alpha"));
            }
        }
    }

    /**
     * Applies a Dynamic Movement grid like AvsEngine.fxDynamicMovement.
     * Returns the resulting current framebuffer (fbout for the normal
     * path, fb itself for the in-place nomove path).
     */
    static int[] dmRender(int[] fb, int[] fbout, int[] src, int gx, int gy,
                          int subpixel, int blend, int wrap, int nomove,
                          float[] gridX, float[] gridY, float[] gridA) {
        int[] colI0 = new int[W];
        float[] colFx = new float[W];
        float[] colOneFx = new float[W];
        for (int x = 0; x < W; x++) {
            float gxf = gx > 1 ? x * (float) (gx - 1) / (W - 1) : 0f;
            int i0 = Math.min((int) gxf, gx - 2);
            float fx2 = gxf - i0;
            colI0[x] = i0;
            colFx[x] = fx2;
            colOneFx[x] = 1f - fx2;
        }
        for (int y = 0; y < H; y++) {
            float gyf = gy > 1 ? y * (float) (gy - 1) / (H - 1) : 0f;
            int j0 = Math.min((int) gyf, gy - 2);
            float fy = gyf - j0;
            float oneFy = 1f - fy;
            for (int x = 0; x < W; x++) {
                int i0 = colI0[x];
                float fx2 = colFx[x];
                float oneFx = colOneFx[x];
                int gb = j0 * gx + i0;
                float al = gridA[gb] * oneFx * oneFy + gridA[gb + 1] * fx2 * oneFy
                        + gridA[gb + gx] * oneFx * fy + gridA[gb + gx + 1] * fx2 * fy;
                int idx = y * W + x;
                if (nomove != 0) {
                    int srcPix = src != null ? src[idx] : 0xFF000000;
                    fb[idx] = blendAdj(fb[idx], srcPix, Math.round(al * 255f));
                    continue;
                }
                float sx = gridX[gb] * oneFx * oneFy + gridX[gb + 1] * fx2 * oneFy
                        + gridX[gb + gx] * oneFx * fy + gridX[gb + gx + 1] * fx2 * fy;
                float sy = gridY[gb] * oneFx * oneFy + gridY[gb + 1] * fx2 * oneFy
                        + gridY[gb + gx] * oneFx * fy + gridY[gb + gx + 1] * fx2 * fy;
                if (wrap != 0) {
                    sx = ((sx % W) + W) % W;
                    sy = ((sy % H) + H) % H;
                }
                int sampled;
                if (subpixel != 0) {
                    sampled = sampleBilinear(src, sx, sy);
                } else {
                    int cx = Math.max(0, Math.min(W - 1, Math.round(sx)));
                    int cy = Math.max(0, Math.min(H - 1, Math.round(sy)));
                    sampled = src[cy * W + cx];
                }
                int out = sampled;
                if (blend != 0) {
                    out = blendAdj(fb[idx], sampled, Math.round(al * 255f));
                }
                fbout[idx] = out;
            }
        }
        return nomove == 0 ? fbout : fb;
    }

    // ---- audio buffers ----

    static void computeSpec(float[] bands, float[] spec576) {
        int n = bands == null ? 0 : bands.length;
        for (int i = 0; i < SPEC_POINTS; i++) {
            if (n == 0) {
                spec576[i] = 0f;
                continue;
            }
            float pos = (float) i / (SPEC_POINTS - 1) * (n - 1);
            int lo = (int) pos;
            int hi = Math.min(lo + 1, n - 1);
            float f = pos - lo;
            spec576[i] = bands[lo] * (1f - f) + bands[hi] * f;
        }
    }

    static void computeWave(float[] wave, float[] wave576) {
        int wn = wave == null ? 0 : wave.length;
        if (wn == 0) {
            for (int i = 0; i < SPEC_POINTS; i++) {
                wave576[i] = 0f;
            }
            return;
        }
        if (wn == 2048) {
            // 2048/576 reduces to 32/9; exact and avoids long division.
            for (int i = 0; i < SPEC_POINTS; i++) {
                float s = wave[(i * 32) / 9];
                wave576[i] = s < -1f ? -1f : (s > 1f ? 1f : s);
            }
            return;
        }
        if (wn <= 1000000) {
            for (int i = 0; i < SPEC_POINTS; i++) {
                float s = wave[(i * wn) / SPEC_POINTS];
                wave576[i] = s < -1f ? -1f : (s > 1f ? 1f : s);
            }
            return;
        }
        for (int i = 0; i < SPEC_POINTS; i++) {
            int idx = (int) ((long) i * wn / SPEC_POINTS);
            float s = wave[idx];
            wave576[i] = s < -1f ? -1f : Math.min(s, 1f);
        }
    }

    static float clamp01Arg(float v) {
        return v < 0f ? 0f : Math.min(v, 1f);
    }

    static float waveAt(float[] wave576, float frac) {
        float pos = clamp01Arg(frac) * (SPEC_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, SPEC_POINTS - 1);
        float f = pos - lo;
        return wave576[lo] * (1f - f) + wave576[hi] * f;
    }

    static float specAt(float[] spec576, float frac) {
        float pos = clamp01Arg(frac) * (SPEC_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, SPEC_POINTS - 1);
        float f = pos - lo;
        return spec576[lo] * (1f - f) + spec576[hi] * f;
    }

    static float avgBands(float[] bands, int lo, int hi) {
        if (bands == null || bands.length == 0) {
            return 0f;
        }
        int a = Math.max(0, lo);
        int b = Math.min(bands.length, hi);
        if (b <= a) {
            return 0f;
        }
        float sum = 0f;
        for (int i = a; i < b; i++) {
            sum += bands[i];
        }
        return sum / (b - a);
    }

    /** Updates audio6 = {bass, mid, treb, bassAtt, midAtt, trebAtt} like computeInputs. */
    static void computeAudio(float[] bands, float[] audio6) {
        float bass = avgBands(bands, 0, 6);
        float mid = avgBands(bands, 8, 24);
        float treb = avgBands(bands, 32, 56);
        audio6[3] += (bass - audio6[3]) * (bass > audio6[3] ? 0.2f : 0.02f);
        audio6[4] += (mid - audio6[4]) * (mid > audio6[4] ? 0.2f : 0.02f);
        audio6[5] += (treb - audio6[5]) * (treb > audio6[5] ? 0.2f : 0.02f);
        audio6[0] = bass;
        audio6[1] = mid;
        audio6[2] = treb;
    }

    /** setCommonVars from AvsEngine with the fixed 320x200 size. */
    static void setCommonVars(Eel.Context ctx, boolean beat, float frame,
                              float time, float[] audio6) {
        ctx.set("w", W);
        ctx.set("h", H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frame);
        ctx.set("time", time);
        ctx.set("bass", audio6[0]);
        ctx.set("mid", audio6[1]);
        ctx.set("treb", audio6[2]);
        ctx.set("bass_att", audio6[3]);
        ctx.set("mid_att", audio6[4]);
        ctx.set("treb_att", audio6[5]);
    }

    // ---- Stack (r_stack) ----

    static void applyStackBlend(int[] dst, int[] src, int blend, int adjblend) {
        switch (blend) {
            case 1:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAvg(dst[i], src[i]);
                }
                break;
            case 2:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAdd(dst[i], src[i]);
                }
                break;
            case 3:
                for (int y = 0; y < H; y++) {
                    for (int x = (y & 1); x < W; x += 2) {
                        dst[y * W + x] = src[y * W + x];
                    }
                }
                break;
            case 4:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendSub(dst[i], src[i]);
                }
                break;
            case 5:
                for (int y = 0; y < H; y += 2) {
                    System.arraycopy(src, y * W, dst, y * W, W);
                }
                break;
            case 6:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = (dst[i] ^ src[i]) | 0xFF000000;
                }
                break;
            case 7:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMax(dst[i], src[i]);
                }
                break;
            case 8:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMin(dst[i], src[i]);
                }
                break;
            case 9:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendSub(src[i], dst[i]);
                }
                break;
            case 10:
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendMul(dst[i], src[i]);
                }
                break;
            case 11: {
                int a = Math.max(0, Math.min(255,
                        Math.round(adjblend / 100f * 255f)));
                for (int i = 0; i < dst.length; i++) {
                    dst[i] = blendAdj(dst[i], src[i], a);
                }
                break;
            }
            default:
                System.arraycopy(src, 0, dst, 0, Math.min(src.length, dst.length));
                break;
        }
    }

    /**
     * One Stack effect. buf may be null when dir==1 (buffer not created yet);
     * in that case the reference returns without touching fb. dirState[0] is
     * the effect's dirCh toggle (for dir >= 2).
     */
    static void stack(int[] fb, int[] buf, int dir, int blend, int adjblend,
                      int[] dirState) {
        if (buf == null) {
            return;
        }
        int tDir;
        if (dir < 2) {
            tDir = dir;
        } else {
            tDir = (dir & 1) ^ dirState[0];
            dirState[0] ^= 1;
        }
        int[] src = tDir == 0 ? fb : buf;
        int[] dst = tDir == 0 ? buf : fb;
        applyStackBlend(dst, src, blend, adjblend);
    }

    // ---- Brightness (r_brightness) ----

    static void brightness(int[] fb, int blend, int blendavg, float fr, float fg,
                           float fb2, int exclude, int colorArgb, int distance) {
        int cr = (colorArgb >> 16) & 0xFF;
        int cg = (colorArgb >> 8) & 0xFF;
        int cb = colorArgb & 0xFF;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = clamp255(Math.round(((c >> 16) & 0xFF) * fr));
            int g = clamp255(Math.round(((c >> 8) & 0xFF) * fg));
            int b = clamp255(Math.round((c & 0xFF) * fb2));
            int out = 0xFF000000 | (r << 16) | (g << 8) | b;
            if (exclude != 0) {
                int dr = r - cr;
                int dg = g - cg;
                int db = b - cb;
                if (dr * dr + dg * dg + db * db <= distance * distance) {
                    continue;
                }
            }
            fb[i] = applyBlend(c, out, blend, blendavg);
        }
    }

    // ---- Convolution Filter 7x7 (Holden03) ----

    static void convolution(int[] fb, int[] fbout, int[] ints, int[] scratch) {
        int padW = W + 6;
        int[] padded = scratch;
        for (int y = 0; y < H + 6; y++) {
            int sy = Math.max(0, Math.min(H - 1, y - 3));
            int srcRow = sy * W;
            int dstRow = y * padW;
            System.arraycopy(fb, srcRow, padded, dstRow + 3, W);
            int first = fb[srcRow];
            int last = fb[srcRow + W - 1];
            padded[dstRow] = first;
            padded[dstRow + 1] = first;
            padded[dstRow + 2] = first;
            padded[dstRow + W + 3] = last;
            padded[dstRow + W + 4] = last;
            padded[dstRow + W + 5] = last;
        }
        int wrap = ints[1] == 1 ? 1 : 0;
        int absolute = ints[2] == 1 ? 1 : 0;
        int twoPass = ints[3] == 1 ? 1 : 0;
        int bias = ints[53];
        int scale = ints[54];
        if (scale == 0) {
            scale = 1;
        }
        int[] tapOff = new int[49];
        int[] tapOff2 = new int[49];
        int[] tapVal = new int[49];
        int tapCount = 0;
        for (int ky = 0; ky < 7; ky++) {
            for (int kx = 0; kx < 7; kx++) {
                int kv = ints[4 + ky * 7 + kx];
                if (kv == 0) {
                    continue;
                }
                tapOff[tapCount] = (ky - 3) * padW + (kx - 3);
                tapOff2[tapCount] = (kx - 3) * padW + (3 - ky);
                tapVal[tapCount] = kv;
                tapCount++;
            }
        }
        long bias256 = (long) bias * 256L;
        for (int y = 0; y < H; y++) {
            int base = (y + 3) * padW + 3;
            for (int x = 0; x < W; x++) {
                long accR = bias256;
                long accG = bias256;
                long accB = bias256;
                int idx = base + x;
                for (int t = 0; t < tapCount; t++) {
                    int kv = tapVal[t];
                    int p = padded[idx + tapOff[t]];
                    accR += (long) kv * ((p >> 16) & 0xFF);
                    accG += (long) kv * ((p >> 8) & 0xFF);
                    accB += (long) kv * (p & 0xFF);
                    if (twoPass != 0) {
                        int p2 = padded[idx + tapOff2[t]];
                        accR += (long) kv * ((p2 >> 16) & 0xFF);
                        accG += (long) kv * ((p2 >> 8) & 0xFF);
                        accB += (long) kv * (p2 & 0xFF);
                    }
                }
                if (twoPass != 0) {
                    accR += bias256;
                    accG += bias256;
                    accB += bias256;
                }
                fbout[y * W + x] = 0xFF000000
                        | (convoFinish(accR, scale, wrap != 0, absolute != 0) << 16)
                        | (convoFinish(accG, scale, wrap != 0, absolute != 0) << 8)
                        | convoFinish(accB, scale, wrap != 0, absolute != 0);
            }
        }
    }

    private static int convoFinish(long acc, int scale, boolean wrap,
                                   boolean absolute) {
        long v = acc / scale;
        if (absolute) {
            v = Math.abs(v);
        }
        if (wrap && !absolute) {
            return (int) (v & 0xFF);
        }
        if (v < 0) {
            return 0;
        }
        return v > 255 ? 255 : (int) v;
    }

    // ---- Blitter FB / zoom (r_blitter) ----

    static int sampleWrapped(int[] src, float sx, float sy, boolean subpixel) {
        float wx = ((sx % W) + W) % W;
        float wy = ((sy % H) + H) % H;
        if (subpixel) {
            int x0 = (int) wx;
            int y0 = (int) wy;
            float tx = wx - x0;
            float ty = wy - y0;
            int x1 = (x0 + 1) % W;
            int y1 = (y0 + 1) % H;
            int c00 = src[y0 * W + x0];
            int c10 = src[y0 * W + x1];
            int c01 = src[y1 * W + x0];
            int c11 = src[y1 * W + x1];
            int r = bilinearChannel(c00, c10, c01, c11, 16, tx, ty);
            int g = bilinearChannel(c00, c10, c01, c11, 8, tx, ty);
            int b = bilinearChannel(c00, c10, c01, c11, 0, tx, ty);
            return 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        return src[Math.round(wy) % H * W + Math.round(wx) % W];
    }

    /** Blitter FB (zoom about centre). Returns true when buffers swap. */
    static boolean blitterFb(int[] fb, int[] fbout, int[] countState, int scale,
                             int scale2, int blend, int beatch, int subpixel,
                             boolean beat) {
        if (beat && beatch != 0) {
            countState[0] = scale2;
        }
        int fval;
        if (scale < scale2) {
            fval = Math.max(countState[0], scale);
            countState[0] -= 3;
        } else {
            fval = Math.min(countState[0], scale);
            countState[0] += 3;
        }
        if (fval < 0) {
            fval = 0;
        }
        if (fval == 32) {
            return false;
        }
        float scaleFactor = fval / 32f;
        float cx = W / 2f;
        float cy = H / 2f;
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                float sx = cx + (x - cx) * scaleFactor;
                float sy = cy + (y - cy) * scaleFactor;
                int sampled = sampleWrapped(fb, sx, sy, subpixel != 0);
                fbout[y * W + x] = blend != 0
                        ? blendAvg(fb[y * W + x], sampled) : sampled;
            }
        }
        return true;
    }

    // ---- Channel Shift (grandchild APE) ----

    static final int CHAN_RGB = 1183;
    static final int CHAN_RBG = 1020;
    static final int CHAN_GBR = 1018;
    static final int CHAN_GRB = 1022;
    static final int CHAN_BRG = 1019;
    static final int CHAN_BGR = 1021;
    private static final int[] CHAN_MODES = {
            CHAN_RGB, CHAN_RBG, CHAN_GBR, CHAN_GRB, CHAN_BRG, CHAN_BGR};
    private static final int[] CHAN_PERM_RBG = {0, 2, 1};
    private static final int[] CHAN_PERM_GBR = {1, 2, 0};
    private static final int[] CHAN_PERM_GRB = {1, 0, 2};
    private static final int[] CHAN_PERM_BRG = {2, 0, 1};
    private static final int[] CHAN_PERM_BGR = {2, 1, 0};

    static void channelShift(int[] fb, int[] modeState, int onbeat, boolean beat,
                             java.util.Random random) {
        int mode = modeState[0];
        if (onbeat != 0 && beat) {
            mode = CHAN_MODES[random.nextInt(CHAN_MODES.length)];
            modeState[0] = mode;
        }
        int[] perm;
        switch (mode) {
            case CHAN_RBG: perm = CHAN_PERM_RBG; break;
            case CHAN_GBR: perm = CHAN_PERM_GBR; break;
            case CHAN_GRB: perm = CHAN_PERM_GRB; break;
            case CHAN_BRG: perm = CHAN_PERM_BRG; break;
            case CHAN_BGR: perm = CHAN_PERM_BGR; break;
            default: return;
        }
        int p0 = perm[0];
        int p1 = perm[1];
        int p2 = perm[2];
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = (c >> 16) & 0xFF;
            int g = (c >> 8) & 0xFF;
            int b = c & 0xFF;
            int nr = p0 == 0 ? r : p0 == 1 ? g : b;
            int ng = p1 == 0 ? r : p1 == 1 ? g : b;
            int nb = p2 == 0 ? r : p2 == 1 ? g : b;
            fb[i] = 0xFF000000 | (nr << 16) | (ng << 8) | nb;
        }
    }

    // ---- Multiplier (grandchild APE) ----

    private static final float[] MULTIPLIER_FACTORS = {
            1f, 8f, 4f, 2f, 0.5f, 0.25f, 0.125f, 1f};

    static void multiplier(int[] fb, int ml) {
        if (ml == 0 || ml == 7) {
            for (int i = 0; i < fb.length; i++) {
                int c = fb[i] & 0xFFFFFF;
                boolean white = ml == 0 ? c != 0 : c == 0xFFFFFF;
                fb[i] = white ? 0xFFFFFFFF : 0xFF000000;
            }
            return;
        }
        float f = ml >= 1 && ml <= 6 ? MULTIPLIER_FACTORS[ml] : 1f;
        for (int i = 0; i < fb.length; i++) {
            int c = fb[i];
            int r = clamp255(Math.round(((c >> 16) & 0xFF) * f));
            int g = clamp255(Math.round(((c >> 8) & 0xFF) * f));
            int b = clamp255(Math.round((c & 0xFF) * f));
            fb[i] = 0xFF000000 | (r << 16) | (g << 8) | b;
        }
    }

    // ---- ColorMap (grandchild APE; static map0 for cmCycle==0) ----

    private static int colormapKey(int mode, int pixel) {
        int r = (pixel >> 16) & 0xFF;
        int g = (pixel >> 8) & 0xFF;
        int b = pixel & 0xFF;
        switch (mode) {
            case 0: return r;
            case 1: return g;
            case 2: return b;
            case 3: return Math.min((r + g + b) / 2, 255);
            case 4: return Math.max(r, Math.max(g, b));
            default: return (r + g + b) / 3;
        }
    }

    private static int blendAdjustableLut(int src1, int src2, int param) {
        int v = param & 0xFF;
        int iv = 0xFF - v;
        int r = (((src1 >> 16) & 0xFF) * v) / 255
                + (((src2 >> 16) & 0xFF) * iv) / 255;
        int g = (((src1 >> 8) & 0xFF) * v) / 255
                + (((src2 >> 8) & 0xFF) * iv) / 255;
        int b = ((src1 & 0xFF) * v) / 255
                + ((src2 & 0xFF) * iv) / 255;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    static void colormap(int[] fb, int[] map, int key, int blend, int alpha) {
        for (int i = 0; i < fb.length; i++) {
            int p = fb[i];
            int mapped = map[colormapKey(key, p)] & 0xFFFFFF;
            int out;
            switch (blend) {
                case 1: out = blendAdd(p, mapped); break;
                case 2: out = blendMax(p, mapped); break;
                case 3: out = blendMin(p, mapped); break;
                case 4: out = blendAvg(p, mapped); break;
                case 5: out = blendSub(p, mapped); break;
                case 6: out = blendSub(mapped, p); break;
                case 7: out = blendMul(p, mapped); break;
                case 8: out = (p ^ mapped) | 0xFF000000; break;
                case 9: out = blendAdjustableLut(mapped, p, alpha); break;
                default: out = mapped | 0xFF000000; break;
            }
            fb[i] = out;
        }
    }

    // ---- ColorFade with state (r_colorfade) ----

    static void colorFadeEx(int[] fb, int[] pos, int enabled, int[] faders,
                            int[] beatfaders, boolean beat, java.util.Random random) {
        if (pos[0] < faders[0]) pos[0]++;
        if (pos[1] < faders[2]) pos[1]++;
        if (pos[2] < faders[1]) pos[2]++;
        if (pos[0] > faders[0]) pos[0]--;
        if (pos[1] > faders[2]) pos[1]--;
        if (pos[2] > faders[1]) pos[2]--;
        if ((enabled & 4) == 0) {
            System.arraycopy(faders, 0, pos, 0, 3);
        } else if (beat && (enabled & 2) != 0) {
            pos[0] = random.nextInt(32) - 6;
            pos[1] = random.nextInt(64) - 32;
            if (pos[1] < 0 && pos[1] > -16) {
                pos[1] = -32;
            }
            if (pos[1] >= 0 && pos[1] < 16) {
                pos[1] = 32;
            }
            pos[2] = random.nextInt(32) - 6;
        } else if (beat) {
            System.arraycopy(beatfaders, 0, pos, 0, 3);
        }
        colorFade(fb, pos[0], pos[1], pos[2]);
    }

    // ---- Trans / Movement (r_trans) ----

    private static int packTrans(double tmp1, double tmp2, boolean subpixel, int wrap) {
        if (subpixel) {
            int oh = (int) tmp1;
            int ow = (int) tmp2;
            int xpartial = (int) (32.0 * (tmp2 - ow));
            int ypartial = (int) (32.0 * (tmp1 - oh));
            if (wrap != 0) {
                ow %= (W - 1);
                oh %= (H - 1);
                if (ow < 0) {
                    ow += W - 1;
                }
                if (oh < 0) {
                    oh += H - 1;
                }
            } else {
                if (ow < 0) {
                    xpartial = 0;
                    ow = 0;
                }
                if (ow >= W - 1) {
                    xpartial = 31;
                    ow = W - 2;
                }
                if (oh < 0) {
                    ypartial = 0;
                    oh = 0;
                }
                if (oh >= H - 1) {
                    ypartial = 31;
                    oh = H - 2;
                }
            }
            return (ow + oh * W) | (ypartial << 22) | (xpartial << 27);
        }
        tmp1 += 0.5;
        tmp2 += 0.5;
        int oh = (int) tmp1;
        int ow = (int) tmp2;
        if (wrap != 0) {
            ow %= W;
            oh %= H;
            if (ow < 0) {
                ow += W;
            }
            if (oh < 0) {
                oh += H;
            }
        } else {
            if (ow < 0) {
                ow = 0;
            }
            if (ow >= W) {
                ow = W - 1;
            }
            if (oh < 0) {
                oh = 0;
            }
            if (oh >= H) {
                oh = H - 1;
            }
        }
        return ow + oh * W;
    }

    /**
     * Builds the custom Trans table (effect 32767) like
     * AvsEngine.buildTransTable. rect selects rectangular coordinates,
     * otherwise polar d/r are converted after the EEL program runs.
     */
    static int[] buildTransTable(Eel.Context ctx, Eel.Program prog, boolean rect,
                                 boolean subpixel, int wrap) {
        int[] tab = new int[N];
        double maxd = Math.sqrt((double) W * W + (double) H * H) / 2.0;
        double w2 = W / 2.0;
        double h2 = H / 2.0;
        double xsc = 1.0 / w2;
        double ysc = 1.0 / h2;
        ctx.set("sw", W);
        ctx.set("sh", H);
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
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
                double tmp1;
                double tmp2;
                if (!rect) {
                    double dd = ctx.get("d");
                    double rr = ctx.get("r");
                    dd *= maxd;
                    rr -= Math.PI / 2.0;
                    tmp1 = h2 + Math.sin(rr) * dd;
                    tmp2 = w2 + Math.cos(rr) * dd;
                } else {
                    tmp1 = (ctx.get("y") + 1.0) * h2;
                    tmp2 = (ctx.get("x") + 1.0) * w2;
                }
                tab[y * W + x] = packTrans(tmp1, tmp2, subpixel, wrap);
            }
        }
        return tab;
    }

    static void applyTransSubpixel(int[] src, int[] dst, int[] tab, boolean blend) {
        for (int i = 0; i < N; i++) {
            int e = tab[i];
            int offs = e & ((1 << 22) - 1);
            float sx = (offs % W) + ((e >> 27) & 31) / 32f;
            float sy = (offs / W) + ((e >> 22) & 31) / 32f;
            int sampled = sampleBilinear(src, sx, sy);
            dst[i] = blend ? blendAvg(src[i], sampled) : sampled;
        }
    }

    private static int le32(byte[] data, int pos) {
        return (data[pos] & 0xFF) | ((data[pos + 1] & 0xFF) << 8)
                | ((data[pos + 2] & 0xFF) << 16)
                | ((data[pos + 3] & 0xFF) << 24);
    }

    // Minimal uncompressed BMP loader (24/32bpp BI_RGB), returns
    // {{width, height}, pixels} with pixels as 0x00RRGGBB, or null.
    static int[][] decodeBmp(byte[] d) {
        if (d == null || d.length < 54 || d[0] != 'B' || d[1] != 'M') {
            return null;
        }
        int offset = le32(d, 10);
        int headerSize = le32(d, 14);
        if (headerSize < 40) {
            return null;
        }
        int w = le32(d, 18);
        int hRaw = le32(d, 22);
        int bpp = d[28] & 0xFF | ((d[29] & 0xFF) << 8);
        int compression = le32(d, 30);
        if (w <= 0 || hRaw == 0 || (bpp != 24 && bpp != 32) || compression != 0) {
            return null;
        }
        boolean topDown = hRaw < 0;
        int h = Math.abs(hRaw);
        int stride = ((bpp * w + 31) / 32) * 4;
        int bytesPerPixel = bpp / 8;
        int[] pixels = new int[w * h];
        for (int y = 0; y < h; y++) {
            int row = topDown ? y : h - 1 - y;
            int base = offset + row * stride;
            if (base + w * bytesPerPixel > d.length) {
                return null;
            }
            for (int x = 0; x < w; x++) {
                int o = base + x * bytesPerPixel;
                int b = d[o] & 0xFF;
                int g = d[o + 1] & 0xFF;
                int r = d[o + 2] & 0xFF;
                pixels[y * w + x] = (r << 16) | (g << 8) | b;
            }
        }
        return new int[][]{{w, h}, pixels};
    }

    static void applyTransPlain(int[] src, int[] dst, int[] tab, boolean blend) {
        if (blend) {
            for (int i = 0; i < N; i++) {
                dst[i] = blendAvg(src[i], src[tab[i]]);
            }
        } else {
            for (int i = 0; i < N; i++) {
                dst[i] = src[tab[i]];
            }
        }
    }
}
