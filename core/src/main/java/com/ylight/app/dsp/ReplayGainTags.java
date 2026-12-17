package com.ylight.app.dsp;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/**
 * Reads ReplayGain / R128 tags from the formats YLight actually stores:
 * M4A/MP4 (ilst freeform atoms) and Opus/Matroska (OpusTags comment header).
 *
 * <p>The MP4 parser walks boxes from a bounded in-memory copy of {@code moov};
 * the Opus parser scans the first megabytes for the {@code OpusTags} magic and
 * then parses the comment list. Missing or malformed tags yield
 * {@link Tags#NONE}.
 */
public final class ReplayGainTags {

    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final Charset LATIN1 = Charset.forName("ISO-8859-1");
    private static final byte[] OPUS_MAGIC = {'O', 'p', 'u', 's', 'T', 'a', 'g', 's'};
    private static final long MAX_MOOV_BYTES = 16L * 1024 * 1024;
    private static final long MAX_OPUS_SCAN = 8L * 1024 * 1024;

    private ReplayGainTags() {
    }

    public static final class Tags {
        public final float gainDb;
        public final float peak;
        public final boolean hasGain;

        Tags(float gainDb, float peak, boolean hasGain) {
            this.gainDb = gainDb;
            this.peak = peak;
            this.hasGain = hasGain;
        }

        public static final Tags NONE = new Tags(0f, 1f, false);
    }

