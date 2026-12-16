package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of the four "yay" AVS presets (bundle indices 94-97). They all use
 * the same effect set: Trans / Movement (polar EEL warp), SuperScope,
 * Dynamic Shift (whole-frame translation) and Brightness.
 *
 * <p>The EEL programs are the engine's own transpiled ones, so the preset
 * math is not rewritten. The per-pixel work runs on the GPU: the Trans warp
 * as a polar mesh, the Shift as an offset quad, Brightness as a shader.</p>
 */
final class YayViz {
    private static final int SRC_W = AvsEngine.WIDTH;
    private static final int SRC_H = AvsEngine.HEIGHT;
    private static final int WAVE_POINTS = AvsEngine.SPEC_POINTS;

    private static final int ANGLE_STEPS = 48;
    private static final int RADIUS_STEPS = 24;
    private static final int MAX_MESH_VERTS = ANGLE_STEPS * RADIUS_STEPS * 6;
    private static final int MAX_SS_POINTS = 1024;
    private static final int MAX_LINE_VERTS = MAX_SS_POINTS * 2;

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

    static final String WARP_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " vUv=aUv;\n"
            + "}\n";

    static final String WARP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex,uSaved;\n"
            + "uniform float uAvg;\n"
            + "void main(){\n"
            + " vec3 s=floor(texture2D(uTex,fract(vUv)).rgb*255.0+0.5);\n"
            + " vec3 o=floor(texture2D(uSaved,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4(mix(s,floor((s+o)*0.5),uAvg)/255.0,1.0);\n"
            + "}\n";

    // Dynamic Shift: dst(x,y) = src(x-xa, y-ya), black outside.
    static final String SHIFT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uOffset;\n"
            + "void main(){\n"
            + " vec2 uv=vUv+uOffset;\n"
            + " if (uv.x<0.0||uv.x>1.0||uv.y<0.0||uv.y>1.0) gl_FragColor=vec4(0.0,0.0,0.0,1.0);\n"
            + " else gl_FragColor=texture2D(uTex,uv);\n"
            + "}\n";

    // r_bright: per-channel gain then blend/avg.
    static final String BRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uFactor;\n"
            + "uniform float uAvg;\n"
            + "void main(){\n"
            + " vec3 c=texture2D(uTex,vUv).rgb;\n"
            + " vec3 o=min(vec3(1.0),c*uFactor);\n"
            + " gl_FragColor=vec4(mix(o,(c+o)*0.5,uAvg),1.0);\n"
            + "}\n";

    private final String presetPath;
    private final String transPath;
    private final String ssPath;
    private final String shiftPath;
    private final boolean wrapped;
    private final boolean shiftFirst;
    private final boolean ssPoints;
    private final boolean brightInChain;
    private final int[] brightInts;

