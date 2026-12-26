package com.ylight.app.download;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Reads the metadata YLight embeds into downloaded files:
 * MP4/M4A ilst atoms (©nam/©ART/©alb/covr and freeform VIDEO_ID) and
 * WebM/Matroska Tags/Attachments (TITLE/ARTIST/ALBUM/VIDEO_ID + cover) plus
 * duration from the container headers. Pure Java, no Android dependencies.
 *
 * <p>The file is the source of truth for downloads; nothing here writes or
 * normalizes tags.</p>
 */
public final class LocalMediaTags {

    private static final int MAX_MOOV = 32 * 1024 * 1024;
    private static final int MAX_TAG_BLOCK = 8 * 1024 * 1024;

    private static final long SEGMENT = 0x18538067L;
    private static final long INFO = 0x1549A966L;
    private static final long TIMECODE_SCALE = 0x2AD7B1L;
    private static final long DURATION = 0x4489L;
    private static final long TAGS = 0x1254C367L;
    private static final long TAG = 0x7373L;
    private static final long SIMPLE_TAG = 0x67C8L;
    private static final long TAG_NAME = 0x45A3L;
    private static final long TAG_STRING = 0x4487L;
    private static final long ATTACHMENTS = 0x1941A469L;
    private static final long ATTACHED_FILE = 0x61A7L;
    private static final long FILE_MIME = 0x4660L;
    private static final long FILE_DATA = 0x465CL;

    public static final class Info {
        public final String videoId;
        public final String title;
        public final String artist;
        public final String album;
        public final long durationMs;
        public final byte[] cover;
        public final String coverMime;
        public final String mimeType;
        public final String lyrics;

        Info(String videoId, String title, String artist, String album,
             long durationMs, byte[] cover, String coverMime, String mimeType) {
            this(videoId, title, artist, album, durationMs, cover, coverMime,
                    mimeType, null);
        }

        Info(String videoId, String title, String artist, String album,
             long durationMs, byte[] cover, String coverMime, String mimeType,
             String lyrics) {
            this.videoId = blankToNull(videoId);
            this.title = blankToNull(title);
            this.artist = blankToNull(artist);
            this.album = blankToNull(album);
            this.durationMs = Math.max(0L, durationMs);
            this.cover = cover != null && cover.length > 0 ? cover : null;
            this.coverMime = coverMime;
            this.mimeType = mimeType;
            this.lyrics = blankToNull(lyrics);
        }

        public String durationText() {
            return formatDuration(durationMs);
        }
    }

    private LocalMediaTags() {
    }

    public static Info read(File file, boolean includeCover) throws IOException {
        if (file == null || !file.isFile() || file.length() < 8) {
            throw new IOException("not a readable media file");
        }
        RandomAccessFile raf = new RandomAccessFile(file, "r");
        try {
            byte[] head = new byte[8];
            raf.readFully(head);
            if (head[0] == 0x1A && head[1] == 0x45 && head[2] == (byte) 0xDF
                    && head[3] == (byte) 0xA3) {
                return readMatroska(raf, includeCover);
            }
            if (isPrintable(head[4] & 0xFF) && isPrintable(head[5] & 0xFF)
                    && isPrintable(head[6] & 0xFF) && isPrintable(head[7] & 0xFF)) {
                return readMp4(raf, includeCover);
            }
            throw new IOException("unsupported container");
        } finally {
            raf.close();
        }
    }

    public static String formatDuration(long durationMs) {
        if (durationMs <= 0) {
            return null;
        }
        long totalSeconds = durationMs / 1000L;
        long hours = totalSeconds / 3600L;
        long minutes = (totalSeconds % 3600L) / 60L;
        long seconds = totalSeconds % 60L;
        return hours > 0
                ? String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
                : String.format(Locale.US, "%d:%02d", minutes, seconds);
    }

    // ---------------------------------------------------------------- MP4

    private static final class Box {
        final int start;
        final int end;
        final String type;

