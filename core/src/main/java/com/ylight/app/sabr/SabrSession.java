package com.ylight.app.sabr;

import com.ylight.app.core.YLog;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.TreeMap;

import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Playback-driven SABR streaming session for one track.
 *
 * YouTube's UMP server keeps roughly a readahead window (~60 s) ahead of the
 * playback position it is told about, so the client must request segments
 * around the position actually being consumed. This session buffers received
 * byte ranges (keyed by their absolute startRange) and issues a new request
 * whenever the reader needs bytes that are not buffered yet.
 */
public final class SabrSession implements AutoCloseable {

    private static final String TAG = "SabrSession";
    private static final int MAX_STALLED_REQUESTS = 60;
    private static final int ATTESTATION_PENDING = 2;
    private static final int MAX_PENDING_RESPONSES_WITHOUT_MEDIA = 3;
    /** After this many fruitless rotations, let the player reopen the source. */
    private static final int MAX_ROTATIONS = 8;
    private static final long STALL_RETRY_DELAY_MS = 500;
    /** Fallback readahead window until the server policy arrives. */
    private static final long DEFAULT_TARGET_READAHEAD_MS = 60_000;
    /* RAM pre-cache: keep the SABR session busy while playback consumes the
     * buffer. The server closes an idle session after ~60 s; with short
     * segments the buffer fills to 60 s and a playback-paced client would sit
     * idle until the buffer drains, losing the window. Fetching ahead into RAM
     * keeps the session alive and removes that stall. */
    private static final long PREFETCH_MAX_MS = 30L * 60_000;
    private static final long PREFETCH_MAX_BYTES = 64L * 1024 * 1024;
    private static final long PREFETCH_RETRY_MS = 500;
    /** Debug switch: RAM prefetch is off while the SABR window issue is chased. */
    public static boolean PREFETCH_ENABLED = false;

    /** Current playback position in media milliseconds (0 when not playing yet). */
    public interface PlaybackClock {
        long positionMs();
    }

    /** Resolves a replacement source. A non-null token is supplied by the server. */
    public interface BootstrapRefresh {
        SabrBootstrap refresh(String reloadToken) throws IOException;
    }

    /** The current byte stream cannot be continued safely. */
    public static final class ContinuationException extends IOException {
        private ContinuationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /** One buffered byte range of the virtual stream. */
    private static final class Chunk {
        final long start;
        final byte[] data;

        Chunk(long start, byte[] data) {
            this.start = start;
            this.data = data;
        }

        long end() {
            return start + data.length;
        }
    }

    /** Timeline entry: segment byte range to media time mapping. */
    private static final class SegmentInfo {
        final long startRange;
        final long endRange;
        final long startMs;
        final long durationMs;

        SegmentInfo(long startRange, long endRange, long startMs, long durationMs) {
            this.startRange = startRange;
            this.endRange = endRange;
            this.startMs = startMs;
            this.durationMs = durationMs;
        }
    }

    private SabrBootstrap bootstrap;
    private final OkHttpClient client;
    private final PlaybackClock clock;
    private final BootstrapRefresh refresher;
    private final boolean knownVod;
    private long targetReadaheadMs = DEFAULT_TARGET_READAHEAD_MS;
    private long staleBackoffMs = STALL_RETRY_DELAY_MS;
    private long lastProgressPlaybackMs;
    private int rotations;
    private int lastProtectionStatus = -1;
    private int pendingResponsesWithoutMedia;
    private boolean pendingRecoveryAttempted;
    private boolean verifyContinuation;
    private ContinuationException continuationFailure;
    /** Media time where a rotated session must resume; -1 = derive from bytes. */
    private long resumeMs = -1;
    /** Server's ReloadPlayerResponse token; the player request must carry it. */
    private String reloadToken;
    /** Per-session request counter for the rn= query parameter. */
    private int requestNumber;

