package com.ylight.app.pcm;

import com.ylight.app.innertube.Track;

import java.util.concurrent.Executor;

/**
 * Pumps one {@link PcmSource} into a lookahead {@link PcmBuffer}:
 * raw native PCM -> {@link PcmNormalizer} -> canonical 48 kHz stereo float.
 * Backpressure comes from the bounded buffer (the worker blocks on put when
 * the lookahead window is full). Runs on a decode thread; never calls back
 * into the engine, so the engine can poll the buffer/worker state without
 * lock-order hazards.
 */
public final class PcmDecoderWorker {

    private static final int CHUNK_FRAMES = 4096;

    private final Track track;
    private final long startPositionMs;
    private final PcmSourceFactory factory;
    private final PcmBuffer buffer;
    private final Object sourceLock = new Object();

    private volatile long durationMs = -1;
    private volatile boolean sourceOpened;
    private volatile Throwable error;
    private volatile boolean cancelled;
    private volatile boolean started;
    private PcmSource source;

    public PcmDecoderWorker(Track track, long startPositionMs,
                            PcmSourceFactory factory, PcmBuffer buffer) {
        this.track = track;
        this.startPositionMs = startPositionMs;
        this.factory = factory;
        this.buffer = buffer;
    }

    public Track track() {
        return track;
    }

    public long startPositionMs() {
        return startPositionMs;
    }

    public long durationMs() {
        return durationMs;
    }

    /** True once the source opened (durationMs is meaningful: -1 = unknown). */
    public boolean isOpened() {
        return sourceOpened;
    }

    public Throwable error() {
        return error;
    }

    public boolean isStarted() {
        return started;
    }

    public void start(Executor executor) {
        if (started) {
            return;
        }
        started = true;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                runLoop();
            }
        });
    }

    /** Cancels decoding, unblocks a pending read and discards the buffer. */
    public void cancel() {
        cancelled = true;
        buffer.close();
        PcmSource s;
        synchronized (sourceLock) {
            s = source;
            source = null;
        }
        if (s != null) {
            s.close();
        }
    }

    private void runLoop() {
        PcmSource opened = null;
        try {
            opened = factory.open(track, startPositionMs,
                    new java.util.function.BooleanSupplier() {
                        @Override
                        public boolean getAsBoolean() {
                            return cancelled;
                        }
                    });
            if (cancelled) {
                if (opened != null) {
                    opened.close();
                }
                return;
            }
            if (opened == null) {
                throw new java.io.IOException("PcmSourceFactory returned null for "
                        + track.videoId);
            }
            synchronized (sourceLock) {
                if (cancelled) {
                    opened.close();
                    return;
                }
                source = opened;
            }
            durationMs = opened.durationMs();
            sourceOpened = true;
            PcmNormalizer normalizer = new PcmNormalizer(opened.sampleRate(), opened.channels());
            int srcChannels = opened.channels();
            float[] input = new float[CHUNK_FRAMES * srcChannels];
            int outCapacityFrames = Math.max(normalizer.maxOutputFrames(CHUNK_FRAMES),
                    normalizer.flushMaxFrames());
            float[] output = new float[outCapacityFrames * PcmBuffer.CHANNELS];
            while (!cancelled) {
                int frames = opened.read(input, CHUNK_FRAMES);
                if (cancelled) {
                    return;
                }
                if (frames < 0) {
                    int tail = normalizer.finish(output);
                    if (tail > 0 && !buffer.put(output, 0, tail)) {
                        return;
                    }
                    buffer.markEos();
                    return;
                }
                if (frames == 0) {
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    continue;
                }
                int outFrames = normalizer.process(input, frames, output);
                if (outFrames > 0 && !buffer.put(output, 0, outFrames)) {
                    return;
                }
            }
        } catch (Throwable t) {
            if (!cancelled) {
                error = t;
                buffer.markError(t);
            }
        } finally {
            PcmSource s;
            synchronized (sourceLock) {
                s = source;
                source = null;
            }
            if (s != null) {
                s.close();
            }
        }
    }
}
