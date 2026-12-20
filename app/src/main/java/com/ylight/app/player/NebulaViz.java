package com.ylight.app.player;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;

/**
 * GL port of Maxelus Shadow Galaxy / Vortex Galaxy live wallpapers.
 *
 * <p>Original is a libGDX ParticleEffect with two emitters: an additive
 * slowly growing/rotating nebula sprite (512x1024, 1..10 active, 20 s life)
 * and up to 150 drifting star sprites (8x8, 10 s life). Particle configs from
 * the APK .parc files are embedded here; only the two WebP nebula images and
 * one 8x8 lossless WebP star are bundled in resources/viz (59 KB total).</p>
 */
final class NebulaViz {
    static final String VERTEX = "precision highp float;\n"
            + "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "attribute vec4 aColor;\n"
            + "uniform vec2 uRes;\n"
            + "varying vec2 vUv;\n"
            + "varying vec4 vColor;\n"
            + "void main(){\n"
            + " vec2 ndc=vec2(aPos.x/uRes.x*2.0-1.0,1.0-aPos.y/uRes.y*2.0);\n"
            + " gl_Position=vec4(ndc,0.0,1.0);\n"
            + " vUv=aUv; vColor=aColor;\n"
            + "}\n";

    static final String FRAGMENT = "precision mediump float;\n"
            + "varying vec2 vUv;\n"
            + "varying vec4 vColor;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uCut;\n"
            + "void main(){\n"
            + " vec4 t=texture2D(uTex,vUv);\n"
            + " vec3 rgb=t.rgb;\n"
            + " if(uCut>0.5){\n"
            + "  float m=max(rgb.r,max(rgb.g,rgb.b));\n"
            + "  if(m<0.02) discard;\n"
            + "  rgb*=smoothstep(0.015,0.12,m);\n"
            + " }\n"
            + " gl_FragColor=vec4(rgb*vColor.rgb,t.a*vColor.a);\n"
            + "}\n";

    private static final int MAX_PARTICLES = 160;
    private static final int FLOATS_PER_VERTEX = 8;
    private static final float[] NEB_SCALE_VAL = {
            0f, 0.12921348f, 0.20786516f, 0.31460676f, 0.46067417f,
            0.6292135f, 0.8202247f, 1f};
    private static final float[] NEB_SCALE_TIME = {
            0f, 0.37585035f, 0.5170068f, 0.63265306f, 0.75340134f,
            0.8605442f, 0.9472789f, 1f};
    private static final float[] SHADOW_ALPHA_VAL = {
            0f, 0.83707863f, 0.83707863f, 0.14606741f, 0.51123595f, 0f};
    private static final float[] SHADOW_ALPHA_TIME = {
            0f, 0.1496063f, 0.3503937f, 0.59940946f, 0.7992126f, 1f};
    private static final float[] VORTEX_ALPHA_VAL = {
            0f, 0.8651685f, 0.6516854f, 0f};
    private static final float[] VORTEX_ALPHA_TIME = {
            0f, 0.49823633f, 0.7962963f, 1f};
    private static final float[] STAR_SCALE_VAL = {0f, 1f};
    private static final float[] STAR_SCALE_TIME = {0f, 1f};
    private static final float[] STAR_ALPHA_VAL = {0f, 0f, 1f, 1f, 0f};
    private static final float[] STAR_ALPHA_TIME = {0f, 0.1f, 0.35f, 0.8f, 1f};

    private static final class Emitter {
        int maxCount;
        boolean star;
        float duration, emissionMin, emissionMax, lifeMin, lifeMax;
        float scaleLowMin, scaleLowMax, scaleHighMin, scaleHighMax;
        boolean scaleRelative;
        float[] scaleVal, scaleTime, alphaVal, alphaTime;
        float spawnSize;
        int tex;
        int texW, texH;
        Random rnd;
        float elapsed, emitAcc;
        int count;
        final float[] x, y, vx, vy, age, life, rot, rotVel;
        final float[] lowScale, highScale, windX, windY;
        final float[] verts;

