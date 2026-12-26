package com.ylight.app.remux;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java WebM remuxer: appends Matroska Tags (TITLE/ARTIST) and Attachments
 * (cover) to the Segment and copies every existing byte unchanged. Cluster
 * payloads are never parsed or re-encoded.
 *
 * If the Segment has a known size, its size field is updated in place; the
 * operation is rejected when the size VINT width would change, because that
 * would shift Cluster/Cues offsets.
 */
public final class WebmRemuxer {

    private static final long ID_SEGMENT = 0x18538067L;
    private static final long ID_TAGS = 0x1254C367L;
    private static final long ID_TAG = 0x7373L;
    private static final long ID_TARGETS = 0x63C0L;
    private static final long ID_SIMPLE_TAG = 0x67C8L;
    private static final long ID_TAG_NAME = 0x45A3L;
    private static final long ID_TAG_STRING = 0x4487L;

    private static final long ID_ATTACHMENTS = 0x1941A469L;
    private static final long ID_ATTACHED_FILE = 0x61A7L;
    private static final long ID_FILE_DESCRIPTION = 0x467EL;
    private static final long ID_FILE_NAME = 0x466EL;
    private static final long ID_FILE_MIME = 0x4660L;
    private static final long ID_FILE_DATA = 0x465CL;
    private static final long ID_FILE_UID = 0x46AEL;

    private WebmRemuxer() {
    }

    public static void remux(File input, File output, RemuxMetadata metadata)
            throws IOException {
        if (metadata == null || metadata.isEmpty()) {
            throw new IOException("no metadata to write");
        }
        if (input.getAbsolutePath().equals(output.getAbsolutePath())) {
            throw new IOException("input and output must differ");
        }
        byte[] tags = buildTags(metadata);
        byte[] attachments = buildAttachments(metadata);
        byte[] appended = concat(tags, attachments);
        if (appended.length == 0) {
            throw new IOException("no tags to append");
        }

        RandomAccessFile in = new RandomAccessFile(input, "r");
        try {
            long length = in.length();
            Segment segment = findSegment(in, length);
            if (segment == null) {
                throw new IOException("WebM Segment not found");
            }
            byte[] encodedSize = null;
            if (!segment.unknownSize) {
                if (segment.dataStart + segment.size != length) {
                    throw new IOException("trailing data after Segment");
                }
                // Pad to the original VINT width: a wider field can encode
                // the same value (leading zero bits), so tags fit in place.
                encodedSize = encodeSize(segment.size + appended.length,
                        segment.sizeLength);
                if (encodedSize.length > segment.sizeLength) {
                    throw new IOException("Segment size VINT width would change");
                }
            }

            FileOutputStream out = new FileOutputStream(output);
            try {
                if (segment.unknownSize) {
                    copyRange(in, out, 0, length);
                } else {
                    copyRange(in, out, 0, segment.sizeFieldOffset);
                    out.write(encodedSize);
                    copyRange(in, out, segment.sizeFieldOffset + segment.sizeLength,
                            length);
                }
                out.write(appended);
            } finally {
                out.close();
            }
        } finally {
            in.close();
        }
    }

    // ------------------------------------------------------------- EBML parse

    private static final class Segment {
        final long dataStart;
        final long size; // payload size, valid when !unknownSize
        final boolean unknownSize;
        final long sizeFieldOffset;
        final int sizeLength;

        Segment(long dataStart, long size, boolean unknownSize,
                long sizeFieldOffset, int sizeLength) {
            this.dataStart = dataStart;
            this.size = size;
            this.unknownSize = unknownSize;
            this.sizeFieldOffset = sizeFieldOffset;
            this.sizeLength = sizeLength;
        }
    }

    private static Segment findSegment(RandomAccessFile in, long length)
            throws IOException {
        long position = 0;
        while (position + 2 <= length) {
            in.seek(position);
            int first = in.read();
            int idLength = idLength(first);
            if (idLength < 1 || idLength > 4 || position + idLength + 1 > length) {
                return null;
            }
            byte[] idBytes = new byte[idLength];
            idBytes[0] = (byte) first;
            if (idLength > 1) {
                in.readFully(idBytes, 1, idLength - 1);
            }
            long id = bytesToLong(idBytes);

            int sizeFirst = in.read();
            if (sizeFirst < 0) {
                return null;
            }
            int sizeLength = sizeLength(sizeFirst);
            if (sizeLength < 1 || sizeLength > 8) {
                return null;
            }
            long size = sizeFirst & ((1 << (8 - sizeLength)) - 1);
            for (int i = 1; i < sizeLength; i++) {
                size = (size << 8) | (in.read() & 0xFFL);
            }
            boolean unknown = size == (1L << (7 * sizeLength)) - 1;
            long dataStart = position + idLength + sizeLength;
            if (id == ID_SEGMENT) {
                return new Segment(dataStart, size, unknown,
                        position + idLength, sizeLength);
            }
            if (unknown || size <= 0 || dataStart + size > length) {
                return null;
            }
            position = dataStart + size;
        }
        return null;
    }

    private static int idLength(int first) {
        int mask = 0x80;
        for (int length = 1; length <= 4; length++) {
            if ((first & mask) != 0) {
                return length;
            }
            mask >>= 1;
        }
        return -1;
    }

