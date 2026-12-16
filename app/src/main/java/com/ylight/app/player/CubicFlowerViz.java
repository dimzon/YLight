package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.util.Random;

/** The fountain texture and rotating cube projection of UnConeD's Cubic Flower. */
final class CubicFlowerViz {
    private static final int SOURCE_WIDTH = AvsEngine.WIDTH;
    private static final int SOURCE_HEIGHT = AvsEngine.HEIGHT;
    private static final int WAVE_SAMPLES = 576;
    private static final float FRAME_SECONDS = 1f / 60f;

    // Keep the fountain in its own persistent buffer. Its polar movement
    // samples the previous source, with the new dots added before blending.
    static final String SOURCE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv; uniform sampler2D uPrevious,uWave;\n"
            + "uniform vec4 uFountain; uniform float uBeat;\n"
            + "const vec2 size=vec2(320.0,200.0);\n"
            + "vec3 dots(vec2 uv){\n"
            + " vec2 pixel=vec2(uv.x,1.0-uv.y)*size;\n"
            + " float i=clamp(floor((199.0-pixel.y)*48.0/140.0+0.5),0.0,47.0);\n"
            + " float f=i/48.0;\n"
            + " float wave=texture2D(uWave,vec2(f,0.5)).r;\n"
            + " float x=160.0+cos(uFountain.x+f*6.2831853)*(10356.0/32.0)*(20.0+wave*120.0);\n"
            + " float y=199.0-f*140.0;\n"
            + " vec3 c;\n"
            + " if(f<0.2) c=vec3(0,20,0); else if(f<0.4) c=vec3(19,0,96);\n"
            + " else if(f<0.6) c=vec3(34,0,43); else if(f<0.8) c=vec3(30,20,0);\n"
            + " else c=vec3(0,13,64);\n"
            + " return c*(1.0-step(0.5,max(abs(pixel.x-floor(x+0.5)-0.5),"
            + "abs(pixel.y-floor(y+0.5)-0.5))))/255.0;\n"
            + "}\n"
            + "vec3 source(vec2 uv){\n"
            + " vec3 old=texture2D(uPrevious,uv).rgb;\n"
            + " old=mix(old,(old+vec3(6,47,40)/255.0)*0.5,uBeat);\n"
            + " return min(vec3(1.0),old+dots(uv));\n"
            + "}\n"
            + "vec2 swirl(vec2 uv){\n"
            + " vec2 q=(uv-0.5)*vec2(320.0,-200.0);\n"
            + " float r=atan(q.y,q.x)+1.5707963;\n"
            + " float d=length(q)+length(size)*0.025*cos(r*uFountain.y+uFountain.z);\n"
            + " r+=uFountain.w-1.5707963;\n"
            + " return clamp(0.5+vec2(cos(r),-sin(r))*d/size,vec2(0.0),1.0-1.0/size);\n"
            + "}\n"
            + "void main(){\n"
            + " vec2 uv=vUv+vec2(-0.5,0.5)/size;\n"
            + " vec2 cell=uv*16.0, base=floor(cell)/16.0, f=fract(cell);\n"
            + " const float s=1.0/16.0;\n"
            + " vec2 a=mix(swirl(base),swirl(base+vec2(s,0.0)),f.x);\n"
            + " vec2 b=mix(swirl(base+vec2(0.0,s)),swirl(base+vec2(s)),f.x);\n"
            + " vec2 mapped=mix(a,b,f.y)+vec2(0.5,-0.5)/size;\n"
            + " gl_FragColor=vec4(mix(source(vUv),source(mapped),0.5),1.0);\n"
            + "}\n";

    // Movement first stretches the middle scanline across the frame. The
    // rotating cube then maps the fountain onto it, with distance-based fog.
    static final String FLOWER_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv; uniform sampler2D uSource;\n"
            + "uniform vec3 uCos,uSin,uColorPhase; uniform vec2 uResolution;\n"
            + "uniform float uFlash;\n"
            + "vec3 surface(vec2 uv){\n"
            + " vec2 p=(uv-0.5)*vec2(uResolution.x,-uResolution.y);\n"
            + " p*=2.0/length(uResolution);\n"
            + " p=vec2(-p.y,p.x);\n"
            + " vec2 a=vec2(p.x*uCos.z-p.y*uSin.z,p.x*uSin.z+p.y*uCos.z);\n"
            + " vec2 b=vec2(a.y*uCos.x-0.4*uSin.x,a.y*uSin.x+0.4*uCos.x);\n"
            + " vec3 d=vec3(a.x*uCos.y-b.y*uSin.y,b.x,a.x*uSin.y+b.y*uCos.y);\n"
            + " vec3 absD=abs(d);\n"
            + " float m=max(absD.x,max(absD.y,absD.z));\n"
            + " vec3 hit=d/m;\n"
            + " float x=abs(m-absD.y)<0.00001 ? -hit.x : -hit.y;\n"
            + " float y=abs(m-absD.z)<0.00001 ? hit.x : hit.z;\n"
            + " float radius=max(length(hit.xy),max(length(hit.xz),length(hit.yz)));\n"
            // The fog hides the UV discontinuity between faces. Evaluate it per
            // pixel with a soft falloff instead of interpolating the AVS grid.
            + " float fog=1.0-smoothstep(1.10,1.37,radius);\n"
            + " return vec3(x*0.5+0.5,0.5-y*0.5,fog);\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 line=0.5+0.5*sin(uColorPhase+vUv.x*2.0)+uFlash;\n"
            + " line.b+=max(0.0,1.0-dot(line,vec3(1.0)));\n"
            + " vec3 base=clamp(line,0.0,1.0);\n"
            + " vec3 mapped=surface(vUv);\n"
            + " vec2 p=fract(mapped.xy+vec2(0.5/320.0,-0.5/200.0));\n"
            + " vec3 flower=texture2D(uSource,p).rgb;\n"
            + " gl_FragColor=vec4(mix(base,flower,mapped.z),1.0);\n"
            + "}\n";