    private final ArrayList<Chunk> chunks = new ArrayList<Chunk>();
    private final ArrayList<SegmentInfo> segments = new ArrayList<SegmentInfo>();
    private final TreeMap<Integer, SabrCodec.Context> contexts =
            new TreeMap<Integer, SabrCodec.Context>();

    private String url;
    private byte[] playbackCookie;
    private boolean initialized;
    private int firstSequence = -1;
    private int lastSequence = -1;
    private int endSequence = -1;
    private long lastEndMs;
    private boolean endOfTrack;
    private volatile boolean closed;
    private volatile Call activeCall;
    private int stalledRequests;
    private final UmpReader ump = new UmpReader();
    private Thread prefetcher;

    public SabrSession(SabrBootstrap bootstrap, PlaybackClock clock, BootstrapRefresh refresher) {
        this(bootstrap, clock, refresher, SabrDownloader.sharedClient());
    }

    SabrSession(SabrBootstrap bootstrap, PlaybackClock clock, BootstrapRefresh refresher,
                OkHttpClient client) {
        this.bootstrap = bootstrap;
        this.client = client;
        this.url = bootstrap.serverAbrStreamingUrl;
        this.clock = clock;
        this.refresher = refresher;
        this.knownVod = bootstrap.knownVod;
        if (PREFETCH_ENABLED) {
            prefetcher = new Thread(new Runnable() {
                @Override
                public void run() {
                    prefetchLoop();
                }
            }, "SabrPrefetch");
            prefetcher.setDaemon(true);
            prefetcher.start();
        }
    }

    private long playbackMs() {
        long value = clock != null ? clock.positionMs() : 0;
        return Math.max(0, Math.min(bootstrap.durationMs, value));
    }

    @Override
    public void close() {
        // Do not wait for an in-flight read(): it may hold this monitor while
        // waiting on the playback clock (which takes the engine lock), and the
        // engine closes old sources while holding that lock.
        closed = true;
        Call call = activeCall;
        if (call != null) {
            call.cancel();
        }
        Thread prefetcherThread = prefetcher;
        if (prefetcherThread != null) {
            prefetcherThread.interrupt();
        }
    }

    synchronized long bufferedStart() {
        return chunks.isEmpty() ? 0 : chunks.get(0).start;
    }

    synchronized long bufferedEnd() {
        return chunks.isEmpty() ? 0 : chunks.get(chunks.size() - 1).end();
    }

    boolean isClosed() {
        return closed;
    }

