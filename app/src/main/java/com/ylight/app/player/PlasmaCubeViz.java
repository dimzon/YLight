package com.ylight.app.player;

import android.opengl.GLES20;

/**
 * Rotating cube with face-local plasma textures and a beat-cycled
 * color table. Its motion follows the fUk "cube" AVS preset: each
 * beat installs angular velocities sampled from three waveform
 * positions (getosc 0/.5/1 divided by five), and a saturating beat
 * counter (bea) that decays every frame breathes the box extents.
 */
final class PlasmaCubeViz {

    // Intersect a ray with a box in object space. Its hit point gives both
    // the surface normal and face UVs, without needing a depth buffer.
    static final String FRAGMENT_SHADER =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uAspect;\n"
                    + "uniform vec3 uAngles;\n"
                    + "uniform vec4 uAudio;\n" // bass, mid, treble, beat
                    + "uniform vec2 uPlasma;\n" // time, palette offset
                    + "uniform float uBea;\n"
                    + "uniform sampler2D uPalette;\n"
                    + "vec2 rotate(vec2 p,float a){\n"
                    + " float c=cos(a), s=sin(a);\n"
                    + " return vec2(c*p.x-s*p.y,s*p.x+c*p.y);\n"
                    + "}\n"
                    + "vec3 toObject(vec3 p){\n"
                    + " p.xy=rotate(p.xy,uAngles.z);\n"
                    + " p.yz=rotate(p.yz,uAngles.y);\n"
                    + " p.xz=rotate(p.xz,uAngles.x);\n"
                    + " return p;\n"
                    + "}\n"
                    + "void main(){\n"
                    + " vec2 q=(vUv*2.0-1.0)*vec2(max(1.0,uAspect),max(1.0,1.0/uAspect));\n"
                    + " vec3 ro=toObject(vec3(0.0,0.0,5.1-0.65*uAudio.x-0.28*uAudio.w));\n"
                    + " vec3 rd=toObject(vec3(q*0.58,-1.0));\n"
                    + " vec3 inv=mix(vec3(-1.0),vec3(1.0),step(vec3(0.0),rd))"
                    + "/max(abs(rd),vec3(0.00001));\n"
                    + " vec3 ext=vec3(1.0)+uBea*vec3("
                    + "sin(uPlasma.x*2.1),sin(uPlasma.x*1.7+2.1),"
                    + "sin(uPlasma.x*2.6+4.2))*0.012;\n"
                    + " vec3 a=(-ext-ro)*inv, b=(ext-ro)*inv;\n"
                    + " vec3 lo=min(a,b), hi=max(a,b);\n"
                    + " float t=max(lo.x,max(lo.y,lo.z));\n"
                    + " if(t>min(hi.x,min(hi.y,hi.z))){\n"
                    + "  float halo=exp(-dot(q,q)*2.5);\n"
                    + "  gl_FragColor=vec4(vec3(0.007,0.009,0.023)+halo*vec3(0.035,0.05,0.10),1.0);\n"
                    + "  return;\n"
                    + " }\n"
                    + " vec3 p=ro+t*rd;\n"
                    + " vec3 n; vec2 uv; float face;\n"
                    + " if(lo.x>=lo.y && lo.x>=lo.z){\n"
                    + "  n=vec3(-sign(rd.x),0.0,0.0); uv=p.zy; face=0.2*n.x;\n"
                    + " } else if(lo.y>=lo.z){\n"
                    + "  n=vec3(0.0,-sign(rd.y),0.0); uv=p.xz; face=0.4+0.2*n.y;\n"
                    + " } else {\n"
                    + "  n=vec3(0.0,0.0,-sign(rd.z)); uv=p.xy; face=0.8+0.2*n.z;\n"
                    + " }\n"
                    + " float border=1.0-max(abs(uv.x),abs(uv.y));\n"
                    + " vec2 s=rotate(uv,face*5.0+0.26*sin(uPlasma.x*0.45));\n"
                    + " float w=uPlasma.x+face*4.0;\n"
                    + " float v=sin(s.x*(3.3+2.5*uAudio.y)+w)"
                    + "+sin(s.y*(4.4+2.5*uAudio.z)-w*1.1)"
                    + "+sin(length(s-vec2(cos(w*0.8),sin(w*0.7))*0.5)*7.0-w*1.8);\n"
                    + " float index=mod(floor(fract(0.5+v*0.155+face)*256.0)+uPlasma.y,256.0);\n"
                    + " vec3 ink=texture2D(uPalette,vec2((index+0.5)/256.0,0.5)).rgb;\n"
                    + " vec3 light=toObject(normalize(vec3(-0.45,0.8,1.0)));\n"
                    + " float lit=0.46+0.54*max(dot(n,light),0.0);\n"
                    + " vec3 col=ink*(0.78+0.28*uAudio.w)*lit;\n"
                    + " col+=vec3(0.2,0.43,0.73)*exp(-border*18.0)*(0.35+0.55*uAudio.w);\n"
                    + " vec3 metal=vec3(0.20,0.35,0.56)*(lit+uAudio.w);\n"
                    + " col=mix(col,metal,1.0-smoothstep(0.032,0.062,border));\n"
                    + " col+=vec3(0.68,0.85,1.0)*(1.0-smoothstep(0.004,0.019,border))*lit;\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";