    private final int[] textures = new int[3];
    private final int[] framebuffers = new int[3];
    private final int[] waveTexture = new int[1];
    private final ByteBuffer waveform = ByteBuffer.allocateDirect(WAVE_SAMPLES * 4);
    private final Random fountainRandom = new Random(1234);
    private final Random colorRandom = new Random(1234);
    private final Random rotationRandom = new Random(1234);
    private int sourceProgram, flowerProgram;
    private int sourcePosition, sourceUv, sourcePrevious, sourceWave, sourceFountain, sourceBeat;
    private int flowerPosition, flowerUv, flowerSource, flowerCos, flowerSin;
    private int flowerColorPhase, flowerResolution, flowerFlash;
    private int width, height, head;
    private float fountainAngle, petals, swirlAngle, swirlStep;
    private float elapsed, colorTime, flash, red, green = 2f, blue = 4f;
    private float angleX, angleY, angleZ, velocityY, velocityZ, turnY, turnZ;
    private float accumulator;
    private boolean pendingBeat;
    private long lastFrameNs, lastBeatMs;

    void init(int source, int flower) {
        sourceProgram = source;
        flowerProgram = flower;
        textures[0] = 0;
        width = height = head = 0;
        lastFrameNs = 0;
        if (!isReady()) {
            return;
        }
        sourcePosition = GLES20.glGetAttribLocation(source, "aPos");
        sourceUv = GLES20.glGetAttribLocation(source, "aUv");
        sourcePrevious = GLES20.glGetUniformLocation(source, "uPrevious");
        sourceWave = GLES20.glGetUniformLocation(source, "uWave");
        sourceFountain = GLES20.glGetUniformLocation(source, "uFountain");
        sourceBeat = GLES20.glGetUniformLocation(source, "uBeat");
        flowerPosition = GLES20.glGetAttribLocation(flower, "aPos");
        flowerUv = GLES20.glGetAttribLocation(flower, "aUv");
        flowerSource = GLES20.glGetUniformLocation(flower, "uSource");
        flowerCos = GLES20.glGetUniformLocation(flower, "uCos");
        flowerSin = GLES20.glGetUniformLocation(flower, "uSin");
        flowerColorPhase = GLES20.glGetUniformLocation(flower, "uColorPhase");
        flowerResolution = GLES20.glGetUniformLocation(flower, "uResolution");
        flowerFlash = GLES20.glGetUniformLocation(flower, "uFlash");
    }

    boolean isReady() {
        return sourceProgram != 0 && flowerProgram != 0;
    }

    int draw(int quad, int w, int h, int destination, float[] wave, long beatMs) {
        long now = System.nanoTime();
        float dt = (now - lastFrameNs) * 1e-9f;
        lastFrameNs = now;
        pendingBeat |= beatMs != lastBeatMs && now / 1_000_000L - beatMs < 120;
        lastBeatMs = beatMs;
        if (dt > 0.25f || w != width || h != height) {
            accumulator = FRAME_SECONDS;
        } else {
            accumulator += dt;
        }
        int texture = textures[2];
        for (int step = 0; accumulator >= FRAME_SECONDS && step < 4; step++) {
            accumulator -= FRAME_SECONDS;
            texture = drawFrame(quad, w, h, destination, wave, FRAME_SECONDS, pendingBeat);
            pendingBeat = false;
        }
        accumulator = Math.min(accumulator, FRAME_SECONDS);
        return texture;
    }

