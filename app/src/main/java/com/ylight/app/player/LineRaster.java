package com.ylight.app.player;

/**
 * CPU-side line rasteriser shared by the GL preset ports.
 *
 * <p>Replicates the reference AVS linedraw.cpp line(): Bresenham steps with
 * blocks of {@code lw} pixels (axis-aligned rectangles covering exactly the
 * pixels the reference blends). The caller turns the accumulated rectangles
 * into GL triangles, so GL blend modes act on the same pixels as AVS.</p>
 */
final class LineRaster {
    LineRaster() {
    }

    LineRaster(boolean strip) {
        this.strip = strip;
    }

    /** 5 floats per vertex: x, y, r, g, b. */
    float[] data = new float[5 * 6 * 256];
    int floats;

    /** Segment boundaries (groups of quads emitted by one raster() call). */
    int[] segStart = new int[256];
    int[] segEnd = new int[256];
    int segCount;

    private int lastX0, lastY0, lastX1, lastY1;
    private float lastR, lastG, lastB;
    private boolean hasLast;

    void clear() {
        floats = 0;
        segCount = 0;
        hasLast = false;
        stripOpen = false;
    }

    /** Single-pixel plot covering exactly pixel (x, y). */
    void plot(int x, int y, float r, float g, float b) {
        int w = AvsCpu.W;
        int h = AvsCpu.H;
        if (x < 0 || y < 0 || x >= w || y >= h) {
            return;
        }
        addRect(x, y, x + 1, y + 1, r, g, b);
    }

    /** raster() plus a segment boundary record (for XOR line passes). */
    void rasterSeg(int x1, int y1, int x2, int y2, int lw,
                   float r, float g, float b) {
        hasLast = false;
        int s0 = floats;
        raster(x1, y1, x2, y2, lw, r, g, b);
        hasLast = false;
        if (floats > s0) {
            if (segCount >= segStart.length) {
                int[] ns = new int[segStart.length * 2];
                int[] ne = new int[segEnd.length * 2];
                System.arraycopy(segStart, 0, ns, 0, segCount);
                System.arraycopy(segEnd, 0, ne, 0, segCount);
                segStart = ns;
                segEnd = ne;
            }
            segStart[segCount] = s0;
            segEnd[segCount] = floats;
            segCount++;
        }
    }

    /** When true, quads are emitted as GL_TRIANGLE_STRIP with packed RGB. */
    boolean strip;
    private boolean stripOpen;
    private float svX, svY, svC;