    private int program;
    private int positionLoc;
    private int uvLoc;
    private int aspectLoc;
    private int anglesLoc;
    private int audioLoc;
    private int plasmaLoc;
    private int paletteLoc;
    private int beaLoc;
    private long lastFrameNs;
    private long lastBeatMs = Long.MIN_VALUE;
    private int paletteShift;
    private float angleX;
    private float angleY;
    private float angleZ;
    private float velX;
    private float velY;
    private float velZ;
    private float bea;
    private float time;

    void init(int program) {
        this.program = program;
        if (program == 0) {
            return;
        }
        positionLoc = GLES20.glGetAttribLocation(program, "aPos");
        uvLoc = GLES20.glGetAttribLocation(program, "aUv");
        aspectLoc = GLES20.glGetUniformLocation(program, "uAspect");
        anglesLoc = GLES20.glGetUniformLocation(program, "uAngles");
        audioLoc = GLES20.glGetUniformLocation(program, "uAudio");
        plasmaLoc = GLES20.glGetUniformLocation(program, "uPlasma");
        beaLoc = GLES20.glGetUniformLocation(program, "uBea");
        paletteLoc = GLES20.glGetUniformLocation(program, "uPalette");
    }

    boolean isReady() {
        return program != 0;
    }

    void draw(int quadVbo, int width, int height, Palette256 palette,
              float[] spectrum, float[] wave, float beatPulse, long beatMs) {
        long nowNs = System.nanoTime();
        float elapsed = (nowNs - lastFrameNs) * 1.0e-9f;
        float dt = lastFrameNs == 0 || elapsed > 0.25f ? 0.016f : elapsed;
        lastFrameNs = nowNs;
        if (beatMs != lastBeatMs && nowNs / 1_000_000L - beatMs <= 100) {
            paletteShift = (paletteShift + 16) & 255;
            // fUk cube beat code: counter saturates upward, and the
            // three angular velocities are re-rolled from raw samples
            // at the start, middle and end of the oscilloscope buffer.
            bea = Math.min(bea + 9f, 15f);
            velX = osc(wave, 0f) / 5f * 60f;
            velY = osc(wave, 0.5f) / 5f * 60f;
            velZ = osc(wave, 1f) / 5f * 60f;
        }
        lastBeatMs = beatMs;
        bea = Math.max(0f, bea - dt * 24f);
        angleX += velX * dt;
        angleY += velY * dt;
        angleZ += velZ * dt;

        float bass = mean(spectrum, 0, 6);
        float mid = mean(spectrum, 14, 38);
        float treble = mean(spectrum, 38, spectrum.length);
        time += dt * (0.75f + 1.6f * bass);

        GLES20.glUseProgram(program);
        palette.bind(GLES20.GL_TEXTURE1);
        GLES20.glUniform1i(paletteLoc, 1);
        GLES20.glUniform1f(aspectLoc, (float) width / height);
        GLES20.glUniform3f(anglesLoc, angleX, angleY, angleZ);
        GLES20.glUniform4f(audioLoc, bass, mid, treble, beatPulse);
        GLES20.glUniform2f(plasmaLoc, time, paletteShift);
        GLES20.glUniform1f(beaLoc, bea);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quadVbo);
        GLES20.glEnableVertexAttribArray(positionLoc);
        GLES20.glEnableVertexAttribArray(uvLoc);
        GLES20.glVertexAttribPointer(positionLoc, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(uvLoc, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(positionLoc);
        GLES20.glDisableVertexAttribArray(uvLoc);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        palette.unbind(GLES20.GL_TEXTURE1);
    }

    private static float osc(float[] wave, float position) {
        if (wave == null || wave.length == 0) {
            return 0f;
        }
        int index = Math.round(Math.max(0f, Math.min(1f, position))
                * (wave.length - 1));
        return Math.max(-1f, Math.min(1f, wave[index]));
    }

    private static float mean(float[] spectrum, int start, int end) {
        float sum = 0f;
        for (int i = start; i < end; i++) {
            sum += spectrum[i];
        }
        return sum / (end - start);
    }
}
