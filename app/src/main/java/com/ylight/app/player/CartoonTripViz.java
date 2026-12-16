package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of UnConeD's "Cartoon Trip" AVS preset.
 *
 * <p>The CPU side reuses the exact EEL programs the AVS engine runs (via
 * {@link com.ylight.app.player.gen.GeneratedEel}) for the SuperScope and the
 * two Dynamic Movements. The GPU side does every per-pixel pass: the 21x21 and
 * 2x2 warps (as textured meshes), the double/color-reduction, the 4-neighbour
 * blur, the subtract/white-mask, the add and the invert.</p>
 */
final class CartoonTripViz {
    private static final int SRC_W = AvsEngine.WIDTH;
    private static final int SRC_H = AvsEngine.HEIGHT;
    private static final int WAVE_POINTS = AvsEngine.SPEC_POINTS;
    private static final String PRESET = "Winamp 5 Picks/UnConeD - Cartoon Trip.avs";

    private static final int LIST_GRID = 21; // m_xres/m_yres = 20 -> 21 points
    private static final int ROOT_GRID = 2;  // m_xres/m_yres = 1 -> 2 points

    private static final int MAX_SS_POINTS = 512;
    private static final int MAX_LINE_VERTS = MAX_SS_POINTS * 2;
    private static final int MAX_MESH_VERTS = (LIST_GRID - 1) * (LIST_GRID - 1) * 6;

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

    // Mesh warp: aPos is the output pixel, aUv the source position (0..1).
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
            + "uniform sampler2D uTex;\n"
            + "void main(){ gl_FragColor=texture2D(uTex,fract(vUv)); }\n";

    // FastBright double + Color Reduction (levels=2 -> 0xC0 mask).
    static final String DOUBLE_MASK_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=min(vec3(1.0),texture2D(uTex,vUv).rgb*2.0);\n"
            + " gl_FragColor=vec4(floor(c*255.0/64.0)*64.0/255.0,1.0);\n"
            + "}\n";

    // r_blur.cpp enabled=3: 4-neighbour average with per-byte truncation.
    static final String BLUR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uTexel;\n"
            + "float q(float v){ return floor(v*255.0/4.0); }\n"
            + "void main(){\n"
            + " vec2 d=uTexel;\n"
            + " vec3 s=vec3(0.0);\n"
            + " s+=floor(texture2D(uTex,vUv+vec2(d.x,0.0)).rgb*63.75)/255.0;\n"
            + " s+=floor(texture2D(uTex,vUv-vec2(d.x,0.0)).rgb*63.75)/255.0;\n"
            + " s+=floor(texture2D(uTex,vUv+vec2(0.0,d.y)).rgb*63.75)/255.0;\n"
            + " s+=floor(texture2D(uTex,vUv-vec2(0.0,d.y)).rgb*63.75)/255.0;\n"
            + " gl_FragColor=vec4(s,1.0);\n"
            + "}\n";

