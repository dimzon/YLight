package com.ylight.app.remux;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

/** JVM tests for the pure-Java MP4/WebM remuxers (synthetic fixtures). */
public class RemuxerTest {

    private static final String M4A = "remux/sample.m4a";
    private static final String WEBM = "remux/sample.webm";
    private static final byte[] COVER = {9, 8, 7, 6, 5};

    private static byte[] resource(String name) throws Exception {
        InputStream stream = RemuxerTest.class.getClassLoader()
                .getResourceAsStream(name);
        assertNotNull("fixture not found: " + name, stream);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int read;
        while ((read = stream.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return out.toByteArray();
    }

    private static File temp(byte[] data) throws Exception {
        File file = File.createTempFile("ylight-remux", ".bin");
        file.deleteOnExit();
        FileOutputStream out = new FileOutputStream(file);
        try {
            out.write(data);
        } finally {
            out.close();
        }
        return file;
    }

    private static byte[] readFile(File file) throws Exception {
        FileInputStream in = new FileInputStream(file);
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return out.toByteArray();
        } finally {
            in.close();
        }
    }

    // ------------------------------------------------------------ MP4 tests

    private static final class BoxRef {
        final int offset;
        final int size;

        BoxRef(int offset, int size) {
            this.offset = offset;
            this.size = size;
        }

        int end() {
            return offset + size;
        }

        String type(byte[] data) {
            return new String(data, offset + 4, 4, StandardCharsets.ISO_8859_1);
        }
    }

    private static List<BoxRef> boxes(byte[] data, int start, int end) {
        List<BoxRef> result = new ArrayList<BoxRef>();
        int position = start;
        while (position + 8 <= end) {
            long size = readInt(data, position) & 0xFFFFFFFFL;
            int header = 8;
            if (size == 1) {
                size = readLong(data, position + 8);
                header = 16;
            } else if (size == 0) {
                size = end - position;
            }
            if (size < header || position + size > end) {
                break;
            }
            result.add(new BoxRef(position, (int) size));
            position += (int) size;
        }
        return result;
    }

    private static BoxRef find(byte[] data, int start, int end, String type) {
        for (BoxRef box : boxes(data, start, end)) {
            if (type.equals(box.type(data))) {
                return box;
            }
        }
        return null;
    }

    private static BoxRef findPath(byte[] data, String... path) {
        int start = 0;
        int end = data.length;
        BoxRef current = null;
        for (String type : path) {
            current = find(data, start, end, type);
            if (current == null) {
                return null;
            }
            start = current.offset + 8;
            end = current.end();
            if ("meta".equals(type)) {
                start += 4; // fullbox version/flags
            }
        }
        return current;
    }

    private static byte[] itemPayload(byte[] data, BoxRef ilst, String key) {
        for (BoxRef item : boxes(data, ilst.offset + 8, ilst.end())) {
            String itemKey = new String(data, item.offset + 4, 4,
                    StandardCharsets.ISO_8859_1);
            if (key.equals(itemKey)) {
                BoxRef value = find(data, item.offset + 8, item.end(), "data");
                if (value == null) {
                    return null;
                }
                int start = value.offset + 16; // 8 header + flags + locale
                byte[] payload = new byte[value.end() - start];
                System.arraycopy(data, start, payload, 0, payload.length);
                return payload;
            }
        }
        return null;
    }

    @Test
    public void m4aRemuxAddsTagsAndKeepsMedia() throws Exception {
        byte[] input = resource(M4A);
        File in = temp(input);
        File out = new File(in.getAbsolutePath() + ".out");

        M4aRemuxer.remux(in, out, new RemuxMetadata(
                "Test Title", "Test Artist", "Test Album", COVER, false,
                "dQw4w9WgXcQ"));

        byte[] output = readFile(out);
        BoxRef inMoov = findPath(input, "moov");
        BoxRef outMoov = findPath(output, "moov");
        assertNotNull(inMoov);
        assertNotNull(outMoov);
        assertTrue("moov grew", outMoov.size > inMoov.size);

        BoxRef ilst = findPath(output, "moov", "udta", "meta", "ilst");
        assertNotNull("ilst", ilst);
        assertArrayEquals("title", "Test Title".getBytes(StandardCharsets.UTF_8),
                itemPayload(output, ilst, "\u00A9nam"));
        assertArrayEquals("artist", "Test Artist".getBytes(StandardCharsets.UTF_8),
                itemPayload(output, ilst, "\u00A9ART"));
        assertArrayEquals("album", "Test Album".getBytes(StandardCharsets.UTF_8),
                itemPayload(output, ilst, "\u00A9alb"));
        assertArrayEquals("cover", COVER, itemPayload(output, ilst, "covr"));
        assertArrayEquals("encoder tag",
                "Граммофонъ".getBytes(StandardCharsets.UTF_8),
                itemPayload(output, ilst, "\u00A9too"));
        assertTrue("freeform VIDEO_ID name",
                indexOf(output, "VIDEO_ID".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("freeform VIDEO_ID value",
                indexOf(output, "dQw4w9WgXcQ".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("freeform mean",
                indexOf(output, "com.ylight.app".getBytes(StandardCharsets.US_ASCII)) >= 0);

        // mdat payload must be byte-identical.
        BoxRef inMdat = find(input, 0, input.length, "mdat");
        BoxRef outMdat = find(output, 0, output.length, "mdat");
        assertNotNull(inMdat);
        assertNotNull(outMdat);
        assertEquals(inMdat.size, outMdat.size);
        assertArrayEquals(payload(input, inMdat), payload(output, outMdat));

        // Non-moov top-level boxes keep their order, sizes and bytes.
        List<BoxRef> inBoxes = boxes(input, 0, input.length);
        List<BoxRef> outBoxes = boxes(output, 0, output.length);
        assertEquals(inBoxes.size(), outBoxes.size());
        for (int i = 0; i < inBoxes.size(); i++) {
            String inType = inBoxes.get(i).type(input);
            if ("moov".equals(inType)) {
                continue;
            }
            assertEquals(inType, outBoxes.get(i).type(output));
            assertEquals(inBoxes.get(i).size, outBoxes.get(i).size);
            assertArrayEquals(payload(input, inBoxes.get(i)),
                    payload(output, outBoxes.get(i)));
        }
    }

    @Test
    public void m4aRemuxSkipsBlankAlbum() throws Exception {
        byte[] input = resource(M4A);
        File in = temp(input);
        File out = new File(in.getAbsolutePath() + ".out");

        M4aRemuxer.remux(in, out, new RemuxMetadata(
                "Test Title", "Test Artist", null, null, false, "dQw4w9WgXcQ"));

        byte[] output = readFile(out);
        BoxRef ilst = findPath(output, "moov", "udta", "meta", "ilst");
        assertNotNull("ilst", ilst);
        assertNull("no empty album atom",
                itemPayload(output, ilst, "\u00A9alb"));
    }

    private static byte[] payload(byte[] data, BoxRef box) {
        int header = readInt(data, box.offset) == 1 ? 16 : 8;
        byte[] payload = new byte[box.size - header];
        System.arraycopy(data, box.offset + header, payload, 0, payload.length);
        return payload;
    }

    // ----------------------------------------------------------- WebM tests

    private static final class SegmentRef {
        final int sizeFieldOffset;
        final int sizeLength;
        final long size;

        SegmentRef(int sizeFieldOffset, int sizeLength, long size) {
            this.sizeFieldOffset = sizeFieldOffset;
            this.sizeLength = sizeLength;
            this.size = size;
        }
    }

    private static SegmentRef segment(byte[] data) {
        int position = 0;
        while (position + 2 < data.length) {
            int idLength = vintLength(data[position] & 0xFF, 4);
            int sizeFirst = data[position + idLength] & 0xFF;
            int sizeLength = vintLength(sizeFirst, 8);
            long value = sizeFirst & ((1 << (8 - sizeLength)) - 1);
            for (int i = 1; i < sizeLength; i++) {
                value = (value << 8) | (data[position + idLength + i] & 0xFFL);
            }
            long id = 0;
            for (int i = 0; i < idLength; i++) {
                id = (id << 8) | (data[position + i] & 0xFFL);
            }
            if (id == 0x18538067L) {
                return new SegmentRef(position + idLength, sizeLength, value);
            }
            position += idLength + sizeLength + (int) value;
        }
        return null;
    }

    private static int vintLength(int first, int max) {
        int mask = 0x80;
        for (int length = 1; length <= max; length++) {
            if ((first & mask) != 0) {
                return length;
            }
            mask >>= 1;
        }
        return -1;
    }

    @Test
    public void m4aRemuxAddsLyrics() throws Exception {
        byte[] input = resource(M4A);
        File in = temp(input);
        File out = new File(in.getAbsolutePath() + ".out");

        String lyrics = "[00:01.00]first line\n[00:05.00]second line\n";
        M4aRemuxer.remux(in, out, new RemuxMetadata(
                "Test Title", "Test Artist", "Test Album", null, false,
                "dQw4w9WgXcQ", lyrics));

        byte[] output = readFile(out);
        BoxRef ilst = findPath(output, "moov", "udta", "meta", "ilst");
        assertNotNull("ilst", ilst);
        assertArrayEquals("lyrics", lyrics.getBytes(StandardCharsets.UTF_8),
                itemPayload(output, ilst, "\u00A9lyr"));
    }

    @Test
    public void webmRemuxAddsLyrics() throws Exception {
        byte[] input = resource(WEBM);
        File in = temp(input);
        File out = new File(in.getAbsolutePath() + ".out");

        String lyrics = "plain lyrics line one\nline two\n";
        WebmRemuxer.remux(in, out, new RemuxMetadata(
                "T", "A", "Al", null, false, "dQw4w9WgXcQ", lyrics));

        byte[] output = readFile(out);
        assertTrue("LYRICS tag name",
                indexOf(output, "LYRICS".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("lyrics value",
                indexOf(output, "plain lyrics line one".getBytes(StandardCharsets.UTF_8)) >= 0);
    }

    @Test
    public void webmRemuxAppendsTagsAndKeepsOriginalBytes() throws Exception {
        byte[] input = resource(WEBM);
        File in = temp(input);
        File out = new File(in.getAbsolutePath() + ".out");

        WebmRemuxer.remux(in, out, new RemuxMetadata(
                "Test Title", "Test Artist", "Test Album", COVER, false,
                "dQw4w9WgXcQ"));

        byte[] output = readFile(out);
        SegmentRef inputSegment = segment(input);
        SegmentRef outputSegment = segment(output);
        assertNotNull(inputSegment);
        assertNotNull(outputSegment);
        assertTrue("file grew", output.length > input.length);
        assertEquals("size VINT width", inputSegment.sizeLength,
                outputSegment.sizeLength);
        assertEquals("segment size covers appended data",
                inputSegment.size + (output.length - input.length),
                outputSegment.size);

        // Everything before the size field and everything after it is intact.
        assertArrayEquals(java.util.Arrays.copyOfRange(input, 0,
                        inputSegment.sizeFieldOffset),
                java.util.Arrays.copyOfRange(output, 0,
                        outputSegment.sizeFieldOffset));
        assertArrayEquals(java.util.Arrays.copyOfRange(input,
                        inputSegment.sizeFieldOffset + inputSegment.sizeLength,
                        input.length),
                java.util.Arrays.copyOfRange(output,
                        outputSegment.sizeFieldOffset + outputSegment.sizeLength,
                        outputSegment.sizeFieldOffset + outputSegment.sizeLength
                                + (input.length - inputSegment.sizeFieldOffset
                                - inputSegment.sizeLength)));

        assertTrue("title tag", indexOf(output, "TITLE".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("title value", indexOf(output,
                "Test Title".getBytes(StandardCharsets.UTF_8)) >= 0);
        assertTrue("artist tag", indexOf(output, "ARTIST".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("album tag", indexOf(output, "ALBUM".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("album value", indexOf(output,
                "Test Album".getBytes(StandardCharsets.UTF_8)) >= 0);
        assertTrue("cover attachment", indexOf(output, COVER) >= 0);
        assertTrue("cover mime", indexOf(output,
                "image/jpeg".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("video id tag", indexOf(output,
                "VIDEO_ID".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("video id value", indexOf(output,
                "dQw4w9WgXcQ".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("encoder tag", indexOf(output,
                "ENCODER".getBytes(StandardCharsets.US_ASCII)) >= 0);
        assertTrue("encoder value", indexOf(output,
                "Граммофонъ".getBytes(StandardCharsets.UTF_8)) >= 0);
    }

    private static int indexOf(byte[] haystack, byte[] needle) {
        outer:
        for (int i = 0; i + needle.length <= haystack.length; i++) {
            for (int j = 0; j < needle.length; j++) {
                if (haystack[i + j] != needle[j]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }

    // -------------------------------------------------------------- byte utils

    private static int readInt(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 24) | ((data[offset + 1] & 0xFF) << 16)
                | ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
    }

    private static long readLong(byte[] data, int offset) {
        long value = 0;
        for (int i = 0; i < 8; i++) {
            value = (value << 8) | (data[offset + i] & 0xFFL);
        }
        return value;
    }
}
