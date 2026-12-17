package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;

/**
 * GL port of Tuggummi's "Square Minded" AVS preset: a SuperScope spiral
 * drawn as max-blended 2px lines, sharpened by the preset's 7x7
 * convolution, riding on a halve/max/double trail buffer.
 *
 * <p>All pixel work (line raster, convolution, trail) happens on the GPU at
 * the AVS source resolution 320x200; the EEL point loop (911 points) runs on
 * the CPU exactly like the reference.</p>
 */
final class SquareMindedViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final float FRAME_SECONDS = 1f / 60f;
    private static final int MAX_POINTS = 1024;
    private static final int MAX_VERTS = MAX_POINTS * 6;
    private static final int FLOATS_PER_VERT = 5; // x, y, r, g, b
    private static final int LINE_WIDTH = 2;
    private static final int WAVE_POINTS = 576;
    // android.opengl.GLES20 does not expose GL_MAX (0x8008).
    private static final int GL_MAX_BLEND = 0x8008;

    // 7x7 kernel of the preset's Convolution Filter APE (bias 0, scale 16).
    private static final float[] KERNEL = {
            0, 0, 0, 0, 1, 0, 0,
            0, 1, 1, 0, 0, 1, 0,
            1, 0, 0, 1, 0, 1, 0,
            0, 0, 1, 1, 1, 0, 0,
            0, 1, 0, 1, 0, 0, 0,
            0, 1, 0, 0, 1, 1, 0,
            0, 0, 1, 0, 0, 0, 0};
    private static final float KERNEL_SCALE = 16f;

    // AVS y grows downwards; the framebuffer stores row 0 at v=1 so the
    // shared present shader shows the image upright.
    static final String LINE_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec3 aColor;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " vColor=aColor;\n"
            + "}\n";

    static final String LINE_FRAGMENT = "precision mediump float;\n"
            + "varying vec3 vColor;\n"
            + "void main(){ gl_FragColor=vec4(vColor,1.0); }\n";

    static final String CONV_FRAGMENT = buildConvFragment();

    private static String buildConvFragment() {
        StringBuilder s = new StringBuilder();
        s.append("precision highp float;\n")
                .append("varying vec2 vUv;\n")
                .append("uniform sampler2D uTex;\n")
                .append("uniform vec2 uTexel;\n")
                .append("uniform float uScale;\n")
                .append("void main(){\n")
                .append(" vec3 sum=vec3(0.0);\n");
        for (int ky = 0; ky < 7; ky++) {
            for (int kx = 0; kx < 7; kx++) {
                int k = (int) KERNEL[ky * 7 + kx];
                if (k == 0) {
                    continue;
                }
                s.append(" sum+=").append(k)
                        .append(".0*texture2D(uTex,vUv+vec2(")
                        .append(kx - 3).append(".0*uTexel.x,")
                        .append(-(ky - 3)).append(".0*uTexel.y)).rgb;\n");
            }
        }
        s.append(" gl_FragColor=vec4(clamp(sum/uScale,0.0,1.0),1.0);\n")
                .append("}\n");
        return s.toString();
    }

    // FastBright halve (8-bit truncation), Stack average, FastBright double:
    // next = min(255, 2 * avg(prev/2, list)) = prev/2 + list (saturating).
    static final String TRAIL_FRAGMENT = "precision mediump float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uPrev,uList;\n"
            + "void main(){\n"
            + " vec3 prev=floor(texture2D(uPrev,vUv).rgb*127.5+0.001)/255.0;\n"
            + " vec3 list=texture2D(uList,vUv).rgb;\n"
            + " gl_FragColor=vec4(min(vec3(1.0),prev+list),1.0);\n"
            + "}\n";

    private final int[] textures = new int[4];
    private final int[] framebuffers = new int[4];
    private final int[] lineVbo = new int[1];
    private final FloatBuffer lineVerts = ByteBuffer
            .allocateDirect(MAX_VERTS * FLOATS_PER_VERT * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] wave576 = new float[WAVE_POINTS];
    private final Random random = new Random();

    private int lineProgram, convProgram, trailProgram;
    private int linePosition, lineColor, lineResolution;
    private int convPosition, convUv, convSource, convTexel, convScale;
    private int trailPosition, trailUv, trailPrev, trailList;
    private int trailHead;
    private boolean targetsReady;
    private int vertexCount;
    private float viewAspectComp = 1f;

    // EEL state of the preset, updated once per 1/60 s frame.
    private float t, hw, asp, rt, p, dim, ct, xt, yt, sxt, syt;
    private float xt2, yt2, sxt2, syt2, srt, sbt, sgt, gps;
    private float rts, cts, xts, yts, xts2, yts2;
    private float pi, pi4, pi20;
    private int points;

    private float accumulator;
    private boolean pendingBeat;
    private long lastFrameNs, lastBeatMs;

    void init(int line, int conv, int trail) {
        lineProgram = line;
        convProgram = conv;
        trailProgram = trail;
        trailHead = 0;
        lastFrameNs = 0;
        pi = (float) Math.PI;
        pi4 = pi * 4f;
        pi20 = pi * 20f;
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        convPosition = GLES20.glGetAttribLocation(conv, "aPos");
        convUv = GLES20.glGetAttribLocation(conv, "aUv");
        convSource = GLES20.glGetUniformLocation(conv, "uTex");
        convTexel = GLES20.glGetUniformLocation(conv, "uTexel");
        convScale = GLES20.glGetUniformLocation(conv, "uScale");
        trailPosition = GLES20.glGetAttribLocation(trail, "aPos");
        trailUv = GLES20.glGetAttribLocation(trail, "aUv");
        trailPrev = GLES20.glGetUniformLocation(trail, "uPrev");
        trailList = GLES20.glGetUniformLocation(trail, "uList");
    }

    boolean isReady() {
        return lineProgram != 0 && convProgram != 0 && trailProgram != 0;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, long beatMs) {
        long now = System.nanoTime();
        float dt = (now - lastFrameNs) * 1e-9f;
        lastFrameNs = now;
        pendingBeat |= beatMs != lastBeatMs && now / 1_000_000L - beatMs < 120;
        lastBeatMs = beatMs;
        if (dt > 0.25f) {
            accumulator = FRAME_SECONDS;
        } else {
            accumulator += dt;
        }
        int texture = textures[3];
        // The 320x200 internal frame is stretched to the actual view size on
        // present; compensate X so the final fullscreen/overlay shapes are
        // true squares in screen pixels.
        viewAspectComp = (Math.max(1, h) * (float) SRC_W)
                / (Math.max(1, w) * (float) SRC_H);
        for (int step = 0; accumulator >= FRAME_SECONDS && step < 4; step++) {
            accumulator -= FRAME_SECONDS;
            texture = drawFrame(quad, wave, pendingBeat);
            pendingBeat = false;
        }
        accumulator = Math.min(accumulator, FRAME_SECONDS);
        return targetsReady ? texture : 0;
    }

    private int drawFrame(int quad, float[] wave, boolean beat) {
        if (!ensureTargets()) {
            return 0;
        }
        sampleWave(wave);
        advance(beat);
        buildGeometry();

        // SuperScope lines with the preset's max line blend.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        if (vertexCount > 0) {
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GL_MAX_BLEND);
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
            GLES20.glUseProgram(lineProgram);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
            lineVerts.position(0);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER,
                    vertexCount * FLOATS_PER_VERT * 4, lineVerts, GLES20.GL_STREAM_DRAW);
            GLES20.glEnableVertexAttribArray(linePosition);
            GLES20.glEnableVertexAttribArray(lineColor);
            GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false,
                    FLOATS_PER_VERT * 4, 0);
            GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false,
                    FLOATS_PER_VERT * 4, 8);
            GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vertexCount);
            GLES20.glDisableVertexAttribArray(linePosition);
            GLES20.glDisableVertexAttribArray(lineColor);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glDisable(GLES20.GL_BLEND);
        }

        // Convolution Filter APE.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[1]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(convProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[0]);
        GLES20.glUniform1i(convSource, 0);
        GLES20.glUniform2f(convTexel, 1f / SRC_W, 1f / SRC_H);
        GLES20.glUniform1f(convScale, KERNEL_SCALE);
        drawQuad(quad, convPosition, convUv);

        // Trail: framebuffer = max(framebuffer/2, list), then x2.
        int next = 1 - trailHead;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[2 + next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(trailProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[2 + trailHead]);
        bindTexture(GLES20.GL_TEXTURE1, textures[1]);
        GLES20.glUniform1i(trailPrev, 0);
        GLES20.glUniform1i(trailList, 1);
        drawQuad(quad, trailPosition, trailUv);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        trailHead = next;
        return textures[2 + trailHead];
    }

    private void sampleWave(float[] wave) {
        int length = wave != null ? wave.length : 0;
        for (int i = 0; i < WAVE_POINTS; i++) {
            int idx = length > 0 ? (int) ((long) i * length / WAVE_POINTS) : 0;
            wave576[i] = length > 0 ? wave[Math.min(idx, length - 1)] : 0f;
        }
    }

    /** r_sscope frame + beat code, with the oscillation windows as band averages. */
    private void advance(boolean beat) {
        t += 0.15f + gps;
        hw = (SRC_H + SRC_W) * 1.75f;
        asp = (SRC_H / (float) SRC_W) * 0.75f;
        rt += rts;
        p *= 0.9f;
        dim = 1f - p;
        ct += cts;
        xt += xts;
        yt += yts;
        sxt = sin(xt) * 0.5f;
        syt = sin(yt) * 0.5f;
        xt2 += xts2;
        yt2 += yts2;
        sxt2 = sin(xt2) * 0.2f;
        syt2 = sin(yt2) * 0.2f;
        srt = sin(2.07f + ct) * 0.5f + 0.65f;
        sbt = sin(4.18f + ct) * 0.5f + 0.65f;
        sgt = sin(ct) * 0.5f + 0.65f;
        if (beat) {
            gps = bandAvg(0f, 0.05f) * 0.15f;
            p = 2f;
            float rc = random.nextFloat() * 11f * 0.1f;
            rts = bandAvg(rc, 0.08f) * 0.12f;
            cts = (random.nextFloat() * 101f - 50f) * 0.002f;
            xts = bandAvg(0.03f, 0.06f) * 0.1f;
            yts = bandAvg(0.09f, 0.06f) * 0.1f;
            xts2 = bandAvg(0.12f, 0.06f) * 0.1f;
            yts2 = bandAvg(0.18f, 0.09f) * 0.1f;
        }
        points = (int) (hw + 1f);
        if (points > MAX_POINTS) {
            points = MAX_POINTS;
        }
    }

    private float bandAvg(float band, float width) {
        return EelRuntime.visBandAvg(wave576, band, width);
    }

    /** r_sscope point loop: 2px line segments between consecutive points. */
    private void buildGeometry() {
        lineVerts.clear();
        vertexCount = 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < points; a++) {
            float i = points > 1 ? a / (float) (points - 1) : 0f;
            float r = i * pi * hw * 0.5f + rt;
            float d = i * 2.25f;
            float x1 = sin(r) * d * asp + sin(i * pi4 + xt) * sxt2 - sxt2 * 0.5f;
            float y1 = cos(r) * d * 0.75f + sin(i * pi4 + yt) * syt2 - syt2 * 0.5f;
            float x = x1 * 2.25f;
            float y = y1 * 2.25f;
            // The preset's 90-degree step folds the trajectory into
            // diamond-shaped rings on the 320x200 surface. Rotate the
            // geometry by 45 degrees in pixel/aspect space so the rings
            // read as axis-aligned squares (Square Minded).
            float qx = x;
            float qy = y * (SRC_H / (float) SRC_W);
            x = (qx - qy) * 0.70710678f;
            y = ((qx + qy) * 0.70710678f) * (SRC_W / (float) SRC_H);
            // Counter the stretch of the 320x200 surface on present.
            x *= viewAspectComp;
            float c1 = -i * 0.5f + 0.6f;
            float den = i * sin(c1 * i * pi20 - t) * 5f;
            float c = den != 0f ? i / den * (i + 0.4f) : 0f;
            int red = makeint(c * srt);
            int green = makeint(c * sgt);
            int blue = makeint(c * sbt);
            int px = (int) ((x + 1f) * SRC_W * 0.5f);
            int py = (int) ((y + 1f) * SRC_H * 0.5f);
            if (candraw) {
                emitSegment(lx, ly, px, py,
                        red / 255f, green / 255f, blue / 255f);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        lineVerts.flip();
    }

    private void emitSegment(float x0, float y0, float x1, float y1,
                             float r, float g, float b) {
        if (vertexCount + 6 > MAX_VERTS) {
            return;
        }
        float dx = x1 - x0;
        float dy = y1 - y0;
        float len = (float) Math.sqrt(dx * dx + dy * dy);
        if (len < 1e-4f) {
            // line() with identical endpoints still stamps a width-sized dot.
            float s = LINE_WIDTH * 0.5f;
            put(x0 - s, y0 - s, r, g, b);
            put(x0 + s, y0 - s, r, g, b);
            put(x0 - s, y0 + s, r, g, b);
            put(x0 + s, y0 - s, r, g, b);
            put(x0 + s, y0 + s, r, g, b);
            put(x0 - s, y0 + s, r, g, b);
            vertexCount += 6;
            return;
        }
        float nx = -dy / len * (LINE_WIDTH * 0.5f);
        float ny = dx / len * (LINE_WIDTH * 0.5f);
        put(x0 + nx, y0 + ny, r, g, b);
        put(x0 - nx, y0 - ny, r, g, b);
        put(x1 + nx, y1 + ny, r, g, b);
        put(x0 - nx, y0 - ny, r, g, b);
        put(x1 - nx, y1 - ny, r, g, b);
        put(x1 + nx, y1 + ny, r, g, b);
        vertexCount += 6;
    }

    private void put(float x, float y, float r, float g, float b) {
        lineVerts.put(x).put(y).put(r).put(g).put(b);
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
        if (targetsReady) {
            return true;
        }
        GLES20.glGenTextures(textures.length, textures, 0);
        GLES20.glGenFramebuffers(framebuffers.length, framebuffers, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        for (int i = 0; i < textures.length; i++) {
            SpectrumRenderer.setupFeedbackTarget(framebuffers[i], textures[i], SRC_W, SRC_H);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[i]);
            if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER)
                    != GLES20.GL_FRAMEBUFFER_COMPLETE) {
                return false;
            }
            GLES20.glClearColor(0f, 0f, 0f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        trailHead = 0;
        targetsReady = true;
        return true;
    }

    private static void drawQuad(int quad, int position, int uv) {
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quad);
        GLES20.glEnableVertexAttribArray(position);
        GLES20.glEnableVertexAttribArray(uv);
        GLES20.glVertexAttribPointer(position, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(uv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(position);
        GLES20.glDisableVertexAttribArray(uv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private static void bindTexture(int unit, int texture) {
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
    }

    private static float sin(float x) {
        return (float) Math.sin(x);
    }

    private static float cos(float x) {
        return (float) Math.cos(x);
    }
}
