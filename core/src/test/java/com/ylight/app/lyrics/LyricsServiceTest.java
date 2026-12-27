package com.ylight.app.lyrics;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.Test;

public class LyricsServiceTest {

    private static final class FakeClock implements LyricsService.Clock {
        long now;

        @Override
        public long nowMs() {
            return now;
        }
    }

    private static final class FakeBackend implements LyricsService.Backend {
        final AtomicInteger unisonCalls = new AtomicInteger();
        final AtomicInteger ytmCalls = new AtomicInteger();
        final AtomicInteger lrclibCalls = new AtomicInteger();
        final AtomicInteger neteaseCalls = new AtomicInteger();
        final AtomicInteger lyricsOvhCalls = new AtomicInteger();

        WordLyrics unisonWords;
        IOException unisonError;
        long unisonDelayMs;

        String ytmText;
        IOException ytmError;
        long ytmDelayMs;

        LyricsClient.Document lrclibDoc;
        IOException lrclibError;
        long lrclibDelayMs;

        LyricsClient.Document neteaseDoc;
        IOException neteaseError;
        long neteaseDelayMs;

        LyricsClient.Document lyricsOvhDoc;
        IOException lyricsOvhError;
        long lyricsOvhDelayMs;

        @Override
        public WordLyrics unisonById(String videoId) throws IOException {
            unisonCalls.incrementAndGet();
            sleep(unisonDelayMs);
            if (unisonError != null) {
                throw unisonError;
            }
            return unisonWords;
        }

        @Override
        public WordLyrics unisonBySongArtist(String song, String artist) throws IOException {
            unisonCalls.incrementAndGet();
            return null;
        }

        @Override
        public String ytmLyrics(String videoId) throws IOException {
            ytmCalls.incrementAndGet();
            sleep(ytmDelayMs);
            if (ytmError != null) {
                throw ytmError;
            }
            return ytmText;
        }

        @Override
        public LyricsClient.Document lrclib(String track, String artist) throws IOException {
            lrclibCalls.incrementAndGet();
            sleep(lrclibDelayMs);
            if (lrclibError != null) {
                throw lrclibError;
            }
            return lrclibDoc;
        }

        @Override
        public LyricsClient.Document netease(String track, String artist) throws IOException {
            neteaseCalls.incrementAndGet();
            sleep(neteaseDelayMs);
            if (neteaseError != null) {
                throw neteaseError;
            }
            return neteaseDoc;
        }

        @Override
        public LyricsClient.Document lyricsOvh(String track, String artist) throws IOException {
            lyricsOvhCalls.incrementAndGet();
            sleep(lyricsOvhDelayMs);
            if (lyricsOvhError != null) {
                throw lyricsOvhError;
            }
            return lyricsOvhDoc;
        }

        private static void sleep(long ms) {
            if (ms <= 0) {
                return;
            }
            try {
                Thread.sleep(ms);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static LyricsClient.Document synced(String source) {
        return new LyricsClient.Document(
                Arrays.asList(new Lyrics(1000L, "line")), null, source);
    }

    @Test
    public void cacheHitSkipsNetwork() throws Exception {
        File dir = Files.createTempDirectory("lyrics-service-cache-hit").toFile();
        LyricsCache cache = new LyricsCache(dir);
        cache.save("vid", synced("LRCLIB"));
        FakeBackend backend = new FakeBackend();
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertNotNull(result.document);
        assertEquals(0, backend.unisonCalls.get() + backend.ytmCalls.get()
                + backend.lrclibCalls.get() + backend.neteaseCalls.get()
                + backend.lyricsOvhCalls.get());
    }

    @Test
    public void cachedMissDoesNotHitNetwork() throws Exception {
        File dir = Files.createTempDirectory("lyrics-service-miss").toFile();
        LyricsCache cache = new LyricsCache(dir);
        cache.save("vid", new LyricsClient.Document(null, null, null));
        FakeBackend backend = new FakeBackend();
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.NOT_FOUND, result.status);
        assertEquals(0, backend.ytmCalls.get());
    }

    @Test
    public void netEaseIsUsedWhenYtmFails()throws Exception {
        FakeBackend backend = new FakeBackend();
        backend.ytmError = new IOException("blocked");
        backend.neteaseDoc = synced("NetEase");
        LyricsHealth health = new LyricsHealth();
        LyricsService service = new LyricsService(
                health, backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertNotNull(result.document);
        assertEquals("NetEase", result.document.source);
        assertFalse(health.isAvailable("ytm"));
        assertTrue(health.isAvailable("netease"));
    }

    @Test
    public void unavailableIsNotCachedAsMiss() throws Exception {
        File dir = Files.createTempDirectory("lyrics-service-unavailable").toFile();
        LyricsCache cache = new LyricsCache(dir);
        FakeBackend backend = new FakeBackend();
        backend.unisonError = new IOException("unison down");
        backend.ytmError = new IOException("ytm down");
        backend.lrclibError = new IOException("lrclib down");
        backend.neteaseError = new IOException("netease down");
        backend.lyricsOvhError = new IOException("lyrics.ovh down");
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.UNAVAILABLE, result.status);
        assertNull(cache.load("vid"));
    }

    @Test
    public void allNotFoundIsCachedAsMiss() throws Exception {
        File dir = Files.createTempDirectory("lyrics-service-none").toFile();
        LyricsCache cache = new LyricsCache(dir);
        FakeBackend backend = new FakeBackend();
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.NOT_FOUND, result.status);
        LyricsClient.Document miss = cache.load("vid");
        assertNotNull(miss);
        assertTrue(miss.isEmpty());
    }