    public static Tags read(File file) {
        if (file == null || !file.isFile()) {
            return Tags.NONE;
        }
        RandomAccessFile raf = null;
        try {
            raf = new RandomAccessFile(file, "r");
            Tags mp4 = readMp4(raf);
            if (mp4.hasGain) {
                return mp4;
            }
            Tags opus = readOpus(raf);
            return opus.hasGain ? opus : Tags.NONE;
        } catch (IOException | RuntimeException e) {
            // Malformed tags must never kill the playback executor task.
            return Tags.NONE;
        } finally {
            if (raf != null) {
                try {
                    raf.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    // ---------------------------------------------------------------- MP4

    private static Tags readMp4(RandomAccessFile raf) throws IOException {
        long length = raf.length();
        long pos = 0;
        while (pos + 8 <= length) {
            raf.seek(pos);
            byte[] header = new byte[16];
            int read = raf.read(header);
            if (read < 8) {
                break;
            }
            long size = be32(header, 0);
            String type = new String(header, 4, 4, LATIN1);
            int headerSize = 8;
            if (size == 1) {
                if (read < 16) {
                    break;
                }
                size = be64(header, 8);
                headerSize = 16;
            } else if (size == 0) {
                size = length - pos;
            }
            if (size < headerSize || pos + size > length) {
                break;
            }
            if ("moov".equals(type)) {
                if (size > MAX_MOOV_BYTES) {
                    return Tags.NONE;
                }
                byte[] moov = new byte[(int) size];
                raf.seek(pos);
                raf.readFully(moov);
                return parseMp4(moov, headerSize, (int) size);
            }
            pos += size;
        }
        return Tags.NONE;
    }

    /** Parses a complete moov box (including its header). */
    static Tags parseMp4(byte[] moov, int start, int end) {
        int udta = findBox(moov, start, end, "udta");
        int udtaEnd = boxEnd(moov, udta);
        if (udta < 0 || udtaEnd < 0) {
            return Tags.NONE;
        }
        int meta = findBox(moov, udta + 8, udtaEnd, "meta");
        int metaEnd = boxEnd(moov, meta);
        if (meta < 0 || metaEnd < 0) {
            return Tags.NONE;
        }
        // meta is a full box: 8-byte header + 4 bytes version/flags.
        int metaChildren = meta + 12;
        int ilst = findBox(moov, metaChildren, metaEnd, "ilst");
        int ilstEnd = boxEnd(moov, ilst);
        if (ilst < 0 || ilstEnd < 0) {
            return Tags.NONE;
        }
        float trackGain = Float.NaN;
        float trackPeak = Float.NaN;
        float albumGain = Float.NaN;
        float albumPeak = Float.NaN;
        int item = ilst + 8;
        while (item + 8 <= ilstEnd) {
            int itemEnd = boxEnd(moov, item);
            if (itemEnd <= item) {
                break;
            }
            String type = new String(moov, item + 4, 4, LATIN1);
            if ("----".equals(type)) {
                String mean = "";
                String name = "";
                String value = null;
                int child = item + 8;
                while (child + 8 <= itemEnd) {
                    int childEnd = boxEnd(moov, child);
                    if (childEnd <= child) {
                        break;
                    }
                    String childType = new String(moov, child + 4, 4, LATIN1);
                    if ("mean".equals(childType) && childEnd - child > 12) {
                        mean = new String(moov, child + 12, childEnd - child - 12, UTF8);
                    } else if ("name".equals(childType) && childEnd - child > 12) {
                        name = new String(moov, child + 12, childEnd - child - 12, UTF8);
                    } else if ("data".equals(childType) && childEnd - child > 16) {
                        value = new String(moov, child + 16, childEnd - child - 16, UTF8);
                    }
                    child = childEnd;
                }
                if (value != null && name.length() > 0) {
                    String key = name.toUpperCase(java.util.Locale.US);
                    if (key.contains("REPLAYGAIN_TRACK_GAIN")) {
                        trackGain = parseGain(value);
                    } else if (key.contains("REPLAYGAIN_TRACK_PEAK")) {
                        trackPeak = parsePeak(value);
                    } else if (key.contains("R128_TRACK_GAIN")) {
                        trackGain = parseR128(value);
                    } else if (key.contains("REPLAYGAIN_ALBUM_GAIN")) {
                        albumGain = parseGain(value);
                    } else if (key.contains("REPLAYGAIN_ALBUM_PEAK")) {
                        albumPeak = parsePeak(value);
                    }
                }
            }
            item = itemEnd;
        }
        return choose(trackGain, trackPeak, albumGain, albumPeak);
    }

    // --------------------------------------------------------------- Opus

    private static Tags readOpus(RandomAccessFile raf) throws IOException {
        long length = Math.min(raf.length(), MAX_OPUS_SCAN);
        byte[] chunk = new byte[64 * 1024 + OPUS_MAGIC.length];
        long pos = 0;
        int carry = 0;
        while (pos < length) {
            raf.seek(pos);
            int read = raf.read(chunk, carry, chunk.length - carry);
            if (read <= 0) {
                break;
            }
            int available = carry + read;
            int magic = indexOf(chunk, available, OPUS_MAGIC);
            if (magic >= 0) {
                long absolute = pos - carry + magic;
                raf.seek(absolute + OPUS_MAGIC.length);
                return parseOpus(raf);
            }
            carry = Math.min(OPUS_MAGIC.length - 1, available);
            System.arraycopy(chunk, available - carry, chunk, 0, carry);
            pos += read;
        }
        return Tags.NONE;
    }

    /** Parses a buffer that starts with the OpusTags magic. */
    static Tags parseOpusTags(byte[] data) {
        int pos = OPUS_MAGIC.length;
        if (pos + 4 > data.length) {
            return Tags.NONE;
        }
        int vendorLength = le32(data, pos);
        pos += 4;
        if (vendorLength < 0 || pos + vendorLength + 4 > data.length) {
            return Tags.NONE;
        }
        pos += vendorLength;
        int count = le32(data, pos);
        pos += 4;
        Gains gains = new Gains();
        for (int i = 0; i < count; i++) {
            if (pos + 4 > data.length) {
                break;
            }
            int len = le32(data, pos);
            pos += 4;
            if (len < 0 || pos + len > data.length) {
                break;
            }
            gains.accept(new String(data, pos, len, UTF8));
            pos += len;
        }
        return gains.toTags();
    }

    /** Streaming OpusTags parser: no megabyte-sized read per track. */
    private static Tags parseOpus(RandomAccessFile raf) throws IOException {
        long length = raf.length();
        int vendorLength = readLe32(raf);
        if (vendorLength < 0 || raf.getFilePointer() + vendorLength + 4 > length) {
            return Tags.NONE;
        }
        raf.skipBytes(vendorLength);
        int count = readLe32(raf);
        Gains gains = new Gains();
        for (int i = 0; i < count; i++) {
            int len = readLe32(raf);
            if (len < 0 || raf.getFilePointer() + len > length) {
                break;
            }
            byte[] comment = new byte[len];
            raf.readFully(comment);
            gains.accept(new String(comment, UTF8));
        }
        return gains.toTags();
    }

    private static int readLe32(RandomAccessFile raf) throws IOException {
        int b0 = raf.read();
        int b1 = raf.read();
        int b2 = raf.read();
        int b3 = raf.read();
        if ((b0 | b1 | b2 | b3) < 0) {
            throw new IOException("unexpected end of tags");
        }
        return b0 | (b1 << 8) | (b2 << 16) | (b3 << 24);
    }

    /** Accumulates ReplayGain/R128 values from comment strings. */
    private static final class Gains {
        private float trackGain = Float.NaN;
        private float trackPeak = Float.NaN;
        private float albumGain = Float.NaN;
        private float albumPeak = Float.NaN;

        void accept(String comment) {
            int eq = comment.indexOf('=');
            if (eq <= 0) {
                return;
            }
            String key = comment.substring(0, eq).toUpperCase(java.util.Locale.US);
            String value = comment.substring(eq + 1);
            if (key.equals("REPLAYGAIN_TRACK_GAIN")) {
                trackGain = parseGain(value);
            } else if (key.equals("REPLAYGAIN_TRACK_PEAK")) {
                trackPeak = parsePeak(value);
            } else if (key.equals("R128_TRACK_GAIN")) {
                trackGain = parseR128(value);
            } else if (key.equals("REPLAYGAIN_ALBUM_GAIN")) {
                albumGain = parseGain(value);
            } else if (key.equals("REPLAYGAIN_ALBUM_PEAK")) {
                albumPeak = parsePeak(value);
            }
        }

        Tags toTags() {
            return choose(trackGain, trackPeak, albumGain, albumPeak);
        }
    }

    // ------------------------------------------------------------- helpers

    private static Tags choose(float trackGain, float trackPeak,
                               float albumGain, float albumPeak) {
        if (!Float.isNaN(trackGain)) {
            return new Tags(trackGain,
                    Float.isNaN(trackPeak) ? 1f : trackPeak, true);
        }
        if (!Float.isNaN(albumGain)) {
            return new Tags(albumGain,
                    Float.isNaN(albumPeak) ? 1f : albumPeak, true);
        }
        return Tags.NONE;
    }

    private static float parseGain(String value) {
        return ReplayGain.parseGainDb(value);
    }

    private static float parsePeak(String value) {
        return ReplayGain.parsePeak(value);
    }

    /** R128 gain is Q7.8 dB when written as a bare integer. */
    private static float parseR128(String value) {
        String s = value.trim();
        try {
            return Integer.parseInt(s) / 256f;
        } catch (NumberFormatException e) {
            return ReplayGain.parseGainDb(s);
        }
    }

    private static int findBox(byte[] data, int start, int end, String type) {
        int pos = start;
        int limit = Math.min(end, data.length);
        while (pos + 8 <= limit) {
            int size = (int) be32(data, pos);
            if (size < 8 || pos + size > limit) {
                return -1;
            }
            String t = new String(data, pos + 4, 4, LATIN1);
            if (type.equals(t)) {
                return pos;
            }
            pos += size;
        }
        return -1;
    }

    /** End of a box, or -1 when the header or the size is invalid. */
    private static int boxEnd(byte[] data, int boxStart) {
        if (boxStart < 0 || boxStart + 8 > data.length) {
            return -1;
        }
        long size = be32(data, boxStart);
        long end = boxStart + size;
        return size >= 8 && end <= data.length ? (int) end : -1;
    }

    private static int indexOf(byte[] haystack, int length, byte[] needle) {
        outer:
        for (int i = 0; i + needle.length <= length; i++) {
            for (int j = 0; j < needle.length; j++) {
                if (haystack[i + j] != needle[j]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }

    private static long be32(byte[] data, int offset) {
        return ((long) (data[offset] & 0xFF) << 24)
                | ((data[offset + 1] & 0xFF) << 16)
                | ((data[offset + 2] & 0xFF) << 8)
                | (data[offset + 3] & 0xFF);
    }

    private static long be64(byte[] data, int offset) {
        return (be32(data, offset) << 32) | be32(data, offset + 4);
    }

    private static int le32(byte[] data, int offset) {
        return (data[offset] & 0xFF)
                | ((data[offset + 1] & 0xFF) << 8)
                | ((data[offset + 2] & 0xFF) << 16)
                | ((data[offset + 3] & 0xFF) << 24);
    }
}