        Box(int start, int end, String type) {
            this.start = start;
            this.end = end;
            this.type = type;
        }
    }

    private static Info readMp4(RandomAccessFile raf, boolean includeCover)
            throws IOException {
        long length = raf.length();
        long pos = 0;
        byte[] moov = null;
        while (pos + 8 <= length) {
            raf.seek(pos);
            long size = raf.readInt() & 0xFFFFFFFFL;
            byte[] type = new byte[4];
            raf.readFully(type);
            int header = 8;
            if (size == 1) {
                if (pos + 16 > length) {
                    break;
                }
                size = raf.readLong();
                header = 16;
            } else if (size == 0) {
                size = length - pos;
            }
            if (size < header || pos + size > length) {
                break;
            }
            if ("moov".equals(new String(type, StandardCharsets.ISO_8859_1))) {
                if (size > MAX_MOOV) {
                    throw new IOException("moov too large");
                }
                moov = new byte[(int) size];
                raf.seek(pos);
                raf.readFully(moov);
                break;
            }
            pos += size;
        }
        if (moov == null) {
            throw new IOException("moov box not found");
        }

        String videoId = null;
        String title = null;
        String artist = null;
        String album = null;
        String lyrics = null;
        byte[] cover = null;
        String coverMime = null;
        long durationMs = 0L;

        Box mvhd = findBox(moov, 8, moov.length, "mvhd");
        if (mvhd != null) {
            int content = mvhd.start + 8;
            if (content + 32 <= mvhd.end) {
                int version = moov[content] & 0xFF;
                long timescale;
                long duration;
                if (version == 1) {
                    timescale = readBe32(moov, content + 20);
                    duration = readBe64(moov, content + 24);
                } else {
                    timescale = readBe32(moov, content + 12);
                    duration = readBe32(moov, content + 16);
                }
                if (timescale > 0 && duration > 0) {
                    durationMs = duration * 1000L / timescale;
                }
            }
        }

        Box udta = findBox(moov, 8, moov.length, "udta");
        if (udta != null) {
            Box meta = findBox(moov, udta.start + 8, udta.end, "meta");
            if (meta != null) {
                // meta is a full box: skip version/flags (4 bytes).
                Box ilst = findBox(moov, meta.start + 12, meta.end, "ilst");
                if (ilst != null) {
                    for (Box item : boxes(moov, ilst.start + 8, ilst.end)) {
                        if ("\u00A9nam".equals(item.type)) {
                            title = readDataString(moov, item);
                        } else if ("\u00A9ART".equals(item.type)) {
                            artist = readDataString(moov, item);
                        } else if ("\u00A9alb".equals(item.type)) {
                            album = readDataString(moov, item);
                        } else if ("----".equals(item.type)) {
                            String name = null;
                            String value = null;
                            for (Box child : boxes(moov, item.start + 8, item.end)) {
                                if ("name".equals(child.type)) {
                                    name = readDataString(moov, child);
                                } else if ("data".equals(child.type)) {
                                    value = readDataString(moov, child);
                                }
                            }
                            if ("VIDEO_ID".equalsIgnoreCase(name)) {
                                videoId = value;
                            }
                        } else if ("covr".equals(item.type) && includeCover) {
                            Box data = findBox(moov, item.start + 8, item.end, "data");
                            if (data != null) {
                                int payload = data.start + 16;
                                if (payload <= data.end) {
                                    cover = Arrays.copyOfRange(moov, payload, data.end);
                                    coverMime = sniffImageMime(cover);
                                }
                            }
                        }
                    }
                }
            }
        }
        return new Info(videoId, title, artist, album, durationMs, cover,
                coverMime, "audio/mp4", lyrics);
    }

    private static String readDataString(byte[] data, Box box) {
        Box value = "data".equals(box.type) ? box
                : findBox(data, box.start + 8, box.end, "data");
        if (value == null) {
            return null;
        }
        int payload = value.start + 16;
        if (payload > value.end) {
            return null;
        }
        return new String(data, payload, value.end - payload,
                StandardCharsets.UTF_8).trim();
    }