        Emitter(int maxCount) {
            this.maxCount = maxCount;
            x = new float[maxCount];
            y = new float[maxCount];
            vx = new float[maxCount];
            vy = new float[maxCount];
            age = new float[maxCount];
            life = new float[maxCount];
            rot = new float[maxCount];
            rotVel = new float[maxCount];
            lowScale = new float[maxCount];
            highScale = new float[maxCount];
            windX = new float[maxCount];
            windY = new float[maxCount];
            verts = new float[maxCount * 6 * FLOATS_PER_VERTEX];
        }
    }

    private int program;
    private int posLoc, uvLoc, colorLoc, resLoc, texLoc, cutLoc;
    private int vbo;
    private int vboCapacity;
    private final Emitter[] emitters = {new Emitter(5), new Emitter(150)};
    private final FloatBuffer upload;
    private long lastFrameNs;
    private float scaleFactor;
    private boolean prevBeat;
    private float vortexMix;

    NebulaViz() {
        upload = ByteBuffer.allocateDirect(MAX_PARTICLES * 6 * FLOATS_PER_VERTEX * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    void init(int program, String bgResource, String starResource, boolean vortex) {
        this.program = program;
        vortexMix = vortex ? 1f : 0f;
        if (program == 0) {
            return;
        }
        posLoc = GLES20.glGetAttribLocation(program, "aPos");
        uvLoc = GLES20.glGetAttribLocation(program, "aUv");
        colorLoc = GLES20.glGetAttribLocation(program, "aColor");
        resLoc = GLES20.glGetUniformLocation(program, "uRes");
        texLoc = GLES20.glGetUniformLocation(program, "uTex");
        cutLoc = GLES20.glGetUniformLocation(program, "uCut");
        int bg = loadTexture(bgResource);
        int star = loadTexture(starResource);
        if (bg == 0 || star == 0) {
            program = 0;
            return;
        }
        Emitter neb = emitters[0];
        neb.star = false;
        neb.tex = bg;
        neb.texW = 512;
        neb.texH = 1024;
        neb.duration = 20f;
        neb.emissionMin = 1f;
        neb.emissionMax = 1f;
        neb.lifeMin = 20f;
        neb.lifeMax = 20f;
        neb.scaleLowMin = 200f;
        neb.scaleLowMax = 300f;
        neb.scaleHighMin = 900f;
        neb.scaleHighMax = 1000f;
        neb.scaleRelative = true;
        neb.scaleVal = NEB_SCALE_VAL;
        neb.scaleTime = NEB_SCALE_TIME;
        neb.alphaVal = vortex ? VORTEX_ALPHA_VAL : SHADOW_ALPHA_VAL;
        neb.alphaTime = vortex ? VORTEX_ALPHA_TIME : SHADOW_ALPHA_TIME;
        neb.spawnSize = 100f;
        neb.rnd = new Random(vortex ? 2024L : 1013L);
        neb.elapsed = 0f;
        neb.emitAcc = 0f;
        neb.count = 0;

        Emitter st = emitters[1];
        st.star = true;
        st.tex = star;
        st.texW = 8;
        st.texH = 8;
        st.duration = 10f;
        st.emissionMin = 5f;
        st.emissionMax = 8f;
        st.lifeMin = 10f;
        st.lifeMax = 10f;
        st.scaleLowMin = 2f;
        st.scaleLowMax = 3f;
        st.scaleHighMin = 4f;
        st.scaleHighMax = 5f;
        st.scaleRelative = false;
        st.scaleVal = STAR_SCALE_VAL;
        st.scaleTime = STAR_SCALE_TIME;
        st.alphaVal = STAR_ALPHA_VAL;
        st.alphaTime = STAR_ALPHA_TIME;
        st.spawnSize = 200f;
        st.rnd = new Random(777L);
        st.elapsed = 0f;
        st.emitAcc = 0f;
        st.count = 0;

        int[] ids = new int[1];
        GLES20.glGenBuffers(1, ids, 0);
        vbo = ids[0];
        vboCapacity = MAX_PARTICLES * 6 * FLOATS_PER_VERTEX;
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, vboCapacity * 4, null,
                GLES20.GL_DYNAMIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        lastFrameNs = 0L;
        prevBeat = false;
        prewarmDone = false;
    }

    boolean isReady() {
        return program != 0 && vbo != 0;
    }

    private int loadTexture(String resource) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resource)) {
            if (in == null) {
                return 0;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inScaled = false;
            opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
            if (bmp == null) {
                return 0;
            }
            int w = bmp.getWidth();
            int h = bmp.getHeight();
            int[] argb = new int[w * h];
            bmp.getPixels(argb, 0, w, 0, 0, w, h);
            bmp.recycle();
            ByteBuffer data = ByteBuffer.allocateDirect(w * h * 4)
                    .order(ByteOrder.nativeOrder());
            for (int p : argb) {
                data.put((byte) ((p >> 16) & 0xFF));
                data.put((byte) ((p >> 8) & 0xFF));
                data.put((byte) (p & 0xFF));
                data.put((byte) ((p >>> 24) & 0xFF));
            }
            data.flip();
            int[] tex = new int[1];
            GLES20.glGenTextures(1, tex, 0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex[0]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, w, h, 0,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, data);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
            return tex[0];
        } catch (Exception e) {
            return 0;
        }
    }

