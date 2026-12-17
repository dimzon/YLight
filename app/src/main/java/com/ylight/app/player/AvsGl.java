package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * Shared GPU pipeline for the GL AVS preset ports: full-screen shader
 * passes for every whole-frame AVS effect (invert/OneTone/Fadeout/ColorFade/
 * Contrast/Brightness/Multiplier/ChannelShift/ColorMap/Blur/FastBright/
 * list blend/Trans/Dynamic Movement/Blitter/Convolution), line-quad drawing
 * via {@link LineRaster}, and FBO/texture helpers. One instance is shared by
 * all GPU preset ports and (re)compiled in {@code SpectrumRenderer.onSurfaceCreated}.
 *
 * <p>All pixel math uses integer 0..255 emulation in highp floats and
 * NEAREST-filtered FBO textures, so results stay very close to AvsEngine
 * while every per-pixel operation runs on the GPU.</p>
 */
final class AvsGl {
    static final int W = AvsCpu.W;
    static final int H = AvsCpu.H;

    static final String VERT_TEX = "attribute vec2 aPos;\n"
            + "attribute vec2 aUv;\n"
            + "varying vec2 vUv;\n"
            + "void main(){ vUv=aUv; gl_Position=vec4(aPos,0.0,1.0); }\n";

    static final String LINE_VERTEX = "attribute vec2 aPos;\n"
            + "attribute vec3 aColor;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " vColor=aColor;\n"
            + "}\n";

    static final String PACKED_LINE_VERTEX = "attribute vec2 aPos;\n"
            + "attribute float aColor;\n"
            + "varying vec3 vColor;\n"
            + "uniform vec2 uResolution;\n"
            + "void main(){\n"
            + " vec2 p=aPos/uResolution;\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " float c=aColor;\n"
            + " float r=floor(c/65536.0);\n"
            + " float g=floor((c-r*65536.0)/256.0);\n"
            + " float b=c-r*65536.0-g*256.0;\n"
            + " vColor=vec3(r,g,b)/255.0;\n"
            + "}\n";

    static final String LINE_FRAGMENT = "precision highp float;\n"
            + "varying vec3 vColor;\n"
            + "uniform float uAlpha,uSolid;\n"
            + "uniform vec3 uSolidColor;\n"
            + "void main(){\n"
            + " vec3 c=(uSolid>0.5)?uSolidColor:(floor(vColor*255.0+0.5)/255.0);\n"
            + " gl_FragColor=vec4(c,uAlpha);\n"
            + "}\n";

    // Coloured packed strip path: one vec3 attribute (x, y, packed rgb),
    // baked 320x200 resolution and no solid-colour uniforms, so each
    // per-frame line draw issues fewer GLES calls.
    static final String PACKED_LINE_COLOR_VERTEX = "attribute vec3 aPosColor;\n"
            + "varying vec3 vColor;\n"
            + "void main(){\n"
            + " vec2 p=aPosColor.xy/vec2(320.0,200.0);\n"
            + " gl_Position=vec4(p.x*2.0-1.0,1.0-p.y*2.0,0.0,1.0);\n"
            + " float c=aPosColor.z;\n"
            + " float r=floor(c/65536.0);\n"
            + " float g=floor((c-r*65536.0)/256.0);\n"
            + " float b=c-r*65536.0-g*256.0;\n"
            + " vColor=vec3(r,g,b)/255.0;\n"
            + "}\n";

    static final String PACKED_LINE_COLOR_FRAGMENT = "precision highp float;\n"
            + "varying vec3 vColor;\n"
            + "uniform float uAlpha;\n"
            + "void main(){\n"
            + " vec3 c=floor(vColor*255.0+0.5)/255.0;\n"
            + " gl_FragColor=vec4(c,uAlpha);\n"
            + "}\n";

    static final String INVERT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " gl_FragColor=vec4((255.0-c)/255.0,1.0);\n"
            + "}\n";

