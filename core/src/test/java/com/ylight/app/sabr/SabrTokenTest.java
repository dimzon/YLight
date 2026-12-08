package com.ylight.app.sabr;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class SabrTokenTest {

    private static SabrBootstrap bootstrap(byte[] poToken) {
        return new SabrBootstrap(
                "vid123", "https://rr1.googlevideo.com/sabr", new byte[]{9, 9},
                3, "21.26.364", "ua", null,
                new SabrBootstrap.FormatId(251, 111, null),
                new SabrBootstrap.FormatId(244, 222, null),
                144, null, false, 128_000, 60_000, "audio/webm",
                "visitor-abc", poToken);
    }

    @Test
    public void encodeRequestEmbedsPoTokenInStreamerContext() {
        byte[] token = {10, 20, 30, 40};
        byte[] body = SabrCodec.encodeRequest(
                bootstrap(token), 0, false, null, token);

        byte[] streamer = inlineMessage(body, 19);
        assertTrue("streamer context present", streamer != null && streamer.length > 0);
        assertArrayEquals(token, inlineField(streamer, 2));
    }

    @Test
    public void encodeRequestWithoutTokenHasNoPoTokenField() {
        byte[] body = SabrCodec.encodeRequest(
                bootstrap(null), 0, false, null, null);

        byte[] streamer = inlineMessage(body, 19);
        assertTrue("streamer context present", streamer != null && streamer.length > 0);
        assertNull(inlineField(streamer, 2));
    }

    // ------------------------------------------------------------- helpers

    private static byte[] inlineMessage(byte[] buf, int field) {
        ProtoReader reader = new ProtoReader(buf);
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.wireTypeOf(tag) == ProtoReader.WIRE_LENGTH_DELIMITED) {
                byte[] value = reader.bytes();
                if (ProtoReader.fieldOf(tag) == field) {
                    return value;
                }
            } else {
                skip(reader, tag);
            }
        }
        return null;
    }

    private static byte[] inlineField(byte[] buf, int field) {
        ProtoReader reader = new ProtoReader(buf);
        while (reader.hasRemaining()) {
            long tag = reader.readTag();
            if (ProtoReader.wireTypeOf(tag) == ProtoReader.WIRE_LENGTH_DELIMITED) {
                byte[] value = reader.bytes();
                if (ProtoReader.fieldOf(tag) == field) {
                    return value;
                }
            } else {
                skip(reader, tag);
            }
        }
        return null;
    }

    private static void skip(ProtoReader reader, long tag) {
        switch (ProtoReader.wireTypeOf(tag)) {
            case ProtoReader.WIRE_VARINT:
                reader.varint();
                break;
            case ProtoReader.WIRE_FIXED64:
                reader.varint();
                reader.varint();
                break;
            case ProtoReader.WIRE_FIXED32:
                reader.varint();
                break;
            default:
                throw new SabrException("unexpected wire type " + tag);
        }
    }
}