    @Test
    public void cooldownSkipsFailedProviderAndRetriesLater() {
        FakeClock clock = new FakeClock();
        FakeBackend backend = new FakeBackend();
        backend.unisonError = new IOException("blocked");
        backend.ytmText = "plain\ntext";
        LyricsHealth health = new LyricsHealth(
                new LyricsHealth.Clock() {
                    @Override
                    public long nowMs() {
                        return clock.now;
                    }
                }, 5 * 60_000L);
        LyricsService service = new LyricsService(health, backend, clock, 1000L);

        LyricsService.Result first = service.lookup("v1", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, first.status);
        int unisonAfterFirst = backend.unisonCalls.get();
        assertEquals(1, unisonAfterFirst);
        assertFalse(health.isAvailable("unison"));

        clock.now += 60_000L;
        LyricsService.Result second = service.lookup("v2", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, second.status);
        assertEquals(unisonAfterFirst, backend.unisonCalls.get());

        clock.now += 5 * 60_000L;
        LyricsService.Result third = service.lookup("v3", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, third.status);
        assertEquals(unisonAfterFirst + 1, backend.unisonCalls.get());
    }

    @Test
    public void slowUnisonDoesNotHideFastNetEaseWithinDeadline() {
        FakeBackend backend = new FakeBackend();
        backend.unisonDelayMs = 2000L;
        backend.neteaseDoc = synced("NetEase");
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new LyricsService.Clock() {
                    @Override
                    public long nowMs() {
                        return System.currentTimeMillis();
                    }
                }, 250L);

        long start = System.currentTimeMillis();
        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", null, true);
        long elapsed = System.currentTimeMillis() - start;
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertEquals("NetEase", result.document.source);
        assertTrue("lookup took " + elapsed + "ms", elapsed < 1500L);
    }

    @Test
    public void allSlowProvidersAreBoundedByDeadline() {
        FakeBackend backend = new FakeBackend();
        backend.unisonDelayMs = 2000L;
        backend.ytmDelayMs = 2000L;
        backend.lrclibDelayMs = 2000L;
        backend.neteaseDelayMs = 2000L;
        backend.lyricsOvhDelayMs = 2000L;
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new LyricsService.Clock() {
                    @Override
                    public long nowMs() {
                        return System.currentTimeMillis();
                    }
                }, 200L);

        long start = System.currentTimeMillis();
        LyricsService.Result result = service.lookup(
                "vid", "Title", "Artist", null, true);
        long elapsed = System.currentTimeMillis() - start;
        assertEquals(LyricsService.Status.UNAVAILABLE, result.status);
        assertTrue("lookup took " + elapsed + "ms", elapsed < 1500L);
    }

    @Test
    public void wordLyricsAreCachedAndSkipNetwork() throws Exception {
        File dir = Files.createTempDirectory("lyrics-service-words").toFile();
        LyricsCache cache = new LyricsCache(dir);
        FakeBackend backend = new FakeBackend();
        backend.unisonWords = new WordLyrics(Arrays.asList(
                new WordLyrics.Line(0L, 1000L, Arrays.asList(
                        new WordLyrics.Word(0L, 1000L, "Hello")))));
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result first = service.lookup("vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.FOUND, first.status);
        assertEquals(1, backend.unisonCalls.get());

        FakeBackend offline = new FakeBackend();
        offline.unisonError = new IOException("down");
        LyricsService second = new LyricsService(
                new LyricsHealth(), offline, new FakeClock(), 1000L);
        LyricsService.Result cached = second.lookup("vid", "Title", "Artist", cache, true);
        assertEquals(LyricsService.Status.FOUND, cached.status);
        assertNotNull(cached.wordLyrics);
        assertEquals(1, cached.wordLyrics.lines.size());
        assertEquals("Hello", cached.wordLyrics.lines.get(0).text());
        assertEquals(0, offline.unisonCalls.get());
    }

    @Test
    public void wordSyncedLyricsWin() {
        FakeBackend backend = new FakeBackend();
        backend.unisonWords = new WordLyrics(Arrays.asList(
                new WordLyrics.Line(0L, 1000L, Arrays.asList(
                        new WordLyrics.Word(0L, 1000L, "Hello")))));
        backend.neteaseDoc = synced("NetEase");
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup("vid", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertNotNull(result.wordLyrics);
        assertNull(result.document);
    }

    @Test
    public void lyricsOvhIsLastPlainFallback() {
        FakeBackend backend = new FakeBackend();
        List<String> lines = new ArrayList<String>();
        lines.add("plain line");
        backend.lyricsOvhDoc = LyricsClient.Document.plain("lyrics.ovh", lines);
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup("vid", "Title", "Artist", null, true);
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertNotNull(result.document);
        assertEquals("lyrics.ovh", result.document.source);
        assertEquals(1, backend.lyricsOvhCalls.get());
    }

    @Test
    public void lrclibSyncedWinsWhenYtmFirstIsOff() {
        FakeBackend backend = new FakeBackend();
        List<String> plainLines = new ArrayList<String>();
        plainLines.add("plain");
        backend.ytmText = "plain";
        backend.lrclibDoc = synced("LRCLIB");
        LyricsService service = new LyricsService(
                new LyricsHealth(), backend, new FakeClock(), 1000L);

        LyricsService.Result result = service.lookup("vid", "Title", "Artist", null, false);
        assertEquals(LyricsService.Status.FOUND, result.status);
        assertTrue(result.document.isSynced());
        assertEquals("LRCLIB", result.document.source);
    }
}