    static final String COLORFADE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uFs1,uFs2,uFs3;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float xp=c.g-c.b;\n"
            + " float yp=c.b-c.r;\n"
            + " float t0,t1,t2;\n"
            + " if(xp>0.0 && xp>-yp){ t0=uFs3; t1=uFs2; t2=uFs1; }\n"
            + " else if(yp<0.0 && xp<-yp){ t0=uFs2; t1=uFs1; t2=uFs3; }\n"
            + " else if(xp<0.0 && yp>0.0){ t0=uFs1; t1=uFs3; t2=uFs2; }\n"
            + " else { t0=uFs3; t1=uFs3; t2=uFs3; }\n"
            + " vec3 o=clamp(c+vec3(t0,t1,t2),0.0,255.0);\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String CONTRAST_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uClip,uClipOut;\n"
            + "uniform float uEnabled,uDist;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 cl=floor(uClip*255.0+0.5);\n"
            + " bool hit;\n"
            + " if(uEnabled<1.5){ hit=(c.r<=cl.r && c.g<=cl.g && c.b<=cl.b); }\n"
            + " else if(uEnabled<2.5){ hit=(c.r>=cl.r && c.g>=cl.g && c.b>=cl.b); }\n"
            + " else {\n"
            + "  vec3 d=c-cl;\n"
            + "  hit=(dot(d,d)<=uDist*uDist);\n"
            + " }\n"
            + " vec3 o=hit ? floor(uClipOut*255.0+0.5) : c;\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String BRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uF;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=clamp(floor(c*uF+0.5),0.0,255.0);\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String MUL_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uFactor,uSpecial;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o;\n"
            + " if(uSpecial>1.5){ o=(c.r>254.5 && c.g>254.5 && c.b>254.5)?vec3(255.0):vec3(0.0); }\n"
            + " else if(uSpecial>0.5){ o=(c.r+c.g+c.b>0.5)?vec3(255.0):vec3(0.0); }\n"
            + " else { o=clamp(floor(c*uFactor+0.5),0.0,255.0); }\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String SHIFT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uP0,uP1,uP2;\n"
            + "float pick(vec3 c,float i){\n"
            + " if(i<0.5) return c.r;\n"
            + " if(i<1.5) return c.g;\n"
            + " return c.b;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=vec3(pick(c,uP0),pick(c,uP1),pick(c,uP2));\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String BLEND_SHADER_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA,uB,uC;\n"
            + "uniform float uMode,uAlpha,uInvert;\n"
            + "float adj1(float d,float s,float a){\n"
            + " float v=(s-d)*a/255.0;\n"
            + " v=(v<0.0)?ceil(v-0.0001):floor(v+0.0001);\n"
            + " return clamp(d+v,0.0,255.0);\n"
            + "}\n"
            + "vec3 adj(vec3 d,vec3 s,float a){\n"
            + " return vec3(adj1(d.r,s.r,a),adj1(d.g,s.g,a),adj1(d.b,s.b,a));\n"
            + "}\n"
            + "float xor1(float a,float b){\n"
            + " float r=0.0; float bit=1.0;\n"
            + " for(int i=0;i<8;i++){\n"
            + "  float ba=mod(floor(a/bit),2.0);\n"
            + "  float bb=mod(floor(b/bit),2.0);\n"
            + "  r+=abs(ba-bb)*bit;\n"
            + "  bit*=2.0;\n"
            + " }\n"
            + " return r;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " vec3 c=floor(texture2D(uC,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=b;\n"
            + " if(uMode<1.5){ o=b; }\n"
            + " else if(uMode<2.5){ o=floor((a+b)*0.5); }\n"
            + " else if(uMode<3.5){ o=max(a,b); }\n"
            + " else if(uMode<4.5){ o=min(vec3(255.0),a+b); }\n"
            + " else if(uMode<5.5){ o=max(vec3(0.0),a-b); }\n"
            + " else if(uMode<6.5){ o=max(vec3(0.0),b-a); }\n"
            + " else if(uMode<9.5){ o=floor((a+b)*0.5); }\n"
            + " else if(uMode<10.5){ o=adj(a,b,uAlpha); }\n"
            + " else if(uMode<11.5){ o=floor(a*b/255.0); }\n"
            + " else if(uMode<12.5){\n"
            + "  float d=max(c.r,max(c.g,c.b));\n"
            + "  if(uInvert>0.5) d=255.0-d;\n"
            + "  o=adj(a,b,d);\n"
            + " }\n"
            + " else if(uMode<13.5){ o=min(a,b); }\n"
            + " else { o=b; }\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // XOR list blend is separate: mode 9 in BLEND handles avg like list
    // mode 9? No: list mode 9 is XOR, list mode 2 is avg. See blend() caller:
    // we pass mode values matching applyListBlend, so add explicit XOR case.
    static final String BLEND2_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uA,uB,uC;\n"
            + "uniform float uMode,uAlpha,uInvert;\n"
            + "float adj1(float d,float s,float a){\n"
            + " float v=(s-d)*a/255.0;\n"
            + " v=(v<0.0)?ceil(v-0.0001):floor(v+0.0001);\n"
            + " return clamp(d+v,0.0,255.0);\n"
            + "}\n"
            + "vec3 adj(vec3 d,vec3 s,float a){\n"
            + " return vec3(adj1(d.r,s.r,a),adj1(d.g,s.g,a),adj1(d.b,s.b,a));\n"
            + "}\n"
            + "float xor1(float a,float b){\n"
            + " float r=0.0; float bit=1.0;\n"
            + " for(int i=0;i<8;i++){\n"
            + "  float ba=mod(floor(a/bit),2.0);\n"
            + "  float bb=mod(floor(b/bit),2.0);\n"
            + "  r+=abs(ba-bb)*bit;\n"
            + "  bit*=2.0;\n"
            + " }\n"
            + " return r;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uA,vUv).rgb*255.0+0.5);\n"
            + " vec3 b=floor(texture2D(uB,vUv).rgb*255.0+0.5);\n"
            + " vec3 c=floor(texture2D(uC,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=b;\n"
            + " if(uMode<1.5){ o=b; }\n"
            + " else if(uMode<2.5){ o=floor((a+b)*0.5); }\n"
            + " else if(uMode<3.5){ o=max(a,b); }\n"
            + " else if(uMode<4.5){ o=min(vec3(255.0),a+b); }\n"
            + " else if(uMode<5.5){ o=max(vec3(0.0),a-b); }\n"
            + " else if(uMode<6.5){ o=max(vec3(0.0),b-a); }\n"
            + " else if(uMode<9.5){ o=vec3(xor1(a.r,b.r),xor1(a.g,b.g),xor1(a.b,b.b)); }\n"
            + " else if(uMode<10.5){ o=adj(a,b,uAlpha); }\n"
            + " else if(uMode<11.5){ o=floor(a*b/255.0); }\n"
            + " else if(uMode<12.5){\n"
            + "  float d=max(c.r,max(c.g,c.b));\n"
            + "  if(uInvert>0.5) d=255.0-d;\n"
            + "  o=adj(a,b,d);\n"
            + " }\n"
            + " else if(uMode<13.5){ o=min(a,b); }\n"
            + " else { o=b; }\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    static final String CMAP_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex,uMap;\n"
            + "uniform float uKey,uBlend,uAlpha;\n"
            + "float xor1(float a,float b){\n"
            + " float r=0.0; float bit=1.0;\n"
            + " for(int i=0;i<8;i++){\n"
            + "  float ba=mod(floor(a/bit),2.0);\n"
            + "  float bb=mod(floor(b/bit),2.0);\n"
            + "  r+=abs(ba-bb)*bit;\n"
            + "  bit*=2.0;\n"
            + " }\n"
            + " return r;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 p=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float key;\n"
            + " if(uKey<0.5) key=p.r;\n"
            + " else if(uKey<1.5) key=p.g;\n"
            + " else if(uKey<2.5) key=p.b;\n"
            + " else if(uKey<3.5) key=min(floor((p.r+p.g+p.b)*0.5),255.0);\n"
            + " else if(uKey<4.5) key=max(p.r,max(p.g,p.b));\n"
            + " else key=floor((p.r+p.g+p.b)/3.0);\n"
            + " vec3 m=floor(texture2D(uMap,vec2((key+0.5)/256.0,0.5)).rgb*255.0+0.5);\n"
            + " vec3 o=m;\n"
            + " if(uBlend<0.5){ o=m; }\n"
            + " else if(uBlend<1.5){ o=min(vec3(255.0),p+m); }\n"
            + " else if(uBlend<2.5){ o=max(p,m); }\n"
            + " else if(uBlend<3.5){ o=min(p,m); }\n"
            + " else if(uBlend<4.5){ o=floor((p+m)*0.5); }\n"
            + " else if(uBlend<5.5){ o=max(vec3(0.0),p-m); }\n"
            + " else if(uBlend<6.5){ o=max(vec3(0.0),m-p); }\n"
            + " else if(uBlend<7.5){ o=floor(p*m/255.0); }\n"
            + " else if(uBlend<8.5){ o=vec3(xor1(p.r,m.r),xor1(p.g,m.g),xor1(p.b,m.b)); }\n"
            + " else if(uBlend<9.5){\n"
            + "  float v=floor(uAlpha); float iv=255.0-v;\n"
            + "  o=floor(m*v/255.0)+floor(p*iv/255.0);\n"
            + " }\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    static final String BLUR4_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 wr=vec3(0.0);\n"
            + " for(int k=0;k<4;k++){\n"
            + "  float dx=(k==0)?0.0:((k==1)?0.0:((k==2)?-1.0:1.0));\n"
            + "  float dy=(k==0)?-1.0:((k==1)?1.0:0.0);\n"
            + "  float xx=clamp(px+dx,0.0,uSize.x-1.0);\n"
            + "  float yy=clamp(py+dy,0.0,uSize.y-1.0);\n"
            + "  wr+=floor(texture2D(uTex,vec2((xx+0.5)/uSize.x,1.0-(yy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " }\n"
            + " vec3 o=floor((4.0*c+wr)/8.0);\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String FASTBRIGHT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uDir;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=(uDir<0.5)?min(c*2.0,vec3(255.0)):floor(c*0.5);\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String TRANS_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc,uMapX,uMapY;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uSubpixel,uBlend;\n"
            + "vec3 bil4(vec3 c00,vec3 c10,vec3 c01,vec3 c11,float tx,float ty){\n"
            + " float ox=1.0-tx; float oy=1.0-ty;\n"
            + " vec3 v=c00*ox*oy+c10*tx*oy+c01*ox*ty+c11*tx*ty;\n"
            + " return clamp(floor(v+0.5),0.0,255.0);\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 mx=floor(texture2D(uMapX,vUv).rgb*255.0+0.5);\n"
            + " vec3 my=floor(texture2D(uMapY,vUv).rgb*255.0+0.5);\n"
            + " float sx=(mx.r*65536.0+mx.g*256.0+mx.b)/16777215.0*uSize.x;\n"
            + " float sy=(my.r*65536.0+my.g*256.0+my.b)/16777215.0*uSize.y;\n"
            + " vec3 sampled;\n"
            + " if(uSubpixel>0.5){\n"
            + "  float x0=floor(sx); float y0=floor(sy);\n"
            + "  float tx=sx-x0; float ty=sy-y0;\n"
            + "  float xx0=clamp(x0,0.0,uSize.x-1.0); float xx1=clamp(x0+1.0,0.0,uSize.x-1.0);\n"
            + "  float yy0=clamp(y0,0.0,uSize.y-1.0); float yy1=clamp(y0+1.0,0.0,uSize.y-1.0);\n"
            + "  vec3 c00=floor(texture2D(uSrc,vec2((xx0+0.5)/uSize.x,1.0-(yy0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c10=floor(texture2D(uSrc,vec2((xx1+0.5)/uSize.x,1.0-(yy0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c01=floor(texture2D(uSrc,vec2((xx0+0.5)/uSize.x,1.0-(yy1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c11=floor(texture2D(uSrc,vec2((xx1+0.5)/uSize.x,1.0-(yy1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  sampled=bil4(c00,c10,c01,c11,tx,ty);\n"
            + " } else {\n"
            + "  float ix=clamp(floor(sx+0.5),0.0,uSize.x-1.0);\n"
            + "  float iy=clamp(floor(sy+0.5),0.0,uSize.y-1.0);\n"
            + "  sampled=floor(texture2D(uSrc,vec2((ix+0.5)/uSize.x,1.0-(iy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " }\n"
            + " vec3 orig=floor(texture2D(uSrc,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=(uBlend>0.5)?floor((orig+sampled)*0.5):sampled;\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    static final String GRAD_ADD_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uRoot,uGrad;\n"
            + "void main(){\n"
            + " vec3 a=floor(texture2D(uRoot,vUv).rgb*255.0+0.5);\n"
            + " vec3 s=floor(texture2D(uGrad,vec2(0.5,vUv.y)).rgb*255.0+0.5);\n"
            + " vec3 o=min(vec3(255.0),a+s);\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    static final String DM_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc,uDst,uGridX,uGridY,uGridA;\n"
            + "uniform vec2 uSize,uGridSize;\n"
            + "uniform float uGx,uGy,uWrap,uSubpixel,uBlend,uUseDstColor;\n"
            + "uniform vec3 uDstColor;\n"
            + "float decG(vec4 t){ vec4 b=floor(t*255.0+0.5);\n"
            + " float hi=b.r*256.0+b.g; if(hi>=32768.0) hi-=65536.0;\n"
            + " return hi+(b.b*256.0+b.a)/65536.0; }\n"
            + "vec3 bil4(vec3 c00,vec3 c10,vec3 c01,vec3 c11,float tx,float ty){\n"
            + " float ox=1.0-tx; float oy=1.0-ty;\n"
            + " vec3 v=c00*ox*oy+c10*tx*oy+c01*ox*ty+c11*tx*ty;\n"
            + " return clamp(floor(v+0.5),0.0,255.0);\n"
            + "}\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float gxf=px*(uGx-1.0)/(uSize.x-1.0);\n"
            + " float gyf=py*(uGy-1.0)/(uSize.y-1.0);\n"
            + " float i0=min(floor(gxf),uGx-2.0);\n"
            + " float j0=min(floor(gyf),uGy-2.0);\n"
            + " float fx=gxf-i0; float fy=gyf-j0;\n"
            + " vec2 gu=vec2((i0+0.5)/uGridSize.x,(j0+0.5)/uGridSize.y);\n"
            + " vec2 u00=gu;\n"
            + " vec2 u10=gu+vec2(1.0/uGridSize.x,0.0);\n"
            + " vec2 u01=gu+vec2(0.0,1.0/uGridSize.y);\n"
            + " vec2 u11=gu+vec2(1.0/uGridSize.x,1.0/uGridSize.y);\n"
            + " float x00=decG(texture2D(uGridX,u00)); float x10=decG(texture2D(uGridX,u10));\n"
            + " float x01=decG(texture2D(uGridX,u01)); float x11=decG(texture2D(uGridX,u11));\n"
            + " float y00=decG(texture2D(uGridY,u00)); float y10=decG(texture2D(uGridY,u10));\n"
            + " float y01=decG(texture2D(uGridY,u01)); float y11=decG(texture2D(uGridY,u11));\n"
            + " float a00=floor(texture2D(uGridA,u00).r*255.0+0.5)/255.0;\n"
            + " float a10=floor(texture2D(uGridA,u10).r*255.0+0.5)/255.0;\n"
            + " float a01=floor(texture2D(uGridA,u01).r*255.0+0.5)/255.0;\n"
            + " float a11=floor(texture2D(uGridA,u11).r*255.0+0.5)/255.0;\n"
            + " float ox=1.0-fx; float oy=1.0-fy;\n"
            + " float sx=x00*ox*oy+x10*fx*oy+x01*ox*fy+x11*fx*fy;\n"
            + " float sy=y00*ox*oy+y10*fx*oy+y01*ox*fy+y11*fx*fy;\n"
            + " float al=a00*ox*oy+a10*fx*oy+a01*ox*fy+a11*fx*fy;\n"
            + " if(uWrap>0.5){ sx=mod(sx,uSize.x); sy=mod(sy,uSize.y); }\n"
            + " vec3 sampled;\n"
            + " if(uSubpixel>0.5){\n"
            + "  float x0=floor(sx); float y0=floor(sy);\n"
            + "  float tx=sx-x0; float ty=sy-y0;\n"
            + "  float xx0=clamp(x0,0.0,uSize.x-1.0); float xx1=clamp(x0+1.0,0.0,uSize.x-1.0);\n"
            + "  float yy0=clamp(y0,0.0,uSize.y-1.0); float yy1=clamp(y0+1.0,0.0,uSize.y-1.0);\n"
            + "  vec3 c00=floor(texture2D(uSrc,vec2((xx0+0.5)/uSize.x,1.0-(yy0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c10=floor(texture2D(uSrc,vec2((xx1+0.5)/uSize.x,1.0-(yy0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c01=floor(texture2D(uSrc,vec2((xx0+0.5)/uSize.x,1.0-(yy1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  vec3 c11=floor(texture2D(uSrc,vec2((xx1+0.5)/uSize.x,1.0-(yy1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + "  sampled=bil4(c00,c10,c01,c11,tx,ty);\n"
            + " } else {\n"
            + "  float cx=clamp(floor(sx+0.5),0.0,uSize.x-1.0);\n"
            + "  float cy=clamp(floor(sy+0.5),0.0,uSize.y-1.0);\n"
            + "  sampled=floor(texture2D(uSrc,vec2((cx+0.5)/uSize.x,1.0-(cy+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " }\n"
            + " vec3 o=sampled;\n"
            + " if(uBlend>0.5){\n"
            + "  vec3 orig=(uUseDstColor>0.5)?floor(uDstColor*255.0+0.5):floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + "  float a=clamp(floor(al*255.0+0.5),0.0,255.0);\n"
            + "  vec3 q=(sampled-orig)*a/255.0;\n"
            + "  q=vec3(q.r<0.0?ceil(q.r-0.0001):floor(q.r+0.0001),q.g<0.0?ceil(q.g-0.0001):floor(q.g+0.0001),q.b<0.0?ceil(q.b-0.0001):floor(q.b+0.0001));\n"
            + "  o=clamp(orig+q,0.0,255.0);\n"
            + " }\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    // Nomove alpha field (Fury): bilinear alpha -> grey frame 255-round(al*255).
    static final String DM_ALPHA_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uGridA;\n"
            + "uniform vec2 uSize,uGridSize;\n"
            + "uniform float uGx,uGy,uInvert;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float gxf=px*(uGx-1.0)/(uSize.x-1.0);\n"
            + " float gyf=py*(uGy-1.0)/(uSize.y-1.0);\n"
            + " float i0=min(floor(gxf),uGx-2.0);\n"
            + " float j0=min(floor(gyf),uGy-2.0);\n"
            + " float fx=gxf-i0; float fy=gyf-j0;\n"
            + " vec2 gu=vec2((i0+0.5)/uGridSize.x,(j0+0.5)/uGridSize.y);\n"
            + " float a00=floor(texture2D(uGridA,gu).r*255.0+0.5)/255.0;\n"
            + " float a10=floor(texture2D(uGridA,gu+vec2(1.0/uGridSize.x,0.0)).r*255.0+0.5)/255.0;\n"
            + " float a01=floor(texture2D(uGridA,gu+vec2(0.0,1.0/uGridSize.y)).r*255.0+0.5)/255.0;\n"
            + " float a11=floor(texture2D(uGridA,gu+vec2(1.0/uGridSize.x,1.0/uGridSize.y)).r*255.0+0.5)/255.0;\n"
            + " float ox=1.0-fx; float oy=1.0-fy;\n"
            + " float al=a00*ox*oy+a10*fx*oy+a01*ox*fy+a11*fx*fy;\n"
            + " float a=floor(al*255.0+0.5);\n"
            + " float v=(uInvert>0.5)?(255.0-a):a;\n"
            + " gl_FragColor=vec4(vec3(v)/255.0,1.0);\n"
            + "}\n";

    static final String BLITTER_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uSrc;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uScale,uBlend;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float sx=uSize.x*0.5+(px-uSize.x*0.5)*uScale;\n"
            + " float sy=uSize.y*0.5+(py-uSize.y*0.5)*uScale;\n"
            + " float wx=mod(sx,uSize.x); float wy=mod(sy,uSize.y);\n"
            + " float x0=floor(wx); float y0=floor(wy);\n"
            + " float tx=wx-x0; float ty=wy-y0;\n"
            + " float x1=mod(x0+1.0,uSize.x); float y1=mod(y0+1.0,uSize.y);\n"
            + " vec3 c00=floor(texture2D(uSrc,vec2((x0+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c10=floor(texture2D(uSrc,vec2((x1+0.5)/uSize.x,1.0-(y0+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c01=floor(texture2D(uSrc,vec2((x0+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " vec3 c11=floor(texture2D(uSrc,vec2((x1+0.5)/uSize.x,1.0-(y1+0.5)/uSize.y)).rgb*255.0+0.5);\n"
            + " float ox=1.0-tx; float oy=1.0-ty;\n"
            + " vec3 v=c00*ox*oy+c10*tx*oy+c01*ox*ty+c11*tx*ty;\n"
            + " vec3 sampled=clamp(floor(v+0.5),0.0,255.0);\n"
            + " vec3 orig=floor(texture2D(uSrc,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=(uBlend>0.5)?floor((orig+sampled)*0.5):sampled;\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String XOR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst,uMask;\n"
            + "float xor1(float a,float b){\n"
            + " float r=0.0; float bit=1.0;\n"
            + " for(int i=0;i<8;i++){\n"
            + "  float ba=mod(floor(a/bit),2.0);\n"
            + "  float bb=mod(floor(b/bit),2.0);\n"
            + "  r+=abs(ba-bb)*bit;\n"
            + "  bit*=2.0;\n"
            + " }\n"
            + " return r;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 d=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " vec3 m=floor(texture2D(uMask,vUv).rgb*255.0+0.5);\n"
            + " vec3 o=vec3(xor1(d.r,m.r),xor1(d.g,m.g),xor1(d.b,m.b));\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    static final String MIRROR_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform vec4 uBits;\n" // h4 (right from left), h8, v1 (bottom from top), v2 (top from bottom)
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " float sx=px; float sy=py;\n"
            + " bool vert=false;\n"
            + " if(py>=floor(uSize.y*0.5)){\n"
            + "  if(uBits.z>0.5){ sy=uSize.y-1.0-py; vert=true; }\n"
            + " } else {\n"
            + "  if(uBits.w>0.5){ sy=uSize.y-1.0-py; vert=true; }\n"
            + " }\n"
            + " if(!vert){\n"
            + "  if(px>=floor(uSize.x*0.5)){\n"
            + "   if(uBits.x>0.5) sx=uSize.x-1.0-px;\n"
            + "  } else {\n"
            + "   if(uBits.y>0.5) sx=uSize.x-1.0-px;\n"
            + "  }\n"
            + " }\n"
            + " gl_FragColor=texture2D(uTex,vec2((sx+0.5)/uSize.x,1.0-(sy+0.5)/uSize.y));\n"
            + "}\n";

    static final String XOR_PARITY_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uDst,uMask;\n"
            + "uniform vec3 uColor;\n"
            + "float xor1(float a,float b){\n"
            + " float r=0.0; float bit=1.0;\n"
            + " for(int i=0;i<8;i++){\n"
            + "  float ba=mod(floor(a/bit),2.0);\n"
            + "  float bb=mod(floor(b/bit),2.0);\n"
            + "  r+=abs(ba-bb)*bit;\n"
            + "  bit*=2.0;\n"
            + " }\n"
            + " return r;\n"
            + "}\n"
            + "void main(){\n"
            + " vec3 d=floor(texture2D(uDst,vUv).rgb*255.0+0.5);\n"
            + " float cnt=floor(texture2D(uMask,vUv).r*255.0+0.5);\n"
            + " if(mod(cnt,2.0)>0.5){\n"
            + "  vec3 c=floor(uColor*255.0+0.5);\n"
            + "  d=vec3(xor1(d.r,c.r),xor1(d.g,c.g),xor1(d.b,c.b));\n"
            + " }\n"
            + " gl_FragColor=vec4(d/255.0,1.0);\n"
            + "}\n";

    private int pInvert, pOnetone, pFadeout, pColorFade, pContrast, pBright,
            pMul, pShift, pCmap, pBlur4, pFastBright, pBlend, pTrans, pDm,
            pDmAlpha, pBlitter, pConv, pLine, pXor, pMirror, pXorParity;

    private int lInvertTex;
    private int lOneTex, lOneColor, lOneInvert, lOneBlend, lOneAvg;
    private int lFadeTex, lFadeFade, lFadeHasColor, lFadeColor;
    private int lColFadeTex, lColFs1, lColFs2, lColFs3;
    private int lConTex, lConEnabled, lConClip, lConClipOut, lConDist;
    private int lBrTex, lBrF;
    private int lMulTex, lMulFactor, lMulSpecial;
    private int lShTex, lShP0, lShP1, lShP2;
    private int lCmTex, lCmMap, lCmKey, lCmBlend, lCmAlpha;
    private int lBlurTex, lBlurSize;
    private int lFbTex, lFbDir;
    private int lBdA, lBdB, lBdC, lBdMode, lBdAlpha, lBdInvert;
    private int lTrSrc, lTrMapX, lTrMapY, lTrSubpixel, lTrBlend, lTrSize;
    private int lGaRoot, lGaGrad;
    private int lDmSrc, lDmDst, lDmGx, lDmGy, lDmA, lDmUx, lDmUy, lDmWrap,
            lDmSubpixel, lDmBlend, lDmSize, lDmGridSize, lDmUseDstColor, lDmDstColor;
    private int lDaGridA, lDaSize, lDaGridSize, lDaGx, lDaGy, lDaInvert;
    private int lBlSrc, lBlScale, lBlBlend, lBlSize;
    private int lCvSource, lCvSize, lCvKernel, lCvScale, lCvBias;
    private int lLnResolution, lLnAlpha, lLnSolid, lLnSolidColor;
    private int lLpResolution, lLpAlpha, lLpSolid, lLpSolidColor;
    private int pLinePackedColor;
    private int lLpcAlpha;
    private float lastPackedColorAlpha = Float.NaN;
    private int lXoDst, lXoMask;
    private int lMrTex, lMrSize, lMrBits;
    private int lXpDst, lXpMask, lXpColor;

    private int lineVbo;
    private FloatBuffer lineUpload;
    private ByteBuffer texScratch;
    private final int[] oneInts = new int[1];

    boolean init() {
        pInvert = SpectrumRenderer.linkProgram(VERT_TEX, INVERT_FRAGMENT);
        pOnetone = SpectrumRenderer.linkProgram(VERT_TEX, ToneFadeGl.ONETONE_FRAGMENT);
        pFadeout = SpectrumRenderer.linkProgram(VERT_TEX, ToneFadeGl.FADEOUT_FRAGMENT);
        pColorFade = SpectrumRenderer.linkProgram(VERT_TEX, COLORFADE_FRAGMENT);
        pContrast = SpectrumRenderer.linkProgram(VERT_TEX, CONTRAST_FRAGMENT);
        pBright = SpectrumRenderer.linkProgram(VERT_TEX, BRIGHT_FRAGMENT);
        pMul = SpectrumRenderer.linkProgram(VERT_TEX, MUL_FRAGMENT);
        pShift = SpectrumRenderer.linkProgram(VERT_TEX, SHIFT_FRAGMENT);
        pCmap = SpectrumRenderer.linkProgram(VERT_TEX, CMAP_FRAGMENT);
        pBlur4 = SpectrumRenderer.linkProgram(VERT_TEX, BLUR4_FRAGMENT);
        pFastBright = SpectrumRenderer.linkProgram(VERT_TEX, FASTBRIGHT_FRAGMENT);
        pBlend = SpectrumRenderer.linkProgram(VERT_TEX, BLEND2_FRAGMENT);
        pTrans = SpectrumRenderer.linkProgram(VERT_TEX, TRANS_FRAGMENT);
        pGradAdd = SpectrumRenderer.linkProgram(VERT_TEX, GRAD_ADD_FRAGMENT);
        pDm = SpectrumRenderer.linkProgram(VERT_TEX, DM_FRAGMENT);
        pDmAlpha = SpectrumRenderer.linkProgram(VERT_TEX, DM_ALPHA_FRAGMENT);
        pBlitter = SpectrumRenderer.linkProgram(VERT_TEX, BLITTER_FRAGMENT);
        pConv = SpectrumRenderer.linkProgram(VERT_TEX, ConvGl.FRAGMENT);
        pLine = SpectrumRenderer.linkProgram(LINE_VERTEX, LINE_FRAGMENT);
        pLinePacked = SpectrumRenderer.linkProgram(PACKED_LINE_VERTEX, LINE_FRAGMENT);
        pLinePackedColor = SpectrumRenderer.linkProgram(PACKED_LINE_COLOR_VERTEX,
                PACKED_LINE_COLOR_FRAGMENT);
        pXor = SpectrumRenderer.linkProgram(VERT_TEX, XOR_FRAGMENT);
        pMirror = SpectrumRenderer.linkProgram(VERT_TEX, MIRROR_FRAGMENT);
        pXorParity = SpectrumRenderer.linkProgram(VERT_TEX, XOR_PARITY_FRAGMENT);
        if (pInvert == 0 || pOnetone == 0 || pFadeout == 0 || pColorFade == 0
                || pContrast == 0 || pBright == 0 || pMul == 0 || pShift == 0
                || pCmap == 0 || pBlur4 == 0 || pFastBright == 0 || pBlend == 0
                || pTrans == 0 || pGradAdd == 0 || pDm == 0 || pDmAlpha == 0 || pBlitter == 0 || pConv == 0
                || pLine == 0 || pLinePacked == 0 || pLinePackedColor == 0
                || pXor == 0 || pMirror == 0 || pXorParity == 0) {
            return false;
        }
        lInvertTex = loc(pInvert, "uTex");
        lOneTex = loc(pOnetone, "uTex");
        lOneColor = loc(pOnetone, "uColor");
        lOneInvert = loc(pOnetone, "uInvert");
        lOneBlend = loc(pOnetone, "uBlend");
        lOneAvg = loc(pOnetone, "uBlendAvg");
        lFadeTex = loc(pFadeout, "uTex");
        lFadeFade = loc(pFadeout, "uFade");
        lFadeHasColor = loc(pFadeout, "uHasColor");
        lFadeColor = loc(pFadeout, "uColor");
        lColFadeTex = loc(pColorFade, "uTex");
        lColFs1 = loc(pColorFade, "uFs1");
        lColFs2 = loc(pColorFade, "uFs2");
        lColFs3 = loc(pColorFade, "uFs3");
        lConTex = loc(pContrast, "uTex");
        lConEnabled = loc(pContrast, "uEnabled");
        lConClip = loc(pContrast, "uClip");
        lConClipOut = loc(pContrast, "uClipOut");
        lConDist = loc(pContrast, "uDist");
        lBrTex = loc(pBright, "uTex");
        lBrF = loc(pBright, "uF");
        lMulTex = loc(pMul, "uTex");
        lMulFactor = loc(pMul, "uFactor");
        lMulSpecial = loc(pMul, "uSpecial");
        lShTex = loc(pShift, "uTex");
        lShP0 = loc(pShift, "uP0");
        lShP1 = loc(pShift, "uP1");
        lShP2 = loc(pShift, "uP2");
        lCmTex = loc(pCmap, "uTex");
        lCmMap = loc(pCmap, "uMap");
        lCmKey = loc(pCmap, "uKey");
        lCmBlend = loc(pCmap, "uBlend");
        lCmAlpha = loc(pCmap, "uAlpha");
        lBlurTex = loc(pBlur4, "uTex");
        lBlurSize = loc(pBlur4, "uSize");
        lFbTex = loc(pFastBright, "uTex");
        lFbDir = loc(pFastBright, "uDir");
        lBdA = loc(pBlend, "uA");
        lBdB = loc(pBlend, "uB");
        lBdC = loc(pBlend, "uC");
        lBdMode = loc(pBlend, "uMode");
        lBdAlpha = loc(pBlend, "uAlpha");
        lBdInvert = loc(pBlend, "uInvert");
        lTrSrc = loc(pTrans, "uSrc");
        lTrMapX = loc(pTrans, "uMapX");
        lTrMapY = loc(pTrans, "uMapY");
        lTrSubpixel = loc(pTrans, "uSubpixel");
        lTrBlend = loc(pTrans, "uBlend");
        lTrSize = loc(pTrans, "uSize");
        lGaRoot = loc(pGradAdd, "uRoot");
        lGaGrad = loc(pGradAdd, "uGrad");
        lDmSrc = loc(pDm, "uSrc");
        lDmDst = loc(pDm, "uDst");
        lDmGx = loc(pDm, "uGridX");
        lDmGy = loc(pDm, "uGridY");
        lDmA = loc(pDm, "uGridA");
        lDmUx = loc(pDm, "uGx");
        lDmUy = loc(pDm, "uGy");
        lDmWrap = loc(pDm, "uWrap");
        lDmSubpixel = loc(pDm, "uSubpixel");
        lDmBlend = loc(pDm, "uBlend");
        lDmSize = loc(pDm, "uSize");
        lDmGridSize = loc(pDm, "uGridSize");
        lDmUseDstColor = loc(pDm, "uUseDstColor");
        lDmDstColor = loc(pDm, "uDstColor");
        lDaGridA = loc(pDmAlpha, "uGridA");
        lDaSize = loc(pDmAlpha, "uSize");
        lDaGridSize = loc(pDmAlpha, "uGridSize");
        lDaGx = loc(pDmAlpha, "uGx");
        lDaGy = loc(pDmAlpha, "uGy");
        lDaInvert = loc(pDmAlpha, "uInvert");
        lBlSrc = loc(pBlitter, "uSrc");
        lBlScale = loc(pBlitter, "uScale");
        lBlBlend = loc(pBlitter, "uBlend");
        lBlSize = loc(pBlitter, "uSize");
        lCvSource = ConvGl.sourceLocation(pConv);
        lCvSize = ConvGl.sizeLocation(pConv);
        lCvKernel = ConvGl.kernelLocation(pConv);
        lCvScale = ConvGl.scaleLocation(pConv);
        lCvBias = ConvGl.biasLocation(pConv);
        lLnResolution = loc(pLine, "uResolution");
        lLnAlpha = loc(pLine, "uAlpha");
        lLnSolid = loc(pLine, "uSolid");
        lLnSolidColor = loc(pLine, "uSolidColor");
        lLpResolution = loc(pLinePacked, "uResolution");
        lLpAlpha = loc(pLinePacked, "uAlpha");
        lLpSolid = loc(pLinePacked, "uSolid");
        lLpSolidColor = loc(pLinePacked, "uSolidColor");
        lLpcAlpha = loc(pLinePackedColor, "uAlpha");
        lastPackedColorAlpha = Float.NaN;
        lXoDst = loc(pXor, "uDst");
        lXoMask = loc(pXor, "uMask");
        lMrTex = loc(pMirror, "uTex");
        lMrSize = loc(pMirror, "uSize");
        lMrBits = loc(pMirror, "uBits");
        lXpDst = loc(pXorParity, "uDst");
        lXpMask = loc(pXorParity, "uMask");
        lXpColor = loc(pXorParity, "uColor");

        setSampler(pInvert, lInvertTex, 0);
        setSampler(pOnetone, lOneTex, 0);
        setSampler(pFadeout, lFadeTex, 0);
        setSampler(pColorFade, lColFadeTex, 0);
        setSampler(pContrast, lConTex, 0);
        setSampler(pBright, lBrTex, 0);
        setSampler(pMul, lMulTex, 0);
        setSampler(pShift, lShTex, 0);
        setSampler(pCmap, lCmTex, 0);
        setSampler(pCmap, lCmMap, 1);
        setSampler(pBlur4, lBlurTex, 0);
        setSampler(pFastBright, lFbTex, 0);
        setSampler(pBlend, lBdA, 0);
        setSampler(pBlend, lBdB, 1);
        setSampler(pBlend, lBdC, 2);
        setSampler(pTrans, lTrSrc, 0);
        setSampler(pTrans, lTrMapX, 1);
        setSampler(pTrans, lTrMapY, 2);
        setSampler(pGradAdd, lGaRoot, 0);
        setSampler(pGradAdd, lGaGrad, 1);
        setSampler(pDm, lDmSrc, 0);
        setSampler(pDm, lDmDst, 4);
        setSampler(pDm, lDmGx, 1);
        setSampler(pDm, lDmGy, 2);
        setSampler(pDm, lDmA, 3);
        setSampler(pDmAlpha, lDaGridA, 1);
        GLES20.glUseProgram(pLine);
        GLES20.glUniform1f(lLnSolid, 0f);
        setSampler(pBlitter, lBlSrc, 0);
        setSampler(pConv, lCvSource, 0);
        setSampler(pXor, lXoDst, 0);
        setSampler(pXor, lXoMask, 1);
        setSampler(pMirror, lMrTex, 0);
        setSampler(pXorParity, lXpDst, 0);
        setSampler(pXorParity, lXpMask, 1);
        return true;
    }

    boolean ready() {
        return pInvert != 0 && pBlend != 0 && pDm != 0 && pLine != 0;
    }

    private static int loc(int prog, String name) {
        return GLES20.glGetUniformLocation(prog, name);
    }

    private static void setSampler(int prog, int loc, int unit) {
        GLES20.glUseProgram(prog);
        GLES20.glUniform1i(loc, unit);
    }

    // ---- helpers ----

    void generateTargets(int[] tex, int[] fbo) {
        int n = tex.length;
        GLES20.glGenTextures(n, tex, 0);
        GLES20.glGenFramebuffers(n, fbo, 0);
        for (int i = 0; i < n; i++) {
            SpectrumRenderer.setupFeedbackTarget(fbo[i], tex[i], W, H);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex[i]);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_NEAREST);
            GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                    GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_NEAREST);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, fbo[i]);
            GLES20.glClearColor(0f, 0f, 0f, 1f);
            GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
            GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
            GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        }
    }

    int newTexture() {
        int[] id = new int[1];
        GLES20.glGenTextures(1, id, 0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, id[0]);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        return id[0];
    }

    private ByteBuffer scratch(int bytes) {
        if (texScratch == null || texScratch.capacity() < bytes) {
            texScratch = ByteBuffer.allocateDirect(bytes).order(ByteOrder.nativeOrder());
        }
        texScratch.clear();
        return texScratch;
    }

    int createSolidTexture(int rgb) {
        int tex = newTexture();
        ByteBuffer buf = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder());
        buf.put((byte) ((rgb >> 16) & 0xFF));
        buf.put((byte) ((rgb >> 8) & 0xFF));
        buf.put((byte) (rgb & 0xFF));
        buf.put((byte) 255);
        buf.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 1, 1,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        return tex;
    }

    int createLut(int[] table) {
        int tex = newTexture();
        ByteBuffer buf = scratch(256 * 4);
        for (int i = 0; i < 256; i++) {
            int c = table[i];
            buf.put((byte) ((c >> 16) & 0xFF));
            buf.put((byte) ((c >> 8) & 0xFF));
            buf.put((byte) (c & 0xFF));
            buf.put((byte) 255);
        }
        buf.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 256, 1,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        return tex;
    }

    void uploadTransMaps(int mapX, int mapY, int[] tab, boolean subpixel) {
        int mapBytes = W * H * 4;
        int bytes = mapBytes * 2;
        ByteBuffer buf = ByteBuffer.allocateDirect(bytes).order(ByteOrder.nativeOrder());
        int baseY = mapBytes;
        for (int y = 0; y < H; y++) {
            for (int x = 0; x < W; x++) {
                int i = y * W + x;
                float sx, sy;
                if (subpixel) {
                    int e = tab[i];
                    int offs = e & ((1 << 22) - 1);
                    sx = (offs % W) + ((e >> 27) & 31) / 32f;
                    sy = (offs / W) + ((e >> 22) & 31) / 32f;
                } else {
                    int offs = tab[i];
                    sx = offs % W;
                    sy = offs / W;
                }
                int qx = clamp24(Math.round(sx / W * 16777215.0));
                int qy = clamp24(Math.round(sy / H * 16777215.0));
                // Map textures are sampled with the screen vUv (t=1 at the
                // top), so store AVS row 0 at the last row of the buffer.
                int o = ((H - 1 - y) * W + x) * 4;
                int o2 = baseY + o;
                buf.put(o, (byte) ((qx >> 16) & 0xFF));
                buf.put(o + 1, (byte) ((qx >> 8) & 0xFF));
                buf.put(o + 2, (byte) (qx & 0xFF));
                buf.put(o + 3, (byte) 255);
                buf.put(o2, (byte) ((qy >> 16) & 0xFF));
                buf.put(o2 + 1, (byte) ((qy >> 8) & 0xFF));
                buf.put(o2 + 2, (byte) (qy & 0xFF));
                buf.put(o2 + 3, (byte) 255);
            }
        }
        buf.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mapX);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, W, H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        buf.position(baseY);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, mapY);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, W, H,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    private static int clamp24(long v) {
        if (v < 0) {
            return 0;
        }
        return v > 16777215L ? 16777215 : (int) v;
    }

    private byte[] gridBytes;
    private ByteBuffer gridScratch;

    private ByteBuffer gridBuffer(int bytes) {
        if (gridScratch == null || gridScratch.capacity() < bytes) {
            gridScratch = ByteBuffer.allocateDirect(bytes).order(ByteOrder.nativeOrder());
        }
        gridScratch.clear();
        gridScratch.put(gridBytes, 0, bytes);
        return gridScratch;
    }

    void uploadDmGrid(int texX, int texY, int texA, int gx, int gy,
                       float[] xs, float[] ys, float[] as) {
        int bytes = gx * gy * 4;
        int bytes3 = bytes * 3;
        if (gridBytes == null || gridBytes.length < bytes3) {
            gridBytes = new byte[bytes3];
        }
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                int gi = j * gx + i;
                int qx = Math.round(xs[gi] * 65536f);
                int qy = Math.round(ys[gi] * 65536f);
                int a = Math.max(0, Math.min(255, Math.round(as[gi] * 255f)));
                int o = (j * gx + i) * 4;
                gridBytes[o] = (byte) ((qx >>> 24) & 0xFF);
                gridBytes[o + 1] = (byte) ((qx >>> 16) & 0xFF);
                gridBytes[o + 2] = (byte) ((qx >>> 8) & 0xFF);
                gridBytes[o + 3] = (byte) (qx & 0xFF);
                int o2 = bytes + o;
                gridBytes[o2] = (byte) ((qy >>> 24) & 0xFF);
                gridBytes[o2 + 1] = (byte) ((qy >>> 16) & 0xFF);
                gridBytes[o2 + 2] = (byte) ((qy >>> 8) & 0xFF);
                gridBytes[o2 + 3] = (byte) (qy & 0xFF);
                int o3 = bytes * 2 + o;
                gridBytes[o3] = (byte) a;
                gridBytes[o3 + 1] = 0;
                gridBytes[o3 + 2] = 0;
                gridBytes[o3 + 3] = (byte) 255;
            }
        }
        ByteBuffer buf = gridBuffer(bytes3);
        buf.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texX);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, gx, gy,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        buf.position(bytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texY);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, gx, gy,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        buf.position(bytes * 2);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texA);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, gx, gy,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    void uploadDmAlpha(int texA, int gx, int gy, float[] as) {
        int bytes = gx * gy * 4;
        if (gridBytes == null || gridBytes.length < bytes) {
            gridBytes = new byte[bytes];
        }
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                int a = Math.max(0, Math.min(255, Math.round(as[j * gx + i] * 255f)));
                int o = (j * gx + i) * 4;
                gridBytes[o] = (byte) a;
                gridBytes[o + 1] = 0;
                gridBytes[o + 2] = 0;
                gridBytes[o + 3] = (byte) 255;
            }
        }
        ByteBuffer buf = gridBuffer(bytes);
        buf.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texA);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, gx, gy,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    void clear(int fbo, int rgb) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, fbo);
        GLES20.glViewport(0, 0, W, H);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glClearColor(((rgb >> 16) & 255) / 255f,
                ((rgb >> 8) & 255) / 255f, (rgb & 255) / 255f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);
    }

    private void begin(int prog, int dstFbo) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, W, H);
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(prog);
    }

    private static void bindTex(int unit, int tex) {
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
    }

    void drawQuad(int quadVbo) {
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, quadVbo);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glVertexAttribPointer(0, 2, GLES20.GL_FLOAT, false, 16, 0);
        GLES20.glVertexAttribPointer(1, 2, GLES20.GL_FLOAT, false, 16, 8);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, 6);
        GLES20.glDisableVertexAttribArray(0);
        GLES20.glDisableVertexAttribArray(1);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    }

    // ---- whole-frame effects ----

    void invert(int quad, int dstFbo, int srcTex) {
        begin(pInvert, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        drawQuad(quad);
    }

    void onetone(int quad, int dstFbo, int srcTex, int colorRgb,
                 int blend, int blendavg, boolean invert) {
        begin(pOnetone, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform3f(lOneColor, ((colorRgb >> 16) & 255) / 255f,
                ((colorRgb >> 8) & 255) / 255f, (colorRgb & 255) / 255f);
        GLES20.glUniform1f(lOneInvert, invert ? 1f : 0f);
        GLES20.glUniform1f(lOneBlend, blend != 0 ? 1f : 0f);
        GLES20.glUniform1f(lOneAvg, blendavg != 0 ? 1f : 0f);
        drawQuad(quad);
    }

    void fadeOut(int quad, int dstFbo, int srcTex, int fadelen, int colorRgb) {
        begin(pFadeout, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1f(lFadeFade, fadelen / 256f);
        GLES20.glUniform1f(lFadeHasColor, colorRgb != 0 ? 1f : 0f);
        GLES20.glUniform3f(lFadeColor, ((colorRgb >> 16) & 255) / 255f,
                ((colorRgb >> 8) & 255) / 255f, (colorRgb & 255) / 255f);
        drawQuad(quad);
    }

    void colorFade(int quad, int dstFbo, int srcTex, int fs1, int fs2, int fs3) {
        begin(pColorFade, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1f(lColFs1, fs1);
        GLES20.glUniform1f(lColFs2, fs2);
        GLES20.glUniform1f(lColFs3, fs3);
        drawQuad(quad);
    }

    void contrast(int quad, int dstFbo, int srcTex, int enabled, int clipRgb,
                  int clipOutRgb, int dist) {
        begin(pContrast, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1f(lConEnabled, enabled);
        GLES20.glUniform3f(lConClip, ((clipRgb >> 16) & 255) / 255f,
                ((clipRgb >> 8) & 255) / 255f, (clipRgb & 255) / 255f);
        GLES20.glUniform3f(lConClipOut, ((clipOutRgb >> 16) & 255) / 255f,
                ((clipOutRgb >> 8) & 255) / 255f, (clipOutRgb & 255) / 255f);
        GLES20.glUniform1f(lConDist, dist);
        drawQuad(quad);
    }

    void brightness(int quad, int dstFbo, int srcTex, float fr, float fg, float fb) {
        begin(pBright, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform3f(lBrF, fr, fg, fb);
        drawQuad(quad);
    }

    void multiplier(int quad, int dstFbo, int srcTex, int ml) {
        begin(pMul, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        float factor;
        float special;
        if (ml == 0 || ml == 7) {
            factor = 1f;
            special = ml == 0 ? 1f : 2f;
        } else {
            float[] factors = {1f, 8f, 4f, 2f, 0.5f, 0.25f, 0.125f, 1f};
            factor = ml >= 1 && ml <= 6 ? factors[ml] : 1f;
            special = 0f;
        }
        GLES20.glUniform1f(lMulFactor, factor);
        GLES20.glUniform1f(lMulSpecial, special);
        drawQuad(quad);
    }

    void channelShift(int quad, int dstFbo, int srcTex, int[] perm) {
        begin(pShift, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1f(lShP0, perm[0]);
        GLES20.glUniform1f(lShP1, perm[1]);
        GLES20.glUniform1f(lShP2, perm[2]);
        drawQuad(quad);
    }

    void colorMap(int quad, int dstFbo, int srcTex, int lutTex, int key,
                  int blend, int alpha) {
        begin(pCmap, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        bindTex(GLES20.GL_TEXTURE1, lutTex);
        GLES20.glUniform1f(lCmKey, key);
        GLES20.glUniform1f(lCmBlend, blend);
        GLES20.glUniform1f(lCmAlpha, alpha);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
    }

    void blur4(int quad, int dstFbo, int srcTex) {
        begin(pBlur4, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform2f(lBlurSize, W, H);
        drawQuad(quad);
    }

    void fastBright(int quad, int dstFbo, int srcTex, int dir) {
        begin(pFastBright, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform1f(lFbDir, dir);
        drawQuad(quad);
    }

    void blend(int quad, int dstFbo, int texA, int texB, int texC,
               int mode, int alphaFRGB, int invert) {
        begin(pBlend, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, texA);
        bindTex(GLES20.GL_TEXTURE1, texB);
        bindTex(GLES20.GL_TEXTURE2, texC);
        GLES20.glUniform1f(lBdMode, mode);
        GLES20.glUniform1f(lBdAlpha, alphaFRGB);
        GLES20.glUniform1f(lBdInvert, invert);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
        bindTex(GLES20.GL_TEXTURE2, 0);
    }

    void trans(int quad, int dstFbo, int srcTex, int mapX, int mapY,
               boolean subpixel, boolean blend) {
        begin(pTrans, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        bindTex(GLES20.GL_TEXTURE1, mapX);
        bindTex(GLES20.GL_TEXTURE2, mapY);
        GLES20.glUniform2f(lTrSize, W, H);
        GLES20.glUniform1f(lTrSubpixel, subpixel ? 1f : 0f);
        GLES20.glUniform1f(lTrBlend, blend ? 1f : 0f);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
        bindTex(GLES20.GL_TEXTURE2, 0);
    }

    private int pGradAdd;
    private ByteBuffer gradScratch;

    void uploadRowGradient(int tex, int[] rowsRgb) {
        if (gradScratch == null || gradScratch.capacity() < H * 4) {
            gradScratch = ByteBuffer.allocateDirect(H * 4)
                    .order(ByteOrder.nativeOrder());
        }
        gradScratch.clear();
        for (int y = 0; y < H; y++) {
            int o = (H - 1 - y) * 4;
            int c = rowsRgb[y];
            gradScratch.put(o, (byte) ((c >> 16) & 0xFF));
            gradScratch.put(o + 1, (byte) ((c >> 8) & 0xFF));
            gradScratch.put(o + 2, (byte) (c & 0xFF));
            gradScratch.put(o + 3, (byte) 255);
        }
        gradScratch.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MIN_FILTER, GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D,
                GLES20.GL_TEXTURE_MAG_FILTER, GLES20.GL_NEAREST);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA,
                1, H, 0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE,
                gradScratch);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }

    /** Draws root + row gradient straight to the presentation target. */
    void gradPresent(int quad, int dstFbo, int w, int h, int rootTex, int gradTex) {
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, dstFbo);
        GLES20.glViewport(0, 0, Math.max(1, w), Math.max(1, h));
        GLES20.glDisable(GLES20.GL_BLEND);
        GLES20.glUseProgram(pGradAdd);
        bindTex(GLES20.GL_TEXTURE0, rootTex);
        bindTex(GLES20.GL_TEXTURE1, gradTex);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
    }

    void dm(int quad, int dstFbo, int srcTex, int gridX, int gridY, int gridA,
            int gx, int gy, boolean subpixel, boolean blend, boolean wrap) {
        dmEx(quad, dstFbo, srcTex, srcTex, -1, gridX, gridY, gridA,
                gx, gy, subpixel, blend, wrap);
    }

    /**
     * Generic DM: samples srcTex, interpolates gridX/Y/A textures (gx*gy),
     * wraps if requested, samples subpixel/nearest. With blend=true it blends
     * the sample over either dstTex or a constant rgb color (dstColorRgb>=0)
     * using the interpolated alpha.
     */
    void dmEx(int quad, int dstFbo, int srcTex, int dstTex, int dstColorRgb,
              int gridX, int gridY, int gridA, int gx, int gy,
              boolean subpixel, boolean blend, boolean wrap) {
        begin(pDm, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        bindTex(GLES20.GL_TEXTURE1, gridX);
        bindTex(GLES20.GL_TEXTURE2, gridY);
        bindTex(GLES20.GL_TEXTURE3, gridA);
        bindTex(GLES20.GL_TEXTURE0 + 4, dstColorRgb >= 0 ? srcTex : dstTex);
        GLES20.glUniform2f(lDmSize, W, H);
        GLES20.glUniform2f(lDmGridSize, gx, gy);
        GLES20.glUniform1f(lDmUx, gx);
        GLES20.glUniform1f(lDmUy, gy);
        GLES20.glUniform1f(lDmWrap, wrap ? 1f : 0f);
        GLES20.glUniform1f(lDmSubpixel, subpixel ? 1f : 0f);
        GLES20.glUniform1f(lDmBlend, blend ? 1f : 0f);
        GLES20.glUniform1f(lDmUseDstColor, dstColorRgb >= 0 ? 1f : 0f);
        if (dstColorRgb >= 0) {
            GLES20.glUniform3f(lDmDstColor, ((dstColorRgb >> 16) & 255) / 255f,
                    ((dstColorRgb >> 8) & 255) / 255f, (dstColorRgb & 255) / 255f);
        }
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
        bindTex(GLES20.GL_TEXTURE2, 0);
        bindTex(GLES20.GL_TEXTURE3, 0);
        bindTex(GLES20.GL_TEXTURE0 + 4, 0);
    }

    /** DM nomove alpha field: output grey = 255-round(alpha*255) (or inverted). */
    void dmAlpha(int quad, int dstFbo, int gridA, int gx, int gy, boolean invert) {
        begin(pDmAlpha, dstFbo);
        bindTex(GLES20.GL_TEXTURE1, gridA);
        GLES20.glUniform2f(lDaSize, W, H);
        GLES20.glUniform2f(lDaGridSize, gx, gy);
        GLES20.glUniform1f(lDaGx, gx);
        GLES20.glUniform1f(lDaGy, gy);
        GLES20.glUniform1f(lDaInvert, invert ? 1f : 0f);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
    }

    void blitter(int quad, int dstFbo, int srcTex, float scaleFactor, boolean blend) {
        begin(pBlitter, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform2f(lBlSize, W, H);
        GLES20.glUniform1f(lBlScale, scaleFactor);
        GLES20.glUniform1f(lBlBlend, blend ? 1f : 0f);
        drawQuad(quad);
    }

    void conv7(int quad, int dstFbo, int srcTex, float[] kernel49,
               float scale, float bias256) {
        begin(pConv, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform2f(lCvSize, W, H);
        ConvGl.setKernel(lCvKernel, kernel49);
        GLES20.glUniform1f(lCvScale, scale);
        GLES20.glUniform1f(lCvBias, bias256);
        drawQuad(quad);
    }

    // ---- line quads ----

    void drawLines(int quad, int targetFbo, LineRaster lr, int blendKind) {
        drawLinesMode(quad, targetFbo, lr, blendKind, 0);
    }

    /** Line draw with the full AVS lineBlendMode (kind low byte, alpha bits 8..15). */
    void drawLinesMode(int quad, int targetFbo, LineRaster lr, int blendKind,
                       int lineBlendMode) {
        if (lr.floats == 0) {
            return;
        }
        drawLineRangeEx(targetFbo, lr.data, 0, lr.floats, blendKind,
                lineBlendMode, false, 0f, 0f, 0f, lr.strip);
    }

    void drawLineRange(int targetFbo, float[] data, int startFloat, int endFloat,
                       int blendKind) {
        drawLineRangeEx(targetFbo, data, startFloat, endFloat, blendKind,
                0, false, 0f, 0f, 0f, false);
    }

    /** Draws all quads of lr with a constant colour (e.g. coverage masks). */
    void drawLinesSolid(int targetFbo, LineRaster lr, int rgb, int blendKind) {
        if (lr.floats == 0) {
            return;
        }
        drawLineRangeEx(targetFbo, lr.data, 0, lr.floats, blendKind, 0, true,
                ((rgb >> 16) & 255) / 255f, ((rgb >> 8) & 255) / 255f,
                (rgb & 255) / 255f, lr.strip);
    }

    private int pLinePacked;

    private void drawLineRangeEx(int targetFbo, float[] data, int startFloat,
                                 int endFloat, int blendKind, int lineBlendMode,
                                 boolean solid, float sr, float sg, float sb,
                                 boolean strip) {
        if (endFloat <= startFloat) {
            return;
        }
        if (lineVbo == 0) {
            int[] ids = new int[1];
            GLES20.glGenBuffers(1, ids, 0);
            lineVbo = ids[0];
        }
        int count = endFloat - startFloat;
        if (lineUpload == null || lineUpload.capacity() < count) {
            lineUpload = ByteBuffer.allocateDirect(count * 4)
                    .order(ByteOrder.nativeOrder()).asFloatBuffer();
        }
        lineUpload.clear();
        lineUpload.put(data, startFloat, count);
        lineUpload.flip();
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, targetFbo);
        GLES20.glViewport(0, 0, W, H);
        boolean packedColor = strip && !solid;
        int lineProg = packedColor ? pLinePackedColor : (strip ? pLinePacked : pLine);
        GLES20.glUseProgram(lineProg);
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, lineVbo);
        GLES20.glBufferData(GLES20.GL_ARRAY_BUFFER, count * 4, lineUpload,
                GLES20.GL_STREAM_DRAW);
        GLES20.glEnableVertexAttribArray(0);
        if (packedColor) {
            GLES20.glVertexAttribPointer(0, 3, GLES20.GL_FLOAT, false, 12, 0);
        } else if (strip) {
            GLES20.glEnableVertexAttribArray(2);
            GLES20.glVertexAttribPointer(0, 2, GLES20.GL_FLOAT, false, 12, 0);
            GLES20.glVertexAttribPointer(2, 1, GLES20.GL_FLOAT, false, 12, 8);
        } else {
            GLES20.glEnableVertexAttribArray(2);
            GLES20.glVertexAttribPointer(0, 2, GLES20.GL_FLOAT, false, 20, 0);
            GLES20.glVertexAttribPointer(2, 3, GLES20.GL_FLOAT, false, 20, 8);
        }
        int uAlpha;
        if (packedColor) {
            uAlpha = lLpcAlpha;
        } else {
            uAlpha = strip ? lLpAlpha : lLnAlpha;
            int uRes = strip ? lLpResolution : lLnResolution;
            int uSolid = strip ? lLpSolid : lLnSolid;
            int uSolidColor = strip ? lLpSolidColor : lLnSolidColor;
            GLES20.glUniform2f(uRes, W, H);
            GLES20.glUniform1f(uSolid, solid ? 1f : 0f);
            GLES20.glUniform3f(uSolidColor, sr, sg, sb);
        }
        float alpha = 1f;
        if (blendKind == 1) {
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        } else if (blendKind == 2) {
            // GL_MAX (EXT_blend_minmax): per-channel max.
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(0x8008);
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        } else if (blendKind == 3) {
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
            alpha = 0.5f;
        } else if (blendKind == 4) {
            // dst - src (REVERSE_SUBTRACT)
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(0x800B);
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        } else if (blendKind == 5) {
            // src - dst (SUBTRACT)
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(0x800A);
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        } else if (blendKind == 6) {
            // dst = dst * src (SRC_COLOR factor on dst)
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_ZERO, 0x0300);
        } else if (blendKind == 7) {
            int a = 255 - ((lineBlendMode >> 8) & 0xFF);
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(GLES20.GL_FUNC_ADD);
            GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA);
            alpha = a / 255f;
        } else if (blendKind == 9) {
            GLES20.glEnable(GLES20.GL_BLEND);
            GLES20.glBlendEquation(0x8007); // GL_MIN
            GLES20.glBlendFunc(GLES20.GL_ONE, GLES20.GL_ONE);
        } else {
            GLES20.glDisable(GLES20.GL_BLEND);
        }
        if (packedColor) {
            if (alpha != lastPackedColorAlpha) {
                GLES20.glUniform1f(uAlpha, alpha);
                lastPackedColorAlpha = alpha;
            }
        } else {
            GLES20.glUniform1f(uAlpha, alpha);
        }
        GLES20.glDrawArrays(strip ? 0x0005 : GLES20.GL_TRIANGLES,
                0, count / (strip ? 3 : 5));
        GLES20.glDisableVertexAttribArray(0);
        if (!packedColor) {
            GLES20.glDisableVertexAttribArray(2);
        }
        GLES20.glBindBuffer(GLES20.GL_ARRAY_BUFFER, 0);
        GLES20.glDisable(GLES20.GL_BLEND);
    }

    void xorApply(int quad, int dstFbo, int dstTex, int maskTex) {
        begin(pXor, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, dstTex);
        bindTex(GLES20.GL_TEXTURE1, maskTex);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
    }

    void mirror(int quad, int dstFbo, int srcTex, int mode) {
        begin(pMirror, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, srcTex);
        GLES20.glUniform2f(lMrSize, W, H);
        GLES20.glUniform4f(lMrBits,
                (mode & 4) != 0 ? 1f : 0f, (mode & 8) != 0 ? 1f : 0f,
                (mode & 1) != 0 ? 1f : 0f, (mode & 2) != 0 ? 1f : 0f);
        drawQuad(quad);
    }

    void xorParity(int quad, int dstFbo, int dstTex, int maskTex, int rgb) {
        begin(pXorParity, dstFbo);
        bindTex(GLES20.GL_TEXTURE0, dstTex);
        bindTex(GLES20.GL_TEXTURE1, maskTex);
        GLES20.glUniform3f(lXpColor, ((rgb >> 16) & 255) / 255f,
                ((rgb >> 8) & 255) / 255f, (rgb & 255) / 255f);
        drawQuad(quad);
        bindTex(GLES20.GL_TEXTURE1, 0);
    }
}
