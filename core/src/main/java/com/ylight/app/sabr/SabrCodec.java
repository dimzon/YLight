package com.ylight.app.sabr;

/**
 * SABR protobuf codec: builds VideoPlaybackAbrRequest bodies and decodes the
 * UMP part payloads. Field numbers mirror the InnerTubeX reference
 * implementation (GPL-3.0).
 */
final class SabrCodec {

    private static final int DISCARD_SENTINEL = Integer.MAX_VALUE;

    private SabrCodec() {
    }

    /** Decoded media header for one streamed segment. */
    static final class MediaHeader {
        int headerId;
        String videoId;
        int itag;
        long lastModified;
        String xtags;
        long startRange;
        int compressionAlgorithm;
        boolean isInitSegment;
        int sequenceNumber;
        long startMs;
        long durationMs;
        long contentLength;

        boolean matches(SabrBootstrap.FormatId format) {
            if (itag != format.itag) {
                return false;
            }
            if (format.lastModified != 0 && lastModified != format.lastModified) {
                return false;
            }
            return format.xtags == null || format.xtags.isEmpty()
                    || format.xtags.equals(xtags);
        }
    }

    static final class NextRequestPolicy {
        long targetAudioReadaheadMs;
        long maxTimeSinceLastRequestMs;
        long backoffTimeMs;
        long minAudioReadaheadMs;
        byte[] playbackCookie;
    }

    static final class FormatInitialization {
        int itag;
        long lastModified;
        int endSegmentNumber;
        long durationMs;
        boolean hasEndSegment;
    }

    static final class StreamProtection {
        int status;
        int maxRetries = -1;
    }

    static final class Context {
        final int type;
        final byte[] value;
        final boolean sendByDefault;

        Context(int type, byte[] value, boolean sendByDefault) {
            this.type = type;
            this.value = value;
            this.sendByDefault = sendByDefault;
        }
    }

