package com.ylight.app.sabr;

import java.io.ByteArrayOutputStream;

/** Minimal protobuf wire writer (subset used by SABR requests). */
final class ProtoWriter {

    private static final int WIRE_VARINT = 0;
    private static final int WIRE_LENGTH_DELIMITED = 2;
    private static final int WIRE_FIXED32 = 5;

    private final ByteArrayOutputStream out = new ByteArrayOutputStream(256);

    void reset() {
        out.reset();
    }

    void int32(int field, int value) {
        tag(field, WIRE_VARINT);
        varint(value);
    }

    void int64(int field, long value) {
        tag(field, WIRE_VARINT);
        varint(value);
    }

    void bool(int field, boolean value) {
        int32(field, value ? 1 : 0);
    }

    void float32(int field, float value) {
        tag(field, WIRE_FIXED32);
        int bits = Float.floatToRawIntBits(value);
        out.write(bits & 0xff);
        out.write((bits >>> 8) & 0xff);
        out.write((bits >>> 16) & 0xff);
        out.write((bits >>> 24) & 0xff);
    }

    void string(int field, String value) {
        bytes(field, value.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    void bytes(int field, byte[] value) {
        tag(field, WIRE_LENGTH_DELIMITED);
        varint(value.length);
        out.write(value, 0, value.length);
    }

    /** Length-delimited submessage built by {@code block}. */
    interface Block {
        void write(ProtoWriter writer);
    }

    void message(int field, Block block) {
        ProtoWriter child = new ProtoWriter();
        block.write(child);
        byte[] payload = child.toByteArray();
        tag(field, WIRE_LENGTH_DELIMITED);
        varint(payload.length);
        out.write(payload, 0, payload.length);
    }

    void packedInt32(int field, int[] values) {
        ProtoWriter child = new ProtoWriter();
        for (int value : values) {
            child.varint(value);
        }
        byte[] payload = child.toByteArray();
        tag(field, WIRE_LENGTH_DELIMITED);
        varint(payload.length);
        out.write(payload, 0, payload.length);
    }

    byte[] toByteArray() {
        return out.toByteArray();
    }

    private void tag(int field, int wireType) {
        varint(((long) field << 3) | wireType);
    }

    private void varint(long value) {
        while (true) {
            if ((value & ~0x7fL) == 0) {
                out.write((int) value);
                return;
            }
            out.write((int) ((value & 0x7f) | 0x80));
            value >>>= 7;
        }
    }
}