    private static Box findBox(byte[] data, int start, int end, String type) {
        for (Box box : boxes(data, start, end)) {
            if (type.equals(box.type)) {
                return box;
            }
        }
        return null;
    }

    private static List<Box> boxes(byte[] data, int start, int end) {
        List<Box> result = new ArrayList<Box>();
        int pos = start;
        while (pos + 8 <= end) {
            long size = readBe32(data, pos);
            int header = 8;
            if (size == 1) {
                if (pos + 16 > end) {
                    break;
                }
                size = readBe64(data, pos + 8);
                header = 16;
            } else if (size == 0) {
                size = end - pos;
            }
            if (size < header || pos + size > end) {
                break;
            }
            String type = new String(data, pos + 4, 4, StandardCharsets.ISO_8859_1);
            result.add(new Box(pos, pos + (int) size, type));
            pos += (int) size;
        }
        return result;
    }

    // ----------------------------------------------------------- Matroska

    private static final class Elem {
        final long id;
        final int start; // payload start within the parsed byte[] (or file)
        final int end;   // payload end
        final boolean unknown;
        final long fileStart;
        final long fileEnd;

        Elem(long id, int start, int end, boolean unknown,
             long fileStart, long fileEnd) {
            this.id = id;
            this.start = start;
            this.end = end;
            this.unknown = unknown;
            this.fileStart = fileStart;
            this.fileEnd = fileEnd;
        }
    }

    private static Info readMatroska(RandomAccessFile raf, boolean includeCover)
            throws IOException {
        long length = raf.length();
        long pos = 587; // EBML header is usually ~40 bytes; scan from after magic
        // Re-scan properly from zero for the first top-level element.
        pos = 0;
        Elem segment = null;
        while (pos < length) {
            Elem elem = readFileElement(raf, pos, length);
            if (elem == null) {
                break;
            }
            if (elem.id == SEGMENT) {
                segment = elem;
                break;
            }
            if (elem.unknown) {
                break;
            }
            pos = elem.fileEnd;
        }
        if (segment == null) {
            throw new IOException("Segment not found");
        }

        String videoId = null;
        String title = null;
        String artist = null;
        String album = null;
        String lyrics = null;
        long durationMs = 0L;
        long timecodeScale = 1_000_000L;
        byte[] cover = null;
        String coverMime = null;

        pos = segment.fileStart;
        long limit = Math.min(segment.fileEnd, length);
        while (pos < limit) {
            Elem elem = readFileElement(raf, pos, limit);
            if (elem == null) {
                break;
            }
            if (elem.id == INFO) {
                byte[] data = readBlock(raf, elem);
                if (data != null) {
                    for (Elem child : boxesEbml(data, 0, data.length)) {
                        if (child.id == TIMECODE_SCALE) {
                            timecodeScale = readUInt(data, child);
                        } else if (child.id == DURATION) {
                            double units = readFloat(data, child);
                            if (units > 0) {
                                durationMs = Math.round(units * timecodeScale / 1_000_000.0);
                            }
                        }
                    }
                }
            } else if (elem.id == TAGS) {
                byte[] data = readBlock(raf, elem);
                if (data != null) {
                    TagValues values = parseTagsBytes(data);
                    videoId = values.videoId;
                    title = values.title;
                    artist = values.artist;
                    album = values.album;
                    lyrics = values.lyrics;
                }
            } else if (elem.id == ATTACHMENTS && includeCover) {
                byte[] data = readBlock(raf, elem);
                if (data != null) {
                    CoverValue cv = parseAttachmentsBytes(data);
                    cover = cv.bytes;
                    coverMime = cv.mime;
                }
            }
            if (elem.unknown) {
                break;
            }
            pos = elem.fileEnd;
        }
        return new Info(videoId, title, artist, album, durationMs, cover,
                coverMime, "audio/x-matroska", lyrics);
    }

