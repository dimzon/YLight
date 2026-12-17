package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

/**
 * GPU (shader) port of "Degnic - Adrealine rush" (bundle 34).
 *
 * <p>Persistent list F1 (Convolution 7x7, Blitter FB, nested point-scope
 * depth blend) lives in ping-pong FBO textures; the root tail (ColorMap,
 * Trans, Multiplier, ColorMap x2, ColorFade, ChannelShift) is a chain of
 * full-screen GPU passes. Only SuperScope points stay on the CPU.</p>
 */
final class AdrealineViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET =
            "Winamp 5 Picks/Degnic-Adrealine rush.avs";
    private static final int[] CONV = {
            1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 2, 1,
            2, 0, 0, 0, 0, 1, 13, 1, 0, 0, 0, 0, 2, 1, 2, 0, 0, 0, 2, 0, 0, 0,
            2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32};
    private static final int[] CHAN_BGR = {2, 1, 0};

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope scope120 = new AvsScope(globals, PRESET, "1.2.0", 2, 0, 0xFFFFFF);

    private final Eel.Context trans3Ctx = new Eel.Context();
    private Eel.Program trans3Prog;
    private boolean trans3Built;
    private final Eel.Context trans5Ctx = new Eel.Context();
    private Eel.Program trans5Prog;
    private boolean trans5Built;

    private final int[] l1Tex = new int[2], l1Fbo = new int[2];
    private final int[] list12Tex = new int[1], list12Fbo = new int[1];
    private final int[] tailTex = new int[2], tailFbo = new int[2];
    private final int[] mapX3 = new int[1], mapY3 = new int[1];
    private final int[] mapX5 = new int[1], mapY5 = new int[1];
    private int lut1, lut2, lut3;
    private final float[] kernel = new float[49];
    private final LineRaster lineRaster = new LineRaster(true);
    private final int[] blitCount = new int[1];
    private int l1Cur;
    private boolean targetsReady;

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    AdrealineViz() {
        for (int i = 0; i < 49; i++) {
            kernel[i] = CONV[4 + i];
        }
    }

    void init(AvsGl gl) {
        this.gl = gl;
        trans3Ctx.globals = globals;
        trans5Ctx.globals = globals;
        trans3Prog = GeneratedEel.program(PRESET + "|F3|0");
        trans5Prog = GeneratedEel.program(PRESET + "|F5|0");
    }

    boolean isReady() {
        return gl != null && gl.ready() && scope120.point != null
                && trans3Prog != null && trans5Prog != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(l1Tex, l1Fbo);
        gl.generateTargets(list12Tex, list12Fbo);
        gl.generateTargets(tailTex, tailFbo);
        mapX3[0] = gl.newTexture();
        mapY3[0] = gl.newTexture();
        mapX5[0] = gl.newTexture();
        mapY5[0] = gl.newTexture();
        lut1 = gl.createLut(CmTables.P34_CM1);
        lut2 = gl.createLut(CmTables.P34_CM2);
        lut3 = gl.createLut(CmTables.P34_CM3);
        l1Cur = 0;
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

        // ---- persistent list F1 ----
        // F1.0 Convolution 7x7 (scale 32).
        int dst = 1 - l1Cur;
        gl.conv7(quad, l1Fbo[dst], l1Tex[l1Cur], kernel, CONV[54], CONV[53] * 256f);
        l1Cur = dst;

        // F1.1 Blitter FB 27/22 beat reset, subpixel, average blend.
        if (beat) {
            blitCount[0] = 22;
        }
        int fval = Math.min(blitCount[0], 27);
        blitCount[0] += 3;
        if (fval < 0) {
            fval = 0;
        }
        if (fval != 32) {
            dst = 1 - l1Cur;
            gl.blitter(quad, l1Fbo[dst], l1Tex[l1Cur], fval / 32f, true);
            l1Cur = dst;
        }

        // F1.2 cleared nested list: point SuperScope + depth blend into cur.
        gl.clear(list12Fbo[0], 0x000000);
        lineRaster.clear();
        scope120.runQuads(lineRaster, wave576, spec576, 0, beat, frameIndex, audio6);
        gl.drawLines(quad, list12Fbo[0], lineRaster, 0);
        dst = 1 - l1Cur;
        gl.blend(quad, l1Fbo[dst], l1Tex[l1Cur], list12Tex[0], list12Tex[0],
                12, 0, 0);
        l1Cur = dst;

        // ---- root tail F2..F9 on fresh frame (list1 stays persistent) ----
        int src = l1Tex[l1Cur];
        int out = tailTex[0];
        gl.colorMap(quad, tailFbo[0], src, lut1, 3, 6, 0);
        src = out;
        out = tailTex[1];

        // F3 Trans 32767 polar subpixel wrap=0 blend=1.
        if (!trans3Built) {
            int[] tab = AvsCpu.buildTransTable(trans3Ctx, trans3Prog, false, true, 0);
            gl.uploadTransMaps(mapX3[0], mapY3[0], tab, true);
            trans3Built = true;
        }
        gl.trans(quad, tailFbo[1], src, mapX3[0], mapY3[0], true, true);
        src = tailTex[1];
        out = tailTex[0];

        // F4 Multiplier 3 (x2).
        gl.multiplier(quad, tailFbo[0], src, 3);
        src = tailTex[0];
        out = tailTex[1];

        // F5 Trans 32767 rect subpixel wrap=0 blend=1.
        if (!trans5Built) {
            int[] tab = AvsCpu.buildTransTable(trans5Ctx, trans5Prog, true, true, 0);
            gl.uploadTransMaps(mapX5[0], mapY5[0], tab, true);
            trans5Built = true;
        }
        gl.trans(quad, tailFbo[1], src, mapX5[0], mapY5[0], true, true);
        src = tailTex[1];
        out = tailTex[0];

        // F6 ColorMap key=B add; F7 ColorMap key=R add.
        gl.colorMap(quad, tailFbo[0], src, lut2, 2, 1, 0);
        gl.colorMap(quad, tailFbo[1], tailTex[0], lut3, 0, 1, 0);
        // F8 ColorFade fixed faders (-11, 32, 9).
        gl.colorFade(quad, tailFbo[0], tailTex[1], -11, 32, 9);
        // F9 ChannelShift mode 1021 (BGR), onbeat=0.
        gl.channelShift(quad, tailFbo[1], tailTex[0], CHAN_BGR);

        frameIndex++;
        return tailTex[1];
    }
}
