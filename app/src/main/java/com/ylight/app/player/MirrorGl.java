package com.ylight.app.player;

import android.opengl.GLES20;

/**
 * GL port of the AVS Mirror effect (r_mirror): a bitmask of half-image
 * mirrors, applied in the same order as the reference (each pass copies
 * one half onto the other, always reading the original image).
 * Bits: 1 horizontal-1, 2 horizontal-2, 4 vertical-1, 8 vertical-2.
 */
final class MirrorGl {
    static final String FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec4 uBits;\n" // h1, h2, v1, v2
            + "void main(){\n"
            + " vec2 uv=vUv;\n"
            + " if (uBits.z>0.5 && uv.x>=0.5) uv.x=1.0-uv.x;\n"
            + " if (uBits.w>0.5 && uv.x<0.5) uv.x=1.0-uv.x;\n"
            + " if (uBits.x>0.5 && uv.y<0.5) uv.y=1.0-uv.y;\n"
            + " if (uBits.y>0.5 && uv.y>=0.5) uv.y=1.0-uv.y;\n"
            + " gl_FragColor=texture2D(uTex,uv);\n"
            + "}\n";

    private MirrorGl() {
    }

    static boolean enabled(int[] ints) {
        return ints != null && ints.length > 1 && ints[0] != 0;
    }

    /** Mode bitmask as in the preset (ints[1]); beat randomisation stays on the caller. */
    static int mode(int[] ints) {
        return ints != null && ints.length > 1 ? ints[1] : 0;
    }

    static void setBits(int location, int mode) {
        GLES20.glUniform4f(location,
                (mode & 1) != 0 ? 1f : 0f,
                (mode & 2) != 0 ? 1f : 0f,
                (mode & 4) != 0 ? 1f : 0f,
                (mode & 8) != 0 ? 1f : 0f);
    }
}
