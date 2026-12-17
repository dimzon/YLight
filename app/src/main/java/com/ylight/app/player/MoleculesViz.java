package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

import java.util.Random;

/**
 * GPU (shader) port of "EL-VIS - Molecules (S_KuPeRS Remix)" (bundle 36).
 *
 * <p>F1 line scope + polar Trans, persistent F2 list with ten average-line
 * scopes and 5x5 DM, root 2x2 DM, ColorMap, Invert and ChannelShift all run
 * as GPU passes; only SuperScope point loops and DM grid nodes stay on CPU.</p>
 */
final class MoleculesViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/EL-VIS - Molecules (S_KuPeRS Remix).avs";
    private static final int SCARES = 10;
    private static final int[] CHAN_MODES = {
            AvsCpu.CHAN_RGB, AvsCpu.CHAN_RBG, AvsCpu.CHAN_GBR,
            AvsCpu.CHAN_GRB, AvsCpu.CHAN_BRG, AvsCpu.CHAN_BGR};
    private static final int[][] CHAN_PERMS = {
            null, new int[]{0, 2, 1}, new int[]{1, 2, 0},
            new int[]{1, 0, 2}, new int[]{2, 0, 1}, new int[]{2, 1, 0}};

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope scope10 = new AvsScope(globals, PRESET, "1.0", 2, 1, 0);
    private final AvsScope[] scopes = new AvsScope[SCARES];

    private final Eel.Context transCtx = new Eel.Context();
    private Eel.Program transProg;
    private boolean transBuilt;

    private final Eel.Context dm211Ctx = new Eel.Context();
    private Eel.Program dm211Point, dm211Frame, dm211Beat;
    private final float[] dm211X = new float[5 * 5];
    private final float[] dm211Y = new float[5 * 5];
    private final float[] dm211A = new float[5 * 5];

    private final Eel.Context dm3Ctx = new Eel.Context();
    private Eel.Program dm3Point, dm3Frame, dm3Beat;
    private final float[] dm3X = new float[4];
    private final float[] dm3Y = new float[4];
    private final float[] dm3A = new float[4];

    private final int[] baseTex = new int[2], baseFbo = new int[2];
    private final int[] list2Tex = new int[2], list2Fbo = new int[2];
    private final int[] transMapX = new int[1], transMapY = new int[1];
    private final int[] dm211Tex = new int[3], dm3Tex = new int[3];
    private int lut;
    private int list2Cur;
    private boolean targetsReady;
    private int chanMode = AvsCpu.CHAN_RBG;

    private final LineRaster lineRaster = new LineRaster(true);
    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Random engineRandom = new Random(1234);
    private long frameIndex;

    void init(AvsGl gl) {
        this.gl = gl;
        for (int i = 0; i < SCARES; i++) {
            scopes[i] = new AvsScope(globals, PRESET, "2." + (i + 1), 0, 1, 0);
        }
        transCtx.globals = globals;
        dm211Ctx.globals = globals;
        dm3Ctx.globals = globals;
        transProg = GeneratedEel.program(PRESET + "|F1.1|0");
        dm211Point = GeneratedEel.program(PRESET + "|F2.11|0");
        dm211Frame = GeneratedEel.program(PRESET + "|F2.11|1");
        dm211Beat = GeneratedEel.program(PRESET + "|F2.11|2");
        dm3Point = GeneratedEel.program(PRESET + "|F3|0");
        dm3Frame = GeneratedEel.program(PRESET + "|F3|1");
        dm3Beat = GeneratedEel.program(PRESET + "|F3|2");
    }

    boolean isReady() {
        return gl != null && gl.ready() && scope10.point != null
                && dm211Point != null && dm3Point != null && transProg != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(baseTex, baseFbo);
        gl.generateTargets(list2Tex, list2Fbo);
        transMapX[0] = gl.newTexture();
        transMapY[0] = gl.newTexture();
        for (int i = 0; i < 3; i++) {
            dm211Tex[i] = gl.newTexture();
            dm3Tex[i] = gl.newTexture();
        }
        lut = gl.createLut(CmTables.P36_CM1);
        list2Cur = 0;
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
        AvsCpu.computeAudio(bands, audio6);

        // ---- F1: cleared list, line SuperScope, polar Trans ----
        gl.clear(baseFbo[0], 0x000000);
        lineRaster.clear();
        scope10.runQuads(lineRaster, wave576, spec576, 0, beat, frameIndex, audio6);
        gl.drawLines(quad, baseFbo[0], lineRaster, 0);
        if (!transBuilt) {
            int[] tab = AvsCpu.buildTransTable(transCtx, transProg, false, true, 1);
            gl.uploadTransMaps(transMapX[0], transMapY[0], tab, true);
            transBuilt = true;
        }
        gl.trans(quad, baseFbo[1], baseTex[0], transMapX[0], transMapY[0], true, false);
        int curTex = baseTex[1];

        // ---- F2 persistent list: 10 waveform scopes (avg 2px) + DM 5x5 ----
        lineRaster.clear();
        int lm = 0x00020003; // LineMode average, 2px
        for (AvsScope s : scopes) {
            s.runQuads(lineRaster, wave576, spec576, lm, beat, frameIndex, audio6);
        }
        gl.drawLines(quad, list2Fbo[list2Cur], lineRaster, 3);

        AvsCpu.setCommonVars(dm211Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm211Ctx.wave = wave576;
        dm211Ctx.spec = spec576;
        dm211Ctx.set("alpha", 0.5f);
        if (dm211Frame != null) {
            dm211Frame.exec(dm211Ctx);
        }
        if (beat && dm211Beat != null) {
            dm211Beat.exec(dm211Ctx);
        }
        AvsCpu.dmGrid(dm211Ctx, dm211Point, 5, 5, 1, 0, dm211X, dm211Y, dm211A);
        gl.uploadDmGrid(dm211Tex[0], dm211Tex[1], dm211Tex[2], 5, 5,
                dm211X, dm211Y, dm211A);
        int dstList = 1 - list2Cur;
        gl.dm(quad, list2Fbo[dstList], list2Tex[list2Cur], dm211Tex[0], dm211Tex[1],
                dm211Tex[2], 5, 5, true, false, false);
        list2Cur = dstList;

        // blendOut=6: root = list2 - list1.
        int dstBase = (curTex == baseTex[0]) ? 1 : 0;
        gl.blend(quad, baseFbo[dstBase], curTex, list2Tex[list2Cur], curTex,
                6, 0, 0);
        curTex = baseTex[dstBase];

        // ---- F3 DM 2x2 polar subpixel replace ----
        AvsCpu.setCommonVars(dm3Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm3Ctx.wave = wave576;
        dm3Ctx.spec = spec576;
        dm3Ctx.set("alpha", 0.5f);
        if (dm3Frame != null) {
            dm3Frame.exec(dm3Ctx);
        }
        if (beat && dm3Beat != null) {
            dm3Beat.exec(dm3Ctx);
        }
        AvsCpu.dmGrid(dm3Ctx, dm3Point, 2, 2, 0, 0, dm3X, dm3Y, dm3A);
        gl.uploadDmGrid(dm3Tex[0], dm3Tex[1], dm3Tex[2], 2, 2, dm3X, dm3Y, dm3A);
        int dst = (curTex == baseTex[0]) ? 1 : 0;
        gl.dm(quad, baseFbo[dst], curTex, dm3Tex[0], dm3Tex[1], dm3Tex[2],
                2, 2, true, false, false);
        curTex = baseTex[dst];

        // F4 ColorMap key=max add.
        dst = (curTex == baseTex[0]) ? 1 : 0;
        gl.colorMap(quad, baseFbo[dst], curTex, lut, 4, 1, 0);
        curTex = baseTex[dst];
        // F5 Invert.
        dst = (curTex == baseTex[0]) ? 1 : 0;
        gl.invert(quad, baseFbo[dst], curTex);
        curTex = baseTex[dst];
        // F6 ChannelShift mode 1020, onbeat random mode via engine RNG.
        if (beat) {
            chanMode = CHAN_MODES[engineRandom.nextInt(CHAN_MODES.length)];
        }
        int[] perm = null;
        for (int i = 0; i < CHAN_MODES.length; i++) {
            if (CHAN_MODES[i] == chanMode) {
                perm = CHAN_PERMS[i];
                break;
            }
        }
        if (perm != null) {
            dst = (curTex == baseTex[0]) ? 1 : 0;
            gl.channelShift(quad, baseFbo[dst], curTex, perm);
            curTex = baseTex[dst];
        }

        frameIndex++;
        return curTex;
    }
}
