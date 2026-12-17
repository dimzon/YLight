package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "justin and tag - brainbug 2 remix" (bundle 79).
 *
 * <p>Root list never clears. Every frame runs, in order: Fadeout(12) on the
 * persistent buffer, a custom Trans warp (polar distortion written in the
 * preset's EEL, translated to GLSL), LineMode(additive, 1px) and one
 * SuperScope that draws additive lines.</p>
 */
final class BrainbugViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_POINTS = 2048;
    private static final int MAX_VERTS = MAX_POINTS * 2;
    private static final String PRESET =
            "Winamp 5 Picks/justin and tag - brainbug 2 remix.avs";
    private static final float FADE = 12f;

    static final String TEX_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    static final String LINE_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec3 aColor;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " gl_PointSize=1.0;\n"
            + " vColor=aColor;\n"
            + "}\n";

    static final String LINE_FRAGMENT = "precision mediump float;\n"
            + "varying vec3 vColor;\n"
            + "void main(){ gl_FragColor=vec4(vColor,1.0); }\n";

    // Fadeout(12, color 0): every channel is reduced by 12.
    static final String FADE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " c=max(c-12.0,vec3(0.0));\n"
            + " gl_FragColor=vec4(c/255.0,1.0);\n"
            + "}\n";

    // Trans custom (effect 32767, subpixel, no wrap): the preset code is
    //   r=r+sin(d*pi*4)*0.1; d=(0.99+0.04*cos(r*32))*d;
    static final String TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uMaxd;\n"
            + "void main(){\n"
            + " vec2 avs=vec2(vUv.x*uSize.x,(1.0-vUv.y)*uSize.y);\n"
            + " vec2 d=avs-uSize*0.5;\n"
            + " float dn=length(d)/uMaxd;\n"
            + " float r=atan(d.y,d.x)+1.5707963;\n"
            + " r=r+sin(dn*3.14159265*4.0)*0.1;\n"
            + " float dd=(0.99+0.04*cos(r*32.0))*dn;\n"
            + " dd*=uMaxd;\n"
            + " r-=1.5707963;\n"
            + " vec2 src=uSize*0.5+vec2(cos(r),sin(r))*dd;\n"
            + " gl_FragColor=texture2D(uTex,vec2(src.x/uSize.x,1.0-src.y/uSize.y));\n"
            + "}\n";

    private final int[] textures = new int[2];
    private final int[] framebuffers = new int[2];
    private final int[] lineVbo = new int[1];
    private final float[] vertData = new float[MAX_VERTS * 5];
    private int vertFloats;
    private final FloatBuffer upload = ByteBuffer
            .allocateDirect(MAX_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] wave576 = new float[WAVE_POINTS];

    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Eel.Context ssCtx = new Eel.Context();
    private Eel.Program ssPoint, ssFrame, ssBeat, ssInit;
    private boolean ssInited;

    private int lineProgram, fadeProgram, transProgram;
    private int linePosition, lineColor, lineResolution;
    private int texPosition, texUv;
    private int fadeSource;
    private int transSource, transSize, transMaxd;

    private int current;
    private boolean targetsReady;
    private long frameIndex;
    private int beatCount;

    void init(int line, int fade, int trans) {
        lineProgram = line;
        fadeProgram = fade;
        transProgram = trans;
        ssPoint = GeneratedEel.program(PRESET + "|F3|0");
        ssFrame = GeneratedEel.program(PRESET + "|F3|1");
        ssBeat = GeneratedEel.program(PRESET + "|F3|2");
        ssInit = GeneratedEel.program(PRESET + "|F3|3");
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texPosition = GLES20.glGetAttribLocation(fade, "aPos");
        texUv = GLES20.glGetAttribLocation(fade, "aUv");
        fadeSource = GLES20.glGetUniformLocation(fade, "uTex");
        transSource = GLES20.glGetUniformLocation(trans, "uTex");
        transSize = GLES20.glGetUniformLocation(trans, "uSize");
        transMaxd = GLES20.glGetUniformLocation(trans, "uMaxd");
    }

    boolean isReady() {
        return lineProgram != 0 && fadeProgram != 0 && transProgram != 0
                && ssPoint != null && ssFrame != null && ssBeat != null
                && ssInit != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        quadVbo = quad;
        sampleWave(wave);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        if (beat) {
            beatCount++;
        }
        frameIndex++;
        int next = 1 - current;
        runTexturePass(fadeProgram, textures[current], framebuffers[next],
                texPosition, texUv, fadeSource);
        current = next;
        next = 1 - current;
        GLES20.glUseProgram(transProgram);
        GLES20.glUniform2f(transSize, SRC_W, SRC_H);
        GLES20.glUniform1f(transMaxd,
                (float) (Math.sqrt((double) SRC_W * SRC_W + (double) SRC_H * SRC_H) / 2.0));
        runTexturePass(transProgram, textures[current], framebuffers[next],
                texPosition, texUv, transSource);
        current = next;
        runSuperScope(beat);
        return textures[current];
    }

    private void runTexturePass(int program, int sourceTex, int destFbo,
                                int position, int uv, int texLoc) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(program);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(texLoc, 0);
        drawQuad(position, uv);
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void runSuperScope(boolean beat) {
        Eel.Context ctx = ssCtx;
        ctx.wave = wave576;
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        if (!ssInited) {
            ssInit.exec(ctx);
            ssInited = true;
        }
        ssFrame.exec(ctx);
        if (beat) {
            ssBeat.exec(ctx);
        }
        int n = Math.min((int) ctx.get("n"), MAX_POINTS);
        vertFloats = 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            ssPoint.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            int r = makeint(ctx.get("red"));
            int g = makeint(ctx.get("green"));
            int b = makeint(ctx.get("blue"));
            if (ctx.get("skip") < 0.00001f && candraw && (r | g | b) != 0
                    && vertFloats + 10 <= vertData.length) {
                addVert(lx, ly, r, g, b);
                addVert(px, py, r, g, b);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        if (Boolean.getBoolean("brainbug.debug") && frameIndex % 60 == 0) {
            System.out.printf("brainbug n=%d verts=%d beats=%d rv=%.2f gv=%.2f bv=%.2f%n",
                    n, vertFloats / 5, beatCount, ctx.get("rv"), ctx.get("gv"),
                    ctx.get("bv"));
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[current]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glLineWidth(1f);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        upload.clear();
        upload.put(vertData, 0, vertFloats).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, vertFloats * 4, upload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_LINES, 0, vertFloats / 5);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private void addVert(int x, int y, int r, int g, int b) {
        vertData[vertFloats++] = x;
        vertData[vertFloats++] = y;
        vertData[vertFloats++] = r / 255f;
        vertData[vertFloats++] = g / 255f;
        vertData[vertFloats++] = b / 255f;
    }

    private void sampleWave(float[] wave) {
        int length = wave != null ? wave.length : 0;
        for (int i = 0; i < WAVE_POINTS; i++) {
            int idx = length > 0 ? (int) ((long) i * length / WAVE_POINTS) : 0;
            wave576[i] = length > 0 ? wave[Math.min(idx, length - 1)] : 0f;
        }
    }

    private float waveAt(float frac) {
        float pos = (frac < 0f ? 0f : Math.min(frac, 1f)) * (WAVE_POINTS - 1);
        int lo = (int) pos;
        int hi = Math.min(lo + 1, WAVE_POINTS - 1);
        float f = pos - lo;
        return wave576[lo] * (1f - f) + wave576[hi] * f;
    }

    private static int makeint(float v) {
        if (v <= 0f) {
            return 0;
        }
        if (v >= 1f) {
            return 255;
        }
        return (int) (v * 255f);
    }

    private boolean ensureTargets() {
        GLES20.glGenTextures(textures.length, textures, 0);
        GLES20.glGenFramebuffers(framebuffers.length, framebuffers, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < textures.length; i++) {
            SpectrumRenderer.setupFeedbackTarget(framebuffers[i], textures[i],
                    SRC_W, SRC_H);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[i]);
            if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER)
                    != GLES20.GL_FRAMEBUFFER_COMPLETE) {
                return false;
            }
            GLES20.glClearColor(0f, 0f, 0f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        current = 0;
        targetsReady = true;
        return true;
    }

    private void drawQuad(int position, int uv) {
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quadVbo);
        GLES20.glEnableVertexAttribArray(position);
        GLES20.glEnableVertexAttribArray(uv);
        GLES20.glVertexAttribPointer(position, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(uv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(position);
        GLES20.glDisableVertexAttribArray(uv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private int quadVbo;

    private static void bindTexture(int unit, int texture) {
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
    }
}
