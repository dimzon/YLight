package com.ylight.app.player;

import android.opengl.GLES20;

/**
 * GL ports of the AVS OneTone and Fadeout effects, matching
 * AvsEngine.fxOnetone / fxFadeOut (r_onetone.cpp, r_fadeout.cpp).
 */
final class ToneFadeGl {
    static final String ONETONE_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec3 uColor;\n"
            + "uniform float uInvert,uBlend,uBlendAvg;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " float depth=max(c.r,max(c.g,c.b));\n"
            + " if (uInvert>0.5) depth=255.0-depth;\n"
            + " vec3 col=floor(uColor*255.0+0.5);\n"
            + " vec3 o=floor(col*depth/255.0);\n"
            + " vec3 res;\n"
            + " if (uBlend>0.5) res=min(vec3(255.0),c+o);\n"
            + " else if (uBlendAvg>0.5) res=floor((c+o)*0.5);\n"
            + " else res=o;\n"
            + " gl_FragColor=vec4(res/255.0,1.0);\n"
            + "}\n";

    static final String FADEOUT_FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform float uFade,uHasColor;\n"
            + "uniform vec3 uColor;\n"
            + "void main(){\n"
            + " vec3 c=floor(texture2D(uTex,vUv).rgb*255.0+0.5);\n"
            + " vec3 o;\n"
            + " if (uHasColor>0.5) o=floor(c+(uColor*255.0-c)*uFade+0.5);\n"
            + " else o=max(c-uFade*256.0,vec3(0.0));\n"
            + " gl_FragColor=vec4(clamp(o,0.0,255.0)/255.0,1.0);\n"
            + "}\n";

    private ToneFadeGl() {
    }

    /** OneTone: ints [enabled, color, blend, blendavg, invert]. */
    static void setOnetone(int colorLoc, int invertLoc, int blendLoc, int blendAvgLoc,
                           int[] ints) {
        int color = ints != null && ints.length > 1 ? ints[1] : 0;
        GLES20.glUniform3f(colorLoc, ((color >> 16) & 0xFF) / 255f,
                ((color >> 8) & 0xFF) / 255f, (color & 0xFF) / 255f);
        GLES20.glUniform1f(invertLoc, ints != null && ints.length > 4 && ints[4] != 0 ? 1f : 0f);
        GLES20.glUniform1f(blendLoc, ints != null && ints.length > 2 && ints[2] != 0 ? 1f : 0f);
        GLES20.glUniform1f(blendAvgLoc, ints != null && ints.length > 3 && ints[3] != 0 ? 1f : 0f);
    }

    /** Fadeout: ints [fadelen, color]; fadelen 0 disables the effect. */
    static void setFadeout(int fadeLoc, int colorLoc, int hasColorLoc, int[] ints) {
        int fadelen = ints != null && ints.length > 0 ? ints[0] : 0;
        int color = ints != null && ints.length > 1 ? ints[1] : 0;
        GLES20.glUniform1f(fadeLoc, fadelen / 256f);
        GLES20.glUniform1f(hasColorLoc, color != 0 ? 1f : 0f);
        GLES20.glUniform3f(colorLoc, ((color >> 16) & 0xFF) / 255f,
                ((color >> 8) & 0xFF) / 255f, (color & 0xFF) / 255f);
    }
}
