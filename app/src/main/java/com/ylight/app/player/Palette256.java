package com.ylight.app.player;

import android.opengl.GLES20;
import android.util.Log;

import java.nio.ByteBuffer;
import java.util.Random;
import java.util.function.IntFunction;

/**
 * A 256-color RGBA lookup texture. The supplied generator defines the
 * colors for each seed; the shader only sees the completed table.
 */
public final class Palette256 {

    private static final String TAG = "Palette256";

    private final IntFunction<byte[]> colors;
    private int tex;
    private int seed;
    private boolean stale = true;

    Palette256(IntFunction<byte[]> colors) {
        this.colors = colors;
    }

    public int seed() {
        return seed;
    }

    public void incrementSeed() {
        seed++;
        stale = true;
    }

    void onSurfaceCreated() {
        tex = 0;
    }

    /** Uploads (regenerating when stale) and binds to the given unit. */
    public void bind(int textureUnit) {
        GLES20.glActiveTexture(textureUnit);
        ensure();
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    }

    public void unbind(int textureUnit) {
        GLES20.glActiveTexture(textureUnit);
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, 0);
        GLES20.glActiveTexture(GLES20.GL_TEXTURE0);
    }

    private void ensure() {
        if (!stale && tex != 0) {
            return;
        }
        generate();
        stale = false;
    }

    private void generate() {
        byte[] px = colors.apply(seed);
        ByteBuffer buf = ByteBuffer.allocateDirect(px.length);
        buf.put(px);
        buf.position(0);
        if (tex == 0) {
            int[] t = new int[1];
            GLES20.glGenTextures(1, t, 0);
            tex = t[0];
        }
        GLES20.glBindTexture(GLES20.GL_TEXTURE_2D, tex);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_S,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_WRAP_T,
                GLES20.GL_CLAMP_TO_EDGE);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MIN_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexParameteri(GLES20.GL_TEXTURE_2D, GLES20.GL_TEXTURE_MAG_FILTER,
                GLES20.GL_NEAREST);
        GLES20.glTexImage2D(GLES20.GL_TEXTURE_2D, 0, GLES20.GL_RGBA, 256, 1,
                0, GLES20.GL_RGBA, GLES20.GL_UNSIGNED_BYTE, buf);
        Log.i(TAG, "palette generated seed=" + seed);
    }

    static byte[] sinusoidalColors(int seed) {
        // Seeded sinusoidal palette (classic DOS/Watcom trick):
        // per-channel sine waves with random integer cycle counts
        // (1..3 per 256 entries, so the palette wraps seamlessly)
        // and random phases/amplitudes. Neighbouring entries stay
        // correlated and smooth, unlike per-entry white noise.
        Random rnd = new Random(seed);
        double[] freq = new double[3];
        double[] phase = new double[3];
        double[] amp = new double[3];
        for (int ch = 0; ch < 3; ch++) {
            freq[ch] = 1 + rnd.nextInt(3);
            phase[ch] = rnd.nextDouble() * 2.0 * Math.PI;
            amp[ch] = 0.35 + rnd.nextDouble() * 0.3;
        }
        byte[] px = new byte[256 * 4];
        for (int i = 0; i < 256; i++) {
            for (int ch = 0; ch < 3; ch++) {
                double v = 0.5 + amp[ch] * Math.sin(
                        2.0 * Math.PI * (freq[ch] * i / 256.0 + phase[ch] / (2.0 * Math.PI)));
                int b = (int) Math.round(Math.max(0.0, Math.min(1.0, v)) * 255.0);
                px[i * 4 + ch] = (byte) b;
            }
            px[i * 4 + 3] = (byte) 0xFF;
        }
        return px;
    }

    static byte[] anchorColors(int seed) {
        Random random = new Random(seed);
        int[] anchors = new int[3];
        for (int i = 0; i < anchors.length; i++) {
            anchors[i] = SpectrumRenderer.hsvToRgb(random.nextFloat() * 360f,
                    0.65f + random.nextFloat() * 0.35f,
                    0.55f + random.nextFloat() * 0.45f);
        }
        byte[] rgba = new byte[256 * 4];
        // A -> B -> C -> A keeps the transition continuous at the wrap.
        for (int i = 0; i < 256; i++) {
            float position = i * (3f / 256f);
            int segment = (int) position;
            float fraction = position - segment;
            int from = anchors[segment];
            int to = anchors[(segment + 1) % anchors.length];
            int offset = i * 4;
            for (int channel = 0; channel < 3; channel++) {
                int shift = 16 - channel * 8;
                int a = (from >> shift) & 255;
                int b = (to >> shift) & 255;
                rgba[offset + channel] = (byte) Math.round(a + (b - a) * fraction);
            }
            rgba[offset + 3] = (byte) 255;
        }
        return rgba;
    }
}