    private static float timelineValue(float[] values, float[] times, float t) {
        if (t <= times[0]) {
            return values[0];
        }
        int n = Math.min(values.length, times.length);
        for (int i = 1; i < n; i++) {
            if (t <= times[i]) {
                float dt = times[i] - times[i - 1];
                if (dt <= 1e-6f) {
                    return values[i];
                }
                return values[i - 1]
                        + (values[i] - values[i - 1]) * (t - times[i - 1]) / dt;
            }
        }
        return values[n - 1];
    }

    private void spawn(Emitter e, int w, int h, float mid, float beat) {
        if (e.count >= e.maxCount) {
            return;
        }
        int i = e.count++;
        Random r = e.rnd;
        float spread = e.spawnSize * scaleFactor * (e.star ? 0.2f : 1f);
        e.x[i] = w * 0.5f + (r.nextFloat() - 0.5f) * spread;
        e.y[i] = h * 0.5f + (r.nextFloat() - 0.5f) * spread;
        e.age[i] = 0f;
        e.life[i] = Math.max(0.2f,
                e.lifeMin + r.nextFloat() * (e.lifeMax - e.lifeMin));
        float ang = r.nextFloat() * 6.2831855f;
        if (e.star) {
            float speed = 20f + r.nextFloat() * 80f;
            speed *= 1f + mid * 0.4f + beat * 0.8f;
            e.vx[i] = (float) Math.cos(ang) * speed;
            e.vy[i] = (float) Math.sin(ang) * speed;
            e.rot[i] = r.nextFloat() * 6.2831855f;
            e.rotVel[i] = 0f;
            e.windX[i] = (r.nextFloat() - 0.5f) * 100f;
            e.windY[i] = (r.nextFloat() - 0.5f) * 100f;
            e.lowScale[i] = e.scaleLowMin + r.nextFloat() * (e.scaleLowMax - e.scaleLowMin);
            e.highScale[i] = e.scaleHighMin + r.nextFloat() * (e.scaleHighMax - e.scaleHighMin);
        } else {
            float speed = 2f + r.nextFloat() * 6f;
            e.vx[i] = (float) Math.cos(ang) * speed;
            e.vy[i] = (float) Math.sin(ang) * speed;
            e.rot[i] = r.nextFloat() * 6.2831855f;
            e.rotVel[i] = (float) Math.toRadians(5f + r.nextFloat() * 15f);
            if (vortexMix > 0.5f) {
                e.rotVel[i] *= 1.2f;
            }
            e.windX[i] = (r.nextFloat() - 0.5f) * 40f;
            e.windY[i] = (r.nextFloat() - 0.5f) * 20f;
            e.lowScale[i] = e.scaleLowMin + r.nextFloat() * (e.scaleLowMax - e.scaleLowMin);
            e.highScale[i] = e.scaleHighMin + r.nextFloat() * (e.scaleHighMax - e.scaleHighMin);
        }
    }

