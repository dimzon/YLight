package com.ylight.app.dsp;

/**
 * Uniform partitioned overlap-save convolution (frequency-domain delay line).
 *
 * <p>Each block of {@code blockSize} input samples is FFT'd together with the
 * previous block, multiplied by the pre-transformed impulse-response
 * partitions and inverse-FFT'd; the second half is the valid output. The
 * algorithm is O(P log B) per sample instead of O(taps), which makes long
 * impulse responses (room/headphone correction) affordable in pure Java.
 *
 * <p>Latency is one block. {@link #process} accepts arbitrary frame counts.
 */
public final class PartitionedConvolver {

    private final int blockSize;
    private final int fftSize;
    private final Fft fft;
    private final int partitions;

    private final double[][] hRe;
    private final double[][] hIm;
    private final double[][] fdlRe;
    private final double[][] fdlIm;
    private int fdlPos;

    private final double[] time;
    private final double[] prev;
    private final double[] tRe;
    private final double[] tIm;
    private final double[] yRe;
    private final double[] yIm;

    private final float[] inQueue;
    private int inCount;
    private final float[] outQueue;
    private int outCount;
    private int outPos;

    public PartitionedConvolver(int blockSize, float[] impulseResponse) {
        if (blockSize < 2 || Integer.bitCount(blockSize) != 1) {
            throw new IllegalArgumentException("blockSize must be a power of two");
        }
        if (impulseResponse == null || impulseResponse.length == 0) {
            throw new IllegalArgumentException("empty impulse response");
        }
        this.blockSize = blockSize;
        this.fftSize = blockSize * 2;
        this.fft = new Fft(fftSize);
        this.partitions = (impulseResponse.length + blockSize - 1) / blockSize;

        hRe = new double[partitions][fftSize];
        hIm = new double[partitions][fftSize];
        fdlRe = new double[partitions][fftSize];
        fdlIm = new double[partitions][fftSize];

        time = new double[fftSize];
        prev = new double[blockSize];
        tRe = new double[fftSize];
        tIm = new double[fftSize];
        yRe = new double[fftSize];
        yIm = new double[fftSize];

        inQueue = new float[blockSize];
        outQueue = new float[blockSize];

        for (int p = 0; p < partitions; p++) {
            java.util.Arrays.fill(time, 0);
            int start = p * blockSize;
            int len = Math.min(blockSize, impulseResponse.length - start);
            for (int i = 0; i < len; i++) {
                time[i] = impulseResponse[start + i];
            }
            fft.forward(time, tIm);
            System.arraycopy(time, 0, hRe[p], 0, fftSize);
            System.arraycopy(tIm, 0, hIm[p], 0, fftSize);
        }
        reset();
    }

    public int blockSize() {
        return blockSize;
    }

    public int latencyFrames() {
        return blockSize;
    }

    public void reset() {
        fdlPos = 0;
        inCount = 0;
        outCount = 0;
        outPos = 0;
        java.util.Arrays.fill(prev, 0);
        for (int p = 0; p < partitions; p++) {
            java.util.Arrays.fill(fdlRe[p], 0);
            java.util.Arrays.fill(fdlIm[p], 0);
        }
    }

    /** Processes one mono block in place. */
    public void process(float[] buf, int offset, int frames) {
        for (int n = 0; n < frames; n++) {
            float out;
            if (outCount > 0) {
                out = outQueue[outPos++];
                if (outPos >= outCount) {
                    outPos = 0;
                    outCount = 0;
                }
            } else {
                out = 0f;
            }
            inQueue[inCount++] = buf[offset + n];
            if (inCount == blockSize) {
                convolveBlock();
                inCount = 0;
                outCount = blockSize;
                outPos = 0;
            }
            buf[offset + n] = out;
        }
    }

    private void convolveBlock() {
        for (int i = 0; i < blockSize; i++) {
            time[i] = prev[i];
            time[blockSize + i] = inQueue[i];
        }
        for (int i = 0; i < fftSize; i++) {
            tRe[i] = time[i];
            tIm[i] = 0;
        }
        fft.forward(tRe, tIm);
        System.arraycopy(tRe, 0, fdlRe[fdlPos], 0, fftSize);
        System.arraycopy(tIm, 0, fdlIm[fdlPos], 0, fftSize);
        fdlPos++;
        if (fdlPos >= partitions) {
            fdlPos = 0;
        }

        java.util.Arrays.fill(yRe, 0);
        java.util.Arrays.fill(yIm, 0);
        for (int p = 0; p < partitions; p++) {
            int index = fdlPos - 1 - p;
            if (index < 0) {
                index += partitions;
            }
            double[] xr = fdlRe[index];
            double[] xi = fdlIm[index];
            double[] hr = hRe[p];
            double[] hi = hIm[p];
            for (int k = 0; k < fftSize; k++) {
                yRe[k] += xr[k] * hr[k] - xi[k] * hi[k];
                yIm[k] += xr[k] * hi[k] + xi[k] * hr[k];
            }
        }
        fft.inverse(yRe, yIm);
        for (int i = 0; i < blockSize; i++) {
            outQueue[i] = (float) yRe[blockSize + i];
            prev[i] = inQueue[i];
        }
    }
}
