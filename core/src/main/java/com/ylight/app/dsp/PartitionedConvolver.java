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
 * <p>The frequency-domain kernel is immutable and can be shared by all
 * channels (and by convolvers that use the same impulse response); each
 * convolver only owns its delay-line state. Latency is one block.
 * {@link #process} accepts arbitrary frame counts.
 */
public final class PartitionedConvolver {

    /**
     * Immutable frequency-domain kernel: FFT of the impulse-response
     * partitions. Safe to share between any number of convolvers.
     */
    public static final class Kernel {
        private final int blockSize;
        private final int fftSize;
        private final int partitions;
        private final Fft fft;
        private final double[][] hRe;
        private final double[][] hIm;

        private Kernel(int blockSize, float[] impulseResponse) {
            this.blockSize = blockSize;
            this.fftSize = blockSize * 2;
            this.fft = new Fft(fftSize);
            this.partitions = (impulseResponse.length + blockSize - 1) / blockSize;
            this.hRe = new double[partitions][fftSize];
            this.hIm = new double[partitions][fftSize];

            double[] time = new double[fftSize];
            double[] imag = new double[fftSize];
            for (int p = 0; p < partitions; p++) {
                java.util.Arrays.fill(time, 0);
                int start = p * blockSize;
                int len = Math.min(blockSize, impulseResponse.length - start);
                for (int i = 0; i < len; i++) {
                    time[i] = impulseResponse[start + i];
                }
                fft.forward(time, imag);
                System.arraycopy(time, 0, hRe[p], 0, fftSize);
                System.arraycopy(imag, 0, hIm[p], 0, fftSize);
            }
        }

        public int blockSize() {
            return blockSize;
        }

        public int latencyFrames() {
            return blockSize;
        }
    }

    /** Builds a shareable kernel for an impulse response. */
    public static Kernel kernel(int blockSize, float[] impulseResponse) {
        if (blockSize < 2 || Integer.bitCount(blockSize) != 1) {
            throw new IllegalArgumentException("blockSize must be a power of two");
        }
        if (impulseResponse == null || impulseResponse.length == 0) {
            throw new IllegalArgumentException("empty impulse response");
        }
        return new Kernel(blockSize, impulseResponse);
    }

    private final Kernel kernel;
    private final int blockSize;
    private final int fftSize;
    private final Fft fft;
    private final int partitions;

    private final double[][] fdlRe;
    private final double[][] fdlIm;
    private int fdlPos;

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

    /** Convenience constructor: builds a private kernel. */
    public PartitionedConvolver(int blockSize, float[] impulseResponse) {
        this(kernel(blockSize, impulseResponse));
    }

    public PartitionedConvolver(Kernel sharedKernel) {
        this.kernel = sharedKernel;
        this.blockSize = sharedKernel.blockSize;
        this.fftSize = sharedKernel.fftSize;
        this.fft = sharedKernel.fft;
        this.partitions = sharedKernel.partitions;

        fdlRe = new double[partitions][fftSize];
        fdlIm = new double[partitions][fftSize];

        prev = new double[blockSize];
        tRe = new double[fftSize];
        tIm = new double[fftSize];
        yRe = new double[fftSize];
        yIm = new double[fftSize];

        inQueue = new float[blockSize];
        outQueue = new float[blockSize];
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
        // prev and the new block go straight into the FFT input: the
        // intermediate time[] copy cost ~13% of the whole convolver.
        System.arraycopy(prev, 0, tRe, 0, blockSize);
        for (int i = 0; i < blockSize; i++) {
            tRe[blockSize + i] = inQueue[i];
        }
        java.util.Arrays.fill(tIm, 0, fftSize, 0.0);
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
            double[] hr = kernel.hRe[p];
            double[] hi = kernel.hIm[p];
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