    /**
     * Returns up to {@code length} bytes at absolute stream {@code position},
     * requesting more data from the server when needed. Returns -1 at the
     * end of the stream.
     */
    public synchronized int read(long position, byte[] buffer, int offset, int length)
            throws IOException {
        if (length == 0) {
            return 0;
        }
        int loopGuard = 0;
        int pacingSleeps = 0;
        while (true) {
            if (closed) {
                return -1;
            }
            Chunk chunk = findChunk(position);
            if (chunk != null) {
                int inChunk = (int) (position - chunk.start);
                int available = chunk.data.length - inChunk;
                int toCopy = Math.min(length, available);
                System.arraycopy(chunk.data, inChunk, buffer, offset, toCopy);
                return toCopy;
            }
            if (continuationFailure != null) {
                throw continuationFailure;
            }
            if (isAtEnd(position)) {
                if (verifyContinuation && lastEndMs < bootstrap.durationMs - 500) {
                    throw failContinuation("SABR replacement ended before the track finished", null);
                }
                return -1;
            }
            // The server keeps a readahead window ahead of the buffer frontier.
            // While we are too far ahead of actual playback, wait for it.
            // Bounded: if playback is itself starved (position stuck at 0,
            // e.g. a missing chunk), waiting never ends - after a few seconds
            // of pacing, fetch anyway so progress/stall handling can act.
            long playback = playbackMs();
            if (closed) {
                return -1;
            }
            long bufferedAhead = lastEndMs - playback;
            if (clock != null && lastSequence >= 0 && bufferedAhead >= targetReadaheadMs
                    && pacingSleeps < 20) {
                pacingSleeps++;
                try {
                    Thread.sleep(STALL_RETRY_DELAY_MS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Interrupted while pacing SABR", e);
                }
                if (++loopGuard > 8192) {
                    throw new IOException("SABR pacing made no progress");
                }
                continue;
            }
            long requestMs = lastSequence >= 0 ? lastEndMs
                    : (resumeMs >= 0 ? resumeMs : estimateMs(position));
            boolean progress = fetchMoreLocked(requestMs);
            if (!progress) {
                stalledRequests++;
                long nowPlayback = playbackMs();
                if (!pendingRecoveryAttempted && pendingResponsesWithoutMedia == 0
                        && stalledRequests >= 6
                        && nowPlayback - lastProgressPlaybackMs >= 3_000) {
                    if (rotations >= MAX_ROTATIONS) {
                        throw new IOException("SABR window expired after "
                                + rotations + " rotations at " + nowPlayback + "ms");
                    }
                    rotateStreamLocked();
                    stalledRequests = 0;
                    rotations++;
                    YLog.i(TAG, "stream session rotated #" + rotations
                            + " at playback " + nowPlayback + "ms");
                    continue;
                }
                if (stalledRequests > MAX_STALLED_REQUESTS) {
                    String message = "SABR streaming stalled at byte " + position;
                    if (pendingRecoveryAttempted) {
                        throw failContinuation(message, null);
                    }
                    throw new IOException(message);
                }
                try {
                    Thread.sleep(Math.max(STALL_RETRY_DELAY_MS, staleBackoffMs));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IOException("Interrupted while waiting for SABR data", e);
                }
                if (++loopGuard > 8192) {
                    throw new IOException("SABR read made no progress at byte " + position);
                }
                continue;
            }
            stalledRequests = 0;
            rotations = 0;
            pacingSleeps = 0;
            resumeMs = -1;
            lastProgressPlaybackMs = playbackMs();
            if (++loopGuard > 64) {
                throw new IOException("SABR read made no progress at byte " + position);
            }
        }
    }

    private boolean isAtEnd(long position) {
        if (endOfTrack) {
            return position >= bufferedEnd();
        }
        return endSequence >= 0 && lastSequence >= endSequence && position >= bufferedEnd();
    }

    private Chunk findChunk(long position) {
        int low = 0;
        int high = chunks.size() - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            Chunk chunk = chunks.get(mid);
            if (position < chunk.start) {
                high = mid - 1;
            } else if (position >= chunk.end()) {
                low = mid + 1;
            } else {
                return chunk;
            }
        }
        return null;
    }

