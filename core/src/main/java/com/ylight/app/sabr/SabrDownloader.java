package com.ylight.app.sabr;

import com.ylight.app.core.YLog;

import com.ylight.app.innertube.InnerTube;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Buffers a complete audio track from a SABR (UMP) session into a local
 * file: init segment first, then media segments in order. The resulting file
 * is a regular fMP4/WebM stream — playable by Media3 extractors and usable
 * as the offline cache without any transcoding.
 */
public final class SabrDownloader {

    private static final String TAG = "SabrDownloader";

    private static final int MAX_REQUESTS = 2_000;
    private static final int MAX_REQUESTS_WITHOUT_PROGRESS = 30;
    private static final int MAX_SEGMENT_BYTES = 8 * 1024 * 1024;

    private SabrDownloader() {
    }

    private static volatile OkHttpClient sabrClient;

    /**
     * Dedicated client for UMP sessions. Forces HTTP/1.1: the googlevideo
     * SABR frontends park HTTP/2 requests without a response, while the same
     * request over HTTP/1.1 answers immediately (verified with a reference
     * implementation against the same proxy).
     */
    static OkHttpClient sharedClient() {
        if (sabrClient == null) {
            synchronized (SabrDownloader.class) {
                if (sabrClient == null) {
                    sabrClient = InnerTube.plainClient().newBuilder()
                            .protocols(java.util.Collections.singletonList(
                                    okhttp3.Protocol.HTTP_1_1))
                            .build();
                }
            }
        }
        return sabrClient;
    }

    /**
     * Downloads the whole track. {@code target} is replaced atomically.
     * Blocking; call from a worker thread.
     */
    /** Reads a failed UMP response and renders its parts for diagnostics. */
    private static String readErrorDetail(Response response) {
        try {
            ResponseBody body = response.body();
            if (body == null) {
                return "";
            }
            byte[] bytes = body.bytes();
            if (bytes.length == 0) {
                return "";
            }
            StringBuilder detail = new StringBuilder();
            detail.append("(").append(bytes.length).append("B)");
            String contentType = response.header("Content-Type", "");
            if (contentType != null && contentType.startsWith("application/vnd.yt-ump")) {
                UmpReader reader = new UmpReader();
                for (UmpReader.Part part : reader.feed(bytes, 0, bytes.length)) {
                    detail.append(" part").append(part.type).append("[")
                            .append(part.payload.length).append("B");
                    if (part.type == UmpReader.SABR_ERROR && part.payload.length > 0) {
                        detail.append(" ").append(new String(part.payload,
                                java.nio.charset.StandardCharsets.UTF_8));
                    }
                    detail.append("]");
                }
            } else {
                detail.append(" ").append(new String(bytes,
                        java.nio.charset.StandardCharsets.UTF_8));
            }
            if (detail.length() > 400) {
                detail.setLength(400);
            }
            return detail.toString();
        } catch (IOException e) {
            return "body unreadable: " + e;
        }
    }

    private static String truncateUrl(String url) {
        int query = url.indexOf('?');
        return query < 0 ? url : url.substring(0, query) + "?..."
                + (url.length() - query) + " chars";
    }

    /** Probe aid: dumps the first SABR request for replay diagnostics. */
    private static void dumpProbeRequest(Request request) {
        String dir = System.getProperty("sabr.debugDumpDir");
        if (dir == null) {
            return;
        }
        try {
            java.nio.file.Path path = java.nio.file.Paths.get(dir);
            java.nio.file.Files.createDirectories(path);
            java.nio.file.Files.write(path.resolve("url.txt"),
                    request.url().toString().getBytes("UTF-8"));
            java.nio.file.Files.write(path.resolve("headers.txt"),
                    request.headers().toString().getBytes("UTF-8"));
            okio.Buffer buffer = new okio.Buffer();
            request.body().writeTo(buffer);
            java.nio.file.Files.write(path.resolve("body.bin"), buffer.readByteArray());
        } catch (Exception e) {
            YLog.w(TAG, "probe dump failed: " + e);
        }
    }

