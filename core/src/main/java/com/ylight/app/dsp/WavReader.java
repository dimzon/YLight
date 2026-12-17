package com.ylight.app.dsp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/**
 * Minimal RIFF/WAVE reader for impulse responses: PCM 8/16/24/32-bit and
 * IEEE float 32-bit, plain or WAVE_FORMAT_EXTENSIBLE. Multi-channel files are
 * averaged to mono, which is what a headphone/room correction IR needs.
 */
public final class WavReader {

    private static final int MAX_SAMPLES = 1 << 21;
    private static final Charset LATIN1 = Charset.forName("ISO-8859-1");

    private WavReader() {
    }

    public static final class Wav {
        /** Channel-averaged mono samples (what most DSP stages want). */
        public final float[] samples;
        /** Original per-channel samples, e.g. the two ears of an HRIR. */
        public final float[][] channelData;
        public final int sampleRate;
        public final int channels;

        Wav(float[] samples, float[][] channelData, int sampleRate, int channels) {
            this.samples = samples;
            this.channelData = channelData;
            this.sampleRate = sampleRate;
            this.channels = channels;
        }
    }

    public static Wav read(InputStream in) throws IOException {
        // One growable buffer: no ByteArrayOutputStream + toByteArray() copy.
        long limit = MAX_SAMPLES * 8L + 4096;
        byte[] data = new byte[64 * 1024];
        int size = 0;
        byte[] chunk = new byte[8192];
        int read;
        while ((read = in.read(chunk)) > 0) {
            if (size + (long) read > limit) {
                throw new IOException("wav too large");
            }
            if (size + read > data.length) {
                data = java.util.Arrays.copyOf(data, (int) Math.min(limit,
                        Math.max(data.length * 2L, size + (long) read)));
            }
            System.arraycopy(chunk, 0, data, size, read);
            size += read;
        }
        return read(data, size);
    }

    static Wav read(byte[] data) throws IOException {
        return read(data, data.length);
    }

    static Wav read(byte[] data, int length) throws IOException {
        if (length < 12
                || !"RIFF".equals(tag(data, 0))
                || !"WAVE".equals(tag(data, 8))) {
            throw new IOException("not a RIFF/WAVE file");
        }
        int pos = 12;
        int format = -1;
        int channels = -1;
        int sampleRate = -1;
        int bits = -1;
        int dataOffset = -1;
        int dataLength = -1;
        while (pos + 8 <= length) {
            String id = tag(data, pos);
            int size = le32(data, pos + 4);
            int payload = pos + 8;
            if (size < 0 || payload + (long) size > length) {
                size = length - payload;
            }
            if ("fmt ".equals(id)) {
                format = le16(data, payload);
                channels = le16(data, payload + 2);
                sampleRate = le32(data, payload + 4);
                bits = le16(data, payload + 14);
                if (format == 0xFFFE && size >= 26) {
                    // WAVE_FORMAT_EXTENSIBLE: the actual format is the first
                    // two bytes of the SubFormat GUID.
                    format = le16(data, payload + 24);
                }
            } else if ("data".equals(id)) {
                dataOffset = payload;
                dataLength = size;
            }
            pos = payload + size + (size & 1);
        }
        if (format < 0 || channels <= 0 || sampleRate <= 0 || bits <= 0
                || dataOffset < 0) {
            throw new IOException("incomplete wav");
        }
        int bytesPerSample = bits / 8;
        if (bytesPerSample <= 0) {
            throw new IOException("bad bits " + bits);
        }
        int frames = dataLength / (bytesPerSample * channels);
        if (frames > MAX_SAMPLES) {
            throw new IOException("wav too long: " + frames + " frames");
        }
        float[] mono = new float[frames];
        float[][] perChannel = new float[channels][frames];
        for (int n = 0; n < frames; n++) {
            float sum = 0;
            for (int c = 0; c < channels; c++) {
                int offset = dataOffset + (n * channels + c) * bytesPerSample;
                float v = sample(data, offset, format, bits);
                perChannel[c][n] = v;
                sum += v;
            }
            mono[n] = sum / channels;
        }
        return new Wav(mono, perChannel, sampleRate, channels);
    }

    private static float sample(byte[] data, int offset, int format, int bits) {
        if (format == 3) {
            if (bits == 32) {
                return Float.intBitsToFloat(le32(data, offset));
            }
            if (bits == 64) {
                long v = (le32(data, offset) & 0xFFFFFFFFL)
                        | ((long) le32(data, offset + 4) << 32);
                return (float) Double.longBitsToDouble(v);
            }
            return 0f;
        }
        switch (bits) {
            case 8:
                return ((data[offset] & 0xFF) - 128) / 128f;
            case 16:
                return (short) le16(data, offset) / 32768f;
            case 24: {
                int v = (data[offset] & 0xFF)
                        | ((data[offset + 1] & 0xFF) << 8)
                        | ((data[offset + 2] & 0xFF) << 16);
                if ((v & 0x800000) != 0) {
                    v |= 0xFF000000;
                }
                return v / 8388608f;
            }
            case 32: {
                int v = le32(data, offset);
                return v / 2147483648f;
            }
            default:
                return 0f;
        }
    }

    private static String tag(byte[] data, int offset) {
        return new String(data, offset, 4, LATIN1);
    }

    private static int le16(byte[] data, int offset) {
        return (data[offset] & 0xFF) | ((data[offset + 1] & 0xFF) << 8);
    }

    private static int le32(byte[] data, int offset) {
        return (data[offset] & 0xFF)
                | ((data[offset + 1] & 0xFF) << 8)
                | ((data[offset + 2] & 0xFF) << 16)
                | ((data[offset + 3] & 0xFF) << 24);
    }
}
