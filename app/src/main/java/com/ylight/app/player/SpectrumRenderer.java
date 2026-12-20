package com.ylight.app.player;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import android.util.Log;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * GLES2 renderer for the visualizer views: accent bars (the
 * original mode), spectrum curve, spectrogram, waterfall,
 * oscilloscope and VU meters, with switchable color themes.
 * With transparent=true the clear color has alpha 0 so the
 * artwork underneath shows through (player overlay mode).
 */
public final class SpectrumRenderer implements GLSurfaceView.Renderer {

    // Mode ids live in VizMode (persisted preferences; never renumber).

    public static final String[] CLASSIC_SPEC_STYLE_NAMES = {
            "GRADIENT", "FIRE", "SOLID", "GRADIENT 75", "FIRE 75", "SOLID 75"};
    public static final String[] CLASSIC_SCOPE_STYLE_NAMES = {
            "DOTS", "LINE", "SOLID"};

    // Classic Winamp vis palette (draw.cpp ppal2 / skin viscolor.txt override).
    private static final int[] WINAMP_PALETTE = {
            0x000000, 0x181829, 0xEF3110, 0xCE2910,
            0xD65A00, 0xD66600, 0xD67300, 0xC67B08,
            0xDEA518, 0xD6B521, 0xBDDE29, 0x94DE21,
            0x29CE10, 0x32BE10, 0x39B510, 0x319C08,
            0x299400, 0x188408, 0xFFFFFF, 0xD6D6DE,
            0xB5BDBD, 0xA0AAAF, 0x949CA5, 0x969696};

    // Global palette variants (UI labels), shared by all
    // palette-supporting modes. Indices 0..2 are generated from the
    // current accent color in buildAccentStops() and follow app theme
    // changes automatically; indices 3..8 are the fixed Winamp and
    // extra ramps (gradient stops in buildStops(), plus per-mode
    // coloring branches in drawBars/drawFlame/drawVu via palette + 2).
    public static final String[] PALETTE_NAMES = {
            "ACCENT", "COMPLEMENT", "ANALOGOUS",
            "WINAMP GRADIENT", "WINAMP FIRE", "WINAMP SOLID",
            "VOICEPRINT", "CYAN PINK", "PULSEVIZ", "RANDOM"};

    private static final String VERT =
            "attribute vec2 aPos;\n"
                    + "attribute vec4 aCol;\n"
                    + "attribute vec2 aUv;\n"
                    + "varying vec4 vCol;\n"
                    + "varying vec2 vUv;\n"
                    + "void main(){ vCol=aCol; vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";
    private static final String FRAG =
            "precision mediump float;\n"
                    + "varying vec4 vCol;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uSoft;\n"
                    + "void main(){ vec4 c=vCol;"
                    + " if(uSoft>0.5){ float d=distance(vUv,vec2(0.5));"
                    + " c.a*=1.0-smoothstep(0.05,0.5,d); }"
                    + " gl_FragColor=c; }\n";
    private static final String VERT_TEX =
            "attribute vec2 aPos;\n"
                    + "attribute vec2 aUv;\n"
                    + "varying vec2 vUv;\n"
                    + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";
    private static final String FRAG_TEX =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "uniform float uDim;\n"
                    + "void main(){ gl_FragColor=texture2D(uTex,vUv)*uDim; }\n";
    private static final String FRAG_FB =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "uniform float uAlpha;\n"
                    + "void main(){ vec4 c=texture2D(uTex,vUv);"
                    + " gl_FragColor=vec4(c.rgb,uAlpha); }\n";
    // Aurora curtains: domain-warped FBM (stefanbocane technique),
    // energies from the live bands, shockwave ring on beats.
    private static final String FRAG_AURORA =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uBass;\n"
                    + "uniform float uOverall;\n"
                    + "uniform float uMid;\n"
                    + "uniform float uHigh;\n"
                    + "uniform float uBeat;\n"
                    + "uniform float uRingAge;\n"
                    + "uniform float uRingAmp;\n"
                    + "uniform vec3 uViolet;\n"
                    + "float hash(vec2 p){ return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n"
                    + "float noise(vec2 p){ vec2 i=floor(p); vec2 f=fract(p);"
                    + " f=f*f*(3.0-2.0*f);"
                    + " return mix(mix(hash(i),hash(i+vec2(1.0,0.0)),f.x),"
                    + " mix(hash(i+vec2(0.0,1.0)),hash(i+vec2(1.0,1.0)),f.x),f.y); }\n"
                    + "float fbm(vec2 p){ float v=0.0; float a=0.5;"
                    + " for(int i=0;i<5;i++){ v+=a*noise(p); p*=2.02; a*=0.5; } return v; }\n"
                    + "void main(){\n"
                    + " vec2 uv=vUv;\n"
                    + " vec2 ar=uv; ar.x*=uRes.x/max(uRes.y,1.0);\n"
                    + " vec2 p=ar*2.2;\n"
                    + " float t=uTime*0.08;\n"
                    + " vec2 q=vec2(fbm(p+vec2(0.0,t*0.7)), fbm(p+vec2(5.2,1.3)+t));\n"
                    + " vec2 r=vec2(fbm(p+2.0*q+vec2(1.7,9.2)+0.15*uTime),"
                    + " fbm(p+2.0*q+vec2(8.3,2.8)-0.12*uTime));\n"
                    + " float f=fbm(p+2.5*r);\n"
                    + " float curtain=smoothstep(0.35,0.75,f);\n"
                    + " vec3 col=vec3(0.008,0.02,0.06);\n"
                    + " float band=smoothstep(0.15,0.75,uv.y)*(1.0-smoothstep(0.75,1.0,uv.y));\n"
                    + " col=mix(col, vec3(0.0,0.90,0.62)*0.85,"
                    + " curtain*band*(0.45+0.85*uOverall));\n"
                    + " col=mix(col, uViolet,"
                    + " smoothstep(0.40,0.85,f)*uBass*(0.35+0.65*band));\n"
                    + " float star=step(0.998,hash(floor(ar*220.0)"
                    + "+floor(uTime*2.0)*0.13));\n"
                    + " col+=star*(0.35+0.65*uHigh)*(1.0-smoothstep(0.25,0.65,abs(uv.y-0.78)));\n"
                    + " col+=uBeat*vec3(0.10,0.05,0.16)*curtain;\n"
                    + " vec2 asp=vec2(uRes.x/max(uRes.y,1.0),1.0);\n"
                    + " float dist=distance(uv*asp,vec2(0.5,0.45)*asp);\n"
                    + " float ring=(1.0-smoothstep(0.0,0.03,abs(dist-uRingAge*0.30)))"
                    + " *uRingAmp*max(0.0,1.0-uRingAge*0.4);\n"
                    + " col+=ring*vec3(0.1,0.7,0.65);\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";
    private static final String FRAG_BRIGHT =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "void main(){ vec4 c=texture2D(uTex,vUv);"
                    + " float l=max(c.r,max(c.g,c.b));"
                    + " float k=clamp((l-0.55)*2.2,0.0,1.0);"
                    + " gl_FragColor=vec4(c.rgb*k,1.0); }\n";
    private static final String FRAG_BLUR =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uTex;\n"
                    + "uniform vec2 uDir;\n"
                    + "void main(){\n"
                    + " vec3 col=texture2D(uTex,vUv).rgb*0.227027;\n"
                    + " col+=texture2D(uTex,vUv+uDir*1.3846).rgb*0.316216;\n"
                    + " col+=texture2D(uTex,vUv-uDir*1.3846).rgb*0.316216;\n"
                    + " col+=texture2D(uTex,vUv+uDir*3.2308).rgb*0.070270;\n"
                    + " col+=texture2D(uTex,vUv-uDir*3.2308).rgb*0.070270;\n"
                    + " gl_FragColor=vec4(col,1.0); }\n";
    private static final String FRAG_COMPOSITE =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform sampler2D uScene;\n"
                    + "uniform sampler2D uBloom;\n"
                    + "void main(){\n"
                    + " vec3 col=texture2D(uScene,vUv).rgb"
                    + " + texture2D(uBloom,vUv).rgb*1.15;\n"
                    + " float d=distance(vUv,vec2(0.5));\n"
                    + " col*=1.0-0.22*smoothstep(0.55,1.05,d);\n"
                    + " gl_FragColor=vec4(col,1.0); }\n";

    private void ensureBloomTargets() {
        int w = Math.max(1, viewW);
        int h = Math.max(1, viewH);
        if (bloomSceneTex != 0 && bloomW == w && bloomH == h) {
            return;
        }
        int bw = Math.max(1, w / 2);
        int bh = Math.max(1, h / 2);
        if (bloomSceneTex == 0) {
            int[] tex = new int[3];
            GLES20.glGenTextures(3, tex, 0);
            int[] fbos = new int[3];
            GLES20.glGenFramebuffers(3, fbos, 0);
            bloomSceneTex = tex[0];
            bloomTexA = tex[1];
            bloomTexB = tex[2];
            bloomSceneFbo = fbos[0];
            bloomFboA = fbos[1];
            bloomFboB = fbos[2];
        }
        setupFeedbackTarget(bloomSceneFbo, bloomSceneTex, w, h);
        setupFeedbackTarget(bloomFboA, bloomTexA, bw, bh);
        setupFeedbackTarget(bloomFboB, bloomTexB, bw, bh);
        bloomW = w;
        bloomH = h;
    }

