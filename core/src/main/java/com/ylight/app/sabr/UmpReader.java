package com.ylight.app.sabr;

import java.util.ArrayList;
import java.util.List;

/**
 * Incremental reader for YouTube's UMP framing: a stream of
 * varint(type), varint(size), payload parts. This variant buffers a whole
 * part before emitting it (media segments are ≤ a few hundred KB).
 */
final class UmpReader {

    static final int MEDIA_HEADER = 20;
    static final int MEDIA = 21;
    static final int MEDIA_END = 22;
    static final int NEXT_REQUEST_POLICY = 35;
    /** Redirect to a new SABR URL (sabr_redirect.proto, field 1). */
    static final int SABR_REDIRECT = 43;
    static final int FORMAT_INITIALIZATION_METADATA = 42;
    static final int SABR_ERROR = 44;
    static final int RELOAD_PLAYER_RESPONSE = 46;
    static final int SABR_CONTEXT_UPDATE = 57;
    static final int STREAM_PROTECTION_STATUS = 58;
    static final int END_OF_TRACK = 62;

    private static final int MAX_PART_SIZE = 16 * 1024 * 1024;

    private byte[] buffer = new byte[16 * 1024];
    private int start;
    private int end;

    void reset() {
        start = 0;
        end = 0;
        if (buffer.length > 256 * 1024) {
            buffer = new byte[16 * 1024];
        }
    }

    boolean hasPartialPart() {
        return start != end;
    }

    /** Complete UMP part. */
    static final class Part {
        final int type;
        final byte[] payload;

        Part(int type, byte[] payload) {
            this.type = type;
            this.payload = payload;
        }
    }

    /** Feeds a chunk of the response body; returns complete parts. */
    List<Part> feed(byte[] chunk, int offset, int length) {
        append(chunk, offset, length);
        List<Part> parts = new ArrayList<Part>();
        while (true) {
            // Need at least one varint for the type.
            long packedType = readVarint(start, end);
            if (packedType < 0) {
                break;
            }
            int type = (int) packedType;
            int typeNext = varintNext(packedType);
            long packedSize = readVarint(typeNext, end);
            if (packedSize < 0) {
                break;
            }
            int size = (int) packedSize;
            int sizeNext = varintNext(packedSize);
            if (size < 0 || size > MAX_PART_SIZE) {
                throw new SabrException("UMP part too large: " + size);
            }
            if (sizeNext + size > end) {
                break; // wait for the rest
            }
            byte[] payload = new byte[size];
            System.arraycopy(buffer, sizeNext, payload, 0, size);
            start = sizeNext + size;
            parts.add(new Part(type, payload));
        }
        if (start == end) {
            start = 0;
            end = 0;
        }
        return parts;
    }

    private void append(byte[] chunk, int offset, int length) {
        if (length <= 0) {
            return;
        }
        int pending = end - start;
        int required = pending + length;
        if (buffer.length - end < length) {
            if (start > 0 && buffer.length >= required) {
                System.arraycopy(buffer, start, buffer, 0, pending);
            } else {
                int capacity = Math.max(required, buffer.length * 2);
                byte[] expanded = new byte[capacity];
                System.arraycopy(buffer, start, expanded, 0, pending);
                buffer = expanded;
            }
            start = 0;
            end = pending;
        }
        System.arraycopy(chunk, offset, buffer, end, length);
        end += length;
    }

    /**
     * Reads an UMP varint; returns (nextOffset << 32) | value, or -1 when
     * more bytes are needed.
     */
    private long readVarint(int from, int to) {
        int available = to - from;
        if (available <= 0) {
            return -1;
        }
        int first = buffer[from] & 0xff;
        int byteLength;
        if (first < 0x80) {
            byteLength = 1;
        } else if (first < 0xc0) {
            byteLength = 2;
        } else if (first < 0xe0) {
            byteLength = 3;
        } else if (first < 0xf0) {
            byteLength = 4;
        } else {
            byteLength = 5;
        }
        if (available < byteLength) {
            return -1;
        }
        long value;
        switch (byteLength) {
            case 1:
                value = first;
                break;
            case 2:
                value = (first & 0x3f) + 64L * (buffer[from + 1] & 0xff);
                break;
            case 3:
                value = (first & 0x1f)
                        + 32L * ((buffer[from + 1] & 0xff) + 256L * (buffer[from + 2] & 0xff));
                break;
            case 4:
                value = (first & 0x0f)
                        + 16L * ((buffer[from + 1] & 0xff)
                        + 256L * ((buffer[from + 2] & 0xff) + 256L * (buffer[from + 3] & 0xff)));
                break;
            default:
                value = (buffer[from + 1] & 0xff)
                        + 256L * ((buffer[from + 2] & 0xff)
                        + 256L * ((buffer[from + 3] & 0xff) + 256L * (buffer[from + 4] & 0xff)));
                break;
        }
        if (value > Integer.MAX_VALUE) {
            throw new SabrException("UMP varint exceeds int range");
        }
        return ((long) (from + byteLength) << 32) | value;
    }

    private static int varintNext(long packed) {
        return (int) (packed >>> 32);
    }
}
