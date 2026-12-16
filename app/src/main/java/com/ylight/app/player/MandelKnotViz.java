package com.ylight.app.player;

import android.opengl.GLES20;
import android.util.Log;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/**
 * Mandelbrot torus knot visualizer: a (2,3) torus knot wrapped in a
 * CPU-generated Mandelbrot escape-time texture. The shared indexed
 * palette advances on beats; the spectrum drives rotation and UV scroll.
 */
public final class MandelKnotViz {

    private static final String TAG = "MandelKnotViz";

    private static final String VERT =
            "attribute vec3 aPos;\n"
                    + "attribute vec3 aNorm;\n"
                    + "attribute vec2 aUv;\n"
                    + "uniform mat4 uModelView;\n"
                    + "uniform mat4 uProj;\n"
                    + "varying vec2 vUv;\n"
                    + "varying vec3 vNorm;\n"
                    + "varying vec3 vPos;\n"
                    + "void main(){\n"
                    + " vec4 wp=uModelView*vec4(aPos,1.0);\n"
                    + " vPos=wp.xyz;\n"
                    + " vNorm=mat3(uModelView)*aNorm;\n"
                    + " vUv=aUv;\n"
                    + " gl_Position=uProj*wp;\n"
                    + "}\n";
    private static final String FRAG =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "varying vec3 vNorm;\n"
                    + "varying vec3 vPos;\n"
                    + "uniform sampler2D uTex;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "uniform float uShift;\n"
                    + "uniform float uUvOff;\n"
                    + "void main(){\n"
                    + " float v=texture2D(uTex,vec2(vUv.x+uUvOff,vUv.y)).r;\n"
                    + " vec3 ink=texture2D(uPalTex,vec2(fract(v*1.35+uShift),0.5)).rgb;\n"
                    + " vec3 base=mix(vec3(0.035,0.05,0.10),ink,smoothstep(0.0,0.09,v));\n"
                    + " vec3 n=normalize(vNorm);\n"
                    + " vec3 lightDir=normalize(vec3(0.45,0.75,0.6));\n"
                    + " float diff=max(dot(n,lightDir),0.0);\n"
                    + " vec3 col=base*(0.46+0.52*diff);\n"
                    + " vec3 viewDir=normalize(-vPos);\n"
                    + " vec3 hv=normalize(viewDir+lightDir);\n"
                    + " float spec=pow(max(dot(n,hv),0.0),48.0);\n"
                    + " float rim=1.0-max(dot(n,viewDir),0.0);\n"
                    + " col+=spec*0.17+vec3(0.07,0.12,0.22)*rim*rim*rim;\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";

    private int prog;
    private int aPos = -1;
    private int aNorm = -1;
    private int aUv = -1;
    private int uModelViewLoc = -1;
    private int uProjLoc = -1;
    private int uTexLoc = -1;
    private int uShiftLoc = -1;
    private int uUvOffLoc = -1;
    private int uPalTexLoc = -1;
    private int mandelTex;
    private int knotVbo;
    private int knotIbo;
    private int knotIndexCount;
    private int sceneFbo;
    private int sceneTexture;
    private int depthBuffer;
    private int sceneWidth;
    private int sceneHeight;
    private long lastFrameNs;
    private long lastBeatMs = Long.MIN_VALUE;
    private float yaw;
    private float pitch;
    private float uvOff;
    private float paletteShift;
    private float paletteTarget;
    private float prevDropFlash;
    private final java.util.Random random = new java.util.Random();
    private boolean texStale = true;
    private double viewCx = -0.65;
    private double viewCy;
    private double viewW = 3.1;

    /**
     * Jumps the palette cycle to a new offset derived from the seed.
     */
    void resetPalettePhase(int seed) {
        paletteTarget = new java.util.Random(seed ^ 0x5EED).nextFloat();
    }