    private void stepEmitters(float dt, float bass, float mid, float high,
                              float beat, boolean beatHit) {
        for (int ei = 0; ei < 2; ei++) {
            Emitter e = emitters[ei];
            int w = lastW;
            int h = lastH;
            e.elapsed += dt;
            if (e.elapsed > e.duration) {
                e.elapsed -= e.duration;
            }
            float rate = 0.5f * (e.emissionMin + e.emissionMax);
            rate *= e.star ? 1f + high * 1.8f + beat * 2.0f
                    : 1f + bass * 0.8f + beat * 1.2f;
            e.emitAcc += rate * dt;
            while (e.emitAcc >= 1f && e.count < e.maxCount) {
                e.emitAcc -= 1f;
                spawn(e, w, h, mid, beat);
            }
            if (e.emitAcc > 5f) {
                e.emitAcc = 5f;
            }
            if (beatHit && e.star) {
                int add = 10 + e.rnd.nextInt(8);
                for (int k = 0; k < add && e.count < e.maxCount; k++) {
                    spawn(e, w, h, mid, beat);
                }
            }
            for (int i = e.count - 1; i >= 0; i--) {
                e.age[i] += dt;
                if (e.age[i] >= e.life[i]) {
                    e.count--;
                    if (i != e.count) {
                        e.x[i] = e.x[e.count];
                        e.y[i] = e.y[e.count];
                        e.vx[i] = e.vx[e.count];
                        e.vy[i] = e.vy[e.count];
                        e.age[i] = e.age[e.count];
                        e.life[i] = e.life[e.count];
                        e.rot[i] = e.rot[e.count];
                        e.rotVel[i] = e.rotVel[e.count];
                        e.lowScale[i] = e.lowScale[e.count];
                        e.highScale[i] = e.highScale[e.count];
                        e.windX[i] = e.windX[e.count];
                        e.windY[i] = e.windY[e.count];
                    }
                    continue;
                }
                if (e.star) {
                    e.vx[i] += e.windX[i] * dt;
                    e.vy[i] += e.windY[i] * dt;
                    float dx = e.x[i] - w * 0.5f;
                    float dy = e.y[i] - h * 0.5f;
                    float swirl = 0.35f * (1f + mid * 1.2f + beat * 1.5f);
                    e.vx[i] += -dy * swirl * dt * 0.004f;
                    e.vy[i] += dx * swirl * dt * 0.004f;
                } else {
                    e.vx[i] += e.windX[i] * dt;
                    e.vy[i] += e.windY[i] * dt;
                }
                e.x[i] += e.vx[i] * dt;
                e.y[i] += e.vy[i] * dt;
                if (e.star) {
                    e.rot[i] += e.rotVel[i] * dt;
                } else {
                    float spin = 1f + mid * 1.8f + beat * 2.2f + bass * 0.7f;
                    e.rot[i] += e.rotVel[i] * spin * dt;
                }
            }
        }
    }

    private int lastW = 1, lastH = 1;
    private boolean prewarmDone;

    private int buildVerts(Emitter e, float bass, float mid, float high, float beat,
                           float globalGain) {
        int pos = 0;
        float aspect = (float) e.texH / e.texW;
        float[] out = e.verts;
        for (int i = 0; i < e.count; i++) {
            float t = Math.min(1f, e.age[i] / e.life[i]);
            float widthPx;
            if (e.scaleRelative) {
                widthPx = (e.lowScale[i]
                        + e.highScale[i] * timelineValue(e.scaleVal, e.scaleTime, t))
                        * scaleFactor;
            } else {
                widthPx = (e.lowScale[i]
                        + (e.highScale[i] - e.lowScale[i])
                        * timelineValue(e.scaleVal, e.scaleTime, t)) * scaleFactor;
            }
            if (e.star) {
                widthPx *= 1f + high * 0.35f + beat * 0.5f;
            } else {
                widthPx *= 1f + bass * 0.05f + beat * 0.10f;
            }
            float heightPx = widthPx * aspect;
            float alpha = timelineValue(e.alphaVal, e.alphaTime, t);
            if (e.star) {
                alpha *= 0.95f * (0.85f + high * 0.45f + beat * 0.35f);
            } else {
                alpha *= 0.85f + bass * 0.35f + beat * 0.45f;
            }
            alpha *= globalGain;
            if (alpha <= 0.001f) {
                continue;
            }
            float cr = 1f, cg = 1f, cb = 1f;
            if (e.star) {
                float tint = high * 0.35f;
                cr = 1f - 0.10f * tint;
                cg = 1f - 0.05f * tint;
            }
            float hw = widthPx * 0.5f;
            float hh = heightPx * 0.5f;
            float cs = (float) Math.cos(e.rot[i]);
            float sn = (float) Math.sin(e.rot[i]);
            float px = e.x[i];
            float py = e.y[i];
            // 6 corners (two triangles), local (-hw,-hh)..(hw,hh), uv top-left=0,0
            for (int c = 0; c < 6; c++) {
                float lx;
                float ly;
                float u;
                float v;
                if (c == 0 || c == 3) {
                    lx = -hw; ly = -hh; u = 0f; v = 0f;
                } else if (c == 1) {
                    lx = hw; ly = -hh; u = 1f; v = 0f;
                } else if (c == 2 || c == 4) {
                    lx = hw; ly = hh; u = 1f; v = 1f;
                } else {
                    lx = -hw; ly = hh; u = 0f; v = 1f;
                }
                out[pos++] = px + lx * cs - ly * sn;
                out[pos++] = py + lx * sn + ly * cs;
                out[pos++] = u;
                out[pos++] = v;
                out[pos++] = cr;
                out[pos++] = cg;
                out[pos++] = cb;
                out[pos++] = Math.min(1f, alpha);
            }
        }
        return pos;
    }

