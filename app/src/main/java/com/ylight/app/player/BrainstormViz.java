package com.ylight.app.player;

import com.ylight.app.player.gen.GeneratedEel;

import java.util.Random;

/**
 * GPU (shader) port of "Duo - Brainstorm" (bundle 35).
 *
 * <p>Persistent list F1 holds XOR line accumulation in ping-pong FBO
 * textures; line segments are applied through a mask FBO + XOR shader.
 * Dynamic Movement, ColorFade, Blur, OneTone, Brightness, Invert and the
 * final max-composite are full-screen GPU passes.</p>
 */
final class BrainstormViz {
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET = "Winamp 5 Picks/Duo - Brainstorm.avs";
    private static final int LM_XOR_5 = 0x00050008;

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope scope11 = new AvsScope(globals, PRESET, "1.1", 1, 1, 0xFFFFFF);
    private final AvsScope scope12 = new AvsScope(globals, PRESET, "1.2", 1, 1, 0xFFFFFF);

    private final Eel.Context dm13Ctx = new Eel.Context();
    private Eel.Program dm13Point, dm13Frame, dm13Beat, dm13Init;
    private boolean dm13Inited;
    private final float[] dm13X = new float[9 * 9];
    private final float[] dm13Y = new float[9 * 9];
    private final float[] dm13A = new float[9 * 9];

    private final Eel.Context dm50Ctx = new Eel.Context();
    private Eel.Program dm50Point, dm50Frame, dm50Beat, dm50Init;
    private boolean dm50Inited;
    private final float[] dm50X = new float[9 * 9];
    private final float[] dm50Y = new float[9 * 9];
    private final float[] dm50A = new float[9 * 9];

    private final int[] l1Tex = new int[2], l1Fbo = new int[2];
    private final int[] maskTex = new int[1], maskFbo = new int[1];
    private final int[] tailTex = new int[2], tailFbo = new int[2];
    private final int[] f5Tex = new int[2], f5Fbo = new int[2];
    private final int[] dm13Tex = new int[3], dm50Tex = new int[3];
    private final LineRaster lineRaster = new LineRaster();
    private int l1Cur;
    private boolean targetsReady;
    private int fake16;
    private int bpmSkip;
    private final int[] fadePos = {4, 4, -32};
    private final int[] faders = {4, 4, -32};
    private final int[] beatFaders = {28, 29, -32};
    private final Random random = new Random(1234);

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    void init(AvsGl gl) {
        this.gl = gl;
        dm13Ctx.globals = globals;
        dm50Ctx.globals = globals;
        dm13Point = GeneratedEel.program(PRESET + "|F1.3|0");
        dm13Frame = GeneratedEel.program(PRESET + "|F1.3|1");
        dm13Beat = GeneratedEel.program(PRESET + "|F1.3|2");
        dm13Init = GeneratedEel.program(PRESET + "|F1.3|3");
        dm50Point = GeneratedEel.program(PRESET + "|F5.0|0");
        dm50Frame = GeneratedEel.program(PRESET + "|F5.0|1");
        dm50Beat = GeneratedEel.program(PRESET + "|F5.0|2");
        dm50Init = GeneratedEel.program(PRESET + "|F5.0|3");
    }