    public void init() {
        mandelTex = knotVbo = knotIbo = sceneFbo = sceneTexture = depthBuffer = 0;
        sceneWidth = sceneHeight = 0;
        prog = linkProgram(VERT, FRAG);
        if (prog != 0) {
            aPos = GLES20.glGetAttribLocation(prog, "aPos");
            aNorm = GLES20.glGetAttribLocation(prog, "aNorm");
            aUv = GLES20.glGetAttribLocation(prog, "aUv");
            uModelViewLoc = GLES20.glGetUniformLocation(prog, "uModelView");
            uProjLoc = GLES20.glGetUniformLocation(prog, "uProj");
            uTexLoc = GLES20.glGetUniformLocation(prog, "uTex");
            uPalTexLoc = GLES20.glGetUniformLocation(prog, "uPalTex");
            uShiftLoc = GLES20.glGetUniformLocation(prog, "uShift");
            uUvOffLoc = GLES20.glGetUniformLocation(prog, "uUvOff");
        }
    }

    boolean isReady() {
        return prog != 0;
    }

    private void bindTarget(int width, int height) {
        if (sceneFbo == 0) {
            int[] ids = new int[1];
            GLES20.glGenFramebuffers(1, ids, 0);
            sceneFbo = ids[0];
            GLES20.glGenTextures(1, ids, 0);
            sceneTexture = ids[0];
            GLES20.glGenRenderbuffers(1, ids, 0);
            depthBuffer = ids[0];
        }
        if (width != sceneWidth || height != sceneHeight) {
            SpectrumRenderer.setupFeedbackTarget(sceneFbo, sceneTexture, width, height);
            GLES20.glBindRenderbuffer(GLES20.GL_RENDERBUFFER, depthBuffer);
            GLES20.glRenderbufferStorage(GLES20.GL_RENDERBUFFER, GLES20.GL_DEPTH_COMPONENT16,
                    width, height);
            GLES20.glBindRenderbuffer(GLES20.GL_RENDERBUFFER, 0);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, sceneFbo);
            GLES20.glFramebufferRenderbuffer(GLES20.GL_FRAMEBUFFER, GLES20.GL_DEPTH_ATTACHMENT,
                    GLES20.GL_RENDERBUFFER, depthBuffer);
            sceneWidth = width;
            sceneHeight = height;
        } else {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, sceneFbo);
        }
        GLES20.glViewport(0, 0, width, height);
    }

    private static int compileShader(int type, String src) {
        int shader = GLES20.glCreateShader(type);
        if (shader == 0) {
            return 0;
        }
        GLES20.glShaderSource(shader, src);
        GLES20.glCompileShader(shader);
        int[] ok = new int[1];
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, ok, 0);
        if (ok[0] == 0) {
            Log.w(TAG, "shader compile failed: "
                    + GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    private static int linkProgram(String vertSrc, String fragSrc) {
        int vert = compileShader(GLES20.GL_VERTEX_SHADER, vertSrc);
        int frag = compileShader(GLES20.GL_FRAGMENT_SHADER, fragSrc);
        int prog = 0;
        if (vert != 0 && frag != 0) {
            prog = GLES20.glCreateProgram();
            GLES20.glAttachShader(prog, vert);
            GLES20.glAttachShader(prog, frag);
            GLES20.glLinkProgram(prog);
            int[] ok = new int[1];
            GLES20.glGetProgramiv(prog, GLES20.GL_LINK_STATUS, ok, 0);
            if (ok[0] == 0) {
                Log.w(TAG, "program link failed: "
                        + GLES20.glGetProgramInfoLog(prog));
                GLES20.glDeleteProgram(prog);
                prog = 0;
            }
        }
        if (vert != 0) {
            GLES20.glDeleteShader(vert);
        }
        if (frag != 0) {
            GLES20.glDeleteShader(frag);
        }
        return prog;
    }

    int draw(Palette256 palette, float[] smooth, float beatPulse, float dropFlash, long beatMs,
              int width, int height, float aspect) {
        long nowNs = System.nanoTime();
        float elapsed = (nowNs - lastFrameNs) * 1.0e-9f;
        float dt = lastFrameNs == 0 || elapsed > 0.25f ? 0.016f : elapsed;
        lastFrameNs = nowNs;
        float bass = 0;
        float mid = 0;
        for (int i = 0; i < 38; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i >= 14) {
                mid += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        yaw = (yaw + dt * (0.42f + bass * 0.65f + beatPulse * 0.25f)) % 6.283185f;
        pitch = (pitch + dt * (0.33f + mid * 0.30f)) % 6.283185f;
        uvOff = (uvOff + dt * (0.06f + bass * 0.12f)) % 2f;
        if (beatMs != lastBeatMs && nowNs / 1_000_000L - beatMs <= 100) {
            paletteTarget += 1f / 16f;
        }
        lastBeatMs = beatMs;
        paletteTarget += dt * 0.01f;
        paletteTarget -= (float) Math.floor(paletteTarget);
        float diff = paletteTarget - paletteShift;
        diff -= (float) Math.floor(diff + 0.5f);
        paletteShift += diff * Math.min(1f, dt * 8f);
        paletteShift -= (float) Math.floor(paletteShift);
        // Random reseed on drops: new random window into the set.
        if (prevDropFlash <= 0.5f && dropFlash > 0.5f) {
            pickRandomWindow();
            texStale = true;
        }
        prevDropFlash = dropFlash;
        if (texStale || mandelTex == 0) {
            generateMandelTexture();
            texStale = false;
        }
        ensureKnotMesh();
        float[] proj = matPerspective(
                (float) Math.toRadians(52.0), aspect, 0.1f, 100f);
        float scale = 0.88f * Math.min(aspect, 1f) * (1f + beatPulse * 0.07f);
        float[] modelView = matMultiply(matTranslate(0f, 0f, -7.5f),
                matMultiply(matRotY(0.40f * (float) Math.sin(pitch)),
                        matMultiply(matRotX(0.38f + 0.26f * (float) Math.sin(pitch)),
                                matMultiply(matRotZ(yaw), matScale(scale)))));
        bindTarget(width, height);
        GLES20.glEnable(GLES20.GL_DEPTH_TEST);
        GLES20.glDepthMask(true);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);
        GLES20.glEnable(GLES20.GL_CULL_FACE);
        GLES20.glUseProgram(prog);
        if (uModelViewLoc >= 0) {
            GLES20.glUniformMatrix4fv(uModelViewLoc, 1, false, modelView, 0);
        }
        if (uProjLoc >= 0) {
            GLES20.glUniformMatrix4fv(uProjLoc, 1, false, proj, 0);
        }
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mandelTex);
        if (uTexLoc >= 0) {
            GLES20.glUniform1i(uTexLoc, 0);
        }
        palette.bind(GLES20.GL_TEXTURE1);
        if (uPalTexLoc >= 0) {
            GLES20.glUniform1i(uPalTexLoc, 1);
        }
        if (uShiftLoc >= 0) {
            GLES20.glUniform1f(uShiftLoc, paletteShift);
        }
        if (uUvOffLoc >= 0) {
            GLES20.glUniform1f(uUvOffLoc, uvOff);
        }

        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, knotVbo);
        int stride = 8 * 4;
        if (aPos >= 0) {
            GLES20.glEnableVertexAttribArray(aPos);
            GLES20.glVertexAttribPointer(aPos, 3, GLES20.GL_FLOAT, false,
                    stride, 0);
        }
        if (aNorm >= 0) {
            GLES20.glEnableVertexAttribArray(aNorm);
            GLES20.glVertexAttribPointer(aNorm, 3, GLES20.GL_FLOAT, false,
                    stride, 12);
        }
        if (aUv >= 0) {
            GLES20.glEnableVertexAttribArray(aUv);
            GLES20.glVertexAttribPointer(aUv, 2, GLES20.GL_FLOAT, false,
                    stride, 24);
        }
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, knotIbo);
        GLES20.glDrawElements(GLES20.GL_TRIANGLES, knotIndexCount,
                GLES20.GL_UNSIGNED_SHORT, 0);
        if (aPos >= 0) {
            GLES20.glDisableVertexAttribArray(aPos);
        }
        if (aNorm >= 0) {
            GLES20.glDisableVertexAttribArray(aNorm);
        }
        if (aUv >= 0) {
            GLES20.glDisableVertexAttribArray(aUv);
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        palette.unbind(GLES20.GL_TEXTURE1);
        GLES20.glDisable(GLES20.GL_DEPTH_TEST);
        GLES20.glDisable(GLES20.GL_CULL_FACE);
        GLES20.glUseProgram(0);
        return sceneTexture;
    }

    // Random near-boundary point of the Mandelbrot set (escape
    // iteration 20..150 when iterated as a c value): boundary
    // neighbourhoods give the richest texture detail.
    private void pickRandomWindow() {
        for (int tries = 0; tries < 300; tries++) {
            double cx = -2.2 + random.nextDouble() * 3.2;
            double cy = -1.3 + random.nextDouble() * 2.6;
            double zx = 0;
            double zy = 0;
            int iter = 0;
            boolean escaped = false;
            while (iter < 160) {
                double nzx = zx * zx - zy * zy + cx;
                double nzy = 2 * zx * zy + cy;
                zx = nzx;
                zy = nzy;
                iter++;
                if (zx * zx + zy * zy > 4.0) {
                    escaped = true;
                    break;
                }
            }
            if (escaped && iter >= 20 && iter <= 150) {
                viewCx = cx;
                viewCy = cy;
                viewW = 1.4 + random.nextDouble() * 1.7;
                return;
            }
        }
        viewCx = -0.65;
        viewCy = 0.0;
        viewW = 3.1;
    }

    // Mandelbrot escape-time texture for the current random window:
    // normalized smooth iteration count (sqrt-remapped) in R,
    // 0 = interior.
    private void generateMandelTexture() {
        long startedMs = System.currentTimeMillis();
        int size = 512;
        int maxIter = 160;
        byte[] px = new byte[size * size * 4];
        double x0 = viewCx - viewW / 2.0;
        double x1 = viewCx + viewW / 2.0;
        double y0 = viewCy - viewW / 2.0;
        double y1 = viewCy + viewW / 2.0;
        double ln2 = Math.log(2.0);
        for (int py = 0; py < size; py++) {
            double cy = y0 + (py + 0.5) / size * (y1 - y0);
            for (int pxi = 0; pxi < size; pxi++) {
                double cx = x0 + (pxi + 0.5) / size * (x1 - x0);
                double zx = 0;
                double zy = 0;
                int iter = 0;
                boolean escaped = false;
                while (iter < maxIter) {
                    double nzx = zx * zx - zy * zy + cx;
                    double nzy = 2 * zx * zy + cy;
                    zx = nzx;
                    zy = nzy;
                    iter++;
                    if (zx * zx + zy * zy > 4.0) {
                        escaped = true;
                        break;
                    }
                }
                int v = 0;
                if (escaped) {
                    double mag = Math.sqrt(zx * zx + zy * zy);
                    double nu = iter + 1.0
                            - Math.log(Math.log(mag) / ln2) / ln2;
                    float t = (float) (nu / maxIter);
                    if (t < 0f) {
                        t = 0f;
                    } else if (t > 1f) {
                        t = 1f;
                    }
                    // sqrt remap expands the low-iteration exterior
                    // range where most pixels live.
                    v = Math.round((float) Math.sqrt(t) * 255f);
                }
                int o = (py * size + pxi) * 4;
                px[o] = (byte) v;
                px[o + 3] = (byte) 0xFF;
            }
        }
        ByteBuffer buf = ByteBuffer.allocateDirect(px.length);
        buf.put(px);
        buf.position(0);
        if (mandelTex != 0) {
            GLES20.glDeleteTextures(1, new int[]{mandelTex}, 0);
        }
        int[] tex = new int[1];
        GLES20.glGenTextures(1, tex, 0);
        mandelTex = tex[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mandelTex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_MIRRORED_REPEAT);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_MIRRORED_REPEAT);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_LINEAR_MIPMAP_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, size, size,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glGenerateMipmap(GLES20.GL_TEXTURE_2D);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        Log.i(TAG, "mandelbrot texture " + size + "x" + size + " window="
                + viewW + " center=(" + viewCx + "," + viewCy + ") in "
                + (System.currentTimeMillis() - startedMs) + "ms");
    }

    private static float[] knotCenter(float th) {
        float r = 2.12f + 0.88f * (float) Math.cos(3.0 * th);
        return new float[]{
                r * (float) Math.cos(2.0 * th),
                r * (float) Math.sin(2.0 * th),
                1.05f * (float) Math.sin(3.0 * th)};
    }

    private static float[] vecNormalize(float[] v) {
        float len = (float) Math.sqrt(v[0] * v[0] + v[1] * v[1] + v[2] * v[2]);
        if (len < 1e-9f) {
            return new float[]{1f, 0f, 0f};
        }
        return new float[]{v[0] / len, v[1] / len, v[2] / len};
    }

    private static float[] vecCross(float[] a, float[] b) {
        return new float[]{
                a[1] * b[2] - a[2] * b[1],
                a[2] * b[0] - a[0] * b[2],
                a[0] * b[1] - a[1] * b[0]};
    }

    private static float vecDot(float[] a, float[] b) {
        return a[0] * b[0] + a[1] * b[1] + a[2] * b[2];
    }

    // (2,3) torus knot mesh with parallel-transport frames (seam
    // twist distributed evenly so the tube closes cleanly).
    private void ensureKnotMesh() {
        if (knotVbo != 0) {
            return;
        }
        int nu = 180;
        int nv = 36;
        float tube = 0.36f;
        float[][] centers = new float[nu][];
        float[][] tangents = new float[nu][];
        float eps = 0.01f;
        for (int i = 0; i < nu; i++) {
            float th = i / (float) nu * (float) (2.0 * Math.PI);
            centers[i] = knotCenter(th);
            float[] plus = knotCenter(th + eps);
            float[] minus = knotCenter(th - eps);
            tangents[i] = vecNormalize(new float[]{
                    plus[0] - minus[0], plus[1] - minus[1], plus[2] - minus[2]});
        }
        float[][] normals = new float[nu][];
        float[][] binormals = new float[nu][];
        float[] t0 = tangents[0];
        float[] ref = Math.abs(t0[2]) < 0.9f
                ? new float[]{0f, 0f, 1f} : new float[]{1f, 0f, 0f};
        float d0 = vecDot(ref, t0);
        float[] n0 = vecNormalize(new float[]{
                ref[0] - t0[0] * d0, ref[1] - t0[1] * d0, ref[2] - t0[2] * d0});
        normals[0] = n0;
        binormals[0] = vecCross(t0, n0);
        for (int i = 1; i < nu; i++) {
            float[] ti = tangents[i];
            float[] prev = normals[i - 1];
            float d = vecDot(prev, ti);
            normals[i] = vecNormalize(new float[]{
                    prev[0] - ti[0] * d, prev[1] - ti[1] * d, prev[2] - ti[2] * d});
            binormals[i] = vecCross(ti, normals[i]);
        }
        float[] nLast = normals[nu - 1];
        float[] transported = vecNormalize(new float[]{
                nLast[0] - t0[0] * vecDot(nLast, t0),
                nLast[1] - t0[1] * vecDot(nLast, t0),
                nLast[2] - t0[2] * vecDot(nLast, t0)});
        float[] cross0 = vecCross(normals[0], transported);
        double mismatch = Math.atan2(vecDot(cross0, t0),
                Math.max(-1f, Math.min(1f, vecDot(normals[0], transported))));
        for (int i = 1; i < nu; i++) {
            float phi = (float) (-mismatch * i / (double) nu);
            float c = (float) Math.cos(phi);
            float s = (float) Math.sin(phi);
            float[] n = normals[i];
            float[] b = binormals[i];
            normals[i] = new float[]{n[0] * c + b[0] * s,
                    n[1] * c + b[1] * s, n[2] * c + b[2] * s};
            binormals[i] = new float[]{-n[0] * s + b[0] * c,
                    -n[1] * s + b[1] * c, -n[2] * s + b[2] * c};
        }
        int vertsPerRow = nv + 1;
        int vCount = (nu + 1) * vertsPerRow;
        float[] data = new float[vCount * 8];
        int vi = 0;
        for (int i = 0; i <= nu; i++) {
            int idx = i % nu;
            float u = i / (float) nu * 4f;
            for (int j = 0; j <= nv; j++) {
                float phi = j / (float) nv * (float) (2.0 * Math.PI);
                float cosP = (float) Math.cos(phi);
                float sinP = (float) Math.sin(phi);
                float[] dir = new float[]{
                        normals[idx][0] * cosP + binormals[idx][0] * sinP,
                        normals[idx][1] * cosP + binormals[idx][1] * sinP,
                        normals[idx][2] * cosP + binormals[idx][2] * sinP};
                data[vi++] = centers[idx][0] + dir[0] * tube;
                data[vi++] = centers[idx][1] + dir[1] * tube;
                data[vi++] = centers[idx][2] + dir[2] * tube;
                data[vi++] = dir[0];
                data[vi++] = dir[1];
                data[vi++] = dir[2];
                data[vi++] = u;
                data[vi++] = j / (float) nv * 2f;
            }
        }
        short[] indices = new short[nu * nv * 6];
        int ii = 0;
        for (int i = 0; i < nu; i++) {
            for (int j = 0; j < nv; j++) {
                int a = i * vertsPerRow + j;
                int b = a + vertsPerRow;
                indices[ii++] = (short) a;
                indices[ii++] = (short) (a + 1);
                indices[ii++] = (short) b;
                indices[ii++] = (short) b;
                indices[ii++] = (short) (a + 1);
                indices[ii++] = (short) (b + 1);
            }
        }
        knotIndexCount = indices.length;
        FloatBuffer vbuf = ByteBuffer.allocateDirect(data.length * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        vbuf.put(data);
        vbuf.position(0);
        int[] bufs = new int[2];
        GLES20.glGenBuffers(2, bufs, 0);
        knotVbo = bufs[0];
        knotIbo = bufs[1];
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, knotVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, data.length * 4, vbuf,
                GLES20.GL_STATIC_DRAW);
        ShortBuffer ibuf = ByteBuffer.allocateDirect(indices.length * 2)
                .order(ByteOrder.nativeOrder()).asShortBuffer();
        ibuf.put(indices);
        ibuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, knotIbo);
        GLES20.glBufferData(GLES20.GL_ELEMENT_ARRAY_BUFFER, indices.length * 2,
                ibuf, GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);
    }

    private static float[] matIdentity() {
        float[] m = new float[16];
        m[0] = m[5] = m[10] = m[15] = 1f;
        return m;
    }

    private static float[] matMultiply(float[] a, float[] b) {
        float[] out = new float[16];
        for (int c = 0; c < 4; c++) {
            for (int r = 0; r < 4; r++) {
                float s = 0f;
                for (int k = 0; k < 4; k++) {
                    s += a[k * 4 + r] * b[c * 4 + k];
                }
                out[c * 4 + r] = s;
            }
        }
        return out;
    }

    private static float[] matPerspective(float fovYRad, float aspect,
                                          float near, float far) {
        float[] m = new float[16];
        float f = 1f / (float) Math.tan(fovYRad / 2.0);
        m[0] = f / aspect;
        m[5] = f;
        m[10] = (far + near) / (near - far);
        m[11] = -1f;
        m[14] = 2f * far * near / (near - far);
        return m;
    }

    private static float[] matTranslate(float x, float y, float z) {
        float[] m = matIdentity();
        m[12] = x;
        m[13] = y;
        m[14] = z;
        return m;
    }

    private static float[] matRotX(float a) {
        float[] m = matIdentity();
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        m[5] = c;
        m[6] = s;
        m[9] = -s;
        m[10] = c;
        return m;
    }

    private static float[] matRotY(float a) {
        float[] m = matIdentity();
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        m[0] = c;
        m[2] = -s;
        m[8] = s;
        m[10] = c;
        return m;
    }

    private static float[] matScale(float s) {
        float[] m = matIdentity();
        m[0] = m[5] = m[10] = s;
        return m;
    }

    private static float[] matRotZ(float a) {
        float[] m = matIdentity();
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        m[0] = m[5] = c;
        m[1] = s;
        m[4] = -s;
        return m;
    }
}