    public static File download(SabrBootstrap bootstrap, File target) throws IOException {
        File part = new File(target.getPath() + ".part");
        OkHttpClient client = sharedClient();

        String url = bootstrap.serverAbrStreamingUrl;
        byte[] playbackCookie = null;
        boolean initialized = false;
        int lastSequence = -1;
        int firstSequence = -1;
        long lastEndMs = 0;
        int endSegment = -1;
        boolean endOfTrack = false;
        int requests = 1;
        final String potParam = bootstrap.poToken != null && bootstrap.poToken.length > 0
                ? java.util.Base64.getUrlEncoder().withoutPadding()
                        .encodeToString(bootstrap.poToken)
                : null;
        int requestsWithoutProgress = 0;
        boolean success = false;
        long backoffMs = 0;
        final java.util.Map<Integer, SabrCodec.Context> contexts =
                new java.util.LinkedHashMap<Integer, SabrCodec.Context>();

        FileOutputStream out = null;
        try {
            out = new FileOutputStream(part);
            UmpReader ump = new UmpReader();

            while (!endOfTrack && requests < MAX_REQUESTS) {
                boolean reachedEnd = endSegment >= 0 ? lastSequence >= endSegment
                        : bootstrap.durationMs > 0 && lastEndMs >= bootstrap.durationMs - 500;
                if (reachedEnd && lastSequence >= 0) {
                    break;
                }
                if (requestsWithoutProgress >= MAX_REQUESTS_WITHOUT_PROGRESS) {
                    throw new SabrException("SABR stalled without progress");
                }

                long requestPlayerTimeMs = initialized ? lastEndMs : 0;
                byte[] body = SabrCodec.encodeRequest(
                        bootstrap, requestPlayerTimeMs, initialized, playbackCookie, bootstrap.poToken,
                        firstSequence, lastSequence, 0, lastEndMs, contexts.values());
                String requestUrl = withRequestNumber(url, requests);
                if (potParam != null && requestUrl.indexOf("pot=") < 0) {
                    // SmartTube appends the session PoToken to the streaming
                    // URL itself (unpadded base64url); the URL is rewritten
                    // through its query parser so the param survives later
                    // rn/cver edits. Without it the front end refuses (403).
                    int rn = requestUrl.lastIndexOf("&rn=");
                    requestUrl = rn < 0
                            ? requestUrl + "&pot=" + potParam
                            : requestUrl.substring(0, rn) + "&pot=" + potParam
                            + requestUrl.substring(rn);
                }
                requests++;

                Request.Builder requestBuilder = new Request.Builder()
                        .url(requestUrl)
                        .post(RequestBody.create(
                                MediaType.parse("application/x-protobuf"), body))
                        .header("Accept", "application/vnd.yt-ump")
                        .header("Accept-Encoding", "identity")
                        .header("Content-Type", "application/x-protobuf");
                if (bootstrap.userAgent != null) {
                    requestBuilder.header("User-Agent", bootstrap.userAgent);
                }
                if (bootstrap.visitorData != null && !bootstrap.visitorData.isEmpty()) {
                    requestBuilder.header("X-Goog-Visitor-Id", bootstrap.visitorData);
                }
                if (bootstrap.origin != null) {
                    requestBuilder.header("Origin", bootstrap.origin);
                    requestBuilder.header("Referer", bootstrap.origin + "/");
                }
                Request request = requestBuilder.build();

                YLog.d(TAG, "sabr request #" + requests + " -> "
                        + truncateUrl(request.url().toString()) + " body="
                        + body.length + "B");
                if (requests <= 3) {
                    YLog.d(TAG, "sabr url full #" + requests + ": " + request.url());
                    YLog.d(TAG, "sabr headers: ua="
                            + (bootstrap.userAgent == null ? "none" : "set")
                            + " visitor=" + (bootstrap.visitorData == null ? "none" : "set")
                            + " pot=" + (bootstrap.poToken == null ? 0 : bootstrap.poToken.length)
                            + "B client=" + bootstrap.clientNameId + " ver="
                            + bootstrap.clientVersion);
                    YLog.d(TAG, "sabr body b64 #" + requests + ": "
                            + java.util.Base64.getEncoder().encodeToString(body));
                }
                dumpProbeRequest(request);

                int sequenceBefore = lastSequence;
                Response response = client.newCall(request).execute();
                YLog.d(TAG, "sabr response #" + requests + " <- " + response.code()
                        + " " + response.header("Content-Type") + " len="
                        + response.header("Content-Length")
                        + " encoding=" + response.header("Content-Encoding"));
                try {
                    if (!response.isSuccessful()) {
                        // A 403 here is the server refusing this session
                        // outright (attestation not accepted). Retrying it in
                        // a tight loop only burns the account's egress
                        // reputation, so fail fast and let the caller fall
                        // back to another source.
                        String detail = readErrorDetail(response);
                        throw new IOException("SABR HTTP " + response.code()
                                + (detail.isEmpty() ? "" : ": " + detail));
                    }
                    String contentType = response.header("Content-Type", "");
                    if (contentType != null && !contentType.isEmpty()
                            && !contentType.startsWith("application/vnd.yt-ump")) {
                        YLog.w(TAG, "unexpected content-type: " + contentType);
                    }

                    ResponseBody responseBody = response.body();
                    if (responseBody == null) {
                        throw new IOException("SABR response has no body");
                    }
                    InputStream in = responseBody.byteStream();
                    byte[] chunk = new byte[32 * 1024];
                    int read;
                    List<UmpReader.Part> parts;

                    // Per-response state.
                    final java.util.Map<Integer, PendingSegment> pending =
                            new java.util.HashMap<Integer, PendingSegment>();
                    final java.util.Map<Integer, Integer> partHistogram =
                            new java.util.TreeMap<Integer, Integer>();
                    boolean stopReading = false;

                    while (!stopReading && (read = in.read(chunk)) != -1) {
                        parts = ump.feed(chunk, 0, read);
                        for (UmpReader.Part umpPart : parts) {
                            Integer seen = partHistogram.get(umpPart.type);
                            partHistogram.put(umpPart.type, seen == null ? 1 : seen + 1);
                            switch (umpPart.type) {
                                case UmpReader.MEDIA_HEADER: {
                                    SabrCodec.MediaHeader header =
                                            SabrCodec.decodeMediaHeader(umpPart.payload);
                                    PendingSegment segment = new PendingSegment(header);
                                    segment.selected = header.matches(bootstrap.audioFormat)
                                            && (header.videoId == null
                                            || header.videoId.equals(bootstrap.videoId));
                                    pending.put(header.headerId, segment);
                                    break;
                                }
                                case UmpReader.MEDIA: {
                                    if (umpPart.payload.length < 1) {
                                        throw new SabrException("Empty UMP MEDIA part");
                                    }
                                    int headerId = umpPart.payload[0] & 0xff;
                                    PendingSegment segment = pending.get(headerId);
                                    if (segment == null) {
                                        throw new SabrException(
                                                "UMP MEDIA refers to unknown header " + headerId);
                                    }
                                    int payloadLen = umpPart.payload.length - 1;
                                    if (payloadLen > 0) {
                                        segment.append(umpPart.payload, 1, payloadLen);
                                    }
                                    break;
                                }
                                case UmpReader.MEDIA_END: {
                                    if (umpPart.payload.length < 1) {
                                        throw new SabrException("Empty UMP MEDIA_END part");
                                    }
                                    int headerId = umpPart.payload[0] & 0xff;
                                    PendingSegment segment = pending.remove(headerId);
                                    if (segment == null) {
                                        throw new SabrException(
                                                "UMP MEDIA_END refers to unknown header " + headerId);
                                    }
                                    if (segment.selected) {
                                        SabrCodec.MediaHeader header = segment.header;
                                        if (header.isInitSegment) {
                                            // Init segment is written once, before media bytes.
                                            if (lastSequence < 0) {
                                                out.write(segment.bytes.toByteArray());
                                            }
                                        } else if (header.sequenceNumber > lastSequence) {
                                            out.write(segment.bytes.toByteArray());
                                            if (firstSequence < 0) {
                                                firstSequence = header.sequenceNumber;
                                            }
                                            lastSequence = header.sequenceNumber;
                                            long endMs = header.startMs + header.durationMs;
                                            if (endMs > lastEndMs) {
                                                lastEndMs = endMs;
                                            }
                                            YLog.d(TAG, "segment stored: seq="
                                                    + header.sequenceNumber + " bytes="
                                                    + segment.bytes.size() + " posMs="
                                                    + header.startMs);
                                        } else {
                                            YLog.d(TAG, "segment duplicate/skipped: seq="
                                                    + header.sequenceNumber
                                                    + " lastSeq=" + lastSequence);
                                        }
                                    } else {
                                        YLog.d(TAG, "segment not selected: seq="
                                                + segment.header.sequenceNumber
                                                + " itag=" + segment.header.itag);
                                    }
                                    break;
                                }
                                case UmpReader.FORMAT_INITIALIZATION_METADATA: {
                                    SabrCodec.FormatInitialization init =
                                            SabrCodec.decodeFormatInitialization(umpPart.payload);
                                    // Only the selected audio profile matters here.
                                    boolean audioProfile = init.itag == bootstrap.audioFormat.itag
                                            && (init.lastModified == 0
                                            || init.lastModified == bootstrap.audioFormat.lastModified);
                                    if (audioProfile && init.hasEndSegment) {
                                        endSegment = init.endSegmentNumber;
                                    }
                                    break;
                                }
                                case UmpReader.NEXT_REQUEST_POLICY: {
                                    SabrCodec.NextRequestPolicy policy =
                                            SabrCodec.decodeNextRequestPolicy(umpPart.payload);
                                    if (policy.playbackCookie != null) {
                                        playbackCookie = policy.playbackCookie;
                                    }
                                    backoffMs = policy.backoffTimeMs;
                                    YLog.d(TAG, "policy: readahead=" + policy.targetAudioReadaheadMs
                                            + " minReadahead=" + policy.minAudioReadaheadMs
                                            + " backoff=" + policy.backoffTimeMs
                                            + " maxSinceLast=" + policy.maxTimeSinceLastRequestMs
                                            + " cookie=" + (policy.playbackCookie != null
                                            ? policy.playbackCookie.length : 0));
                                    break;
                                }
                                case UmpReader.SABR_REDIRECT: {
                                    String redirect = SabrCodec.decodeRedirect(umpPart.payload);
                                    if (redirect != null && !redirect.isEmpty()) {
                                        url = redirect;
                                    }
                                    break;
                                }
                                case UmpReader.SABR_ERROR: {
                                    throw new SabrException("SABR error "
                                            + SabrCodec.decodeErrorText(umpPart.payload));
                                }
                                case UmpReader.STREAM_PROTECTION_STATUS: {
                                    SabrCodec.StreamProtection protection =
                                            SabrCodec.decodeStreamProtection(umpPart.payload);
                                    YLog.i(TAG, "protection status=" + protection.status
                                            + " maxRetries=" + protection.maxRetries);
                                    if (protection.status >= 3) {
                                        throw new SabrException(
                                                "SABR attestation required (status "
                                                        + protection.status + ")");
                                    }
                                    break;
                                }
                                case UmpReader.SABR_CONTEXT_UPDATE: {
                                    SabrCodec.Context context =
                                            SabrCodec.decodeContextUpdate(umpPart.payload);
                                    if (context != null) {
                                        contexts.put(context.type, context);
                                    }
                                    break;
                                }
                                case UmpReader.END_OF_TRACK: {
                                    endOfTrack = true;
                                    stopReading = true;
                                    break;
                                }
                                default:
                                    break; // reload policy, unknown parts
                            }
                            if (stopReading) {
                                break;
                            }
                        }
                        if (stopReading) {
                            break;
                        }
                    }

                    initialized = true;
                    if (lastSequence > sequenceBefore) {
                        requestsWithoutProgress = 0;
                        backoffMs = 0;
                    } else {
                        requestsWithoutProgress++;
                        if (backoffMs > 0) {
                            // The server paces continuations: honour its backoff
                            // before hammering the session again.
                            try {
                                Thread.sleep(backoffMs);
                            } catch (InterruptedException e) {
                                Thread.currentThread().interrupt();
                                throw new SabrException("interrupted in SABR backoff");
                            }
                        }
                    }
                    YLog.i(TAG, "SABR request " + requests
                            + " done: lastSeq=" + lastSequence + " endMs=" + lastEndMs
                            + " endSegment=" + endSegment + " eot=" + endOfTrack
                            + " parts=" + partHistogram
                            + " ctx=" + contexts.size());
                } finally {
                    response.close();
                }
            }
            if (lastSequence < 0) {
                throw new SabrException("SABR session produced no media segments");
            }
            success = true;
            return target;
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ignored) {
                    // Handled by the success branch below.
                }
            }
            if (!success) {
                //noinspection ResultOfMethodCallIgnored
                part.delete();
            } else {
                if (target.exists() && !target.delete()) {
                    YLog.w(TAG, "cannot replace " + target);
                }
                if (!part.renameTo(target)) {
                    //noinspection ResultOfMethodCallIgnored
                    part.delete();
                    throw new SabrException("Cannot finalize " + target);
                }
            }
        }
    }

    private static final class PendingSegment {
        final SabrCodec.MediaHeader header;
        boolean selected;
        java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();

        PendingSegment(SabrCodec.MediaHeader header) {
            this.header = header;
        }

        void append(byte[] data, int offset, int length) {
            if (bytes.size() + length > MAX_SEGMENT_BYTES) {
                throw new SabrException("SABR segment too large");
            }
            bytes.write(data, offset, length);
        }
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
}
