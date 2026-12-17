package com.ylight.app.player;

import android.opengl.GLES20;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * GL texture target for presets whose frame is computed on the CPU
 * (AvsCpu): owns one FBO + texture and uploads a 0xFFRRGGBB frame with
 * rows flipped so that texture v=1 is the top AVS row.
 */
final class CpuFrameTarget {
    int texture;
    private int framebuffer;
    private ByteBuffer bytes;
    private byte[] staging;
    private boolean ready;

    boolean ensure() {
        if (ready) {
            return true;
        }
        int[] tex = new int[1];
        int[] fbo = new int[1];
        GLES20.glGenTextures(1, tex, 0);
        GLES20.glGenFramebuffers(1, fbo, 0);
        texture = tex[0];
        framebuffer = fbo[0];
        SpectrumRenderer.setupFeedbackTarget(framebuffer, texture,
                AvsCpu.W, AvsCpu.H);
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, framebuffer);
        boolean complete = GLES20.glCheckFramebufferStatus(
                GLES20.GL_FRAMEBUFFER) == GLES20.GL_FRAMEBUFFER_COMPLETE;
        GLES20.glBindFramebuffer(GLES20.GL_FRAMEBUFFER, 0);
        bytes = ByteBuffer.allocateDirect(AvsCpu.N * 4)
                .order(ByteOrder.nativeOrder());
        staging = new byte[AvsCpu.N * 4];
        ready = complete;
        return complete;
    }

    boolean ready() {
        return ready;
    }

    void upload(int[] fb) {
        int p = 0;
        for (int y = AvsCpu.H - 1; y >= 0; y--) {
            int row = y * AvsCpu.W;
            for (int x = 0; x < AvsCpu.W; x++) {
                int c = fb[row + x];
                staging[p++] = (byte) ((c >> 16) & 0xFF);
                staging[p++] = (byte) ((c >> 8) & 0xFF);
                staging[p++] = (byte) (c & 0xFF);
                staging[p++] = (byte) 0xFF;
            }
        }
        bytes.clear();
        bytes.put(staging, 0, staging.length);
        bytes.position(0);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, texture);
        GLES20.glTexSubImage2D(GLES20.GL_TEXTURE_2D, 0, 0, 0,
                AvsCpu.W, AvsCpu.H, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, bytes);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
    }
}
