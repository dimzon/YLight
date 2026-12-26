package com.ylight.app.remux;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Pure-Java MP4/M4A remuxer: rewrites the moov box with an ilst metadata atom
 * (title/artist/album/cover) and copies every other box byte-for-byte. Audio
 * samples are never touched.
 *
 * Works for fragmented MP4 downloads (YouTube itag 140): fragments use
 * default-base-is-moof and sidx relative offsets, so moving them after a larger
 * moov is safe. For progressive files with absolute stco offsets, entries are
 * patched when moov precedes the first mdat.
 */
public final class M4aRemuxer {

    private static final int MAX_MOOV = 32 * 1024 * 1024;

    private static final byte[] KEY_TITLE = {(byte) 0xA9, 'n', 'a', 'm'};
    private static final byte[] KEY_ARTIST = {(byte) 0xA9, 'A', 'R', 'T'};
    private static final byte[] KEY_ALBUM = {(byte) 0xA9, 'a', 'l', 'b'};
    private static final byte[] KEY_LYRICS = {(byte) 0xA9, 'l', 'y', 'r'};
    private static final byte[] KEY_COVER = {'c', 'o', 'v', 'r'};
    private static final byte[] KEY_ENCODER = {(byte) 0xA9, 't', 'o', 'o'};
    private static final byte[] KEY_FREEFORM = {'-', '-', '-', '-'};
    private static final String ENCODER_NAME = "Граммофонъ";

    private M4aRemuxer() {
    }

    public static void remux(File input, File output, RemuxMetadata metadata)
            throws IOException {
        if (metadata == null || metadata.isEmpty()) {
            throw new IOException("no metadata to write");
        }
        if (input.getAbsolutePath().equals(output.getAbsolutePath())) {
            throw new IOException("input and output must differ");
        }
        RandomAccessFile in = new RandomAccessFile(input, "r");
        try {
            long length = in.length();
            List<Box> boxes = readBoxes(in, 0, length);
            Box moov = find(boxes, "moov");
            if (moov == null) {
                throw new IOException("moov box not found");
            }
            if (moov.size > MAX_MOOV) {
                throw new IOException("moov too large: " + moov.size);
            }
            byte[] oldMoov = readBytes(in, moov.offset, (int) moov.size);
            byte[] newMoov = rebuildMoov(oldMoov, metadata);

            long firstMdat = firstMdatOffset(boxes);
            if (firstMdat > 0 && moov.offset < firstMdat) {
                patchChunkOffsets(newMoov, newMoov.length - moov.size);
            }

            FileOutputStream out = new FileOutputStream(output);
            try {
                byte[] buffer = new byte[64 * 1024];
                for (Box box : boxes) {
                    if (box == moov) {
                        out.write(newMoov);
                    } else {
                        copy(in, out, box.offset, box.size, buffer);
                    }
                }
            } finally {
                out.close();
            }
        } finally {
            in.close();
        }
    }

    // ------------------------------------------------------------- box parse

    private static final class Box {
        final long offset;
        final long size;
        final int headerSize;
        final byte[] type;

        Box(long offset, long size, int headerSize, byte[] type) {
            this.offset = offset;
            this.size = size;
            this.headerSize = headerSize;
            this.type = type;
        }
    }

    private static List<Box> readBoxes(RandomAccessFile in, long from, long to)
            throws IOException {
        List<Box> boxes = new ArrayList<Box>();
        long position = from;
        while (position + 8 <= to) {
            in.seek(position);
            long size = in.readInt() & 0xFFFFFFFFL;
            byte[] type = new byte[4];
            in.readFully(type);
            int header = 8;
            if (size == 1) {
                size = in.readLong();
                header = 16;
            } else if (size == 0) {
                size = to - position;
            }
            if (size < header || position + size > to) {
                break; // truncated or malformed tail: copy it as-is
            }
            boxes.add(new Box(position, size, header, type));
            position += size;
        }
        return boxes;
    }

    private static Box find(List<Box> boxes, String type) {
        for (Box box : boxes) {
            if (type.equals(new String(box.type, StandardCharsets.ISO_8859_1))) {
                return box;
            }
        }
        return null;
    }

    private static long firstMdatOffset(List<Box> boxes) {
        for (Box box : boxes) {
            if (box.type[0] == 'm' && box.type[1] == 'd'
                    && box.type[2] == 'a' && box.type[3] == 't') {
                return box.offset;
            }
        }
        return -1;
    }

    private static byte[] readBytes(RandomAccessFile in, long offset, int size)
            throws IOException {
        byte[] data = new byte[size];
        in.seek(offset);
        in.readFully(data);
        return data;
    }

    private static void copy(RandomAccessFile in, FileOutputStream out,
                             long offset, long size, byte[] buffer) throws IOException {
        in.seek(offset);
        long left = size;
        while (left > 0) {
            int chunk = (int) Math.min(buffer.length, left);
            in.readFully(buffer, 0, chunk);
            out.write(buffer, 0, chunk);
            left -= chunk;
        }
    }

    // ----------------------------------------------------------- moov rebuild