    private static int sizeLength(int first) {
        int mask = 0x80;
        for (int length = 1; length <= 8; length++) {
            if ((first & mask) != 0) {
                return length;
            }
            mask >>= 1;
        }
        return -1;
    }

    // ------------------------------------------------------------- EBML write

    private static byte[] buildTags(RemuxMetadata metadata) {
        List<byte[]> simpleTags = new ArrayList<byte[]>();
        if (!RemuxMetadata.blank(metadata.title)) {
            simpleTags.add(simpleTag("TITLE", metadata.title));
        }
        if (!RemuxMetadata.blank(metadata.artist)) {
            simpleTags.add(simpleTag("ARTIST", metadata.artist));
        }
        if (!RemuxMetadata.blank(metadata.album)) {
            simpleTags.add(simpleTag("ALBUM", metadata.album));
        }
        if (!RemuxMetadata.blank(metadata.lyrics)) {
            simpleTags.add(simpleTag("LYRICS", metadata.lyrics));
        }
        if (!RemuxMetadata.blank(metadata.videoId)) {
            simpleTags.add(simpleTag("VIDEO_ID", metadata.videoId));
        }
        simpleTags.add(simpleTag("ENCODER", "Граммофонъ"));
        if (simpleTags.isEmpty()) {
            return new byte[0];
        }
        byte[] tag = element(ID_TAG, concat(
                element(ID_TARGETS, new byte[0]), concat(simpleTags)));
        return element(ID_TAGS, tag);
    }

    private static byte[] simpleTag(String name, String value) {
        return element(ID_SIMPLE_TAG, concat(
                element(ID_TAG_NAME, name.getBytes(StandardCharsets.US_ASCII)),
                element(ID_TAG_STRING, value.getBytes(StandardCharsets.UTF_8))));
    }

    private static byte[] buildAttachments(RemuxMetadata metadata) {
        if (metadata.cover == null || metadata.cover.length == 0) {
            return new byte[0];
        }
        String name = metadata.coverIsPng ? "cover.png" : "cover.jpg";
        String mime = metadata.coverIsPng ? "image/png" : "image/jpeg";
        byte[] file = concat(
                element(ID_FILE_DESCRIPTION, "cover".getBytes(StandardCharsets.UTF_8)),
                element(ID_FILE_NAME, name.getBytes(StandardCharsets.UTF_8)),
                element(ID_FILE_MIME, mime.getBytes(StandardCharsets.US_ASCII)),
                element(ID_FILE_DATA, metadata.cover),
                element(ID_FILE_UID, new byte[]{1}));
        return element(ID_ATTACHMENTS, element(ID_ATTACHED_FILE, file));
    }

    private static byte[] element(long id, byte[] payload) {
        byte[] idBytes = idBytes(id);
        byte[] size = encodeSize(payload.length);
        return concat(idBytes, size, payload);
    }

    private static byte[] idBytes(long id) {
        int length = (64 - Long.numberOfLeadingZeros(id) + 7) / 8;
        byte[] out = new byte[length];
        for (int i = length - 1; i >= 0; i--) {
            out[i] = (byte) id;
            id >>>= 8;
        }
        return out;
    }

    /** Minimal-width EBML size VINT. */
    static byte[] encodeSize(long value) {
        return encodeSize(value, 1);
    }

    /** Encodes a VINT size, padded up to {@code minWidth} bytes when needed. */
    static byte[] encodeSize(long value, int minWidth) {
        int length = minWidth < 1 ? 1 : Math.min(minWidth, 8);
        while (length < 8 && value >= (1L << (7 * length)) - 1) {
            length++;
        }
        byte[] out = new byte[length];
        long remaining = value;
        for (int i = length - 1; i >= 0; i--) {
            out[i] = (byte) remaining;
            remaining >>>= 8;
        }
        out[0] |= (byte) (1 << (8 - length));
        return out;
    }

    // ---------------------------------------------------------------- helpers

    private static void copyRange(RandomAccessFile in, FileOutputStream out,
                                  long from, long to) throws IOException {
        in.seek(from);
        byte[] buffer = new byte[64 * 1024];
        long left = to - from;
        while (left > 0) {
            int chunk = (int) Math.min(buffer.length, left);
            in.readFully(buffer, 0, chunk);
            out.write(buffer, 0, chunk);
            left -= chunk;
        }
    }

    private static long bytesToLong(byte[] bytes) {
        long value = 0;
        for (byte b : bytes) {
            value = (value << 8) | (b & 0xFFL);
        }
        return value;
    }

    private static byte[] concat(byte[]... parts) {
        int size = 0;
        for (byte[] part : parts) {
            size += part.length;
        }
        byte[] out = new byte[size];
        int position = 0;
        for (byte[] part : parts) {
            System.arraycopy(part, 0, out, position, part.length);
            position += part.length;
        }
        return out;
    }

    private static byte[] concat(List<byte[]> parts) {
        int size = 0;
        for (byte[] part : parts) {
            size += part.length;
        }
        byte[] out = new byte[size];
        int position = 0;
        for (byte[] part : parts) {
            System.arraycopy(part, 0, out, position, part.length);
            position += part.length;
        }
        return out;
    }
}
