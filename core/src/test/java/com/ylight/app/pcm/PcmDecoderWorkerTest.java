package com.ylight.app.pcm;

import com.ylight.app.innertube.Track;

import org.junit.After;
import org.junit.Test;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public final class PcmDecoderWorkerTest {

    private final ExecutorService executor = Executors.newCachedThreadPool();

    @After
    public void tearDown() {
        executor.shutdownNow();
    }

    private static Track track(String id) {
        return new Track(id, id, "artist", "3:00", null);
    }

    private static final class ConstantSource implements PcmSource {
        private final int rate;
        private final int channels;
        private final long durationMs;
        private final int totalFrames;
        private final float value;
        private int pos;
        private volatile boolean closed;
        private final AtomicInteger closedCount;
        private final int readBlock;

        ConstantSource(int rate, int channels, int totalFrames, float value,
                       AtomicInteger closedCount, int readBlock) {
            this.rate = rate;
            this.channels = channels;
            this.totalFrames = totalFrames;
            this.value = value;
            this.closedCount = closedCount;
            this.readBlock = readBlock;
            this.durationMs = Math.round(totalFrames * 1000.0 / rate);
        }

        @Override
        public int sampleRate() {
            return rate;
        }

        @Override
        public int channels() {
            return channels;
        }

        @Override
        public long durationMs() {
            return durationMs;
        }

        @Override
        public int read(float[] out, int maxFrames) {
            if (closed) {
                return -1;
            }
            if (pos >= totalFrames) {
                return -1;
            }
            int n = Math.min(Math.min(maxFrames, readBlock), totalFrames - pos);
            for (int i = 0; i < n * channels; i++) {
                out[i] = value;
            }
            pos += n;
            return n;
        }

        @Override
        public void close() {
            if (!closed) {
                closed = true;
                if (closedCount != null) {
                    closedCount.incrementAndGet();
                }
            }
        }
    }

    private static void await(BufferProbe condition) throws Exception {
        long deadline = System.currentTimeMillis() + 3000;
        while (!condition.ok()) {
            if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("timeout");
            }
            Thread.sleep(2);
        }
    }

    private interface BufferProbe {
        boolean ok();
    }

    @Test
    public void normalizesToCanonicalAndMarksEos() throws Exception {
        final AtomicInteger closed = new AtomicInteger();
        PcmSourceFactory factory = new PcmSourceFactory() {
            @Override
            public PcmSource open(Track t, long pos, java.util.function.BooleanSupplier cancelled) {
                return new ConstantSource(44100, 1, 44100, 0.5f, closed, 4096);
            }
        };
        final PcmBuffer buffer = new PcmBuffer(48000);
        PcmDecoderWorker worker = new PcmDecoderWorker(track("a"), 0, factory, buffer);
        worker.start(executor);
        await(new BufferProbe() {
            @Override
            public boolean ok() {
                return buffer.isEos();
            }
        });
        assertEquals(1000, worker.durationMs());
        assertEquals(48000, buffer.framesAvailable());
        assertTrue(worker.error() == null);
        float[] out = new float[48000 * 2];
        assertEquals(48000, buffer.read(out, 0, 48000));
        assertEquals(0.5f, out[4800 * 2], 0.002f);
        assertEquals(0.5f, out[4800 * 2 + 1], 0.002f);
        assertEquals(1, closed.get());
    }

    @Test
    public void backpressureStopsWorkerUntilConsumed() throws Exception {
        final AtomicInteger closed = new AtomicInteger();
        PcmSourceFactory factory = new PcmSourceFactory() {
            @Override
            public PcmSource open(Track t, long pos, java.util.function.BooleanSupplier cancelled) {
                return new ConstantSource(48000, 2, 10000, 0.25f, closed, 1000);
            }
        };
        final PcmBuffer buffer = new PcmBuffer(1000);
        PcmDecoderWorker worker = new PcmDecoderWorker(track("a"), 0, factory, buffer);
        worker.start(executor);
        await(new BufferProbe() {
            @Override
            public boolean ok() {
                return buffer.framesAvailable() == 1000;
            }
        });
        Thread.sleep(30);
        assertEquals(1000, buffer.framesAvailable());
        assertEquals(1000, buffer.framesWritten());
        float[] out = new float[2000 * 2];
        assertEquals(1000, buffer.read(out, 0, 1000));
        await(new BufferProbe() {
            @Override
            public boolean ok() {
                return buffer.framesWritten() >= 2000;
            }
        });
    }

    @Test
    public void openFailureMarksError() throws Exception {
        PcmSourceFactory factory = new PcmSourceFactory() {
            @Override
            public PcmSource open(Track t, long pos, java.util.function.BooleanSupplier cancelled) throws Exception {
                throw new IOException("no network");
            }
        };
        final PcmBuffer buffer = new PcmBuffer(100);
        PcmDecoderWorker worker = new PcmDecoderWorker(track("a"), 0, factory, buffer);
        worker.start(executor);
        await(new BufferProbe() {
            @Override
            public boolean ok() {
                return buffer.hasError();
            }
        });
        assertNotNull(buffer.error());
        assertNotNull(worker.error());
        assertFalse(buffer.isEos());
    }

    @Test
    public void cancelUnblocksSlowReadAndDoesNotMarkError() throws Exception {
        final CountDownLatchHolder opened = new CountDownLatchHolder();
        PcmSourceFactory factory = new PcmSourceFactory() {
            @Override
            public PcmSource open(Track t, long pos, java.util.function.BooleanSupplier cancelled) {
                return new PcmSource() {
                    @Override
                    public int sampleRate() {
                        return 48000;
                    }

                    @Override
                    public int channels() {
                        return 2;
                    }

                    @Override
                    public long durationMs() {
                        return 1000;
                    }

                    @Override
                    public int read(float[] out, int maxFrames) {
                        opened.signal();
                        synchronized (this) {
                            while (!closed) {
                                try {
                                    wait(50);
                                } catch (InterruptedException e) {
                                    return -1;
                                }
                            }
                        }
                        return -1;
                    }

                    private boolean closed;

                    @Override
                    public void close() {
                        synchronized (this) {
                            closed = true;
                            notifyAll();
                        }
                    }
                };
            }
        };
        final PcmBuffer buffer = new PcmBuffer(100);
        PcmDecoderWorker worker = new PcmDecoderWorker(track("a"), 0, factory, buffer);
        worker.start(executor);
        opened.await();
        worker.cancel();
        Thread.sleep(50);
        assertEquals(null, worker.error());
        assertTrue(buffer.isClosed());
    }

    @Test
    public void cancelWhileResolvingSkipsSourceCreation() throws Exception {
        final CountDownLatch resolving = new CountDownLatch(1);
        final CountDownLatch release = new CountDownLatch(1);
        final AtomicBoolean seenCancelled = new AtomicBoolean();
        final AtomicInteger created = new AtomicInteger();
        PcmSourceFactory factory = new PcmSourceFactory() {
            @Override
            public PcmSource open(Track t, long pos,
                                  java.util.function.BooleanSupplier cancelled)
                    throws Exception {
                resolving.countDown();
                release.await(3, TimeUnit.SECONDS);
                if (cancelled.getAsBoolean()) {
                    seenCancelled.set(true);
                    return null;
                }
                created.incrementAndGet();
                return new ConstantSource(48000, 2, 100, 0.1f, null, 100);
            }
        };
        final PcmBuffer buffer = new PcmBuffer(100);
        PcmDecoderWorker worker = new PcmDecoderWorker(track("a"), 0, factory, buffer);
        worker.start(executor);
        assertTrue(resolving.await(3, TimeUnit.SECONDS));
        worker.cancel();
        release.countDown();
        await(new BufferProbe() {
            @Override
            public boolean ok() {
                return seenCancelled.get();
            }
        });
        Thread.sleep(50);
        assertEquals(0, created.get());
        assertEquals(null, worker.error());
        assertTrue(buffer.isClosed());
    }

    private static final class CountDownLatchHolder {
        private final java.util.concurrent.CountDownLatch latch =
                new java.util.concurrent.CountDownLatch(1);

        void signal() {
            latch.countDown();
        }

        void await() throws InterruptedException {
            assertTrue(latch.await(3, java.util.concurrent.TimeUnit.SECONDS));
        }
    }
}