    private int drawFrame(int quad, int w, int h, int destination, float[] wave,
                          float dt, boolean beat) {
        if (!ensureTargets(w, h)) {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, destination);
            GLES20.glViewport(0, 0, w, h);
            return 0;
        }
        advance(dt / FRAME_SECONDS, beat);
        uploadWave(wave);
        int next = 1 - head;
        GLES20.glDisable(GLES20.GL_BLEND);

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[next]);
        GLES20.glViewport(0, 0, SOURCE_WIDTH, SOURCE_HEIGHT);
        GLES20.glUseProgram(sourceProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[head]);
        GLES20.glUniform1i(sourcePrevious, 0);
        GLES20.glUniform1i(sourceWave, 1);
        GLES20.glUniform4f(sourceFountain, fountainAngle, petals, swirlAngle, swirlStep);
        GLES20.glUniform1f(sourceBeat, beat ? 1f : 0f);
        drawQuad(quad, sourcePosition, sourceUv);

        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[2]);
        GLES20.glViewport(0, 0, w, h);
        GLES20.glUseProgram(flowerProgram);
        bindTexture(GLES20.GL_TEXTURE0, textures[next]);
        GLES20.glUniform1i(flowerSource, 0);
        GLES20.glUniform3f(flowerCos, cos(angleX), cos(angleY), cos(angleZ));
        GLES20.glUniform3f(flowerSin, sin(angleX), sin(angleY), sin(angleZ));
        GLES20.glUniform3f(flowerColorPhase, colorTime + red, colorTime + green, colorTime + blue);
        GLES20.glUniform2f(flowerResolution, w, h);
        GLES20.glUniform1f(flowerFlash, flash);
        drawQuad(quad, flowerPosition, flowerUv);
        bindTexture(GLES20.GL_TEXTURE1, 0);
        bindTexture(GLES20.GL_TEXTURE0, 0);
        head = next;
        return textures[2];
    }

    private void advance(float frames, boolean beat) {
        fountainAngle += frames * (float) Math.toRadians(17f / 5f);
        swirlAngle += swirlStep * frames;
        swirlStep *= (float) Math.pow(0.25, frames);
        colorTime -= 0.05f * frames;
        flash *= (float) Math.pow(0.7, frames);
        elapsed += 0.3f * frames;
        angleX -= frames * 0.02f * cos(elapsed / 11f) * cos(elapsed / 20f)
                * sin(sin(elapsed / 9f));
        angleY += frames * (velocityY + 0.02f * sin(elapsed / 10f) * cos(elapsed / 22f)
                * sin(cos(elapsed / 31f)));
        angleZ += frames * (velocityZ + 0.02f * sin(elapsed / 12f) * cos(elapsed / 23f)
                * sin(cos(elapsed / 11f)));
        float drift = (float) Math.pow(0.75, frames);
        velocityY = velocityY * drift + turnY * (1f - drift);
        velocityZ = velocityZ * drift + turnZ * (1f - drift);
        if (beat) {
            swirlStep = fountainRandom.nextFloat() * 0.6f - 0.3f;
            petals = fountainRandom.nextFloat() * 4f + 3f;
            red = colorRandom.nextFloat() * 6.28f;
            green = colorRandom.nextFloat() * 6.28f;
            blue = colorRandom.nextFloat() * 6.28f;
            flash = 1f;
            rotationRandom.nextFloat(); // The X kick multiplies sign(-rxt), which stays zero.
            turnY = rotationRandom.nextFloat() * 0.25f - 0.1f;
            turnZ = rotationRandom.nextFloat() * 0.25f - 0.1f;
        }
    }

    private void uploadWave(float[] wave) {
        waveform.clear();
        for (int i = 0; i < WAVE_SAMPLES; i++) {
            float value = Math.abs(wave[i * wave.length / WAVE_SAMPLES]);
            waveform.put((byte) Math.min(255, Math.round(value * 255f)))
                    .put((byte) 0).put((byte) 0).put((byte) 255);
        }
        waveform.flip();
        bindTexture(GLES20.GL_TEXTURE1, waveTexture[0]);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, WAVE_SAMPLES, 1,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, waveform);
    }

    private boolean ensureTargets(int w, int h) {
        if (w == width && h == height) {
            return true;
        }
        if (textures[0] == 0) {
            GLES20.glGenTextures(textures.length, textures, 0);
            GLES20.glGenFramebuffers(framebuffers.length, framebuffers, 0);
            GLES20.glGenTextures(1, waveTexture, 0);
            bindTexture(GLES20.GL_TEXTURE0, waveTexture[0]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, WAVE_SAMPLES, 1,
                    0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
        }
        width = height = 0;
        GLES20.glClearColor(0f, 0f, 0f, 1f);
        for (int i = 0; i < textures.length; i++) {
            SpectrumRenderer.setupFeedbackTarget(framebuffers[i], textures[i],
                    i < 2 ? SOURCE_WIDTH : w, i < 2 ? SOURCE_HEIGHT : h);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffers[i]);
            if (GLES20.glCheckFramebufferStatus(GLES20.GL_FRAMEBUFFER) != GLES20.GL_FRAMEBUFFER_COMPLETE) {
                return false;
            }
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }
        width = w;
        height = h;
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

    private static float sin(float x) { return (float) Math.sin(x); }
    private static float cos(float x) { return (float) Math.cos(x); }
}