    private final int[] textures = new int[4];
    private final int[] framebuffers = new int[4];
    private final int[] lineVbo = new int[1];
    private final int[] meshVbo = new int[1];
    private final FloatArray lineVerts = new FloatArray(MAX_LINE_VERTS * 5);
    private final FloatArray meshVerts = new FloatArray(MAX_MESH_VERTS * 4);
    private final FloatBuffer uploadLine = ByteBuffer
            .allocateDirect(MAX_LINE_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final FloatBuffer uploadMesh = ByteBuffer
            .allocateDirect(MAX_MESH_VERTS * 4 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] wave576 = new float[WAVE_POINTS];

    private final Eel.Context transCtx = new Eel.Context();
    private final Eel.Context ssCtx = new Eel.Context();
    private final Eel.Context shiftCtx = new Eel.Context();
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private Eel.Program transCode, ssPoint, ssFrame, ssBeat, ssInit;
    private Eel.Program shiftInit, shiftFrame, shiftBeat;
    private boolean ssInited, shiftInited;

    private int lineProgram, warpProgram, shiftProgram, brightProgram;
    private int linePosition, lineColor, lineResolution;
    private int warpPosition, warpUv, warpResolution, warpSource, warpSaved, warpAvg;
    private int shiftPosition, shiftUv, shiftSource, shiftOffset;
    private int brightPosition, brightUv, brightSource, brightFactor, brightAvg;
    private int avgPosition, avgUv, avgSource, avgSaved;

    private int lineVertCount, meshVertCount;
    private int current;
    private int persistent;
    private boolean targetsReady;
    private long frameIndex;

    private static final class FloatArray {
        final float[] data;
        int size;

        FloatArray(int capacity) {
            data = new float[capacity];
        }

        void clear() {
            size = 0;
        }

        void add(float v) {
            if (size < data.length) {
                data[size++] = v;
            }
        }
    }

    private YayViz(String presetPath, String transPath, String ssPath,
                   String shiftPath, boolean wrapped, boolean shiftFirst,
                   boolean ssPoints, boolean brightInChain, int[] brightInts) {
        this.presetPath = presetPath;
        this.transPath = transPath;
        this.ssPath = ssPath;
        this.shiftPath = shiftPath;
        this.wrapped = wrapped;
        this.shiftFirst = shiftFirst;
        this.ssPoints = ssPoints;
        this.brightInChain = brightInChain;
        this.brightInts = brightInts;
    }

    static YayViz preset94() { // yay mk ii dots
        return new YayViz("Winamp 5 Picks/yay mk ii dots.avs", "F0.0", "F0.1", "F0.2",
                true, false, true, false,
                new int[]{1, 0, 0, 1967, 1967, 1967, 0, 0, 0, 169});
    }

    static YayViz preset95() { // yay mk ii
        return new YayViz("Winamp 5 Picks/yay mk ii.avs", "F0.0", "F0.2", "F0.1",
                true, true, false, false,
                new int[]{1, 0, 0, 1967, 1967, 1967, 0, 0, 0, 169});
    }

    static YayViz preset96() { // yay mk iii
        return new YayViz("Winamp 5 Picks/yay mk iii.avs", "F0.0", "F0.1", "F0.2",
                true, false, false, false,
                new int[]{1, 0, 0, 1967, 1967, 1967, 0, 0, 0, 169});
    }

    static YayViz preset97() { // yay
        return new YayViz("Winamp 5 Picks/yay.avs", "F0", "F2", "F1",
                false, true, false, true,
                new int[]{1, 0, 1, 97, 97, 97, 0, 0, 0, 169});
    }

    void init(int line, int warp, int shift, int bright) {
        lineProgram = line;
        warpProgram = warp;
        shiftProgram = shift;
        brightProgram = bright;
        transCode = GeneratedEel.program(presetPath + "|" + transPath + "|0");
        ssPoint = GeneratedEel.program(presetPath + "|" + ssPath + "|0");
        ssFrame = GeneratedEel.program(presetPath + "|" + ssPath + "|1");
        ssBeat = GeneratedEel.program(presetPath + "|" + ssPath + "|2");
        ssInit = GeneratedEel.program(presetPath + "|" + ssPath + "|3");
        shiftInit = GeneratedEel.program(presetPath + "|" + shiftPath + "|0");
        shiftFrame = GeneratedEel.program(presetPath + "|" + shiftPath + "|1");
        shiftBeat = GeneratedEel.program(presetPath + "|" + shiftPath + "|2");
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        warpPosition = GLES20.glGetAttribLocation(warp, "aPos");
        warpUv = GLES20.glGetAttribLocation(warp, "aUv");
        warpResolution = GLES20.glGetUniformLocation(warp, "uResolution");
        warpSource = GLES20.glGetUniformLocation(warp, "uTex");
        warpSaved = GLES20.glGetUniformLocation(warp, "uSaved");
        warpAvg = GLES20.glGetUniformLocation(warp, "uAvg");
        shiftPosition = GLES20.glGetAttribLocation(shift, "aPos");
        shiftUv = GLES20.glGetAttribLocation(shift, "aUv");
        shiftSource = GLES20.glGetUniformLocation(shift, "uTex");
        shiftOffset = GLES20.glGetUniformLocation(shift, "uOffset");
        brightPosition = GLES20.glGetAttribLocation(bright, "aPos");
        brightUv = GLES20.glGetAttribLocation(bright, "aUv");
        brightSource = GLES20.glGetUniformLocation(bright, "uTex");
        brightFactor = GLES20.glGetUniformLocation(bright, "uFactor");
        brightAvg = GLES20.glGetUniformLocation(bright, "uAvg");
        if (line == 0 || warp == 0 || shift == 0 || bright == 0) {
            System.out.println("YayViz program link failure: line=" + line + " warp=" + warp
                    + " shift=" + shift + " bright=" + bright);
        }
    }

    boolean isReady() {
        return lineProgram != 0 && warpProgram != 0 && shiftProgram != 0
                && brightProgram != 0 && transCode != null
                && ssPoint != null && ssFrame != null && ssBeat != null
                && ssInit != null && shiftInit != null && shiftFrame != null
                && shiftBeat != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        frameIndex++;
        if (Boolean.getBoolean("yay.debug") && frameIndex % 60 == 0) {
            float rms = 0;
            for (float s : wave) {
                rms += s * s;
            }
            System.out.printf("yay f=%d rms=%.4f stereo=%b beat=%b rvs=%.2f%n",
                    frameIndex, Math.sqrt(rms / wave.length), stereo != null, beat,
                    ssCtx.get("rvs"));
        }
        sampleWave(wave);
        current = persistent;
        runTrans(quad);
        if (shiftFirst) {
            runShift(quad, beat);
            runSuperScope(beat);
        } else {
            runSuperScope(beat);
            runShift(quad, beat);
        }
        persistent = current;
        if (brightInChain) {
            runBrightness(quad, (current + 1) & 3);
            persistent = current;
        } else {
            runBrightness(quad, (current + 1) & 3);
        }
        return textures[current];
    }

    // ---- EEL driving ----

    private void runTrans(int quad) {
        Eel.Context ctx = transCtx;
        ctx.set("sw", SRC_W);
        ctx.set("sh", SRC_H);
        float maxD = (float) Math.sqrt((double) SRC_W * SRC_W + (double) SRC_H * SRC_H) * 0.5f;
        meshVerts.clear();
        int verts = 0;
        float[] grid = new float[(RADIUS_STEPS + 1) * (ANGLE_STEPS + 1) * 2];
        for (int j = 0; j <= RADIUS_STEPS; j++) {
            float rr = maxD * j / RADIUS_STEPS;
            for (int i = 0; i <= ANGLE_STEPS; i++) {
                float theta = (float) (2.0 * Math.PI * i / ANGLE_STEPS);
                float xd = (float) Math.cos(theta) * rr;
                float yd = (float) Math.sin(theta) * rr;
                ctx.set("x", xd / (SRC_W / 2f));
                ctx.set("y", yd / (SRC_H / 2f));
                ctx.set("d", rr / maxD);
                ctx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                transCode.exec(ctx);
                float d = ctx.get("d") * maxD;
                float r = ctx.get("r") - (float) Math.PI * 0.5f;
                float sy = SRC_H / 2f + (float) Math.sin(r) * d;
                float sx = SRC_W / 2f + (float) Math.cos(r) * d;
                int o = (j * (ANGLE_STEPS + 1) + i) * 2;
                grid[o] = sx / SRC_W;
                grid[o + 1] = 1f - sy / SRC_H;
            }
        }
        for (int j = 0; j < RADIUS_STEPS; j++) {
            for (int i = 0; i < ANGLE_STEPS; i++) {
                int g00 = (j * (ANGLE_STEPS + 1) + i) * 2;
                int g10 = g00 + 2;
                int g01 = g00 + (ANGLE_STEPS + 1) * 2;
                int g11 = g01 + 2;
                float th0 = (float) (2.0 * Math.PI * i / ANGLE_STEPS);
                float th1 = (float) (2.0 * Math.PI * (i + 1) / ANGLE_STEPS);
                float r0 = maxD * j / RADIUS_STEPS;
                float r1 = maxD * (j + 1) / RADIUS_STEPS;
                float x0 = SRC_W / 2f + (float) Math.cos(th0) * r0;
                float y0 = SRC_H / 2f + (float) Math.sin(th0) * r0;
                float x1 = SRC_W / 2f + (float) Math.cos(th1) * r0;
                float y1 = SRC_H / 2f + (float) Math.sin(th1) * r0;
                float x2 = SRC_W / 2f + (float) Math.cos(th0) * r1;
                float y2 = SRC_H / 2f + (float) Math.sin(th0) * r1;
                float x3 = SRC_W / 2f + (float) Math.cos(th1) * r1;
                float y3 = SRC_H / 2f + (float) Math.sin(th1) * r1;
                putMesh(x0, y0, grid, g00);
                putMesh(x1, y1, grid, g10);
                putMesh(x2, y2, grid, g01);
                putMesh(x1, y1, grid, g10);
                putMesh(x3, y3, grid, g11);
                putMesh(x2, y2, grid, g01);
                verts += 6;
            }
        }
        meshVertCount = verts;
        // r_trans blend=1 folds into the warp: fbout = avg(warped, original).
        int orig = current;
        int warped = (current + 1) & 3;
        drawMesh(quad, framebuffers[warped], textures[orig], textures[orig], 1f,
                meshVerts, meshVertCount);
        current = warped;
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
        int n = Math.min((int) ctx.get("n"), MAX_SS_POINTS);
        lineVerts.clear();
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ssPoint.exec(ctx);
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            int rc = makeint(ctx.get("red"));
            int gc = makeint(ctx.get("green"));
            int bc = makeint(ctx.get("blue"));
            if (ssPoints) {
                addLineVert(px, py, rc, gc, bc);
            } else if (candraw) {
                addLineVert(lx, ly, rc, gc, bc);
                addLineVert(px, py, rc, gc, bc);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        lineVertCount = lineVerts.size / 5;
        // Replace blend: plain overwrite of the current buffer.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[current]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        uploadLine.clear();
        uploadLine.put(lineVerts.data, 0, lineVerts.size).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineVerts.size * 4, uploadLine,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(ssPoints ? GLES20.GL_POINTS : GLES20.GL_LINES,
                0, lineVertCount);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private void addLineVert(int x, int y, int r, int g, int b) {
        lineVerts.add(x);
        lineVerts.add(y);
        lineVerts.add(r / 255f);
        lineVerts.add(g / 255f);
        lineVerts.add(b / 255f);
    }

    private void runShift(int quad, boolean beat) {
        Eel.Context ctx = shiftCtx;
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        if (!shiftInited) {
            ctx.set("x", 0f);
            ctx.set("y", 0f);
            ctx.set("alpha", 0.5f);
            shiftInit.exec(ctx);
            shiftInited = true;
        }
        shiftFrame.exec(ctx);
        if (beat) {
            shiftBeat.exec(ctx);
        }
        int xa = (int) ctx.get("x");
        int ya = (int) ctx.get("y");
        int next = (current + 1) & 3;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[next]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(shiftProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[current]);
        GLES20.glUniform1i(shiftSource, 0);
        GLES20.glUniform2f(shiftOffset, -xa / (float) SRC_W, ya / (float) SRC_H);
        drawQuad(quad, shiftPosition, shiftUv);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        current = next;
    }

    private void runBrightness(int quad, int target) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[target]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(brightProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[current]);
        GLES20.glUniform1i(brightSource, 0);
        GLES20.glUniform3f(brightFactor,
                (4096f + brightInts[3]) / 4096f,
                (4096f + brightInts[4]) / 4096f,
                (4096f + brightInts[5]) / 4096f);
        GLES20.glUniform1f(brightAvg, brightInts[2] != 0 ? 1f : 0f);
        drawQuad(quad, brightPosition, brightUv);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        current = target;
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

    private void putMesh(float x, float y, float[] grid, int o) {
        float u = grid[o];
        float v = grid[o + 1];
        if (Float.isNaN(u) || Float.isNaN(v)) {
            meshVerts.add(x);
            meshVerts.add(y);
            meshVerts.add(0f);
            meshVerts.add(1f);
            return;
        }
        meshVerts.add(x);
        meshVerts.add(y);
        meshVerts.add(u);
        meshVerts.add(v);
    }

    private void drawMesh(int quad, int targetFbo, int sourceTex, int savedTex,
                          float avg, FloatArray mesh, int verts) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, targetFbo);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glUseProgram(warpProgram);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(warpSource, 0);
        bindTexture(GLES20.GL_TEXTURE1, savedTex);
        GLES20.glUniform1i(warpSaved, 1);
        GLES20.glUniform1f(warpAvg, avg);
        GLES20.glUniform2f(warpResolution, SRC_W, SRC_H);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, meshVbo[0]);
        uploadMesh.clear();
        uploadMesh.put(mesh.data, 0, verts * 4).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, verts * 4 * 4, uploadMesh,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(warpPosition);
        GLES20.glEnableVertexAttribArray(warpUv);
        GLES20.glVertexAttribPointer(warpPosition, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(warpUv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, verts);
        GLES20.glDisableVertexAttribArray(warpPosition);
        GLES20.glDisableVertexAttribArray(warpUv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private boolean ensureTargets() {
        GLES20.glGenTextures(textures.length, textures, 0);
        GLES20.glGenFramebuffers(framebuffers.length, framebuffers, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        GLES20.glGenBuffers(1, meshVbo, 0);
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
}
