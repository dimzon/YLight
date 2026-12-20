package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Random;

/** GPU render of the audio texture, cylinder walls and scopes in UnConeD's Containment. */
final class ContainmentViz {
    // Paint the four scopes into a persistent texture. Fade and blur it before
    // adding each new pair of scan lines and the two broken vertical lines.
    static final String INK_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv; uniform sampler2D uPrevious;\n"
            + "uniform sampler2D uWave; uniform vec2 uPixel,uScan; uniform float uColumn;\n"
            + "vec3 fade(vec2 p){\n"
            + " vec3 c=texture2D(uPrevious,p).rgb*255.0;\n"
            + " return floor(mix(c,vec3(0.0,3.0,47.0),4.0/256.0)+0.5)/255.0;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 ink=(fade(vUv)*4.0+fade(vUv+vec2(uPixel.x,0.0))"
            + "+fade(vUv-vec2(uPixel.x,0.0))+fade(vUv+vec2(0.0,uPixel.y))"
            + "+fade(vUv-vec2(0.0,uPixel.y)))*0.125;\n"
            + " ink=floor(ink*255.0+0.001)/255.0;\n"
            + " float scan=texture2D(uWave,vec2(1.0,0.5)).r*2.0;\n"
            + " float row=floor((1.0-vUv.y)/uPixel.y);\n"
            + " float height=1.0/uPixel.y;\n"
            + " ink+=step(abs(row-uScan.x),1.0)*min(vec3(1.0),scan*vec3(149,247,51)/255.0);\n"
            + " ink+=step(abs(row-uScan.y),1.0)*min(vec3(1.0),scan*vec3(249,58,49)/255.0);\n"
            + " row=ceil((row+1.0)*29.0/height)/29.0;\n"
            + " float strength=texture2D(uWave,vec2(row,0.5)).r*3.0+0.2;\n"
            + " float column=1.0-step(0.5,abs(floor(vUv.x/uPixel.x)-uColumn));\n"
            // Both column scopes use additive line mode. Their random streams
            // start with the same seed in the bundled AVS engine.
            + " ink+=column*(vec3(min(strength,1.0))"
            + "+min(vec3(1.0),strength*vec3(0.25,1.0,0.25)));\n"
            + " gl_FragColor=vec4(ink,1.0);\n"
            + "}\n";