    private static byte[] rebuildMoov(byte[] moov, RemuxMetadata metadata)
            throws IOException {
        List<Slice> children = slices(moov, 8, moov.length);
        Slice oldUdta = null;
        for (Slice slice : children) {
            if (slice.is("udta")) {
                oldUdta = slice;
                break;
            }
        }

        byte[] newUdta = buildUdta(oldUdta != null
                ? java.util.Arrays.copyOfRange(moov, oldUdta.offset,
                oldUdta.offset + oldUdta.size) : null, metadata);

        byte[] payload = concatChildren(moov, children, oldUdta, newUdta);
        return box("moov", payload);
    }

    private static byte[] concatChildren(byte[] moov, List<Slice> children,
                                         Slice replace, byte[] replacement) {
        int size = 0;
        for (Slice slice : children) {
            size += slice == replace ? replacement.length : slice.size;
        }
        if (replace == null) {
            size += replacement.length; // append udta
        }
        byte[] out = new byte[size];
        int position = 0;
        for (Slice slice : children) {
            if (slice == replace) {
                System.arraycopy(replacement, 0, out, position, replacement.length);
                position += replacement.length;
            } else {
                System.arraycopy(moov, slice.offset, out, position, slice.size);
                position += slice.size;
            }
        }
        if (replace == null) {
            System.arraycopy(replacement, 0, out, position, replacement.length);
        }
        return out;
    }

    private static byte[] buildUdta(byte[] oldUdta, RemuxMetadata metadata)
            throws IOException {
        byte[] oldMeta = null;
        List<byte[]> kept = new ArrayList<byte[]>();
        if (oldUdta != null) {
            for (Slice slice : slices(oldUdta, 8, oldUdta.length)) {
                if (slice.is("meta")) {
                    oldMeta = java.util.Arrays.copyOfRange(oldUdta, slice.offset,
                            slice.offset + slice.size);
                } else {
                    kept.add(java.util.Arrays.copyOfRange(oldUdta, slice.offset,
                            slice.offset + slice.size));
                }
            }
        }

        byte[] hdlr = null;
        List<byte[]> ilstChildren = new ArrayList<byte[]>();
        if (oldMeta != null && oldMeta.length > 12) {
            for (Slice slice : slices(oldMeta, 12, oldMeta.length)) {
                if (slice.is("hdlr")) {
                    hdlr = java.util.Arrays.copyOfRange(oldMeta, slice.offset,
                            slice.offset + slice.size);
                } else if (slice.is("ilst")) {
                    for (Slice item : slices(oldMeta, slice.offset + 8,
                            slice.offset + slice.size)) {
                        byte[] key = java.util.Arrays.copyOfRange(oldMeta,
                                item.offset + 4, item.offset + 8);
                        if (!isReplacedKey(key)) {
                            ilstChildren.add(java.util.Arrays.copyOfRange(oldMeta,
                                    item.offset, item.offset + item.size));
                        }
                    }
                }
            }
        }
        if (hdlr == null) {
            hdlr = hdlr();
        }
        if (!RemuxMetadata.blank(metadata.title)) {
            ilstChildren.add(textAtom(KEY_TITLE, metadata.title));
        }
        if (!RemuxMetadata.blank(metadata.artist)) {
            ilstChildren.add(textAtom(KEY_ARTIST, metadata.artist));
        }
        if (!RemuxMetadata.blank(metadata.album)) {
            ilstChildren.add(textAtom(KEY_ALBUM, metadata.album));
        }
        ilstChildren.add(textAtom(KEY_ENCODER, ENCODER_NAME));
        if (!RemuxMetadata.blank(metadata.lyrics)) {
            ilstChildren.add(textAtom(KEY_LYRICS, metadata.lyrics));
        }
        if (!RemuxMetadata.blank(metadata.videoId)) {
            ilstChildren.add(freeformAtom("VIDEO_ID", metadata.videoId));
        }
        if (metadata.cover != null && metadata.cover.length > 0) {
            ilstChildren.add(box(KEY_COVER, dataAtom(
                    metadata.coverIsPng ? 14 : 13, metadata.cover)));
        }

        byte[] ilst = box("ilst", concat(ilstChildren));
        byte[] meta = fullBox("meta", concat(hdlr, ilst));
        byte[] udtaPayload = concat(concat(kept), meta);
        return box("udta", udtaPayload);
    }

    private static boolean isReplacedKey(byte[] key) {
        return java.util.Arrays.equals(key, KEY_TITLE)
                || java.util.Arrays.equals(key, KEY_ARTIST)
                || java.util.Arrays.equals(key, KEY_ALBUM)
                || java.util.Arrays.equals(key, KEY_LYRICS)
                || java.util.Arrays.equals(key, KEY_COVER)
                || java.util.Arrays.equals(key, KEY_ENCODER)
                || java.util.Arrays.equals(key, KEY_FREEFORM);
    }

    private static byte[] textAtom(byte[] key, String value) {
        return box(key, dataAtom(1, value.getBytes(StandardCharsets.UTF_8)));
    }

