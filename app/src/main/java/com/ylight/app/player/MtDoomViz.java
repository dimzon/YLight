package com.ylight.app.player;

import java.util.Random;

/**
 * GPU (shader) port of "s_kupers - the revenge of mt. doom" (bundle 29).
 *
 * <p>The control SuperScope keeps its transpiled EEL program (it owns the
 * shared regNN state and RNG); the 38 drawing SuperScopes are the same seven
 * parametric 3D projection programs repeated at different rotations, so their
 * per-point math is evaluated directly in Java and emitted as Bresenham quads.
 * Root lines use GPU max blending, nested list Trans uses a precomputed map and
 * the final add blend runs as a GPU pass.</p>
 */
final class MtDoomViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 128 * 1024;
    private static final String PRESET =
            "Community Picks/s_kupers - the revenge of mt. doom.avs";
    private static final float PI = (float) Math.PI;
    private static final float[] SIN20 = new float[20];
    private static final float[] COS20 = new float[20];
    private static final float[] SIN44 = new float[44];
    private static final float[] COS44 = new float[44];
    static {
        for (int k = 0; k < 20; k++) {
            float ang = (((k / 20f) * 2f) * PI);
            SIN20[k] = (float) Math.sin(ang);
            COS20[k] = (float) Math.cos(ang);
        }
        for (int a = 0; a < 44; a++) {
            float i = a / 43f;
            float r1 = (i * PI) * 2f;
            SIN44[a] = (float) Math.sin(r1);
            COS44[a] = (float) Math.cos(r1);
        }
    }

    private static final int[] ROOT_SCOPES = {
            3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 18,
            21, 23, 24, 25, 27, 30, 32, 33, 34, 35, 36, 37,
            38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};
    private static final int LM_2 = -2147352574;
    private static final int LM_20 = -2147352574;
    private static final int LM_22 = -2147287038;
    private static final int LM_26 = -2147090430;
    private static final int LM_29 = -2147155966;
    private static final int LM_31 = -2147418110;

    private static final int K_RING1 = 1;
    private static final int K_RING2 = 2;
    private static final int K_RIBBON = 3;
    private static final int K_SPHERE = 4;
    private static final int K_RING5 = 5;
    private static final int K_RING6 = 6;
    private static final int K_RING48 = 7;
    private static final int K_LIST = 8;

    private AvsGl agl;
    private final Eel.Globals globals = new Eel.Globals();
    private final Random ctrlRnd = new Random(1234L);
    private final Hand[] scopes = new Hand[ROOT_SCOPES.length];

    private final int[] rootTex = new int[1], rootFbo = new int[1];
    private final int[] gradTex = new int[1];
    private final int[] gradRows = new int[SRC_H];
    private final LineRaster lineRaster = new LineRaster();
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] specPref = new float[WAVE_POINTS + 1];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();

    private int lineBlendMode;
    private int frameIndex;
    private float viewAspectComp = 1f;
    private float bass, mid, treb, bassAtt, midAtt, trebAtt;

    // control SuperScope state (was EEL F1)
    private boolean ctrlInited;
    private float cRedf, cGreenf, cBluef;
    private float cRedr, cGreenr, cBluer;
    private float cRstop, cImp, cImpc, cImpk;
    private float cRx, cRxo, cRxc, cRy, cRyo, cRyc, cRz, cRzo, cRzc;
    private float cSize, cSizec;

    /** Direct Java state for one of the repeated drawing SuperScopes. */
    private static final class Hand {
        final int kind;
        final int path;
        float x, y;
        float s;
        float gt, gtr;
        float am, amc;
        Random random;
        final float[] sin4 = new float[4];
        final float[] cos4 = new float[4];

        Hand(int kind, int path) {
            this.kind = kind;
            this.path = path;
        }
    }

    void setAvsGl(AvsGl g) {
        agl = g;
    }

    void init(int unused) {
        lineRaster.strip = true;
        for (int i = 0; i < ROOT_SCOPES.length; i++) {
            int idx = ROOT_SCOPES[i];
            int kind;
            if (idx <= 12) {
                kind = K_RING1;
            } else if (idx <= 18) {
                kind = K_RING2;
            } else if (idx <= 27) {
                kind = K_RIBBON;
            } else if (idx == 30) {
                kind = K_SPHERE;
            } else if (idx >= 32 && idx <= 37) {
                kind = K_RING5;
            } else if (idx <= 47) {
                kind = K_RING6;
            } else {
                kind = K_RING48;
            }
            Hand h = new Hand(kind, idx);
            if (kind == K_SPHERE) {
                h.random = new Random(1234L);
            }
            scopes[i] = h;
        }
    }

    boolean isReady() {
        return agl != null && agl.ready();
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        agl.generateTargets(rootTex, rootFbo);
        gradTex[0] = agl.newTexture();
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
        float specAcc = 0f;
        specPref[0] = 0f;
        for (int i = 0; i < WAVE_POINTS; i++) {
            specAcc += spec576[i];
            specPref[i + 1] = specAcc;
        }
        boolean beat = beatDetector.update(0f, stereo, wave576, 0L);
        bass = AvsCpu.avgBands(bands, 0, 6);
        mid = AvsCpu.avgBands(bands, 8, 24);
        treb = AvsCpu.avgBands(bands, 32, 56);
        bassAtt += (bass - bassAtt) * (bass > bassAtt ? 0.2f : 0.02f);
        midAtt += (mid - midAtt) * (mid > midAtt ? 0.2f : 0.02f);
        trebAtt += (treb - trebAtt) * (treb > trebAtt ? 0.2f : 0.02f);
        frameIndex++;
        // The 320x200 internal frame is stretched to the view size on present;
        // compensate X so the projected shapes keep their proportions in
        // portrait and landscape (desktop 320x200 stays 1:1).
        viewAspectComp = (Math.max(1, h) * (float) SRC_W)
                / (Math.max(1, w) * (float) SRC_H);
        agl.clear(rootFbo[0], 0x000000);
        lineBlendMode = 0;

        // control SuperScope: camera state + shared regNN (was EEL F1)
        runControl(beat);

        // shared camera/rotation state written by the control frame program
        float[] regs = globals.regs;
        float cx = (float) Math.cos(regs[10]);
        float sx = (float) Math.sin(regs[10]);
        float cy = (float) Math.cos(regs[11]);
        float sy = (float) Math.sin(regs[11]);
        float cz = (float) Math.cos(regs[12]);
        float sz = (float) Math.sin(regs[12]);
        float size = regs[30];
        float xasp = regs[31] * viewAspectComp;
        float yasp = regs[32];
        float reg20 = regs[20];
        float reg21 = regs[21];
        float reg22 = regs[22];

        // root drawing scopes (all LineModes are max blend)
        setLineMode(LM_2);
        lineRaster.clear();
        for (int i = 0; i < ROOT_SCOPES.length; i++) {
            int idx = ROOT_SCOPES[i];
            if (idx == 21) {
                setLineMode(LM_20);
            } else if (idx == 23) {
                setLineMode(LM_22);
            } else if (idx == 27) {
                setLineMode(LM_26);
            } else if (idx == 30) {
                setLineMode(LM_29);
            } else if (idx == 32) {
                setLineMode(LM_31);
            }
            runHand(scopes[i], beat, cx, sx, cy, sy, cz, sz,
                    size, xasp, yasp, reg20, reg21, reg22);
        }
        agl.drawLinesMode(quad, rootFbo[0], lineRaster, 2, lineBlendMode);

        // nested list: Trans maps the column to a row-constant gradient,
        // folded into the final presentation add pass.
        buildListGradient(reg20, reg21, reg22);
        agl.uploadRowGradient(gradTex[0], gradRows);
        agl.gradPresent(quad, destination, w, h, rootTex[0], gradTex[0]);
        return 0;
    }

    private void setLineMode(int raw) {
        if ((raw & 0x80000000) != 0) {
            lineBlendMode = raw & 0x7FFFFFFF;
        }
    }

    private void runControl(boolean beat) {
        if (!ctrlInited) {
            ctrlInited = true;
            cRxc = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cRyc = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cRzc = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cSizec = 1f;
        }
        float[] regs = globals.regs;
        cRedf = cRedf + cRedr;
        cGreenf = cGreenf + cGreenr;
        cBluef = cBluef + cBluer;
        regs[20] = ((float) Math.sin(cRedf)) * 0.4f;
        regs[21] = ((float) Math.sin(cGreenf)) * 0.4f;
        regs[22] = ((float) Math.sin(cBluef)) * 0.4f;
        cImpc = cImpc * 0.95f;
        cImpk = (cImpk * 0.9f) + (cImpc * 0.1f);
        cRx = cRx + cRxo;
        cRxo = (cRxo * 0.9f) + (cRxc * 0.1f);
        if (cImp != 0f) {
            cRxc = cRxc * 0.95f;
        }
        cRy = cRy + cRyo;
        cRyo = (cRyo * 0.9f) + (cRyc * 0.1f);
        cRz = cRz + cRzo;
        cRzo = (cRzo * 0.9f) + (cRzc * 0.1f);
        if (cImp != 0f) {
            cRzc = cRzc * 0.95f;
        }
        regs[10] = (((((float) Math.sin(cRx)) * (0.3f + (cImpk * 0.2f)))
                + (PI * 0.5f)) + 0.55f);
        regs[11] = ((float) Math.sin(cRy)) * 0.2f;
        regs[12] = cRz;
        regs[99] = 0f;
        regs[98] = 0f;
        regs[97] = 0f;
        regs[96] = 0f;
        cSize = (cSize * 0.9f) + (cSizec * 0.1f);
        regs[30] = cSize;
        regs[31] = Math.max(200f / 320f, 1f);
        regs[32] = Math.max(320f / 200f, 1f);
        if (beat) {
            cRedr = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cGreenr = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cBluer = (((ctrlRnd.nextFloat() * 10f) / 100f) - 0.05f);
            cRstop = (ctrlRnd.nextFloat() * 100f) < 80f ? 1f : 0f;
            float r100 = ctrlRnd.nextFloat() * 100f;
            if (!(r100 > 50f)) {
                float r2 = ctrlRnd.nextFloat() * 100f;
                cImp = r2 > 50f ? 1f : 0f;
            }
            cImpc = cImp;
            if (cImp != 0f) {
                cRxc = cRxc * 2f;
            } else {
                float den = 14f + (ctrlRnd.nextFloat() * 6f);
                cRxc = den != 0f
                        ? (cRstop * bandAvg(wave576, 0.5f, 0.02f)) / den : 0f;
            }
            {
                float den = 14f + (ctrlRnd.nextFloat() * 6f);
                cRyc = den != 0f
                        ? (cRstop * bandAvg(wave576, 0.3f, 0.02f)) / den : 0f;
            }
            if (cImp != 0f) {
                cRzc = cRzc * 2f;
            } else {
                float den = 12f + (ctrlRnd.nextFloat() * 6f);
                cRzc = den != 0f
                        ? (cRstop * bandAvg(wave576, 0.7f, 0.02f)) / den : 0f;
            }
            float sr = ctrlRnd.nextFloat() * 100f;
            if (sr > 75f) {
                cSizec = (1f + (bandAvg(wave576, 0.5f, 0f) * 0.2f))
                        + (cImp * 0.2f);
            }
        }
    }

    /** EEL visBandAvg for the spec/wave arrays (18-sample spec width = 1/32). */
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

    private float specBand(float band) {
        int bc = (int) (band * 576f);
        int bw = 18;
        bc -= 9;
        if (bc < 0) {
            bw += bc;
            bc = 0;
        }
        if (bc > 575) {
            bc = 575;
        }
        if (bc + bw > 576) {
            bw = 576 - bc;
        }
        if (bw < 1) {
            return 0f;
        }
        float sum = specPref[bc + bw] - specPref[bc];
        return (sum / bw) * 0.5f;
    }

    private void runHand(Hand hs, boolean beat,
                         float cx, float sx, float cy, float sy, float cz, float sz,
                         float size, float xasp, float yasp,
                         float reg20, float reg21, float reg22) {
        float[] regs = globals.regs;
        int lw = Math.max(1, (int) (((lineBlendMode >> 16) & 0xFF) + 0.5f));
                switch (hs.kind) {
            case K_RING1: run_K_RING1(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_RING2: run_K_RING2(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_RIBBON: run_K_RIBBON(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_SPHERE: run_K_SPHERE(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_RING5: run_K_RING5(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_RING6: run_K_RING6(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            case K_RING48: run_K_RING48(hs, beat, regs, lw, cx, sx, cy, sy, cz, sz, size, xasp, yasp, reg20, reg21, reg22); break;
            default: break;
        }
    }

    private void run_K_RING1(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                float ns = 10f;
                regs[99] = regs[99] + (PI * 2f) / ns;
                float r1 = regs[99];
                float sinR1 = (float) Math.sin(r1);
                float cosR1 = (float) Math.cos(r1);
                count = 32;
                float invNm1 = count - 1;
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float i = a / invNm1;
                    float d1 = i * 1.5f;
                    float x1 = (sinR1 * d1) * size;
                    float y1 = (cosR1 * d1) * size;
                    float z1 = specBand(i * i) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (z1 * sx);
                    float z2d = (y1d * sx) + (z1 * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float base = (((1.2f - (z3d * 0.7f)) * 0.125f)
                            + (Math.abs(z1) * 0.25f));
                    float col = ((alpha * base) * 4f) + 0.01f;
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        float c = AvsCpu.makeint(col) / 255f;
                        lineRaster.raster(lx, ly, px, py, lw, c, c, c);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_RING2(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                float step = 1.5f / 5f;
                regs[98] = regs[98] + step;
                float nf = 4f / (step * step);
                count = (int) nf;
                if (count <= 0) {
                    return;
                }
                float d1 = regs[98];
                float q = d1 / 1.5f;
                float z1 = specBand(q * q) * size;
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float x1 = (SIN44[a] * d1) * size;
                    float y1 = (COS44[a] * d1) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (z1 * sx);
                    float z2d = (y1d * sx) + (z1 * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float base = (((1f - (z3d * 0.7f)) * 0.125f)
                            + (Math.abs(z1) * 0.25f));
                    float col = ((alpha * base) * 3f) + 0.01f;
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        float c = AvsCpu.makeint(col) / 255f;
                        lineRaster.raster(lx, ly, px, py, lw, c, c, c);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_RIBBON(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                regs[97] = regs[97] + 1f;
                float nf = 40f * (float) Math.sqrt(Math.max(0f, regs[97]));
                count = (int) nf;
                if (count <= 0) {
                    return;
                }
                hs.gt = hs.gt + hs.gtr;
                if (beat) {
                    float band = (((float) Math.sin((regs[97] * 0.87f) + 0.654f)
                            * 0.5f) + 0.5f);
                    hs.gtr = bandAvg(wave576, band, 0f) * 0.1f;
                }
                float r97 = regs[97];
                float f15 = 1.5f / 5f;
                float invNm1 = count - 1;
                for (int k = 0; k < 4; k++) {
                    float sf = k;
                    float ang = ((((sf / 3f) * 2f) * PI) / 10f) + hs.gt;
                    hs.sin4[k] = (float) Math.sin(ang);
                    hs.cos4[k] = (float) Math.cos(ang);
                }
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float i = a / invNm1;
                    float d1 = (f15 * i) + (f15 * (r97 - 1f));
                    hs.s = (hs.s + 1f) % 4f;
                    int si = (int) hs.s;
                    float x1 = (hs.sin4[si] * d1) * size;
                    float y1 = (hs.cos4[si] * d1) * size;
                    float q = d1 / 1.5f;
                    float z1 = specBand(q * q) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (z1 * sx);
                    float z2d = (y1d * sx) + (z1 * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float az = Math.abs(z1) * 0.25f;
                    float z07 = z3d * 0.7f;
                    float red = (((alpha * ((((1f + reg22) - z07) * 0.125f) + az))
                            * 3f) + 0.01f);
                    float blue = (((alpha * ((((1f + reg21) - z07) * 0.125f) + az))
                            * 3f) + 0.01f);
                    float green = (((alpha * ((((1f + reg20) - z07) * 0.125f) + az))
                            * 3f) + 0.01f);
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        lineRaster.raster(lx, ly, px, py, lw,
                                AvsCpu.makeint(red) / 255f,
                                AvsCpu.makeint(green) / 255f,
                                AvsCpu.makeint(blue) / 255f);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_SPHERE(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                float nf = (((float) Math.sqrt(Math.max(0f,
                        ((320f * 320f) + (200f * 200f))))) * 4.5f) * regs[30];
                regs[0] = nf;
                regs[97] = regs[97] + 1f;
                hs.am = (hs.am * 0.9f) + (hs.amc * 0.1f);
                hs.s = 0f;
                if (beat) {
                    float r100 = hs.random.nextFloat() * 100f;
                    if (r100 > 90f) {
                        hs.amc = ((hs.random.nextFloat() * 25f) / 100f) + 0.1f;
                    } else {
                        hs.amc = 1f;
                    }
                }
                count = (int) nf;
                if (count <= 0) {
                    return;
                }
                float invNm1 = count - 1;
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float i = a / invNm1;
                    float d1 = i * 1.5f;
                    hs.s = (hs.s + 1f) % 20f;
                    int si = (int) hs.s;
                    float x1 = (SIN20[si] * d1) * size;
                    float y1 = (COS20[si] * d1) * size;
                    float q = d1 / 1.5f;
                    float z1 = specBand(q * q) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (z1 * sx);
                    float z2d = (y1d * sx) + (z1 * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = ((z3d + 2.8f) < 0f ? 0f : 1f) * hs.am;
                    float az = Math.abs(z1) * 0.25f;
                    float z07 = z3d * 0.7f;
                    float red = (((alpha * ((((1f + reg22) - z07) * 0.125f) + az))
                            + z1) + 0.01f);
                    float blue = (((alpha * ((((1f + reg21) - z07) * 0.125f) + az))
                            + z1) + 0.01f);
                    float green = (((alpha * ((((1f + reg20) - z07) * 0.125f) + az))
                            + z1) + 0.01f);
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        lineRaster.raster(lx, ly, px, py, lw,
                                AvsCpu.makeint(red) / 255f,
                                AvsCpu.makeint(green) / 255f,
                                AvsCpu.makeint(blue) / 255f);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_RING5(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                float baseStep = 1.5f / 5f;
                if (hs.path == 36) {
                    regs[96] = regs[96] + ((2f * 1.5f) / 5f);
                } else {
                    regs[96] = regs[96] + baseStep;
                }
                float nf = 4f / (baseStep * baseStep);
                count = (int) nf;
                if (count <= 0) {
                    return;
                }
                float d1 = regs[96];
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float x1 = (SIN44[a] * d1) * size;
                    float y1 = (COS44[a] * d1) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (0f * sx);
                    float z2d = (y1d * sx) + (0f * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float base = (((1f - (z3d * 0.7f)) * 0.125f)
                            + (Math.abs(0f) * 0.25f));
                    float col = ((alpha * base) * 2f) + 0.01f;
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        float c = AvsCpu.makeint(col) / 255f;
                        lineRaster.raster(lx, ly, px, py, lw, c, c, c);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_RING6(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                float step = (PI * 2f) / 10f;
                if (hs.path == 38) {
                    regs[99] = 0f + step;
                } else {
                    regs[99] = regs[99] + step;
                }
                float r1 = regs[99];
                float sinR1 = (float) Math.sin(r1);
                float cosR1 = (float) Math.cos(r1);
                float dfactor = (1.5f / 5f) * 7f;
                count = 5;
                float invNm1 = count - 1;
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float i = a / invNm1;
                    float d1 = i * dfactor;
                    float x1 = (sinR1 * d1) * size;
                    float y1 = (cosR1 * d1) * size;
                    float x1d = (x1 * cz) - (y1 * sz);
                    float y1d = (x1 * sz) + (y1 * cz);
                    float y2d = (y1d * cx) - (0f * sx);
                    float z2d = (y1d * sx) + (0f * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float base = (((1f - (z3d * 0.7f)) * 0.125f)
                            + (Math.abs(0f) * 0.25f));
                    float col = ((alpha * base) * 2f) + 0.01f;
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        float c = AvsCpu.makeint(col) / 255f;
                        lineRaster.raster(lx, ly, px, py, lw, c, c, c);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }

    private void run_K_RING48(Hand hs, boolean beat, float[] regs, int lw, float cx, float sx, float cy, float sy, float cz, float sz, float size, float xasp, float yasp, float reg20, float reg21, float reg22) {
        int count;

                regs[99] = regs[99] + ((PI * 2f) / 10f);
                float dfactor = (1.5f / 5f) * 7f;
                float g0 = specBand(0f);
                count = 5;
                float invNm1 = count - 1;
                boolean candraw = false;
                int lx = 0, ly = 0;
                for (int a = 0; a < count; a++) {
                    float i = a / invNm1;
                    float d1 = i * dfactor;
                    float z1 = ((i * g0)) * size;
                    float x1d = (0f * cz) - (0f * sz);
                    float y1d = (0f * sz) + (0f * cz);
                    float y2d = (y1d * cx) - (z1 * sx);
                    float z2d = (y1d * sx) + (z1 * cx);
                    float x3d = (x1d * cy) - (z2d * sy);
                    float z3d = (x1d * sy) + (z2d * cy);
                    float z3p3 = z3d + 3f;
                    float zi = z3p3 != 0f ? 1f / z3p3 : 0f;
                    boolean vis = z3p3 > 0.1f;
                    hs.x = (vis ? x3d * zi : hs.x) * xasp;
                    hs.y = (vis ? y2d * zi : hs.y) * yasp;
                    float alpha = (z3d + 2.8f) < 0f ? 0f : 1f;
                    float base = (((1f - (z3d * 0.7f)) * 0.125f)
                            + (Math.abs(z1) * 0.25f));
                    float col = ((alpha * base) * 2f) + 0.01f;
                    int px = (int) ((hs.x + 1f) * SRC_W * 0.5f);
                    int py = (int) ((hs.y + 1f) * SRC_H * 0.5f);
                    if (candraw && (px != lx || py != ly)) {
                        float c = AvsCpu.makeint(col) / 255f;
                        lineRaster.raster(lx, ly, px, py, lw, c, c, c);
                    }
                    candraw = true;
                    lx = px;
                    ly = py;
                }
    }


    private void buildListGradient(float reg20, float reg21, float reg22) {
        java.util.Arrays.fill(gradRows, 0);
        int prevPy = 0;
        for (int a = 1; a < 100; a++) {
            float i = a / 99f;
            float y = (i * 2f) - 1f;
            int py = (int) ((y + 1f) * SRC_H * 0.5f);
            float gc = specBand(i) > 0.5f ? 1f : 0f;
            float red = ((((1f + reg22) - (i * 0.7f)) * 0.125f) * 2f)
                    + (gc * 0.05f);
            float blue = ((((1f + reg21) - (i * 0.7f)) * 0.125f) * 2f)
                    + (gc * 0.05f);
            float green = ((((1f + reg20) - (i * 0.7f)) * 0.125f) * 2f)
                    + (gc * 0.05f);
            int ri = AvsCpu.makeint(red);
            int gi = AvsCpu.makeint(green);
            int bi = AvsCpu.makeint(blue);
            int d = Math.max(Math.min(prevPy, py), 0);
            int ye = Math.min(Math.max(prevPy, py), SRC_H - 1);
            for (int row = d; row < ye; row++) {
                int old = gradRows[row];
                int or = (old >> 16) & 255;
                int og = (old >> 8) & 255;
                int ob = old & 255;
                gradRows[row] = ((or > ri ? or : ri) << 16)
                        | ((og > gi ? og : gi) << 8) | (ob > bi ? ob : bi);
            }
            prevPy = py;
        }
    }
}