    /** Maps an absolute byte offset to a media time estimate. */
    /**
     * Fetches the rest of the track into the RAM chunk list ahead of
     * playback. Requests are issued back-to-back with a short pause, so the
     * server stream window never idles out (maxIdle ~60 s). The loop stops at
     * the end of the track or at a RAM cap.
     */
    private void prefetchLoop() {
        while (!closed) {
            synchronized (this) {
                if (closed || continuationFailure != null) {
                    return;
                }
                long duration = bootstrap.durationMs;
                long endMs = lastEndMs;
                long bytes = bufferedEnd() - bufferedStart();
                boolean complete = duration > 0 && endMs >= duration - 500;
                if (complete || endMs >= PREFETCH_MAX_MS || bytes >= PREFETCH_MAX_BYTES) {
                    try {
                        wait(1000);
                    } catch (InterruptedException e) {
                        return;
                    }
                    continue;
                }
                long requestMs = lastSequence >= 0 ? lastEndMs
                        : (resumeMs >= 0 ? resumeMs : 0);
                try {
                    boolean progress = fetchMoreLocked(requestMs);
                    if (progress) {
                        stalledRequests = 0;
                        continue;
                    }
                    stalledRequests++;
                    if (!pendingRecoveryAttempted && pendingResponsesWithoutMedia == 0
                            && stalledRequests >= 3 && rotations < MAX_ROTATIONS) {
                        rotateStreamLocked();
                        rotations++;
                        stalledRequests = 0;
                        YLog.i(TAG, "prefetch rotation #" + rotations
                                + " at " + lastEndMs + "ms");
                        continue;
                    }
                } catch (IOException e) {
                    YLog.w(TAG, "prefetch request failed: " + e);
                }
            }
            try {
                Thread.sleep(PREFETCH_RETRY_MS);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private long estimateMs(long position) {
        if (!segments.isEmpty()) {
            SegmentInfo best = null;
            for (SegmentInfo segment : segments) {
                if (position >= segment.startRange && position < segment.endRange) {
                    best = segment;
                }
            }
            if (best == null) {
                SegmentInfo last = segments.get(segments.size() - 1);
                // The buffer frontier sits exactly on last.endRange; without
                // the equality a new stream session would be requested from
                // the first segment again and rotate forever at the window
                // boundary (60 s for 10-second segments).
                if (position >= last.endRange) {
                    long perByte = last.durationMs;
                    long bytes = Math.max(1, last.endRange - last.startRange);
                    return last.startMs + (position - last.startRange) * perByte / bytes;
                }
                SegmentInfo first = segments.get(0);
                if (position < first.startRange && first.startRange > 0) {
                    long bytes = Math.max(1, first.endRange - first.startRange);
                    long ms = first.startMs - (first.startRange - position) * first.durationMs / bytes;
                    return Math.max(0, ms);
                }
                best = segments.get(0);
            }
            long bytes = Math.max(1, best.endRange - best.startRange);
            long ms = best.startMs + (position - best.startRange) * best.durationMs / bytes;
            return Math.max(0, Math.min(bootstrap.durationMs, ms));
        }
        if (bootstrap.durationMs > 0) {
            return 0; // no mapping yet: start from the beginning
        }
        return 0;
    }

    private long lastBufferedMsLocked() {
        if (lastSequence >= 0 && lastEndMs > 0) {
            return lastEndMs;
        }
        return 0;
    }

    private boolean fetchMoreLocked(long requestMs) throws IOException {
        final boolean progress;
        try {
            progress = requestMoreLocked(requestMs);
        } catch (ContinuationException e) {
            throw e;
        } catch (IOException | SabrException e) {
            if (pendingRecoveryAttempted || verifyContinuation) {
                throw failContinuation("SABR replacement request failed", e);
            }
            throw e;
        }
        if (reloadToken != null) {
            String token = reloadToken;
            reloadToken = null;
            try {
                if (refreshBootstrapLocked(token)) {
                    return true;
                }
            } catch (IOException e) {
                YLog.w(TAG, "SABR reload failed: " + e.getClass().getSimpleName());
            }
            return progress;
        }
        if (pendingResponsesWithoutMedia < MAX_PENDING_RESPONSES_WITHOUT_MEDIA) {
            return progress;
        }
        if (pendingRecoveryAttempted) {
            throw failContinuation("SABR attestation still pending after source refresh", null);
        }
        pendingRecoveryAttempted = true;
        final boolean refreshed;
        try {
            refreshed = refreshBootstrapLocked(null);
        } catch (IOException e) {
            throw failContinuation("SABR source refresh failed", e);
        }
        if (!refreshed) {
            throw failContinuation("SABR source refresh returned no compatible stream", null);
        }
        YLog.i(TAG, "SABR source refreshed after three pending responses without media");
        return true;
    }

    /** Applies a complete replacement while retaining the established byte layout. */
    private boolean refreshBootstrapLocked(String token) throws IOException {
        if (refresher == null) {
            return false;
        }
        SabrBootstrap fresh = refresher.refresh(token);
        if (!isCompatible(fresh)) {
            return false;
        }
        if (Thread.currentThread().isInterrupted()) {
            throw new IOException("Interrupted while refreshing SABR");
        }
        bootstrap = fresh;
        url = fresh.serverAbrStreamingUrl;
        lastProtectionStatus = -1;
        pendingResponsesWithoutMedia = 0;
        verifyContinuation = !chunks.isEmpty();
        return true;
    }

    private boolean isCompatible(SabrBootstrap fresh) {
        if (fresh == null || !Objects.equals(bootstrap.videoId, fresh.videoId)
                || bootstrap.clientNameId != fresh.clientNameId
                || !Objects.equals(bootstrap.clientVersion, fresh.clientVersion)
                || bootstrap.audioOnly != fresh.audioOnly || bootstrap.isDrc != fresh.isDrc
                || !Objects.equals(bootstrap.audioTrackId, fresh.audioTrackId)
                || !Objects.equals(bootstrap.mimeType, fresh.mimeType)
                || (bootstrap.durationMs > 0 && fresh.durationMs > 0
                    && bootstrap.durationMs != fresh.durationMs)
                || fresh.videoPlaybackUstreamerConfig == null
                || fresh.videoPlaybackUstreamerConfig.length == 0) {
            return false;
        }
        SabrBootstrap.FormatId current = bootstrap.audioFormat;
        SabrBootstrap.FormatId next = fresh.audioFormat;
        if (current == null || next == null || current.lastModified == 0
                || current.itag != next.itag || current.lastModified != next.lastModified
                || !Objects.equals(current.xtags, next.xtags)) {
            return false;
        }
        HttpUrl address = fresh.serverAbrStreamingUrl != null
                ? HttpUrl.parse(fresh.serverAbrStreamingUrl) : null;
        return address != null && address.isHttps();
    }

    private ContinuationException failContinuation(String message, Throwable cause) {
        continuationFailure = new ContinuationException(message, cause);
        return continuationFailure;
    }

    private void rotateStreamLocked() {
        resumeMs = lastEndMs > 0 ? lastEndMs : -1;
        requestNumber = 0;
        try {
            if (refreshBootstrapLocked(null)) {
                YLog.i(TAG, "stream bootstrap renewed, resume at " + resumeMs + "ms");
                return;
            }
        } catch (IOException e) {
            YLog.w(TAG, "SABR rotation refresh failed: " + e.getClass().getSimpleName());
        }
        initialized = false;
        firstSequence = -1;
        lastSequence = -1;
        endSequence = -1;
        playbackCookie = null;
        lastProtectionStatus = -1;
        pendingResponsesWithoutMedia = 0;
    }

    /** Issues one SABR request around {@code requestMs}; true if media arrived. */
    private boolean requestMoreLocked(long requestMs) throws IOException {
        boolean mediaRequest = initialized;
        byte[] body = SabrCodec.encodeRequest(
                bootstrap, requestMs, initialized, playbackCookie, bootstrap.poToken,
                firstSequence, lastSequence, 0, lastBufferedMsLocked(),
                contexts.values());
        YLog.d(TAG, "req init=" + initialized + " first=" + firstSequence
                + " last=" + lastSequence + " end=" + endSequence
                + " t=" + requestMs + " buffered=" + lastBufferedMsLocked());
        HttpUrl address = HttpUrl.parse(url);
        if (address == null || !address.isHttps()) {
            throw new IOException("Invalid SABR stream URL");
        }
        HttpUrl.Builder requestUrl = address.newBuilder();
        if (bootstrap.poToken != null && bootstrap.poToken.length > 0
                && address.queryParameter("pot") == null) {
            requestUrl.addQueryParameter("pot", java.util.Base64.getUrlEncoder()
                    .withoutPadding().encodeToString(bootstrap.poToken));
        }
        requestUrl.setQueryParameter("rn", Integer.toString(requestNumber++));
        Request.Builder requestBuilder = new Request.Builder()
                .url(requestUrl.build())
                .post(RequestBody.create(MediaType.parse("application/x-protobuf"), body))
                .header("Accept", "application/vnd.yt-ump")
                .header("Accept-Encoding", "identity")
                .header("Content-Type", "application/x-protobuf");
        if (bootstrap.userAgent != null) {
            requestBuilder.header("User-Agent", bootstrap.userAgent);
        }
        // The reference sends only Accept, Content-Type and User-Agent;
        // the extra identity headers are a debug option (see SabrDownloader).
        if (SabrDownloader.SABR_EXTRA_HEADERS) {
            if (bootstrap.visitorData != null && !bootstrap.visitorData.isEmpty()) {
                requestBuilder.header("X-Goog-Visitor-Id", bootstrap.visitorData);
            }
            if (bootstrap.origin != null) {
                requestBuilder.header("Origin", bootstrap.origin);
                requestBuilder.header("Referer", bootstrap.origin + "/");
            }
        }

        int sequenceBefore = lastSequence;
        boolean mediaArrived = false;
        boolean hasAudioMedia = false;
        boolean controlResponse = false;
        boolean redirected = false;
        final TreeMap<Integer, PendingSegment> pending = new TreeMap<Integer, PendingSegment>();

        ump.reset();
        if (closed) {
            throw new IOException("SABR session closed");
        }
        Call call = client.newCall(requestBuilder.build());
        activeCall = call;
        if (closed) {
            call.cancel();
            activeCall = null;
            throw new IOException("SABR session closed");
        }
        try (Response response = call.execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("SABR HTTP " + response.code());
            }
            ResponseBody responseBody = response.body();
            if (responseBody == null) {
                throw new IOException("SABR response has no body");
            }
            InputStream in = responseBody.byteStream();
            byte[] chunk = new byte[16 * 1024];
            int read;
            boolean stop = false;
            while (!stop && !closed && (read = in.read(chunk)) != -1) {
                for (UmpReader.Part part : ump.feed(chunk, 0, read)) {
                    if (part.type != UmpReader.MEDIA_HEADER
                            && part.type != UmpReader.MEDIA
                            && part.type != UmpReader.MEDIA_END
                            && part.type != UmpReader.NEXT_REQUEST_POLICY) {
                        YLog.i(TAG, "ump part type=" + part.type
                                + " size=" + part.payload.length);
                    }
                    switch (part.type) {
                        case UmpReader.MEDIA_HEADER: {
                            SabrCodec.MediaHeader header =
                                    SabrCodec.decodeMediaHeader(part.payload);
                            PendingSegment segment = new PendingSegment(header);
                            segment.selected = header.matches(bootstrap.audioFormat)
                                    && (header.videoId == null
                                    || header.videoId.equals(bootstrap.videoId));
                            pending.put(header.headerId, segment);
                            break;
                        }
                        case UmpReader.MEDIA: {
                            if (part.payload.length < 1) {
                                throw new SabrException("Empty UMP MEDIA part");
                            }
                            int headerId = part.payload[0] & 0xff;
                            PendingSegment segment = pending.get(headerId);
                            if (segment == null) {
                                throw new SabrException("MEDIA for unknown header " + headerId);
                            }
                            segment.append(part.payload, 1, part.payload.length - 1);
                            break;
                        }
                        case UmpReader.MEDIA_END: {
                            if (part.payload.length < 1) {
                                throw new SabrException("Empty UMP MEDIA_END part");
                            }
                            int headerId = part.payload[0] & 0xff;
                            PendingSegment segment = pending.remove(headerId);
                            if (segment == null) {
                                throw new SabrException("MEDIA_END for unknown header " + headerId);
                            }
                            if (segment.selected && segment.bytes.size() > 0) {
                                hasAudioMedia |= !segment.header.isInitSegment;
                                mediaArrived |= storeSegmentLocked(segment);
                            }
                            break;
                        }
                        case UmpReader.FORMAT_INITIALIZATION_METADATA: {
                            SabrCodec.FormatInitialization init =
                                    SabrCodec.decodeFormatInitialization(part.payload);
                            boolean audioProfile = init.itag == bootstrap.audioFormat.itag
                                    && (init.lastModified == 0
                                    || init.lastModified == bootstrap.audioFormat.lastModified);
                            if (audioProfile && init.hasEndSegment) {
                                endSequence = init.endSegmentNumber;
                            }
                            break;
                        }
                        case UmpReader.SABR_REDIRECT: {
                            controlResponse = true;
                            String redirect = SabrCodec.decodeRedirect(part.payload);
                            if (redirect != null && !redirect.isEmpty()) {
                                url = redirect;
                                requestNumber = 0;
                                // The new server session starts a fresh stream:
                                // re-ask uninitialized so its init segment arrives.
                                initialized = false;
                                redirected = true;
                                YLog.i(TAG, "SABR redirect to a new stream URL");
                            }
                            break;
                        }
                        case UmpReader.NEXT_REQUEST_POLICY: {
                            SabrCodec.NextRequestPolicy policy =
                                    SabrCodec.decodeNextRequestPolicy(part.payload);
                            if (policy.playbackCookie != null) {
                                playbackCookie = policy.playbackCookie;
                            }
                            if (policy.targetAudioReadaheadMs > 0) {
                                if (policy.targetAudioReadaheadMs != targetReadaheadMs) {
                                    YLog.i(TAG, "policy target=" + policy.targetAudioReadaheadMs
                                            + "ms maxIdle=" + policy.maxTimeSinceLastRequestMs
                                            + "ms backoff=" + policy.backoffTimeMs + "ms");
                                }
                                targetReadaheadMs = policy.targetAudioReadaheadMs;
                            }
                            if (policy.backoffTimeMs > 0 && policy.backoffTimeMs < 5000) {
                                staleBackoffMs = policy.backoffTimeMs;
                            }
                            break;
                        }
                        case UmpReader.RELOAD_PLAYER_RESPONSE: {
                            controlResponse = true;
                            String token = SabrCodec.decodeReloadToken(part.payload);
                            if (token != null && !token.isEmpty()) {
                                reloadToken = token;
                                YLog.i(TAG, "server asked to reload the player response");
                            }
                            break;
                        }
                        case UmpReader.SABR_ERROR: {
                            throw new SabrException("SABR error "
                                    + SabrCodec.decodeErrorText(part.payload));
                        }
                        case UmpReader.STREAM_PROTECTION_STATUS: {
                            SabrCodec.StreamProtection protection =
                                    SabrCodec.decodeStreamProtection(part.payload);
                            if (protection.status != lastProtectionStatus) {
                                YLog.i(TAG, "protection status=" + protection.status
                                        + " maxRetries=" + protection.maxRetries);
                                lastProtectionStatus = protection.status;
                            }
                            if (protection.status != ATTESTATION_PENDING) {
                                pendingResponsesWithoutMedia = 0;
                            }
                            if (protection.status >= 3) {
                                throw new SabrException("SABR attestation required");
                            }
                            break;
                        }
                        case UmpReader.SABR_CONTEXT_UPDATE: {
                            SabrCodec.Context context =
                                    SabrCodec.decodeContextUpdate(part.payload);
                            if (context != null) {
                                contexts.put(context.type, context);
                            }
                            break;
                        }
                        case UmpReader.END_OF_TRACK: {
                            endOfTrack = true;
                            stop = true;
                            break;
                        }
                        default:
                            break;
                    }
                    if (stop) {
                        break;
                    }
                }
            }
            if (closed) {
                throw new IOException("SABR session closed");
            }
            if (!stop && (ump.hasPartialPart() || !pending.isEmpty())) {
                if (hasAudioMedia) {
                    pendingResponsesWithoutMedia = 0;
                }
                throw new IOException("Incomplete SABR response");
            }
            if (hasAudioMedia || lastProtectionStatus != ATTESTATION_PENDING) {
                pendingResponsesWithoutMedia = 0;
            } else if (knownVod && mediaRequest && !stop && !controlResponse
                    && (endSequence < 0 || lastSequence < endSequence)) {
                pendingResponsesWithoutMedia++;
            }
            if (!redirected) {
                initialized = true;
            }
            if (lastSequence > sequenceBefore) {
                YLog.i(TAG, "requested@" + requestMs + "ms -> seq " + lastSequence
                        + " (" + (mediaArrived ? "media" : "no media") + ")");
            } else {
                YLog.d(TAG, "requested@" + requestMs + "ms -> no new segments");
            }
            return mediaArrived || lastSequence > sequenceBefore;
        } finally {
            if (activeCall == call) {
                activeCall = null;
            }
        }
    }

    /** Stores one finalized media segment into the byte buffer; dedupes by sequence. */
    private boolean storeSegmentLocked(PendingSegment segment) throws IOException {
        SabrCodec.MediaHeader header = segment.header;
        if (verifyContinuation && !checkContinuationLocked(segment)) {
            return false;
        }
        if (header.isInitSegment) {
            if (findChunk(header.startRange) == null && header.startRange == 0
                    && (chunks.isEmpty() || chunks.get(0).start > 0)) {
                insertChunk(0, segment.bytes.toByteArray());
                return true;
            }
            return false;
        }
        if (header.sequenceNumber <= lastSequence && lastSequence >= 0) {
            return false; // already buffered
        }
        byte[] bytes = segment.bytes.toByteArray();
        long start = header.startRange;
        long end = start + bytes.length;
        for (Chunk existing : chunks) {
            if (existing.start == start) {
                return false;
            }
        }
        insertChunk(start, bytes);
        segments.add(new SegmentInfo(start, end, header.startMs, header.durationMs));
        if (firstSequence < 0) {
            firstSequence = header.sequenceNumber;
        }
        if (header.sequenceNumber > lastSequence) {
            lastSequence = header.sequenceNumber;
        }
        long segmentEndMs = header.startMs + header.durationMs;
        if (segmentEndMs > lastEndMs) {
            lastEndMs = segmentEndMs;
        }
        return true;
    }

    /** Accepts the next byte range or an exact replay of bytes already buffered. */
    private boolean checkContinuationLocked(PendingSegment segment) throws ContinuationException {
        SabrCodec.MediaHeader header = segment.header;
        long start = header.startRange;
        Chunk existing = findChunk(start);
        if (existing != null) {
            if (existing.start == start && Arrays.equals(existing.data, segment.bytes.toByteArray())) {
                return false;
            }
            throw failContinuation("SABR replacement changed buffered bytes at " + start, null);
        }
        if (header.isInitSegment || start != bufferedEnd()
                || start > Long.MAX_VALUE - segment.bytes.size()
                || (lastSequence >= 0 && header.sequenceNumber <= lastSequence)) {
            throw failContinuation("SABR replacement could not continue at byte " + bufferedEnd(), null);
        }
        return true;
    }

    private void insertChunk(long start, byte[] data) {
        if (data.length == 0) {
            return;
        }
        int index = 0;
        while (index < chunks.size() && chunks.get(index).start < start) {
            index++;
        }
        chunks.add(index, new Chunk(start, data));
    }

    private static final class PendingSegment {
        final SabrCodec.MediaHeader header;
        boolean selected;
        final java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();

        PendingSegment(SabrCodec.MediaHeader header) {
            this.header = header;
        }

        void append(byte[] data, int offset, int length) {
            if (bytes.size() + length > 16 * 1024 * 1024) {
                throw new SabrException("SABR segment too large");
            }
            bytes.write(data, offset, length);
        }
    }
}
