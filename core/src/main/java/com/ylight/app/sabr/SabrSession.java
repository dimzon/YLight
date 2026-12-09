package com.ylight.app.sabr;

import com.ylight.app.core.YLog;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.TreeMap;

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
public final class SabrSession {

    private static final String TAG = "SabrSession";
    private static final int MAX_STALLED_REQUESTS = 60;
    private static final long STALL_RETRY_DELAY_MS = 500;
    /** Fallback readahead window until the server policy arrives. */
    private static final long DEFAULT_TARGET_READAHEAD_MS = 60_000;

    /** Current playback position in media milliseconds (0 when not playing yet). */
    public interface PlaybackClock {
        long positionMs();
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

    private final SabrBootstrap bootstrap;
    private final OkHttpClient client;
    private final PlaybackClock clock;
    private long targetReadaheadMs = DEFAULT_TARGET_READAHEAD_MS;
    private long staleBackoffMs = STALL_RETRY_DELAY_MS;
    private long lastProgressPlaybackMs;
    private int rotations;
    private int lastProtectionStatus = -1;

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
    private boolean closed;
    private int stalledRequests;
    private final UmpReader ump = new UmpReader();

    SabrSession(SabrBootstrap bootstrap, PlaybackClock clock) {
        this.bootstrap = bootstrap;
        this.client = SabrDownloader.sharedClient();
        this.url = bootstrap.serverAbrStreamingUrl;
        this.clock = clock;
    }

    private long playbackMs() {
        long value = clock != null ? clock.positionMs() : 0;
        return Math.max(0, Math.min(bootstrap.durationMs, value));
    }

    synchronized void close() {
        closed = true;
        chunks.clear();
        segments.clear();
    }

    synchronized long bufferedStart() {
        return chunks.isEmpty() ? 0 : chunks.get(0).start;
    }

    synchronized long bufferedEnd() {
        return chunks.isEmpty() ? 0 : chunks.get(chunks.size() - 1).end();
    }

    synchronized boolean isClosed() {
        return closed;
    }

    /**
     * Returns up to {@code length} bytes at absolute stream {@code position},
     * requesting more data from the server when needed. Returns -1 at the
     * end of the stream.
     */
    synchronized int read(long position, byte[] buffer, int offset, int length)
            throws IOException {
        int loopGuard = 0;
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
            if (isAtEnd(position)) {
                return -1;
            }
            // The server keeps a readahead window ahead of the buffer frontier.
            // While we are too far ahead of actual playback, wait for it.
            long playback = playbackMs();
            long bufferedAhead = lastEndMs - playback;
            if (lastSequence >= 0 && bufferedAhead >= targetReadaheadMs) {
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
            long requestMs = lastSequence >= 0 ? lastEndMs : estimateMs(position);
            boolean progress = requestMoreLocked(requestMs);
            if (!progress) {
                // Policy-only responses mean the server withheld media for this
                // session (attestation window). If playback advanced since the
                // last success, start a fresh stream session: every fresh
                // session receives a new media window.
                stalledRequests++;
                long nowPlayback = playbackMs();
                if (stalledRequests >= 6
                        && nowPlayback - lastProgressPlaybackMs >= 3_000) {
                    rotateStreamLocked();
                    stalledRequests = 0;
                    rotations++;
                    YLog.i(TAG, "stream session rotated #" + rotations
                            + " at playback " + nowPlayback + "ms");
                    continue;
                }
                if (stalledRequests > MAX_STALLED_REQUESTS) {
                    throw new IOException("SABR streaming stalled at byte " + position);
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
                if (position > last.endRange) {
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

    /**
     * Starts a fresh protocol stream session while keeping the buffered bytes:
     * the next request carries no buffered ranges, so the server treats it as
     * a new playback session with its own media window.
     */
    private void rotateStreamLocked() {
        initialized = false;
        firstSequence = -1;
        lastSequence = -1;
        endSequence = -1;
        ump.reset();
    }

    /** Issues one SABR request around {@code requestMs}; true if media arrived. */
    private boolean requestMoreLocked(long requestMs) throws IOException {
        byte[] body = SabrCodec.encodeRequest(
                bootstrap, requestMs, initialized, playbackCookie, bootstrap.poToken,
                firstSequence, lastSequence, 0, lastBufferedMsLocked(),
                contexts.values());
        String requestUrl = withRequestNumber(url, lastSequence + 1);
        Request.Builder requestBuilder = new Request.Builder()
                .url(requestUrl)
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
        final TreeMap<Integer, PendingSegment> pending = new TreeMap<Integer, PendingSegment>();

        Response response = client.newCall(requestBuilder.build()).execute();
        try {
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
            while (!stop && (read = in.read(chunk)) != -1) {
                for (UmpReader.Part part : ump.feed(chunk, 0, read)) {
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
                            if (segment.selected && storeSegmentLocked(segment)) {
                                mediaArrived = true;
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
                        case UmpReader.SABR_REDIRECT: {
                            String redirect = SabrCodec.decodeRedirect(part.payload);
                            if (redirect != null && !redirect.isEmpty()) {
                                url = redirect;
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
            initialized = true;
            if (lastSequence > sequenceBefore) {
                YLog.i(TAG, "requested@" + requestMs + "ms -> seq " + lastSequence
                        + " (" + (mediaArrived ? "media" : "no media") + ")");
            } else {
                YLog.d(TAG, "requested@" + requestMs + "ms -> no new segments");
            }
            return mediaArrived || lastSequence > sequenceBefore;
        } finally {
            response.close();
        }
    }

    /** Stores one finalized media segment into the byte buffer; dedupes by sequence. */
    private boolean storeSegmentLocked(PendingSegment segment) {
        SabrCodec.MediaHeader header = segment.header;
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

    private static String withRequestNumber(String url, int requestNumber) {
        int fragment = url.indexOf('#');
        if (fragment < 0) {
            fragment = url.length();
        }
        int query = url.indexOf('?');
        String separator = query < 0 || query >= fragment ? "?" : "&";
        return url.substring(0, fragment) + separator + "rn=" + requestNumber
                + url.substring(fragment);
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
