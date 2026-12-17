package com.ylight.app.player;

import android.opengl.GLES20;

/**
 * GL port of the AVS 7x7 Convolution (r_convolution.cpp) for the mode the
 * bundled presets use: single pass, wrap=0 (clamp to edge), no absolute,
 * integer kernel and integer scale. Optional bias is passed already scaled
 * as bias*256 (AVS accumulates {@code bias << 8} in 0..255 channel units);
 * callers that do not set it get 0 (the usual bias=0 case).
 *
 * <p>Accumulates integer channel sums in 0..255 space exactly like the
 * reference; negative sums clamp to zero (reference truncating division
 * followed by its v&lt;0 clamp). Use with NEAREST-filtered textures and
 * pass {@code uSize} = framebuffer size in pixels.</p>
 */
final class ConvGl {
    static final int TAPS = 49;

    static final String FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform float uK[49];\n"
            + "uniform float uScale;\n"
            + "uniform float uBias;\n"
            + "void main(){\n"
            + " float px=floor(vUv.x*uSize.x);\n"
            + " float py=floor((1.0-vUv.y)*uSize.y);\n"
            + " vec3 acc=vec3(uBias);\n"
            + " for (int ky=0; ky<7; ky++) {\n"
            + "  for (int kx=0; kx<7; kx++) {\n"
            + "   float w=uK[ky*7+kx];\n"
            + "   if (w!=0.0) {\n"
            + "    float ix=clamp(px+float(kx-3),0.0,uSize.x-1.0);\n"
            + "    float iy=clamp(py+float(ky-3),0.0,uSize.y-1.0);\n"
            + "    vec2 uv=vec2((ix+0.5)/uSize.x,1.0-(iy+0.5)/uSize.y);\n"
            + "    acc+=floor(texture2D(uTex,uv).rgb*255.0+0.5)*w;\n"
            + "   }\n"
            + "  }\n"
            + " }\n"
            + " vec3 o=clamp(max(vec3(0.0),floor(acc/uScale)),vec3(0.0),vec3(255.0));\n"
            + " gl_FragColor=vec4(o/255.0,1.0);\n"
            + "}\n";

    private ConvGl() {
    }

    static int sourceLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uTex");
    }

    static int sizeLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uSize");
    }

    static int kernelLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uK[0]");
    }

    static int scaleLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uScale");
    }

    static int biasLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uBias");
    }

    static void setKernel(int location, float[] kernel) {
        GLES20.glUniform1fv(location, TAPS, kernel, 0);
    }
}
