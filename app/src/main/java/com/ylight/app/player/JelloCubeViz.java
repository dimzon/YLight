package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.util.Random;

/**
 * GPU (shader) port of "UnConeD - Jello Cube" (bundle 61), with a
 * colour-cycling neon glow composite on the displayed frame.
 *
 * <p>Persistent list1 (polar Trans + beat Contrast max), root ColorMap,
 * cleared list3 (Starfield, 12 additive SuperScopes, Convolution 7x7) and
 * the final subtract blend all run as GPU passes; only SuperScope point
 * loops, Starfield bookkeeping and Trans table construction stay on CPU.
 * A final display pass tints the feedback by a slowly cycling hue, keeps a
 * soft coloured ambient glow driven by audio energy, and adds neon edges
 * from the blurred list3 so the effect stays vivid even without beats.</p>
 */
final class JelloCubeViz {
    private static final int W = AvsCpu.W;
    private static final int H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final String PRESET = "Winamp 5 Picks/UnConeD - Jello Cube.avs";
    private static final int LM_ADD_1 = 0x00010001;
    private static final int[] CONV = {
            1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 2, 4,
            2, 0, 0, 0, 1, 4, 2, 4, 1, 0, 0, 0, 2, 4, 2, 0, 0, 0, 0, 0, 1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8};
    private static final int STAR_COUNT = 356;

    static final String GLOW_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uBase,uEdges;\n"
            + "uniform float uHue,uPulse;\n"
            + "vec3 hsv(vec3 c){\n"
            + " vec4 K=vec4(1.0,2.0/3.0,1.0/3.0,3.0);\n"
            + " vec3 p=abs(fract(c.xxx+K.xyz)*6.0-K.www);\n"
            + " return c.z*mix(K.xxx,clamp(p-K.xxx,0.0,1.0),c.y);\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 base=floor(texture2D(uBase,vUv).rgb*255.0+0.5)/255.0;\n"
            + " vec3 edges=floor(texture2D(uEdges,vUv).rgb*255.0+0.5)/255.0;\n"
            + " float lum=max(base.r,max(base.g,base.b));\n"
            + " float el=max(edges.r,max(edges.g,edges.b));\n"
            + " float h1=fract(uHue+vUv.x*0.07-vUv.y*0.05);\n"
            + " float h2=fract(uHue+0.42+vUv.x*0.05+vUv.y*0.04);\n"
            + " vec3 hueA=hsv(vec3(h1,0.82,1.0));\n"
            + " vec3 hueB=hsv(vec3(h2,0.78,1.0));\n"
            + " vec3 bg=mix(base,hueA*lum,0.68);\n"
            + " bg*=0.85+0.35*uPulse;\n"
            + " bg+=hueB*(0.035+0.09*uPulse);\n"
            + " vec3 glow=hueB*(el*(1.15+0.85*uPulse));\n"
            + " vec3 col=min(vec3(1.0),bg+edges*0.30+glow*0.9);\n"
            + " gl_FragColor=vec4(col,1.0);\n"
            + "}\n";

    private AvsGl gl;
    private final Eel.Globals globals = new Eel.Globals();
    private final AvsScope[] scopes = new AvsScope[12];
    private final Eel.Context transCtx = new Eel.Context();
    private Eel.Program transProg;
    private boolean transBuilt;

    private final int[] l1Tex = new int[2], l1Fbo = new int[2];
    private final int[] list11Tex = new int[1], list11Fbo = new int[1];
    private final int[] buf0Tex = new int[1], buf0Fbo = new int[1];
    private final int[] list3Tex = new int[1], list3Fbo = new int[1];
    private final int[] rootTex = new int[1], rootFbo = new int[1];
    private final int[] transMapX = new int[1], transMapY = new int[1];
    private final float[] kernel = new float[49];
    private int lut;
    private int l1Cur;
    private boolean buf0Exists;
    private boolean targetsReady;
    private int fake11;
    private int glowProgram, glowPos, glowUv, glowHue, glowPulse;
    private float hue;
    private float pulse;

    private final LineRaster starRaster = new LineRaster(true);
    private final LineRaster scopeRaster = new LineRaster(true);