    static Context decodeContextUpdate(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        int type = 0;
        byte[] value = null;
        boolean sendByDefault = false;
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 1:
                    type = (int) reader.varint();
                    break;
                case 3:
                    value = reader.bytes();
                    break;
                case 4:
                    sendByDefault = reader.bool();
                    break;
                default:
                    reader.skip(tag);
                    break;
            }
        }
        if (value == null || type == 0) {
            return null;
        }
        return new Context(type, value, sendByDefault);
    }

    // ---------------------------------------------------------------- request

    private static final byte[] EMPTY_BYTES = new byte[0];

    static byte[] encodeRequest(SabrBootstrap bootstrap, long playerTimeMs,
                                boolean initialized, byte[] playbackCookie,
                                byte[] poToken) {
        return encodeRequest(bootstrap, playerTimeMs, initialized, playbackCookie,
                poToken, -1, 0, 0, 0);
    }

    /**
     * @param bufferedEndSeq last downloaded sequence number, or -1 when no
     *                       media has been received yet (no buffered range is sent)
     */
    static byte[] encodeRequest(SabrBootstrap bootstrap, long playerTimeMs,
                                boolean initialized, byte[] playbackCookie,
                                byte[] poToken, int bufferedStartSeq,
                                int bufferedEndSeq, long bufferedStartMs,
                                long bufferedDurationMs) {
        return encodeRequest(bootstrap, playerTimeMs, initialized, playbackCookie,
                poToken, bufferedStartSeq, bufferedEndSeq, bufferedStartMs,
                bufferedDurationMs, null);
    }

    static byte[] encodeRequest(SabrBootstrap bootstrap, long playerTimeMs,
                                boolean initialized, byte[] playbackCookie,
                                byte[] poToken, int bufferedStartSeq,
                                int bufferedEndSeq, long bufferedStartMs,
                                long bufferedDurationMs,
                                final java.util.Collection<Context> contexts) {
        ProtoWriter writer = new ProtoWriter();

        // 1: clientAbrState
        writer.message(1, new ProtoWriter.Block() {
            @Override
            public void write(ProtoWriter w) {
                // SmartTube's audio init state: no sticky resolution, no
                // visibility; the bandwidth estimate names the audio bitrate.
                w.int32(22, 0); // clientViewportIsFlexible
                if (bootstrap.audioBitrate > 0) {
                    w.int64(23, bootstrap.audioBitrate);
                }
                w.int64(28, playerTimeMs);
                w.float32(35, 1.0f);
                w.int32(40, 1); // enabled track types: audio only
                w.bool(46, bootstrap.isDrc);
                w.int32(68, 0); // sabrForceMaxNetworkInterruptionDurationMs
                if (bootstrap.audioTrackId != null && !bootstrap.audioTrackId.isEmpty()) {
                    w.string(69, bootstrap.audioTrackId);
                }
            }
        });

        // 2 (repeated): selected formats. An audio-only session names the
        // audio format (once its init arrived) and nothing else: the
        // reference never mentions the video format there.
        if (initialized) {
            writeFormatId(writer, 2, bootstrap.audioFormat);
        }
        if (!bootstrap.audioOnly) {
            writeFormatId(writer, 2, bootstrap.videoFormat);
        }

        // 3: buffered audio range — tells the server what is already downloaded
        if (bufferedEndSeq >= 0) {
            final long startMs = bufferedStartMs;
            final long durationMs = bufferedDurationMs;
            final int startSeq = bufferedStartSeq;
            final int endSeq = bufferedEndSeq;
            writer.message(3, new ProtoWriter.Block() {
                @Override
                public void write(ProtoWriter w) {
                    w.message(1, new ProtoWriter.Block() {
                        @Override
                        public void write(ProtoWriter inner) {
                            writeFormatFields(inner, bootstrap.audioFormat);
                        }
                    });
                    if (startMs != 0) {
                        w.int64(2, startMs);
                    }
                    w.int64(3, durationMs);
                    w.int32(4, startSeq);
                    w.int32(5, endSeq);
                    w.message(6, new ProtoWriter.Block() {
                        @Override
                        public void write(ProtoWriter inner) {
                            inner.int64(1, startMs);
                            inner.int64(2, durationMs);
                            inner.int32(3, 1000);
                        }
                    });
                }
            });
        }

        // 3: discard range for the video format (sentinel values). Audio-only
        // sessions carry none: the reference has no video range at all.
        if (!bootstrap.audioOnly) {
            writer.message(3, new ProtoWriter.Block() {
                @Override
                public void write(ProtoWriter w) {
                    w.message(1, new ProtoWriter.Block() {
                        @Override
                        public void write(ProtoWriter inner) {
                            writeFormatFields(inner, bootstrap.videoFormat);
                        }
                    });
                    w.int64(3, DISCARD_SENTINEL);
                    w.int32(4, DISCARD_SENTINEL);
                    w.int32(5, DISCARD_SENTINEL);
                    w.message(6, new ProtoWriter.Block() {
                        @Override
                        public void write(ProtoWriter inner) {
                            // The reference always writes the start offset, even
                            // as 0: proto3 optional carries presence.
                            inner.int64(1, 0);
                            inner.int64(2, DISCARD_SENTINEL);
                            inner.int32(3, 1000);
                        }
                    });
                }
            });
        }

        // 5: ustreamer config
        writer.bytes(5, bootstrap.videoPlaybackUstreamerConfig);

        // 16: audio format, 17: video format (audio-only sessions name none)
        writeFormatId(writer, 16, bootstrap.audioFormat);
        if (!bootstrap.audioOnly) {
            writeFormatId(writer, 17, bootstrap.videoFormat);
        }

        // 19: streamer context
        writer.message(19, new ProtoWriter.Block() {
            @Override
            public void write(ProtoWriter w) {
                w.message(1, new ProtoWriter.Block() {
                    @Override
                    public void write(ProtoWriter inner) {
                        inner.int32(16, bootstrap.clientNameId);
                        inner.string(17, bootstrap.clientVersion);
                        // SmartTube's client info: macOS identity even on TV.
                        inner.string(18, "Macintosh");
                        inner.string(19, "10_15_7");
                    }
                });
                if (poToken != null && poToken.length > 0) {
                    w.bytes(2, poToken);
                }
                // Field 3 is always present: SmartTube sets it to an empty
                // ByteString before any policy arrives, and a streamer
                // context without it is treated as incomplete.
                w.bytes(3, playbackCookie != null ? playbackCookie : EMPTY_BYTES);
                if (contexts != null) {
                    for (final Context context : contexts) {
                        w.message(5, new ProtoWriter.Block() {
                            @Override
                            public void write(ProtoWriter inner) {
                                inner.int32(1, context.type);
                                inner.bytes(2, context.value);
                            }
                        });
                    }
                }
            }
        });

        return writer.toByteArray();
    }

    private static void writeFormatId(ProtoWriter writer, int field,
                                      final SabrBootstrap.FormatId format) {
        writer.message(field, new ProtoWriter.Block() {
            @Override
            public void write(ProtoWriter w) {
                writeFormatFields(w, format);
            }
        });
    }

    private static void writeFormatFields(ProtoWriter w, SabrBootstrap.FormatId format) {
        w.int32(1, format.itag);
        if (format.lastModified != 0) {
            w.int64(2, format.lastModified);
        }
        if (format.xtags != null && !format.xtags.isEmpty()) {
            w.string(3, format.xtags);
        }
    }

    // ---------------------------------------------------------------- decode

    /** Decodes a SABR redirect part: field 1 is the new streaming URL. */
    static String decodeRedirect(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        String url = null;
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.fieldOf(tag) == 1) {
                url = reader.string();
            } else {
                reader.skip(tag);
            }
        }
        return url;
    }

    /**
     * Decodes a ReloadPlayerResponse part:
     * field 1 ReloadPlaybackParams { field 1 token }.
     */
    static String decodeReloadToken(byte[] payload) {
        try {
            ProtoReader reader = new ProtoReader(payload);
            while (reader.hasRemaining()) {
                long tag = reader.readTag();
                if (ProtoReader.fieldOf(tag) == 1) {
                    ProtoReader params = new ProtoReader(reader.bytes());
                    while (params.hasRemaining()) {
                        long inner = params.readTag();
                        if (ProtoReader.fieldOf(inner) == 1) {
                            return params.string();
                        }
                        params.skip(inner);
                    }
                } else {
                    reader.skip(tag);
                }
            }
        } catch (RuntimeException ignored) {
        }
        return null;
    }

    static MediaHeader decodeMediaHeader(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        MediaHeader header = new MediaHeader();
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 1:
                    header.headerId = (int) reader.varint();
                    break;
                case 2:
                    header.videoId = reader.string();
                    break;
                case 3:
                    header.itag = (int) reader.varint();
                    break;
                case 4:
                    header.lastModified = reader.varint();
                    break;
                case 5:
                    header.xtags = reader.string();
                    break;
                case 6:
                    header.startRange = reader.varint();
                    break;
                case 7:
                    header.compressionAlgorithm = (int) reader.varint();
                    break;
                case 8:
                    header.isInitSegment = reader.bool();
                    break;
                case 9:
                    header.sequenceNumber = (int) reader.varint();
                    break;
                case 11:
                    header.startMs = reader.varint();
                    break;
                case 12:
                    header.durationMs = reader.varint();
                    break;
                case 13: {
                    ProtoReader sub = reader.slice();
                    while (sub.hasRemaining()) {
                        long subTag = sub.readTag();
                        switch (ProtoReader.fieldOf(subTag)) {
                            case 1:
                                header.itag = (int) sub.varint();
                                break;
                            case 2:
                                header.lastModified = sub.varint();
                                break;
                            case 3:
                                header.xtags = sub.string();
                                break;
                            default:
                                sub.skip(subTag);
                                break;
                        }
                    }
                    break;
                }
                case 14:
                    header.contentLength = reader.varint();
                    break;
                case 15: {
                    ProtoReader sub = reader.slice();
                    long startTicks = 0;
                    long durationTicks = 0;
                    long timescale = 0;
                    while (sub.hasRemaining()) {
                        long subTag = sub.readTag();
                        switch (ProtoReader.fieldOf(subTag)) {
                            case 1:
                                startTicks = sub.varint();
                                break;
                            case 2:
                                durationTicks = sub.varint();
                                break;
                            case 3:
                                timescale = (int) sub.varint();
                                break;
                            default:
                                sub.skip(subTag);
                                break;
                        }
                    }
                    if (timescale > 0) {
                        if (header.startMs == 0) {
                            header.startMs = ticksToMs(startTicks, timescale);
                        }
                        if (header.durationMs == 0) {
                            header.durationMs = ticksToMs(durationTicks, timescale);
                        }
                    }
                    break;
                }
                default:
                    reader.skip(tag);
                    break;
            }
        }
        if (header.itag <= 0) {
            throw new SabrException("SABR media header has no format id");
        }
        return header;
    }

    static NextRequestPolicy decodeNextRequestPolicy(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        NextRequestPolicy policy = new NextRequestPolicy();
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 1:
                    policy.targetAudioReadaheadMs = reader.varint();
                    break;
                case 3:
                    policy.maxTimeSinceLastRequestMs = reader.varint();
                    break;
                case 4:
                    policy.backoffTimeMs = reader.varint();
                    break;
                case 5:
                    policy.minAudioReadaheadMs = reader.varint();
                    break;
                case 7:
                    policy.playbackCookie = reader.bytes();
                    break;
                default:
                    reader.skip(tag);
                    break;
            }
        }
        return policy;
    }

    static FormatInitialization decodeFormatInitialization(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        FormatInitialization result = new FormatInitialization();
        long durationUnits = -1;
        long durationTimescale = -1;
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 2: {
                    ProtoReader sub = reader.slice();
                    while (sub.hasRemaining()) {
                        long subTag = sub.readTag();
                        switch (ProtoReader.fieldOf(subTag)) {
                            case 1:
                                result.itag = (int) sub.varint();
                                break;
                            case 2:
                                result.lastModified = sub.varint();
                                break;
                            default:
                                sub.skip(subTag);
                                break;
                        }
                    }
                    break;
                }
                case 4:
                    result.endSegmentNumber = (int) reader.varint();
                    result.hasEndSegment = true;
                    break;
                case 9:
                    durationUnits = reader.varint();
                    break;
                case 10:
                    durationTimescale = (int) reader.varint();
                    break;
                default:
                    reader.skip(tag);
                    break;
            }
        }
        if (durationUnits >= 0 && durationTimescale > 0) {
            result.durationMs = ticksToMs(durationUnits, durationTimescale);
        }
        return result;
    }

    static String decodeErrorText(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        String type = null;
        int code = 0;
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 1:
                    type = reader.string();
                    break;
                case 2:
                    code = (int) reader.varint();
                    break;
                default:
                    reader.skip(tag);
                    break;
            }
        }
        return (type != null ? type : "unknown") + " (" + code + ")";
    }

    static StreamProtection decodeStreamProtection(byte[] payload) {
        ProtoReader reader = new ProtoReader(payload);
        StreamProtection protection = new StreamProtection();
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            switch (ProtoReader.fieldOf(tag)) {
                case 1:
                    protection.status = (int) reader.varint();
                    break;
                case 2:
                    protection.maxRetries = (int) reader.varint();
                    break;
                default:
                    reader.skip(tag);
                    break;
            }
        }
        return protection;
    }

    private static long ticksToMs(long ticks, long timescale) {
        long whole = ticks / timescale;
        long fraction = ticks % timescale;
        return whole * 1000L + fraction * 1000L / timescale;
    }
}