    // Stack sub (framebuffer - saved) then Multiplier XI (any channel -> white).
    static final String SUB_XI_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex,uSaved;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uSaved,vUv).rgb*255.0+0.5);\n"
            + " vec3 s=max(a-b,0.0);\n"
            + " float m=max(s.r,max(s.g,s.b));\n"
            + " gl_FragColor=vec4(m>0.5?vec3(1.0):vec3(0.0),1.0);\n"
            + "}\n";

    // Stack add (saturating) then Invert.
    static final String ADD_INVERT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex,uSaved;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uSaved,vUv).rgb*255.0+0.5);\n"
            + " vec3 add=min(vec3(255.0),a+b);\n"
            + " gl_FragColor=vec4((255.0-add)/255.0,1.0);\n"
            + "}\n";

    // Two feedback buffers for the effect list, then the tail chain.
    private final int[] textures = new int[7];
    private final int[] framebuffers = new int[7];
    private final int[] lineVbo = new int[1];
    private final int[] meshVbo = new int[1];
    private final FloatBuffer lineVerts = ByteBuffer
            .allocateDirect(MAX_LINE_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final FloatBuffer listMesh = ByteBuffer
            .allocateDirect(MAX_MESH_VERTS * 4 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final FloatBuffer rootMesh = ByteBuffer
            .allocateDirect(6 * 4 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] listGrid = new float[LIST_GRID * LIST_GRID * 2];
    private final float[] rootGrid = new float[ROOT_GRID * ROOT_GRID * 2];
    private final float[] wave576 = new float[WAVE_POINTS];

    private final Eel.Context ssCtx = new Eel.Context();
    private final Eel.Context listDmCtx = new Eel.Context();
    private final Eel.Context rootDmCtx = new Eel.Context();
    private Eel.Program ssPoint, ssFrame, ssBeat, ssInit;
    private Eel.Program listDmPoint, listDmFrame, listDmBeat, listDmInit;
    private Eel.Program rootDmPoint, rootDmFrame, rootDmBeat, rootDmInit;
    private boolean ssInited, listDmInited, rootDmInited;

    private int lineProgram, warpProgram, doubleMaskProgram, blurProgram;
    private int subXiProgram, addInvertProgram;
    private int linePosition, lineColor, lineResolution;
    private int warpPosition, warpUv, warpResolution, warpSource;
    private int doubleMaskPosition, doubleMaskUv, doubleMaskSource;
    private int blurPosition, blurUv, blurSource, blurTexel;
    private int subXiPosition, subXiUv, subXiSource, subXiSaved;
    private int addInvertPosition, addInvertUv, addInvertSource, addInvertSaved;

    private int lineVertCount, listMeshVerts, rootMeshVerts;
    private int feedbackHead;
    private boolean targetsReady;

    private long lastBeatMs;
    private long frameIndex;

    void init(int line, int warp, int doubleMask, int blur, int subXi, int addInvert) {
        lineProgram = line;
        warpProgram = warp;
        doubleMaskProgram = doubleMask;
        blurProgram = blur;
        subXiProgram = subXi;
        addInvertProgram = addInvert;
        ssPoint = GeneratedEel.program(PRESET + "|F1.2|0");
        ssFrame = GeneratedEel.program(PRESET + "|F1.2|1");
        ssBeat = GeneratedEel.program(PRESET + "|F1.2|2");
        ssInit = GeneratedEel.program(PRESET + "|F1.2|3");
        listDmPoint = GeneratedEel.program(PRESET + "|F1.3|0");
        listDmFrame = GeneratedEel.program(PRESET + "|F1.3|1");
        listDmBeat = GeneratedEel.program(PRESET + "|F1.3|2");
        listDmInit = GeneratedEel.program(PRESET + "|F1.3|3");
        rootDmPoint = GeneratedEel.program(PRESET + "|F2|0");
        rootDmFrame = GeneratedEel.program(PRESET + "|F2|1");
        rootDmBeat = GeneratedEel.program(PRESET + "|F2|2");
        rootDmInit = GeneratedEel.program(PRESET + "|F2|3");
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
        doubleMaskPosition = GLES20.glGetAttribLocation(doubleMask, "aPos");
        doubleMaskUv = GLES20.glGetAttribLocation(doubleMask, "aUv");
        doubleMaskSource = GLES20.glGetUniformLocation(doubleMask, "uTex");
        blurPosition = GLES20.glGetAttribLocation(blur, "aPos");
        blurUv = GLES20.glGetAttribLocation(blur, "aUv");
        blurSource = GLES20.glGetUniformLocation(blur, "uTex");
        blurTexel = GLES20.glGetUniformLocation(blur, "uTexel");
        subXiPosition = GLES20.glGetAttribLocation(subXi, "aPos");
        subXiUv = GLES20.glGetAttribLocation(subXi, "aUv");
        subXiSource = GLES20.glGetUniformLocation(subXi, "uTex");
        subXiSaved = GLES20.glGetUniformLocation(subXi, "uSaved");
        addInvertPosition = GLES20.glGetAttribLocation(addInvert, "aPos");
        addInvertUv = GLES20.glGetAttribLocation(addInvert, "aUv");
        addInvertSource = GLES20.glGetUniformLocation(addInvert, "uTex");
        addInvertSaved = GLES20.glGetUniformLocation(addInvert, "uSaved");
    }

    boolean isReady() {
        return lineProgram != 0 && warpProgram != 0 && doubleMaskProgram != 0
                && blurProgram != 0 && subXiProgram != 0 && addInvertProgram != 0
                && ssPoint != null && ssFrame != null && ssBeat != null && ssInit != null
                && listDmPoint != null && listDmFrame != null && listDmBeat != null
                && listDmInit != null && rootDmPoint != null && rootDmFrame != null
                && rootDmBeat != null && rootDmInit != null;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, long beatMs) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        boolean beat = beatMs != lastBeatMs;
        lastBeatMs = beatMs;
        frameIndex++;
        sampleWave(wave);
        runSuperScope(beat);
        runDynamicMovement(listDmCtx, true, beat, LIST_GRID, listGrid, listMesh);
        runDynamicMovement(rootDmCtx, false, beat, ROOT_GRID, rootGrid, rootMesh);
        drawFrame(quad);
        return textures[6];
    }

    private void drawFrame(int quad) {
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);

        // 1. SuperScope lines into the persistent list buffer (replace blend).
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[feedbackHead]);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineVerts.position(0);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineVertCount * 5 * 4,
                lineVerts, GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_LINES, 0, lineVertCount);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

        // 2. List Dynamic Movement (21x21 mesh warp).
        int next = 1 - feedbackHead;
        drawMesh(quad, framebuffers[next], textures[feedbackHead], listMesh,
                listMeshVerts);
        feedbackHead = next;

        // 3. Root Dynamic Movement (2x2 mesh warp).
        drawMesh(quad, framebuffers[2], textures[feedbackHead], rootMesh,
                rootMeshVerts);

        // 4. FastBright double + Color Reduction.
        drawFull(quad, framebuffers[3], doubleMaskProgram, doubleMaskPosition,
                doubleMaskUv, doubleMaskSource, textures[2], -1, 0, false);
        // 5. Blur.
        drawFull(quad, framebuffers[4], blurProgram, blurPosition, blurUv,
                blurSource, textures[3], -1, 0, true);
        // 6. Sub + XI against the saved (pre-blur) frame.
        drawFull(quad, framebuffers[5], subXiProgram, subXiPosition, subXiUv,
                subXiSource, textures[4], subXiSaved, textures[3], false);
        // 7. Add + Invert.
        drawFull(quad, framebuffers[6], addInvertProgram, addInvertPosition,
                addInvertUv, addInvertSource, textures[5], addInvertSaved,
                textures[3], false);
    }

    private void drawMesh(int quad, int targetFbo, int sourceTex,
                          FloatBuffer mesh, int verts) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, targetFbo);
        GLES20.glUseProgram(warpProgram);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(warpSource, 0);
        GLES20.glUniform2f(warpResolution, SRC_W, SRC_H);
        mesh.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, meshVbo[0]);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, verts * 4 * 4, mesh,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(warpPosition);
        GLES20.glEnableVertexAttribArray(warpUv);
        GLES20.glVertexAttribPointer(warpPosition, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(warpUv, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, verts);
        GLES20.glDisableVertexAttribArray(warpPosition);
        GLES20.glDisableVertexAttribArray(warpUv);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        bindTexture(GLES20.GL_TEXTURE0, 0);
    }

    private void drawFull(int quad, int targetFbo, int program, int position,
                          int uv, int sourceLoc, int sourceTex, int savedLoc,
                          int savedTex, boolean blurPass) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, targetFbo);
        GLES20.glUseProgram(program);
        bindTexture(GLES20.GL_TEXTURE0, sourceTex);
        GLES20.glUniform1i(sourceLoc, 0);
        if (savedLoc >= 0) {
            bindTexture(GLES20.GL_TEXTURE1, savedTex);
            GLES20.glUniform1i(savedLoc, 1);
        }
        if (blurPass) {
            GLES20.glUniform2f(blurTexel, 1f / SRC_W, 1f / SRC_H);
        }
        drawQuad(quad, position, uv);
        if (savedLoc >= 0) {
            bindTexture(GLES20.GL_TEXTURE1, 0);
        }
        bindTexture(GLES20.GL_TEXTURE0, 0);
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
        if (n <= 0) {
            lineVertCount = 0;
            return;
        }
        lineVerts.clear();
        int count = 0;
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
            if (candraw) {
                int r = makeint(ctx.get("red"));
                int g = makeint(ctx.get("green"));
                int b = makeint(ctx.get("blue"));
                if (count + 2 <= MAX_LINE_VERTS) {
                    lineVerts.put(lx).put(ly).put(r / 255f).put(g / 255f).put(b / 255f);
                    lineVerts.put(px).put(py).put(r / 255f).put(g / 255f).put(b / 255f);
                    count += 2;
                }
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        lineVerts.flip();
        lineVertCount = count;
    }

    /** One Dynamic Movement: EEL over the grid, then mesh source coordinates. */
    private void runDynamicMovement(Eel.Context ctx, boolean listDm, boolean beat,
                                    int gridN, float[] out, FloatBuffer mesh) {
        Eel.Program init = listDm ? listDmInit : rootDmInit;
        Eel.Program frame = listDm ? listDmFrame : rootDmFrame;
        Eel.Program beatCode = listDm ? listDmBeat : rootDmBeat;
        Eel.Program point = listDm ? listDmPoint : rootDmPoint;
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        if (listDm ? !listDmInited : !rootDmInited) {
            init.exec(ctx);
            if (listDm) {
                listDmInited = true;
            } else {
                rootDmInited = true;
            }
        }
        frame.exec(ctx);
        if (beat) {
            beatCode.exec(ctx);
        }
        float maxD = (float) Math.sqrt((double) SRC_W * SRC_W + (double) SRC_H * SRC_H) * 0.5f;
        for (int j = 0; j < gridN; j++) {
            float yd = -SRC_H / 2f + j * (float) SRC_H / (gridN - 1);
            for (int i = 0; i < gridN; i++) {
                float xd = -SRC_W / 2f + i * (float) SRC_W / (gridN - 1);
                ctx.set("x", xd * 2f / SRC_W);
                ctx.set("y", yd * 2f / SRC_H);
                ctx.set("d", (float) Math.sqrt(xd * xd + yd * yd) / maxD);
                ctx.set("r", (float) Math.atan2(yd, xd) + (float) Math.PI * 0.5f);
                point.exec(ctx);
                float sx = (ctx.get("x") + 1f) * SRC_W * 0.5f;
                float sy = (ctx.get("y") + 1f) * SRC_H * 0.5f;
                int o = (j * gridN + i) * 2;
                out[o] = sx / SRC_W;
                out[o + 1] = 1f - sy / SRC_H;
            }
        }
        buildMesh(gridN, out, mesh);
    }

    /** Triangulates the grid into the given mesh buffer. */
    private void buildMesh(int gridN, float[] grid, FloatBuffer mesh) {
        float stepX = (float) SRC_W / (gridN - 1);
        float stepY = (float) SRC_H / (gridN - 1);
        mesh.clear();
        int verts = 0;
        for (int j = 0; j < gridN - 1; j++) {
            for (int i = 0; i < gridN - 1; i++) {
                int g00 = (j * gridN + i) * 2;
                int g10 = g00 + 2;
                int g01 = g00 + gridN * 2;
                int g11 = g01 + 2;
                float x0 = i * stepX;
                float y0 = j * stepY;
                float x1 = x0 + stepX;
                float y1 = y0 + stepY;
                putMesh(mesh, x0, y0, grid[g00], grid[g00 + 1]);
                putMesh(mesh, x1, y0, grid[g10], grid[g10 + 1]);
                putMesh(mesh, x0, y1, grid[g01], grid[g01 + 1]);
                putMesh(mesh, x1, y0, grid[g10], grid[g10 + 1]);
                putMesh(mesh, x1, y1, grid[g11], grid[g11 + 1]);
                putMesh(mesh, x0, y1, grid[g01], grid[g01 + 1]);
                verts += 6;
            }
        }
        mesh.flip();
        if (listDmMesh(mesh)) {
            listMeshVerts = verts;
        } else {
            rootMeshVerts = verts;
        }
    }

    private boolean listDmMesh(FloatBuffer mesh) {
        return mesh == listMesh;
    }

    private static void putMesh(FloatBuffer mesh, float x, float y, float u, float v) {
        mesh.put(x).put(y).put(u).put(v);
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
        feedbackHead = 0;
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
