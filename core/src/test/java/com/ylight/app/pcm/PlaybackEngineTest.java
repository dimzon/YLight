package com.ylight.app.pcm;

import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.SpectrumAnalyzer;
import com.ylight.app.innertube.Track;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class PlaybackEngineTest {

    private ExecutorService executor;

    @Before
    public void setUp() {
        executor = Executors.newCachedThreadPool();
    }

    @After
    public void tearDown() {
        executor.shutdownNow();
    }

    private static Track track(String id) {
        return new Track(id, "Title " + id, "Artist", "5:00", null);
    }

    private static final class Spec {
        final String id;
        final int rate;
        final int channels;
        final int frames;
        final float left;
        final float right;
        final long durationMs;

        Spec(String id, int rate, int channels, int frames, float value, long durationMs) {
            this.id = id;
            this.rate = rate;
            this.channels = channels;
            this.frames = frames;
            this.left = value;
            this.right = value;
            this.durationMs = durationMs > 0 ? durationMs
                    : Math.round(frames * 1000.0 / rate);
        }
    }

    private static final class FakeFactory implements PcmSourceFactory {
        final Map<String, Spec> specs = new HashMap<String, Spec>();
        final Map<String, CountDownLatch> openGates = new HashMap<String, CountDownLatch>();
        final Map<String, CountDownLatch> opened = new HashMap<String, CountDownLatch>();
        final Map<String, CountDownLatch> eos = new HashMap<String, CountDownLatch>();
        final Map<String, AtomicInteger> openCounts = new HashMap<String, AtomicInteger>();
        final List<String> openOrder = Collections.synchronizedList(new ArrayList<String>());

        FakeFactory add(Spec spec) {
            specs.put(spec.id, spec);
            opened.put(spec.id, new CountDownLatch(1));
            eos.put(spec.id, new CountDownLatch(1));
            openCounts.put(spec.id, new AtomicInteger());
            return this;
        }

        FakeFactory gateOpen(String id) {
            openGates.put(id, new CountDownLatch(1));
            return this;
        }

        void releaseOpen(String id) {
            CountDownLatch gate = openGates.get(id);
            if (gate != null) {
                gate.countDown();
            }
        }

        int openCount(String id) {
            AtomicInteger count = openCounts.get(id);
            return count != null ? count.get() : 0;
        }

        void awaitOpened(String id) throws InterruptedException {
            assertTrue("source " + id + " did not open",
                    opened.get(id).await(3, TimeUnit.SECONDS));
        }

        void awaitEos(String id) throws InterruptedException {
            assertTrue("source " + id + " did not reach EOS",
                    eos.get(id).await(3, TimeUnit.SECONDS));
        }

        @Override
        public PcmSource open(Track t, long positionMs, java.util.function.BooleanSupplier cancelled) throws Exception {
            String id = t.videoId;
            openOrder.add(id);
            openCounts.get(id).incrementAndGet();
            CountDownLatch gate = openGates.get(id);
            if (gate != null) {
                gate.await(3, TimeUnit.SECONDS);
            }
            opened.get(id).countDown();
            return new FakeSource(specs.get(id), positionMs, eos.get(id));
        }
    }

    private static final class FakeSource implements PcmSource {
        private final Spec spec;
        private final long durationMs;
        private final CountDownLatch eos;
        private int framePos;
        private volatile boolean closed;

        FakeSource(Spec spec, long positionMs, CountDownLatch eos) {
            this.spec = spec;
            this.eos = eos;
            this.durationMs = spec.durationMs;
            long start = Math.round(positionMs * spec.rate / 1000.0);
            this.framePos = (int) Math.max(0, Math.min(spec.frames, start));
        }

        @Override
        public int sampleRate() {
            return spec.rate;
        }

        @Override
        public int channels() {
            return spec.channels;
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
            if (framePos >= spec.frames) {
                eos.countDown();
                return -1;
            }
            int n = Math.min(maxFrames, spec.frames - framePos);
            for (int i = 0; i < n; i++) {
                out[i * spec.channels] = spec.left;
                if (spec.channels == 2) {
                    out[i * spec.channels + 1] = spec.right;
                }
            }
            framePos += n;
            return n;
        }

        @Override
        public void close() {
            closed = true;
        }
    }

    private static final class Recorder implements PlaybackEngine.Listener {
        final List<String> changed = Collections.synchronizedList(new ArrayList<String>());
        final List<Long> changedPositions = Collections.synchronizedList(new ArrayList<Long>());
        final List<Throwable> errors = Collections.synchronizedList(new ArrayList<Throwable>());
        final List<Boolean> buffering = Collections.synchronizedList(new ArrayList<Boolean>());
        final List<Long> fades = Collections.synchronizedList(new ArrayList<Long>());
        final AtomicInteger ended = new AtomicInteger();

        @Override
        public void onTrackChanged(Track track, long positionMs) {
            changed.add(track.videoId);
            changedPositions.add(positionMs);
        }

        @Override
        public void onTrackError(Track track, Throwable error) {
            errors.add(error);
        }

        @Override
        public void onBufferingChanged(boolean value) {
            buffering.add(value);
        }

        @Override
        public void onEnded() {
            ended.incrementAndGet();
        }

        @Override
        public void onFadeStarted(long fadeFrames) {
            fades.add(fadeFrames);
        }
    }

    private PlaybackEngine engine(FakeFactory factory, PlaybackEngine.Config config,
                                  Recorder recorder) {
        return new PlaybackEngine(factory, executor, config, recorder);
    }

    private static void awaitDuration(PlaybackEngine engine, long expectedMs)
            throws InterruptedException {
        long deadline = System.currentTimeMillis() + 3000;
        while (engine.durationMs() != expectedMs) {
            if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("duration not known: " + engine.durationMs());
            }
            Thread.sleep(2);
        }
    }

    /** Renders exactly targetFrames with a timeout, failing the test on a stall. */
    private static float[] renderExactly(PlaybackEngine engine, int targetFrames)
            throws InterruptedException {
        float[] out = new float[targetFrames * PcmBuffer.CHANNELS];
        float[] block = new float[1024 * PcmBuffer.CHANNELS];
        int done = 0;
        long deadline = System.currentTimeMillis() + 10000;
        while (done < targetFrames) {
            int want = Math.min(1024, targetFrames - done);
            int n = engine.render(block, want);
            if (n > 0) {
                System.arraycopy(block, 0, out, done * PcmBuffer.CHANNELS,
                        n * PcmBuffer.CHANNELS);
                done += n;
            } else if (engine.isEnded()) {
                break;
            } else {
                if (System.currentTimeMillis() > deadline) {
                    throw new AssertionError("render stalled at frame " + done
                            + "/" + targetFrames + " pos=" + engine.positionMs());
                }
                Thread.sleep(2);
            }
        }
        if (done == targetFrames) {
            return out;
        }
        return java.util.Arrays.copyOf(out, done * PcmBuffer.CHANNELS);
    }

    private static float sample(float[] out, int frame, int channel) {
        return out[frame * PcmBuffer.CHANNELS + channel];
    }

    @Test
    public void crossfadeMixesLastBufferedFramesAndAdvancesNextHead() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 5, 0.25f, -1))
                .add(new Spec("B", 48000, 2, 48000 * 2, 0.75f, -1));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 3000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(500);
        engine.startTrack(track("A"), 0);
        engine.setNext(track("B"));
        awaitDuration(engine, 5000);
        engine.tick();
        factory.awaitOpened("B");
        factory.awaitEos("B");
        Thread.sleep(20);

        int fade = 500 * 48; // 24 000 frames
        int expected = 48000 * 5 + 48000 * 2 - fade;
        float[] out = renderExactly(engine, expected);

        assertEquals(expected, out.length / PcmBuffer.CHANNELS);
        assertEquals(1, rec.changed.size());
        assertEquals("B", rec.changed.get(0));
        assertEquals(0L, (long) rec.changedPositions.get(0));
        assertEquals(1, rec.fades.size());
        assertEquals((long) fade, (long) rec.fades.get(0));

        // Before the fade: only A.
        assertEquals(0.25f, sample(out, 48000 * 5 - fade - 1, 0), 1e-4f);
        // Fade start: progress 0 -> pure A.
        assertEquals(0.25f, sample(out, 48000 * 5 - fade, 0), 1e-4f);
        // Fade midpoint: equal-power mix.
        float mid = (float) (0.25 * Math.cos(Math.PI / 4)
                + 0.75 * Math.sin(Math.PI / 4));
        assertEquals(mid, sample(out, 48000 * 5 - fade + fade / 2, 0), 1e-3f);
        assertEquals(mid, sample(out, 48000 * 5 - fade + fade / 2, 1), 1e-3f);
        // After the fade: only B (which already played its first fade frames).
        assertEquals(0.75f, sample(out, 48000 * 5, 0), 1e-4f);
        assertEquals(2000, engine.positionMs()); // 2 s of B heard in total
    }

    @Test
    public void gaplessTransitionWhenCrossfadeOff() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 2, 0.25f, -1))
                .add(new Spec("B", 48000, 2, 48000 * 1, 0.75f, -1));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 3000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(0);
        engine.startTrack(track("A"), 0);
        engine.setNext(track("B"));
        awaitDuration(engine, 2000);
        engine.tick();
        factory.awaitOpened("A");
        factory.awaitEos("A");
        factory.awaitOpened("B");
        factory.awaitEos("B");
        Thread.sleep(20);

        float[] out = renderExactly(engine, 48000 * 3);
        assertEquals(48000 * 3, out.length / PcmBuffer.CHANNELS);
        assertEquals(0.25f, sample(out, 48000 * 2 - 1, 0), 1e-4f);
        assertEquals(0.75f, sample(out, 48000 * 2, 0), 1e-4f);
        assertEquals(0.75f, sample(out, 48000 * 3 - 1, 1), 1e-4f);
        assertEquals(1, rec.changed.size());
        assertEquals("B", rec.changed.get(0));
        assertTrue(rec.fades.isEmpty());

        // Next render hits the end of the queue once.
        float[] block = new float[1024 * 2];
        assertEquals(0, engine.render(block, 1024));
        assertEquals(1, rec.ended.get());
        assertEquals(0, engine.render(block, 1024));
        assertEquals(1, rec.ended.get());
    }

    @Test
    public void skippedFadeWhenNextTrackNotReady() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 2, 0.25f, -1))
                .add(new Spec("B", 48000, 2, 48000 * 1, 0.75f, -1))
                .gateOpen("B");
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 3000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(500);
        engine.startTrack(track("A"), 0);
        engine.setNext(track("B"));
        awaitDuration(engine, 2000);
        engine.tick();
        factory.awaitOpened("A");
        factory.awaitEos("A");
        Thread.sleep(20);

        // B is blocked in open(): A must play out completely without any fade.
        float[] block = new float[1024 * PcmBuffer.CHANNELS];
        float[] out = new float[48000 * 2 * PcmBuffer.CHANNELS];
        int done = 0;
        long deadline = System.currentTimeMillis() + 5000;
        while (done < 48000 * 2) {
            int want = Math.min(1024, 48000 * 2 - done);
            int n = engine.render(block, want);
            if (n > 0) {
                System.arraycopy(block, 0, out, done * 2, n * 2);
                done += n;
            } else {
                if (System.currentTimeMillis() > deadline) {
                    throw new AssertionError("A stalled at " + done);
                }
                Thread.sleep(2);
            }
        }
        assertTrue(rec.fades.isEmpty());
        assertTrue(rec.changed.isEmpty());
        for (int f = 0; f < 48000 * 2; f += 997) {
            assertEquals(0.25f, sample(out, f, 0), 1e-4f);
        }

        // One more render while B is still opening reports buffering.
        float[] probe = new float[16 * PcmBuffer.CHANNELS];
        assertEquals(0, engine.render(probe, 16));
        assertTrue(engine.isBuffering());
        assertTrue(rec.buffering.contains(Boolean.TRUE));

        // Release B: it arrives late; playback continues gaplessly from B's start.
        factory.releaseOpen("B");
        factory.awaitOpened("B");
        factory.awaitEos("B");
        Thread.sleep(20);
        float[] tail = renderExactly(engine, 48000);
        assertEquals(48000, tail.length / 2);
        assertEquals(0.75f, sample(tail, 0, 0), 1e-4f);
        assertEquals(0.75f, sample(tail, 48000 - 1, 1), 1e-4f);
        assertEquals(1, rec.changed.size());
        assertEquals("B", rec.changed.get(0));
        assertTrue(rec.fades.isEmpty());
    }

    @Test
    public void differentSourceRatesAreNormalizedBeforeCrossfade() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 44100, 2, 44100 * 2, 0.25f, -1))
                .add(new Spec("B", 48000, 2, 48000 * 1, 0.75f, -1));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 3000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(500);
        engine.startTrack(track("A"), 0);
        engine.setNext(track("B"));
        awaitDuration(engine, 2000);
        engine.tick();
        factory.awaitOpened("A");
        factory.awaitEos("A");
        factory.awaitOpened("B");
        factory.awaitEos("B");
        Thread.sleep(20);

        int fade = 24000;
        int expected = 48000 * 2 + 48000 - fade;
        float[] out = renderExactly(engine, expected);
        assertEquals(expected, out.length / PcmBuffer.CHANNELS);
        assertEquals(0.25f, sample(out, 48000 * 2 - fade - 1, 0), 1e-3f);
        float mid = (float) (0.25 * Math.cos(Math.PI / 4)
                + 0.75 * Math.sin(Math.PI / 4));
        assertEquals(mid, sample(out, 48000 * 2 - fade + fade / 2, 0), 2e-3f);
        assertEquals(0.75f, sample(out, 48000 * 2, 0), 1e-4f);
    }

    @Test
    public void dspRunsAfterCrossfadeAndSpectrumSeesPostDspOutput() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 1, 0.25f, -1));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 2000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(0);
        engine.setDspSettings(new DspSettings.Builder()
                .direct(false)
                .preampDb(-6.0206f) // linear 0.5
                .build());
        engine.startTrack(track("A"), 0);
        float[] block = new float[1024 * 2];
        int total = 0;
        long deadline = System.currentTimeMillis() + 5000;
        // Let the 15 ms preamp gain ramp finish first.
        while (total < 2048) {
            int n = engine.render(block, 1024);
            if (n > 0) {
                total += n;
            } else if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("stalled at " + total);
            } else {
                Thread.sleep(2);
            }
        }
        // Restart spectrum/VU accumulation from steady state so the ramp
        // peak does not influence the VU peak hold.
        engine.spectrum().reset();
        while (total < 48000) {
            int n = engine.render(block, 1024);
            if (n > 0) {
                total += n;
            } else if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("stalled at " + total);
            } else {
                Thread.sleep(2);
            }
        }
        // Last rendered block is steady state: 0.25 * 0.5 = 0.125.
        assertEquals(0.125f, block[0], 0.002f);
        assertEquals(0.125f, block[1], 0.002f);

        float[] vu = new float[4];
        assertTrue(engine.spectrum().copyVuDb(vu));
        // Spectrum ran after DSP: peak is -18 dBFS, not -12 dBFS.
        assertEquals(-18.06, vu[0], 0.3);
        assertEquals(-18.06, vu[1], 0.3);
    }

    @Test
    public void seekRestartsActiveTrackAtPositionAndKeepsPrefetch() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 4, 0.25f, -1))
                .add(new Spec("B", 48000, 2, 48000 * 1, 0.75f, -1));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 3000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(0);
        engine.startTrack(track("A"), 0);
        engine.setNext(track("B"));
        awaitDuration(engine, 4000);
        engine.tick();
        engine.seek(2000);
        assertEquals(2000, engine.positionMs());
        factory.awaitOpened("B");
        factory.awaitEos("B");
        Thread.sleep(20);
        float[] out = renderExactly(engine, 48000 * 2 + 48000);
        assertEquals(48000 * 3, out.length / 2);
        assertEquals(0.25f, sample(out, 0, 0), 1e-4f);
        assertEquals(0.25f, sample(out, 48000 * 2 - 1, 0), 1e-4f);
        assertEquals(0.75f, sample(out, 48000 * 2, 0), 1e-4f);
        assertEquals(1000, engine.positionMs());
        assertEquals(2, factory.openCount("A"));
    }

    @Test
    public void prefetchStartsWhenRemainingReachesLead() throws Exception {
        FakeFactory factory = new FakeFactory()
                .add(new Spec("A", 48000, 2, 48000 * 4, 0.25f, 4000))
                .add(new Spec("B", 48000, 2, 48000 * 1, 0.75f, 1000));
        Recorder rec = new Recorder();
        PlaybackEngine.Config config = new PlaybackEngine.Config();
        config.lookaheadMs = 1000;
        config.prefetchLeadMs = 1000;
        PlaybackEngine engine = engine(factory, config, rec);
        engine.setCrossfadeMs(0);
        engine.startTrack(track("A"), 0);
        long deadline = System.currentTimeMillis() + 3000;
        while (engine.durationMs() != 4000) {
            if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("A not opened");
            }
            Thread.sleep(2);
        }
        engine.setNext(track("B"));
        assertEquals(0, factory.openCount("B"));

        // Play to 2500 ms: still more than 1000 ms remains.
        renderExactly(engine, 48000 * 5 / 2);
        assertEquals(0, factory.openCount("B"));

        // Cross 3000 ms -> remaining <= 1000 ms: prefetch must start.
        renderExactly(engine, 48000 / 2);
        deadline = System.currentTimeMillis() + 3000;
        while (factory.openCount("B") == 0) {
            // Rendering also drives the prefetch check.
            float[] block = new float[1024 * 2];
            engine.render(block, 1024);
            if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("B prefetch never started");
            }
            Thread.sleep(2);
        }
        assertEquals(1, factory.openCount("B"));
    }
}
