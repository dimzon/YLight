package com.ylight.app.player;

import android.opengl.GLES20;

import com.ylight.app.player.gen.GeneratedEel;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of "UnConeD - Seismogrid" (bundle 13).
 *
 * <p>Root clears every frame. Two control SuperScopes (n=0) fill the register
 * file: one drives the camera, the other the ripple state. Then LineMode
 * (additive, 1px), a Texer2 mesh (16x16 soft particles scaled by the ripple
 * EEL), LineMode again, two 22x22 SuperScope grids and a Clear that adds a
 * dark blue. All EEL effects share the regNN file, each has its own context.</p>
 */
final class SeismoViz {
    private static final int SRC_W = AvsCpu.W;
    private static final int SRC_H = AvsCpu.H;
    private static final int WAVE_POINTS = AvsCpu.SPEC_POINTS;
    private static final int MAX_SS_POINTS = 2048;
    private static final int MAX_LINE_VERTS = MAX_SS_POINTS * 2;
    private static final int MAX_TEXER_QUADS = 512;
    private static final int MAX_TEXER_VERTS = MAX_TEXER_QUADS * 6;
    private static final String PRESET = "Community Picks/UnConeD - Seismogrid.avs";
    private static final String TEXER_BMP =
            "presets/avs/avsres_texer_circle_heavyblur_21x21.bmp";
    private static final int CLEAR_COLOR = 0x0D3325;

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

    static final String TEXER_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "attribute vec3 aColor;\n"
            + "varying vec2 vUv;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " vUv=aUv;\n"
            + " vColor=aColor;\n"
            + "}\n";

    static final String TEXER_FRAGMENT = "precision mediump float;\n"
            + "varying vec2 vUv;\n"
            + "varying vec3 vColor;\n"
            + "uniform sampler2D uTexer;\n"
            + "void main(){\n"
            + " vec4 t=texture2D(uTexer,vUv);\n"
            + " gl_FragColor=vec4(t.rgb*vColor,1.0);\n"
            + "}\n";

    private static final class Scope {
        final Eel.Context ctx;
        final Eel.Program point;
        final Eel.Program frame;
        final Eel.Program beat;
        final Eel.Program init;
        boolean inited;

        Scope(Eel.Globals globals, String preset, int index, boolean texer) {
            ctx = new Eel.Context();
            ctx.globals = globals;
            // SuperScope: 0 point, 1 frame, 2 beat, 3 init.
            // Texer2:     0 init,  1 frame, 2 beat, 3 point (r_texer2).
            point = GeneratedEel.program(preset + "|F" + index + "|" + (texer ? 3 : 0));
            frame = GeneratedEel.program(preset + "|F" + index + "|1");
            beat = GeneratedEel.program(preset + "|F" + index + "|2");
            init = GeneratedEel.program(preset + "|F" + index + "|" + (texer ? 0 : 3));
        }
    }

    private final int[] frameTex = new int[1];
    private final int[] frameFbo = new int[1];
    private final int[] lineVbo = new int[1];
    private final int[] texerVbo = new int[1];
    private final int[] texerTex = new int[1];

