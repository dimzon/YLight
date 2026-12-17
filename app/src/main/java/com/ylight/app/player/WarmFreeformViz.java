package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GL (shader) port of "duo - warm freeform" (bundle 23).
 *
 * <p>All per-pixel effects run as GPU passes through {@link AvsGl}; only
 * the SuperScope point loop and Dynamic Movement grid nodes stay on the CPU.
 * Persistent list buffers live in ping-pong FBO textures.</p>
 */
final class WarmFreeformViz {
    private static final int W = AvsCpu.W;
    private static final int H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET = "Community Picks/duo - warm freeform.avs";
    private static final int LM_REPLACE_2 = 0x00020000;

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope scope = new AvsScope(globals, PRESET, "1.1.1", 2, 1, 0xFF8000);

    private final Eel.Context transCtx = new Eel.Context();
    private Eel.Program transProg;
    private int[] transTab;
    private boolean transBuilt;

    private final Eel.Context dm1Ctx = new Eel.Context();
    private Eel.Program dm1Point, dm1Frame, dm1Beat;
    private boolean dm1Inited;
    private final float[] dm1X = new float[17 * 17];
    private final float[] dm1Y = new float[17 * 17];
    private final float[] dm1A = new float[17 * 17];

    private final Eel.Context dm2Ctx = new Eel.Context();
    private Eel.Program dm2Point, dm2Frame, dm2Beat;
    private boolean dm2Inited;
    private final float[] dm2X = new float[4];
    private final float[] dm2Y = new float[4];
    private final float[] dm2A = new float[4];

    private final int[] l1Tex = new int[2], l1Fbo = new int[2];
    private final int[] c11Tex = new int[2], c11Fbo = new int[2];
    private final int[] buf0Tex = new int[1], buf0Fbo = new int[1];
    private final int[] rootATex = new int[1], rootAFbo = new int[1];
    private final int[] rootBTex = new int[1], rootBFbo = new int[1];
    private final int[] transMapX = new int[1], transMapY = new int[1];
    private final int[] dm1Tex = new int[3], dm2Tex = new int[3];
    private final LineRaster lineRaster = new LineRaster(true);
    private int l1Cur, c11Cur;
    private boolean buf0Exists;
    private boolean targetsReady;
    private int fake1114;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    void init(AvsGl gl) {
        this.gl = gl;
        transCtx.globals = globals;
        dm1Ctx.globals = globals;
        dm2Ctx.globals = globals;
        transProg = GeneratedEel.program(PRESET + "|F1.1.2|0");
        dm1Point = GeneratedEel.program(PRESET + "|F1.1.3|0");
        dm1Frame = GeneratedEel.program(PRESET + "|F1.1.3|1");
        dm1Beat = GeneratedEel.program(PRESET + "|F1.1.3|2");
        dm2Point = GeneratedEel.program(PRESET + "|F1.3|0");
        dm2Frame = GeneratedEel.program(PRESET + "|F1.3|1");
        dm2Beat = GeneratedEel.program(PRESET + "|F1.3|2");
    }