    // The original two Dynamic Movements sample the same texture at the
    // near and far intersections. The first replaces by mask, the second adds.
    static final String SCENE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv; uniform sampler2D uInk,uPalette;\n"
            + "uniform vec3 uOffset,uCos,uSin; uniform vec2 uShape;\n"
            + "uniform float uAspect,uTint;\n"
            + "vec3 wallUV(vec3 p){\n"
            + " float x=asin(sin(atan(p.z,p.x)))*0.318*1.5;\n"
            + " return vec3(x*0.5+0.5,1.0-p.y*2.0,clamp(7.0-abs(p.y+0.2)*20.0,0.0,1.0));\n"
            + "}\n"
            + "void project(vec2 uv,out vec3 front,out vec3 back){\n"
            + " vec2 p=vec2(uv.x*2.0-1.0,1.0-uv.y*2.0);\n"
            + " vec3 dir=vec3(p.x/uShape.x,p.y/(uShape.x*uAspect),1.0);\n"
            + " dir.xy=vec2(dir.x*uCos.z+dir.y*uSin.z,dir.y*uCos.z-dir.x*uSin.z);\n"
            + " dir.yz=vec2(dir.y*uCos.x+dir.z*uSin.x,dir.z*uCos.x-dir.y*uSin.x);\n"
            + " dir.xz=vec2(dir.x*uCos.y+dir.z*uSin.y,dir.z*uCos.y-dir.x*uSin.y);\n"
            + " vec3 eye=-uOffset;\n"
            + " float a=max(dot(dir.xz,dir.xz),0.00001);\n"
            + " float b=dot(dir.xz,eye.xz);\n"
            + " float disc=b*b-a*(dot(eye.xz,eye.xz)-0.1);\n"
            + " float delta=sqrt(max(0.0,disc));\n"
            + " float nearT=(-b-delta)/a, farT=(-b+delta)/a;\n"
            + " front=wallUV(eye+dir*nearT); back=wallUV(eye+dir*farT);\n"
            + " front.z*=step(0.00001,disc)*step(0.00001,nearT);\n"
            + " back.z*=step(0.00001,disc)*step(0.00001,farT);\n"
            + "}\n"
            + "void main(){\n"
            + " vec2 p=vec2(vUv.x*2.0-1.0,1.0-vUv.y*2.0);\n"
            + " vec2 q=p*vec2(uAspect,1.0);\n"
            + " vec2 polar=vec2(atan(q.y,q.x)*0.15915+0.75,"
            + "0.5-0.5*length(q)/length(vec2(uAspect,1.0)));\n"
            + " vec3 col=0.25*(texture2D(uInk,vUv).rgb+texture2D(uInk,fract(polar)).rgb);\n"
            // AVS evaluates the two EEL programs on a 26×8 grid, then interpolates
            // both source coordinates and coverage; the soft outline comes from that grid.
            + " vec2 resolution=vec2(25.0,7.0);\n"
            + " vec2 coord=vUv*resolution, origin=floor(coord)/resolution;\n"
            + " vec2 phase=fract(coord), stride=1.0/resolution;\n"
            + " vec3 f00,f10,f01,f11,b00,b10,b01,b11;\n"
            + " project(origin,f00,b00);\n"
            + " project(origin+vec2(stride.x,0.0),f10,b10);\n"
            + " project(origin+vec2(0.0,stride.y),f01,b01);\n"
            + " project(origin+stride,f11,b11);\n"
            + " vec3 front=mix(mix(f00,f10,phase.x),mix(f01,f11,phase.x),phase.y);\n"
            + " vec3 back=mix(mix(b00,b10,phase.x),mix(b01,b11,phase.x),phase.y);\n"
            + " col=mix(col,texture2D(uInk,fract(front.xy)).rgb,front.z);\n"
            + " col+=texture2D(uInk,fract(back.xy)).rgb*back.z;\n"
            + " vec3 tint=texture2D(uPalette,vec2(fract(uShape.y+vUv.y*0.3),0.5)).rgb;\n"
            + " col*=mix(vec3(1.0),0.4+1.2*tint,uTint);\n"
            + " gl_FragColor=vec4(col*2.0,1.0);\n"
            + "}\n";

    static final String SCOPE_VERTEX = "attribute vec2 aPos; attribute vec3 aColor;\n"
            + "varying vec3 vColor;\n"
            + "void main(){ vColor=aColor; gl_Position=vec4(aPos,0.0,1.0); }\n";
    static final String SCOPE_FRAGMENT = "precision mediump float;\n"
            + "varying vec3 vColor;\n"
            + "void main(){ gl_FragColor=vec4(vColor,1.0); }\n";
    static final String COPY_FRAGMENT = "precision mediump float;\n"
            + "varying vec2 vUv; uniform sampler2D uTex;\n"
            + "void main(){ gl_FragColor=vec4(texture2D(uTex,vUv).rgb,1.0); }\n";

