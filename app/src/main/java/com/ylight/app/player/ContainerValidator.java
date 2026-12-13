package com.ylight.app.player;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * Probe a downloaded/cached media file with the same extractors
 * the player uses: it must sniff as a container and reach at
 * least one track format (or sample). Catches truncated files,
 * franken-resumes and error bodies saved as media before they
 * are registered in the download/cache indexes.
 */
public final class ContainerValidator {

    private ContainerValidator() {
    }

    public static boolean isPlayable(File file, String mimeType) {
        if (file == null || !file.exists() || file.length() == 0) {
            return false;
        }
        boolean webm = mimeType != null && mimeType.contains("webm");
        // Mirror the player's extractor set: googlevideo MP4s are fragmented
        // (ftyp "dash"), which Mp4Extractor.sniff rejects in media3 1.4
        // (sniffUnfragmented) but FragmentedMp4Extractor handles. The probe
        // deliberately skips sniff() and goes straight to init+read: a wrong
        // container reaches END/error without emitting a format, and
        // Matroska sniff otherwise scans the whole file for the EBML magic.
        Extractor[] extractors = webm
                ? new Extractor[]{new MatroskaExtractor(), new Mp4Extractor(),
                        new FragmentedMp4Extractor()}
                : new Extractor[]{new FragmentedMp4Extractor(), new Mp4Extractor(),
                        new MatroskaExtractor()};
        for (Extractor extractor : extractors) {
            if (probe(file, extractor)) {
                return true;
            }
        }
        return false;
    }

    /** Container mime from the file header (EBML magic or MP4 ftyp), or null. */
    public static String sniffMimeType(File file) {
        try (FileInputStream in = new FileInputStream(file)) {
            byte[] head = new byte[8];
            if (in.read(head) < 8) {
                return null;
            }
            if ((head[0] & 0xFF) == 0x1A && (head[1] & 0xFF) == 0x45
                    && (head[2] & 0xFF) == 0xDF && (head[3] & 0xFF) == 0xA3) {
                return "audio/webm";
            }
            if (head[4] == 'f' && head[5] == 't' && head[6] == 'y' && head[7] == 'p') {
                return "audio/mp4";
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static boolean probe(File file, Extractor extractor) {
        RandomAccessFile raf = null;
        try {
            raf = new RandomAccessFile(file, "r");
            final RandomAccessFile rafRef = raf;
            DataReader reader = new DataReader() {
                @Override
                public int read(byte[] buffer, int offset, int length) throws IOException {
                    return rafRef.read(buffer, offset, length);
                }
            };
            ExtractorInput input = new DefaultExtractorInput(reader, file.length(), 0);
            CountingOutput out = new CountingOutput();
            extractor.init(out);
            PositionHolder pos = new PositionHolder();
            for (int i = 0; i < 20000; i++) {
                if (out.formats > 0) {
                    return true;
                }
                int result = extractor.read(input, pos);
                if (result == Extractor.RESULT_END_OF_INPUT) {
                    break;
                }
                if (result == Extractor.RESULT_SEEK) {
                    try {
                        input.setRetryPosition(pos.position, null);
                    } catch (Exception e) {
                        break;
                    }
                }
            }
            return out.formats > 0 || out.samples > 0;
        } catch (Exception e) {
            return false;
        } finally {
            try {
                extractor.release();
            } catch (Exception ignored) {
            }
            if (raf != null) {
                try {
                    raf.close();
                } catch (Exception ignored) {
                }
            }
        }
    }

    private static final class CountingOutput implements ExtractorOutput {
        final CountingTrackOutput trackOutput = new CountingTrackOutput(this);
        int formats;
        int samples;

        @Override
        public TrackOutput track(int type, int flags) {
            return trackOutput;
        }

        @Override
        public void endTracks() {
        }

        @Override
        public void seekMap(SeekMap seekMap) {
        }
    }

    private static final class CountingTrackOutput implements TrackOutput {
        private final CountingOutput owner;

        CountingTrackOutput(CountingOutput owner) {
            this.owner = owner;
        }

        @Override
        public void format(Format format) {
            owner.formats++;
        }

        @Override
        public int sampleData(DataReader input, int length,
                              boolean allowEndOfStream, int sampleDataPart)
                throws IOException {
            byte[] buffer = new byte[8192];
            int remaining = length;
            while (remaining > 0) {
                int read = input.read(buffer, 0, Math.min(buffer.length, remaining));
                if (read == -1) {
                    break;
                }
                remaining -= read;
            }
            owner.samples++;
            return length - remaining;
        }

        @Override
        public void sampleData(ParsableByteArray data, int length, int offset) {
            owner.samples++;
            data.skipBytes(length);
        }

        @Override
        public void sampleMetadata(long timeUs, int flags, int size, int offset,
                                   CryptoData cryptoData) {
            owner.samples++;
        }
    }
}
