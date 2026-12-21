package com.ylight.app.sabr;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class SabrSessionRecoveryTest {
    private static final String VIDEO = "test-video";
    private static final String ORIGINAL = "https://original.example/sabr";
    private static final String REFRESHED = "https://replacement.example/sabr?rn=99";
    private static final MediaType UMP = MediaType.parse("application/vnd.yt-ump");
    private static final byte[] FIRST = {10, 20};
    private static final byte[] NEXT = {30, 40};
    private static final byte[] COOKIE = {12, 13};
    private static final byte[] PENDING = protection(2);
    private static final byte[] OK = protection(1);

    @Test
    public void refreshesOnThirdMediaResponseAndContinuesAtTheSameByte() throws Exception {
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)));
        fixture.add(PENDING, PENDING, concat(PENDING, policy()));
        fixture.add(concat(OK, audio(1, 0, FIRST), audio(2, 2, NEXT)));
        SabrBootstrap replacement = bootstrap(REFRESHED, 111, true, (byte) 7);

        try (SabrSession session = fixture.open(true, token -> {
            assertNull(token);
            assertEquals(4, fixture.requests.size());
            return replacement;
        })) {
            assertRead(session, 0, FIRST);
            assertRead(session, 2, NEXT);
            assertRead(session, 0, FIRST);
        }

        Request continued = fixture.requests.get(4);
        assertEquals("replacement.example", continued.url().host());
        assertEquals(Arrays.asList("4"), continued.url().queryParameterValues("rn"));
        byte[] body = requestBody(continued);
        assertArrayEquals(replacement.videoPlaybackUstreamerConfig, message(body, 5));
        byte[] context = message(body, 19);
        assertArrayEquals(replacement.poToken, message(context, 2));
        assertArrayEquals(COOKIE, message(context, 3));
        assertEquals(1_000L, varint(message(body, 1), 28));
        assertEquals(1L, varint(message(body, 3), 5));
    }

    @Test
    public void doesNotCountTheInitRequest() throws Exception {
        Fixture fixture = new Fixture();
        fixture.add(PENDING, PENDING, PENDING, concat(OK, audio(1, 0, FIRST)));

        try (SabrSession session = fixture.open(true, token -> {
            throw new AssertionError("An init request must not count toward recovery");
        })) {
            assertRead(session, 0, FIRST);
        }
        assertEquals(4, fixture.requests.size());
    }

    @Test
    public void duplicateAudioAndAChangeOfStatusResetTheStreak() throws Exception {
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)));
        fixture.add(PENDING, PENDING, audio(1, 0, FIRST));
        fixture.add(PENDING, PENDING, OK);
        fixture.add(PENDING, PENDING, concat(OK, audio(2, 2, NEXT)));

        try (SabrSession session = fixture.open(true, token -> {
            throw new AssertionError("The pending streak should have reset");
        })) {
            assertRead(session, 0, FIRST);
            assertRead(session, 2, NEXT);
        }
    }

    @Test
    public void excludesStreamsWithoutKnownVodMetadata() throws Exception {
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)));
        fixture.add(PENDING, PENDING, PENDING, concat(OK, audio(2, 2, NEXT)));

        try (SabrSession session = fixture.open(false, token -> {
            throw new AssertionError("The trigger is scoped to known VOD");
        })) {
            assertRead(session, 0, FIRST);
            assertRead(session, 2, NEXT);
        }
    }

    @Test
    public void redirectAndIncompleteResponseDoNotCountAsMediaResponses() throws Exception {
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)), PENDING, PENDING);
        ProtoWriter redirect = new ProtoWriter();
        redirect.string(1, "https://redirect.example/sabr");
        fixture.add(part(UmpReader.SABR_REDIRECT, redirect.toByteArray()));
        fixture.add(new byte[]{UmpReader.STREAM_PROTECTION_STATUS, 2, 8});
        fixture.add(PENDING, concat(OK, audio(2, 2, NEXT)));

        try (SabrSession session = fixture.open(true, token -> {
            assertEquals(6, fixture.requests.size());
            return bootstrap(REFRESHED, 111, true, (byte) 7);
        })) {
            assertRead(session, 0, FIRST);
            IOException failure = assertThrows(IOException.class, () -> assertRead(session, 2, NEXT));
            assertEquals("Incomplete SABR response", failure.getMessage());
            assertRead(session, 2, NEXT);
        }
        assertEquals("redirect.example", fixture.requests.get(4).url().host());
    }

    @Test
    public void rejectsAnIncompatibleReplacementBeforeReadingIt() throws Exception {
        Fixture fixture = pendingAtFrontier();
        try (SabrSession session = fixture.open(true,
                token -> bootstrap(REFRESHED, 222, true, (byte) 7))) {
            assertRead(session, 0, FIRST);
            SabrSession.ContinuationException failure = assertThrows(
                    SabrSession.ContinuationException.class, () -> assertRead(session, 2, NEXT));
            assertTrue(failure.getMessage().contains("no compatible stream"));
        }
        assertEquals(4, fixture.requests.size());
    }

    @Test
    public void rejectsAByteGapInTheReplacement() throws Exception {
        Fixture fixture = pendingAtFrontier();
        fixture.add(concat(OK, audio(2, 3, NEXT)));
        try (SabrSession session = fixture.open(true,
                token -> bootstrap(REFRESHED, 111, true, (byte) 7))) {
            assertRead(session, 0, FIRST);
            SabrSession.ContinuationException failure = assertThrows(
                    SabrSession.ContinuationException.class, () -> assertRead(session, 2, NEXT));
            assertTrue(failure.getMessage().contains("could not continue at byte 2"));
        }
        assertEquals(5, fixture.requests.size());
    }

    @Test
    public void aSecondPendingStreakEndsTheSessionWithoutAnotherResolve() throws Exception {
        Fixture fixture = pendingAtFrontier();
        fixture.add(PENDING, PENDING, PENDING);
        AtomicInteger refreshes = new AtomicInteger();
        try (SabrSession session = fixture.open(true, token -> {
            refreshes.incrementAndGet();
            return bootstrap(REFRESHED, 111, true, (byte) 7);
        })) {
            assertRead(session, 0, FIRST);
            SabrSession.ContinuationException failure = assertThrows(
                    SabrSession.ContinuationException.class, () -> assertRead(session, 2, NEXT));
            assertSame(failure, assertThrows(SabrSession.ContinuationException.class,
                    () -> assertRead(session, 2, NEXT)));
        }
        assertEquals(1, refreshes.get());
        assertEquals(7, fixture.requests.size());
    }

    @Test
    public void redirectReasksUninitializedSoTheNewSessionSendsItsInitSegment()
            throws Exception {
        Fixture fixture = new Fixture();
        ProtoWriter redirect = new ProtoWriter();
        redirect.string(1, "https://redirect.example/sabr");
        byte[] init = {1, 2, 3, 4};
        fixture.add(part(UmpReader.SABR_REDIRECT, redirect.toByteArray()));
        fixture.add(concat(OK, initSegment(init), audio(1, init.length, FIRST)));

        try (SabrSession session = fixture.open(true, token -> {
            throw new AssertionError("A redirect is not a recovery refresh");
        })) {
            assertRead(session, 0, init);
            assertRead(session, init.length, FIRST);
        }
        assertEquals(2, fixture.requests.size());
        assertFalse("request after redirect must be uninitialized",
                hasField(requestBody(fixture.requests.get(1)), 2));
    }

    @Test
    public void readsPastTheReadaheadLimitWithoutAPlaybackClock() throws Exception {
        Fixture fixture = new Fixture();
        ProtoWriter shortWindow = new ProtoWriter();
        shortWindow.int64(1, 1);
        fixture.add(concat(OK, part(UmpReader.NEXT_REQUEST_POLICY, shortWindow.toByteArray()),
                audio(1, 0, FIRST)), audio(2, 2, NEXT));
        try (SabrSession session = fixture.open(null, true, token -> {
            throw new AssertionError("A healthy stream must not refresh");
        })) {
            assertRead(session, 0, FIRST);
            assertRead(session, 2, NEXT);
        }
        assertEquals(2, fixture.requests.size());
    }

    @Test
    public void aProtectionRefusalAfterRefreshDoesNotReopenTheSource() throws Exception {
        Fixture fixture = pendingAtFrontier();
        fixture.add(protection(3));
        try (SabrSession session = fixture.open(true,
                token -> bootstrap(REFRESHED, 111, true, (byte) 7))) {
            assertRead(session, 0, FIRST);
            SabrSession.ContinuationException failure = assertThrows(
                    SabrSession.ContinuationException.class, () -> assertRead(session, 2, NEXT));
            assertTrue(failure.getCause() instanceof SabrException);
            assertSame(failure, assertThrows(SabrSession.ContinuationException.class,
                    () -> assertRead(session, 2, NEXT)));
        }
        assertEquals(5, fixture.requests.size());
    }

    @Test
    public void closeDoesNotBlockOnReaderWaitingForEngineLock() throws Exception {
        final Object engineLock = new Object();
        final CountDownLatch inClock = new CountDownLatch(1);
        final CountDownLatch engineLockHeld = new CountDownLatch(1);
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)));
        final SabrSession session = fixture.open(new SabrSession.PlaybackClock() {
            @Override
            public long positionMs() {
                inClock.countDown();
                try {
                    assertTrue(engineLockHeld.await(2, TimeUnit.SECONDS));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return 0L;
                }
                synchronized (engineLock) {
                    return 0L;
                }
            }
        }, true, token -> {
            throw new AssertionError("A healthy stream must not refresh");
        });
        final int[] readResult = {Integer.MIN_VALUE};
        Thread reader = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    byte[] result = new byte[FIRST.length];
                    readResult[0] = session.read(0, result, 0, result.length);
                } catch (IOException e) {
                    readResult[0] = Integer.MIN_VALUE;
                }
            }
        }, "sabr-reader");
        reader.setDaemon(true);
        reader.start();
        assertTrue(inClock.await(2, TimeUnit.SECONDS));
        Thread closer = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (engineLock) {
                    engineLockHeld.countDown();
                    session.close();
                }
            }
        }, "sabr-closer");
        closer.setDaemon(true);
        closer.start();
        closer.join(2000);
        assertFalse("close() must not block on an in-flight read", closer.isAlive());
        reader.join(2000);
        assertFalse("reader must finish after close", reader.isAlive());
        assertEquals(-1, readResult[0]);
        session.close();
    }

    private static Fixture pendingAtFrontier() {
        Fixture fixture = new Fixture();
        fixture.add(concat(OK, audio(1, 0, FIRST)), PENDING, PENDING, PENDING);
        return fixture;
    }

    private static void assertRead(SabrSession session, long position, byte[] expected)
            throws IOException {
        byte[] result = new byte[expected.length];
        assertEquals(expected.length, session.read(position, result, 0, result.length));
        assertArrayEquals(expected, result);
    }

    private static final class Fixture {
        final ArrayDeque<byte[]> responses = new ArrayDeque<>();
        final List<Request> requests = new ArrayList<>();

        void add(byte[]... bodies) {
            responses.addAll(Arrays.asList(bodies));
        }

        SabrSession open(boolean knownVod, SabrSession.BootstrapRefresh refresher) {
            return open(() -> 0L, knownVod, refresher);
        }

        SabrSession open(SabrSession.PlaybackClock clock, boolean knownVod,
                         SabrSession.BootstrapRefresh refresher) {
            OkHttpClient client = SabrDownloader.sharedClient().newBuilder()
                    .addInterceptor(chain -> {
                        Request request = chain.request();
                        requests.add(request);
                        byte[] body = responses.poll();
                        if (body == null) {
                            throw new AssertionError("Unexpected SABR request");
                        }
                        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1)
                                .code(200).message("OK").body(ResponseBody.create(UMP, body)).build();
                    }).build();
            return new SabrSession(bootstrap(ORIGINAL, 111, knownVod, (byte) 6),
                    clock, refresher, client);
        }
    }

    private static SabrBootstrap bootstrap(String url, long modified, boolean knownVod, byte key) {
        return new SabrBootstrap(VIDEO, url, new byte[]{key}, 3, "test", null, null,
                new SabrBootstrap.FormatId(251, modified, null), null, 0,
                "audio", false, 128_000, 10_000, "audio/webm", "visitor", new byte[]{key},
                knownVod);
    }

    private static byte[] protection(int status) {
        ProtoWriter writer = new ProtoWriter();
        writer.int32(1, status);
        return part(UmpReader.STREAM_PROTECTION_STATUS, writer.toByteArray());
    }

    private static byte[] policy() {
        ProtoWriter writer = new ProtoWriter();
        writer.bytes(7, COOKIE);
        return part(UmpReader.NEXT_REQUEST_POLICY, writer.toByteArray());
    }

    private static byte[] initSegment(byte[] data) {
        ProtoWriter header = new ProtoWriter();
        header.int32(1, 10);
        header.string(2, VIDEO);
        header.int32(3, 251);
        header.int64(4, 111);
        header.int64(6, 0);
        header.bool(8, true);
        byte[] id = {10};
        return concat(part(UmpReader.MEDIA_HEADER, header.toByteArray()),
                part(UmpReader.MEDIA, concat(id, data)), part(UmpReader.MEDIA_END, id));
    }

    private static byte[] audio(int sequence, long start, byte[] data) {
        ProtoWriter header = new ProtoWriter();
        header.int32(1, sequence);
        header.string(2, VIDEO);
        header.int32(3, 251);
        header.int64(4, 111);
        header.int64(6, start);
        header.int32(9, sequence);
        header.int64(11, (sequence - 1) * 1_000L);
        header.int64(12, 1_000L);
        byte[] id = {(byte) sequence};
        return concat(part(UmpReader.MEDIA_HEADER, header.toByteArray()),
                part(UmpReader.MEDIA, concat(id, data)), part(UmpReader.MEDIA_END, id));
    }

    private static byte[] part(int type, byte[] payload) {
        assertTrue(type < 128 && payload.length < 128);
        return concat(new byte[]{(byte) type, (byte) payload.length}, payload);
    }

    private static byte[] concat(byte[]... parts) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (byte[] part : parts) {
            out.write(part, 0, part.length);
        }
        return out.toByteArray();
    }

    private static byte[] requestBody(Request request) throws IOException {
        Buffer buffer = new Buffer();
        request.body().writeTo(buffer);
        return buffer.readByteArray();
    }

    private static boolean hasField(byte[] body, int field) {
        ProtoReader reader = new ProtoReader(body);
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.fieldOf(tag) == field) {
                return true;
            }
            reader.skip(tag);
        }
        return false;
    }

    private static byte[] message(byte[] body, int field) {
        ProtoReader reader = new ProtoReader(body);
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.fieldOf(tag) == field) {
                return reader.bytes();
            }
            reader.skip(tag);
        }
        throw new AssertionError("Missing protobuf message " + field);
    }

    private static long varint(byte[] body, int field) {
        ProtoReader reader = new ProtoReader(body);
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.fieldOf(tag) == field) {
                return reader.varint();
            }
            reader.skip(tag);
        }
        throw new AssertionError("Missing protobuf number " + field);
    }
}