    private static final class TagValues {
        String videoId;
        String title;
        String artist;
        String album;
        String lyrics;
    }

    private static TagValues parseTagsBytes(byte[] data) {
        TagValues out = new TagValues();
        for (Elem tag : boxesEbml(data, 0, data.length)) {
            if (tag.id != TAG) {
                continue;
            }
            for (Elem simple : boxesEbml(data, tag.start, tag.end)) {
                if (simple.id != SIMPLE_TAG) {
                    continue;
                }
                String name = null;
                String value = null;
                for (Elem field : boxesEbml(data, simple.start, simple.end)) {
                    if (field.id == TAG_NAME) {
                        name = new String(data, field.start,
                                field.end - field.start, StandardCharsets.US_ASCII).trim();
                    } else if (field.id == TAG_STRING) {
                        value = new String(data, field.start,
                                field.end - field.start, StandardCharsets.UTF_8).trim();
                    }
                }
                if (name == null || value == null) {
                    continue;
                }
                if ("VIDEO_ID".equalsIgnoreCase(name)) {
                    out.videoId = value;
                } else if ("TITLE".equalsIgnoreCase(name)) {
                    out.title = value;
                } else if ("ARTIST".equalsIgnoreCase(name)) {
                    out.artist = value;
                } else if ("ALBUM".equalsIgnoreCase(name)) {
                    out.album = value;
                } else if ("LYRICS".equalsIgnoreCase(name)) {
                    out.lyrics = value;
                }
            }
        }
        return out;
    }

    private static final class CoverValue {
        byte[] bytes;
        String mime;
    }

    private static CoverValue parseAttachmentsBytes(byte[] data) {
        CoverValue out = new CoverValue();
        for (Elem attached : boxesEbml(data, 0, data.length)) {
            if (attached.id != ATTACHED_FILE) {
                continue;
            }
            String mime = null;
            byte[] bytes = null;
            for (Elem field : boxesEbml(data, attached.start, attached.end)) {
                if (field.id == FILE_MIME) {
                    mime = new String(data, field.start,
                            field.end - field.start, StandardCharsets.US_ASCII).trim();
                } else if (field.id == FILE_DATA) {
                    bytes = Arrays.copyOfRange(data, field.start, field.end);
                }
            }
            if (bytes != null && bytes.length > 0) {
                out.bytes = bytes;
                out.mime = mime != null ? mime : sniffImageMime(bytes);
                return out;
            }
        }
        return out;
    }

    private static byte[] readBlock(RandomAccessFile raf, Elem elem) throws IOException {
        if (elem.unknown) {
            return null;
        }
        long size = elem.fileEnd - elem.fileStart;
        if (size <= 0 || size > MAX_TAG_BLOCK) {
            return null;
        }
        byte[] data = new byte[(int) size];
        raf.seek(elem.fileStart);
        raf.readFully(data);
        return data;
    }

    private static Elem readFileElement(RandomAccessFile raf, long pos, long limit)
            throws IOException {
        if (pos + 2 > limit) {
            return null;
        }
        raf.seek(pos);
        int first = raf.read();
        if (first < 0) {
            return null;
        }
        int idLen = vintLength(first, 4);
        if (idLen < 1 || pos + idLen + 1 > limit) {
            return null;
        }
        long id = first;
        for (int i = 1; i < idLen; i++) {
            id = (id << 8) | (raf.read() & 0xFFL);
        }
        int sizeFirst = raf.read();
        if (sizeFirst < 0) {
            return null;
        }
        int sizeLen = vintLength(sizeFirst, 8);
        if (sizeLen < 1) {
            return null;
        }
        long size = sizeFirst & ((1L << (8 - sizeLen)) - 1L);
        for (int i = 1; i < sizeLen; i++) {
            int b = raf.read();
            if (b < 0) {
                return null;
            }
            size = (size << 8) | (b & 0xFFL);
        }
        boolean unknown = size == (1L << (7 * sizeLen)) - 1L;
        long start = pos + idLen + sizeLen;
        long end = unknown ? limit : Math.min(limit, start + size);
        if (!unknown && end < start) {
            return null;
        }
        return new Elem(id, 0, 0, unknown, start, end);
    }