    boolean isReady() {
        return gl != null && gl.ready() && scope11.point != null && scope12.point != null
                && dm13Point != null && dm50Point != null;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(l1Tex, l1Fbo);
        gl.generateTargets(maskTex, maskFbo);
        gl.generateTargets(tailTex, tailFbo);
        gl.generateTargets(f5Tex, f5Fbo);
        for (int i = 0; i < 3; i++) {
            dm13Tex[i] = gl.newTexture();
            dm50Tex[i] = gl.newTexture();
        }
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

        // ---- persistent list F1: XOR SuperScope lines onto list1 ----
        lineRaster.clear();
        scope11.runQuads(lineRaster, wave576, spec576, LM_XOR_5, beat, frameIndex, audio6);
        scope12.runQuads(lineRaster, wave576, spec576, LM_XOR_5, beat, frameIndex, audio6);
        for (int s = 0; s < lineRaster.segCount; s++) {
            int st = lineRaster.segStart[s], en = lineRaster.segEnd[s];
            gl.clear(maskFbo[0], 0x000000);
            gl.drawLineRange(maskFbo[0], lineRaster.data, st, en, 0);
            int dst = 1 - l1Cur;
            gl.xorApply(quad, l1Fbo[dst], l1Tex[l1Cur], maskTex[0]);
            l1Cur = dst;
        }

        // F1.3 DM 9x9 polar subpixel replace.
        AvsCpu.setCommonVars(dm13Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm13Ctx.wave = wave576;
        dm13Ctx.spec = spec576;
        dm13Ctx.set("alpha", 0.5f);
        if (!dm13Inited) {
            if (dm13Init != null) {
                dm13Init.exec(dm13Ctx);
            }
            dm13Inited = true;
        }
        if (dm13Frame != null) {
            dm13Frame.exec(dm13Ctx);
        }
        if (beat && dm13Beat != null) {
            dm13Beat.exec(dm13Ctx);
        }
        AvsCpu.dmGrid(dm13Ctx, dm13Point, 9, 9, 0, 0, dm13X, dm13Y, dm13A);
        gl.uploadDmGrid(dm13Tex[0], dm13Tex[1], dm13Tex[2], 9, 9, dm13X, dm13Y, dm13A);
        int dst = 1 - l1Cur;
        gl.dm(quad, l1Fbo[dst], l1Tex[l1Cur], dm13Tex[0], dm13Tex[1], dm13Tex[2],
                9, 9, true, false, false);
        l1Cur = dst;

        // F1.4 ColorFade (enabled=5, stateful faders with beat reset).
        updateFadePos(beat);
        dst = 1 - l1Cur;
        gl.colorFade(quad, l1Fbo[dst], l1Tex[l1Cur], fadePos[0], fadePos[1], fadePos[2]);
        l1Cur = dst;

        // F1.5 BPM skip=3: every 4th beat passes.
        boolean bpmBeat = false;
        if (beat) {
            bpmSkip++;
            if (bpmSkip >= 4) {
                bpmSkip = 0;
                bpmBeat = true;
            }
        }
        beat = bpmBeat;

        // F1.6 beat-triggered empty list: clears parent to black.
        if (beat) {
            fake16 = 10;
        }
        boolean use16 = fake16 > 0;
        fake16--;
        if (use16) {
            gl.clear(l1Fbo[l1Cur], 0x000000);
        }

        // F1.7 Blur 4-tap.
        dst = 1 - l1Cur;
        gl.blur4(quad, l1Fbo[dst], l1Tex[l1Cur]);
        l1Cur = dst;

        // ---- root tail ----
        // F2 Invert.
        int src = l1Tex[l1Cur];
        gl.invert(quad, tailFbo[0], src);
        // F3 OneTone (33023, invert, replace).
        gl.onetone(quad, tailFbo[1], tailTex[0], AvsCpu.avsToArgb(33023), 0, 0, true);
        // F4 Brightness (+2354 each, replace).
        float bf = (4096f + 2354f) / 4096f;
        gl.brightness(quad, tailFbo[0], tailTex[1], bf, bf, bf);
        // root content now in tailTex[0]

        // F5 list: DM50 9x9 rect subpixel replace, then OneTone red add, max.
        AvsCpu.setCommonVars(dm50Ctx, beat, (float) frameIndex, frameIndex / 60f, audio6);
        dm50Ctx.wave = wave576;
        dm50Ctx.spec = spec576;
        dm50Ctx.set("alpha", 0.5f);
        if (!dm50Inited) {
            if (dm50Init != null) {
                dm50Init.exec(dm50Ctx);
            }
            dm50Inited = true;
        }
        if (dm50Frame != null) {
            dm50Frame.exec(dm50Ctx);
        }
        if (beat && dm50Beat != null) {
            dm50Beat.exec(dm50Ctx);
        }
        AvsCpu.dmGrid(dm50Ctx, dm50Point, 9, 9, 1, 0, dm50X, dm50Y, dm50A);
        gl.uploadDmGrid(dm50Tex[0], dm50Tex[1], dm50Tex[2], 9, 9, dm50X, dm50Y, dm50A);
        gl.dm(quad, f5Fbo[0], tailTex[0], dm50Tex[0], dm50Tex[1], dm50Tex[2],
                9, 9, true, false, false);
        gl.onetone(quad, f5Fbo[1], f5Tex[0], 0xFF0000, 1, 0, false);
        gl.blend(quad, tailFbo[1], tailTex[0], f5Tex[1], tailTex[0], 3, 0, 0);

        frameIndex++;
        return tailTex[1];
    }

    private void updateFadePos(boolean beat) {
        if (fadePos[0] < faders[0]) fadePos[0]++;
        if (fadePos[1] < faders[2]) fadePos[1]++;
        if (fadePos[2] < faders[1]) fadePos[2]++;
        if (fadePos[0] > faders[0]) fadePos[0]--;
        if (fadePos[1] > faders[2]) fadePos[1]--;
        if (fadePos[2] > faders[1]) fadePos[2]--;
        if ((5 & 4) == 0) {
            System.arraycopy(faders, 0, fadePos, 0, 3);
        } else if (beat && (5 & 2) != 0) {
            fadePos[0] = random.nextInt(32) - 6;
            fadePos[1] = random.nextInt(64) - 32;
            if (fadePos[1] < 0 && fadePos[1] > -16) fadePos[1] = -32;
            if (fadePos[1] >= 0 && fadePos[1] < 16) fadePos[1] = 32;
            fadePos[2] = random.nextInt(32) - 6;
        } else if (beat) {
            System.arraycopy(beatFaders, 0, fadePos, 0, 3);
        }
    }
}