    // Starfield state (engine-level shared RNG).
    private final float[] starX = new float[STAR_COUNT];
    private final float[] starY = new float[STAR_COUNT];
    private final float[] starZ = new float[STAR_COUNT];
    private final float[] starSpeed = new float[STAR_COUNT];
    private boolean starsInited;
    private final float warpSpeed = Float.intBitsToFloat(1091399844);
    private final Random engineRandom = new Random(1234);

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final float[] audio6 = new float[6];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private long frameIndex;

    JelloCubeViz() {
        for (int i = 0; i < 49; i++) {
            kernel[i] = CONV[4 + i];
        }
    }

    void init(AvsGl gl) {
        this.gl = gl;
        for (int i = 0; i < 12; i++) {
            scopes[i] = new AvsScope(globals, PRESET, "3." + (i + 2), 2, 1, 0xFFFFFF);
        }
        transCtx.globals = globals;
        transProg = GeneratedEel.program(PRESET + "|F1.0|0");
        glowProgram = SpectrumRenderer.linkProgram(AvsGl.VERT_TEX, GLOW_FRAGMENT);
        if (glowProgram != 0) {
            glowPos = GLES20.glGetAttribLocation(glowProgram, "aPos");
            glowUv = GLES20.glGetAttribLocation(glowProgram, "aUv");
            glowHue = GLES20.glGetUniformLocation(glowProgram, "uHue");
            glowPulse = GLES20.glGetUniformLocation(glowProgram, "uPulse");
            int uBase = GLES20.glGetUniformLocation(glowProgram, "uBase");
            int uEdges = GLES20.glGetUniformLocation(glowProgram, "uEdges");
            GLES20.glUseProgram(glowProgram);
            GLES20.glUniform1i(uBase, 0);
            GLES20.glUniform1i(uEdges, 1);
            GLES20.glUseProgram(0);
        }
    }

    boolean isReady() {
        return gl != null && gl.ready() && scopes[0].point != null && transProg != null
                && glowProgram != 0 && glowPos >= 0 && glowUv >= 0;
    }

    private boolean ensureTargets() {
        if (targetsReady) {
            return true;
        }
        gl.generateTargets(l1Tex, l1Fbo);
        gl.generateTargets(list11Tex, list11Fbo);
        gl.generateTargets(buf0Tex, buf0Fbo);
        gl.generateTargets(list3Tex, list3Fbo);
        gl.generateTargets(rootTex, rootFbo);
        transMapX[0] = gl.newTexture();
        transMapY[0] = gl.newTexture();
        lut = gl.createLut(CmTables.P61_CM1);
        l1Cur = 0;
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

        // ---- F1 persistent list: Trans polar, beat Contrast max ----
        if (!transBuilt) {
            int[] tab = AvsCpu.buildTransTable(transCtx, transProg, false, true, 0);
            gl.uploadTransMaps(transMapX[0], transMapY[0], tab, true);
            transBuilt = true;
        }
        int transTexIdx = 1 - l1Cur;
        gl.trans(quad, l1Fbo[transTexIdx], l1Tex[l1Cur], transMapX[0], transMapY[0],
                true, false);

        if (beat) {
            fake11 = 1;
        }
        boolean use11 = fake11 > 0;
        fake11--;
        if (use11) {
            if (buf0Exists) {
                int gray = AvsCpu.avsToArgb(10461087);
                gl.contrast(quad, list11Fbo[0], buf0Tex[0], 2, gray, gray, 10 * 2);
            }
            // blendOut=3 max(transResult, contrast(buf0)) -> old persistent slot.
            gl.blend(quad, l1Fbo[l1Cur], l1Tex[transTexIdx], list11Tex[0],
                    l1Tex[transTexIdx], 3, 0, 0);
            // l1Cur stays on the slot that now holds the max result.
        } else {
            l1Cur = transTexIdx;
        }

        // ---- F2 root ColorMap key=R replace ----
        gl.colorMap(quad, rootFbo[0], l1Tex[l1Cur], lut, 0, 0, 0);

        // ---- F3 cleared list: Starfield, 12 additive scopes, Conv 7x7 ----
        gl.clear(list3Fbo[0], 0x000000);
        starRaster.clear();
        runStarfield(starRaster);
        gl.drawLines(quad, list3Fbo[0], starRaster, 0);
        scopeRaster.clear();
        for (AvsScope s : scopes) {
            s.runQuads(scopeRaster, wave576, spec576, LM_ADD_1, beat, frameIndex, audio6);
        }
        gl.drawLines(quad, list3Fbo[0], scopeRaster, 1);

        // F3.14 Convolution 7x7 (scale 8) -> F3.15 Stack buffer 0 copy.
        gl.conv7(quad, buf0Fbo[0], list3Tex[0], kernel, CONV[54], CONV[53] * 256f);
        buf0Exists = true;

        // blendOut=5: root = max(0, root - list3).
        int outIdx = 1 - l1Cur;
        gl.blend(quad, l1Fbo[outIdx], rootTex[0], buf0Tex[0], rootTex[0],
                5, 0, 0);

        // Enhanced display pass: hue-cycling tint + neon edges, kept out
        // of the feedback path so the preset's motion stays unchanged.
        float wsum = 0f;
        float ssum = 0f;
        for (int i = 0; i < WAVE_POINTS; i++) {
            float s = wave576[i];
            wsum += s * s;
            ssum += spec576[i];
        }
        float energy = (float) Math.sqrt(wsum / WAVE_POINTS) * 2.2f
                + (ssum / WAVE_POINTS) * 0.8f;
        if (energy > 1f) {
            energy = 1f;
        }
        if (beat) {
            energy = Math.max(energy, 0.85f);
        }
        pulse += (energy - pulse) * (energy > pulse ? 0.35f : 0.08f);
        hue += 0.0022f + 0.0032f * pulse;
        if (hue >= 1f) {
            hue -= 1f;
        }
        drawGlow(quad, rootFbo[0], l1Tex[outIdx], buf0Tex[0], hue, pulse);

        frameIndex++;
        return rootTex[0];
    }