    void raster(int x1, int y1, int x2, int y2, int lw, float r, float g, float b) {
        int w = AvsCpu.W;
        int h = AvsCpu.H;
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
            if (x1 + lw >= 0 && x1 < w) {
                int d = Math.max(Math.min(y1, y2), 0);
                int ye = Math.min(Math.max(y1, y2), h - 1);
                if (x1 < 0) {
                    lw += x1;
                    x1 = 0;
                }
                if (x1 + lw >= w) {
                    lw = w - x1;
                }
                if (lw > 0 && d < ye) {
                    addRect(x1, d, x1 + lw, ye, r, g, b);
                }
            }
            return;
        }
        if (y1 == y2) {
            y1 -= lw2;
            if (y1 + lw >= 0 && y1 < h) {
                int d = Math.max(Math.min(x1, x2), 0);
                int xe = Math.min(Math.max(x1, x2), w - 1);
                if (y1 < 0) {
                    lw += y1;
                    y1 = 0;
                }
                if (y1 + lw >= h) {
                    lw = h - y1;
                }
                if (lw > 0 && d < xe) {
                    addRect(d, y1, xe, y1 + lw, r, g, b);
                }
            }
            return;
        }
        if (dy <= dx) {
            if (x2 < x1) {
                int t = x1;
                x1 = x2;
                x2 = t;
                t = y1;
                y1 = y2;
                y2 = t;
            }
            int yincr = y2 > y1 ? 1 : -1;
            y1 -= lw2;
            int d = dy + dy - dx;
            int eincr = dy + dy;
            int neincr = d - dx;
            if (x2 >= 0 && x1 < w) {
                if (x1 < 0) {
                    int v = yincr * -x1;
                    if (dx != 0) {
                        v = (v * dy) / dx;
                    }
                    y1 += v;
                    x1 = 0;
                }
                if (x2 > w) {
                    x2 = w;
                }
                int steps = x2 - x1;
                int yLast = y1 + steps * yincr;
                int minY = y1 < yLast ? y1 : yLast;
                int maxY = (y1 > yLast ? y1 : yLast) + lw;
                if (maxY <= 0 || minY >= h) {
                    return;
                }
                int x = x1;
                int runX = x1;
                int runY = y1;
                boolean first = true;
                while (x < x2) {
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        int yp = runY < 0 ? 0 : runY;
                        int ype = runY + lw > h ? h : runY + lw;
                        if (yp < ype) {
                            rectV(runX, yp, x + 1, ype, r, g, b, first);
                            first = false;
                        }
                        y1 += yincr;
                        runX = x + 1;
                        runY = y1;
                    }
                    x++;
                }
                int yp = runY < 0 ? 0 : runY;
                int ype = runY + lw > h ? h : runY + lw;
                if (yp < ype) {
                    rectV(runX, yp, x2, ype, r, g, b, first);
                }
            }
        } else {
            if (y2 < y1) {
                int t = x1;
                x1 = x2;
                x2 = t;
                t = y1;
                y1 = y2;
                y2 = t;
            }
            int yincr = x2 > x1 ? 1 : -1;
            int d = dx + dx - dy;
            int eincr = dx + dx;
            int neincr = d - dy;
            x1 -= lw2;
            if (y2 >= 0 && y1 < h) {
                if (y1 < 0) {
                    int v = yincr * -y1;
                    if (dy != 0) {
                        v = (v * dx) / dy;
                    }
                    x1 += v;
                    y1 = 0;
                }
                if (y2 > h) {
                    y2 = h;
                }
                int steps = y2 - y1;
                int xLast = x1 + steps * yincr;
                int minX = x1 < xLast ? x1 : xLast;
                int maxX = (x1 > xLast ? x1 : xLast) + lw;
                if (maxX <= 0 || minX >= w) {
                    return;
                }
                int y = y1;
                int runY = y1;
                int runX = x1;
                boolean first = true;
                while (y < y2) {
                    if (d < 0) {
                        d += eincr;
                    } else {
                        d += neincr;
                        int xp = runX < 0 ? 0 : runX;
                        int xpe = runX + lw > w ? w : runX + lw;
                        if (xp < xpe) {
                            rectH(xp, runY, xpe, y + 1, r, g, b, first);
                            first = false;
                        }
                        x1 += yincr;
                        runY = y + 1;
                        runX = x1;
                    }
                    y++;
                }
                int xp = runX < 0 ? 0 : runX;
                int xpe = runX + lw > w ? w : runX + lw;
                if (xp < xpe) {
                    rectH(xp, runY, xpe, y2, r, g, b, first);
                }
            }
        }
    }

    private void rectV(int x0, int y0, int x1, int y1, float r, float g, float b,
                       boolean bridge) {
        if (!strip) {
            appendRect(x0, y0, x1, y1, r, g, b);
            return;
        }
        emitQuad(x0, y0, x1, y1, r, g, b, true, bridge);
    }

    private void rectH(int x0, int y0, int x1, int y1, float r, float g, float b,
                       boolean bridge) {
        if (!strip) {
            appendRect(x0, y0, x1, y1, r, g, b);
            return;
        }
        emitQuad(x0, y0, x1, y1, r, g, b, false, bridge);
    }

    private static float packColor(float r, float g, float b) {
        int ri = (int) (r * 255f + 0.5f);
        int gi = (int) (g * 255f + 0.5f);
        int bi = (int) (b * 255f + 0.5f);
        ri = ri < 0 ? 0 : (ri > 255 ? 255 : ri);
        gi = gi < 0 ? 0 : (gi > 255 ? 255 : gi);
        bi = bi < 0 ? 0 : (bi > 255 ? 255 : bi);
        return (float) ((ri << 16) | (gi << 8) | bi);
    }

    private void emitQuad(int x0, int y0, int x1, int y1, float r, float g, float b,
                          boolean vertical, boolean bridge) {
        int need = (stripOpen && bridge ? 6 : 4) * 3;
        if (floats + need > data.length) {
            float[] grown = new float[data.length * 2];
            System.arraycopy(data, 0, grown, 0, floats);
            data = grown;
        }
        float[] d = data;
        int p = floats;
        float c = packColor(r, g, b);
        float bx0, by0, bx1, by1, bx2, by2, bx3, by3;
        if (vertical) {
            bx0 = x0; by0 = y0; bx1 = x0; by1 = y1;
            bx2 = x1; by2 = y0; bx3 = x1; by3 = y1;
        } else {
            bx0 = x0; by0 = y0; bx1 = x1; by1 = y0;
            bx2 = x0; by2 = y1; bx3 = x1; by3 = y1;
        }
        if (stripOpen && bridge) {
            d[p] = svX; d[p + 1] = svY; d[p + 2] = svC;
            p += 3;
            d[p] = bx0; d[p + 1] = by0; d[p + 2] = c;
            p += 3;
        }
        d[p] = bx0; d[p + 1] = by0; d[p + 2] = c;
        d[p + 3] = bx1; d[p + 4] = by1; d[p + 5] = c;
        d[p + 6] = bx2; d[p + 7] = by2; d[p + 8] = c;
        d[p + 9] = bx3; d[p + 10] = by3; d[p + 11] = c;
        floats = p + 12;
        stripOpen = true;
        svX = bx3; svY = by3; svC = c;
        hasLast = false;
    }

    private void appendRect(int x0, int y0, int x1, int y1, float r, float g, float b) {
        if (floats + 30 > data.length) {
            float[] grown = new float[data.length * 2];
            System.arraycopy(data, 0, grown, 0, floats);
            data = grown;
        }
        float[] d = data;
        int p = floats;
        d[p] = x0; d[p + 1] = y0; d[p + 2] = r; d[p + 3] = g; d[p + 4] = b;
        d[p + 5] = x1; d[p + 6] = y0; d[p + 7] = r; d[p + 8] = g; d[p + 9] = b;
        d[p + 10] = x1; d[p + 11] = y1; d[p + 12] = r; d[p + 13] = g; d[p + 14] = b;
        d[p + 15] = x0; d[p + 16] = y0; d[p + 17] = r; d[p + 18] = g; d[p + 19] = b;
        d[p + 20] = x1; d[p + 21] = y1; d[p + 22] = r; d[p + 23] = g; d[p + 24] = b;
        d[p + 25] = x0; d[p + 26] = y1; d[p + 27] = r; d[p + 28] = g; d[p + 29] = b;
        floats = p + 30;
        hasLast = false;
    }

    private void addRect(int x0, int y0, int x1, int y1, float r, float g, float b) {
        // Coalesce axis-aligned Bresenham blocks of the same colour/segment
        // into a single rectangle when they share an edge. Blocks emitted by
        // one segment are disjoint, so coverage and blend counts are identical.
        if (strip) {
            emitQuad(x0, y0, x1, y1, r, g, b, true, true);
            return;
        }
        if (hasLast && r == lastR && g == lastG && b == lastB) {
            if (lastY0 == y0 && lastY1 == y1 && lastX1 == x0 && x1 > lastX1) {
                int base = floats - 30;
                data[base + 5] = x1;
                data[base + 10] = x1;
                data[base + 20] = x1;
                lastX1 = x1;
                return;
            }
            if (lastX0 == x0 && lastX1 == x1 && lastY1 == y0 && y1 > lastY1) {
                int base = floats - 30;
                data[base + 11] = y1;
                data[base + 21] = y1;
                data[base + 26] = y1;
                lastY1 = y1;
                return;
            }
        }
        if (floats + 30 > data.length) {
            float[] grown = new float[data.length * 2];
            System.arraycopy(data, 0, grown, 0, floats);
            data = grown;
        }
        float[] d = data;
        int p = floats;
        d[p] = x0; d[p + 1] = y0; d[p + 2] = r; d[p + 3] = g; d[p + 4] = b;
        d[p + 5] = x1; d[p + 6] = y0; d[p + 7] = r; d[p + 8] = g; d[p + 9] = b;
        d[p + 10] = x1; d[p + 11] = y1; d[p + 12] = r; d[p + 13] = g; d[p + 14] = b;
        d[p + 15] = x0; d[p + 16] = y0; d[p + 17] = r; d[p + 18] = g; d[p + 19] = b;
        d[p + 20] = x1; d[p + 21] = y1; d[p + 22] = r; d[p + 23] = g; d[p + 24] = b;
        d[p + 25] = x0; d[p + 26] = y1; d[p + 27] = r; d[p + 28] = g; d[p + 29] = b;
        floats = p + 30;
        hasLast = true;
        lastX0 = x0;
        lastY0 = y0;
        lastX1 = x1;
        lastY1 = y1;
        lastR = r;
        lastG = g;
        lastB = b;
    }
}