    void draw(int w, int h, float bassIn, float midIn, float highIn, float beatIn) {
        if (!isReady() || w <= 0 || h <= 0) {
            return;
        }
        lastW = w;
        lastH = h;
        scaleFactor = h / 600f;
        if (scaleFactor > 1.4f && scaleFactor <= 5f) {
            scaleFactor *= 0.85f;
        }
        long now = System.nanoTime();
        float dt = lastFrameNs == 0L ? 1f / 60f : (now - lastFrameNs) * 1e-9f;
        if (dt > 0.25f || dt <= 0f) {
            dt = 1f / 60f;
        }
        lastFrameNs = now;
        float bass = clamp01(bassIn * 1.15f);
        float mid = clamp01(midIn * 1.15f);
        float high = clamp01(highIn * 1.25f);
        float beat = clamp01(beatIn);
        boolean beatHit = beat > 0.35f && !prevBeat;
        prevBeat = beat > 0.35f;
        if (!prewarmDone) {
            prewarmDone = true;
            for (int i = 0; i < 8 * 60; i++) {
                stepEmitters(1f / 60f, 0f, 0f, 0f, 0f, false);
            }
        }
        stepEmitters(dt, bass, mid, high, beat, beatHit);

        GLES20.glViewport(0, 0, w, h);
        GLES20.glDisable(GLES20.GL_DEPTH_TEST);
        GLES20.glDisable(GLES20.GL_CULL_FACE);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glUseProgram(program);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glUniform2f(resLoc, w, h);
        GLES20.glUniform1i(texLoc, 0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        GLES20.glEnableVertexAttribArray(posLoc);
        GLES20.glVertexAttribPointer(posLoc, 2, GLES20.GL_FLOAT, false, 32, 0);
        GLES20.glEnableVertexAttribArray(uvLoc);
        GLES20.glVertexAttribPointer(uvLoc, 2, GLES20.GL_FLOAT, false, 32, 8);
        GLES20.glEnableVertexAttribArray(colorLoc);
        GLES20.glVertexAttribPointer(colorLoc, 4, GLES20.GL_FLOAT, false, 32, 16);

        for (int pass = 0; pass < 2; pass++) {
            Emitter e = emitters[pass];
            if (e.star) {
                GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
                GLES20.glUniform1f(cutLoc, 0f);
            } else {
                GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE);
                GLES20.glUniform1f(cutLoc, 1f);
            }
            float gain = e.star ? 1f + beat * 0.25f : 1f + bass * 0.25f + beat * 0.45f;
            int floats = buildVerts(e, bass, mid, high, beat, gain);
            if (floats <= 0) {
                continue;
            }
            upload.clear();
            upload.put(e.verts, 0, floats).flip();
            GLES20.glBufferSubData(GLES20.GL_ARRAY_BUFFER, 0, floats * 4, upload);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, e.tex);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, floats / FLOATS_PER_VERTEX);
        }
        GLES20.glDisableVertexAttribArray(posLoc);
        GLES20.glDisableVertexAttribArray(uvLoc);
        GLES20.glDisableVertexAttribArray(colorLoc);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private static float clamp01(float v) {
        return v < 0f ? 0f : Math.min(v, 1f);
    }
}
