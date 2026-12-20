package com.ylight.app.pcm;

/**
 * Bounded thread-safe ring buffer of canonical interleaved float PCM
 * (48 kHz stereo). Decode workers write ahead and block when the lookahead
 * buffer is full; the output thread reads non-blocking.
 */
public final class PcmBuffer {

    public static final int SAMPLE_RATE = 48000;
    public static final int CHANNELS = 2;

    private final float[] ring;
    private final int capacityFrames;
    private int head;
    private int tail;
    private int size;
    private boolean eos;
    private boolean closed;
    private Throwable error;
    private long framesWritten;
    private long framesRead;

    public PcmBuffer(int capacityFrames) {
        if (capacityFrames <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        this.capacityFrames = capacityFrames;
        this.ring = new float[capacityFrames * CHANNELS];
    }

    /**
     * Writes all {@code frames} frames, blocking while the buffer is full.
     * Returns false if the buffer was closed (cancelled) before all frames
     * could be written.
     */
    public synchronized boolean put(float[] src, int srcOffsetSamples, int frames) {
        if (frames <= 0) {
            return !closed;
        }
        int written = 0;
        try {
            while (written < frames) {
                while (!closed && size == capacityFrames) {
                    wait();
                }
                if (closed) {
                    return false;
                }
                int free = capacityFrames - size;
                int chunk = Math.min(free, frames - written);
                int first = Math.min(chunk, capacityFrames - tail);
                System.arraycopy(src, srcOffsetSamples + written * CHANNELS,
                        ring, tail * CHANNELS, first * CHANNELS);
                if (chunk > first) {
                    System.arraycopy(src, srcOffsetSamples + (written + first) * CHANNELS,
                            ring, 0, (chunk - first) * CHANNELS);
                }
                tail = (tail + chunk) % capacityFrames;
                size += chunk;
                written += chunk;
                framesWritten += chunk;
                notifyAll();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        return true;
    }

    /**
     * Reads up to {@code maxFrames} available frames into {@code out}
     * starting at {@code outOffsetSamples}. Never blocks; returns 0 when empty.
     */
    public synchronized int read(float[] out, int outOffsetSamples, int maxFrames) {
        if (maxFrames <= 0 || size == 0) {
            return 0;
        }
        int n = Math.min(maxFrames, size);
        int first = Math.min(n, capacityFrames - head);
        System.arraycopy(ring, head * CHANNELS, out, outOffsetSamples, first * CHANNELS);
        if (n > first) {
            System.arraycopy(ring, 0, out, outOffsetSamples + first * CHANNELS,
                    (n - first) * CHANNELS);
        }
        head = (head + n) % capacityFrames;
        size -= n;
        framesRead += n;
        notifyAll();
        return n;
    }

    /** Marks that no more frames will be written. */
    public synchronized void markEos() {
        eos = true;
        notifyAll();
    }

    public synchronized boolean isEos() {
        return eos;
    }

    /** Marks that decoding failed; buffered frames remain readable. */
    public synchronized void markError(Throwable failure) {
        error = failure;
        notifyAll();
    }

    public synchronized Throwable error() {
        return error;
    }

    public synchronized boolean hasError() {
        return error != null;
    }

    /** Cancels the buffer: wakes blocked writers/readers; further puts fail. */
    public synchronized void close() {
        closed = true;
        notifyAll();
    }

    public synchronized boolean isClosed() {
        return closed;
    }

    public synchronized int framesAvailable() {
        return size;
    }

    public int capacityFrames() {
        return capacityFrames;
    }

    public synchronized long framesWritten() {
        return framesWritten;
    }

    public synchronized long framesRead() {
        return framesRead;
    }

    /** Drops all buffered data and clears EOS/error (not for active workers). */
    public synchronized void clear() {
        head = 0;
        tail = 0;
        size = 0;
        eos = false;
        error = null;
        notifyAll();
    }
}
