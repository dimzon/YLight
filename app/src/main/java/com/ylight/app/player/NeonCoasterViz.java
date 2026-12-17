package com.ylight.app.player;

/**
 * GPU (shader) port of UnConeD's "Neon Coaster" (bundle 63).
 *
 * <p>Persistent frame in ping-pong FBO textures: FastBright halve pass then
 * LineMode max-blend 3px SuperScope F3 drawn as GL_MAX quads. The F3 script
 * is the same single SuperScope program on every frame, so its parametric
 * track, spline state and projection are evaluated directly in Java instead
 * of through the generic transpiled EEL program.</p>
 */
final class NeonCoasterViz {
    private static final int W = AvsCpu.W;
    private static final int H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 128 * 1024;
    private static final int POINTS = 480;
    private static final float PI2 = 31.82f;

    private AvsGl agl;
    private final int[] lTex = new int[2], lFbo = new int[2];
    private final LineRaster lineRaster = new LineRaster();
    private int cur;
    private boolean targetsReady;
    private boolean inited;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    // EEL F3 state (init / frame / point persistence)
    private float n = 480f;
    private float tpi;
    private float ox, oy, oz, oox, ooy, ooz;
    private float rrz, mf;
    private float t, u;
    private float rx, ry, rz;
    private float cx, sx, cy, sy, cz, sz;
    private float cr, cg, cb;
    private float w;
    private float hu;
    private float kx, jx, kz, jz, ix, iy, iz;
    private float by, gx, gy;
    private final float[] ptI = new float[POINTS];
    private final float[] rawPx = new float[POINTS];
    private final float[] rawPy = new float[POINTS];
    private final float[] rawPz = new float[POINTS];
    private final float[] sinBright = new float[POINTS];
    private final float[] byFactor = new float[POINTS];
    private final boolean[] directAngle = new boolean[POINTS];
    private final int[] waveIdx = new int[POINTS];

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        lineRaster.strip = true;
    }

    boolean isReady() {
        return agl != null && agl.ready();
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(lTex, lFbo);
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

        int next = 1 - cur;
        agl.fastBright(quad, lFbo[next], lTex[cur], 1);
        cur = next;

        lineRaster.clear();
        runSuperScope(beat);
        agl.drawLinesMode(quad, lFbo[cur], lineRaster, 2, 0x00030002);

        frameIndex++;
        return lTex[cur];
    }

    private static float bandAvg(float[] data, float band, float width) {
        if (data == null || data.length == 0) {
            return 0f;
        }
        int bc = (int) (band * 576f);
        int bw = (int) (width * 576f);
        if (bw < 1) {
            bw = 1;
        }
        bc -= bw / 2;
        if (bc < 0) {
            bw += bc;
            bc = 0;
        }
        if (bc > 575) {
            bc = 575;
        }
        if (bc + bw > data.length) {
            bw = data.length - bc;
        }
        if (bw < 1) {
            return 0f;
        }
        float sum = 0f;
        for (int i = 0; i < bw; i++) {
            sum += data[bc + i];
        }
        return sum / bw;
    }

    private static float sqr(float v) {
        return v * v;
    }

    private static float sgn(float v) {
        return v > 0f ? 1f : v < 0f ? -1f : 0f;
    }

    private void runSuperScope(boolean beat) {
        if (!inited) {
            inited = true;
            n = 480f;
            tpi = (float) Math.acos(-1f);
            ox = 0f;
            oy = 0f;
            oz = 0f;
            oox = 0f;
            ooy = 0f;
            ooz = 0f;
            rrz = 0f;
            mf = ((bandAvg(wave576, 0.7f, 0f) * 200f) % 4f);
            buildPointTables();
        }

        // ---- frame F3.1 ----
        float frameRed = (u < 5.02f || u > 9.86f) ? 1f : 0f;
        rx = ((float) Math.atan2(
                (float) Math.sqrt(Math.max(0f, sqr(ooz - oz) + sqr(oox - ox))),
                ooy - oy)) - 1.57f;
        if (frameRed != 0f) {
            ry = ((float) Math.atan2(ooz - oz, oox - ox)) - 1.57f;
        } else {
            ry = (-1.57f) * sgn(oox - ox);
        }
        float signMod = ((mf % 2f) != 0f) ? 1f : -1f;
        float signSmall = (mf < 2f) ? 1f : -1f;
        rz = rrz + ((1f - frameRed)
                * (1.57f + (((1.57f * sgn(oox - ox)) * signMod) * signSmall)));
        ox = oox;
        oy = ooy;
        oz = ooz;
        t = t + ((1f / n) * signSmall);
        if (t < 0f) {
            t = t + 1f;
        } else if (t > 1f) {
            t = t - 1f;
        }
        u = t * 31.82f;
        cx = (float) Math.cos(rx);
        sx = (float) Math.sin(rx);
        cy = (float) Math.cos(ry);
        sy = (float) Math.sin(ry);
        cz = (float) Math.cos(rz);
        sz = (float) Math.sin(rz);
        cr = (((float) Math.sin(hu)) * 0.5f) + 0.5f;
        cg = (((float) Math.sin(hu + 2.09f)) * 0.5f) + 0.5f;
        cb = (((float) Math.sin(hu + 4.18f)) * 0.5f) + 0.5f;
        w = W / (float) H;
        hu = hu + (0.005f * mf);

        if (beat) {
            hu = hu + (bandAvg(wave576, 0f, 0f) * 10f);
        }

        // ---- point F3.0, 480 points ----
        float lKx = kx, lJx = jx, lKz = kz, lJz = jz;
        float lIx = ix, lIy = iy, lIz = iz;
        float lOox = oox, lOoy = ooy, lOoz = ooz;
        float fOx = ox, fOy = oy, fOz = oz;
        float lBy = by, lRrz = rrz;
        float lGx = gx, lGy = gy;
        float lHi = 1f;
        float lMx = 0f, lMy = 2f;
        float lCr = cr, lCg = cg, lCb = cb;
        float lW = w;
        float lMfBit = (mf % 2f) != 0f ? 1f : 0f;
        float lMfSmall = mf < 2f ? 1f : -1f;
        float redConst = 3.14f * lMfBit;
        float lCosConst = (float) Math.cos(redConst);
        float lSinConst = (float) Math.sin(redConst);
        float lU = u;
        float lCx = cx, lSx = sx, lCy = cy, lSy = sy, lCz = cz, lSz = sz;
        int lw = 3;
        boolean candraw = false;
        int lastPx = 0, lastPy = 0;
        int phase = 0;
        boolean hasPc = false;
        float pcPx = 0f, pcPy = 0f, pcPz = 0f, pcRed = 0f, pcBy = 0f;
        for (int a = 0; a < POINTS; a++) {
            float i = ptI[a];
            lJx = lKx;
            lJz = lKz;
            lKx = lIx;
            lKz = lIz;
            lHi = -lHi;
            phase++;
            if (phase == 3) {
                phase = 0;
            }

            float px = rawPx[a] + (lIx * 0.905f);
            float py = rawPy[a] + (lIy * 0.905f);
            float pz = rawPz[a] + (lIz * 0.905f);
            float u1, u2;
            if (i < lU) {
                hasPc = true;
                pcPx = px;
                pcPy = py;
                pcPz = pz;
            }
            lIx = px;
            lIy = py;
            lIz = pz;
            float red;
            float cosRed;
            float sinRed;
            if (directAngle[a]) {
                float dx = lIx - lKx;
                float dy = lIz - lKz;
                float hyp2 = (dx * dx) + (dy * dy);
                if (hyp2 != 0f) {
                    float inv = 1f / (float) Math.sqrt(hyp2);
                    cosRed = dx * inv;
                    sinRed = dy * inv;
                } else {
                    cosRed = 1f;
                    sinRed = 0f;
                }
            } else {
                cosRed = lCosConst;
                sinRed = lSinConst;
            }
            float blue = -sinRed;
            float green = cosRed;
            u1 = ((lIx + lJx) - (lKx * 2f));
            u2 = ((lIz + lJz) - (lKz * 2f));
            float aval = (((lIz - lJz) * u1) - ((lIx - lJx) * u2));
            lBy = ((((lBy * 7f) - (aval * 8000f)) * 0.125f) * byFactor[a]);
            red = sqr(blue) + sqr(green);
            if (i < lU) {
                pcRed = red;
                pcBy = lBy;
            }
            float den = (float) Math.sqrt(Math.max(0f, red + sqr(lBy)));
            float pcScale = den != 0f ? ((lHi * 0.04f) / den) : 0f;
            px = ((px - fOx) + (blue * pcScale));
            py = ((py - fOy) + (lBy * pcScale));
            pz = ((pz - fOz) + (green * pcScale));
            float x1 = (px * lCy) + (pz * lSy);
            float z1 = (pz * lCy) - (px * lSy);
            float y2 = (py * lCx) + (z1 * lSx);
            float z2 = (z1 * lCx) - (py * lSx);
            float x3 = (x1 * lCz) + (y2 * lSz);
            float y3 = ((y2 * lCz) - (x1 * lSz)) + 0.08f;
            float u1b = (z2 > 0.01f) ? 1f / z2 : 0f;
            float lx = lGx;
            float ly = lGy;
            lGx = lMx;
            lGy = lMy;
            lMx = x3 * u1b;
            lMy = (u1b != 0f) ? (y3 * u1b) : 4f;
            float x = (phase != 1) ? ((phase != 2) ? lMx : lGx) : lx;
            float y = (phase != 1) ? ((phase != 2) ? lMy : lGy) : ly;
            x = (x < -1.1f ? -1.1f : (x > 1.1f ? 1.1f : x)) * 1.1f;
            y = (y < -1.1f ? -1.1f : (y > 1.2f ? 1.2f : y)) * lW * 1.1f;
            float bx = 0f;
            if (u1b != 0f
                    && (Math.abs(lGx - x) + Math.abs(lGy - y)) < 0.99f
                    && lMy < 2f && ly < 2f) {
                bx = u1b > 0f ? 1f : -1f;
            }
            int pxI = (int) ((x + 1f) * W * 0.5f);
            int pyI = (int) ((y + 1f) * H * 0.5f);
            if (bx != 0f) {
                float pcEnd = (phase != 1) ? 1f : 0f;
                u1 = ((1.1f - (z2 * (0.9f + (pcEnd * 0.2f)))) + (pcEnd * 0.3f));
                u2 = sinBright[a];
                if (pcEnd != 0f) {
                    u2 += Math.abs(wave576[waveIdx[a]]) * 2f;
                }
                red = bx * ((u1 * lCr) + u2);
                green = bx * ((u1 * lCg) + u2);
                blue = bx * ((u1 * lCb) + u2);
                if (candraw && (pxI != lastPx || pyI != lastPy)) {
                    int ri = AvsCpu.makeint(red);
                    int gi = AvsCpu.makeint(green);
                    int bi = AvsCpu.makeint(blue);
                    if ((ri | gi | bi) != 0) {
                        lineRaster.raster(lastPx, lastPy, pxI, pyI, lw,
                                ri / 255f, gi / 255f, bi / 255f);
                    }
                }
            }
            candraw = true;
            lastPx = pxI;
            lastPy = pyI;
        }
        if (hasPc) {
            lOox = pcPx;
            lOoy = pcPy;
            lOoz = pcPz;
            lRrz = (((float) Math.atan2(pcRed, pcBy)) - 1.57f) * lMfSmall;
        }
        kx = lKx;
        jx = lJx;
        kz = lKz;
        jz = lJz;
        ix = lIx;
        iy = lIy;
        iz = lIz;
        oox = lOox;
        ooy = lOoy;
        ooz = lOoz;
        by = lBy;
        rrz = lRrz;
        gx = lGx;
        gy = lGy;
    }

    /** Path geometry depends only on the static track table (i and mf). */
    private void buildPointTables() {
        float mfSign = (mf % 2f) != 0f ? 1f : -1f;
        float mfPy = (mf - 4f) != 0f ? -1f : 1f;
        for (int a = 0; a < POINTS; a++) {
            float i = (a / (float) (POINTS - 1)) * PI2;
            ptI[a] = i;
            float px = i * 0.5f;
            float py = 0.5f - (((float) Math.cos(i * 1.25f)) * 0.5f);
            float pz = 0f;
            float u1, u2;
            if (i > 1f && i < 4.33f) {
                u1 = ((i - 1f) * tpi) * 0.3f;
                px = (((float) Math.sin(u1)) * 0.5f) + 0.5f;
                py = 0.5f - (((float) Math.cos(i * 1.25f)) * 0.5f);
                pz = (((float) Math.cos(u1)) * 0.5f) - 0.5f;
            } else if (i > 4.33f && i < 5.02f) {
                u1 = i - 4.33f;
                px = ((-u1) * 0.5f) + 0.5f;
                py = 0.5f - (((float) Math.cos(i * 1.25f)) * 0.5f);
                pz = -1f;
            } else if (i > 5.02f && i < 9.46f) {
                u1 = ((i - 5.02f) * tpi) * 0.45f;
                px = ((-((float) Math.sin(u1))) * 0.4f) + 0.155f;
                py = 0.4f - (0.4f * ((float) Math.cos(u1)));
                pz = (-1f) + (u1 * 0.033f);
            } else if (i > 9.46f && i < 10.96f) {
                u1 = i - 9.46f;
                u2 = u1 * 0.6f;
                px = ((-u1) * 0.5f) + 0.155f;
                py = 0.3f - (((float) Math.cos(u1)) * 0.3f);
                float q = sqr(u2);
                pz = (-0.792f) - ((((3f * q) - ((2f * q) * u2)) * 0.125f));
            } else if (i > 10.96f && i < 13.26f) {
                u1 = i - 10.96f;
                px = ((-((float) Math.sin(u1))) * 0.4f) - 0.59f;
                py = 0.3f - (((float) Math.cos(u1 + 1.495f)) * 0.3f);
                pz = ((-((float) Math.cos(u1))) * 0.4f) - 0.514f;
            } else if (i > 13.26f && i < 15.19f) {
                u1 = i - 13.26f;
                px = (u1 * 0.35f) - 0.89f;
                py = 0.4f - (((float) Math.cos(u1 + 4.35f)) * 0.4f);
                pz = (u1 * 0.395f) - 0.25f;
            } else if (i > 15.19f && i < 19.18f) {
                u1 = ((((i - 15.19f) * tpi) * 0.5f) - 0.84f);
                u2 = (i - 15.19f) * 0.2506f;
                px = (((float) Math.cos(u1)) * 0.35f) - 0.45f;
                float q = sqr(u2);
                py = ((3f * q) - ((2f * q) * u2)) * 0.2f;
                pz = (((float) Math.sin(u1)) * 0.35f) + 0.772f;
            } else if (i > 19.18f && i < 25.62f) {
                u1 = (((((-((i - 19.18f))) * tpi) * 0.23f) - 0.84f) - 3.14f);
                u2 = i - 19.18f;
                px = (((float) Math.cos(u1)) * 0.6f) + 0.186f;
                py = ((0.25f + (((float) Math.cos(u2 * 1.94f)) * 0.15f))
                        - (((((float) Math.cos((i - 19.18f) * 0.487f)) * 0.1f)
                        + 0.1f)));
                pz = (((float) Math.sin(u1)) * 0.6f) + 0.065f;
            } else if (i > 25.62f && i < 27.26f) {
                u1 = i - 25.62f;
                px = ((-u1) * 0.35f) - 0.238f;
                py = 0.2f - (((float) Math.cos((u1 * 2f) + 3.14f)) * 0.2f);
                pz = (u1 * 0.35f) - 0.359f;
            } else if (i > 27.26f && i < 29.75f) {
                u1 = (((i - 27.26f) * tpi) * 0.5f) + 0.78f;
                px = (((float) Math.cos(u1)) * 0.33f) - 1.049f;
                py = 0f;
                pz = (((float) Math.sin(u1)) * 0.33f) - 0.0135f;
            } else if (i > 29.75f) {
                u1 = i - 29.75f;
                u2 = u1 * 1.5f;
                px = (u1 * 0.5f) - 1.04f;
                py = 0f;
                pz = (-0.35f) * (((((float) Math.cos(u2)) * 0.5f) + 0.5f));
            }
            py = (py * mfPy) + 0.5f;
            px = px * mfSign;
            rawPx[a] = px * 0.1f;
            rawPy[a] = py * 0.1f;
            rawPz[a] = pz * 0.1f;
            sinBright[a] = Math.max(0f, (float) Math.sin((i * 0.114f) * 200f)) * 0.2f;
            byFactor[a] = (i > 30.82f) ? (31.82f - i) : 1f;
            directAngle[a] = (i < 5.02f) || (i > 9.86f);
            int bc = (int) ((i * 0.03f) * 576f);
            if (bc < 0) {
                bc = 0;
            } else if (bc > 575) {
                bc = 575;
            }
            waveIdx[a] = bc;
        }
    }
}
