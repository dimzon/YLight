package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/**
 * GL port of the AVS Dynamic Movement grid warp (r_dmove), shared by preset
 * ports. The EEL point code stays on the CPU: the caller evaluates sx/sy for
 * every grid node and uploads them, the shader interpolates the grid
 * bilinearly exactly like the reference and samples the source.
 */
final class DmGl {
    static final int MAX_GRID = 8;

    static final String FRAGMENT = "precision highp float;\n"
            + "varying vec2 vUv;\n"
            + "uniform sampler2D uTex;\n"
            + "uniform vec2 uSize;\n"
            + "uniform vec2 uGrid[64];\n"
            + "uniform float uGx,uGy,uWrap,uSubpixel;\n"
            + "void main(){\n"
            + " float xp=vUv.x*uSize.x-0.5;\n"
            + " float yp=(1.0-vUv.y)*uSize.y-0.5;\n"
            + " float gx=clamp(xp/(uSize.x-1.0),0.0,1.0)*(uGx-1.0);\n"
            + " float gy=clamp(yp/(uSize.y-1.0),0.0,1.0)*(uGy-1.0);\n"
            + " vec2 s=vec2(0.0);\n"
            + " for (int j=0;j<8;j++){\n"
            + "  float wy=max(0.0,1.0-abs(float(j)-gy));\n"
            + "  for (int i=0;i<8;i++){\n"
            + "   float wx=max(0.0,1.0-abs(float(i)-gx));\n"
            + "   s+=uGrid[j*8+i]*(wx*wy);\n"
            + "  }\n"
            + " }\n"
            + " if (uWrap>0.5) s=mod(s,uSize);\n"
            + " if (uSubpixel>0.5) {\n"
            + "  gl_FragColor=texture2D(uTex,vec2((s.x+0.5)/uSize.x,1.0-(s.y+0.5)/uSize.y));\n"
            + " } else {\n"
            + "  vec2 c=clamp(floor(s+0.5),vec2(0.0),uSize-1.0);\n"
            + "  gl_FragColor=texture2D(uTex,vec2((c.x+0.5)/uSize.x,1.0-(c.y+0.5)/uSize.y));\n"
            + " }\n"
            + "}\n";

    private DmGl() {
    }

    static int gridLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uGrid[0]");
    }

    static int gxLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uGx");
    }

    static int gyLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uGy");
    }

    static int wrapLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uWrap");
    }

    static int subpixelLocation(int program) {
        return GLES20.glGetUniformLocation(program, "uSubpixel");
    }

    private static final FloatBuffer FLAT = ByteBuffer
            .allocateDirect(MAX_GRID * MAX_GRID * 2 * 4)
            .order(ByteOrder.nativeOrder()).asFloatBuffer();

    /** Uploads gx*gy nodes (row-major) padded to the 8x8 uniform array. */
    static void setGrid(int location, int gx, int gy, float[] xs, float[] ys) {
        FLAT.clear();
        for (int j = 0; j < gy; j++) {
            for (int i = 0; i < gx; i++) {
                FLAT.put(xs[j * gx + i]);
                FLAT.put(ys[j * gx + i]);
            }
        }
        for (int k = gx * gy; k < MAX_GRID * MAX_GRID; k++) {
            FLAT.put(0f);
            FLAT.put(0f);
        }
        FLAT.flip();
        GLES20.glUniform2fv(location, MAX_GRID * MAX_GRID, FLAT);
    }
}