    private static final int STRIDE = 5;
    private static final int SPHERE_POINTS = 400;
    private static final int INK_WIDTH = AvsCpu.W;
    private static final int INK_HEIGHT = AvsCpu.H;
    private static final float TAU = (float) (2 * Math.PI);
    private static final float[] RING_Y = {-0.575f, -0.600f, 0.175f, 0.200f};
    private static final float[] RING_RADIUS = {0.31f, 0.33f, 0.31f, 0.33f};
    private static final float[] RING_COS = new float[4 * 15];
    private static final float[] RING_SIN = new float[4 * 15];
    private static final float[] SPHERE_X = new float[SPHERE_POINTS];
    private static final float[] SPHERE_Y = new float[SPHERE_POINTS];
    private static final float[] SPHERE_Z = new float[SPHERE_POINTS];
    private static final float[] SPHERE_INDEX = new float[SPHERE_POINTS];
    static {
        for (int i = 0; i <= 14; i++) {
            float phase = TAU * i / 14f;
            float c = (float) Math.cos(phase);
            float s = (float) Math.sin(phase);
            for (int ring = 0; ring < RING_Y.length; ring++) {
                RING_COS[ring * 15 + i] = c;
                RING_SIN[ring * 15 + i] = s;
            }
        }
        for (int i = 0; i < SPHERE_POINTS; i++) {
            float phase = TAU * 20f * i / (SPHERE_POINTS - 1);
            float px = (float) Math.cos(phase) * (float) Math.sin(phase * 0.03f);
            float py = (float) Math.cos(phase * 0.03f);
            float pz = (float) Math.sin(phase) * (float) Math.sin(phase * 0.03f);
            SPHERE_X[i] = px;
            SPHERE_Y[i] = py;
            SPHERE_Z[i] = pz;
            SPHERE_INDEX[i] = ((px * 10.1f + py * 11.1f + pz * 13.1f) * 100f % 100f) * 0.01f;
        }
    }
    private final FloatBuffer vertices = ByteBuffer.allocateDirect((SPHERE_POINTS + 60)
            * 6 * STRIDE * Float.BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
    private static final int WAVE_SAMPLES = 576;
    private final ByteBuffer waveform = ByteBuffer.allocateDirect(WAVE_SAMPLES * 4);
    private final int[] textures = new int[3];
    private final int[] framebuffers = new int[3];
    private final int[] vbo = new int[1];
    private final int[] waveTexture = new int[1];
    private final int[] sceneTexture = new int[1];
    private final int[] sceneFramebuffer = new int[1];
    private final Random columns = new Random(1234);
    private final Random colors = new Random(1234);
    private final float[] projected = new float[3];
    private int inkProgram, sceneProgram, scopeProgram, copyProgram;
    private int inkPos, inkUv, inkPrevious, inkPixel, inkScan, inkWave, inkColumn;
    private int scenePos, sceneUv, sceneInk, scenePalette, sceneOffset;
    private int sceneCos, sceneSin, sceneAspect, sceneTint, sceneShape;
    private int scopePos, scopeColor;
    private int copyPos, copyUv, copyTex;
    private int width, height, sceneWidth, sceneHeight, head;
    private float aspect, zoom, ox, oy, oz, cx, cy, cz, sx, sy, sz;
    private float time, impulse, hue, scanA, scanB;
    private long lastFrame, lastBeat = Long.MIN_VALUE;

    void init(int ink, int scene, int scope, int copy) {
        inkProgram = ink;
        sceneProgram = scene;
        scopeProgram = scope;
        copyProgram = copy;
        width = height = head = sceneWidth = sceneHeight = 0;
        textures[0] = vbo[0] = waveTexture[0] = 0;
        sceneTexture[0] = sceneFramebuffer[0] = 0;
        lastFrame = 0;
        if (!isReady()) {
            return;
        }
        inkPos = GLES20.glGetAttribLocation(ink, "aPos");
        inkUv = GLES20.glGetAttribLocation(ink, "aUv");
        inkPrevious = GLES20.glGetUniformLocation(ink, "uPrevious");
        inkPixel = GLES20.glGetUniformLocation(ink, "uPixel");
        inkScan = GLES20.glGetUniformLocation(ink, "uScan");
        inkWave = GLES20.glGetUniformLocation(ink, "uWave");
        inkColumn = GLES20.glGetUniformLocation(ink, "uColumn");
        scenePos = GLES20.glGetAttribLocation(scene, "aPos");
        sceneUv = GLES20.glGetAttribLocation(scene, "aUv");
        sceneInk = GLES20.glGetUniformLocation(scene, "uInk");
        scenePalette = GLES20.glGetUniformLocation(scene, "uPalette");
        sceneOffset = GLES20.glGetUniformLocation(scene, "uOffset");
        sceneCos = GLES20.glGetUniformLocation(scene, "uCos");
        sceneSin = GLES20.glGetUniformLocation(scene, "uSin");
        sceneAspect = GLES20.glGetUniformLocation(scene, "uAspect");
        sceneTint = GLES20.glGetUniformLocation(scene, "uTint");
        sceneShape = GLES20.glGetUniformLocation(scene, "uShape");
        scopePos = GLES20.glGetAttribLocation(scope, "aPos");
        scopeColor = GLES20.glGetAttribLocation(scope, "aColor");
        copyPos = GLES20.glGetAttribLocation(copy, "aPos");
        copyUv = GLES20.glGetAttribLocation(copy, "aUv");
        copyTex = GLES20.glGetUniformLocation(copy, "uTex");
    }

    boolean isReady() {
        return inkProgram != 0 && sceneProgram != 0 && scopeProgram != 0
                && copyProgram != 0;
    }

    int draw(int quad, int w, int h, int destination, Palette256 palette,
             boolean anchors, float[] wave, long beat) {
        long now = System.nanoTime();
        float dt = (now - lastFrame) * 1e-9f;
        if (lastFrame == 0 || dt > 0.25f) {
            dt = 1f / 60f;
        }
        lastFrame = now;
        boolean newBeat = beat != lastBeat && now / 1_000_000L - beat < 120;
        lastBeat = beat;
        return drawFrame(quad, w, h, destination, palette, anchors, wave, dt, newBeat);
    }

    private int drawFrame(int quad, int w, int h, int destination, Palette256 palette,
                          boolean anchors, float[] wave, float dt, boolean beat) {
        impulse *= (float) Math.pow(0.9, dt * 60f);
        time += dt * (1.2f + impulse * 6f);
        hue += dt * 0.60f;
        if (beat) {
            impulse = 1f;
            hue = colors.nextFloat() * 6.28f;
        }
        scanA = (scanA + dt * 1.2f) % 1f;
        scanB = (scanB + dt * 1.26f) % 1f;
        aspect = (float) w / h;
        // Keep the projected scene at the same physical pixel scale in
        // portrait and landscape: one world unit spans half the longer side.
        zoom = Math.max(1f, 1f / aspect);
        setCamera();
        if (!ensureTargets(w, h)) {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destination);
            GLES20.glViewport(0, 0, w, h);
            return 0;
        }
        int next = 1 - head;
        GLES20.glDisable(GLES20.GL_BLEND);

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[next]);
        GLES20.glViewport(0, 0, INK_WIDTH, INK_HEIGHT);
        GLES20.glUseProgram(inkProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[head]);
        GLES20.glUniform1i(inkPrevious, 0);
        GLES20.glUniform2f(inkPixel, 1f / INK_WIDTH, 1f / INK_HEIGHT);
        GLES20.glUniform2f(inkScan, (int) (scanA * INK_HEIGHT), (int) (-scanB * INK_HEIGHT));
        uploadWaveform(wave);
        GLES20.glUniform1i(inkWave, 1);
        GLES20.glUniform1f(inkColumn, (int) (columns.nextFloat() * INK_WIDTH));
        for (int point = 0; point < 30; point++) {
            columns.nextFloat();
        }
        drawQuad(quad, inkPos, inkUv);

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, sceneFramebuffer[0]);
        GLES20.glViewport(0, 0, sceneWidth, sceneHeight);
        GLES20.glUseProgram(sceneProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[next]);
        palette.bind(GLES20.GL_TEXTURE1);
        GLES20.glUniform1i(sceneInk, 0);
        GLES20.glUniform1i(scenePalette, 1);
        GLES20.glUniform3f(sceneOffset, ox, oy, oz);
        GLES20.glUniform3f(sceneCos, cx, cy, cz);
        GLES20.glUniform3f(sceneSin, sx, sy, sz);
        GLES20.glUniform1f(sceneAspect, aspect);
        GLES20.glUniform1f(sceneTint, anchors || palette.seed() != 0 ? 1f : 0f);
        GLES20.glUniform2f(sceneShape, zoom, hue / TAU);
        drawQuad(quad, scenePos, sceneUv);
        palette.unbind(GLES20.GL_TEXTURE1);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[2]);
        GLES20.glViewport(0, 0, width, height);
        GLES20.glUseProgram(copyProgram);
        bindTexture(GLES20.GL_TEXTURE0, sceneTexture[0]);
        GLES20.glUniform1i(copyTex, 0);
        drawQuad(quad, copyPos, copyUv);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        drawScopes(wave);
        head = next;
        return textures[2];
    }

    private void uploadWaveform(float[] wave) {
        waveform.clear();
        for (int i = 0; i < WAVE_SAMPLES; i++) {
            int sample = i * wave.length / WAVE_SAMPLES;
            byte level = (byte) Math.min(255, Math.round(Math.abs(wave[sample]) * 255f));
            waveform.put(level).put((byte) 0).put((byte) 0).put((byte) 255);
        }
        waveform.flip();
        bindTexture(GLES20.GL_TEXTURE1, waveTexture[0]);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, WAVE_SAMPLES, 1,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, waveform);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    }

    private void setCamera() {
        ox = cos(time) * cos(time * 0.379f + 1f) * cos(sin(time * 0.141f));
        oy = 0.25f + sin(time * 0.91f) * cos(time * 0.71f) * 0.25f;
        oz = sin(time) * cos(time * 0.41f) * sin(cos(time * 0.631f));
        float orbit = (float) Math.hypot(ox, oz);
        float scale = 0.7f + 0.4f / Math.max(0.001f, orbit);
        ox *= scale;
        oz *= scale;
        float rx = (float) Math.atan2(oy - 0.2f, Math.hypot(ox, oz));
        float ry = (float) Math.atan2(ox, oz);
        float rz = -sin(time * 0.14f) * cos(time * 0.471f) * 0.5f;
        cx = cos(rx); cy = cos(ry); cz = cos(rz);
        sx = sin(rx); sy = sin(ry); sz = sin(rz);
    }

    private void drawScopes(float[] wave) {
        vertices.clear();
        for (int ring = 0; ring < RING_Y.length; ring++) {
            float radius = RING_RADIUS[ring];
            int base = ring * 15;
            for (int i = 0; i <= 14; i++) {
                float lastX = projected[0], lastY = projected[1], lastZ = projected[2];
                project(RING_COS[base + i] * radius, RING_Y[ring], RING_SIN[base + i] * radius);
                if (i > 0 && lastZ > 0.01f && projected[2] > 0.01f) {
                    float light = 0.60f / projected[2] - 0.5f;
                    segment(lastX, lastY, light, light, light, 2f);
                }
            }
        }
        float tint0 = scopeTint(hue);
        float tint1 = scopeTint(hue + 2.09f);
        float tint2 = scopeTint(hue + 4.18f);
        for (int i = 0; i < SPHERE_POINTS; i++) {
            float px = SPHERE_X[i];
            float py = SPHERE_Y[i];
            float pz = SPHERE_Z[i];
            float radius = 0.1f + 0.4f * Math.abs(waveAt(wave, SPHERE_INDEX[i]));
            float lastX = projected[0], lastY = projected[1], lastZ = projected[2];
            project(px * radius, py * radius - 0.2f, pz * radius);
            if (i > 0 && lastZ > 0.01f && projected[2] > 0.01f) {
                float light = (0.20f / projected[2] + impulse * impulse * 0.3f + 0.1f)
                        * ((i & 1) == 0 ? 1f : 0.25f);
                segment(lastX, lastY, light * tint0,
                        light * tint1, light * tint2, 1f);
            }
        }
        int count = vertices.position() / STRIDE;
        vertices.flip();
        GLES20.glUseProgram(scopeProgram);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo[0]);
        GLES20.glBufferSubData(GLES20.GL_ARRAY_BUFFER, 0,
                vertices.remaining() * Float.BYTES, vertices);
        GLES20.glEnableVertexAttribArray(scopePos);
        GLES20.glEnableVertexAttribArray(scopeColor);
        GLES20.glVertexAttribPointer(scopePos, 2, GLES20.GL_FLOAT, false, STRIDE * 4, 0);
        GLES20.glVertexAttribPointer(scopeColor, 3, GLES20.GL_FLOAT, false, STRIDE * 4, 8);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, count);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glDisableVertexAttribArray(scopePos);
        GLES20.glDisableVertexAttribArray(scopeColor);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    private void project(float x, float y, float z) {
        x += ox;
        y += oy;
        z += oz;
        float x1 = x * cy - z * sy;
        float z1 = x * sy + z * cy;
        float y2 = y * cx - z1 * sx;
        float depth = y * sx + z1 * cx;
        float perspective = zoom / Math.max(0.01f, depth);
        projected[0] = (x1 * cz - y2 * sz) * perspective;
        projected[1] = -(x1 * sz + y2 * cz) * perspective * aspect;
        projected[2] = depth;
    }

    private void segment(float x, float y, float r, float g, float b, float pixels) {
        float dx = projected[0] - x;
        float dy = projected[1] - y;
        double lx = dx * width;
        double ly = dy * height;
        float length = (float) Math.sqrt(lx * lx + ly * ly);
        if (length < 0.0001f || Math.max(r, Math.max(g, b)) <= 0f) {
            return;
        }
        float nx = -dy * height / length * pixels / width;
        float ny = dx * width / length * pixels / height;
        vertex(x + nx, y + ny, r, g, b);
        vertex(x - nx, y - ny, r, g, b);
        vertex(projected[0] + nx, projected[1] + ny, r, g, b);
        vertex(projected[0] + nx, projected[1] + ny, r, g, b);
        vertex(x - nx, y - ny, r, g, b);
        vertex(projected[0] - nx, projected[1] - ny, r, g, b);
    }

    private void vertex(float x, float y, float r, float g, float b) {
        vertices.put(x).put(y).put(r).put(g).put(b);
    }

    private boolean ensureTargets(int w, int h) {
        if (width == w && height == h) {
            return true;
        }
        // Render the projection/warp scene at reduced resolution: it only
        // samples the 320x200 ink texture and is upscaled before the vector
        // scopes are drawn, which stay at full view resolution.
        int sw = Math.max(1, Math.round(w / 4f));
        int sh = Math.max(1, Math.round(h / 4f));
        if (sw < INK_WIDTH || sh < INK_HEIGHT) {
            float s = Math.min(1f, Math.max(INK_WIDTH / (float) w,
                    INK_HEIGHT / (float) h));
            sw = Math.max(1, Math.round(w * s));
            sh = Math.max(1, Math.round(h * s));
        }
        if (textures[0] == 0) {
            GLES20.glGenTextures(textures.length, textures, 0);
            GLES20.glGenFramebuffers(framebuffers.length, framebuffers, 0);
            GLES20.glGenTextures(1, waveTexture, 0);
            GLES20.glGenTextures(1, sceneTexture, 0);
            GLES20.glGenFramebuffers(1, sceneFramebuffer, 0);
            bindTexture(GLES20.GL_TEXTURE0, waveTexture[0]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, WAVE_SAMPLES, 1, 0,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
            GLES20.glGenBuffers(1, vbo, 0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo[0]);
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, vertices.capacity() * Float.BYTES,
                    null, GLES20.GL_DYNAMIC_DRAW);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        }
        width = height = 0;
        sceneWidth = sceneHeight = 0;
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        for (int i = 0; i < textures.length; i++) {
            // Only the audio texture stays at the AVS resolution: blur and
            // scan widths depend on those pixels. The projection is reduced
            // resolution; the scopes draw into the full-size output texture.
            int targetWidth = i < 2 ? INK_WIDTH : w;
            int targetHeight = i < 2 ? INK_HEIGHT : h;
            bindTexture(GLES20.GL_TEXTURE0, textures[i]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, targetWidth, targetHeight, 0,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[i]);
            GLES20.glFramebufferTexture2D(GLES20.GL_FRAMEBUFFER, GLES20.GL_COLOR_ATTACHMENT0,
                    GLES20.GL_TEXTURE_2D, textures[i], 0);
            if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER) != GLES20.GL_FRAMEBUFFER_COMPLETE) {
                bindTexture(GLES20.GL_TEXTURE0, 0);
                return false;
            }
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }
        bindTexture(GLES20.GL_TEXTURE0, sceneTexture[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, sw, sh, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, sceneFramebuffer[0]);
        GLES20.glFramebufferTexture2D(GLES20.GL_FRAMEBUFFER, GLES20.GL_COLOR_ATTACHMENT0,
                GLES20.GL_TEXTURE_2D, sceneTexture[0], 0);
        if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER) != GLES20.GL_FRAMEBUFFER_COMPLETE) {
            bindTexture(GLES20.GL_TEXTURE0, 0);
            return false;
        }
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        width = w;
        height = h;
        sceneWidth = sw;
        sceneHeight = sh;
        head = 0;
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

    private static float waveAt(float[] wave, float position) {
        int sample = (int) (position * wave.length);
        return wave[Math.max(0, Math.min(wave.length - 1, sample))];
    }

    private static float sin(float value) { return (float) Math.sin(value); }
    private static float cos(float value) { return (float) Math.cos(value); }
    private static float scopeTint(float phase) { return Math.min(1f, 1.2f + sin(phase) * 0.5f); }
}