    /** MP4 freeform (extended) tag: ---- mean/name/data. */
    private static byte[] freeformAtom(String name, String value) {
        byte[] mean = box("mean", dataAtom(0,
                "com.ylight.app".getBytes(StandardCharsets.UTF_8)));
        byte[] nm = box("name", dataAtom(0, name.getBytes(StandardCharsets.UTF_8)));
        byte[] data = dataAtom(1, value.getBytes(StandardCharsets.UTF_8));
        return box(KEY_FREEFORM, concat(mean, nm, data));
    }

    private static byte[] dataAtom(int flag, byte[] payload) {
        byte[] header = new byte[8]; // version/flags (4) + locale (4)
        header[3] = (byte) flag;
        return box("data", concat(header, payload));
    }

    private static byte[] hdlr() {
        byte[] payload = new byte[25]; // pre_defined + mdir + reserved + name
        payload[4] = 'm';
        payload[5] = 'd';
        payload[6] = 'i';
        payload[7] = 'r';
        return fullBox("hdlr", payload);
    }

    // ------------------------------------------------------------ byte boxes

    private static final class Slice {
        final int offset;
        final int size;
        final String type;

        Slice(int offset, int size, String type) {
            this.offset = offset;
            this.size = size;
            this.type = type;
        }

        boolean is(String expected) {
            return expected.equals(type);
        }
    }

    private static List<Slice> slices(byte[] data, int start, int end) {
        List<Slice> result = new ArrayList<Slice>();
        int position = start;
        while (position + 8 <= end) {
            int size = readInt(data, position);
            int header = 8;
            long longSize = size & 0xFFFFFFFFL;
            if (longSize == 1) {
                longSize = readLong(data, position + 8);
                header = 16;
            } else if (longSize == 0) {
                longSize = end - position;
            }
            if (longSize < header || position + longSize > end) {
                break;
            }
            String type = new String(data, position + 4, 4, StandardCharsets.ISO_8859_1);
            result.add(new Slice(position, (int) longSize, type));
            position += longSize;
        }
        return result;
    }

    // ---------------------------------------------------------- stco patching

    private static void patchChunkOffsets(byte[] moov, long delta) {
        if (delta == 0) {
            return;
        }
        walkForOffsets(moov, 8, moov.length, delta);
    }

    private static void walkForOffsets(byte[] data, int start, int end, long delta) {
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
                return;
            }
            String type = new String(data, position + 4, 4, StandardCharsets.ISO_8859_1);
            if ("stco".equals(type)) {
                int count = readInt(data, position + 16);
                for (int i = 0; i < count; i++) {
                    int entry = position + 20 + i * 4;
                    if (entry + 4 > position + size) {
                        break;
                    }
                    long value = readInt(data, entry) & 0xFFFFFFFFL;
                    writeInt(data, entry, (int) (value + delta));
                }
            } else if ("co64".equals(type)) {
                int count = readInt(data, position + 16);
                for (int i = 0; i < count; i++) {
                    int entry = position + 20 + i * 8;
                    if (entry + 8 > position + size) {
                        break;
                    }
                    writeLong(data, entry, readLong(data, entry) + delta);
                }
            } else if (isContainer(type)) {
                int childStart = position + header + ("meta".equals(type) ? 4 : 0);
                walkForOffsets(data, childStart, position + (int) size, delta);
            }
            position += size;
        }
    }

    private static boolean isContainer(String type) {
        return "moov".equals(type) || "trak".equals(type) || "mdia".equals(type)
                || "minf".equals(type) || "stbl".equals(type)
                || "dinf".equals(type) || "edts".equals(type)
                || "mvex".equals(type) || "udta".equals(type)
                || "meta".equals(type);
    }

    // ------------------------------------------------------------- byte utils

    private static byte[] box(String type, byte[] payload) {
        return box(type.getBytes(StandardCharsets.ISO_8859_1), payload);
    }

    private static byte[] box(byte[] type, byte[] payload) {
        byte[] out = new byte[8 + payload.length];
        writeInt(out, 0, out.length);
        System.arraycopy(type, 0, out, 4, 4);
        System.arraycopy(payload, 0, out, 8, payload.length);
        return out;
    }

    private static byte[] fullBox(String type, byte[] payload) {
        return box(type, concat(new byte[4], payload));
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

    private static int readInt(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 24) | ((data[offset + 1] & 0xFF) << 16)
                | ((data[offset + 2] & 0xFF) << 8) | (data[offset + 3] & 0xFF);
    }

    private static void writeInt(byte[] data, int offset, int value) {
        data[offset] = (byte) (value >>> 24);
        data[offset + 1] = (byte) (value >>> 16);
        data[offset + 2] = (byte) (value >>> 8);
        data[offset + 3] = (byte) value;
    }

    private static long readLong(byte[] data, int offset) {
        long value = 0;
        for (int i = 0; i < 8; i++) {
            value = (value << 8) | (data[offset + i] & 0xFFL);
        }
        return value;
    }

    private static void writeLong(byte[] data, int offset, long value) {
        for (int i = 7; i >= 0; i--) {
            data[offset + i] = (byte) value;
            value >>>= 8;
        }
    }
}
