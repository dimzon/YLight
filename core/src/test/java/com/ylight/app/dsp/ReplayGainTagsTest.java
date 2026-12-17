package com.ylight.app.dsp;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class ReplayGainTagsTest {

    private static final Charset UTF8 = Charset.forName("UTF-8");

    private static byte[] box(String type, byte[] payload) {
        byte[] out = new byte[8 + payload.length];
        putBE32(out, 0, out.length);
        for (int i = 0; i < 4; i++) {
            out[4 + i] = (byte) type.charAt(i);
        }
        System.arraycopy(payload, 0, out, 8, payload.length);
        return out;
    }

    private static byte[] concat(byte[]... parts) {
        int length = 0;
        for (byte[] part : parts) {
            length += part.length;
        }
        byte[] out = new byte[length];
        int pos = 0;
        for (byte[] part : parts) {
            System.arraycopy(part, 0, out, pos, part.length);
            pos += part.length;
        }
        return out;
    }

    private static void putBE32(byte[] data, int offset, int value) {
        data[offset] = (byte) (value >>> 24);
        data[offset + 1] = (byte) (value >>> 16);
        data[offset + 2] = (byte) (value >>> 8);
        data[offset + 3] = (byte) value;
    }

    private static byte[] le32(int value) {
        return new byte[]{(byte) value, (byte) (value >>> 8),
                (byte) (value >>> 16), (byte) (value >>> 24)};
    }

    private static byte[] freeformItem(String name, String value) {
        byte[] mean = box("mean", concat(new byte[4], "com.apple.iTunes".getBytes(UTF8)));
        byte[] nameBox = box("name", concat(new byte[4], name.getBytes(UTF8)));
        byte[] data = box("data", concat(new byte[4], new byte[4], value.getBytes(UTF8)));
        return box("----", concat(mean, nameBox, data));
    }

    private static byte[] mp4WithItems(byte[]... items) {
        byte[] ilst = box("ilst", concat(items));
        byte[] meta = box("meta", concat(new byte[4], ilst));
        byte[] udta = box("udta", meta);
        return box("moov", udta);
    }

    private static byte[] opusTags(String... comments) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            byte[] magic = "OpusTags".getBytes(UTF8);
            out.write(magic);
            byte[] vendor = "test encoder".getBytes(UTF8);
            out.write(le32(vendor.length));
            out.write(vendor);
            out.write(le32(comments.length));
            for (String comment : comments) {
                byte[] bytes = comment.getBytes(UTF8);
                out.write(le32(bytes.length));
                out.write(bytes);
            }
        } catch (java.io.IOException e) {
            throw new AssertionError(e);
        }
        return out.toByteArray();
    }

    @Test
    public void parsesMp4TrackGainAndPeak() {
        byte[] moov = mp4WithItems(
                freeformItem("REPLAYGAIN_TRACK_GAIN", "-7.25 dB"),
                freeformItem("REPLAYGAIN_TRACK_PEAK", "0.987"));
        ReplayGainTags.Tags tags = ReplayGainTags.parseMp4(moov, 8, moov.length);
        assertTrue(tags.hasGain);
        assertEquals(-7.25f, tags.gainDb, 1e-4f);
        assertEquals(0.987f, tags.peak, 1e-4f);
    }

    @Test
    public void fallsBackToAlbumGain() {
        byte[] moov = mp4WithItems(
                freeformItem("REPLAYGAIN_ALBUM_GAIN", "-5.5 dB"),
                freeformItem("REPLAYGAIN_ALBUM_PEAK", "0.8"));
        ReplayGainTags.Tags tags = ReplayGainTags.parseMp4(moov, 8, moov.length);
        assertTrue(tags.hasGain);
        assertEquals(-5.5f, tags.gainDb, 1e-4f);
    }

    @Test
    public void parsesR128Q78() {
        byte[] moov = mp4WithItems(freeformItem("R128_TRACK_GAIN", "-512"));
        ReplayGainTags.Tags tags = ReplayGainTags.parseMp4(moov, 8, moov.length);
        assertTrue(tags.hasGain);
        assertEquals(-2f, tags.gainDb, 1e-4f);
    }

    @Test
    public void parsesOpusComments() {
        byte[] data = opusTags(
                "REPLAYGAIN_TRACK_GAIN=-6.50 dB",
                "REPLAYGAIN_TRACK_PEAK=0.95",
                "ARTIST=someone");
        ReplayGainTags.Tags tags = ReplayGainTags.parseOpusTags(data);
        assertTrue(tags.hasGain);
        assertEquals(-6.5f, tags.gainDb, 1e-4f);
        assertEquals(0.95f, tags.peak, 1e-4f);
    }

    @Test
    public void parsesOpusR128Gain() {
        byte[] data = opusTags("R128_TRACK_GAIN=-256");
        ReplayGainTags.Tags tags = ReplayGainTags.parseOpusTags(data);
        assertTrue(tags.hasGain);
        assertEquals(-1f, tags.gainDb, 1e-4f);
    }

    @Test
    public void malformedItemDoesNotThrow() {
        byte[] mean = box("mean", concat(new byte[4], "com.apple.iTunes".getBytes(UTF8)));
        byte[] name = box("name", concat(new byte[4], "REPLAYGAIN_TRACK_GAIN".getBytes(UTF8)));
        byte[] data = box("data", new byte[2]); // payload shorter than the header prefix
        byte[] malformed = box("moov", box("udta",
                box("meta", concat(new byte[4], box("ilst", box("----",
                        concat(mean, name, data)))))));
        assertFalse(ReplayGainTags.parseMp4(malformed, 8, malformed.length).hasGain);
    }

    @Test
    public void oversizedBoxIsRejected() {
        byte[] moov = mp4WithItems(freeformItem("REPLAYGAIN_TRACK_GAIN", "-1 dB"));
        moov[8] = (byte) 0x7f; // udta size now runs past the buffer
        assertFalse(ReplayGainTags.parseMp4(moov, 8, moov.length).hasGain);
    }

    @Test
    public void missingTagsAreNone() {
        assertFalse(ReplayGainTags.parseOpusTags(opusTags("ARTIST=x")).hasGain);
        byte[] moov = mp4WithItems();
        assertFalse(ReplayGainTags.parseMp4(moov, 8, moov.length).hasGain);
    }

    private static File tempDir() {
        String[] candidates = {System.getProperty("java.io.tmpdir"), ".",
                "/data/local/tmp"};
        for (String candidate : candidates) {
            if (candidate == null) {
                continue;
            }
            File dir = new File(candidate);
            if (dir.isDirectory() && dir.canWrite()) {
                return dir;
            }
        }
        return null;
    }

    @Test
    public void readsTagsFromFiles() throws Exception {
        File dir = tempDir();
        org.junit.Assume.assumeTrue("no writable temp dir", dir != null);
        File m4a = File.createTempFile("ylight-rg", ".m4a", dir);
        File opus = File.createTempFile("ylight-rg", ".opus", dir);
        try {
            byte[] moov = mp4WithItems(freeformItem("REPLAYGAIN_TRACK_GAIN", "-3.0 dB"));
            try (FileOutputStream out = new FileOutputStream(m4a)) {
                out.write(moov);
            }
            ReplayGainTags.Tags fromM4a = ReplayGainTags.read(m4a);
            assertTrue(fromM4a.hasGain);
            assertEquals(-3f, fromM4a.gainDb, 1e-4f);

            try (FileOutputStream out = new FileOutputStream(opus)) {
                out.write(opusTags("REPLAYGAIN_TRACK_GAIN=-4.5 dB"));
            }
            ReplayGainTags.Tags fromOpus = ReplayGainTags.read(opus);
            assertTrue(fromOpus.hasGain);
            assertEquals(-4.5f, fromOpus.gainDb, 1e-4f);
        } finally {
            m4a.delete();
            opus.delete();
        }
    }
}