    private void compositeBloom() {
        int bw = Math.max(1, bloomW / 2);
        int bh = Math.max(1, bloomH / 2);
        // Bright extract into half-res A.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bloomFboA);
        GLES20.glViewport(0, 0, bw, bh);
        GLES20.glUseProgram(progBright);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bloomSceneTex);
        if (uTexBrLoc >= 0) {
            GLES20.glUniform1i(uTexBrLoc, 0);
        }
        bindTexQuad(texVbo, aPosBr, aUvBr);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosBr, aUvBr);
        // Separable blur H/V x2 (ping-pong B<->A), ends in A.
        GLES20.glUseProgram(progBlur);
        for (int pass = 0; pass < 2; pass++) {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bloomFboB);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bloomTexA);
            if (uDirBlLoc >= 0) {
                GLES20.glUniform2f(uDirBlLoc, 1f / bw, 0f);
            }
            bindTexQuad(texVbo, aPosBl, aUvBl);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            unbindTexQuad(aPosBl, aUvBl);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bloomFboA);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bloomTexB);
            if (uDirBlLoc >= 0) {
                GLES20.glUniform2f(uDirBlLoc, 0f, 1f / bh);
            }
            bindTexQuad(texVbo, aPosBl, aUvBl);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            unbindTexQuad(aPosBl, aUvBl);
        }
        // Present composite to default framebuffer.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glUseProgram(progComp);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bloomSceneTex);
        if (uSceneCpLoc >= 0) {
            GLES20.glUniform1i(uSceneCpLoc, 0);
        }
        GLES20.glActiveTexture(GLES20.GL_TEXTURE1);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bloomTexA);
        if (uBloomCpLoc >= 0) {
            GLES20.glUniform1i(uBloomCpLoc, 1);
        }
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        bindTexQuad(texVbo, aPosCp, aUvCp);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosCp, aUvCp);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    // Morphing plasma orb (stefanbocane Central Orb technique):
    // noise-distorted edge, internal swirl, beat pulse + ripple.
    private static final String FRAG_ORB =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uBass;\n"
                    + "uniform float uOverall;\n"
                    + "uniform float uBeat;\n"
                    + "uniform float uRipple;\n"
                    + "uniform vec3 uColA;\n"
                    + "uniform vec3 uColB;\n"
                    + "float hash(vec2 p){ return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n"
                    + "float noise(vec2 p){ vec2 i=floor(p); vec2 f=fract(p);"
                    + " f=f*f*(3.0-2.0*f);"
                    + " return mix(mix(hash(i),hash(i+vec2(1.0,0.0)),f.x),"
                    + " mix(hash(i+vec2(0.0,1.0)),hash(i+vec2(1.0,1.0)),f.x),f.y); }\n"
                    + "float fbm(vec2 p){ float v=0.0; float a=0.5;"
                    + " for(int i=0;i<5;i++){ v+=a*noise(p); p*=2.02; a*=0.5; } return v; }\n"
                    + "void main(){\n"
                    + " vec2 asp=vec2(uRes.x/max(uRes.y,1.0),1.0);\n"
                    + " vec2 c=vec2(0.5,0.5)*asp;\n"
                    + " vec2 d=vUv*asp-c;\n"
                    + " float dist=length(d);\n"
                    + " float ang=atan(d.y,d.x);\n"
                    + " float t=uTime*0.16;\n"
                    + " float n=fbm(vec2(ang*1.3, dist*5.0-t*1.5)"
                    + " + vec2(fbm(vUv*3.0+t), fbm(vUv*3.0-t*0.7))*1.6);\n"
                    + " float pulse=1.0+uBeat*0.07+uBass*0.05;\n"
                    + " float radius=0.335*pulse+(n-0.5)*0.11*(0.6+uOverall);\n"
                    + " float body=1.0-smoothstep(radius-0.03,radius+0.012,dist);\n"
                    + " float rim=(1.0-smoothstep(radius-0.09,radius+0.005,dist))"
                    + " *smoothstep(radius-0.14,radius-0.03,dist);\n"
                    + " float plasma=fbm(vUv*5.0+vec2(t*1.6,-t*1.2)+2.0*n);\n"
                    + " vec3 col=mix(uColB,uColA,clamp(plasma*1.5-0.2,0.0,1.0));\n"
                    + " col*=0.30+0.95*plasma+uBeat*0.30;\n"
                    + " col+=uColA*rim*0.9;\n"
                    + " float glow=exp(-dist*4.2)*0.30;\n"
                    + " col+=uColB*glow;\n"
                    + " float rip=(1.0-smoothstep(0.0,0.035,abs(dist-uRipple*0.55)))"
                    + " *max(0.0,1.0-uRipple*0.7)*(0.35+0.65*uBeat);\n"
                    + " col+=rip*uColA*0.9;\n"
                    + " float a=clamp(body+rim*0.5+glow*0.5,0.0,1.0);\n"
                    + " gl_FragColor=vec4(col,a);\n"
                    + "}\n";
    // Mandelbulb raymarch (Endihunn technique, simplified): DE sphere
    // tracing, audio-reactive power, trap-based material bands.
    private static final String FRAG_BULB =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uBass;\n"
                    + "uniform float uMid;\n"
                    + "uniform float uBeat;\n"
                    + "uniform vec3 uColA;\n"
                    + "uniform vec3 uColB;\n"
                    + "uniform vec3 uColC;\n"
                    + "mat2 rotm(float a){ float s=sin(a); float c=cos(a);"
                    + " return mat2(c,-s,s,c); }\n"
                    + "float mandelbulb(vec3 p, out float trap){\n"
                    + " vec3 z=p; float dr=1.0; float r=0.0; int iter=7;\n"
                    + " float power=8.0+uBass*1.4+sin(uTime*0.2)*0.35;\n"
                    + " for(int i=0;i<7;i++){\n"
                    + "  r=length(z);\n"
                    + "  if(r>2.0){ iter=i; break; }\n"
                    + "  float theta=acos(clamp(z.z/r,-1.0,1.0));\n"
                    + "  float phi=atan(z.y,z.x);\n"
                    + "  dr=pow(r,power-1.0)*power*dr+1.0;\n"
                    + "  float zr=pow(r,power);\n"
                    + "  theta*=power; phi*=power;\n"
                    + "  z=zr*vec3(sin(theta)*cos(phi),sin(phi)*sin(theta),cos(theta));\n"
                    + "  z+=p;\n"
                    + " }\n"
                    + " trap=clamp(float(iter)/7.0,0.0,1.0);\n"
                    + " return 0.5*log(max(r,1e-4))*r/dr;\n"
                    + "}\n"
                    + "float getDist(vec3 p, out float trap){\n"
                    + " p.xy*=rotm(uTime*0.10);\n"
                    + " p.xz*=rotm(uTime*0.15);\n"
                    + " return mandelbulb(p,trap);\n"
                    + "}\n"
                    + "float getDistOnly(vec3 p){ float t; return getDist(p,t); }\n"
                    + "vec3 getNormal(vec3 p){\n"
                    + " const float h=0.0012;\n"
                    + " const vec2 k=vec2(1.0,-1.0);\n"
                    + " return normalize(k.xyy*getDistOnly(p+k.xyy*h)"
                    + "+k.yyx*getDistOnly(p+k.yyx*h)"
                    + "+k.yxy*getDistOnly(p+k.yxy*h)"
                    + "+k.xxx*getDistOnly(p+k.xxx*h));\n"
                    + "}\n"
                    + "void main(){\n"
                    + " vec2 uv=(vUv*2.0-1.0)*vec2(uRes.x/max(uRes.y,1.0),1.0);\n"
                    + " vec3 ro=vec3(0.0,0.55+sin(uTime*0.11)*0.18,2.15);\n"
                    + " vec3 rd=normalize(vec3(uv.x*0.72,uv.y*0.72-0.24,-1.0));\n"
                    + " vec3 bg=mix(vec3(0.004,0.006,0.012),vec3(0.016,0.02,0.032),0.5+0.5*rd.y);\n"
                    + " float dO=0.0; float trap=0.0; float hit=0.0;\n"
                    + " for(int i=0;i<20;i++){\n"
                    + "  vec3 p=ro+rd*dO;\n"
                    + "  float dS=getDist(p,trap);\n"
                    + "  dO+=dS;\n"
                    + "  if(dO>12.0) break;\n"
                    + "  if(abs(dS)<0.0015){ hit=1.0; break; }\n"
                    + " }\n"
                    + " vec3 col=bg;\n"
                    + " if(hit>0.5){\n"
                    + "  vec3 p=ro+rd*dO;\n"
                    + "  vec3 n=getNormal(p);\n"
                    + "  vec3 ld=normalize(vec3(0.6,0.75,0.45));\n"
                    + "  float dif=max(dot(n,ld),0.0);\n"
                    + "  float ao=1.0;\n"
                    + "  vec3 alb=mix(uColB*0.30,uColA,trap);\n"
                    + "  vec3 vdir=normalize(ro-p);\n"
                    + "  float fres=pow(1.0-max(dot(n,vdir),0.0),2.6);\n"
                    + "  vec3 hv=normalize(ld+vdir);\n"
                    + "  float spec=pow(max(dot(n,hv),0.0),36.0)*0.9;\n"
                    + "  col=alb*(0.30+1.45*dif)*ao+spec*uColC*1.6*ao"
                    + "+fres*uColA*0.8;\n"
                    + "  float fog=1.0-exp(-0.16*max(dO-1.5,0.0));\n"
                    + "  col=mix(col,bg,fog*0.55);\n"
                    + " }\n"
                    + " col+=uColA*exp(-length(uv)*1.4)*0.10;\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";
    // Julia escape-time with smooth colouring + orbit-trap interior
    // (jzelos technique), colours from theme stops, feedback trails
    // applied by the caller through the feedback targets.
    private static final String FRAG_JULIA =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uC;\n"
                    + "uniform float uZoom;\n"
                    + "uniform vec2 uCenter;\n"
                    + "uniform float uAlpha;\n"
                    + "uniform float uShift;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "uniform float uUsePalTex;\n"
                    + "uniform vec3 uColA;\n"
                    + "uniform vec3 uColB;\n"
                    + "uniform vec3 uColC;\n"
                    + "vec3 pal(float t){\n"
                    + " if(uUsePalTex>0.5) return texture2D(uPalTex,"
                    + "vec2(clamp(t,0.0,1.0),0.5)).rgb;\n"
                    + " float x=clamp(t,0.0,1.0)*2.0;\n"
                    + " if(x<1.0) return mix(uColA,uColB,x);\n"
                    + " return mix(uColB,uColC,x-1.0);\n"
                    + "}\n"
                    + "void main(){\n"
                    + " vec2 uv=(vUv-0.5)*2.0;\n"
                    + " uv.x*=uRes.x/max(uRes.y,1.0);\n"
                    + " vec2 z=uv/uZoom+uCenter;\n"
                    + " vec2 dz=vec2(1.0,0.0);\n"
                    + " bool escaped=false;\n"
                    + " float smoothIter=110.0;\n"
                    + " float trap2=dot(z,z);\n"
                    + " for(int i=0;i<110;i++){\n"
                    + "  vec2 nz=vec2(z.x*z.x-z.y*z.y,z.x*z.y*2.0)+uC;\n"
                    + "  dz=vec2(2.0*(z.x*dz.x-z.y*dz.y),2.0*(z.x*dz.y+z.y*dz.x));\n"
                    + "  z=nz;\n"
                    + "  float mag2=dot(z,z);\n"
                    + "  trap2=min(trap2,mag2);\n"
                    + "  if(mag2>4.0){\n"
                    + "   float logZn=0.5*log(mag2);\n"
                    + "   float nu=log(logZn/log(2.0))/log(2.0);\n"
                    + "   smoothIter=float(i)+1.0-nu;\n"
                    + "   escaped=true;\n"
                    + "   break;\n"
                    + "  }\n"
                    + " }\n"
                    + " vec3 color;\n"
                    + " if(!escaped){\n"
                    + "  float t=fract(sqrt(trap2)*1.6+uTime*0.01+0.5+uShift);\n"
                    + "  color=pal(t)*0.65;\n"
                    + " } else {\n"
                    + "  float t=fract(smoothIter*0.015+uTime*0.01+uShift);\n"
                    + "  color=pal(t);\n"
                    + "  float zMag=length(z);\n"
                    + "  float dzMag=max(length(dz),1e-6);\n"
                    + "  float de=0.5*zMag*log(max(zMag,1.0001))/dzMag;\n"
                    + "  float pixelSize=1.0/(uZoom*max(uRes.y,1.0));\n"
                    + "  float edge=clamp(de/pixelSize,0.0,1.0);\n"
                    + "  color*=mix(0.35,1.0,edge);\n"
                    + " }\n"
                    + " gl_FragColor=vec4(color,uAlpha);\n"
                    + "}\n";

    // Experimental: Julia Seed (mode 27) with AVS-style plane panning,
    // rotation and polar / sinusoidal distortion in front of the fractal.
    private static final String FRAG_JULIA_WARP =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uC;\n"
                    + "uniform float uZoom;\n"
                    + "uniform vec2 uCenter;\n"
                    + "uniform float uAlpha;\n"
                    + "uniform float uShift;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "uniform float uUsePalTex;\n"
                    + "uniform vec3 uColA;\n"
                    + "uniform vec3 uColB;\n"
                    + "uniform vec3 uColC;\n"
                    + "uniform float uBass;\n"
                    + "uniform float uMid;\n"
                    + "uniform float uHigh;\n"
                    + "uniform float uBeat;\n"
                    + "vec3 pal(float t){\n"
                    + " if(uUsePalTex>0.5) return texture2D(uPalTex,"
                    + "vec2(clamp(t,0.0,1.0),0.5)).rgb;\n"
                    + " float x=clamp(t,0.0,1.0)*2.0;\n"
                    + " if(x<1.0) return mix(uColA,uColB,x);\n"
                    + " return mix(uColB,uColC,x-1.0);\n"
                    + "}\n"
                    + "void main(){\n"
                    + " vec2 uv=(vUv-0.5)*2.0;\n"
                    + " uv.x*=uRes.x/max(uRes.y,1.0);\n"
                    + " float t=uTime;\n"
                    + " vec2 pan=vec2(sin(t*0.21)*0.24+sin(t*0.073)*0.10,\n"
                    + "               cos(t*0.17)*0.20+cos(t*0.091)*0.08);\n"
                    + " pan+=vec2(sin(t*0.63),cos(t*0.57))*(0.04*uBass+0.05*uBeat);\n"
                    + " vec2 p=uv-pan;\n"
                    + " float ang=t*0.15+0.35*sin(t*0.09)+0.20*uBeat*sin(t*0.4);\n"
                    + " float ca=cos(ang),sa=sin(ang);\n"
                    + " p=vec2(p.x*ca-p.y*sa,p.x*sa+p.y*ca);\n"
                    + " float r=length(p);\n"
                    + " float a=atan(p.y,p.x);\n"
                    + " float ph=t*0.21;\n"
                    + " float w0=0.5+0.5*cos(ph);\n"
                    + " float w1=0.5+0.5*cos(ph-2.0944);\n"
                    + " float w2=0.5+0.5*cos(ph-4.1888);\n"
                    + " float f0=sin(p.x*p.y*3.0+t*1.7);\n"
                    + " float f1=sin(p.x*3.4+t*1.3);\n"
                    + " float f2=sin(p.y*3.4+t*1.1);\n"
                    + " float warp=(w0*f0+w1*f1+w2*f2)/(w0+w1+w2+1e-4);\n"
                    + " float zf=(sin(p.y*4.0+t*1.9)+sin(p.x*4.0-t*1.5)+9.0)/9.0;\n"
                    + " float amp=0.55+0.25*uBass+0.30*uBeat;\n"
                    + " r*=mix(1.0,1.0/max(zf,0.35),amp*0.6)+0.10*amp*warp;\n"
                    + " a+=(0.30*sin(r*4.5-t*1.6)+0.16*sin(r*8.5+t*0.8))*(0.55+0.75*uMid);\n"
                    + " r*=1.0+0.04*sin(t*1.3)+0.05*uHigh;\n"
                    + " vec2 q=vec2(cos(a),sin(a))*r;\n"
                    + " vec2 z=q/uZoom+uCenter;\n"
                    + " vec2 dz=vec2(1.0,0.0);\n"
                    + " bool escaped=false;\n"
                    + " float smoothIter=110.0;\n"
                    + " float trap2=dot(z,z);\n"
                    + " for(int i=0;i<110;i++){\n"
                    + "  vec2 nz=vec2(z.x*z.x-z.y*z.y,z.x*z.y*2.0)+uC;\n"
                    + "  dz=vec2(2.0*(z.x*dz.x-z.y*dz.y),2.0*(z.x*dz.y+z.y*dz.x));\n"
                    + "  z=nz;\n"
                    + "  float mag2=dot(z,z);\n"
                    + "  trap2=min(trap2,mag2);\n"
                    + "  if(mag2>4.0){\n"
                    + "   float logZn=0.5*log(mag2);\n"
                    + "   float nu=log(logZn/log(2.0))/log(2.0);\n"
                    + "   smoothIter=float(i)+1.0-nu;\n"
                    + "   escaped=true;\n"
                    + "   break;\n"
                    + "  }\n"
                    + " }\n"
                    + " vec3 color;\n"
                    + " if(!escaped){\n"
                    + "  float ct=fract(sqrt(trap2)*1.6+uTime*0.01+0.5+uShift);\n"
                    + "  color=pal(ct)*0.65;\n"
                    + " } else {\n"
                    + "  float ct=fract(smoothIter*0.015+uTime*0.01+uShift);\n"
                    + "  color=pal(ct);\n"
                    + "  float zMag=length(z);\n"
                    + "  float dzMag=max(length(dz),1e-6);\n"
                    + "  float de=0.5*zMag*log(max(zMag,1.0001))/dzMag;\n"
                    + "  float pixelSize=1.0/(uZoom*max(uRes.y,1.0));\n"
                    + "  float edge=clamp(de/pixelSize,0.0,1.0);\n"
                    + "  color*=mix(0.35,1.0,edge);\n"
                    + " }\n"
                    + " gl_FragColor=vec4(color,uAlpha);\n"
                    + "}\n";

    // Mandelbrot set escape-time (c varies per pixel, z from 0) with
    // distance-estimator edge shading; colors come from the shared
    // 256-color palette texture, cycled by uShift on beats.
    private static final String FRAG_MANDEL =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uTime;\n"
                    + "uniform float uZoom;\n"
                    + "uniform vec2 uCenter;\n"
                    + "uniform float uAlpha;\n"
                    + "uniform float uShift;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "vec3 pal(float t){\n"
                    + " return texture2D(uPalTex,vec2(clamp(t,0.0,1.0),0.5)).rgb;\n"
                    + "}\n"
                    + "void main(){\n"
                    + " vec2 uv=(vUv-0.5)*2.0;\n"
                    + " uv.x*=uRes.x/max(uRes.y,1.0);\n"
                    + " vec2 c=uv/uZoom+uCenter;\n"
                    + " vec2 z=vec2(0.0);\n"
                    + " vec2 dz=vec2(0.0);\n"
                    + " bool escaped=false;\n"
                    + " float smoothIter=110.0;\n"
                    + " for(int i=0;i<110;i++){\n"
                    + "  dz=2.0*vec2(z.x*dz.x-z.y*dz.y,z.x*dz.y+z.y*dz.x)"
                    + "+vec2(1.0,0.0);\n"
                    + "  vec2 nz=vec2(z.x*z.x-z.y*z.y,z.x*z.y*2.0)+c;\n"
                    + "  z=nz;\n"
                    + "  float mag2=dot(z,z);\n"
                    + "  if(mag2>4.0){\n"
                    + "   float logZn=0.5*log(mag2);\n"
                    + "   float nu=log(logZn/log(2.0))/log(2.0);\n"
                    + "   smoothIter=float(i)+1.0-nu;\n"
                    + "   escaped=true;\n"
                    + "   break;\n"
                    + "  }\n"
                    + " }\n"
                    + " vec3 color;\n"
                    + " if(!escaped){\n"
                    + "  color=pal(fract(0.5+uShift))*0.65;\n"
                    + " } else {\n"
                    + "  float t=fract(smoothIter*0.015+uTime*0.01+uShift);\n"
                    + "  color=pal(t);\n"
                    + "  float zMag=length(z);\n"
                    + "  float dzMag=max(length(dz),1e-6);\n"
                    + "  float de=0.5*zMag*log(max(zMag,1.0001))/dzMag;\n"
                    + "  float pixelSize=1.0/(uZoom*max(uRes.y,1.0));\n"
                    + "  float edge=clamp(de/pixelSize,0.0,1.0);\n"
                    + "  color*=mix(0.35,1.0,edge);\n"
                    + " }\n"
                    + " gl_FragColor=vec4(color,uAlpha);\n"
                    + "}\n";

    // Classic demoscene plasma: sum of sines over (x, y, t) mapped
    // through the shared 256-color palette texture, band speeds
    // driven by the live bass/mid/high bands.
    private static final String FRAG_PLASMA =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uTime;\n"
                    + "uniform float uBass;\n"
                    + "uniform float uMid;\n"
                    + "uniform float uHigh;\n"
                    + "uniform float uBeat;\n"
                    + "uniform float uShift;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "void main(){\n"
                    + " vec2 p=vUv*vec2(uRes.x/max(uRes.y,1.0),1.0)*3.0;\n"
                    + " float t=uTime*(0.9+uBass*0.7);\n"
                    + " float v=sin(p.x*1.7*(1.0+uMid*0.3)+t*1.7)"
                    + "+sin(p.y*2.3*(1.0+uHigh*0.3)-t*1.3)"
                    + "+sin((p.x+p.y)*1.4+t*0.9)"
                    + "+sin(length(p-vec2(sin(uTime*0.31)*1.2,"
                    + "cos(uTime*0.23)*1.2))*3.0-t*1.1);\n"
                    + " float band=fract(v*0.125+uShift);\n"
                    + " vec3 col=texture2D(uPalTex,vec2(band,0.5)).rgb;\n"
                    + " col*=0.72+0.28*uBass+0.35*uBeat;\n"
                    + " col*=0.85+0.3*uHigh;\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";

    // Classic demoscene tunnel flight: polar coordinates
    // (angle around, value/sqrt(r) along the tube) through the
    // shared palette, center wobbling like the old dot tunnels.
    private static final String FRAG_TUNNEL =
            "precision highp float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uFly;\n"
                    + "uniform float uRot;\n"
                    + "uniform float uShift;\n"
                    + "uniform float uBeat;\n"
                    + "uniform float uBass;\n"
                    + "uniform sampler2D uPalTex;\n"
                    + "void main(){\n"
                    + " vec2 uv=(vUv-0.5)*2.0;\n"
                    + " uv.x*=uRes.x/max(uRes.y,1.0);\n"
                    + " uv+=vec2(sin(uFly*0.35),cos(uFly*0.27))*0.18;\n"
                    + " float r=max(length(uv),0.02);\n"
                    + " float a=atan(uv.y,uv.x);\n"
                    + " float u=a/6.28318+uRot;\n"
                    + " float v=2.4/r-uFly;\n"
                    + " float pattern=0.72+0.28*sin(u*25.132"
                    + "+sin(v*6.28318)*1.5);\n"
                    + " float band=fract(v*0.22+uShift);\n"
                    + " vec3 col=texture2D(uPalTex,vec2(band,0.5)).rgb"
                    + "*pattern;\n"
                    + " col*=0.75+0.45*uBeat+0.25*uBass;\n"
                    + " col*=clamp(r*2.2,0.05,1.0);\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";

    // Corkscrew warp tunnel (stefanbocane technique): rotating
    // spiral rays with radial falloff over a nebula fbm tint.
    private static final String FRAG_WARP =
            "precision mediump float;\n"
                    + "varying vec2 vUv;\n"
                    + "uniform float uTime;\n"
                    + "uniform vec2 uRes;\n"
                    + "uniform float uEnergy;\n"
                    + "uniform float uBeat;\n"
                    + "uniform vec3 uColA;\n"
                    + "uniform vec3 uColB;\n"
                    + "float hash(vec2 p){ return fract(sin(dot(p,vec2(127.1,311.7)))*43758.5453); }\n"
                    + "float noise(vec2 p){ vec2 i=floor(p); vec2 f=fract(p);"
                    + " f=f*f*(3.0-2.0*f);"
                    + " return mix(mix(hash(i),hash(i+vec2(1.0,0.0)),f.x),"
                    + " mix(hash(i+vec2(0.0,1.0)),hash(i+vec2(1.0,1.0)),f.x),f.y); }\n"
                    + "float fbm(vec2 p){ float v=0.0; float a=0.5;"
                    + " for(int i=0;i<4;i++){ v+=a*noise(p); p*=2.03; a*=0.5; } return v; }\n"
                    + "void main(){\n"
                    + " vec2 asp=vec2(uRes.x/max(uRes.y,1.0),1.0);\n"
                    + " vec2 c=vec2(0.5,0.5)*asp;\n"
                    + " vec2 d=(vUv*asp-c)*2.0;\n"
                    + " float r=length(d);\n"
                    + " float ang=atan(d.y,d.x);\n"
                    + " float spin=uTime*(0.7+uEnergy*1.8);\n"
                    + " float twist=ang*3.0+log(max(r,0.02))*5.0-spin;\n"
                    + " float ray=pow(0.5+0.5*sin(twist*6.0),3.0);\n"
                    + " float ray2=pow(0.5+0.5*sin(twist*11.0+1.7),6.0);\n"
                    + " float neb=fbm(d*2.5+vec2(sin(spin*0.3),cos(spin*0.23)));\n"
                    + " vec3 col=mix(uColB,uColA,clamp(neb*1.6-0.25,0.0,1.0))*0.35;\n"
                    + " col+=uColA*ray*exp(-r*1.1)*(0.35+0.75*uEnergy);\n"
                    + " col+=uColB*ray2*exp(-r*0.7)*0.5;\n"
                    + " col+=uColA*exp(-r*5.0)*(0.5+uBeat*1.2);\n"
                    + " gl_FragColor=vec4(col,1.0);\n"
                    + "}\n";

    private static final String TAG = "SpectrumRenderer";
    private static final int BARS = com.ylight.app.dsp.SpectrumAnalyzer.BARS;
    private static final int STRIDE = 8; // pos2 + col4 + uv2
    private static final int HIST_W = 512;
    private static final int HIST_H = 64;
    private static final int FALL_K = 64;
    private static final int MAX_VERTS = 80000;

    private final VizSettings settings;

    private static final float CLASSIC_X0 = -0.94f;
    private static final float CLASSIC_W = 1.88f;
    private static final float CLASSIC_BASE_Y = -0.78f;
    private static final float CLASSIC_H = 1.42f;
    private static final int CLASSIC_COLS = 76;
    private static final int CLASSIC_ROWS = 16;
    private static final int CLASSIC_GROUP_WIDTH = 4;
    private static final int CLASSIC_GROUPS = CLASSIC_COLS / CLASSIC_GROUP_WIDTH;
    private static final int CLASSIC_SCOPE_POINTS = CLASSIC_COLS - 1;
    private static final int CLASSIC_WAVE_FULL_SCALE = 32;
    // TinyVis (vis_nsfs): voiceprint palette stops and analyzer defaults.
    private static final int TINY_COLUMNS = 128;
    private static final float TINY_FALLOFF_STEP = 16f / 127f;
    private static final float TINY_PEAK_TIMER_RATE = 8f;
    private static final float TINY_SCOPE_FRACTION = 0.33f;
    // TinyVis reference formulas consume linear FFT bytes, while our
    // levels carry SpectrumAnalyzer's display curve (ratio^EXP).
    // Inverting it here avoids double gamma = hard saturation at the top.
    private static final float LEVEL_RESTORE_EXP =
            1f / com.ylight.app.dsp.SpectrumAnalyzer.LEVEL_CURVE_EXP;
    private static final int LEVEL_STEPS = 256;
    private static final float LEVEL_STEP_MAX = 255.99f;
    private static final int[][] TINY_PRINT_STOPS = {
            {34, 29, 54}, {251, 125, 0}, {255, 160, 66},
            {242, 237, 21}, {255, 255, 0}};
    private static final int[][] TINY_ANALYZER_STOPS = {
            {200, 0, 0}, {250, 0, 25}, {243, 65, 5},
            {237, 163, 7}, {250, 250, 0}, {255, 255, 255}};
    // CPU framebuffer upload (diffusion simulation texture).
    private static final int RGBA_CHANNELS = 4;
    private static final int FX_TEX_MAX_BYTES =
            AvsCpu.W * AvsCpu.H * RGBA_CHANNELS;
    // Winamp defaults: fo[2] bar falloff, pfo[2] peak falloff multiplier.
    private static final int CLASSIC_FALLOFF = 12;
    private static final float CLASSIC_PEAK_FALLOFF = 1.2f;
    private static final float CLASSIC_PEAK_VELOCITY = 3f;
    // Palette roles (draw.cpp ppal2): spectrum bottom, fire top, peak dot, oscilloscope base.
    private static final int WINAMP_PALETTE_SPEC_BOTTOM = 17;
    private static final int WINAMP_PALETTE_FIRE_TOP = 3;
    private static final int WINAMP_PALETTE_OSC_BASE = 18;
    private static final int WINAMP_PALETTE_PEAK = WINAMP_PALETTE.length - 1;

    private final int[] classicBarPos = new int[BARS]; // 1/16 units
    private final int[] classicPeakPos = new int[BARS]; // 1/256 units
    private final float[] classicPeakVel = new float[BARS];
    private final float[] tinyBarPos = new float[TINY_COLUMNS];
    private final float[] tinyPeak = new float[TINY_COLUMNS];
    private final float[] tinyPeakTimer = new float[TINY_COLUMNS];
    private boolean tinyLutActive;
    // Display-level index -> linear-ratio index (built with the tiny LUT).
    private final byte[] tinyRestore = new byte[LEVEL_STEPS];
    private int fxTexId;
    private int fxVbo;
    private int fxTexW;
    private int fxTexH;
    private final ByteBuffer fxTexData = ByteBuffer.allocateDirect(FX_TEX_MAX_BYTES)
            .order(ByteOrder.nativeOrder());
    private final byte[] fxArr = new byte[FX_TEX_MAX_BYTES];
    private boolean classicWasFull;
    private long lastClassicMs;

    // Mode dispatch lives in the VizMode registry.

    private final boolean transparent;
    private final SpectrumSource source;

    private int lastTheme = -1;
    private long lastPaletteSeed = -1;
    private final float[][] stops = new float[24][3];
    private int stopCount = 3;
    private boolean stopsQuantized;
    private final float[] bgRgb = new float[3];
    private final byte[] lut = new byte[256 * 4];
    private final float[] grad = new float[3];
    private final float[] gradB = new float[3];


    private final float[] smooth = new float[BARS];
    private final float[] peaks = new float[BARS];
    private final float[] target = new float[BARS];
    private final float[] curvePts = new float[(BARS - 1) * 4 + 1];

    private final float[] hist = new float[BARS * HIST_W];
    private long histCount;
    private long lastHistUpd;

    private final float[] waveScratch = new float[2048];
    private final float[] avsBeatWave = new float[AvsCpu.SPEC_POINTS * 2];
    private final float[] stereoScratch = new float[2048];
    private final float[] vuScratch = new float[4];
    private final float[] vuDispPeak = {-60f, -60f};
    private final float[] vuDispRms = {-60f, -60f};
    private final float[] vuTarget = new float[4];

    // Flame particle simulation (bars as tongues of flame).
    private static final int FLAME_MAX = 1400;
    private final float[] fX = new float[FLAME_MAX];
    private final float[] fY = new float[FLAME_MAX];
    private final float[] fVx = new float[FLAME_MAX];
    private final float[] fVy = new float[FLAME_MAX];
    private final float[] fLife = new float[FLAME_MAX];
    private final float[] fMaxLife = new float[FLAME_MAX];
    private final float[] fSize = new float[FLAME_MAX];
    private final float[] emitAcc = new float[BARS];
    private int flameAlive;
    private long lastFlameMs;
    private final java.util.Random flameRand = new java.util.Random(1234);

    private final float[] verts = new float[MAX_VERTS * STRIDE];
    private final FloatBuffer buffer = ByteBuffer
            .allocateDirect(MAX_VERTS * STRIDE * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();
    private final ByteBuffer texData = ByteBuffer
            .allocateDirect(HIST_W * HIST_H * 4)
            .order(ByteOrder.nativeOrder());
    private final byte[] texArr = new byte[HIST_W * HIST_H * 4];

    private int progColor;
    private int progTex;
    private int progFb;
    private int aPosFb = -1;
    private int aUvFb = -1;
    private int uTexFbLoc = -1;
    private int uAlphaLoc = -1;
    private int progAurora;
    private int progOrb;
    private int progWarp;
    private int progBulb;
    private int aPosBu = -1;
    private int aUvBu = -1;
    private int uTimeBuLoc = -1;
    private int uResBuLoc = -1;
    private int uBassBuLoc = -1;
    private int uMidBuLoc = -1;
    private int uBeatBuLoc = -1;
    private int uColABuLoc = -1;
    private int uColBBuLoc = -1;
    private int uColCBuLoc = -1;
    private static final class JuliaLocs {
        int aPos = -1;
        int aUv = -1;
        int uRes = -1;
        int uTime = -1;
        int uC = -1;
        int uZoom = -1;
        int uCenter = -1;
        int uAlpha = -1;
        int uShift = -1;
        int uPal = -1;
        int uUsePal = -1;
        int uBass = -1;
        int uMid = -1;
        int uHigh = -1;
        int uBeat = -1;
        int uFly = -1;
        int uRot = -1;
        int uColA = -1;
        int uColB = -1;
        int uColC = -1;

        void fetch(int prog) {
            if (prog == 0) {
                return;
            }
            aPos = GLES20.glGetAttribLocation(prog, "aPos");
            aUv = GLES20.glGetAttribLocation(prog, "aUv");
            uRes = GLES20.glGetUniformLocation(prog, "uRes");
            uTime = GLES20.glGetUniformLocation(prog, "uTime");
            uC = GLES20.glGetUniformLocation(prog, "uC");
            uZoom = GLES20.glGetUniformLocation(prog, "uZoom");
            uCenter = GLES20.glGetUniformLocation(prog, "uCenter");
            uAlpha = GLES20.glGetUniformLocation(prog, "uAlpha");
            uShift = GLES20.glGetUniformLocation(prog, "uShift");
            uPal = GLES20.glGetUniformLocation(prog, "uPalTex");
            uUsePal = GLES20.glGetUniformLocation(prog, "uUsePalTex");
            uBass = GLES20.glGetUniformLocation(prog, "uBass");
            uMid = GLES20.glGetUniformLocation(prog, "uMid");
            uHigh = GLES20.glGetUniformLocation(prog, "uHigh");
            uBeat = GLES20.glGetUniformLocation(prog, "uBeat");
            uFly = GLES20.glGetUniformLocation(prog, "uFly");
            uRot = GLES20.glGetUniformLocation(prog, "uRot");
            uColA = GLES20.glGetUniformLocation(prog, "uColA");
            uColB = GLES20.glGetUniformLocation(prog, "uColB");
            uColC = GLES20.glGetUniformLocation(prog, "uColC");
        }
    }

    private int progJulia;
    private int progJuliaPulse;
    private int progJuliaSeed;
    private int progJuliaPulseSeed;
    private int progJuliaWarp;
    private int progMandel;
    private final JuliaLocs locMandel = new JuliaLocs();
    private final JuliaLocs locJuliaWarp = new JuliaLocs();
    private int progPlasma;
    private int progTunnel;
    private ContainmentViz containment = new ContainmentViz();
    private CubicFlowerViz cubicFlower = new CubicFlowerViz();
    private SquareMindedViz squareMinded = new SquareMindedViz();
    private CartoonTripViz cartoonTrip = new CartoonTripViz();
    private YayViz yayDots = YayViz.preset94();
    private YayViz yayMkII = YayViz.preset95();
    private YayViz yayMkIII = YayViz.preset96();
    private YayViz yay = YayViz.preset97();
    private NeonCoasterViz neonCoaster = new NeonCoasterViz();
    private MtDoomViz mtDoom = new MtDoomViz();
    private BrainbugViz brainbug = new BrainbugViz();
    private MtFireViz mtFire = new MtFireViz();
    private MercuryViz mercury = new MercuryViz();
    private ChinookViz chinook = new ChinookViz();
    private SpeedViz speed = new SpeedViz();
    private SeismoViz seismo = new SeismoViz();
    private GoldenViz golden = new GoldenViz();
    private DreamtimeViz dreamtime = new DreamtimeViz();
    private GaceViz gace = new GaceViz();
    private SilkViz silk = new SilkViz();
    private FractalViz fractal = new FractalViz();
    private CheckersViz checkers = new CheckersViz();
    private AlienViz alien = new AlienViz();
    private RetrosquaresViz retrosquares = new RetrosquaresViz();
    private ZeroGViz zeroG = new ZeroGViz();
    private OdourViz odour = new OdourViz();
    private AquaViz aqua = new AquaViz();
    private GeometricViz geometric = new GeometricViz();
    private FuryViz fury = new FuryViz();
    private DeadWorldViz deadWorld = new DeadWorldViz();
    private SpiroViz spiro = new SpiroViz();
    private AvsGl avsGl;
    private WarmFreeformViz warmFreeform = new WarmFreeformViz();
    private AdrealineViz adrealine = new AdrealineViz();
    private BrainstormViz brainstorm = new BrainstormViz();
    private MoleculesViz molecules = new MoleculesViz();
    private UpwardCurrentViz upwardCurrent = new UpwardCurrentViz();
    private JelloCubeViz jelloCube = new JelloCubeViz();
    private NebulaViz shadowGalaxy = new NebulaViz();
    private NebulaViz vortexGalaxy = new NebulaViz();
    private final JuliaLocs locPlasma = new JuliaLocs();
    private final JuliaLocs locTunnel = new JuliaLocs();
    private float plasmaTimeSec;
    private float tunnelFly;
    private float tunnelRot;
    private float mandelTimeSec;
    private float mandelShift;
    private float mandelPaletteTarget;
    private float prevBeatPulseMandel;
    private float mandelZoomLog;
    private final JuliaLocs locJulia = new JuliaLocs();
    private final JuliaLocs locJuliaPulse = new JuliaLocs();
    private final JuliaLocs locJuliaSeed = new JuliaLocs();
    private final JuliaLocs locJuliaPulseSeed = new JuliaLocs();
    private float bulbTimeSec;
    private float juliaTimeSec;
    private float juliaPulseTimeSec;
    private float juliaSeedTimeSec;
    private float juliaPulseSeedTimeSec;
    private float juliaPaletteShift;
    private float juliaPaletteTarget;
    private float prevBeatPulseJulia;
    private float juliaZoomLog;
    private float juliaPulseSeedShift;
    private float juliaPulseSeedTarget;
    private float prevBeatPulseJuliaSeed;
    private float juliaSeedZoomLog;
    private final java.util.Random juliaRandom = new java.util.Random();
    private float juliaSeedCx = -0.8f;
    private float juliaSeedCy = 0.156f;
    private float juliaSeedTx = -0.8f;
    private float juliaSeedTy = 0.156f;
    private float prevDropFlashJulia;
    private float juliaSeedModeCx = -0.8f;
    private float juliaSeedModeCy = 0.156f;
    private float juliaSeedModeTx = -0.8f;
    private float juliaSeedModeTy = 0.156f;
    private float juliaSeedShift;
    private float juliaSeedShiftTarget;
    // Original Julia palette (pre-global-palette theme stops), used
    // by the seed copies regardless of the selected global palette.
    private static final float[] JULIA_ORIGINAL_A = {
            11f / 255f, 16f / 255f, 38f / 255f};
    private static final float[] JULIA_ORIGINAL_B = {
            39f / 255f, 75f / 255f, 159f / 255f};
    private static final float[] JULIA_ORIGINAL_C = {
            55f / 255f, 224f / 255f, 255f / 255f};
    // Seed-mode palette stops: start at the original colors, fully
    // randomized (vivid HSV triples) on every manual reseed.
    private final float[] seedPalA = JULIA_ORIGINAL_A.clone();
    private final float[] seedPalB = JULIA_ORIGINAL_B.clone();
    private final float[] seedPalC = JULIA_ORIGINAL_C.clone();
    private final Palette256 sinusoidalPalette = new Palette256(Palette256::sinusoidalColors);
    private final Palette256 anchorPalette = new Palette256(Palette256::anchorColors);
    private Palette256 framePalette = sinusoidalPalette;
    private MandelKnotViz mandelKnot = new MandelKnotViz();
    private PlasmaCubeViz plasmaCube = new PlasmaCubeViz();
    private int progBright;
    private int aPosBr = -1;
    private int aUvBr = -1;
    private int uTexBrLoc = -1;
    private int progBlur;
    private int aPosBl = -1;
    private int aUvBl = -1;
    private int uTexBlLoc = -1;
    private int uDirBlLoc = -1;
    private int progComp;
    private int aPosCp = -1;
    private int aUvCp = -1;
    private int uSceneCpLoc = -1;
    private int uBloomCpLoc = -1;
    private int bloomSceneFbo;
    private int bloomSceneTex;
    private int bloomFboA;
    private int bloomTexA;
    private int bloomFboB;
    private int bloomTexB;
    private int bloomW;
    private int bloomH;
    private int aPosW = -1;
    private int aUvW = -1;
    private int uTimeWLoc = -1;
    private int uResWLoc = -1;
    private int uEnergyWLoc = -1;
    private int uBeatWLoc = -1;
    private int uColAWLoc = -1;
    private int uColBWLoc = -1;
    private float warpTimeSec;
    private int aPosO = -1;
    private int aUvO = -1;
    private int uTimeOLoc = -1;
    private int uResOLoc = -1;
    private int uBassOLoc = -1;
    private int uOverallOLoc = -1;
    private int uBeatOLoc = -1;
    private int uRippleOLoc = -1;
    private int uColALoc = -1;
    private int uColBLoc = -1;
    private float orbTimeSec;
    private int aPosAu = -1;
    private int aUvAu = -1;
    private int uTimeAuLoc = -1;
    private int uResAuLoc = -1;
    private int uBassAuLoc = -1;
    private int uOverallAuLoc = -1;
    private int uMidAuLoc = -1;
    private int uHighAuLoc = -1;
    private int uBeatAuLoc = -1;
    private int uRingAgeLoc = -1;
    private int uRingAmpLoc = -1;
    private int uVioletLoc = -1;
    private final BeatDetector beatDetector = new BeatDetector();
    private long beatLastMs;
    private float beatFlash;
    private float dropFlash;

    private long nowMsForBeat() {
        return System.nanoTime() / 1_000_000L;
    }

    private void updateBeat(long nowMs) {
        float bass = 0;
        for (int i = 0; i < 6 && i < BARS; i++) {
            bass += smooth[i];
        }
        bass /= 6f;
        float dt = beatLastMs == 0 ? 0.016f
                : Math.min((nowMs - beatLastMs) / 1000f, 0.1f);
        beatLastMs = nowMs;
        BeatDetector.Event ev = beatDetector.update(bass, nowMs);
        if (ev != null) {
            beatPulse = Math.max(beatPulse,
                    (float) Math.min(1.0, (ev.intensity - 1.3) / 1.4));
            beatFlash = 1f;
            if (ev.drop) {
                dropFlash = 1f;
            }
            ringStartMs = nowMs;
            ringAmp = ev.drop ? 1f : 0.55f;
        }
        beatPulse *= (float) Math.exp(-dt * 3.5);
        beatFlash *= (float) Math.exp(-dt * 4.0);
        dropFlash *= (float) Math.exp(-dt * 2.0);
    }
    private long auroraStartMs;
    private long ringStartMs = -10_000L;
    private float ringAmp;
    private float beatPulse;
    private int aPosC = -1;
    private int aColC = -1;
    private int aUvC = -1;
    private int uSoftLoc = -1;
    private int viewW;
    private int viewH;
    private int aPosT = -1;
    private int aUvT = -1;
    private int uTexLoc = -1;
    private int vbo;
    private int texVbo;
    private int ibo;
    private int texId;
    private int artTex;
    private int artVbo;
    private int artBmpW;
    private int artBmpH;
    private boolean artQuadDirty;
    private int uDimLoc = -1;
    private volatile android.graphics.Bitmap pendingArtwork;
    private volatile boolean artTexReady;
    private int waterfallIndexCount;
    private float lastMaxSmooth = 1f;
    private int drawnMode = -1;
    private int drawnStyle = -1;
    private boolean drawnBloom;
    private long drawnPaletteSeed = -1;
    private int vboCapacity;

    public SpectrumRenderer(int accent, boolean transparent, SpectrumSource source) {
        this(accent, transparent, source, null);
    }

    private volatile int accentColor;
    // Accent actually used for palette generation; the artwork accent
    // overrides it while artwork is shown behind the overlay.
    private volatile int effectiveAccent;

    public SpectrumRenderer(int accent, boolean transparent, SpectrumSource source,
                            VizSettings settings) {
        this.transparent = transparent;
        this.source = source;
        this.settings = settings != null ? settings : new VizSettings(0, null);
        this.accentColor = accent;
        applyAccent(accent);
    }

    /**
     * Updates the theme accent (app theme/accent changed). Palette
     * stops regenerate from it on the next frame; while artwork is
     * shown its average color keeps winning until the artwork clears.
     */
    public void setAccent(int accent) {
        if (accent != accentColor) {
            accentColor = accent;
            applyAccent(accent);
        }
    }

    private void applyAccent(int accent) {
        effectiveAccent = accent;
        // Forces buildStops() to regenerate the palette from the
        // new effective accent on the next draw.
        lastTheme = -1;
    }

    public VizSettings settings() {
        return settings;
    }

    static int compile(int type, String src) {
        int shader = GLES20.glCreateShader(type);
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

    static int linkProgram(String vertSrc, String fragSrc) {
        int vert = compile(GLES20.GL_VERTEX_SHADER, vertSrc);
        int frag = compile(GLES20.GL_FRAGMENT_SHADER, fragSrc);
        int prog = 0;
        if (vert != 0 && frag != 0) {
            prog = GLES20.glCreateProgram();
            GLES20.glAttachShader(prog, vert);
            GLES20.glAttachShader(prog, frag);
            // Fixed attribute slots: full-screen passes reuse one quad and
            // per-program locations would otherwise differ.
            GLES20.glBindAttribLocation(prog, 0, "aPos");
            GLES20.glBindAttribLocation(prog, 1, "aUv");
            GLES20.glBindAttribLocation(prog, 2, "aColor");
            GLES20.glBindAttribLocation(prog, 3, "aCol");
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

    private void recreateGlHelpers() {
        containment = new ContainmentViz();
        cubicFlower = new CubicFlowerViz();
        squareMinded = new SquareMindedViz();
        cartoonTrip = new CartoonTripViz();
        yayDots = YayViz.preset94();
        yayMkII = YayViz.preset95();
        yayMkIII = YayViz.preset96();
        yay = YayViz.preset97();
        neonCoaster = new NeonCoasterViz();
        mtDoom = new MtDoomViz();
        brainbug = new BrainbugViz();
        mtFire = new MtFireViz();
        mercury = new MercuryViz();
        chinook = new ChinookViz();
        speed = new SpeedViz();
        seismo = new SeismoViz();
        golden = new GoldenViz();
        dreamtime = new DreamtimeViz();
        gace = new GaceViz();
        silk = new SilkViz();
        fractal = new FractalViz();
        checkers = new CheckersViz();
        alien = new AlienViz();
        retrosquares = new RetrosquaresViz();
        zeroG = new ZeroGViz();
        odour = new OdourViz();
        aqua = new AquaViz();
        geometric = new GeometricViz();
        fury = new FuryViz();
        deadWorld = new DeadWorldViz();
        spiro = new SpiroViz();
        warmFreeform = new WarmFreeformViz();
        adrealine = new AdrealineViz();
        brainstorm = new BrainstormViz();
        molecules = new MoleculesViz();
        upwardCurrent = new UpwardCurrentViz();
        jelloCube = new JelloCubeViz();
        shadowGalaxy = new NebulaViz();
        vortexGalaxy = new NebulaViz();
        mandelKnot = new MandelKnotViz();
        plasmaCube = new PlasmaCubeViz();
        avsGl = null;
    }

    private void resetGlStateForNewContext() {
        bloomSceneFbo = 0; bloomSceneTex = 0; bloomFboA = 0; bloomTexA = 0;
        bloomFboB = 0; bloomTexB = 0; bloomW = 0; bloomH = 0;
        fbFboA = 0; fbTexA = 0; fbFboB = 0; fbTexB = 0;
        fbQuadVbo = 0; fbW2 = 0; fbH2 = 0;
        bulbFbo = 0; bulbTex = 0; bulbW = 0; bulbH = 0;
        halfFbo = 0; halfTex = 0; halfW = 0; halfH = 0;
        juliaFboA = 0; juliaTexA = 0; juliaFboB = 0; juliaTexB = 0;
        juliaW = 0; juliaH = 0; juliaFlip = false;
        vbo = 0; texVbo = 0; ibo = 0; texId = 0; artTex = 0;
        artVbo = 0; fxVbo = 0; fxTexId = 0; vboCapacity = 0;
        fxTexW = 0; fxTexH = 0;
        artBmpW = 0; artBmpH = 0; artQuadDirty = true; artTexReady = false;
        if (pendingArtwork == null && lastArtwork != null) {
            pendingArtwork = lastArtwork;
        }
        lastTheme = -1; lastPaletteSeed = -1;
        drawnMode = -1; drawnStyle = -1; drawnBloom = false; drawnPaletteSeed = -1;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        recreateGlHelpers();
        resetGlStateForNewContext();
        sinusoidalPalette.onSurfaceCreated();
        anchorPalette.onSurfaceCreated();
        plasmaCube.init(linkProgram(VERT_TEX, PlasmaCubeViz.FRAGMENT_SHADER));
        progColor = linkProgram(VERT, FRAG);
        if (progColor != 0) {
            aPosC = GLES20.glGetAttribLocation(progColor, "aPos");
            aColC = GLES20.glGetAttribLocation(progColor, "aCol");
            aUvC = GLES20.glGetAttribLocation(progColor, "aUv");
            uSoftLoc = GLES20.glGetUniformLocation(progColor, "uSoft");
        }
        progTex = linkProgram(VERT_TEX, FRAG_TEX);
        if (progTex != 0) {
            aPosT = GLES20.glGetAttribLocation(progTex, "aPos");
            aUvT = GLES20.glGetAttribLocation(progTex, "aUv");
            uTexLoc = GLES20.glGetUniformLocation(progTex, "uTex");
            uDimLoc = GLES20.glGetUniformLocation(progTex, "uDim");
        }
        progFb = linkProgram(VERT_TEX, FRAG_FB);
        if (progFb != 0) {
            aPosFb = GLES20.glGetAttribLocation(progFb, "aPos");
            aUvFb = GLES20.glGetAttribLocation(progFb, "aUv");
            uTexFbLoc = GLES20.glGetUniformLocation(progFb, "uTex");
            uAlphaLoc = GLES20.glGetUniformLocation(progFb, "uAlpha");
        }
        progAurora = linkProgram(VERT_TEX, FRAG_AURORA);
        if (progAurora != 0) {
            aPosAu = GLES20.glGetAttribLocation(progAurora, "aPos");
            aUvAu = GLES20.glGetAttribLocation(progAurora, "aUv");
            uTimeAuLoc = GLES20.glGetUniformLocation(progAurora, "uTime");
            uResAuLoc = GLES20.glGetUniformLocation(progAurora, "uRes");
            uBassAuLoc = GLES20.glGetUniformLocation(progAurora, "uBass");
            uOverallAuLoc = GLES20.glGetUniformLocation(progAurora, "uOverall");
            uMidAuLoc = GLES20.glGetUniformLocation(progAurora, "uMid");
            uHighAuLoc = GLES20.glGetUniformLocation(progAurora, "uHigh");
            uBeatAuLoc = GLES20.glGetUniformLocation(progAurora, "uBeat");
            uRingAgeLoc = GLES20.glGetUniformLocation(progAurora, "uRingAge");
            uRingAmpLoc = GLES20.glGetUniformLocation(progAurora, "uRingAmp");
            uVioletLoc = GLES20.glGetUniformLocation(progAurora, "uViolet");
        }
        progOrb = linkProgram(VERT_TEX, FRAG_ORB);
        if (progOrb != 0) {
            aPosO = GLES20.glGetAttribLocation(progOrb, "aPos");
            aUvO = GLES20.glGetAttribLocation(progOrb, "aUv");
            uTimeOLoc = GLES20.glGetUniformLocation(progOrb, "uTime");
            uResOLoc = GLES20.glGetUniformLocation(progOrb, "uRes");
            uBassOLoc = GLES20.glGetUniformLocation(progOrb, "uBass");
            uOverallOLoc = GLES20.glGetUniformLocation(progOrb, "uOverall");
            uBeatOLoc = GLES20.glGetUniformLocation(progOrb, "uBeat");
            uRippleOLoc = GLES20.glGetUniformLocation(progOrb, "uRipple");
            uColALoc = GLES20.glGetUniformLocation(progOrb, "uColA");
            uColBLoc = GLES20.glGetUniformLocation(progOrb, "uColB");
        }
        progWarp = linkProgram(VERT_TEX, FRAG_WARP);
        if (progWarp != 0) {
            aPosW = GLES20.glGetAttribLocation(progWarp, "aPos");
            aUvW = GLES20.glGetAttribLocation(progWarp, "aUv");
            uTimeWLoc = GLES20.glGetUniformLocation(progWarp, "uTime");
            uResWLoc = GLES20.glGetUniformLocation(progWarp, "uRes");
            uEnergyWLoc = GLES20.glGetUniformLocation(progWarp, "uEnergy");
            uBeatWLoc = GLES20.glGetUniformLocation(progWarp, "uBeat");
            uColAWLoc = GLES20.glGetUniformLocation(progWarp, "uColA");
            uColBWLoc = GLES20.glGetUniformLocation(progWarp, "uColB");
        }
        progBulb = linkProgram(VERT_TEX, FRAG_BULB);
        if (progBulb != 0) {
            aPosBu = GLES20.glGetAttribLocation(progBulb, "aPos");
            aUvBu = GLES20.glGetAttribLocation(progBulb, "aUv");
            uTimeBuLoc = GLES20.glGetUniformLocation(progBulb, "uTime");
            uResBuLoc = GLES20.glGetUniformLocation(progBulb, "uRes");
            uBassBuLoc = GLES20.glGetUniformLocation(progBulb, "uBass");
            uMidBuLoc = GLES20.glGetUniformLocation(progBulb, "uMid");
            uBeatBuLoc = GLES20.glGetUniformLocation(progBulb, "uBeat");
            uColABuLoc = GLES20.glGetUniformLocation(progBulb, "uColA");
            uColBBuLoc = GLES20.glGetUniformLocation(progBulb, "uColB");
            uColCBuLoc = GLES20.glGetUniformLocation(progBulb, "uColC");
        }
        progJulia = linkProgram(VERT_TEX, FRAG_JULIA);
        locJulia.fetch(progJulia);
        progJuliaPulse = linkProgram(VERT_TEX, FRAG_JULIA);
        locJuliaPulse.fetch(progJuliaPulse);
        progJuliaSeed = linkProgram(VERT_TEX, FRAG_JULIA);
        locJuliaSeed.fetch(progJuliaSeed);
        progJuliaPulseSeed = linkProgram(VERT_TEX, FRAG_JULIA);
        locJuliaPulseSeed.fetch(progJuliaPulseSeed);
        progJuliaWarp = linkProgram(VERT_TEX, FRAG_JULIA_WARP);
        locJuliaWarp.fetch(progJuliaWarp);
        progMandel = linkProgram(VERT_TEX, FRAG_MANDEL);
        locMandel.fetch(progMandel);
        progPlasma = linkProgram(VERT_TEX, FRAG_PLASMA);
        locPlasma.fetch(progPlasma);
        progTunnel = linkProgram(VERT_TEX, FRAG_TUNNEL);
        locTunnel.fetch(progTunnel);
        containment.init(linkProgram(VERT_TEX, ContainmentViz.INK_FRAGMENT),
                linkProgram(VERT_TEX, ContainmentViz.SCENE_FRAGMENT),
                linkProgram(ContainmentViz.SCOPE_VERTEX, ContainmentViz.SCOPE_FRAGMENT),
                linkProgram(VERT_TEX, ContainmentViz.COPY_FRAGMENT));
        cubicFlower.init(linkProgram(VERT_TEX, CubicFlowerViz.SOURCE_FRAGMENT),
                linkProgram(VERT_TEX, CubicFlowerViz.FLOWER_FRAGMENT));
        squareMinded.init(linkProgram(SquareMindedViz.LINE_VERTEX, SquareMindedViz.LINE_FRAGMENT),
                linkProgram(VERT_TEX, SquareMindedViz.CONV_FRAGMENT),
                linkProgram(VERT_TEX, SquareMindedViz.TRAIL_FRAGMENT));
        cartoonTrip.init(
                linkProgram(CartoonTripViz.LINE_VERTEX, CartoonTripViz.LINE_FRAGMENT),
                linkProgram(CartoonTripViz.WARP_VERTEX, CartoonTripViz.WARP_FRAGMENT),
                linkProgram(VERT_TEX, CartoonTripViz.DOUBLE_MASK_FRAGMENT),
                linkProgram(VERT_TEX, CartoonTripViz.BLUR_FRAGMENT),
                linkProgram(VERT_TEX, CartoonTripViz.SUB_XI_FRAGMENT),
                linkProgram(VERT_TEX, CartoonTripViz.ADD_INVERT_FRAGMENT));
        int yayLine = linkProgram(YayViz.LINE_VERTEX, YayViz.LINE_FRAGMENT);
        int yayWarp = linkProgram(YayViz.WARP_VERTEX, YayViz.WARP_FRAGMENT);
        int yayShift = linkProgram(VERT_TEX, YayViz.SHIFT_FRAGMENT);
        int yayBright = linkProgram(VERT_TEX, YayViz.BRIGHT_FRAGMENT);
        yayDots.init(yayLine, yayWarp, yayShift, yayBright);
        yayMkII.init(yayLine, yayWarp, yayShift, yayBright);
        yayMkIII.init(yayLine, yayWarp, yayShift, yayBright);
        yay.init(yayLine, yayWarp, yayShift, yayBright);
        neonCoaster.init(0);
        spiro.init(0);
        if (avsGl == null) {
            avsGl = new AvsGl();
        }
        avsGl.init();
        warmFreeform.init(avsGl);
        adrealine.init(avsGl);
        brainstorm.init(avsGl);
        molecules.init(avsGl);
        upwardCurrent.init(avsGl);
        jelloCube.init(avsGl);
        alien.setAvsGl(avsGl);
        retrosquares.setAvsGl(avsGl);
        zeroG.setAvsGl(avsGl);
        odour.setAvsGl(avsGl);
        aqua.setAvsGl(avsGl);
        geometric.setAvsGl(avsGl);
        fury.setAvsGl(avsGl);
        deadWorld.setAvsGl(avsGl);
        spiro.setAvsGl(avsGl);
        neonCoaster.setAvsGl(avsGl);
        mercury.setAvsGl(avsGl);
        mtFire.setAvsGl(avsGl);
        mtDoom.setAvsGl(avsGl);
        golden.setAvsGl(avsGl);
        dreamtime.setAvsGl(avsGl);
        mtDoom.init(0);
        brainbug.init(
                linkProgram(BrainbugViz.LINE_VERTEX, BrainbugViz.LINE_FRAGMENT),
                linkProgram(BrainbugViz.TEX_VERTEX, BrainbugViz.FADE_FRAGMENT),
                linkProgram(BrainbugViz.TEX_VERTEX, BrainbugViz.TRANS_FRAGMENT));
        mtFire.init(0);
        mercury.init(0);
        chinook.init(
                linkProgram(ChinookViz.LINE_VERTEX, ChinookViz.LINE_FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, MirrorGl.FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, ChinookViz.TRANS_FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, ChinookViz.BLUR_FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, ToneFadeGl.ONETONE_FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, ChinookViz.FASTBRIGHT_FRAGMENT),
                linkProgram(ChinookViz.TEX_VERTEX, ChinookViz.DM_FRAGMENT));
        speed.init(
                linkProgram(SpeedViz.LINE_VERTEX, SpeedViz.LINE_FRAGMENT),
                linkProgram(SpeedViz.TEX_VERTEX, SpeedViz.BLUR_FRAGMENT),
                linkProgram(SpeedViz.TEX_VERTEX, SpeedViz.FASTBRIGHT_FRAGMENT),
                linkProgram(SpeedViz.TEX_VERTEX, SpeedViz.FADE_FRAGMENT),
                linkProgram(SpeedViz.TEX_VERTEX, SpeedViz.DM_ZOOM_IN_FRAGMENT),
                linkProgram(SpeedViz.TEX_VERTEX, SpeedViz.DM_ZOOM_OUT_FRAGMENT));
        seismo.init(
                linkProgram(SeismoViz.LINE_VERTEX, SeismoViz.LINE_FRAGMENT),
                linkProgram(SeismoViz.TEXER_VERTEX, SeismoViz.TEXER_FRAGMENT));
        golden.init(0);
        dreamtime.init(0);
        gace.init(
                linkProgram(GaceViz.LINE_VERTEX, GaceViz.LINE_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.CM1_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.CM2_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, MirrorGl.FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.FASTBRIGHT_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.BLUR_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.INVERT_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.HALF_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.COPY_FRAGMENT),
                linkProgram(GaceViz.TEX_VERTEX, GaceViz.DM_FRAGMENT));
        silk.init(
                linkProgram(SilkViz.LINE_VERTEX, SilkViz.LINE_FRAGMENT),
                linkProgram(SilkViz.TEX_VERTEX, ConvGl.FRAGMENT),
                linkProgram(SilkViz.TEX_VERTEX, SilkViz.FINAL_FRAGMENT));
        fractal.init(
                linkProgram(FractalViz.LINE_VERTEX, FractalViz.LINE_FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, FractalViz.MAX_FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, FractalViz.ZOOM_FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, FractalViz.DM_FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, FractalViz.BLUR_FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, ConvGl.FRAGMENT),
                linkProgram(FractalViz.TEX_VERTEX, FractalViz.CMAP_FRAGMENT));
        checkers.init(
                linkProgram(CheckersViz.LINE_VERTEX, CheckersViz.LINE_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.COPY_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.DM_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.BLITTER_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.TRANS_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.BLUR_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.ONETONE_FRAGMENT),
                linkProgram(CheckersViz.TEX_VERTEX, CheckersViz.ADD_FRAGMENT));
        alien.init(
                linkProgram(AlienViz.LINE_VERTEX, AlienViz.LINE_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.HALVE_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.ZOOM_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.DM_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.ONETONE_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.FASTBRIGHT_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.RECT_TRANS_FRAGMENT),
                linkProgram(AlienViz.TEX_VERTEX, AlienViz.BLUR_FRAGMENT));
        retrosquares.init(
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.COPY_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.F1_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.MULTIPLIER_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.CLEAR_AVG_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.CHANNEL_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.DM7_FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, ConvGl.FRAGMENT),
                linkProgram(RetrosquaresViz.TEX_VERTEX, RetrosquaresViz.ADD_FRAGMENT));
        zeroG.init(
                linkProgram(ZeroGViz.LINE_VERTEX, ZeroGViz.LINE_FRAGMENT),
                linkProgram(ZeroGViz.TEX_VERTEX, ZeroGViz.FADEOUT_FRAGMENT),
                linkProgram(ZeroGViz.TEX_VERTEX, ZeroGViz.STACK_AVG_FRAGMENT),
                linkProgram(ZeroGViz.TEX_VERTEX, ZeroGViz.STACK_ADD_FRAGMENT),
                linkProgram(ZeroGViz.TEX_VERTEX, ZeroGViz.TRANS_ROW_FRAGMENT),
                linkProgram(ZeroGViz.TEX_VERTEX, ZeroGViz.DM_FRAGMENT));
        odour.init(
                linkProgram(OdourViz.LINE_VERTEX, OdourViz.LINE_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.FADEOUT3_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.DM_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.CMAP1_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.CMAP2_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.P_MAX_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.P_FADE_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.P_SHIFT_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, OdourViz.SUB_FRAGMENT),
                linkProgram(OdourViz.TEX_VERTEX, ConvGl.FRAGMENT));
        aqua.init(
                linkProgram(AquaViz.TEX_VERTEX, AquaViz.LINE_AVG_FRAGMENT),
                linkProgram(AquaViz.TEX_VERTEX, AquaViz.FADEOUT4_FRAGMENT),
                linkProgram(AquaViz.TEX_VERTEX, AquaViz.DM_FRAGMENT),
                linkProgram(AquaViz.TEX_VERTEX, AquaViz.CMAP_FRAGMENT),
                linkProgram(AquaViz.TEX_VERTEX, AquaViz.BUMP_FRAGMENT),
                linkProgram(AquaViz.TEX_VERTEX, ConvGl.FRAGMENT));
        geometric.init(
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.TRANS_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.MIRROR_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.INVERT_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.LINE1_APPLY_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.LINE2_APPLY_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.DM_RECT_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.DM12_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.STACK_MAX_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.MUL_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.BUMP_FRAGMENT),
                linkProgram(GeometricViz.TEX_VERTEX, GeometricViz.ONETONE_FRAGMENT));
        fury.init(
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.TRANS_FRAGMENT),
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.CMAP1_FRAGMENT),
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.BLENDIN_FRAGMENT),
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.CMAP2_FRAGMENT),
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.BLENDOUT_FRAGMENT),
                linkProgram(FuryViz.TEX_VERTEX, FuryViz.INVERT_FRAGMENT));
        deadWorld.init(
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.FADEOUT1_FRAGMENT),
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.ADD_FRAGMENT),
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.ZOOM_FRAGMENT),
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.BLUR_FRAGMENT),
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.DM_FRAGMENT),
                linkProgram(DeadWorldViz.TEX_VERTEX, DeadWorldViz.BRIGHTNESS_FRAGMENT));
        mandelKnot.init();
        int nebulaProgram = linkProgram(NebulaViz.VERTEX, NebulaViz.FRAGMENT);
        shadowGalaxy.init(nebulaProgram, "viz/shadow_galaxy.webp",
                "viz/star.webp", false);
        vortexGalaxy.init(nebulaProgram, "viz/vortex_galaxy.webp",
                "viz/star.webp", true);
        progBright = linkProgram(VERT_TEX, FRAG_BRIGHT);
        if (progBright != 0) {
            aPosBr = GLES20.glGetAttribLocation(progBright, "aPos");
            aUvBr = GLES20.glGetAttribLocation(progBright, "aUv");
            uTexBrLoc = GLES20.glGetUniformLocation(progBright, "uTex");
        }
        progBlur = linkProgram(VERT_TEX, FRAG_BLUR);
        if (progBlur != 0) {
            aPosBl = GLES20.glGetAttribLocation(progBlur, "aPos");
            aUvBl = GLES20.glGetAttribLocation(progBlur, "aUv");
            uTexBlLoc = GLES20.glGetUniformLocation(progBlur, "uTex");
            uDirBlLoc = GLES20.glGetUniformLocation(progBlur, "uDir");
        }
        progComp = linkProgram(VERT_TEX, FRAG_COMPOSITE);
        if (progComp != 0) {
            aPosCp = GLES20.glGetAttribLocation(progComp, "aPos");
            aUvCp = GLES20.glGetAttribLocation(progComp, "aUv");
            uSceneCpLoc = GLES20.glGetUniformLocation(progComp, "uScene");
            uBloomCpLoc = GLES20.glGetUniformLocation(progComp, "uBloom");
        }
        int[] ids = new int[5];
        GLES20.glGenBuffers(5, ids, 0);
        vbo = ids[0];
        vboCapacity = 0;
        texVbo = ids[1];
        ibo = ids[2];
        artVbo = ids[3];
        fxVbo = ids[4];

        float[] quad = {
                -1f, -1f, 0f, 0f,
                1f, -1f, 1f, 0f,
                1f, 1f, 1f, 1f,
                -1f, -1f, 0f, 0f,
                1f, 1f, 1f, 1f,
                -1f, 1f, 0f, 1f};
        FloatBuffer quadBuf = ByteBuffer.allocateDirect(quad.length * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        quadBuf.put(quad);
        quadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4, quadBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

        float[] fxQuad = {
                -1f, -1f, 0f, 1f,
                1f, -1f, 1f, 1f,
                1f, 1f, 1f, 0f,
                -1f, -1f, 0f, 1f,
                1f, 1f, 1f, 0f,
                -1f, 1f, 0f, 0f};
        FloatBuffer fxQuadBuf = ByteBuffer.allocateDirect(fxQuad.length * 4)
                .order(ByteOrder.nativeOrder()).asFloatBuffer();
        fxQuadBuf.put(fxQuad);
        fxQuadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, fxVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, fxQuad.length * 4, fxQuadBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);

        int idxCount = (FALL_K - 1) * (BARS - 1) * 6;
        short[] indices = new short[idxCount];
        int ii = 0;
        for (int k = 0; k < FALL_K - 1; k++) {
            for (int f = 0; f < BARS - 1; f++) {
                int a = k * BARS + f;
                int b = a + BARS;
                indices[ii++] = (short) a;
                indices[ii++] = (short) b;
                indices[ii++] = (short) (a + 1);
                indices[ii++] = (short) b;
                indices[ii++] = (short) (b + 1);
                indices[ii++] = (short) (a + 1);
            }
        }
        waterfallIndexCount = idxCount;
        ShortBuffer idxBuf = ByteBuffer.allocateDirect(idxCount * 2)
                .order(ByteOrder.nativeOrder()).asShortBuffer();
        idxBuf.put(indices);
        idxBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
        GLES20.glBufferData(GLES20.GL_ELEMENT_ARRAY_BUFFER, idxCount * 2, idxBuf,
                GLES20.GL_STATIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);

        int[] texIds = new int[1];
        GLES20.glGenTextures(1, texIds, 0);
        texId = texIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        texData.position(0);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                HIST_W, HIST_H, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        int[] artIds = new int[1];
        GLES20.glGenTextures(1, artIds, 0);
        artTex = artIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 1, 1, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                ByteBuffer.allocateDirect(4));
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);

        // FX framebuffer texture (AVS/MilkDrop): reallocated (glTexImage2D)
        // when the engine frame size changes, sub-imaged otherwise.
        int[] fxIds = new int[1];
        GLES20.glGenTextures(1, fxIds, 0);
        fxTexId = fxIds[0];
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_S, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_WRAP_T, GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 1, 1, 0,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                ByteBuffer.allocateDirect(RGBA_CHANNELS));
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        fxTexW = 0;
        fxTexH = 0;

        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        viewW = width;
        viewH = height;
        artQuadDirty = true;
        GLES20.glViewport(0, 0, width, height);
    }

    /**
     * Builds the gradient stops for a global palette variant from the
     * effective accent color: a dark tint of the accent, the accent
     * itself, a variant-dependent second hue, and pale tints. Runs
     * whenever the variant or the effective accent (app theme change
     * or artwork tint) changes, so every palette-supporting mode
     * follows the current app accent automatically.
     */
    private void buildStops(int palette) {
        long randomSeed = settings.paletteSeed();
        if (palette == PALETTE_NAMES.length - 1) {
            // RANDOM: fully random stops (shared RNG sequence with
            // the LUT override below), vivid HSV triples so colors
            // stay saturated instead of muddy RGB noise.
            java.util.Random rnd = new java.util.Random(randomSeed);
            stopCount = stops.length;
            for (int s = 0; s < stopCount; s++) {
                int rgb = hsvToRgb(rnd.nextFloat() * 360f,
                        0.65f + rnd.nextFloat() * 0.35f,
                        0.55f + rnd.nextFloat() * 0.45f);
                stops[s][0] = ((rgb >> 16) & 0xFF) / 255f;
                stops[s][1] = ((rgb >> 8) & 0xFF) / 255f;
                stops[s][2] = (rgb & 0xFF) / 255f;
            }
            stopsQuantized = false;
            bgRgb[0] = stops[0][0];
            bgRgb[1] = stops[0][1];
            bgRgb[2] = stops[0][2];
        } else if (palette < 3) {
            buildAccentStops(palette);
        } else if (palette == 8) {
            // pulseviz palette: black -> blue -> magenta -> yellow -> white.
            stopCount = PULSEVIZ_PALETTE.length;
            for (int k = 0; k < stopCount; k++) {
                int rgb = PULSEVIZ_PALETTE[k];
                stops[k][0] = ((rgb >> 16) & 0xFF) / 255f;
                stops[k][1] = ((rgb >> 8) & 0xFF) / 255f;
                stops[k][2] = (rgb & 0xFF) / 255f;
            }
            stopsQuantized = false;
            bgRgb[0] = stops[0][0];
            bgRgb[1] = stops[0][1];
            bgRgb[2] = stops[0][2];
        } else if (palette == 7) {
            // Cyan-to-pink ramp, dark stops first so silence stays dark.
            stopCount = CYANPINK_PALETTE.length + 2;
            for (int k = 0; k < stopCount; k++) {
                int rgb = k < 2 ? WINAMP_PALETTE[k] : CYANPINK_PALETTE[k - 2];
                stops[k][0] = ((rgb >> 16) & 0xFF) / 255f;
                stops[k][1] = ((rgb >> 8) & 0xFF) / 255f;
                stops[k][2] = (rgb & 0xFF) / 255f;
            }
            stopsQuantized = false;
            bgRgb[0] = stops[0][0];
            bgRgb[1] = stops[0][1];
            bgRgb[2] = stops[0][2];
        } else if (palette == 6) {
            // Voiceprint palette: black -> purple -> orange -> yellow -> white.
            stopCount = TINY_FULL.length;
            for (int k = 0; k < stopCount; k++) {
                int rgb = TINY_FULL[k];
                stops[k][0] = ((rgb >> 16) & 0xFF) / 255f;
                stops[k][1] = ((rgb >> 8) & 0xFF) / 255f;
                stops[k][2] = (rgb & 0xFF) / 255f;
            }
            stopsQuantized = false;
            bgRgb[0] = stops[0][0];
            bgRgb[1] = stops[0][1];
            bgRgb[2] = stops[0][2];
        } else {
            // Winamp palette stretched over the value range: GRADIENT
            // descends 17->2 (green to red), FIRE ascends 2->18 (red
            // to white), SOLID = gradient steps (quantized).
            int from = palette == 4 ? 2 : WINAMP_PALETTE_SPEC_BOTTOM;
            int to = palette == 4 ? 18 : 2;
            int rampLen = Math.abs(to - from) + 1;
            stopCount = rampLen + 2;
            for (int k = 0; k < stopCount; k++) {
                int rgb = k < 2 ? WINAMP_PALETTE[k]
                        : WINAMP_PALETTE[from < to ? from + (k - 2) : from - (k - 2)];
                stops[k][0] = ((rgb >> 16) & 0xFF) / 255f;
                stops[k][1] = ((rgb >> 8) & 0xFF) / 255f;
                stops[k][2] = (rgb & 0xFF) / 255f;
            }
            stopsQuantized = palette == 5;
            int bg = WINAMP_PALETTE[0];
            bgRgb[0] = ((bg >> 16) & 0xFF) / 255f;
            bgRgb[1] = ((bg >> 8) & 0xFF) / 255f;
            bgRgb[2] = (bg & 0xFF) / 255f;
        }
        for (int i = 0; i < 256; i++) {
            gradient(i / 255f, grad);
            lut[i * 4] = (byte) (grad[0] * 255f);
            lut[i * 4 + 1] = (byte) (grad[1] * 255f);
            lut[i * 4 + 2] = (byte) (grad[2] * 255f);
            lut[i * 4 + 3] = (byte) 0xFF;
        }
        if (palette == PALETTE_NAMES.length - 1) {
            // RANDOM: the LUT is 256 fully independent random
            // colors (no gradient interpolation at all).
            java.util.Random rnd = new java.util.Random(
                    randomSeed ^ 0xBADC0DEL);
            for (int i = 0; i < 256; i++) {
                lut[i * 4] = (byte) rnd.nextInt(256);
                lut[i * 4 + 1] = (byte) rnd.nextInt(256);
                lut[i * 4 + 2] = (byte) rnd.nextInt(256);
                lut[i * 4 + 3] = (byte) 0xFF;
            }
        }
    }

    /** Reseeds the RANDOM palette variant (Tab / OSD button). */
    public void randomizePalette() {
        settings.rerollPaletteSeed();
        lastTheme = -1;
    }

    private void buildAccentStops(int palette) {
        float[] hsv = new float[3];
        rgbToHsv((effectiveAccent >> 16) & 0xFF,
                (effectiveAccent >> 8) & 0xFF, effectiveAccent & 0xFF, hsv);
        float hue = hsv[0];
        float sat = Math.max(hsv[1], 0.45f);
        float val = Math.max(hsv[2], 0.35f);
        float secondHue;
        float thirdHue;
        switch (palette) {
            case 1:
                // Complement: accent -> complement -> pale complement.
                secondHue = hue + 180f;
                thirdHue = hue + 180f;
                break;
            case 2:
                // Analogous: accent -> neighbouring hues.
                secondHue = hue + 45f;
                thirdHue = hue + 90f;
                break;
            default:
                // Accent mono ramp: accent -> pale accent tints.
                secondHue = hue;
                thirdHue = hue;
                break;
        }
        float[][] defs = {
                {hue, sat, val * 0.10f},
                {hue, sat, val * 0.45f},
                {hue, sat * 0.95f, val},
                {secondHue, palette == 0 ? sat * 0.45f : sat, 1f},
                {thirdHue, sat * 0.18f, 1f},
        };
        stopCount = defs.length;
        for (int s = 0; s < stopCount; s++) {
            int rgb = hsvToRgb(defs[s][0], defs[s][1], defs[s][2]);
            stops[s][0] = ((rgb >> 16) & 0xFF) / 255f;
            stops[s][1] = ((rgb >> 8) & 0xFF) / 255f;
            stops[s][2] = (rgb & 0xFF) / 255f;
        }
        stopsQuantized = false;
        bgRgb[0] = stops[0][0];
        bgRgb[1] = stops[0][1];
        bgRgb[2] = stops[0][2];
    }

    // Local HSV conversions for palette generation (keeps the
    // renderer independent of android.graphics.Color).
    private static void rgbToHsv(int r, int g, int b, float[] out) {
        float rf = r / 255f;
        float gf = g / 255f;
        float bf = b / 255f;
        float max = Math.max(rf, Math.max(gf, bf));
        float min = Math.min(rf, Math.min(gf, bf));
        float delta = max - min;
        float h;
        if (delta == 0f) {
            h = 0f;
        } else if (max == rf) {
            h = 60f * (((gf - bf) / delta) % 6f);
        } else if (max == gf) {
            h = 60f * ((bf - rf) / delta + 2f);
        } else {
            h = 60f * ((rf - gf) / delta + 4f);
        }
        if (h < 0f) {
            h += 360f;
        }
        out[0] = h;
        out[1] = max == 0f ? 0f : delta / max;
        out[2] = max;
    }

    static int hsvToRgb(float h, float s, float v) {
        float hue = h % 360f;
        if (hue < 0f) {
            hue += 360f;
        }
        float c = v * s;
        float x = c * (1f - Math.abs((hue / 60f) % 2f - 1f));
        float m = v - c;
        float rf;
        float gf;
        float bf;
        if (hue < 60f) {
            rf = c; gf = x; bf = 0f;
        } else if (hue < 120f) {
            rf = x; gf = c; bf = 0f;
        } else if (hue < 180f) {
            rf = 0f; gf = c; bf = x;
        } else if (hue < 240f) {
            rf = 0f; gf = x; bf = c;
        } else if (hue < 300f) {
            rf = x; gf = 0f; bf = c;
        } else {
            rf = c; gf = 0f; bf = x;
        }
        int r = Math.round((rf + m) * 255f);
        int g = Math.round((gf + m) * 255f);
        int b = Math.round((bf + m) * 255f);
        return (r << 16) | (g << 8) | b;
    }

    private void gradient(float t, float[] out) {
        float c = t < 0f ? 0f : t > 1f ? 1f : t;
        if (stopCount <= 1) {
            out[0] = stops[0][0];
            out[1] = stops[0][1];
            out[2] = stops[0][2];
            return;
        }
        float pos = c * (stopCount - 1);
        int i = Math.min((int) pos, stopCount - 2);
        float f = stopsQuantized ? 0f : pos - i;
        out[0] = stops[i][0] + (stops[i + 1][0] - stops[i][0]) * f;
        out[1] = stops[i][1] + (stops[i + 1][1] - stops[i][1]) * f;
        out[2] = stops[i][2] + (stops[i + 1][2] - stops[i][2]) * f;
    }

    private void pushHist(float[] levels) {
        int col = (int) (histCount % HIST_W);
        for (int f = 0; f < BARS; f++) {
            hist[f * HIST_W + col] = levels[f];
        }
        histCount++;
    }

    private float histAt(int freq, long frame) {
        if (frame < 0) {
            return 0f;
        }
        int col = (int) (frame % HIST_W);
        return hist[freq * HIST_W + col];
    }

    private void rebuildTex() {
        int startCol = (int) (histCount % HIST_W);
        for (int f = 0; f < HIST_H; f++) {
            int srcCol = startCol;
            for (int t = 0; t < HIST_W; t++) {
                if (srcCol >= HIST_W) {
                    srcCol -= HIST_W;
                }
                float lvl = f < BARS ? hist[f * HIST_W + srcCol] : 0f;
                int idx = (int) (clamp01(lvl) * LEVEL_STEP_MAX);
                if (tinyLutActive) {
                    idx = tinyRestore[idx] & 0xFF;
                }
                int o = (f * HIST_W + t) * 4;
                texArr[o] = lut[idx * 4];
                texArr[o + 1] = lut[idx * 4 + 1];
                texArr[o + 2] = lut[idx * 4 + 2];
                texArr[o + 3] = lut[idx * 4 + 3];
                srcCol++;
            }
        }
        texData.clear();
        texData.put(texArr);
        texData.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, HIST_W, HIST_H,
                GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, texData);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private static float clamp01(float v) {
        return v < 0f ? 0f : v > 1f ? 1f : v;
    }

    /** Sets the artwork bitmap shown dimmed behind the overlay. */
    private volatile android.graphics.Bitmap lastArtwork;

    public void setArtwork(android.graphics.Bitmap bitmap) {
        pendingArtwork = bitmap;
        if (bitmap == null) {
            lastArtwork = null;
            artTexReady = false;
        }
    }

    private void uploadArtworkIfPending() {
        android.graphics.Bitmap bmp = pendingArtwork;
        if (bmp == null) {
            if (artTexReady) {
                artTexReady = false;
            }
            return;
        }
        pendingArtwork = null;
        // GL textures sample v=0 at the first uploaded row (bitmap top), so
        // an unflipped bitmap renders upside down on the quad. Upload a
        // vertically flipped copy (one-time, artwork-sized).
        android.graphics.Matrix flip = new android.graphics.Matrix();
        flip.postScale(1f, -1f);
        android.graphics.Bitmap flipped = android.graphics.Bitmap.createBitmap(
                bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), flip, false);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        android.opengl.GLUtils.texImage2D(GLES20.GL_TEXTURE_2D, 0, flipped, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        if (flipped != bmp) {
            flipped.recycle();
        }
        artBmpW = bmp.getWidth();
        artBmpH = bmp.getHeight();
        artTexReady = true;
        artQuadDirty = true;
        lastArtwork = bmp;
    }

    /** Rebuilds the artwork quad UVs as a center-crop (cover) of the bitmap
     *  into the current surface aspect, matching ImageView centerCrop. */
    private void updateArtworkQuad() {
        if (artBmpW <= 0 || artBmpH <= 0 || viewW <= 0 || viewH <= 0) {
            return;
        }
        float surfaceAspect = (float) viewW / viewH;
        float bitmapAspect = (float) artBmpW / artBmpH;
        float u0 = 0f;
        float v0 = 0f;
        float u1 = 1f;
        float v1 = 1f;
        if (surfaceAspect > bitmapAspect) {
            float visible = bitmapAspect / surfaceAspect;
            v0 = (1f - visible) / 2f;
            v1 = 1f - v0;
        } else {
            float visible = surfaceAspect / bitmapAspect;
            u0 = (1f - visible) / 2f;
            u1 = 1f - u0;
        }
        float[] quad = {
                -1f, -1f, u0, v0,
                1f, -1f, u1, v0,
                1f, 1f, u1, v1,
                -1f, -1f, u0, v0,
                1f, 1f, u1, v1,
                -1f, 1f, u0, v1};
        java.nio.FloatBuffer quadBuf = java.nio.ByteBuffer
                .allocateDirect(quad.length * 4)
                .order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer();
        quadBuf.put(quad);
        quadBuf.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, artVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, quad.length * 4,
                quadBuf, GLES20.GL_DYNAMIC_DRAW);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        artQuadDirty = false;
    }

    void drawArtworkBackground() {
        if (!transparent || !artTexReady || progTex == 0 || aPosT < 0) {
            return;
        }
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, artTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.32f);
        if (artQuadDirty) {
            updateArtworkQuad();
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, artVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    /**
     * True when nothing needs redrawing: playback is stopped/paused,
     * the spectrum tap is stale and the smoothed levels have decayed
     * to silence. Mode/style changes and pending artwork force a
     * frame so the UI stays responsive while paused.
     */
    // PerfSmokeActivity hook: forces full draws without a live tap.
    boolean perfSmokeForce;

    // Style parameter actually driving a mode: the global palette
    // for palette-supporting modes, the per-mode style otherwise.
    private int effectiveStyle(VizMode modeDef) {
        return modeDef.supportsPalette()
                ? settings.palette : settings.styleOf(modeDef);
    }

    public boolean isIdle() {
        if (perfSmokeForce) {
            return false;
        }
        if (pendingArtwork != null) {
            return false;
        }
        VizMode current = VizMode.byId(settings.mode);
        int style = effectiveStyle(current);
        long seed = current.supportsPalette() && style == PALETTE_NAMES.length - 1
                ? settings.paletteSeed() : 0L;
        if (drawnMode != current.id || drawnStyle != style
                || drawnBloom != settings.bloom || drawnPaletteSeed != seed) {
            return false;
        }
        // ExoPlayer may only be touched on the application thread, so
        // renderer threads read the listener-cached playing flag. While
        // paused the current frame stays on screen and no swaps happen.
        if (!PlaybackService.isPlayingCached()) {
            return true;
        }
        // Tap freshness is enough: while playing it updates every hop.
        long upd = PlaybackService.spectrumUpdatedMs();
        boolean stale = upd == 0
                || SystemClock.elapsedRealtime() - upd > 700;
        return stale && lastMaxSmooth < 0.02f;
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        VizMode vizMode = VizMode.byId(settings.mode);
        int styleParam = effectiveStyle(vizMode);
        boolean histTextureMode = vizMode == VizMode.SPECTRO
                || vizMode == VizMode.TINYPRINT || vizMode == VizMode.FEEDBACK;
        boolean textureMode = histTextureMode;
        if (vizMode == VizMode.TINYPRINT) {
            if (!tinyLutActive) {
                buildTinyLut();
                tinyLutActive = true;
            }
        } else {
            if (tinyLutActive) {
                tinyLutActive = false;
                lastTheme = -1;
            }
            if (vizMode.supportsPalette()) {
                long paletteSeed = styleParam == PALETTE_NAMES.length - 1
                        ? settings.paletteSeed() : 0L;
                if (styleParam != lastTheme || paletteSeed != lastPaletteSeed) {
                    buildStops(styleParam);
                    lastTheme = styleParam;
                    lastPaletteSeed = paletteSeed;
                }
            }
        }
        source.fillLevels(target);
        long upd = PlaybackService.spectrumUpdatedMs();
        if (upd > 0 && upd != lastHistUpd) {
            pushHist(target);
            lastHistUpd = upd;
            if (histTextureMode) {
                rebuildTex();
            }
        }
        float maxSmooth = 0f;
        for (int i = 0; i < BARS; i++) {
            smooth[i] += (target[i] > smooth[i] ? 0.45f : 0.16f)
                    * (target[i] - smooth[i]);
            if (smooth[i] > maxSmooth) {
                maxSmooth = smooth[i];
            }
            if (target[i] > peaks[i]) {
                peaks[i] = target[i];
            } else {
                peaks[i] *= 0.985f;
            }
        }
        lastMaxSmooth = maxSmooth;
        updateBeat(nowMsForBeat());
        long activePaletteSeed = vizMode.supportsPalette()
                && styleParam == PALETTE_NAMES.length - 1
                ? settings.paletteSeed() : 0L;
        if (transparent) {
            GLES20.glClearColor(0f, 0f, 0f, 0f);
        } else if (vizMode.isClassic()) {
            GLES20.glClearColor(0f, 0f, 0f, 1f);
        } else {
            GLES20.glClearColor(bgRgb[0], bgRgb[1], bgRgb[2], 1f);
        }
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        if (textureMode) {
            if (progTex == 0) {
                return;
            }
        } else if (progColor == 0) {
            return;
        }
        boolean useBloom = settings.bloom && progComp != 0 && progBright != 0
                && progBlur != 0;
        if (useBloom) {
            ensureBloomTargets();
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bloomSceneFbo);
            GLES20.glViewport(0, 0, viewW, viewH);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
        }
        uploadArtworkIfPending();
        if (!textureMode) {
            drawArtworkBackground();
        }
        drawnMode = vizMode.id;
        drawnStyle = styleParam;
        drawnBloom = settings.bloom;
        drawnPaletteSeed = activePaletteSeed;
        framePalette = paletteFor(vizMode);
        vizMode.draw(this);
        if (useBloom) {
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
            compositeBloom();
        }
    }

    void drawColored(int vi, int indexCount) {
        drawColored(vi, indexCount, false);
    }

    void drawColored(int vi, int indexCount, boolean soft) {
        // Blend state is not owned by callers (feedback/orb passes
        // disable it for their internal blends); always (re)enable
        // here so soft sprites and alpha quads never lose blending
        // after mode switches (that turned flame circles square).
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        buffer.position(0);
        buffer.put(verts, 0, vi);
        buffer.position(0);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        int bytes = vi * 4;
        if (bytes <= vboCapacity) {
            GLES20.glBufferSubData(GLES20.GL_ARRAY_BUFFER, 0, bytes, buffer);
        } else {
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, bytes, buffer,
                    GLES20.GL_DYNAMIC_DRAW);
            vboCapacity = bytes;
        }
        int stride = STRIDE * 4;
        GLES20.glEnableVertexAttribArray(aPosC);
        GLES20.glVertexAttribPointer(aPosC, 2, GLES20.GL_FLOAT, false, stride, 0);
        GLES20.glEnableVertexAttribArray(aColC);
        GLES20.glVertexAttribPointer(aColC, 4, GLES20.GL_FLOAT, false, stride, 8);
        if (aUvC >= 0) {
            GLES20.glEnableVertexAttribArray(aUvC);
            GLES20.glVertexAttribPointer(aUvC, 2, GLES20.GL_FLOAT, false, stride, 24);
        }
        GLES20.glUseProgram(progColor);
        if (uSoftLoc >= 0) {
            GLES20.glUniform1f(uSoftLoc, soft ? 1f : 0f);
        }
        if (indexCount > 0) {
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, ibo);
            GLES20.glDrawElements(GLES20.GL_TRIANGLES, indexCount,
                    GLES20.GL_UNSIGNED_SHORT, 0);
            GLES20.glBindBuffer(GLES20.GL_ELEMENT_ARRAY_BUFFER, 0);
        } else {
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, vi / STRIDE);
        }
        GLES20.glDisableVertexAttribArray(aPosC);
        GLES20.glDisableVertexAttribArray(aColC);
        if (aUvC >= 0) {
            GLES20.glDisableVertexAttribArray(aUvC);
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glUseProgram(0);
    }

    private int quad(int vi, float x0, float y0, float x1, float y1,
                     float r0, float g0, float b0, float a0,
                     float r1, float g1, float b1, float a1) {
        verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 1f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++] = 1f; verts[vi++] = 1f;
        verts[vi++] = x0; verts[vi++] = y0; verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0; verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++]= 1f; verts[vi++] = 1f;
        verts[vi++] = x0; verts[vi++] = y1; verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1; verts[vi++] = 0f; verts[vi++] = 1f;
        return vi;
    }

    private final float[] barsBot = new float[3];
    private final float[] barsTop = new float[3];
    private final float[] barsBase = new float[3];

    // Continuous analogue of classicCellIndex(): the 24-color Winamp
    // palette stretched over the bar (u: 0 at base, 1 at bar top;
    // level: absolute bar height 0..1) with interpolation between
    // neighbouring palette entries for smooth gradients.
    private void winampBarsColor(int style, float u, float level, float[] out) {
        float idx;
        if (style == 5) {
            // GRADIENT: absolute rows, green (17) at base to red (2) at full.
            idx = WINAMP_PALETTE_SPEC_BOTTOM - (u * level) * 15f;
        } else if (style == 6) {
            // FIRE: relative to the bar top, brightest at the base.
            idx = 2f + level * 16f * (1f - u);
        } else {
            // SOLID: one colour per bar, by absolute level.
            idx = WINAMP_PALETTE_SPEC_BOTTOM - level * 15f;
        }
        winampPaletteAt(idx, out);
    }

    // Voiceprint ramp endpoints expanded from TINY_PRINT_STOPS:
    // black, the four stops, white.
    private static final int[] TINY_FULL = {
            0x000000, 0x221D36, 0xFB7D00, 0xFFA042, 0xF2ED15, 0xFFFFFF};

    private void voiceprintColor(float t, float[] out) {
        rampAt(TINY_FULL, t, out);
    }

    // Cyan-to-pink ramp sampled from the reference screenshot palette.
    private static final int[] CYANPINK_PALETTE = {
            0x00D5FF, 0x3D7BFF, 0x9D4DFF, 0xFF5FD2};

    private static final int[] PULSEVIZ_PALETTE = {
            0x000000, 0x00007F, 0xFF00FF, 0xFFFF00, 0xFFFFFF};

    private void rampAt(int[] palette, float t, float[] out) {
        float c = t < 0f ? 0f : t > 1f ? 1f : t;
        float pos = c * (palette.length - 1);
        int i = Math.min((int) pos, palette.length - 2);
        float f = pos - i;
        int c0 = palette[i];
        int c1 = palette[i + 1];
        out[0] = (((c0 >> 16) & 0xFF) + (((c1 >> 16) & 0xFF) - ((c0 >> 16) & 0xFF)) * f) / 255f;
        out[1] = (((c0 >> 8) & 0xFF) + (((c1 >> 8) & 0xFF) - ((c0 >> 8) & 0xFF)) * f) / 255f;
        out[2] = (((c0 & 0xFF)) + (((c1 & 0xFF)) - ((c0 & 0xFF))) * f) / 255f;
    }

    private void winampPaletteAt(float idx, float[] out) {
        if (idx < 0f) {
            idx = 0f;
        } else if (idx > WINAMP_PALETTE.length - 1) {
            idx = WINAMP_PALETTE.length - 1;
        }
        int i0 = (int) idx;
        int i1 = Math.min(i0 + 1, WINAMP_PALETTE.length - 1);
        float f = idx - i0;
        int c0 = WINAMP_PALETTE[i0];
        int c1 = WINAMP_PALETTE[i1];
        out[0] = (((c0 >> 16) & 0xFF) + (((c1 >> 16) & 0xFF) - ((c0 >> 16) & 0xFF)) * f) / 255f;
        out[1] = (((c0 >> 8) & 0xFF) + (((c1 >> 8) & 0xFF) - ((c0 >> 8) & 0xFF)) * f) / 255f;
        out[2] = (((c0 & 0xFF)) + (((c1 & 0xFF)) - ((c0 & 0xFF))) * f) / 255f;
    }

    // Color of a bar at a given height. absFrac is the height above
    // the baseline as a fraction of the maximum bar height (the same
    // for every bar, so colors line up in horizontal bands);
    // relFrac is the fraction along this particular bar (only the
    // relative Winamp FIRE style uses it).
    private void barColorAt(int palette, float absFrac, float relFrac,
                            float level, float[] out) {
        if (palette < 3) {
            gradient(absFrac, out);
        } else if (palette == 6) {
            voiceprintColor(absFrac, out);
        } else if (palette == 7) {
            rampAt(CYANPINK_PALETTE, absFrac, out);
        } else if (palette == 8) {
            rampAt(PULSEVIZ_PALETTE, absFrac, out);
        } else if (palette == 4) {
            // WINAMP FIRE: relative to the bar top.
            winampBarsColor(6, relFrac, level, out);
        } else {
            // WINAMP GRADIENT: absolute palette rows.
            winampBarsColor(5, absFrac, 1f, out);
        }
    }

    void drawBars() {
        int palette = settings.palette;
        float x0All = -0.94f;
        float step = 1.88f / BARS;
        float baseY = -0.78f;
        float maxH = 1.72f;
        // Reflection: the bars mirrored across the baseline,
        // compressed vertically by this factor and uniformly
        // darkened (same multiplier on every reflected segment).
        final float reflectionScale = 4f;
        final float reflectionDarken = 0.5f;
        final float reflectionAlpha = 0.5f;
        int vi = 0;
        for (int i = 0; i < BARS; i++) {
            float level = smooth[i];
            float h = Math.max((float) Math.pow(level, 0.85) * maxH, 0.012f);
            float x0 = x0All + i * step + step * 0.09f;
            float x1 = x0All + (i + 1) * step - step * 0.09f;
            if (palette == 5) {
                // WINAMP SOLID: one flat color per bar by level.
                winampBarsColor(7, 0f, level, barsBase);
                vi = quad(vi, x0, baseY, x1, baseY + h,
                        barsBase[0], barsBase[1], barsBase[2], 1f,
                        barsBase[0], barsBase[1], barsBase[2], 1f);
                vi = quad(vi, x0, baseY - h / reflectionScale, x1, baseY,
                        barsBase[0] * reflectionDarken,
                        barsBase[1] * reflectionDarken,
                        barsBase[2] * reflectionDarken, reflectionAlpha,
                        barsBase[0] * reflectionDarken,
                        barsBase[1] * reflectionDarken,
                        barsBase[2] * reflectionDarken, reflectionAlpha);
            } else {
                // Segmented by absolute height: the color at a given
                // height is the same for every bar (horizontal bands),
                // instead of stretching each bar's own gradient. Each
                // segment is emitted twice: once in the bar and once
                // mirrored below the baseline, compressed and darkened.
                int segs = 20;
                for (int s = 0; s < segs; s++) {
                    float t0 = s / (float) segs;
                    float t1 = (s + 1) / (float) segs;
                    barColorAt(palette, h * t0 / maxH, t0, level, barsBot);
                    barColorAt(palette, h * t1 / maxH, t1, level, barsTop);
                    vi = quad(vi, x0, baseY + h * t0, x1, baseY + h * t1,
                            barsBot[0], barsBot[1], barsBot[2], 1f,
                            barsTop[0], barsTop[1], barsTop[2], 1f);
                    vi = quad(vi, x0, baseY - h * t1 / reflectionScale,
                            x1, baseY - h * t0 / reflectionScale,
                            barsTop[0] * reflectionDarken,
                            barsTop[1] * reflectionDarken,
                            barsTop[2] * reflectionDarken, reflectionAlpha,
                            barsBot[0] * reflectionDarken,
                            barsBot[1] * reflectionDarken,
                            barsBot[2] * reflectionDarken, reflectionAlpha);
                }
            }
            float py = baseY + (float) Math.pow(peaks[i], 0.85) * maxH;
            vi = quad(vi, x0, py, x1, py + 0.014f,
                    1f, 1f, 1f, 0.85f, 1f, 1f, 1f, 0.85f);
        }
        drawColored(vi, -1);
    }

    void drawFlame() {
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = lastFlameMs == 0 ? 0.016f
                : Math.min((nowMs - lastFlameMs) / 1000f, 0.05f);
        lastFlameMs = nowMs;
        float baseY = -0.78f;
        float maxH = 1.72f;
        float step = 1.88f / BARS;
        // Spawn from bar tops, rate proportional to level.
        for (int i = 0; i < BARS; i++) {
            emitAcc[i] += smooth[i] * dt * 7f;
            while (emitAcc[i] >= 1f && flameAlive < FLAME_MAX) {
                emitAcc[i] -= 1f;
                int p = flameAlive++;
                float cx = -0.94f + (i + 0.5f) * step;
                float top = baseY + (float) Math.pow(smooth[i], 0.85) * maxH;
                fX[p] = cx + (flameRand.nextFloat() - 0.5f) * step * 0.7f;
                fY[p] = top;
                fVx[p] = (flameRand.nextFloat() - 0.5f) * 0.06f;
                fVy[p] = 0.38f + flameRand.nextFloat() * 0.30f + smooth[i] * 0.25f;
                fMaxLife[p] = 0.55f + flameRand.nextFloat() * 0.85f;
                fLife[p] = fMaxLife[p];
                fSize[p] = 0.013f + flameRand.nextFloat() * 0.017f;
            }
            if (emitAcc[i] > 4f) {
                emitAcc[i] = 4f;
            }
        }
        // Simulate: rise, buoyant acceleration, sinusoidal wander, drag.
        for (int p = flameAlive - 1; p >= 0; p--) {
            fLife[p] -= dt;
            if (fLife[p] <= 0f) {
                int last = --flameAlive;
                fX[p] = fX[last];
                fY[p] = fY[last];
                fVx[p] = fVx[last];
                fVy[p] = fVy[last];
                fLife[p] = fLife[last];
                fMaxLife[p] = fMaxLife[last];
                fSize[p] = fSize[last];
                continue;
            }
            fVy[p] += 0.55f * dt;
            fVx[p] += (float) Math.sin(nowMs * 0.004 + p * 1.7) * 0.35f * dt;
            fVx[p] *= Math.max(0f, 1f - 1.8f * dt);
            fX[p] += fVx[p] * dt;
            fY[p] += fVy[p] * dt;
        }
        int flameStyle = settings.palette + 2;
        boolean flameWinamp = settings.palette >= 3;
        int vi = 0;
        // Dim bars under the flames for structure.
        for (int i = 0; i < BARS; i++) {
            float h = Math.max((float) Math.pow(smooth[i], 0.85) * maxH, 0.012f);
            float x0 = -0.94f + i * step + step * 0.09f;
            float x1 = -0.94f + (i + 1) * step - step * 0.09f;
            if (flameWinamp) {
                if (flameStyle == 8) {
                    voiceprintColor(0f, barsBot);
                    voiceprintColor(smooth[i], barsTop);
                } else if (flameStyle == 9) {
                    rampAt(CYANPINK_PALETTE, 0f, barsBot);
                    rampAt(CYANPINK_PALETTE, smooth[i], barsTop);
                } else if (flameStyle == 10) {
                    rampAt(PULSEVIZ_PALETTE, 0f, barsBot);
                    rampAt(PULSEVIZ_PALETTE, smooth[i], barsTop);
                } else {
                    winampBarsColor(flameStyle, 0f, smooth[i], barsBot);
                    winampBarsColor(flameStyle, 1f, smooth[i], barsTop);
                }
                vi = quad(vi, x0, baseY, x1, baseY + h,
                        barsBot[0], barsBot[1], barsBot[2], 0.35f,
                        barsTop[0], barsTop[1], barsTop[2], 0.35f);
            } else {
                gradient(0f, barsBot);
                gradient(smooth[i], barsTop);
                vi = quad(vi, x0, baseY, x1, baseY + h,
                        barsBot[0], barsBot[1], barsBot[2], 0.35f,
                        barsTop[0], barsTop[1], barsTop[2], 0.35f);
            }
        }
        drawColored(vi, -1);
        vi = 0;
        float aspect = viewW > 0 ? (float) viewH / viewW : 1f;
        // Particles: glow pass, then core pass. Fire ramp by age:
        // white -> yellow -> orange -> deep red.
        for (int pass = 0; pass < 2; pass++) {
            float scalePass = pass == 0 ? 2.0f : 1f;
            float alphaPass = pass == 0 ? 0.10f : 0.95f;
            for (int p = 0; p < flameAlive; p++) {
                float ageFrac = 1f - fLife[p] / fMaxLife[p];
                float lifeCurve = (float) Math.sin(Math.PI * clamp01(ageFrac * 1.05f));
                float sizeGrow = (float) Math.pow(Math.sin(Math.PI
                        * clamp01(ageFrac * 1.1f)), 0.7);
                float s = fSize[p] * (0.55f + sizeGrow) * scalePass;
                float r;
                float g;
                float b;
                if (flameWinamp) {
                    if (flameStyle == 8) {
                        // Voiceprint: hot/young = white-yellow, old = purple.
                        voiceprintColor(1f - ageFrac, barsBot);
                    } else if (flameStyle == 9) {
                        rampAt(CYANPINK_PALETTE, 1f - ageFrac, barsBot);
                    } else if (flameStyle == 10) {
                        rampAt(PULSEVIZ_PALETTE, 1f - ageFrac, barsBot);
                    } else {
                        winampBarsColor(flameStyle, ageFrac, 1f, barsBot);
                        if (flameStyle == 7) {
                            // SOLID: pure palette steps, no interpolation.
                            float idx = Math.round(WINAMP_PALETTE_SPEC_BOTTOM - ageFrac * 15f);
                            winampPaletteAt(idx, barsBot);
                        }
                    }
                    r = barsBot[0];
                    g = barsBot[1];
                    b = barsBot[2];
                } else if (ageFrac < 0.35f) {
                    float t = ageFrac / 0.35f;
                    r = 1f;
                    g = 0.96f - 0.18f * t;
                    b = 0.85f - 0.60f * t;
                } else if (ageFrac < 0.7f) {
                    float t = (ageFrac - 0.35f) / 0.35f;
                    r = 1f;
                    g = 0.78f - 0.36f * t;
                    b = 0.25f - 0.17f * t;
                } else {
                    float t = (ageFrac - 0.7f) / 0.3f;
                    r = 1f - 0.45f * t;
                    g = 0.42f - 0.34f * t;
                    b = 0.08f - 0.06f * t;
                }
                float a = alphaPass * lifeCurve;
                float sx = s * aspect;
                vi = quad(vi, fX[p] - sx, fY[p] - s, fX[p] + sx, fY[p] + s,
                        r, g, b, a, r, g, b, a);
            }
        }
        drawColored(vi, -1, true);
        drawShockwaveRings(nowMs);
    }

    // Expanding teal rings on beat/drop events (shared beat state
    // from updateBeat); age from ringStartMs, amplitude from ringAmp.
    private void drawShockwaveRings(long nowMs) {
        float age = (nowMs - ringStartMs) / 1000f;
        if (age < 0f || age > 1.6f || ringAmp <= 0f) {
            return;
        }
        float radius = 0.06f + age * 0.55f;
        float alpha = (1f - age / 1.6f) * ringAmp * 0.8f;
        if (alpha <= 0f) {
            return;
        }
        int segs = 48;
        int vi = 0;
        float asp = viewW > 0 && viewH > 0 ? (float) viewH / viewW : 0.625f;
        for (int i = 0; i < segs; i++) {
            float a0 = i / (float) segs * (float) (Math.PI * 2.0);
            float a1 = (i + 1) / (float) segs * (float) (Math.PI * 2.0);
            float x0 = (float) Math.cos(a0) * radius * asp;
            float y0 = (float) Math.sin(a0) * radius + 0.05f;
            float x1 = (float) Math.cos(a1) * radius * asp;
            float y1 = (float) Math.sin(a1) * radius + 0.05f;
            vi = segQuad(vi, x0, y0, x1, y1, 0.1f, 0.7f, 0.65f, alpha,
                    0.1f, 0.7f, 0.65f, alpha, 0.004f);
        }
        drawColored(vi, -1);
    }

    void drawCurve() {
        int sub = 4;
        int pts = (BARS - 1) * sub + 1;
        for (int i = 0; i < pts; i++) {
            float pos = i / (float) sub;
            int idx = (int) pos;
            float frac = pos - idx;
            float p0 = smooth[Math.max(idx - 1, 0)];
            float p1 = smooth[idx];
            float p2 = smooth[Math.min(idx + 1, BARS - 1)];
            float p3 = smooth[Math.min(idx + 2, BARS - 1)];
            float v = 0.5f * (2 * p1 + (-p0 + p2) * frac
                    + (2 * p0 - 5 * p1 + 4 * p2 - p3) * frac * frac
                    + (-p0 + 3 * p1 - 3 * p2 + p3) * frac * frac * frac);
            curvePts[i] = clamp01(v);
        }
        float baseY = -0.78f;
        float maxH = 1.72f;
        gradient(0f, gradB);
        float botR = gradB[0] * 0.7f;
        float botG = gradB[1] * 0.7f;
        float botB = gradB[2] * 0.7f;
        int vi = 0;
        for (int i = 0; i < pts - 1; i++) {
            float x0 = -0.94f + 1.88f * i / (pts - 1);
            float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
            float h1 = curvePts[i + 1];
            gradient(h1, grad);
            vi = quad(vi, x0, baseY, x1, baseY + h1 * maxH,
                    botR, botG, botB, 1f,
                    grad[0], grad[1], grad[2], 1f);
        }
        for (int i = 0; i < pts - 1; i++) {
            float x0 = -0.94f + 1.88f * i / (pts - 1);
            float x1 = -0.94f + 1.88f * (i + 1) / (pts - 1);
            float y0 = baseY + curvePts[i] * maxH;
            float y1 = baseY + curvePts[i + 1] * maxH;
            gradient(curvePts[i], grad);
            float r0 = grad[0] + (1f - grad[0]) * 0.5f;
            float g0 = grad[1] + (1f - grad[1]) * 0.5f;
            float b0 = grad[2] + (1f - grad[2]) * 0.5f;
            gradient(curvePts[i + 1], grad);
            float r1 = grad[0] + (1f - grad[0]) * 0.5f;
            float g1 = grad[1] + (1f - grad[1]) * 0.5f;
            float b1 = grad[2] + (1f - grad[2]) * 0.5f;
            vi = quad(vi, x0, y0 - 0.005f, x1, y1 + 0.005f,
                    r0, g0, b0, 0.85f, r1, g1, b1, 0.85f);
        }
        drawColored(vi, -1);
    }

    private int fbFboA;
    private int fbTexA;
    private int fbFboB;
    private int fbTexB;
    private int fbQuadVbo;
    private int fbW2;
    private int fbH2;
    private boolean fbFlip;

    private void ensureFeedbackTarget() {
        if (fbTexA != 0 && fbW2 == viewW && fbH2 == viewH) {
            return;
        }
        int[] ids = new int[2];
        GLES20.glGenTextures(2, ids, 0);
        GLES20.glGenFramebuffers(2, fbIdsScratch, 0);
        fbTexA = ids[0];
        fbTexB = ids[1];
        fbFboA = fbIdsScratch[0];
        fbFboB = fbIdsScratch[1];
        int w = Math.max(1, viewW);
        int h = Math.max(1, viewH);
        setupFeedbackTarget(fbFboA, fbTexA, w, h);
        setupFeedbackTarget(fbFboB, fbTexB, w, h);
        fbW2 = w;
        fbH2 = h;
        if (fbQuadVbo == 0) {
            float zoom = 1.002f;
            float shiftY = 0.008f;
            float[] q = {
                    -zoom, -zoom + shiftY, 0f, 0f,
                    zoom, -zoom + shiftY, 1f, 0f,
                    zoom, zoom + shiftY, 1f, 1f,
                    -zoom, -zoom + shiftY, 0f, 0f,
                    zoom, zoom + shiftY, 1f, 1f,
                    -zoom, zoom + shiftY, 0f, 1f};
            java.nio.FloatBuffer qbuf = ByteBuffer.allocateDirect(q.length * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
            qbuf.put(q);
            qbuf.position(0);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, fbQuadVbo = createBuffer());
            GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, q.length * 4, qbuf,
                    GLES20.GL_STATIC_DRAW);
            GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        }
    }

    private final int[] fbIdsScratch = new int[2];

    private int createBuffer() {
        int[] ids = new int[1];
        GLES20.glGenBuffers(1, ids, 0);
        return ids[0];
    }

    static void setupFeedbackTarget(int fbo, int tex, int w, int h) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, fbo);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_LINEAR);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                w, h, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, null);
        GLES20.glFramebufferTexture2D(GLES20.GL_FRAMEBUFFER,
                GLES20.GL_COLOR_ATTACHMENT0, GLES20.GL_TEXTURE_2D, tex, 0);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    // Feedback smear over the spectrogram (PLAN: MilkDrop-style
    // feedback blur in GL): previous frame is redrawn decayed and
    // shifted into an FBO, the live spectrogram is blended over it
    // with a small alpha, then the result is presented. Ping-pong
    // targets avoid feedback loops.
    private final int[] fbBindingScratch = new int[1];
    private final int[] texFilterScratch = new int[1];

    void drawFeedback() {
        // Present into whatever is currently bound (the bloom scene
        // FBO when bloom is on, the default framebuffer otherwise);
        // binding 0 here made the bloom composite draw an empty
        // scene over the feedback result (mode 14 looked empty).
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        ensureFeedbackTarget();
        if (fbTexA == 0 || fbQuadVbo == 0 || progFb == 0) {
            drawSpectro();
            return;
        }
        int srcTex = fbFlip ? fbTexB : fbTexA;
        int dstFbo = fbFlip ? fbFboA : fbFboB;
        int dstTex = fbFlip ? fbTexA : fbTexB;
        fbFlip = !fbFlip;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, fbW2, fbH2);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, srcTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.98f);
        bindTexQuad(fbQuadVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glUseProgram(progFb);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glUniform1i(uTexFbLoc, 0);
        GLES20.glUniform1f(uAlphaLoc, 0.15f);
        bindTexQuad(texVbo, aPosFb, aUvFb);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosFb, aUvFb);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(progTex);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dstTex);
        GLES20.glUniform1f(uDimLoc, 1f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    private void bindTexQuad(int vbo) {
        bindTexQuad(vbo, aPosT, aUvT);
    }

    private void bindTexQuad(int vbo, int posLoc, int uvLoc) {
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, vbo);
        GLES20.glEnableVertexAttribArray(posLoc);
        GLES20.glVertexAttribPointer(posLoc, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(uvLoc);
        GLES20.glVertexAttribPointer(uvLoc, 2, GLES20.GL_FLOAT, false, 16, 8);
    }

    private void unbindTexQuad() {
        unbindTexQuad(aPosT, aUvT);
    }

    private void unbindTexQuad(int posLoc, int uvLoc) {
        GLES20.glDisableVertexAttribArray(posLoc);
        GLES20.glDisableVertexAttribArray(uvLoc);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
    }

    void drawSpectro() {
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texId);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, texVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    void drawWaterfall() {
        int vi = 0;
        for (int k = 0; k < FALL_K; k++) {
            long frame = histCount - 1 - k;
            float yOff = k * 0.0175f;
            float xOff = k * 0.010f;
            float sc = 1f - k * 0.005f;
            for (int f = 0; f < BARS; f++) {
                float lvl = histAt(f, frame);
                gradient(lvl, grad);
                verts[vi++] = -0.92f + (f / (float) (BARS - 1)) * 1.72f + xOff;
                verts[vi++] = -0.82f + yOff + lvl * 1.15f * sc;
                verts[vi++] = grad[0];
                verts[vi++] = grad[1];
                verts[vi++] = grad[2];
                verts[vi++] = 0.92f;
                verts[vi++] = 0f;
                verts[vi++] = 0f;
            }
        }
        drawColored(vi, waterfallIndexCount);
    }

    void drawWaveform() {
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int n = 1024;
        float midY = 0.02f;
        int vi = 0;
        vi = quad(vi, -0.96f, midY - 0.0025f, 0.96f, midY + 0.0025f,
                1f, 1f, 1f, 0.18f, 1f, 1f, 1f, 0.18f);
        for (int pass = 0; pass < 2; pass++) {
            float thick = pass == 0 ? 0.020f : 0.0075f;
            float alpha = pass == 0 ? 0.16f : 0.95f;
            for (int i = 0; i < n - 1; i++) {
                float x0 = -0.96f + 1.92f * i / (n - 1);
                float x1 = -0.96f + 1.92f * (i + 1) / (n - 1);
                float s0 = clamp01(Math.abs(waveScratch[2 * i]));
                float s1 = clamp01(Math.abs(waveScratch[2 * i + 2]));
                float y0 = midY + clampUnit(waveScratch[2 * i]) * 0.66f;
                float y1 = midY + clampUnit(waveScratch[2 * i + 2]) * 0.66f;
                gradient(s0, grad);
                float r0 = grad[0], g0 = grad[1], b0 = grad[2];
                gradient(s1, grad);
                vi = quad(vi, x0, y0 - thick, x1, y1 + thick,
                        r0, g0, b0, alpha, grad[0], grad[1], grad[2], alpha);
            }
        }
        drawColored(vi, -1);
    }

    private static float clampUnit(float v) {
        return v < -1f ? -1f : v > 1f ? 1f : v;
    }

    private int palQuad(int vi, float x0, float y0, float x1, float y1, int palIdx) {
        int rgb = WINAMP_PALETTE[Math.max(0, Math.min(WINAMP_PALETTE.length - 1, palIdx))];
        float r = ((rgb >> 16) & 0xFF) / 255f;
        float g = ((rgb >> 8) & 0xFF) / 255f;
        float b = (rgb & 0xFF) / 255f;
        return quad(vi, x0, y0, x1, y1, r, g, b, 1f, r, g, b, 1f);
    }

    private int drawClassicBackground(int vi) {
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        if (!transparent) {
            vi = palQuad(vi, CLASSIC_X0, CLASSIC_BASE_Y,
                    CLASSIC_X0 + CLASSIC_W, CLASSIC_BASE_Y + CLASSIC_H, 0);
        }
        for (int row = 0; row < CLASSIC_ROWS; row += 2) {
            for (int col = 0; col < CLASSIC_COLS; col += 2) {
                float x0 = CLASSIC_X0 + col * cw;
                float y0 = CLASSIC_BASE_Y + row * chf;
                vi = palQuad(vi, x0, y0, x0 + cw, y0 + chf, 1);
            }
        }
        return vi;
    }

    private float classicDtScale() {
        long nowMs = System.nanoTime() / 1_000_000L;
        if (lastClassicMs == 0) {
            lastClassicMs = nowMs;
            return 1f;
        }
        float s = (nowMs - lastClassicMs) / 16.6667f;
        lastClassicMs = nowMs;
        return s < 0f ? 0f : Math.min(s, 4f);
    }

    private static int classicCellIndex(int baseStyle, int row, int v) {
        int idx;
        if (baseStyle == 1) {
            idx = WINAMP_PALETTE_FIRE_TOP + (v - 1 - row);
        } else if (baseStyle == 2) {
            idx = WINAMP_PALETTE_SPEC_BOTTOM - v;
        } else {
            idx = WINAMP_PALETTE_SPEC_BOTTOM - row;
        }
        return Math.max(0, Math.min(WINAMP_PALETTE.length - 1, idx));
    }

    void drawWinampSpec() {
        int style = settings.styleOf(VizMode.WINAMP_SPEC);
        boolean full = style >= 3;
        int baseStyle = style % 3;
        if (full != classicWasFull) {
            Arrays.fill(classicBarPos, 0);
            Arrays.fill(classicPeakPos, 0);
            Arrays.fill(classicPeakVel, 0f);
            classicWasFull = full;
        }
        float scale = classicDtScale();
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        int bars = full ? BARS : CLASSIC_GROUPS;
        int vi = drawClassicBackground(0);
        for (int i = 0; i < bars; i++) {
            int vRaw;
            if (full) {
                vRaw = Math.round(clamp01(target[i]) * (CLASSIC_ROWS - 1));
            } else {
                int lo = i * BARS / CLASSIC_GROUPS;
                int hi = (i + 1) * BARS / CLASSIC_GROUPS;
                float sum = 0f;
                for (int b = lo; b < hi; b++) {
                    sum += target[b];
                }
                float avg = hi > lo ? sum / (hi - lo) : 0f;
                vRaw = Math.round(clamp01(avg) * (CLASSIC_ROWS - 1));
            }
            if (vRaw < 0) {
                vRaw = 0;
            } else if (vRaw > CLASSIC_ROWS - 1) {
                vRaw = CLASSIC_ROWS - 1;
            }
            int pos = classicBarPos[i];
            if ((vRaw << 4) < pos) {
                pos -= (int) (CLASSIC_FALLOFF * scale);
                if (pos < 0) {
                    pos = 0;
                }
            } else {
                pos = vRaw << 4;
            }
            classicBarPos[i] = pos;
            int v = pos >> 4;
            if (v > CLASSIC_ROWS - 1) {
                v = CLASSIC_ROWS - 1;
            }
            int peak = classicPeakPos[i];
            float vel = classicPeakVel[i];
            if (v * 256 >= peak) {
                peak = v * 256;
                vel = CLASSIC_PEAK_VELOCITY;
            }
            float x0;
            float x1;
            if (full) {
                float step = CLASSIC_W / BARS;
                x0 = CLASSIC_X0 + i * step;
                x1 = x0 + step;
            } else {
                int col0 = i * CLASSIC_GROUP_WIDTH;
                x0 = CLASSIC_X0 + col0 * cw;
                x1 = CLASSIC_X0 + (col0 + CLASSIC_GROUP_WIDTH - 1) * cw;
            }
            for (int row = 0; row < v; row++) {
                float y0 = CLASSIC_BASE_Y + row * chf;
                vi = palQuad(vi, x0, y0, x1, y0 + chf,
                        classicCellIndex(baseStyle, row, v));
            }
            int peakRow = peak >> 8;
            if (peakRow >= 0 && peakRow <= CLASSIC_ROWS - 1) {
                float py = CLASSIC_BASE_Y + peakRow * chf;
                vi = palQuad(vi, x0, py, x1, py + chf, WINAMP_PALETTE_PEAK);
            }
            peak -= (int) (vel * scale);
            vel *= (float) Math.pow(CLASSIC_PEAK_FALLOFF, scale);
            if (peak < 0) {
                peak = 0;
            }
            classicPeakPos[i] = peak;
            classicPeakVel[i] = vel;
        }
        drawColored(vi, -1);
    }

    void drawWinampScope() {
        int vi = drawClassicBackground(0);
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        int style = settings.styleOf(VizMode.WINAMP_SCOPE) % 3;
        float cw = CLASSIC_W / CLASSIC_COLS;
        float chf = CLASSIC_H / CLASSIC_ROWS;
        int lastV = -1;
        for (int i = 0; i < CLASSIC_SCOPE_POINTS; i++) {
            int idx = (int) ((long) i * waveScratch.length / CLASSIC_SCOPE_POINTS);
            float s = idx < waveScratch.length ? waveScratch[idx] : 0f;
            int b = Math.round(clampUnit(s) * CLASSIC_WAVE_FULL_SCALE);
            if (b < -CLASSIC_WAVE_FULL_SCALE) {
                b = -CLASSIC_WAVE_FULL_SCALE;
            } else if (b > CLASSIC_WAVE_FULL_SCALE - 1) {
                b = CLASSIC_WAVE_FULL_SCALE - 1;
            }
            int v = b + CLASSIC_ROWS / 2;
            if (v < 0) {
                v = 0;
            } else if (v > CLASSIC_ROWS - 1) {
                v = CLASSIC_ROWS - 1;
            }
            int cIdx = WINAMP_PALETTE_OSC_BASE
                    + Math.abs(v / 2 - CLASSIC_ROWS / 4);
            float x0 = CLASSIC_X0 + i * cw;
            float x1 = x0 + cw;
            if (style == 0 || lastV < 0) {
                float y0 = CLASSIC_BASE_Y + v * chf;
                vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
            } else if (style == 1) {
                int lo = Math.min(lastV, v);
                int hi = Math.max(lastV, v);
                for (int r = lo; r <= hi; r++) {
                    float y0 = CLASSIC_BASE_Y + r * chf;
                    vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
                }
            } else {
                int lo = v >= CLASSIC_ROWS / 2 ? CLASSIC_ROWS / 2 : v;
                int hi = v >= CLASSIC_ROWS / 2 ? v : CLASSIC_ROWS / 2 - 1;
                for (int r = lo; r <= hi; r++) {
                    float y0 = CLASSIC_BASE_Y + r * chf;
                    vi = palQuad(vi, x0, y0, x1, y0 + chf, cIdx);
                }
            }
            lastV = v;
        }
        drawColored(vi, -1);
    }

    private void buildTinyLut() {
        for (int i = 0; i < 256; i++) {
            float r;
            float g;
            float b;
            if (i == 0) {
                r = 0f;
                g = 0f;
                b = 0f;
            } else if (i > 240) {
                r = 1f;
                g = 1f;
                b = 1f;
            } else {
                int seg = Math.min((i - 1) / 60, TINY_PRINT_STOPS.length - 2);
                float f = (i - 1 - seg * 60) / 60f;
                int[] a = TINY_PRINT_STOPS[seg];
                int[] c = TINY_PRINT_STOPS[seg + 1];
                r = (a[0] + (c[0] - a[0]) * f) / 255f;
                g = (a[1] + (c[1] - a[1]) * f) / 255f;
                b = (a[2] + (c[2] - a[2]) * f) / 255f;
            }
            lut[i * 4] = (byte) (r * 255f);
            lut[i * 4 + 1] = (byte) (g * 255f);
            lut[i * 4 + 2] = (byte) (b * 255f);
            lut[i * 4 + 3] = (byte) 0xFF;
            float restored = (float) Math.pow(i / LEVEL_STEP_MAX,
                    LEVEL_RESTORE_EXP);
            tinyRestore[i] = (byte) Math.round(restored * LEVEL_STEP_MAX);
        }
    }

    private static float tinyStop(int[][] stops, float t, int ch) {
        float c = clamp01(t) * (stops.length - 1);
        int i = Math.min((int) c, stops.length - 2);
        float f = c - i;
        return (stops[i][ch] + (stops[i + 1][ch] - stops[i][ch]) * f) / 255f;
    }

    void drawTinyPrint() {
        drawSpectro();
    }

    void drawTinyCombo() {
        float scale = classicDtScale();
        float step = CLASSIC_W / TINY_COLUMNS;
        float botR = tinyStop(TINY_ANALYZER_STOPS, 0f, 0);
        float botG = tinyStop(TINY_ANALYZER_STOPS, 0f, 1);
        float botB = tinyStop(TINY_ANALYZER_STOPS, 0f, 2);
        int vi = 0;
        for (int col = 0; col < TINY_COLUMNS; col++) {
            float frac = TINY_COLUMNS > 1 ? col / (float) (TINY_COLUMNS - 1) : 0f;
            float bandPos = frac * (BARS - 1);
            int b0 = (int) bandPos;
            int b1 = Math.min(b0 + 1, BARS - 1);
            float bf = bandPos - b0;
            float level = target[b0] * (1f - bf) + target[b1] * bf;
            float linear = (float) Math.pow(clamp01(level),
                    LEVEL_RESTORE_EXP);
            float tilt = 0.5f + 5f * frac;
            float hNorm = clamp01(linear * 255f * tilt / 127f);
            float fallen = Math.max(hNorm,
                    tinyBarPos[col] - TINY_FALLOFF_STEP * scale);
            tinyBarPos[col] = fallen;
            tinyPeakTimer[col] = Math.min(255f,
                    tinyPeakTimer[col] + TINY_PEAK_TIMER_RATE * scale);
            float peak2 = tinyPeak[col];
            if (peak2 < tinyPeakTimer[col] / 32f) {
                peak2 = 0f;
            } else {
                peak2 -= (tinyPeakTimer[col] / 32f) * scale;
            }
            float lUnits = fallen * 127f;
            if (lUnits * 2 > peak2) {
                tinyPeakTimer[col] = 0f;
                peak2 = lUnits * 2;
            }
            tinyPeak[col] = peak2;
            float x0 = CLASSIC_X0 + col * step;
            float x1 = x0 + step * 0.9f;
            float topR = tinyStop(TINY_ANALYZER_STOPS, fallen, 0);
            float topG = tinyStop(TINY_ANALYZER_STOPS, fallen, 1);
            float topB = tinyStop(TINY_ANALYZER_STOPS, fallen, 2);
            vi = quad(vi, x0, CLASSIC_BASE_Y, x1,
                    CLASSIC_BASE_Y + fallen * CLASSIC_H,
                    botR, botG, botB, 1f, topR, topG, topB, 1f);
            float peakNorm = (peak2 / 2f) / 127f;
            if (peakNorm >= fallen && peakNorm <= 1f) {
                float py = CLASSIC_BASE_Y + peakNorm * CLASSIC_H;
                vi = quad(vi, x0, py, x1, py + 0.012f,
                        1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f);
            }
        }
        boolean ok = PlaybackService.copyWaveform(waveScratch);
        if (!ok) {
            Arrays.fill(waveScratch, 0f);
        }
        float centerY = CLASSIC_BASE_Y + CLASSIC_H * 0.5f;
        float amp = CLASSIC_H * TINY_SCOPE_FRACTION * 0.5f;
        int points = TINY_COLUMNS * 2;
        float prevX = CLASSIC_X0;
        float prevY = centerY;
        boolean first = true;
        for (int i = 0; i < points; i++) {
            float fx = CLASSIC_X0 + CLASSIC_W * i / (float) (points - 1);
            int idx = (int) ((long) i * waveScratch.length / points);
            float s = idx < waveScratch.length ? clampUnit(waveScratch[idx]) : 0f;
            float y = centerY + s * amp;
            if (!first) {
                float y0 = Math.min(prevY, y) - 0.004f;
                float y1 = Math.max(prevY, y) + 0.004f;
                vi = quad(vi, prevX, y0, fx, y1,
                        1f, 1f, 1f, 1f, 1f, 1f, 1f, 1f);
            }
            prevX = fx;
            prevY = y;
            first = false;
        }
        drawColored(vi, -1);
    }

    private void uploadFxTexture(int[] argb, int w, int h) {
        int pixels = Math.min(argb.length, w * h);
        for (int i = 0; i < pixels; i++) {
            int c = argb[i];
            int o = i * RGBA_CHANNELS;
            fxArr[o] = (byte) ((c >> 16) & 0xFF);
            fxArr[o + 1] = (byte) ((c >> 8) & 0xFF);
            fxArr[o + 2] = (byte) (c & 0xFF);
            fxArr[o + 3] = (byte) 0xFF;
        }
        int bytes = pixels * RGBA_CHANNELS;
        fxTexData.clear();
        fxTexData.put(fxArr, 0, bytes);
        fxTexData.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        if (w != fxTexW || h != fxTexH) {
            GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                    w, h, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, fxTexData);
            fxTexW = w;
            fxTexH = h;
        } else {
            GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0, w, h,
                    GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, fxTexData);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private void drawFxTexture() {
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, fxTexId);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, fxVbo);
        GLES20.glEnableVertexAttribArray(aPosT);
        GLES20.glVertexAttribPointer(aPosT, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glEnableVertexAttribArray(aUvT);
        GLES20.glVertexAttribPointer(aUvT, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(aPosT);
        GLES20.glDisableVertexAttribArray(aUvT);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    // Vectorscope (Lissajous): X = L-R, Y = L+R of the newest stereo
    // samples; newest points brightest, theme gradient by intensity.
    void drawVector() {
        float aspect = viewW > 0 ? (float) viewH / viewW : 1f;
        float sr = stops[1][0];
        float sg = stops[1][1];
        float sb = stops[1][2];
        int vi = 0;
        float t = 0.004f;
        vi = quad(vi, -0.88f, -t, 0.88f, t, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        vi = quad(vi, -t, -0.88f, t, 0.88f, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        vi = quad(vi, -0.88f, 0.88f - t, 0.88f, 0.88f, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        vi = quad(vi, -0.88f, -0.88f, 0.88f, -0.88f + t, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        vi = quad(vi, -0.88f, -0.88f, -0.88f + t, 0.88f, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        vi = quad(vi, 0.88f - t, -0.88f, 0.88f, 0.88f, sr, sg, sb, 0.25f, sr, sg, sb, 0.25f);
        drawColored(vi, -1);
        vi = 0;
        if (PlaybackService.copyStereoWaveform(stereoScratch)) {
            int frames = stereoScratch.length / 2;
            float peak = 0f;
            for (int i = 0; i < frames; i++) {
                float amp = (Math.abs(stereoScratch[2 * i])
                        + Math.abs(stereoScratch[2 * i + 1])) * 0.5f;
                if (amp > peak) {
                    peak = amp;
                }
            }
            // AGC like the spectrum peakRef: quiet passages fill the frame.
            float gain = peak > 1e-4f ? Math.min(6f, 0.85f / peak) : 1f;
            if (gain < 1f) {
                gain = 1f;
            }
            // Continuous trace (like an analog scope): thick segment
            // quads between consecutive samples instead of point
            // sprites, which rasterize as tiny squares.
            float halfW = 0.0035f;
            float prevX = 0f;
            float prevY = 0f;
            float prevR = 0f;
            float prevG = 0f;
            float prevB = 0f;
            float prevA = 0f;
            for (int i = 0; i < frames; i++) {
                float l = stereoScratch[2 * i];
                float r = stereoScratch[2 * i + 1];
                float x = (l - r) * 0.84f * gain;
                float y = (l + r) * 0.84f * gain;
                float amp = (Math.abs(l) + Math.abs(r)) * 0.5f * gain;
                float intensity = clamp01((float) Math.pow(amp, 0.55));
                gradient(intensity, grad);
                float age = frames > 1 ? i / (float) (frames - 1) : 1f;
                float a = 0.25f + 0.75f * age;
                if (i > 0) {
                    float dx = x - prevX;
                    float dy = y - prevY;
                    float len = (float) Math.sqrt(dx * dx + dy * dy);
                    float nx = halfW;
                    float ny = 0f;
                    if (len > 1e-6f) {
                        nx = -dy / len * halfW;
                        ny = dx / len * halfW;
                    }
                    verts[vi++] = prevX + nx; verts[vi++] = prevY + ny;
                    verts[vi++] = prevR; verts[vi++] = prevG; verts[vi++] = prevB;
                    verts[vi++] = prevA; verts[vi++] = 0f; verts[vi++] = 0f;
                    verts[vi++] = prevX - nx; verts[vi++] = prevY - ny;
                    verts[vi++] = prevR; verts[vi++] = prevG; verts[vi++] = prevB;
                    verts[vi++] = prevA; verts[vi++] = 0f; verts[vi++] = 0f;
                    verts[vi++] = x - nx; verts[vi++] = y - ny;
                    verts[vi++] = grad[0]; verts[vi++] = grad[1]; verts[vi++] = grad[2];
                    verts[vi++] = a; verts[vi++] = 0f; verts[vi++] = 0f;
                    verts[vi++] = prevX + nx; verts[vi++] = prevY + ny;
                    verts[vi++] = prevR; verts[vi++] = prevG; verts[vi++] = prevB;
                    verts[vi++] = prevA; verts[vi++] = 0f; verts[vi++] = 0f;
                    verts[vi++] = x - nx; verts[vi++] = y - ny;
                    verts[vi++] = grad[0]; verts[vi++] = grad[1]; verts[vi++] = grad[2];
                    verts[vi++] = a; verts[vi++] = 0f; verts[vi++] = 0f;
                    verts[vi++] = x + nx; verts[vi++] = y + ny;
                    verts[vi++] = grad[0]; verts[vi++] = grad[1]; verts[vi++] = grad[2];
                    verts[vi++] = a; verts[vi++] = 0f; verts[vi++] = 0f;
                }
                prevX = x;
                prevY = y;
                prevR = grad[0];
                prevG = grad[1];
                prevB = grad[2];
                prevA = a;
            }
        }
        drawColored(vi, -1);
    }

    private boolean vuWinamp;
    private int vuStyle;
    private final float[] vuSegRgb = new float[3];
    private static final float[] ZONE_GREEN = {0.12f, 0.85f, 0.35f};
    private static final float[] ZONE_YELLOW = {0.95f, 0.80f, 0.15f};
    private static final float[] ZONE_RED = {0.92f, 0.22f, 0.18f};

    private float[] terrainPx;
    private float[] terrainPy;
    private float[] terrainLev;

    // 3D spectrogram terrain (pulseviz-style): the level history is a
    // heightfield over (frequency x time) drawn as glowing line
    // strips along frequency per time row, from a grazing camera.
    // Colours come from the theme gradient by height, so every
    // palette style (themes, Winamp, Voiceprint, Cyan Pink, Pulseviz)
    // applies. Wireframe (not filled) avoids painter-order artifacts
    // that made a filled mesh look glitchy.
    void drawTerrain() {
        final int steps = 120;
        final int skip = 3;
        int nf = BARS;
        if (terrainPx == null || terrainPx.length < steps * nf) {
            terrainPx = new float[steps * nf];
            terrainPy = new float[steps * nf];
            terrainLev = new float[steps * nf];
        }
        float yaw = -0.35f;
        float tilt = 1.35f;
        float cy = (float) Math.cos(yaw);
        float sy = (float) Math.sin(yaw);
        float cx = (float) Math.cos(tilt);
        float sx = (float) Math.sin(tilt);
        long nowFrame = histCount - 1;
        for (int s = 0; s < steps; s++) {
            long frame = nowFrame - (long) s * skip;
            float z3 = (0.5f - (steps > 1 ? s / (float) (steps - 1) : 0f)) * 1.9f;
            for (int f = 0; f < nf; f++) {
                float level = clamp01(histAt(f, frame));
                int idx = s * nf + f;
                terrainLev[idx] = level;
                float x3 = ((nf > 1 ? f / (float) (nf - 1) : 0f) - 0.5f) * 1.9f;
                float y3 = level * 1.15f;
                float x1 = x3 * cy + z3 * sy;
                float z1 = -x3 * sy + z3 * cy;
                float y2 = y3 * cx - z1 * sx;
                float z2 = y3 * sx + z1 * cx;
                float persp = 3.4f / (3.4f + z2);
                terrainPx[idx] = x1 * persp * 0.90f;
                terrainPy[idx] = y2 * persp * 0.90f + 0.06f;
            }
        }
        int vi = 0;
        float halfW = 0.0016f;
        // Oldest rows first (painter order for the tilted slab).
        for (int s = steps - 1; s >= 0; s--) {
            for (int f = 0; f < nf - 1; f++) {
                int a = s * nf + f;
                int b = a + 1;
                float x0 = terrainPx[a];
                float y0 = terrainPy[a];
                float x1 = terrainPx[b];
                float y1 = terrainPy[b];
                float dx = x1 - x0;
                float dy = y1 - y0;
                float len = (float) Math.sqrt(dx * dx + dy * dy);
                float nx = 0f;
                float ny = halfW;
                if (len > 1e-6f) {
                    nx = -dy / len * halfW;
                    ny = dx / len * halfW;
                }
                gradient(terrainLev[a], grad);
                float r0 = grad[0];
                float g0 = grad[1];
                float b0 = grad[2];
                gradient(terrainLev[b], grad);
                float r1 = grad[0];
                float g1 = grad[1];
                float b1 = grad[2];
                verts[vi++] = x0 + nx; verts[vi++] = y0 + ny;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x0 - nx; verts[vi++] = y0 - ny;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 - nx; verts[vi++] = y1 - ny;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x0 + nx; verts[vi++] = y0 + ny;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 - nx; verts[vi++] = y1 - ny;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 + nx; verts[vi++] = y1 + ny;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 1f;
                verts[vi++] = 0f; verts[vi++] = 0f;
            }
        }
        drawColored(vi, -1);
    }

    // --- Flyover mountains (gabemcarvalho technique): procedural
    // Perlin terrain streaming under a forward camera; three noise
    // layers are scaled by PID-smoothed low/mid/high band energies.
    private static final int[] PERLIN_PERM = buildPermutation();

    private static int[] buildPermutation() {
        int[] p = new int[256];
        for (int i = 0; i < 256; i++) {
            p[i] = i;
        }
        java.util.Random rnd = new java.util.Random(20261214L);
        for (int i = 255; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            int t = p[i];
            p[i] = p[j];
            p[j] = t;
        }
        int[] perm = new int[512];
        for (int i = 0; i < 512; i++) {
            perm[i] = p[i & 255];
        }
        return perm;
    }

    private static float fadeT(float t) {
        return t * t * t * (t * (t * 6f - 15f) + 10f);
    }

    private static float grad2(int hash, float x, float y) {
        switch (hash & 7) {
            case 0: return x + y;
            case 1: return x - y;
            case 2: return -x + y;
            case 3: return -x - y;
            case 4: return x;
            case 5: return -x;
            case 6: return y;
            default: return -y;
        }
    }

    private static float perlin2(float x, float y) {
        int xf = (int) Math.floor(x);
        int yf = (int) Math.floor(y);
        float u = x - xf;
        float v = y - yf;
        int xi = xf & 255;
        int yi = yf & 255;
        int aa = PERLIN_PERM[PERLIN_PERM[xi] + yi];
        int ab = PERLIN_PERM[PERLIN_PERM[xi] + yi + 1];
        int ba = PERLIN_PERM[PERLIN_PERM[xi + 1] + yi];
        int bb = PERLIN_PERM[PERLIN_PERM[xi + 1] + yi + 1];
        float u2 = fadeT(u);
        float v2 = fadeT(v);
        float x1 = grad2(aa, u, v);
        float x2 = grad2(ba, u - 1f, v);
        float y1 = grad2(ab, u, v - 1f);
        float y2 = grad2(bb, u - 1f, v - 1f);
        float top = x1 + u2 * (x2 - x1);
        float bot = y1 + u2 * (y2 - y1);
        return top + v2 * (bot - top);
    }

    // fBm in roughly [0,1] for the requested octave count.
    private static float fbm01(float x, float y, int octaves) {
        float sum = 0f;
        float amp = 0.5f;
        float norm = 0f;
        for (int o = 0; o < octaves; o++) {
            sum += amp * (perlin2(x, y) * 0.5f + 0.5f);
            norm += amp;
            x *= 2f;
            y *= 2f;
            amp *= 0.5f;
        }
        return norm > 0f ? sum / norm : 0f;
    }

    // PID band controllers (kP/kI/kD and total-error decay as in the
    // reference); state layout: [value, target, total, lastError].
    private final double[] flyPidLow = new double[4];
    private final double[] flyPidMid = new double[4];
    private final double[] flyPidHi = new double[4];
    private long flyLastMs;
    private float flyScroll;

    private static void pidStep(double[] s) {
        double error = s[1] - s[0];
        s[2] += error;
        double p = 0.16 * error;
        double i = 0.12 * s[2];
        double d = 0.08 * (error - s[3]);
        s[3] = error;
        s[2] *= 0.8;
        s[0] += p + i + d;
    }

    // Procedural Perlin mountains with a forward flythrough camera,
    // after gabemcarvalho/opengl-audio-visualizer: three noise layers
    // scaled by PID-smoothed low/mid/high energies, filled mesh plus
    // a brighter wireframe pass, additive-ish against the clear color.
    void drawFlyover() {
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = flyLastMs == 0 ? 0.016f
                : Math.min((nowMs - flyLastMs) / 1000f, 0.1f);
        flyLastMs = nowMs;
        flyScroll += dt * 0.9f;
        float lo = 0;
        float mid = 0;
        float hi = 0;
        for (int i = 0; i < BARS; i++) {
            if (i < 14) {
                lo += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            } else {
                hi += smooth[i];
            }
        }
        flyPidLow[1] = lo / 14f * 2.4;
        flyPidMid[1] = mid / 24f * 2.4;
        flyPidHi[1] = hi / 18f * 2.4;
        pidStep(flyPidLow);
        pidStep(flyPidMid);
        pidStep(flyPidHi);
        float gLow = (float) flyPidLow[0];
        float gMid = (float) flyPidMid[0];
        float gHi = (float) flyPidHi[0];

        final int nx = 48;
        final int nz = 36;
        final float camY = 0.55f;
        float[] pxs = terrainPx;
        float[] pys = terrainPy;
        float[] levs = terrainLev;
        if (pxs == null || pxs.length < nx * nz) {
            pxs = terrainPx = new float[nx * nz];
            pys = terrainPy = new float[nx * nz];
            levs = terrainLev = new float[nx * nz];
        }
        for (int j = 0; j < nz; j++) {
            float depthT = nz > 1 ? j / (float) (nz - 1) : 0f;
            float dist = 0.8f + depthT * 6.0f;
            float nzCoord = depthT * 6.0f + flyScroll;
            for (int i = 0; i < nx; i++) {
                float t = nx > 1 ? i / (float) (nx - 1) : 0f;
                float x = (t - 0.5f) * 4.4f;
                float profile = 1f + (float) Math.sin(Math.PI * t * 3.0)
                        - (float) Math.cos(Math.PI * t * 2.0)
                        - (float) Math.sin(Math.PI * t);
                float n1 = Math.max(fbm01(x / 0.75f, nzCoord / 0.75f, 1) * 10f - 4f, 0f) * 1.5f;
                float n2 = fbm01(x / 0.375f, nzCoord / 0.375f, 1) * 5f - 3f;
                float n3 = fbm01(x / 0.1875f, nzCoord / 0.1875f, 1) * 4f - 1f;
                float h = profile * (gLow * n1 + gMid * n2 + gHi * n3) * 0.26f;
                float persp = 1.15f / dist;
                int idx = j * nx + i;
                pxs[idx] = x * persp;
                pys[idx] = (h - camY) * persp + 0.18f;
                levs[idx] = clamp01(h * 1.05f);
            }
        }
        int vi = 0;
        for (int j = nz - 1; j > 0; j--) {
            for (int i = 0; i < nx - 1; i++) {
                int a = j * nx + i;
                int b = a + 1;
                int c = a - nx;
                int d = c + 1;
                vi = terrainTri(vi, a, b, d);
                vi = terrainTri(vi, a, d, c);
            }
        }
        drawColored(vi, -1);
        // Wireframe overlay pass (brighter, like the reference).
        vi = 0;
        float halfW = 0.0012f;
        for (int j = nz - 1; j >= 0; j--) {
            for (int i = 0; i < nx - 1; i++) {
                int a = j * nx + i;
                int b = a + 1;
                float x0 = pxs[a];
                float y0 = pys[a];
                float x1 = pxs[b];
                float y1 = pys[b];
                float dx = x1 - x0;
                float dy = y1 - y0;
                float len = (float) Math.sqrt(dx * dx + dy * dy);
                float offx = 0f;
                float offy = halfW;
                if (len > 1e-6f) {
                    offx = -dy / len * halfW;
                    offy = dx / len * halfW;
                }
                gradient(levs[a], grad);
                float r0 = Math.min(1f, grad[0] * 1.5f);
                float g0 = Math.min(1f, grad[1] * 1.5f);
                float b0 = Math.min(1f, grad[2] * 1.5f);
                gradient(levs[b], grad);
                float r1 = Math.min(1f, grad[0] * 1.5f);
                float g1 = Math.min(1f, grad[1] * 1.5f);
                float b1 = Math.min(1f, grad[2] * 1.5f);
                verts[vi++] = x0 + offx; verts[vi++] = y0 + offy;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x0 - offx; verts[vi++] = y0 - offy;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 - offx; verts[vi++] = y1 - offy;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x0 + offx; verts[vi++] = y0 + offy;
                verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 - offx; verts[vi++] = y1 - offy;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
                verts[vi++] = x1 + offx; verts[vi++] = y1 + offy;
                verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = 0.55f;
                verts[vi++] = 0f; verts[vi++] = 0f;
            }
        }
        drawColored(vi, -1);
    }

    private int terrainTri(int vi, int i0, int i1, int i2) {
        vi = terrainVert(vi, i0);
        vi = terrainVert(vi, i1);
        vi = terrainVert(vi, i2);
        return vi;
    }

    private int terrainVert(int vi, int id) {
        gradient(terrainLev[id], grad);
        verts[vi++] = terrainPx[id];
        verts[vi++] = terrainPy[id];
        verts[vi++] = grad[0];
        verts[vi++] = grad[1];
        verts[vi++] = grad[2];
        verts[vi++] = 1f;
        verts[vi++] = 0f;
        verts[vi++] = 0f;
        return vi;
    }

    // --- Gray-Scott reaction-diffusion (Rhythmic-diffusion technique):
    // two chemicals on a 160x120 CPU grid, mip-style laplacian 0.05/0.2,
    // feed/kill modulated by smoothed bass/high band energies.
    private static final int SIM_W = 160;
    private static final int SIM_H = 120;
    private float[] gsA;
    private float[] gsB;
    private float[] gsA2;
    private float[] gsB2;
    private int[] simPixels;
    private float diffBassEma;
    private float diffFeedBias;
    private long diffLastSeedMs;

    private void seedDiffusion() {
        gsA = new float[SIM_W * SIM_H];
        gsB = new float[SIM_W * SIM_H];
        gsA2 = new float[SIM_W * SIM_H];
        gsB2 = new float[SIM_W * SIM_H];
        simPixels = new int[SIM_W * SIM_H];
        Arrays.fill(gsA, 1f);
        java.util.Random rnd = new java.util.Random(4242L);
        seedDisc(SIM_W / 2, SIM_H / 2, 7);
        for (int i = 0; i < 40; i++) {
            seedDisc(4 + rnd.nextInt(SIM_W - 8), 4 + rnd.nextInt(SIM_H - 8),
                    1 + rnd.nextInt(3));
        }
    }

    private void seedDisc(int cx, int cy, int radius) {
        for (int y = -radius; y <= radius; y++) {
            for (int x = -radius; x <= radius; x++) {
                if (x * x + y * y > radius * radius) {
                    continue;
                }
                int px = cx + x;
                int py = cy + y;
                if (px < 0 || py < 0 || px >= SIM_W || py >= SIM_H) {
                    continue;
                }
                int idx = py * SIM_W + px;
                gsA[idx] = 0.25f;
                gsB[idx] = 1f;
            }
        }
    }

    void drawDiffusion() {
        if (gsA == null) {
            seedDiffusion();
        }
        float bass = 0;
        float high = 0;
        for (int i = 0; i < 6 && i < BARS; i++) {
            bass += smooth[i];
        }
        bass /= 6f;
        for (int i = 38; i < BARS; i++) {
            high += smooth[i];
        }
        high /= Math.max(1, BARS - 38);
        // Wide feed/kill swing crosses pattern regimes (spots <->
        // stripes <-> waves) so the field keeps morphing instead of
        // settling into a static Turing pattern; slow drift on top.
        float tSec = System.nanoTime() / 1e9f;
        float feed = 0.046f + bass * 0.010f + (float) Math.sin(tSec * 0.23) * 0.002f
                + diffFeedBias;
        feed = Math.max(0.038f, Math.min(0.054f, feed));
        float kill = 0.061f + high * 0.010f - bass * 0.003f;
        kill = Math.max(0.055f, Math.min(0.068f, kill));
        // Bass-spike injection (their shape hooks): fresh B seeds on
        // strong low-end transients keep new structures growing.
        diffBassEma += (bass - diffBassEma) * 0.08f;
        long nowMs = System.nanoTime() / 1_000_000L;
        if (bass > diffBassEma * 1.35f + 0.04f && nowMs - diffLastSeedMs > 280) {
            diffLastSeedMs = nowMs;
            java.util.Random rnd = new java.util.Random(nowMs);
            int n = 2 + rnd.nextInt(4);
            for (int i = 0; i < n; i++) {
                seedDisc(4 + rnd.nextInt(SIM_W - 8), 4 + rnd.nextInt(SIM_H - 8),
                        2 + rnd.nextInt(3));
            }
        }
        float da = 1.0f;
        float db = 0.5f;
        for (int step = 0; step < 6; step++) {
            for (int y = 0; y < SIM_H; y++) {
                int ym = (y - 1 + SIM_H) % SIM_H;
                int yp = (y + 1) % SIM_H;
                int row = y * SIM_W;
                int rowM = ym * SIM_W;
                int rowP = yp * SIM_W;
                for (int x = 0; x < SIM_W; x++) {
                    int xm = (x - 1 + SIM_W) % SIM_W;
                    int xp = (x + 1) % SIM_W;
                    float lapA = gsA[rowM + xm] * 0.05f + gsA[rowM + x] * 0.2f
                            + gsA[rowM + xp] * 0.05f
                            + gsA[row + xm] * 0.2f - gsA[row + x]
                            + gsA[row + xp] * 0.2f
                            + gsA[rowP + xm] * 0.05f + gsA[rowP + x] * 0.2f
                            + gsA[rowP + xp] * 0.05f;
                    float lapB = gsB[rowM + xm] * 0.05f + gsB[rowM + x] * 0.2f
                            + gsB[rowM + xp] * 0.05f
                            + gsB[row + xm] * 0.2f - gsB[row + x]
                            + gsB[row + xp] * 0.2f
                            + gsB[rowP + xm] * 0.05f + gsB[rowP + x] * 0.2f
                            + gsB[rowP + xp] * 0.05f;
                    float a = gsA[row + x];
                    float b = gsB[row + x];
                    float abb = a * b * b;
                    float na = a + da * lapA - abb + feed * (1f - a);
                    float nb = b + db * lapB + abb - (kill + feed) * b;
                    gsA2[row + x] = na < 0.01f ? 0.01f : Math.min(na, 1f);
                    gsB2[row + x] = nb < 0.01f ? 0.01f : Math.min(nb, 1f);
                }
            }
            float[] ta = gsA;
            gsA = gsA2;
            gsA2 = ta;
            float[] tb = gsB;
            gsB = gsB2;
            gsB2 = tb;
        }
        double meanB = 0;
        for (int i = 0; i < simPixels.length; i++) {
            float bv = gsB[i];
            meanB += bv;
            int idx = (int) (clamp01(bv) * 255f);
            int o = idx * 4;
            simPixels[i] = 0xFF000000
                    | ((lut[o] & 0xFF) << 16)
                    | ((lut[o + 1] & 0xFF) << 8)
                    | (lut[o + 2] & 0xFF);
        }
        // Coverage regulator: keep mean B near the stripe regime so
        // the field neither dies out nor floods to uniform B.
        meanB /= simPixels.length;
        diffFeedBias = Math.max(-0.008f, Math.min(0.008f,
                diffFeedBias + (float) ((0.32 - meanB) * 0.004)));
        uploadFxTexture(simPixels, SIM_W, SIM_H);
        drawFxTexture();
    }

    // Aurora curtains fullscreen shader driven by live band
    // energies; beat events pulse the shader and spawn shockwave
    // rings in-shader (ring age/amplitude uniforms).
    void drawAurora() {
        if (progAurora == 0) {
            return;
        }
        long nowMs = System.nanoTime() / 1_000_000L;
        if (auroraStartMs == 0) {
            auroraStartMs = nowMs;
        }
        float bass = 0;
        float mid = 0;
        float high = 0;
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
            if (i < 6) {
                bass += smooth[i];
            } else if (i >= 14 && i < 38) {
                mid += smooth[i];
            } else if (i >= 38) {
                high += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        high /= Math.max(1, BARS - 38);
        overall /= Math.max(1, BARS);
        float dt = dtSec();
        // Raw loudness from VU RMS dBFS drives the energy uniforms:
        // AGC-normalized band levels alone barely change with the
        // music, which made the aurora look unresponsive.
        float vu01 = 0f;
        if (PlaybackService.copyVuDb(vuTarget)) {
            vu01 = clamp01((vuTarget[2] + 50f) / 45f);
        }
        float bassEff = clamp01(bass * 0.55f + vu01 * 0.6f);
        float overallEff = clamp01(overall * 0.5f + vu01 * 0.75f);
        auroraTimeSec += dt * (0.55f + overallEff * 1.5f);
        // Beat state is updated centrally in onDrawFrame.
        int savedFbo = beginHalfShader();
        GLES20.glUseProgram(progAurora);
        if (uTimeAuLoc >= 0) {
            GLES20.glUniform1f(uTimeAuLoc, auroraTimeSec);
        }
        if (uResAuLoc >= 0) {
            GLES20.glUniform2f(uResAuLoc, halfW, halfH);
        }
        if (uBassAuLoc >= 0) {
            GLES20.glUniform1f(uBassAuLoc, bassEff);
        }
        if (uOverallAuLoc >= 0) {
            GLES20.glUniform1f(uOverallAuLoc, overallEff);
        }
        if (uMidAuLoc >= 0) {
            GLES20.glUniform1f(uMidAuLoc, clamp01(mid));
        }
        if (uHighAuLoc >= 0) {
            GLES20.glUniform1f(uHighAuLoc, clamp01(high));
        }
        if (uBeatAuLoc >= 0) {
            GLES20.glUniform1f(uBeatAuLoc, beatPulse);
        }
        if (uRingAgeLoc >= 0) {
            GLES20.glUniform1f(uRingAgeLoc, (nowMs - ringStartMs) / 1000f);
        }
        if (uRingAmpLoc >= 0) {
            GLES20.glUniform1f(uRingAmpLoc, ringAmp);
        }
        if (uVioletLoc >= 0) {
            GLES20.glUniform3f(uVioletLoc, stops[1][0], stops[1][1], stops[1][2]);
        }
        bindTexQuad(texVbo, aPosAu, aUvAu);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosAu, aUvAu);
        endHalfShader(savedFbo);
    }

    // One shared clock for the shader modes' dt: every dt-consuming draw
    // reads and updates it. Per-mode timestamps went stale as soon as any
    // other mode drew (Aurora's timestamp froze Orb / Helix / Warp / Bulb /
    // Julia / Mandelbrot / Plasma / ColorTunnel at the 0.1 s clamp, ~6x
    // speedup at 60 fps), and modes without their own writer ran on a
    // fixed 0.016 s per frame regardless of the real frame rate.
    private long lastDtMs;

    /** Elapsed seconds since the previous dt-consuming frame, clamped. */
    private float dtSec() {
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = lastDtMs == 0 ? 0.016f
                : Math.min((nowMs - lastDtMs) / 1000f, 0.1f);
        lastDtMs = nowMs;
        return dt;
    }

    private float auroraTimeSec;

    void drawOrb() {
        if (progOrb == 0) {
            return;
        }
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = dtSec();
        float bass = 0;
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
            if (i < 6) {
                bass += smooth[i];
            }
        }
        bass /= 6f;
        overall /= Math.max(1, BARS);
        float vu01 = 0f;
        if (PlaybackService.copyVuDb(vuTarget)) {
            vu01 = clamp01((vuTarget[2] + 50f) / 45f);
        }
        float overallEff = clamp01(overall * 0.5f + vu01 * 0.75f);
        orbTimeSec += dt * (0.6f + overallEff * 1.3f);
        int savedFbo = beginHalfShader();
        GLES20.glUseProgram(progOrb);
        if (uTimeOLoc >= 0) {
            GLES20.glUniform1f(uTimeOLoc, orbTimeSec);
        }
        if (uResOLoc >= 0) {
            GLES20.glUniform2f(uResOLoc, halfW, halfH);
        }
        if (uBassOLoc >= 0) {
            GLES20.glUniform1f(uBassOLoc, clamp01(bass * 0.55f + vu01 * 0.6f));
        }
        if (uOverallOLoc >= 0) {
            GLES20.glUniform1f(uOverallOLoc, overallEff);
        }
        if (uBeatOLoc >= 0) {
            GLES20.glUniform1f(uBeatOLoc, beatPulse);
        }
        if (uRippleOLoc >= 0) {
            GLES20.glUniform1f(uRippleOLoc, (nowMs - ringStartMs) / 1000f);
        }
        if (uColALoc >= 0) {
            GLES20.glUniform3f(uColALoc, stops[2][0], stops[2][1], stops[2][2]);
        }
        if (uColBLoc >= 0) {
            GLES20.glUniform3f(uColBLoc, stops[1][0], stops[1][1], stops[1][2]);
        }
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        bindTexQuad(texVbo, aPosO, aUvO);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosO, aUvO);
        GLES20.glDisable(GLES20.GL_BLEND);
        endHalfShader(savedFbo);
    }

    private float helixPhase;

    // DNA double helix (stefanbocane technique): L/R waveform strands
    // twisted around a horizontal axis, twist rate follows energy,
    // bridge rungs pulse with the beat.
    void drawHelix() {
        float dt = dtSec();
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
        }
        overall /= Math.max(1, BARS);
        float vu01 = 0f;
        if (PlaybackService.copyVuDb(vuTarget)) {
            vu01 = clamp01((vuTarget[2] + 50f) / 45f);
        }
        float energy = clamp01(overall * 0.5f + vu01 * 0.75f);
        helixPhase += dt * (1.2f + energy * 4.0f);
        if (!PlaybackService.copyStereoWaveform(stereoScratch)) {
            return;
        }
        int frames = stereoScratch.length / 2;
        float peak = 0f;
        for (int i = 0; i < frames; i++) {
            peak = Math.max(peak, Math.max(Math.abs(stereoScratch[2 * i]),
                    Math.abs(stereoScratch[2 * i + 1])));
        }
        float gain = peak > 1e-4f ? Math.min(6f, 0.85f / peak) : 1f;
        if (gain < 1f) {
            gain = 1f;
        }
        float halfW = 0.0045f;
        int vi = 0;
        float pLx = 0;
        float pLy = 0;
        float pLr = 0;
        float pLg = 0;
        float pLb = 0;
        float pLa = 0;
        float pRx = 0;
        float pRy = 0;
        float pRr = 0;
        float pRg = 0;
        float pRb = 0;
        float pRa = 0;
        for (int i = 0; i < frames; i++) {
            float t = frames > 1 ? i / (float) (frames - 1) : 0f;
            float baseX = -0.92f + 1.84f * t;
            float ph = t * (float) (Math.PI * 2.0) * 2.5f + helixPhase;
            float cosPh = (float) Math.cos(ph);
            float sinPh = (float) Math.sin(ph);
            float l = stereoScratch[2 * i];
            float r = stereoScratch[2 * i + 1];
            float lx = baseX + cosPh * 0.16f;
            float ly = l * gain * 0.55f + sinPh * 0.30f;
            float rx = baseX - cosPh * 0.16f;
            float ry = r * gain * 0.55f - sinPh * 0.30f;
            float ampL = clamp01((float) Math.pow(Math.abs(l) * gain, 0.55));
            float ampR = clamp01((float) Math.pow(Math.abs(r) * gain, 0.55));
            gradient(ampL, grad);
            float lr = grad[0];
            float lg = grad[1];
            float lb = grad[2];
            float frontL = 0.45f + 0.55f * (0.5f + 0.5f * sinPh);
            float la = (0.55f + 0.45f * energy) * frontL;
            gradient(ampR, grad);
            float rr = grad[0];
            float rg = grad[1];
            float rb = grad[2];
            float frontR = 0.45f + 0.55f * (0.5f - 0.5f * sinPh);
            float ra = (0.55f + 0.45f * energy) * frontR;
            if (i > 0) {
                vi = segQuad(vi, pLx, pLy, lx, ly, pLr, pLg, pLb, pLa,
                        lr, lg, lb, la, halfW);
                vi = segQuad(vi, pRx, pRy, rx, ry, pRr, pRg, pRb, pRa,
                        rr, rg, rb, ra, halfW);
            }
            if ((i & 15) == 0 && i < frames - 1) {
                float ra2 = 0.18f + 0.5f * beatPulse;
                vi = segQuad(vi, lx, ly, rx, ry, lr, lg, lb, la * 0.7f,
                        rr, rg, rb, ra * 0.7f, halfW * 0.7f);
            }
            pLx = lx;
            pLy = ly;
            pLr = lr;
            pLg = lg;
            pLb = lb;
            pLa = la;
            pRx = rx;
            pRy = ry;
            pRr = rr;
            pRg = rg;
            pRb = rb;
            pRa = ra;
        }
        drawColored(vi, -1);
    }

    private int segQuad(int vi, float x0, float y0, float x1, float y1,
                        float r0, float g0, float b0, float a0,
                        float r1, float g1, float b1, float a1, float halfW) {
        float dx = x1 - x0;
        float dy = y1 - y0;
        float len = (float) Math.sqrt(dx * dx + dy * dy);
        float nx = 0f;
        float ny = halfW;
        if (len > 1e-6f) {
            nx = -dy / len * halfW;
            ny = dx / len * halfW;
        }
        verts[vi++] = x0 + nx; verts[vi++] = y0 + ny;
        verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
        verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x0 - nx; verts[vi++] = y0 - ny;
        verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
        verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1 - nx; verts[vi++] = y1 - ny;
        verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
        verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x0 + nx; verts[vi++] = y0 + ny;
        verts[vi++] = r0; verts[vi++] = g0; verts[vi++] = b0; verts[vi++] = a0;
        verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1 - nx; verts[vi++] = y1 - ny;
        verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
        verts[vi++] = 0f; verts[vi++] = 0f;
        verts[vi++] = x1 + nx; verts[vi++] = y1 + ny;
        verts[vi++] = r1; verts[vi++] = g1; verts[vi++] = b1; verts[vi++] = a1;
        verts[vi++] = 0f; verts[vi++] = 0f;
        return vi;
    }

    // Spiral-arm particles (stefanbocane technique): four arms of
    // orbiting particles with speed trails; beat pulses scatter them
    // outward, drops explode them. CPU state, soft sprite heads.
    private static final int SPIRAL_COUNT = 900;
    private float[] spAngle;
    private float[] spRadius;
    private float[] spSpeed;
    private float[] spSize;
    private float[] spPx;
    private float[] spPy;
    private long spiralLastMs;

    private void initSpiral() {
        spAngle = new float[SPIRAL_COUNT];
        spRadius = new float[SPIRAL_COUNT];
        spSpeed = new float[SPIRAL_COUNT];
        spSize = new float[SPIRAL_COUNT];
        spPx = new float[SPIRAL_COUNT];
        spPy = new float[SPIRAL_COUNT];
        java.util.Random rnd = new java.util.Random(777L);
        for (int i = 0; i < SPIRAL_COUNT; i++) {
            int arm = i % 4;
            spAngle[i] = arm * (float) (Math.PI / 2) + rnd.nextFloat() * 0.7f;
            double r = Math.pow(rnd.nextDouble(), 1.5);
            spRadius[i] = (float) r;
            spSpeed[i] = 0.7f + rnd.nextFloat() * 0.6f;
            spSize[i] = 0.007f + rnd.nextFloat() * 0.011f;
        }
    }

    void drawSpiral() {
        if (spAngle == null) {
            initSpiral();
        }
        long nowMs = System.nanoTime() / 1_000_000L;
        float dt = spiralLastMs == 0 ? 0.016f
                : Math.min((nowMs - spiralLastMs) / 1000f, 0.1f);
        spiralLastMs = nowMs;
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
        }
        overall /= Math.max(1, BARS);
        float vu01 = 0f;
        if (PlaybackService.copyVuDb(vuTarget)) {
            vu01 = clamp01((vuTarget[2] + 50f) / 45f);
        }
        float energy = clamp01(overall * 0.5f + vu01 * 0.75f);
        float asp = viewW > 0 && viewH > 0 ? (float) viewH / viewW : 0.625f;
        int vi = 0;
        for (int i = 0; i < SPIRAL_COUNT; i++) {
            float angVel = (0.30f / (0.18f + spRadius[i]) + energy * 0.55f) * spSpeed[i];
            spAngle[i] += angVel * dt;
            spRadius[i] += dt * (0.045f + beatPulse * 0.10f + dropFlash * 0.40f)
                    * spSpeed[i];
            boolean reset = false;
            if (spRadius[i] > 1.05f) {
                spRadius[i] = 0.03f;
                reset = true;
            }
            float cx = (float) Math.cos(spAngle[i]) * spRadius[i] * 0.92f * asp;
            float cy = (float) Math.sin(spAngle[i]) * spRadius[i] * 0.92f;
            float shade = clamp01(1.05f - spRadius[i] * 0.75f + beatPulse * 0.25f);
            gradient(shade, grad);
            if (!reset) {
                vi = segQuad(vi, spPx[i], spPy[i], cx, cy,
                        grad[0], grad[1], grad[2], 0.35f,
                        grad[0], grad[1], grad[2], 0.35f, 0.0016f);
            }
            spPx[i] = cx;
            spPy[i] = cy;
        }
        drawColored(vi, -1);
        vi = 0;
        for (int i = 0; i < SPIRAL_COUNT; i++) {
            float shade = clamp01(1.05f - spRadius[i] * 0.75f + beatPulse * 0.25f);
            gradient(shade, grad);
            float s = spSize[i] * (0.7f + energy * 0.6f + beatPulse * 0.5f);
            float sx = s * (viewW > 0 && viewH > 0 ? (float) viewH / viewW : 1f);
            vi = quad(vi, spPx[i] - sx, spPy[i] - s, spPx[i] + sx, spPy[i] + s,
                    grad[0], grad[1], grad[2], 0.9f, grad[0], grad[1], grad[2], 0.9f);
        }
        drawColored(vi, -1, true);
    }

    void drawWarp() {
        if (progWarp == 0) {
            return;
        }
        float dt = dtSec();
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
        }
        overall /= Math.max(1, BARS);
        float vu01 = 0f;
        if (PlaybackService.copyVuDb(vuTarget)) {
            vu01 = clamp01((vuTarget[2] + 50f) / 45f);
        }
        float energy = clamp01(overall * 0.5f + vu01 * 0.75f);
        warpTimeSec += dt * (0.5f + energy * 2.0f + dropFlash * 2.5f);
        int savedFbo = beginHalfShader();
        GLES20.glUseProgram(progWarp);
        if (uTimeWLoc >= 0) {
            GLES20.glUniform1f(uTimeWLoc, warpTimeSec);
        }
        if (uResWLoc >= 0) {
            GLES20.glUniform2f(uResWLoc, halfW, halfH);
        }
        if (uEnergyWLoc >= 0) {
            GLES20.glUniform1f(uEnergyWLoc, energy);
        }
        if (uBeatWLoc >= 0) {
            GLES20.glUniform1f(uBeatWLoc, beatPulse);
        }
        if (uColAWLoc >= 0) {
            GLES20.glUniform3f(uColAWLoc, stops[2][0], stops[2][1], stops[2][2]);
        }
        if (uColBWLoc >= 0) {
            GLES20.glUniform3f(uColBWLoc, stops[1][0], stops[1][1], stops[1][2]);
        }
        bindTexQuad(texVbo, aPosW, aUvW);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosW, aUvW);
        endHalfShader(savedFbo);
    }

    private int bulbFbo;
    private int bulbTex;
    private int bulbW;
    private int bulbH;
    private int halfFbo;
    private int halfTex;
    private int halfW;
    private int halfH;
    private int juliaFboA;
    private int juliaTexA;
    private int juliaFboB;
    private int juliaTexB;
    private int juliaW;
    private int juliaH;
    private boolean juliaFlip;

    private void ensureHalfTarget() {
        int w = Math.max(1, viewW / 4);
        int h = Math.max(1, viewH / 4);
        if (halfTex != 0 && halfW == w && halfH == h) {
            return;
        }
        if (halfTex == 0) {
            int[] tex = new int[1];
            GLES20.glGenTextures(1, tex, 0);
            int[] fbos = new int[1];
            GLES20.glGenFramebuffers(1, fbos, 0);
            halfTex = tex[0];
            halfFbo = fbos[0];
        }
        setupFeedbackTarget(halfFbo, halfTex, w, h);
        halfW = w;
        halfH = h;
    }

    private void ensureJuliaTargets() {
        int w = Math.max(1, viewW / 4);
        int h = Math.max(1, viewH / 4);
        if (juliaTexA != 0 && juliaW == w && juliaH == h) {
            return;
        }
        if (juliaTexA == 0) {
            int[] tex = new int[2];
            GLES20.glGenTextures(2, tex, 0);
            int[] fbos = new int[2];
            GLES20.glGenFramebuffers(2, fbos, 0);
            juliaTexA = tex[0];
            juliaTexB = tex[1];
            juliaFboA = fbos[0];
            juliaFboB = fbos[1];
        }
        setupFeedbackTarget(juliaFboA, juliaTexA, w, h);
        setupFeedbackTarget(juliaFboB, juliaTexB, w, h);
        juliaW = w;
        juliaH = h;
    }

    private int beginHalfShader() {
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int saved = fbBindingScratch[0];
        ensureHalfTarget();
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, halfFbo);
        GLES20.glViewport(0, 0, halfW, halfH);
        return saved;
    }

    private void endHalfShader(int savedFbo) {
        presentShaderTarget(savedFbo, halfTex);
    }

    private void presentShaderTarget(int savedFbo, int texture) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
        // AVS ports keep NEAREST on their 320x200 FBO textures for
        // pixel-exact internal passes; present with bilinear filtering
        // so the final upscale to the screen does not show hard blocks.
        GLES20.glGetTexParameteriv(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, texFilterScratch, 0);
        int oldMinFilter = texFilterScratch[0];
        GLES20.glGetTexParameteriv(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, texFilterScratch, 0);
        int oldMagFilter = texFilterScratch[0];
        if (oldMinFilter != GLES20.GL_LINEAR) {
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_LINEAR);
        }
        if (oldMagFilter != GLES20.GL_LINEAR) {
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_LINEAR);
        }
        if (uTexLoc >= 0) {
            GLES20.glUniform1i(uTexLoc, 0);
        }
        if (uDimLoc >= 0) {
            GLES20.glUniform1f(uDimLoc, 1f);
        }
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        if (oldMinFilter != GLES20.GL_LINEAR) {
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MIN_FILTER, oldMinFilter);
        }
        if (oldMagFilter != GLES20.GL_LINEAR) {
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MAG_FILTER, oldMagFilter);
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    private void ensureBulbTarget() {
        int bw = Math.max(1, viewW / 8);
        int bh = Math.max(1, viewH / 8);
        if (bulbTex != 0 && bulbW == bw && bulbH == bh) {
            return;
        }
        if (bulbTex == 0) {
            int[] tex = new int[1];
            GLES20.glGenTextures(1, tex, 0);
            int[] fbos = new int[1];
            GLES20.glGenFramebuffers(1, fbos, 0);
            bulbTex = tex[0];
            bulbFbo = fbos[0];
        }
        setupFeedbackTarget(bulbFbo, bulbTex, bw, bh);
        bulbW = bw;
        bulbH = bh;
    }

    void drawBulb() {
        if (progBulb == 0) {
            return;
        }
        // Raymarch at half resolution (heaviest fragment shader in
        // the app), upscaled on present.
        ensureBulbTarget();
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, bulbFbo);
        GLES20.glViewport(0, 0, bulbW, bulbH);
        float dt = dtSec();
        float bass = 0;
        float mid = 0;
        float overall = 0;
        for (int i = 0; i < BARS; i++) {
            overall += smooth[i];
            if (i < 6) {
                bass += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        overall /= Math.max(1, BARS);
        bulbTimeSec += dt * (0.6f + overall * 1.2f + beatPulse * 0.5f);
        GLES20.glUseProgram(progBulb);
        if (uTimeBuLoc >= 0) {
            GLES20.glUniform1f(uTimeBuLoc, bulbTimeSec);
        }
        if (uResBuLoc >= 0) {
            GLES20.glUniform2f(uResBuLoc, bulbW, bulbH);
        }
        if (uBassBuLoc >= 0) {
            GLES20.glUniform1f(uBassBuLoc, clamp01(bass));
        }
        if (uMidBuLoc >= 0) {
            GLES20.glUniform1f(uMidBuLoc, clamp01(mid));
        }
        if (uBeatBuLoc >= 0) {
            GLES20.glUniform1f(uBeatBuLoc, beatPulse);
        }
        if (uColABuLoc >= 0) {
            GLES20.glUniform3f(uColABuLoc, stops[2][0], stops[2][1], stops[2][2]);
        }
        if (uColBBuLoc >= 0) {
            GLES20.glUniform3f(uColBBuLoc, stops[1][0], stops[1][1], stops[1][2]);
        }
        if (uColCBuLoc >= 0) {
            GLES20.glUniform3f(uColCBuLoc, stops[2][0], stops[2][1], stops[2][2]);
        }
        bindTexQuad(texVbo, aPosBu, aUvBu);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(aPosBu, aUvBu);
        // Present half-res result upscaled into the bound target.
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, bulbTex);
        if (uTexLoc >= 0) {
            GLES20.glUniform1i(uTexLoc, 0);
        }
        if (uDimLoc >= 0) {
            GLES20.glUniform1f(uDimLoc, 1f);
        }
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    // Random Julia seeds, shared by both Julia modes: on every drop
    // the target c jumps to a new near-boundary point of the
    // Mandelbrot set (rejection sampled: escapes after 20..150
    // iterations as a c value), and the current c glides there.
    private void updateJuliaSeed(float dt) {
        if (prevDropFlashJulia <= 0.5f && dropFlash > 0.5f) {
            pickJuliaSeedTarget();
        }
        prevDropFlashJulia = dropFlash;
        float k = Math.min(1f, dt * 1.2f);
        juliaSeedCx += (juliaSeedTx - juliaSeedCx) * k;
        juliaSeedCy += (juliaSeedTy - juliaSeedCy) * k;
    }

    private static int mandelEscapeIter(double cx, double cy, int maxIter) {
        double zx = 0;
        double zy = 0;
        for (int i = 0; i < maxIter; i++) {
            double nzx = zx * zx - zy * zy + cx;
            double nzy = 2 * zx * zy + cy;
            zx = nzx;
            zy = nzy;
            if (zx * zx + zy * zy > 4.0) {
                return i + 1;
            }
        }
        return maxIter + 1;
    }

    // Random near-boundary point of the Mandelbrot set: either just
    // outside (escapes after 20..150 iterations) or just inside
    // (bounded, but a neighbour 0.03 away escapes quickly). Inside
    // points give connected, spiral-rich Julia sets.
    private float[] pickRandomJuliaC() {
        for (int tries = 0; tries < 300; tries++) {
            double cx = -2.0 + juliaRandom.nextDouble() * 3.0;
            double cy = -1.2 + juliaRandom.nextDouble() * 2.4;
            int it = mandelEscapeIter(cx, cy, 160);
            if (it >= 20 && it <= 150) {
                return new float[]{(float) cx, (float) cy};
            }
            if (it > 160) {
                if (mandelEscapeIter(cx + 0.03, cy, 160) <= 130
                        || mandelEscapeIter(cx, cy + 0.03, 160) <= 130) {
                    return new float[]{(float) cx, (float) cy};
                }
            }
        }
        return new float[]{-0.8f, 0.156f};
    }

    private void pickJuliaSeedTarget() {
        float[] p = pickRandomJuliaC();
        juliaSeedTx = p[0];
        juliaSeedTy = p[1];
    }

    /**
     * Manual reseed for the seed-copy modes (Tab / OSD button):
     * new random c plus a random palette offset jump for both
     * seed variants, so the reseed is immediately visible.
     */
    public void reseedJuliaSeed() {
        reseedJuliaSeed(paletteFor(VizMode.byId(settings.mode)));
    }

    private void reseedJuliaSeed(Palette256 palette) {
        float[] p = pickRandomJuliaC();
        juliaSeedModeTx = p[0];
        juliaSeedModeTy = p[1];
        juliaSeedShiftTarget = juliaRandom.nextFloat();
        juliaPulseSeedTarget = juliaRandom.nextFloat();
        palette.incrementSeed();
    }

    /** Random palette-offset jump for the Mandelbrot knot (Tab / OSD). */
    public void randomizeKnotPalette() {
        reseedIndexedPalette(VizMode.byId(settings.mode));
    }

    /** Reseeds the shared 256-color palette and jumps the
     *  Mandelbrot mode's palette cycle (Tab / OSD button). */
    public void randomizePalette256() {
        reseedIndexedPalette(VizMode.byId(settings.mode));
    }

    public void reseedIndexedPalette(VizMode mode) {
        Palette256 palette = paletteFor(mode);
        if (mode.isSeedMode()) {
            reseedJuliaSeed(palette);
        } else if (mode.isPaletteSeedMode()) {
            palette.incrementSeed();
            if (mode.baseMode() == VizMode.MANDEL_KNOT) {
                mandelKnot.resetPalettePhase(palette.seed());
            } else if (mode.baseMode() == VizMode.MANDELBROT) {
                mandelPaletteTarget = juliaRandom.nextFloat();
            }
        }
    }

    private Palette256 paletteFor(VizMode mode) {
        return mode.usesAnchorPalette() ? anchorPalette : sinusoidalPalette;
    }

    void drawJulia() {
        drawJuliaMode(false, false);
    }

    void drawJuliaSeed() {
        drawJuliaMode(false, true);
    }

    void drawJuliaPulse() {
        drawJuliaMode(true, false);
    }

    void drawJuliaPulseSeed() {
        drawJuliaMode(true, true);
    }

    /** Experimental Julia Seed + panning / rotation / polar warp. */
    void drawJuliaWarp() {
        if (progJuliaWarp == 0) {
            return;
        }
        float dt = dtSec();
        float bass = 0f;
        float mid = 0f;
        float high = 0f;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            } else {
                high += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        high /= (BARS - 38) > 0 ? (BARS - 38) : 1f;
        juliaSeedTimeSec += dt * (0.7f + bass * 0.8f);
        float time = juliaSeedTimeSec;
        float k = Math.min(1f, dt * 1.2f);
        juliaSeedModeCx += (juliaSeedModeTx - juliaSeedModeCx) * k;
        juliaSeedModeCy += (juliaSeedModeTy - juliaSeedModeCy) * k;
        float cx = juliaSeedModeCx + (float) Math.sin(time * 0.13) * 0.03f
                + bass * 0.05f;
        float cy = juliaSeedModeCy + (float) Math.cos(time * 0.17) * 0.02f
                + mid * 0.02f;
        float diff = juliaSeedShiftTarget - juliaSeedShift;
        diff -= (float) Math.floor(diff + 0.5f);
        juliaSeedShift += diff * Math.min(1f, dt * 8f);
        juliaSeedShift -= (float) Math.floor(juliaSeedShift);
        float shift = juliaSeedShift;
        float zoom = 1.5f * (float) Math.exp(
                Math.sin(time * 0.07) * 0.35) * (1f + beatPulse * 0.12f);
        ensureJuliaTargets();
        if (juliaTexA == 0) {
            GLES20.glUseProgram(progJuliaWarp);
            framePalette.bind(GLES20.GL_TEXTURE1);
            applyJuliaUniforms(locJuliaWarp, true, time, cx, cy, 0f, 0f,
                    zoom, 1f, shift);
            setJuliaAudioUniforms(locJuliaWarp, bass, mid, high);
            bindTexQuad(texVbo, locJuliaWarp.aPos, locJuliaWarp.aUv);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            unbindTexQuad(locJuliaWarp.aPos, locJuliaWarp.aUv);
            framePalette.unbind(GLES20.GL_TEXTURE1);
            GLES20.glUseProgram(0);
            return;
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int srcTex = juliaFlip ? juliaTexB : juliaTexA;
        int dstFbo = juliaFlip ? juliaFboA : juliaFboB;
        int dstTex = juliaFlip ? juliaTexA : juliaTexB;
        juliaFlip = !juliaFlip;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, juliaW, juliaH);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, srcTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.96f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glUseProgram(progJuliaWarp);
        framePalette.bind(GLES20.GL_TEXTURE1);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        applyJuliaUniforms(locJuliaWarp, true, time, cx, cy, 0f, 0f,
                zoom, 0.5f, shift);
        setJuliaAudioUniforms(locJuliaWarp, bass, mid, high);
        bindTexQuad(texVbo, locJuliaWarp.aPos, locJuliaWarp.aUv);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(locJuliaWarp.aPos, locJuliaWarp.aUv);
        framePalette.unbind(GLES20.GL_TEXTURE1);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(progTex);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dstTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    private void setJuliaAudioUniforms(JuliaLocs loc, float bass, float mid,
                                       float high) {
        if (loc.uBass >= 0) {
            GLES20.glUniform1f(loc.uBass, bass);
        }
        if (loc.uMid >= 0) {
            GLES20.glUniform1f(loc.uMid, mid);
        }
        if (loc.uHigh >= 0) {
            GLES20.glUniform1f(loc.uHigh, high);
        }
        if (loc.uBeat >= 0) {
            GLES20.glUniform1f(loc.uBeat, beatPulse);
        }
    }

    // Shared Julia renderer. seedMode copies use the original fixed
    // palette and a manually reseeded c (reseedJuliaSeed); the base
    // modes use the global palette stops and drop-driven reseeding.
    private void drawJuliaMode(boolean pulse, boolean seedMode) {
        int prog = pulse ? (seedMode ? progJuliaPulseSeed : progJuliaPulse)
                : (seedMode ? progJuliaSeed : progJulia);
        JuliaLocs loc = pulse ? (seedMode ? locJuliaPulseSeed : locJuliaPulse)
                : (seedMode ? locJuliaSeed : locJulia);
        if (prog == 0) {
            return;
        }
        float dt = dtSec();
        float bass = 0;
        float mid = 0;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        float time;
        if (pulse && seedMode) {
            juliaPulseSeedTimeSec += dt * (0.7f + bass * 0.8f);
            time = juliaPulseSeedTimeSec;
        } else if (pulse) {
            juliaPulseTimeSec += dt * (0.7f + bass * 0.8f);
            time = juliaPulseTimeSec;
        } else if (seedMode) {
            juliaSeedTimeSec += dt * (0.7f + bass * 0.8f);
            time = juliaSeedTimeSec;
        } else {
            juliaTimeSec += dt * (0.7f + bass * 0.8f);
            time = juliaTimeSec;
        }
        float baseCx;
        float baseCy;
        if (seedMode) {
            float k = Math.min(1f, dt * 1.2f);
            juliaSeedModeCx += (juliaSeedModeTx - juliaSeedModeCx) * k;
            juliaSeedModeCy += (juliaSeedModeTy - juliaSeedModeCy) * k;
            baseCx = juliaSeedModeCx;
            baseCy = juliaSeedModeCy;
        } else {
            updateJuliaSeed(dt);
            baseCx = juliaSeedCx;
            baseCy = juliaSeedCy;
        }
        float cx = baseCx + (float) Math.sin(time * 0.13) * 0.03f + bass * 0.05f;
        float cy = baseCy + (float) Math.cos(time * 0.17) * 0.02f + mid * 0.02f;
        float shift = 0f;
        if (pulse) {
            float target = seedMode ? juliaPulseSeedTarget : juliaPaletteTarget;
            float prev = seedMode ? prevBeatPulseJuliaSeed : prevBeatPulseJulia;
            if (prev <= 0.5f && beatPulse > 0.5f) {
                target += 1f / 16f;
            }
            if (seedMode) {
                prevBeatPulseJuliaSeed = beatPulse;
            } else {
                prevBeatPulseJulia = beatPulse;
            }
            target += dt * 0.01f;
            target -= (float) Math.floor(target);
            float cur = seedMode ? juliaPulseSeedShift : juliaPaletteShift;
            float diff = target - cur;
            diff -= (float) Math.floor(diff + 0.5f);
            cur += diff * Math.min(1f, dt * 8f);
            cur -= (float) Math.floor(cur);
            if (seedMode) {
                juliaPulseSeedTarget = target;
                juliaPulseSeedShift = cur;
            } else {
                juliaPaletteTarget = target;
                juliaPaletteShift = cur;
            }
            shift = cur;
        } else if (seedMode) {
            // Plain seed copy: palette offset glides to the random
            // target set by reseedJuliaSeed (Tab / OSD button).
            float diff = juliaSeedShiftTarget - juliaSeedShift;
            diff -= (float) Math.floor(diff + 0.5f);
            juliaSeedShift += diff * Math.min(1f, dt * 8f);
            juliaSeedShift -= (float) Math.floor(juliaSeedShift);
            shift = juliaSeedShift;
        }
        float zoom;
        float centerX = 0f;
        float centerY = 0f;
        if (pulse) {
            float zl;
            if (seedMode) {
                juliaSeedZoomLog += dt * (0.35f + bass * 0.25f);
                if (juliaSeedZoomLog > 6.0f) {
                    juliaSeedZoomLog -= 6.0f;
                }
                zl = juliaSeedZoomLog;
            } else {
                juliaZoomLog += dt * (0.35f + bass * 0.25f);
                if (juliaZoomLog > 6.0f) {
                    juliaZoomLog -= 6.0f;
                }
                zl = juliaZoomLog;
            }
            zoom = 1.5f * (float) Math.exp(zl) * (1f + beatPulse * 0.12f);
            double discX = 1.0 - 4.0 * cx;
            double discY = -4.0 * cy;
            double discR = Math.sqrt(discX * discX + discY * discY);
            double sqrtX = Math.sqrt(Math.max(0.0, (discR + discX) / 2.0));
            double sqrtY = Math.sqrt(Math.max(0.0, (discR - discX) / 2.0));
            if (discY < 0) {
                sqrtY = -sqrtY;
            }
            float blend = clamp01(zl / 2f);
            blend = blend * blend * (3f - 2f * blend);
            centerX = (float) ((1.0 + sqrtX) / 2.0) * blend;
            centerY = (float) (sqrtY / 2.0) * blend;
        } else {
            zoom = 1.5f * (float) Math.exp(Math.sin(time * 0.07) * 0.35)
                    * (1f + beatPulse * 0.12f);
        }
        ensureJuliaTargets();
        if (juliaTexA == 0) {
            GLES20.glUseProgram(prog);
            if (seedMode) {
                framePalette.bind(GLES20.GL_TEXTURE1);
            }
            applyJuliaUniforms(loc, seedMode, time, cx, cy, centerX, centerY,
                    zoom, 1f, shift);
            bindTexQuad(texVbo, loc.aPos, loc.aUv);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            unbindTexQuad(loc.aPos, loc.aUv);
            if (seedMode) {
                framePalette.unbind(GLES20.GL_TEXTURE1);
            }
            GLES20.glUseProgram(0);
            return;
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int srcTex = juliaFlip ? juliaTexB : juliaTexA;
        int dstFbo = juliaFlip ? juliaFboA : juliaFboB;
        int dstTex = juliaFlip ? juliaTexA : juliaTexB;
        juliaFlip = !juliaFlip;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, juliaW, juliaH);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, srcTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.96f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glUseProgram(prog);
        if (seedMode) {
            framePalette.bind(GLES20.GL_TEXTURE1);
        }
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        applyJuliaUniforms(loc, seedMode, time, cx, cy, centerX, centerY,
                zoom, 0.5f, shift);
        bindTexQuad(texVbo, loc.aPos, loc.aUv);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(loc.aPos, loc.aUv);
        if (seedMode) {
            framePalette.unbind(GLES20.GL_TEXTURE1);
        }
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(progTex);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dstTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    private void applyJuliaUniforms(JuliaLocs loc, boolean fixedPalette,
                                    float time, float cx, float cy,
                                    float centerX, float centerY, float zoom,
                                    float alpha, float shift) {
        if (loc.uRes >= 0) {
            int rw = juliaTexA != 0 ? juliaW : Math.max(1, viewW);
            int rh = juliaTexA != 0 ? juliaH : Math.max(1, viewH);
            GLES20.glUniform2f(loc.uRes, Math.max(1, rw), Math.max(1, rh));
        }
        if (loc.uTime >= 0) {
            GLES20.glUniform1f(loc.uTime, time);
        }
        if (loc.uC >= 0) {
            GLES20.glUniform2f(loc.uC, cx, cy);
        }
        if (loc.uZoom >= 0) {
            GLES20.glUniform1f(loc.uZoom, zoom);
        }
        if (loc.uCenter >= 0) {
            GLES20.glUniform2f(loc.uCenter, centerX, centerY);
        }
        if (loc.uAlpha >= 0) {
            GLES20.glUniform1f(loc.uAlpha, alpha);
        }
        if (loc.uShift >= 0) {
            GLES20.glUniform1f(loc.uShift, shift);
        }
        if (loc.uUsePal >= 0) {
            GLES20.glUniform1f(loc.uUsePal, fixedPalette ? 1f : 0f);
        }
        if (loc.uPal >= 0) {
            GLES20.glUniform1i(loc.uPal, 1);
        }
        float[] colA = fixedPalette ? seedPalA : stops[0];
        float[] colB = fixedPalette ? seedPalB : stops[1];
        float[] colC = fixedPalette ? seedPalC : stops[2];
        if (loc.uColA >= 0) {
            GLES20.glUniform3f(loc.uColA, colA[0], colA[1], colA[2]);
        }
        if (loc.uColB >= 0) {
            GLES20.glUniform3f(loc.uColB, colB[0], colB[1], colB[2]);
        }
        if (loc.uColC >= 0) {
            GLES20.glUniform3f(loc.uColC, colC[0], colC[1], colC[2]);
        }
    }

    // Fullscreen Mandelbrot set: constant deep zoom toward the
    // seahorse-valley minibrot, palette from the shared 256-color
    // texture, beat-stepped palette cycling like Julia Pulse.
    void drawMandelbrot() {
        if (progMandel == 0) {
            return;
        }
        float dt = dtSec();
        float bass = 0;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            }
        }
        bass /= 6f;
        mandelTimeSec += dt * (0.7f + bass * 0.8f);
        if (prevBeatPulseMandel <= 0.5f && beatPulse > 0.5f) {
            mandelPaletteTarget += 1f / 16f;
        }
        prevBeatPulseMandel = beatPulse;
        mandelPaletteTarget += dt * 0.01f;
        mandelPaletteTarget -= (float) Math.floor(mandelPaletteTarget);
        float diff = mandelPaletteTarget - mandelShift;
        diff -= (float) Math.floor(diff + 0.5f);
        mandelShift += diff * Math.min(1f, dt * 8f);
        mandelShift -= (float) Math.floor(mandelShift);
        mandelZoomLog += dt * (0.35f + bass * 0.25f);
        if (mandelZoomLog > 6.0f) {
            mandelZoomLog -= 6.0f;
        }
        float aspect = viewH == 0 ? 1f
                : Math.max(0.1f, (float) viewW / viewH);
        float zoom = aspect * 0.62f * (float) Math.exp(mandelZoomLog)
                * (1f + beatPulse * 0.12f);
        float blend = clamp01(mandelZoomLog / 2f);
        blend = blend * blend * (3f - 2f * blend);
        float centerX = -0.65f + (-0.7436439f + 0.65f) * blend;
        float centerY = 0.1316152f * blend;
        ensureJuliaTargets();
        if (juliaTexA == 0) {
            GLES20.glUseProgram(progMandel);
            framePalette.bind(GLES20.GL_TEXTURE1);
            applyJuliaUniforms(locMandel, true, mandelTimeSec, 0f, 0f,
                    centerX, centerY, zoom, 1f, mandelShift);
            bindTexQuad(texVbo, locMandel.aPos, locMandel.aUv);
            GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
            unbindTexQuad(locMandel.aPos, locMandel.aUv);
            framePalette.unbind(GLES20.GL_TEXTURE1);
            GLES20.glUseProgram(0);
            return;
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int srcTex = juliaFlip ? juliaTexB : juliaTexA;
        int dstFbo = juliaFlip ? juliaFboA : juliaFboB;
        int dstTex = juliaFlip ? juliaTexA : juliaTexB;
        juliaFlip = !juliaFlip;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, juliaW, juliaH);
        GLES20.glUseProgram(progTex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, srcTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 0.96f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glUseProgram(progMandel);
        framePalette.bind(GLES20.GL_TEXTURE1);
        GLES20.glEnable(GLES20.GL_BLEND);
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
        applyJuliaUniforms(locMandel, true, mandelTimeSec, 0f, 0f,
                centerX, centerY, zoom, 0.5f, mandelShift);
        bindTexQuad(texVbo, locMandel.aPos, locMandel.aUv);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(locMandel.aPos, locMandel.aUv);
        framePalette.unbind(GLES20.GL_TEXTURE1);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(progTex);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, savedFbo);
        GLES20.glViewport(0, 0, viewW, viewH);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, dstTex);
        GLES20.glUniform1i(uTexLoc, 0);
        GLES20.glUniform1f(uDimLoc, 1f);
        bindTexQuad(texVbo);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glUseProgram(0);
    }

    // Advances a beat-stepped palette shift: +1/16 cycle per beat
    // (rising edge), short glide to target, slow drift between
    // beats. Returns the current shift; state lives in the arrays
    // at [target, shift, prevBeat] of the caller-owned slot.
    private float advancePaletteShift(float[] state, float dt) {
        float target = state[0];
        if (state[2] <= 0.5f && beatPulse > 0.5f) {
            target += 1f / 16f;
        }
        state[2] = beatPulse;
        target += dt * 0.01f;
        target -= (float) Math.floor(target);
        float diff = target - state[1];
        diff -= (float) Math.floor(diff + 0.5f);
        state[1] += diff * Math.min(1f, dt * 8f);
        state[1] -= (float) Math.floor(state[1]);
        state[0] = target;
        return state[1];
    }

    private final float[] plasmaShiftState = new float[3];
    private final float[] tunnelShiftState = new float[3];

    // Demoscene plasma cloud crossbred with the spectrum: sine
    // terms detuned by mid/high bands, flow speed and brightness
    // by bass, palette stepping on beats.
    void drawPlasma() {
        if (progPlasma == 0) {
            return;
        }
        float dt = dtSec();
        float bass = 0;
        float mid = 0;
        float high = 0;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i >= 14 && i < 38) {
                mid += smooth[i];
            } else if (i >= 38) {
                high += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        high /= Math.max(1, BARS - 38);
        plasmaTimeSec += dt * (1.0f + bass * 0.8f);
        float shift = advancePaletteShift(plasmaShiftState, dt);
        int savedFbo = beginHalfShader();
        framePalette.bind(GLES20.GL_TEXTURE1);
        GLES20.glUseProgram(progPlasma);
        if (locPlasma.uRes >= 0) {
            GLES20.glUniform2f(locPlasma.uRes, halfW, halfH);
        }
        if (locPlasma.uTime >= 0) {
            GLES20.glUniform1f(locPlasma.uTime, plasmaTimeSec);
        }
        if (locPlasma.uBass >= 0) {
            GLES20.glUniform1f(locPlasma.uBass, bass);
        }
        if (locPlasma.uMid >= 0) {
            GLES20.glUniform1f(locPlasma.uMid, mid);
        }
        if (locPlasma.uHigh >= 0) {
            GLES20.glUniform1f(locPlasma.uHigh, high);
        }
        if (locPlasma.uBeat >= 0) {
            GLES20.glUniform1f(locPlasma.uBeat, beatPulse);
        }
        if (locPlasma.uShift >= 0) {
            GLES20.glUniform1f(locPlasma.uShift, shift);
        }
        if (locPlasma.uPal >= 0) {
            GLES20.glUniform1i(locPlasma.uPal, 1);
        }
        bindTexQuad(texVbo, locPlasma.aPos, locPlasma.aUv);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(locPlasma.aPos, locPlasma.aUv);
        framePalette.unbind(GLES20.GL_TEXTURE1);
        endHalfShader(savedFbo);
    }

    // Demoscene tunnel flight crossbred with the spectrum: flight
    // speed from bass and beat pulses, rotation from mid band,
    // palette stepping on beats, center wobble in the shader.
    void drawColorTunnel() {
        if (progTunnel == 0) {
            return;
        }
        float dt = dtSec();
        float bass = 0;
        float mid = 0;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        tunnelFly += dt * (0.9f + bass * 2.0f + beatPulse * 0.7f
                + dropFlash * 1.5f);
        tunnelRot += dt * (0.05f + mid * 0.25f);
        float shift = advancePaletteShift(tunnelShiftState, dt);
        int savedFbo = beginHalfShader();
        framePalette.bind(GLES20.GL_TEXTURE1);
        GLES20.glUseProgram(progTunnel);
        if (locTunnel.uRes >= 0) {
            GLES20.glUniform2f(locTunnel.uRes, halfW, halfH);
        }
        if (locTunnel.uFly >= 0) {
            GLES20.glUniform1f(locTunnel.uFly, tunnelFly);
        }
        if (locTunnel.uRot >= 0) {
            GLES20.glUniform1f(locTunnel.uRot, tunnelRot);
        }
        if (locTunnel.uBass >= 0) {
            GLES20.glUniform1f(locTunnel.uBass, bass);
        }
        if (locTunnel.uBeat >= 0) {
            GLES20.glUniform1f(locTunnel.uBeat, beatPulse);
        }
        if (locTunnel.uShift >= 0) {
            GLES20.glUniform1f(locTunnel.uShift, shift);
        }
        if (locTunnel.uPal >= 0) {
            GLES20.glUniform1i(locTunnel.uPal, 1);
        }
        bindTexQuad(texVbo, locTunnel.aPos, locTunnel.aUv);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        unbindTexQuad(locTunnel.aPos, locTunnel.aUv);
        framePalette.unbind(GLES20.GL_TEXTURE1);
        endHalfShader(savedFbo);
    }

    void drawContainment() {
        if (!containment.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        boolean anchors = VizMode.byId(settings.mode).usesAnchorPalette();
        int texture = containment.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, framePalette, anchors, waveScratch, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawPlasmaCube() {
        if (!plasmaCube.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        plasmaCube.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                framePalette, smooth, waveScratch, beatPulse, ringStartMs);
    }

    void drawCubicFlower() {
        if (!cubicFlower.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = cubicFlower.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawSquareMinded() {
        if (!squareMinded.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = squareMinded.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawCartoonTrip() {
        if (!cartoonTrip.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = cartoonTrip.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawYayDots() {
        drawYay(yayDots);
    }

    void drawYayMkII() {
        drawYay(yayMkII);
    }

    void drawYayMkIII() {
        drawYay(yayMkIII);
    }

    void drawYay() {
        drawYay(yay);
    }

    private void drawYay(YayViz viz) {
        if (Boolean.getBoolean("yay.debug")) {
            System.out.println("drawYay ready=" + viz.isReady() + " mode=" + settings.mode);
        }
        if (!viz.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = viz.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawNeonCoaster() {
        if (!neonCoaster.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = neonCoaster.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawSpiro() {
        if (!spiro.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = spiro.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawWarmFreeform() {
        if (!warmFreeform.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = warmFreeform.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawAdrealine() {
        if (!adrealine.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = adrealine.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawBrainstorm() {
        if (!brainstorm.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = brainstorm.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawMolecules() {
        if (!molecules.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = molecules.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawUpwardCurrent() {
        if (!upwardCurrent.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = upwardCurrent.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawShadowGalaxy() {
        drawNebulaViz(shadowGalaxy);
    }

    void drawVortexGalaxy() {
        drawNebulaViz(vortexGalaxy);
    }

    private void drawNebulaViz(NebulaViz viz) {
        if (!viz.isReady()) {
            return;
        }
        float bass = 0f;
        float mid = 0f;
        float high = 0f;
        for (int i = 0; i < BARS; i++) {
            if (i < 6) {
                bass += smooth[i];
            } else if (i < 38) {
                mid += smooth[i];
            } else {
                high += smooth[i];
            }
        }
        bass /= 6f;
        mid /= 24f;
        high /= Math.max(1, BARS - 38);
        viz.draw(Math.max(1, viewW), Math.max(1, viewH),
                bass, mid, high, beatPulse);
    }

    void drawJelloCube() {
        if (!jelloCube.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = jelloCube.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawMtDoom() {
        if (!mtDoom.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = mtDoom.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawBrainbug() {
        if (!brainbug.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = brainbug.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawMtFire() {
        if (!mtFire.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = mtFire.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawMercury() {
        if (!mercury.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = mercury.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawChinook() {
        if (!chinook.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = chinook.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawSpeed() {
        if (!speed.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = speed.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawSeismo() {
        if (!seismo.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = seismo.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawGolden() {
        if (!golden.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = golden.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawDreamtime() {
        if (!dreamtime.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = dreamtime.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawGace() {
        if (!gace.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = gace.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawDeadWorld() {
        if (!deadWorld.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = deadWorld.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawFury() {
        if (!fury.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = fury.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawGeometric() {
        if (!geometric.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = geometric.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawAqua() {
        if (!aqua.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = aqua.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawOdour() {
        if (!odour.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = odour.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs, target);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawZeroG() {
        if (!zeroG.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = zeroG.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawRetrosquares() {
        if (!retrosquares.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = retrosquares.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawAlien() {
        if (!alien.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = alien.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawCheckers() {
        if (!checkers.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = checkers.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawFractal() {
        if (!fractal.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = fractal.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawSilk() {        if (!silk.isReady()) {
            return;
        }
        if (!PlaybackService.copyWaveform(waveScratch)) {
            Arrays.fill(waveScratch, 0f);
        }
        Arrays.fill(avsBeatWave, 0f);
        float[] stereo = PlaybackService.copyStereoWaveform(avsBeatWave) ? avsBeatWave : null;
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = silk.draw(texVbo, Math.max(1, viewW), Math.max(1, viewH),
                savedFbo, waveScratch, stereo, ringStartMs);
        if (texture != 0) {
            presentShaderTarget(savedFbo, texture);
        }
    }

    void drawMandelKnot() {
        if (!mandelKnot.isReady()) {
            return;
        }
        GLES20.glGetIntegerv(GLES20.GL_FRAMEBUFFER_BINDING, fbBindingScratch, 0);
        int savedFbo = fbBindingScratch[0];
        int texture = mandelKnot.draw(framePalette, smooth, beatPulse, dropFlash, ringStartMs,
                Math.max(1, viewW / 2), Math.max(1, viewH / 2),
                (float) Math.max(1, viewW) / Math.max(1, viewH));
        presentShaderTarget(savedFbo, texture);
    }

    void drawVu() {
        vuStyle = settings.palette + 2;
        vuWinamp = settings.palette >= 3;
        long upd = PlaybackService.vuUpdatedMs();
        boolean fresh = upd > 0 && SystemClock.elapsedRealtime() - upd < 600;
        if (fresh) {
            PlaybackService.copyVuDb(vuTarget);
        } else {
            Arrays.fill(vuTarget, -60f);
        }
        for (int ch = 0; ch < 2; ch++) {
            float tRms = vuTarget[2 + ch];
            float tPeak = vuTarget[ch];
            vuDispRms[ch] += (tRms > vuDispRms[ch] ? 0.5f : 0.08f)
                    * (tRms - vuDispRms[ch]);
            vuDispPeak[ch] = Math.max(tPeak, vuDispPeak[ch] - 0.5f);
        }
        int vi = 0;
        vi = drawMeter(vi, 0.20f, vuDispPeak[0], vuDispRms[0]);
        vi = drawMeter(vi, -0.16f, vuDispPeak[1], vuDispRms[1]);
        drawColored(vi, -1);
    }

    private int drawMeter(int vi, float centerY, float peakDb, float rmsDb) {
        float x0 = -0.92f;
        float x1 = 0.45f;
        float h = 0.17f;
        float y0 = centerY - h / 2;
        float y1 = centerY + h / 2;
        vi = quad(vi, x0, y0, x1, y1,
                0.07f, 0.07f, 0.07f, 1f, 0.07f, 0.07f, 0.07f, 1f);
        int segs = 28;
        float rmsFrac = clamp01((rmsDb + 60f) / 60f);
        for (int s = 0; s < segs; s++) {
            float segW = (x1 - x0) / segs;
            float sx0 = x0 + s * segW + segW * 0.12f;
            float sx1 = x0 + (s + 1) * segW - segW * 0.12f;
            float dbLow = -60f + 60f * s / segs;
            float[] col;
            if (vuWinamp) {
                if (vuStyle == 8) {
                    voiceprintColor((dbLow + 60f) / 60f, vuSegRgb);
                } else if (vuStyle == 9) {
                    rampAt(CYANPINK_PALETTE, (dbLow + 60f) / 60f, vuSegRgb);
                } else if (vuStyle == 10) {
                    rampAt(PULSEVIZ_PALETTE, (dbLow + 60f) / 60f, vuSegRgb);
                } else {
                    winampPaletteAt(17f - (dbLow + 60f) / 60f * 15f, vuSegRgb);
                }
                col = vuSegRgb;
            } else {
                col = dbLow < -12f ? ZONE_GREEN
                        : dbLow < -3f ? ZONE_YELLOW : ZONE_RED;
            }
            float midFrac = (s + 0.5f) / segs;
            float a = midFrac <= rmsFrac ? 1f : 0.15f;
            vi = quad(vi, sx0, y0 + 0.012f, sx1, y1 - 0.012f,
                    col[0], col[1], col[2], a, col[0], col[1], col[2], a);
        }
        float px = x0 + (x1 - x0) * clamp01((peakDb + 60f) / 60f);
        vi = quad(vi, px - 0.004f, y0 - 0.03f, px + 0.004f, y1 + 0.03f,
                1f, 1f, 1f, 0.95f, 1f, 1f, 1f, 0.95f);
        return vi;
    }
}
