package com.ylight.app.dsp;

import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.assertEquals;

public final class WavReaderTest {

    private static byte[] le16(int value) {
        return new byte[]{(byte) value, (byte) (value >>> 8)};
    }

    private static byte[] le32(int value) {
        return new byte[]{(byte) value, (byte) (value >>> 8),
                (byte) (value >>> 16), (byte) (value >>> 24)};
    }

    private static byte[] concat(byte[]... parts) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (byte[] part : parts) {
            out.write(part, 0, part.length);
        }
        return out.toByteArray();
    }

    private static byte[] wav(int format, int channels, int rate, int bits, byte[] data) {
        int blockAlign = channels * bits / 8;
        byte[] fmt = concat(le16(format), le16(channels), le32(rate),
                le32(rate * blockAlign), le16(blockAlign), le16(bits));
        byte[] riff = concat("WAVE".getBytes(),
                "fmt ".getBytes(), le32(fmt.length), fmt,
                "data".getBytes(), le32(data.length), data);
        return concat("RIFF".getBytes(), le32(riff.length), riff);
    }

    @Test
    public void reads16BitStereoAndAveragesToMono() throws Exception {
        byte[] data = concat(
                le16(16384), le16(0),      // +0.5 and 0 -> +0.25
                le16(-32768), le16(-32768)); // -1 and -1 -> -1
        WavReader.Wav wav = WavReader.read(wav(1, 2, 44100, 16, data));
        assertEquals(44100, wav.sampleRate);
        assertEquals(2, wav.channels);
        assertEquals(2, wav.samples.length);
        assertEquals(0.25f, wav.samples[0], 1e-4f);
        assertEquals(-1f, wav.samples[1], 1e-4f);
        assertEquals(2, wav.channelData.length);
        assertEquals(0.5f, wav.channelData[0][0], 1e-4f);
        assertEquals(0f, wav.channelData[1][0], 1e-4f);
        assertEquals(-1f, wav.channelData[0][1], 1e-4f);
        assertEquals(-1f, wav.channelData[1][1], 1e-4f);
    }

    @Test
    public void readsFloatMono() throws Exception {
        byte[] data = concat(
                le32(Float.floatToIntBits(0.25f)),
                le32(Float.floatToIntBits(-0.5f)));
        WavReader.Wav wav = WavReader.read(wav(3, 1, 48000, 32, data));
        assertEquals(48000, wav.sampleRate);
        assertEquals(1, wav.channels);
        assertEquals(0.25f, wav.samples[0], 1e-6f);
        assertEquals(-0.5f, wav.samples[1], 1e-6f);
    }

    @Test
    public void reads24Bit() throws Exception {
        byte[] data = {(byte) 0x00, (byte) 0x00, (byte) 0x40}; // 0.5
        WavReader.Wav wav = WavReader.read(wav(1, 1, 48000, 24, data));
        assertEquals(0.5f, wav.samples[0], 1e-4f);
    }

    @Test(expected = java.io.IOException.class)
    public void rejectsNonWav() throws Exception {
        WavReader.read("not a wav at all".getBytes());
    }
}