    /** In-memory EBML child iteration (ids include marker bits). */
    private static List<Elem> boxesEbml(byte[] data, int start, int end) {
        List<Elem> result = new ArrayList<Elem>();
        int pos = start;
        while (pos + 2 <= end) {
            int first = data[pos] & 0xFF;
            int idLen = vintLength(first, 4);
            if (idLen < 1 || pos + idLen + 1 > end) {
                break;
            }
            long id = first;
            for (int i = 1; i < idLen; i++) {
                id = (id << 8) | (data[pos + i] & 0xFFL);
            }
            int sPos = pos + idLen;
            int sizeFirst = data[sPos] & 0xFF;
            int sizeLen = vintLength(sizeFirst, 8);
            if (sizeLen < 1 || sPos + sizeLen > end) {
                break;
            }
            long size = sizeFirst & ((1L << (8 - sizeLen)) - 1L);
            for (int i = 1; i < sizeLen; i++) {
                size = (size << 8) | (data[sPos + i] & 0xFFL);
            }
            boolean unknown = size == (1L << (7 * sizeLen)) - 1L;
            int payloadStart = sPos + sizeLen;
            int payloadEnd = unknown ? end : (int) Math.min(end, payloadStart + size);
            if (!unknown && payloadEnd < payloadStart) {
                break;
            }
            result.add(new Elem(id, payloadStart, payloadEnd, unknown,
                    payloadStart, payloadEnd));
            pos = payloadEnd;
            if (unknown) {
                break;
            }
        }
        return result;
    }

    private static int vintLength(int first, int max) {
        int mask = 0x80;
        for (int len = 1; len <= max; len++) {
            if ((first & mask) != 0) {
                return len;
            }
            mask >>= 1;
        }
        return -1;
    }

    private static long readUInt(byte[] data, Elem elem) {
        long value = 0;
        for (int i = elem.start; i < elem.end; i++) {
            value = (value << 8) | (data[i] & 0xFFL);
        }
        return value;
    }

    private static double readFloat(byte[] data, Elem elem) {
        int len = elem.end - elem.start;
        if (len == 4) {
            int bits = 0;
            for (int i = elem.start; i < elem.end; i++) {
                bits = (bits << 8) | (data[i] & 0xFF);
            }
            return Float.intBitsToFloat(bits);
        }
        if (len == 8) {
            long bits = 0;
            for (int i = elem.start; i < elem.end; i++) {
                bits = (bits << 8) | (data[i] & 0xFFL);
            }
            return Double.longBitsToDouble(bits);
        }
        return 0;
    }

    // ------------------------------------------------------------- helpers

    private static long readBe32(byte[] data, int pos) {
        return ((data[pos] & 0xFFL) << 24)
                | ((data[pos + 1] & 0xFFL) << 16)
                | ((data[pos + 2] & 0xFFL) << 8)
                | (data[pos + 3] & 0xFFL);
    }

    private static long readBe64(byte[] data, int pos) {
        long value = 0;
        for (int i = 0; i < 8; i++) {
            value = (value << 8) | (data[pos + i] & 0xFFL);
        }
        return value;
    }

    private static boolean isPrintable(int b) {
        return b >= 0x20 && b < 0x7F;
    }

    private static String sniffImageMime(byte[] bytes) {
        if (bytes != null && bytes.length >= 2
                && (bytes[0] & 0xFF) == 0x89 && (bytes[1] & 0xFF) == 0x50) {
            return "image/png";
        }
        return "image/jpeg";
    }

    private static String blankToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