    private final float[] lineData = new float[MAX_LINE_VERTS * 5];
    private int lineFloats;
    private final FloatBuffer lineUpload = ByteBuffer
            .allocateDirect(MAX_LINE_VERTS * 5 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final float[] texerData = new float[MAX_TEXER_VERTS * 7];
    private int texerFloats;
    private final FloatBuffer texerUpload = ByteBuffer
            .allocateDirect(MAX_TEXER_VERTS * 7 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();

    private final float[] wave576 = new float[WAVE_POINTS];
    private final float[] spec576 = new float[WAVE_POINTS];
    private final WinampAvsBeatDetector beatDetector = new WinampAvsBeatDetector();
    private final Eel.Globals globals = new Eel.Globals();
    private final Scope[] scopes = new Scope[5];
    private int texerW;
    private int texerH;

    private int lineProgram, texerProgram;
    private int linePosition, lineColor, lineResolution;
    private int texerPosition, texerUv, texerColor, texerResolution, texerSource;

    private boolean targetsReady;
    private long frameIndex;

    void init(int line, int texer) {
        lineProgram = line;
        texerProgram = texer;
        scopes[0] = new Scope(globals, PRESET, 1, false);
        scopes[1] = new Scope(globals, PRESET, 2, false);
        scopes[2] = new Scope(globals, PRESET, 4, true);
        scopes[3] = new Scope(globals, PRESET, 6, false);
        scopes[4] = new Scope(globals, PRESET, 7, false);
        if (!isReady()) {
            return;
        }
        linePosition = GLES20.glGetAttribLocation(line, "aPos");
        lineColor = GLES20.glGetAttribLocation(line, "aColor");
        lineResolution = GLES20.glGetUniformLocation(line, "uResolution");
        texerPosition = GLES20.glGetAttribLocation(texer, "aPos");
        texerUv = GLES20.glGetAttribLocation(texer, "aUv");
        texerColor = GLES20.glGetAttribLocation(texer, "aColor");
        texerResolution = GLES20.glGetUniformLocation(texer, "uResolution");
        texerSource = GLES20.glGetUniformLocation(texer, "uTexer");
        loadTexerTexture();
    }

    boolean isReady() {
        if (lineProgram == 0 || texerProgram == 0) {
            return false;
        }
        for (Scope s : scopes) {
            if (s.point == null && s.frame == null && s.init == null) {
                return false;
            }
        }
        return true;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, float[] stereo,
             long beatMs, float[] bands) {
        if (!targetsReady && !ensureTargets()) {
            return 0;
        }
        sampleWave(wave);
        AvsCpu.computeSpec(bands, spec576);
        boolean beat = beatDetector.update(0f, stereo, wave, 0L);
        frameIndex++;
        for (Scope s : scopes) {
            setCommon(s.ctx, beat);
            s.ctx.wave = wave576;
            s.ctx.spec = spec576;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        runLineScope(0, beat); // camera control, n=0
        runLineScope(1, beat); // ripple control, n=0
        runTexer(beat);
        runLineScope(3, beat); // grid lines
        runLineScope(4, beat); // grid lines
        drawClear();
        return frameTex[0];
    }

    private void setCommon(Eel.Context ctx, boolean beat) {
        ctx.set("w", SRC_W);
        ctx.set("h", SRC_H);
        ctx.set("b", beat ? 1f : 0f);
        ctx.set("frame", frameIndex);
        ctx.set("time", frameIndex / 60f);
    }

    // ---- SuperScope lines ----

    private void runLineScope(int index, boolean beat) {
        Scope s = scopes[index];
        Eel.Context ctx = s.ctx;
        if (!s.inited) {
            if (s.init != null) {
                s.init.exec(ctx);
            }
            s.inited = true;
        }
        if (s.frame != null) {
            s.frame.exec(ctx);
        }
        if (beat && s.beat != null) {
            s.beat.exec(ctx);
        }
        int n = Math.min((int) ctx.get("n"), MAX_SS_POINTS);
        lineFloats = 0;
        boolean candraw = false;
        int lx = 0;
        int ly = 0;
        for (int a = 0; a < n; a++) {
            float frac = n > 1 ? a / (float) (n - 1) : 0f;
            ctx.set("v", waveAt(frac));
            ctx.set("i", frac);
            ctx.set("skip", 0f);
            if (s.point != null) {
                s.point.exec(ctx);
            }
            int px = (int) ((ctx.get("x") + 1f) * SRC_W * 0.5f);
            int py = (int) ((ctx.get("y") + 1f) * SRC_H * 0.5f);
            int r = makeint(ctx.get("red"));
            int g = makeint(ctx.get("green"));
            int b = makeint(ctx.get("blue"));
            if (ctx.get("skip") < 0.00001f && candraw && lineFloats + 10 <= lineData.length) {
                addLineVert(lx, ly, r, g, b);
                addLineVert(px, py, r, g, b);
            }
            candraw = true;
            lx = px;
            ly = py;
        }
        if (lineFloats == 0) {
            return;
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glLineWidth(1f);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineUpload.clear();
        lineUpload.put(lineData, 0, lineFloats).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, lineFloats * 4, lineUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_LINES, 0, lineFloats / 5);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    // ---- Texer2 mesh ----

    private void runTexer(boolean beat) {
        Scope s = scopes[2];
        Eel.Context ctx = s.ctx;
        ctx.set("i", 0f);
        ctx.set("x", 0f);
        ctx.set("y", 0f);
        ctx.set("v", 0f);
        ctx.set("iw", texerW);
        ctx.set("ih", texerH);
        ctx.set("sizex", 1f);
        ctx.set("sizey", 1f);
        ctx.set("red", 1f);
        ctx.set("green", 1f);
        ctx.set("blue", 1f);
        ctx.set("skip", 0f);
        if (!s.inited) {
            ctx.set("n", 0f);
            if (s.init != null) {
                s.init.exec(ctx);
            }
            s.inited = true;
        }
        if (s.frame != null) {
            s.frame.exec(ctx);
        }
        if (beat && s.beat != null) {
            s.beat.exec(ctx);
        }
        int n = (int) Math.round(ctx.get("n"));
        n = Math.max(0, Math.min(65536, n));
        if (Boolean.getBoolean("seismo.debug")) {
            Eel.Context probe = new Eel.Context();
            s.init.exec(probe);
            System.out.println("texer n=" + n + " g=" + ctx.get("g") + " ig="
                    + ctx.get("ig") + " probeG=" + probe.get("g") + " probeN="
                    + probe.get("n") + " initClass=" + s.init.getClass().getName()
                    + " init=" + (s.init != null)
                    + " frame=" + (s.frame != null) + " point=" + (s.point != null));
        }
        texerFloats = 0;
        if (n <= 0) {
            return;
        }
        double step = 1.0 / (n - 1);
        double iVal = 0.0;
        for (int j = 0; j < n; j++) {
            ctx.set("i", (float) iVal);
            iVal += step;
            ctx.set("skip", 0f);
            int widx = j * 575 / n;
            float sample = ctx.arrayGet("wave", widx);
            ctx.set("v", sample * 0.5f + 0.5f);
            if (s.point != null) {
                s.point.exec(ctx);
            }
            if (Boolean.getBoolean("seismo.debug") && j < 2) {
                System.out.println("texer j=" + j + " x=" + ctx.get("x") + " y="
                        + ctx.get("y") + " sx=" + ctx.get("sizex") + " sy="
                        + ctx.get("sizey") + " skip=" + ctx.get("skip"));
            }
            if (ctx.get("skip") != 0f) {
                continue;
            }
            double szx = Math.abs(ctx.get("sizex"));
            double szy = Math.abs(ctx.get("sizey"));
            if (szx <= .01 || szy <= .01) {
                continue;
            }
            int cr = texerColorComponent(ctx.get("red"));
            int cg = texerColorComponent(ctx.get("green"));
            int cb = texerColorComponent(ctx.get("blue"));
            float x = ctx.get("x");
            float y = ctx.get("y");
            // texerResize: image corners from the particle size (r_texer2).
            int iwDec = texerW - 1;
            int ihDec = texerH - 1;
            double left = -iwDec * .5 * szx + 0.5 + (x * .5 + .5) * (SRC_W - 1);
            double top = -ihDec * .5 * szy + 0.5 + (y * .5 + .5) * (SRC_H - 1);
            double right = (iwDec - 1) * .5 * szx + 0.5 + (x * .5 + .5) * (SRC_W - 1);
            double bottom = (ihDec - 1) * .5 * szy + 0.5 + (y * .5 + .5) * (SRC_H - 1);
            boolean flipX = ctx.get("sizex") < 0;
            boolean flipY = ctx.get("sizey") < 0;
            addTexerQuad((float) left, (float) top, (float) right, (float) bottom,
                    flipX, flipY, cr, cg, cb);
        }
        if (texerFloats == 0) {
            return;
        }
        if (Boolean.getBoolean("seismo.debug")) {
            System.out.println("seismo texer quads=" + (texerFloats / 42)
                    + " first pos=" + texerData[0] + "," + texerData[1]);
        }
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glUseProgram(texerProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texerVbo[0]);
        texerUpload.clear();
        texerUpload.put(texerData, 0, texerFloats).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, texerFloats * 4, texerUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(texerPosition);
        GLES20.glEnableVertexAttribArray(texerUv);
        GLES20.glEnableVertexAttribArray(texerColor);
        GLES20.glVertexAttribPointer(texerPosition, 2, GLES20.GL_FLOAT, false, 28, 0);
        GLES20.glVertexAttribPointer(texerUv, 2, GLES20.GL_FLOAT, false, 28, 8);
        GLES20.glVertexAttribPointer(texerColor, 3, GLES20.GL_FLOAT, false, 28, 16);
        GLES20.glUniform2f(texerResolution, SRC_W, SRC_H);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texerTex[0]);
        GLES20.glUniform1i(texerSource, 0);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, texerFloats / 7);
        GLES20.glDisableVertexAttribArray(texerPosition);
        GLES20.glDisableVertexAttribArray(texerUv);
        GLES20.glDisableVertexAttribArray(texerColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    private void addTexerQuad(float left, float top, float right, float bottom,
                              boolean flipX, boolean flipY, int r, int g, int b) {
        if (texerFloats + 6 * 7 > texerData.length) {
            return;
        }
        float u0 = flipX ? 1f : 0f;
        float u1 = flipX ? 0f : 1f;
        float v0 = flipY ? 1f : 0f;
        float v1 = flipY ? 0f : 1f;
        float cr = r / 255f;
        float cg = g / 255f;
        float cb = b / 255f;
        addTexerVert(left, top, u0, v0, cr, cg, cb);
        addTexerVert(right, top, u1, v0, cr, cg, cb);
        addTexerVert(right, bottom, u1, v1, cr, cg, cb);
        addTexerVert(left, top, u0, v0, cr, cg, cb);
        addTexerVert(right, bottom, u1, v1, cr, cg, cb);
        addTexerVert(left, bottom, u0, v1, cr, cg, cb);
    }

    private void addTexerVert(float x, float y, float u, float v,
                              float r, float g, float b) {
        texerData[texerFloats++] = x;
        texerData[texerFloats++] = y;
        texerData[texerFloats++] = u;
        texerData[texerFloats++] = v;
        texerData[texerFloats++] = r;
        texerData[texerFloats++] = g;
        texerData[texerFloats++] = b;
    }

    private static int texerColorComponent(float v) {
        int c = Math.round(255f * v);
        return c < 0 ? 0 : Math.min(c, 255);
    }

    // ---- Clear (adds a colour to every pixel) ----

    private void drawClear() {
        int r = (CLEAR_COLOR >> 16) & 0xFF;
        int g = (CLEAR_COLOR >> 8) & 0xFF;
        int b = CLEAR_COLOR & 0xFF;
        lineData[0] = 0;
        lineData[1] = 0;
        lineData[2] = r / 255f;
        lineData[3] = g / 255f;
        lineData[4] = b / 255f;
        lineData[5] = SRC_W;
        lineData[6] = 0;
        lineData[7] = r / 255f;
        lineData[8] = g / 255f;
        lineData[9] = b / 255f;
        lineData[10] = 0;
        lineData[11] = SRC_H;
        lineData[12] = r / 255f;
        lineData[13] = g / 255f;
        lineData[14] = b / 255f;
        lineData[15] = SRC_W;
        lineData[16] = 0;
        lineData[17] = r / 255f;
        lineData[18] = g / 255f;
        lineData[19] = b / 255f;
        lineData[20] = SRC_W;
        lineData[21] = SRC_H;
        lineData[22] = r / 255f;
        lineData[23] = g / 255f;
        lineData[24] = b / 255f;
        lineData[25] = 0;
        lineData[26] = SRC_H;
        lineData[27] = r / 255f;
        lineData[28] = g / 255f;
        lineData[29] = b / 255f;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[0]);
        GLES20.glViewport(0, 0, SRC_W, SRC_H);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glUseProgram(lineProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo[0]);
        lineUpload.clear();
        lineUpload.put(lineData, 0, 30).flip();
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, 30 * 4, lineUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(linePosition);
        GLES20.glEnableVertexAttribArray(lineColor);
        GLES20.glVertexAttribPointer(linePosition, 2, GLES20.GL_FLOAT, false, 20, 0);
        GLES20.glVertexAttribPointer(lineColor, 3, GLES20.GL_FLOAT, false, 20, 8);
        GLES20.glUniform2f(lineResolution, SRC_W, SRC_H);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(linePosition);
        GLES20.glDisableVertexAttribArray(lineColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    // ---- texer image ----

    private void loadTexerTexture() {
        byte[] bytes = null;
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(TEXER_BMP)) {
            if (in != null) {
                java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
                byte[] chunk = new byte[8192];
                int read;
                while ((read = in.read(chunk)) > 0) {
                    out.write(chunk, 0, read);
                }
                bytes = out.toByteArray();
            }
        } catch (Exception e) {
            bytes = null;
        }
        int[][] decoded = bytes != null ? AvsCpu.decodeBmp(bytes) : null;
        if (Boolean.getBoolean("seismo.debug")) {
            int mx = 0;
            long sum = 0;
            for (int p : decoded[1]) {
                mx = Math.max(mx, Math.max((p >> 16) & 0xFF,
                        Math.max((p >> 8) & 0xFF, p & 0xFF)));
                sum += ((p >> 16) & 0xFF) + ((p >> 8) & 0xFF) + (p & 0xFF);
            }
            System.out.println("seismo texer " + decoded[0][0] + "x" + decoded[0][1]
                    + " max=" + mx + " mean=" + (sum / (3.0 * decoded[1].length)));
        }
        if (decoded == null) {
            return;
        }
        texerW = decoded[0][0];
        texerH = decoded[0][1];
        int[] pixels = decoded[1];
        ByteBuffer data = ByteBuffer.allocateDirect(texerW * texerH * 4);
        for (int y = 0; y < texerH; y++) {
            for (int x = 0; x < texerW; x++) {
                int p = pixels[y * texerW + x];
                data.put((byte) ((p >> 16) & 0xFF));
                data.put((byte) ((p >> 8) & 0xFF));
                data.put((byte) (p & 0xFF));
                data.put((byte) 0xFF);
            }
        }
        data.flip();
        GLES20.glGenTextures(1, texerTex, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texerTex[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, texerW, texerH, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, data);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    // ---- helpers ----

    private void addLineVert(int x, int y, int r, int g, int b) {
        lineData[lineFloats++] = x;
        lineData[lineFloats++] = y;
        lineData[lineFloats++] = r / 255f;
        lineData[lineFloats++] = g / 255f;
        lineData[lineFloats++] = b / 255f;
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
        GLES20.glGenTextures(1, frameTex, 0);
        GLES20.glGenFramebuffers(1, frameFbo, 0);
        GLES20.glGenBuffers(1, lineVbo, 0);
        GLES20.glGenBuffers(1, texerVbo, 0);
        SpectrumRenderer.setupFeedbackTarget(frameFbo[0], frameTex[0], SRC_W, SRC_H);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, frameFbo[0]);
        if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER)
                != GLES20.GL_FRAMEBUFFER_COMPLETE) {
            return false;
        }
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        targetsReady = true;
        return true;
    }
}
