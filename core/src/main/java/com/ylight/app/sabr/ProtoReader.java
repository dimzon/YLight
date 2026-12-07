package com.ylight.app.sabr;

/** Minimal protobuf wire reader (subset used by SABR responses). */
final class ProtoReader {

    static final int WIRE_VARINT = 0;
    static final int WIRE_FIXED64 = 1;
    static final int WIRE_LENGTH_DELIMITED = 2;
    static final int WIRE_FIXED32 = 5;

    private final byte[] data;
    private final int limit;
    private int position;

    ProtoReader(byte[] data) {
        this(data, 0, data.length);
    }

    ProtoReader(byte[] data, int from, int limit) {
        this.data = data;
        this.position = from;
        this.limit = limit;
    }

    boolean hasRemaining() {
        return position < limit;
    }

    int position() {
        return position;
    }

    long readTag() {
        return varint();
    }

    static int fieldOf(long tag) {
        return (int) (tag >>> 3);
    }

    static int wireTypeOf(long tag) {
        return (int) (tag & 7);
    }

    long varint() {
        long result = 0;
        int shift = 0;
        for (int i = 0; i < 10; i++) {
            if (position >= limit) {
                throw new SabrException("Truncated protobuf varint");
            }
            int b = data[position++] & 0xff;
            result |= (long) (b & 0x7f) << shift;
            if ((b & 0x80) == 0) {
                return result;
            }
            shift += 7;
        }
        throw new SabrException("Protobuf varint too long");
    }

    boolean bool() {
        return varint() != 0;
    }

    byte[] bytes() {
        int length = readLength();
        int end = position + length;
        if (end > limit) {
            throw new SabrException("Truncated protobuf field");
        }
        byte[] result = new byte[length];
        System.arraycopy(data, position, result, 0, length);
        position = end;
        return result;
    }

    ProtoReader slice() {
        int length = readLength();
        int end = position + length;
        if (end > limit) {
            throw new SabrException("Truncated protobuf field");
        }
        ProtoReader sub = new ProtoReader(data, position, end);
        position = end;
        return sub;
    }

    String string() {
        int length = readLength();
        int end = position + length;
        if (end > limit) {
            throw new SabrException("Truncated protobuf field");
        }
        String value = new String(data, position, length,
                java.nio.charset.StandardCharsets.UTF_8);
        position = end;
        return value;
    }

    void skip(long tag) {
        switch (wireTypeOf(tag)) {
            case WIRE_VARINT:
                varint();
                break;
            case WIRE_FIXED64:
                advance(8);
                break;
            case WIRE_LENGTH_DELIMITED:
                advance(readLength());
                break;
            case WIRE_FIXED32:
                advance(4);
                break;
            default:
                throw new SabrException("Unsupported protobuf wire type " + wireTypeOf(tag));
        }
    }

    private int readLength() {
        long length = varint();
        if (length < 0 || length > Integer.MAX_VALUE) {
            throw new SabrException("Invalid protobuf length " + length);
        }
        return (int) length;
    }

    private void advance(int count) {
        int end = position + count;
        if (end < position || end > limit) {
            throw new SabrException("Truncated protobuf field");
        }
        position = end;
    }
}