    boolean isReady() {
        return gl != null && gl.ready() && scope.point != null
                && dm1Point != null && dm2Point != null && transProg != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(l1Tex, l1Fbo);
        gl.generateTargets(c11Tex, c11Fbo);
        gl.generateTargets(buf0Tex, buf0Fbo);
        gl.generateTargets(rootATex, rootAFbo);
        gl.generateTargets(rootBTex, rootBFbo);
        transMapX[0] = gl.newTexture();
        transMapY[0] = gl.newTexture();
        for (int i = 0; i < 3; i++) {
            dm1Tex[i] = gl.newTexture();
            dm2Tex[i] = gl.newTexture();
        }
        l1Cur = 0;
        c11Cur = 0;
        buf0Exists = false;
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

        // ---- outer persistent list F1 ----
        // F1.0 Stack dir=1 blend=1: avg current list with global buffer 0.
        if (buf0Exists) {
            int other = 1 - l1Cur;
            gl.blend(quad, l1Fbo[other], l1Tex[l1Cur], buf0Tex[0], l1Tex[l1Cur],
                    2, 0, 0);
            l1Cur = other;
        }

        // ---- nested persistent list F1.1 ----
        // F1.1.0 LineMode replace 2px + F1.1.1 SuperScope waveform.
        lineRaster.clear();
        scope.runQuads(lineRaster, wave576, spec576, LM_REPLACE_2, beat,
                frameIndex, audio6);
        gl.drawLines(quad, c11Fbo[c11Cur], lineRaster, 0);

        // F1.1.2 Trans 32767 rect non-subpixel (y=y+.05), replace.
        if (!transBuilt) {
            transTab = AvsCpu.buildTransTable(transCtx, transProg, true, false, 0);
            gl.uploadTransMaps(transMapX[0], transMapY[0], transTab, false);
            transBuilt = true;
        }
        int c11Other = 1 - c11Cur;
        gl.trans(quad, c11Fbo[c11Other], c11Tex[c11Cur], transMapX[0], transMapY[0],
                false, false);
        c11Cur = c11Other;

        // F1.1.3 DM 17x17 polar subpixel replace (wrap=0).
        AvsCpu.setCommonVars(dm1Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm1Ctx.wave = wave576;
        dm1Ctx.spec = spec576;
        dm1Ctx.set("alpha", 0.5f);
        dm1Inited = true;
        if (dm1Frame != null) {
            dm1Frame.exec(dm1Ctx);
        }
        if (beat && dm1Beat != null) {
            dm1Beat.exec(dm1Ctx);
        }
        AvsCpu.dmGrid(dm1Ctx, dm1Point, 17, 17, 0, 0, dm1X, dm1Y, dm1A);
        gl.uploadDmGrid(dm1Tex[0], dm1Tex[1], dm1Tex[2], 17, 17, dm1X, dm1Y, dm1A);
        c11Other = 1 - c11Cur;
        gl.dm(quad, c11Fbo[c11Other], c11Tex[c11Cur], dm1Tex[0], dm1Tex[1], dm1Tex[2],
                17, 17, true, false, false);
        c11Cur = c11Other;

        // F1.1.4 beat-triggered nested list: FastBright double -> buffer 0.
        if (beat) {
            fake1114 = 10;
        }
        boolean use1114 = fake1114 > 0;
        fake1114--;
        if (use1114) {
            gl.fastBright(quad, buf0Fbo[0], c11Tex[c11Cur], 0);
            buf0Exists = true;
        }

        // blendOut=2: list1 = avg(list1, list11).
        int l1Other = 1 - l1Cur;
        gl.blend(quad, l1Fbo[l1Other], l1Tex[l1Cur], c11Tex[c11Cur], l1Tex[l1Cur],
                2, 0, 0);
        l1Cur = l1Other;

        // F1.2 Fadeout [30, 0].
        l1Other = 1 - l1Cur;
        gl.fadeOut(quad, l1Fbo[l1Other], l1Tex[l1Cur], 30, 0);
        l1Cur = l1Other;

        // F1.3 DM 2x2 polar subpixel replace (wrap=0).
        AvsCpu.setCommonVars(dm2Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm2Ctx.wave = wave576;
        dm2Ctx.spec = spec576;
        dm2Ctx.set("alpha", 0.5f);
        dm2Inited = true;
        if (dm2Frame != null) {
            dm2Frame.exec(dm2Ctx);
        }
        if (beat && dm2Beat != null) {
            dm2Beat.exec(dm2Ctx);
        }
        AvsCpu.dmGrid(dm2Ctx, dm2Point, 2, 2, 0, 0, dm2X, dm2Y, dm2A);
        gl.uploadDmGrid(dm2Tex[0], dm2Tex[1], dm2Tex[2], 2, 2, dm2X, dm2Y, dm2A);
        l1Other = 1 - l1Cur;
        gl.dm(quad, l1Fbo[l1Other], l1Tex[l1Cur], dm2Tex[0], dm2Tex[1], dm2Tex[2],
                2, 2, true, false, false);
        l1Cur = l1Other;

        // ---- root tail: OneTone (0xFF8000, average blend), FastBright double ----
        gl.onetone(quad, rootAFbo[0], l1Tex[l1Cur],
                AvsCpu.avsToArgb(16744448), 0, 1, false);
        gl.fastBright(quad, rootBFbo[0], rootATex[0], 0);

        frameIndex++;
        return rootBTex[0];
    }
}
