package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GPU (shader) port of "S_KuPeRS - Upward Current" (bundle 47).
 *
 * <p>Persistent list1/list15, depth blends, Blur, Dynamic Movement 25x25
 * and 2x2, ColorFade, Stack copies, FastBright, ColorMap and ChannelShift
 * all run as full-screen GPU passes; only SuperScope point loops and DM
 * grid nodes stay on CPU.</p>
 */
final class UpwardCurrentViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/S_KuPeRS - Upward Current.avs";
    private static final int LM_REPLACE_2 = 0x00020000;
    private static final int[] CHAN_BGR = {2, 1, 0};

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope[] scopes = new AvsScope[4];

    private final Eel.Context dm17Ctx = new Eel.Context();
    private Eel.Program dm17Point, dm17Frame, dm17Beat;
    private final float[] dm17X = new float[25 * 25];
    private final float[] dm17Y = new float[25 * 25];
    private final float[] dm17A = new float[25 * 25];

    private final Eel.Context dm3Ctx = new Eel.Context();
    private Eel.Program dm3Point, dm3Frame, dm3Beat;
    private final float[] dm3X = new float[4];
    private final float[] dm3Y = new float[4];
    private final float[] dm3A = new float[4];

    private final int[] l1Tex = new int[2], l1Fbo = new int[2];
    private final int[] l15Tex = new int[2], l15Fbo = new int[2];
    private final int[] blurTex = new int[1], blurFbo = new int[1];
    private final int[] buf1Tex = new int[1], buf1Fbo = new int[1];
    private final int[] buf0Tex = new int[1], buf0Fbo = new int[1];
    private final int[] rootTex = new int[2], rootFbo = new int[2];
    private final int[] dm17Tex = new int[3], dm3Tex = new int[3];
    private int lut;
    private int l1Cur, l15Cur;
    private boolean buf1Exists;
    private boolean targetsReady;
    private int bpmSkip;

    private final LineRaster lineRaster = new LineRaster(true);
    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    void init(AvsGl gl) {
        this.gl = gl;
        for (int i = 0; i < 4; i++) {
            scopes[i] = new AvsScope(globals, PRESET, "1." + (i + 1), 2, 1, 0xFFFFFF);
        }
        dm17Ctx.globals = globals;
        dm3Ctx.globals = globals;
        dm17Point = GeneratedEel.program(PRESET + "|F1.7|0");
        dm17Frame = GeneratedEel.program(PRESET + "|F1.7|1");
        dm17Beat = GeneratedEel.program(PRESET + "|F1.7|2");
        dm3Point = GeneratedEel.program(PRESET + "|F3|0");
        dm3Frame = GeneratedEel.program(PRESET + "|F3|1");
        dm3Beat = GeneratedEel.program(PRESET + "|F3|2");
    }

    boolean isReady() {
        return gl != null && gl.ready() && scopes[0].point != null
                && dm17Point != null && dm3Point != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(l1Tex, l1Fbo);
        gl.generateTargets(l15Tex, l15Fbo);
        gl.generateTargets(blurTex, blurFbo);
        gl.generateTargets(buf1Tex, buf1Fbo);
        gl.generateTargets(buf0Tex, buf0Fbo);
        gl.generateTargets(rootTex, rootFbo);
        for (int i = 0; i < 3; i++) {
            dm17Tex[i] = gl.newTexture();
            dm3Tex[i] = gl.newTexture();
        }
        lut = gl.createLut(CmTables.P47_CM1);
        l1Cur = 0;
        l15Cur = 0;
        buf1Exists = false;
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

        // ---- F1 persistent list ----
        lineRaster.clear();
        for (AvsScope s : scopes) {
            s.runQuads(lineRaster, wave576, spec576, LM_REPLACE_2, beat,
                    frameIndex, audio6);
        }
        gl.drawLines(quad, l1Fbo[l1Cur], lineRaster, 0);

        // F1.5 empty list depth blend with buffer 1 (previous frame's F1.9).
        if (buf1Exists) {
            int dst = 1 - l15Cur;
            gl.blend(quad, l15Fbo[dst], l15Tex[l15Cur], l1Tex[l1Cur], buf1Tex[0],
                    12, 0, 0);
            l15Cur = dst;
            int l1Dst = 1 - l1Cur;
            gl.blend(quad, l1Fbo[l1Dst], l1Tex[l1Cur], l15Tex[l15Cur], buf1Tex[0],
                    12, 0, 0);
            l1Cur = l1Dst;
        }

        // F1.6 Blur 4-tap -> blurTex (list1 itself stays for now).
        gl.blur4(quad, blurFbo[0], l1Tex[l1Cur]);

        // F1.7 DM 25x25 rect subpixel wrap blend=1 (alpha 0.5).
        AvsCpu.setCommonVars(dm17Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm17Ctx.wave = wave576;
        dm17Ctx.spec = spec576;
        dm17Ctx.set("alpha", 0.5f);
        if (dm17Frame != null) {
            dm17Frame.exec(dm17Ctx);
        }
        if (beat && dm17Beat != null) {
            dm17Beat.exec(dm17Ctx);
        }
        AvsCpu.dmGrid(dm17Ctx, dm17Point, 25, 25, 1, 1, dm17X, dm17Y, dm17A);
        gl.uploadDmGrid(dm17Tex[0], dm17Tex[1], dm17Tex[2], 25, 25,
                dm17X, dm17Y, dm17A);
        int l1Dst = 1 - l1Cur;
        gl.dm(quad, l1Fbo[l1Dst], blurTex[0], dm17Tex[0], dm17Tex[1], dm17Tex[2],
                25, 25, true, true, true);
        l1Cur = l1Dst;

        // F1.8 ColorFade (-15, 5, 11).
        l1Dst = 1 - l1Cur;
        gl.colorFade(quad, l1Fbo[l1Dst], l1Tex[l1Cur], -15, 5, 11);
        l1Cur = l1Dst;

        // F1.9 Stack dir=0: buffer 1 = copy of list result.
        gl.blend(quad, buf1Fbo[0], l1Tex[l1Cur], l1Tex[l1Cur], l1Tex[l1Cur],
                1, 0, 0);
        buf1Exists = true;

        // ---- F2 BPM: every 2nd beat passes ----
        if (beat) {
            bpmSkip++;
            if (bpmSkip >= 2) {
                bpmSkip = 0;
                beat = true;
            } else {
                beat = false;
            }
        } else {
            beat = false;
        }

        // F3 DM 2x2 polar subpixel wrap replace (list1 -> rootTex0).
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
        AvsCpu.dmGrid(dm3Ctx, dm3Point, 2, 2, 0, 1, dm3X, dm3Y, dm3A);
        gl.uploadDmGrid(dm3Tex[0], dm3Tex[1], dm3Tex[2], 2, 2, dm3X, dm3Y, dm3A);
        gl.dm(quad, rootFbo[0], l1Tex[l1Cur], dm3Tex[0], dm3Tex[1], dm3Tex[2],
                2, 2, true, false, true);
        int rootCur = 0;

        // F4 Stack: buffer 0 = copy of root.
        gl.blend(quad, buf0Fbo[0], rootTex[rootCur], rootTex[rootCur], rootTex[rootCur],
                1, 0, 0);

        // F5 list: FastBright double, blendOut=6 (list5 - parent).
        gl.fastBright(quad, blurFbo[0], rootTex[rootCur], 0);
        int rootDst = 1 - rootCur;
        gl.blend(quad, rootFbo[rootDst], rootTex[rootCur], blurTex[0], rootTex[rootCur],
                6, 0, 0);
        rootCur = rootDst;

        // F6 FastBright double.
        rootDst = 1 - rootCur;
        gl.fastBright(quad, rootFbo[rootDst], rootTex[rootCur], 0);
        rootCur = rootDst;

        // F7 ColorMap key=max replace.
        rootDst = 1 - rootCur;
        gl.colorMap(quad, rootFbo[rootDst], rootTex[rootCur], lut, 4, 0, 0);
        rootCur = rootDst;

        // F8 list: ChannelShift BGR, blendOut=12 inverted buffer0 depth.
        gl.channelShift(quad, blurFbo[0], rootTex[rootCur], CHAN_BGR);
        rootDst = 1 - rootCur;
        gl.blend(quad, rootFbo[rootDst], rootTex[rootCur], blurTex[0], buf0Tex[0],
                12, 0, 1);

        frameIndex++;
        return rootTex[rootDst];
    }
}