    private void drawGlow(int quad, int dstFbo, int baseTex, int edgeTex,
                          float hueValue, float pulseValue) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, W, H);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(glowProgram);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, baseTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE1);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, edgeTex);
        GLES20.glUniform1f(glowHue, hueValue);
        GLES20.glUniform1f(glowPulse, pulseValue);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quad);
        GLES20.glEnableVertexAttribArray(glowPos);
        GLES20.glEnableVertexAttribArray(glowUv);
        GLES20.glVertexAttribPointer(glowPos, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(glowUv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(glowPos);
        GLES20.glDisableVertexAttribArray(glowUv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE1);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    private void runStarfield(LineRaster out) {
        if (!starsInited) {
            for (int i = 0; i < STAR_COUNT; i++) {
                createStar(i);
            }
            starsInited = true;
        }
        int starColor = AvsCpu.avsToArgb(65535);
        for (int i = 0; i < STAR_COUNT; i++) {
            if (starZ[i] <= 0f) {
                createStar(i);
                continue;
            }
            int nx = Math.round((starX[i] * 128f) / starZ[i]) + W / 2;
            int ny = Math.round((starY[i] * 128f) / starZ[i]) + H / 2;
            if (nx > 0 && nx < W && ny > 0 && ny < H) {
                int gray = (int) ((255f - starZ[i]) * starSpeed[i]);
                int c = 0xFF000000 | (AvsCpu.clamp255(gray) << 16)
                        | (AvsCpu.clamp255(gray) << 8) | AvsCpu.clamp255(gray);
                if (starColor != 0xFFFFFFFF) {
                    c = AvsCpu.blendAdj(c, starColor,
                            Math.max(0, Math.min(255, gray >> 4)));
                }
                out.plot(nx, ny, ((c >> 16) & 255) / 255f,
                        ((c >> 8) & 255) / 255f, (c & 255) / 255f);
                starZ[i] -= starSpeed[i] * warpSpeed;
            } else {
                createStar(i);
            }
        }
    }

    private void createStar(int i) {
        starX[i] = (engineRandom.nextFloat() * 2f - 1f) * W;
        starY[i] = (engineRandom.nextFloat() * 2f - 1f) * H;
        starZ[i] = 200f + engineRandom.nextFloat() * 55f;
        starSpeed[i] = 0.5f + engineRandom.nextFloat();
    }
}
