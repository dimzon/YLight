package com.ylight.app.player;

import android.media.AudioFormat;
import android.media.MediaCodec;
import android.media.MediaFormat;

import androidx.media3.common.C;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;

import com.ylight.app.innertube.Track;
import com.ylight.app.pcm.PcmSource;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * Android {@link PcmSource}: Media3 Extractor (container demux) + MediaCodec
 * (audio decode), reading from a Media3 DataSource (file/cache/HTTP/SABR).
 *
 * <p>Synchronous pull loop on the decoder worker thread: extractor -> encoded
 * access units -> MediaCodec -> float PCM in the source's native sample rate
 * and channel layout. Seeking reopens the DataSource at the extractor's seek
 * point (or forward-drops decoded frames when the container is unseekable).
 */
final class AndroidPcmSource implements PcmSource {

    /** Creates a fresh unopened DataSource for this source's URI. */
    interface DataSourceProvider {
        DataSource create();
        android.net.Uri uri();
    }

    private static final int SAMPLE_DATA_SCRATCH = 64 * 1024;

    private final Track track;
    private final DataSourceProvider dataSourceProvider;
    private final long startPositionMs;
    private final Object resourceLock = new Object();

    private int sampleRate;
    private int channels;
    private long durationMs = -1;
    private int formatBitrate;
    private String formatCodecs;
    private String formatSampleMimeType;

    private DataSource dataSource;
    private Extractor extractor;
    private ExtractorInput extractorInput;
    private final PositionHolder positionHolder = new PositionHolder();
    private boolean extractorEos;
    private boolean formatFound;
    private boolean seekMapReported;

    private long dropBeforeUs = -1;
    private long dropOutputFrames;

    private MediaCodec codec;
    private boolean codecStarted;
    private int pcmEncoding = AudioFormat.ENCODING_PCM_16BIT;
    private int codecOutputChannels;
    private int codecOutputRate;
    private boolean codecEosQueued;
    private boolean codecEosReceived;
    private final MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();

    private final AudioTrackOutput audioOutput = new AudioTrackOutput();
    private final DiscardTrackOutput discardOutput = new DiscardTrackOutput();
    private final ArrayDeque<EncodedSample> encoded = new ArrayDeque<EncodedSample>();

    private byte[] sampleData = new byte[SAMPLE_DATA_SCRATCH];
    private int sampleDataLen;
    private byte[] sampleScratch = new byte[SAMPLE_DATA_SCRATCH];

    private float[] decoded = new float[0];
    private int decodedPos;
    private int decodedLimit;
    private float[] convertScratch = new float[0];

    private volatile boolean closeRequested;
    private volatile boolean readActive;
    private boolean resourcesReleased;

    AndroidPcmSource(Track track, DataSourceProvider provider, long startPositionMs)
            throws IOException {
        this.track = track;
        this.dataSourceProvider = provider;
        this.startPositionMs = Math.max(0L, startPositionMs);
        try {
            openExtractorAndCodec();
        } catch (IOException | RuntimeException e) {
            releaseResources();
            throw e;
        }
    }

    @Override
    public int sampleRate() {
        return sampleRate;
    }

    @Override
    public int channels() {
        return channels;
    }

    @Override
    public long durationMs() {
        return durationMs;
    }

    int formatBitrate() {
        return formatBitrate;
    }

    String formatCodecs() {
        return formatCodecs;
    }

    String formatSampleMimeType() {
        return formatSampleMimeType;
    }

    @Override
    public int read(float[] out, int maxFrames) throws IOException {
        if (maxFrames <= 0) {
            return 0;
        }
        readActive = true;
        try {
            while (!closeRequested) {
                // Serve already-decoded frames first.
                if (decodedLimit > decodedPos) {
                    int availFrames = (decodedLimit - decodedPos) / channels;
                    if (availFrames > 0) {
                        int n = Math.min(maxFrames, availFrames);
                        System.arraycopy(decoded, decodedPos, out, 0, n * channels);
                        decodedPos += n * channels;
                        if (decodedPos >= decodedLimit) {
                            decodedPos = 0;
                            decodedLimit = 0;
                        }
                        return n;
                    }
                    decodedPos = 0;
                    decodedLimit = 0;
                }
                if (codecEosReceived) {
                    return -1;
                }

                boolean didWork = false;
                // Drain decoder output.
                while (drainCodecOutputOnce(0)) {
                    didWork = true;
                }
                if (decodedLimit > decodedPos) {
                    continue;
                }

                // Feed encoded access units into the decoder.
                while (feedCodecInputOnce()) {
                    didWork = true;
                }

                // Pull more samples from the extractor when we have room.
                if (encoded.isEmpty() && !extractorEos) {
                    didWork |= readExtractorOnce();
                }

                // Signal EOS to the decoder once the extractor is done.
                if (extractorEos && encoded.isEmpty() && !codecEosQueued) {
                    didWork |= queueCodecEos();
                }

                while (drainCodecOutputOnce(0)) {
                    didWork = true;
                }
                if (decodedLimit > decodedPos) {
                    continue;
                }
                if (codecEosReceived) {
                    return -1;
                }
                if (!didWork) {
                    // Wait briefly for the decoder to make progress.
                    if (drainCodecOutputOnce(2000)) {
                        continue;
                    }
                    if (extractorEos && encoded.isEmpty() && codecEosQueued
                            && codecEosReceived) {
                        return -1;
                    }
                    // Nothing to feed and nothing decoded: avoid a hot spin.
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return -1;
                    }
                }
            }
            return -1;
        } finally {
            readActive = false;
            if (closeRequested) {
                releaseResources();
            }
        }
    }

    @Override
    public void close() {
        closeRequested = true;
        // Closing the DataSource unblocks a in-flight network read.
        DataSource ds;
        synchronized (resourceLock) {
            ds = dataSource;
        }
        if (ds != null) {
            try {
                ds.close();
            } catch (Exception ignored) {
            }
        }
        if (!readActive) {
            releaseResources();
        }
    }

    // ------------------------------------------------------------- open/init

    private void openExtractorAndCodec() throws IOException {
        openDataSourceAt(0L);

        Extractor[] candidates = new DefaultExtractorsFactory().createExtractors();
        Extractor selected = null;
        for (Extractor candidate : candidates) {
            extractorInput.resetPeekPosition();
            try {
                if (candidate.sniff(extractorInput)) {
                    selected = candidate;
                    break;
                }
            } catch (IOException e) {
                throw e;
            }
        }
        if (selected == null) {
            throw new IOException("Unrecognized audio container for " + track.videoId);
        }
        extractor = selected;
        // The extractor owns its input from this point.
        extractor.init(new ExtractorOutputImpl());
        formatFound = false;
        seekMapReported = false;
        extractorEos = false;

        // Read headers until the audio format is known.
        int guard = 0;
        while (!formatFound && !extractorEos && guard++ < 100000) {
            readExtractorOnce();
        }
        if (!formatFound || audioOutput.format == null) {
            throw new IOException("No audio track found for " + track.videoId);
        }
        Format format = audioOutput.format;
        if (format.sampleMimeType == null || format.sampleRate <= 0
                || format.channelCount <= 0) {
            throw new IOException("Unsupported audio format " + format.sampleMimeType
                    + " rate=" + format.sampleRate + " ch=" + format.channelCount);
        }
        sampleRate = format.sampleRate;
        channels = format.channelCount <= 2 ? format.channelCount : 2;
        formatBitrate = format.bitrate > 0 ? format.bitrate : format.averageBitrate;
        formatCodecs = format.codecs;
        formatSampleMimeType = format.sampleMimeType;

        long targetUs = startPositionMs * 1000L;
        if (startPositionMs > 0) {
            SeekMap map = audioOutput.seekMap;
            if (map != null && map.isSeekable()) {
                SeekPoint point = map.getSeekPoints(targetUs).first;
                encoded.clear();
                sampleDataLen = 0;
                openExtractorInputAt(point.position);
                extractor.seek(point.position, point.timeUs);
                dropBeforeUs = targetUs;
            } else {
                // Unseekable container: decode from the start and drop frames.
                dropOutputFrames = Math.round(startPositionMs * sampleRate / 1000.0);
            }
        }

        configureCodec(format);
        android.util.Log.i("PcmSource", "opened " + track.videoId
                + " rate=" + sampleRate + " ch=" + channels
                + " dur=" + durationMs + " mime=" + format.sampleMimeType);
    }

    private void configureCodec(Format format) throws IOException {
        MediaFormat mediaFormat = MediaFormat.createAudioFormat(
                format.sampleMimeType, format.sampleRate, format.channelCount);
        if (format.initializationData != null) {
            for (int i = 0; i < format.initializationData.size(); i++) {
                mediaFormat.setByteBuffer("csd-" + i,
                        ByteBuffer.wrap(format.initializationData.get(i)));
            }
        }
        if (format.averageBitrate > 0) {
            mediaFormat.setInteger(MediaFormat.KEY_BIT_RATE,
                    (int) Math.min(Integer.MAX_VALUE, format.averageBitrate));
        }
        try {
            codec = MediaCodec.createDecoderByType(format.sampleMimeType);
            codec.configure(mediaFormat, null, null, 0);
            codec.start();
            codecStarted = true;
        } catch (Exception e) {
            throw new IOException("MediaCodec init failed for "
                    + format.sampleMimeType + ": " + e, e);
        }
        codecOutputChannels = format.channelCount <= 2 ? format.channelCount : 2;
        codecOutputRate = format.sampleRate;
    }

    // ------------------------------------------------------------ data source

    private void openDataSourceAt(long bytePosition) throws IOException {
        if (dataSource != null) {
            try {
                dataSource.close();
            } catch (Exception ignored) {
            }
            dataSource = null;
        }
        DataSource ds = dataSourceProvider.create();
        long opened = ds.open(new DataSpec(dataSourceProvider.uri(), bytePosition,
                C.LENGTH_UNSET));
        long length = opened;
        if (length != C.LENGTH_UNSET) {
            length += bytePosition;
        }
        synchronized (resourceLock) {
            dataSource = ds;
        }
        extractorInput = new DefaultExtractorInput(ds, bytePosition, length);
        positionHolder.position = bytePosition;
    }

    private void openExtractorInputAt(long bytePosition) throws IOException {
        openDataSourceAt(bytePosition);
        positionHolder.position = bytePosition;
    }

    // -------------------------------------------------------------- extractor

    private boolean readExtractorOnce() throws IOException {
        if (extractorEos) {
            return false;
        }
        int result;
        try {
            result = extractor.read(extractorInput, positionHolder);
        } catch (EOFException e) {
            extractorEos = true;
            return true;
        }
        if (result == Extractor.RESULT_SEEK) {
            openExtractorInputAt(positionHolder.position);
            return true;
        }
        if (result == Extractor.RESULT_END_OF_INPUT) {
            extractorEos = true;
            return true;
        }
        return true;
    }

    // ---------------------------------------------------------------- samples

    private void enqueueSample(byte[] data, long timeUs, int flags) {
        if (dropBeforeUs >= 0 && timeUs < dropBeforeUs) {
            return;
        }
        if ((flags & C.BUFFER_FLAG_END_OF_STREAM) != 0) {
            extractorEos = true;
            return;
        }
        encoded.addLast(new EncodedSample(data, timeUs, flags));
    }

    private boolean feedCodecInputOnce() throws IOException {
        if (!codecStarted || encoded.isEmpty() || codecEosQueued) {
            return false;
        }
        int inputIndex;
        try {
            inputIndex = codec.dequeueInputBuffer(0);
        } catch (Exception e) {
            throw new IOException("dequeueInputBuffer failed: " + e, e);
        }
        if (inputIndex < 0) {
            return false;
        }
        EncodedSample sample = encoded.peekFirst();
        ByteBuffer input = codec.getInputBuffer(inputIndex);
        if (input == null) {
            return false;
        }
        if (sample.data.length > input.capacity()) {
            throw new IOException("Encoded sample too large for decoder input: "
                    + sample.data.length + " > " + input.capacity());
        }
        input.clear();
        input.put(sample.data);
        int flags = sample.flags & (MediaCodec.BUFFER_FLAG_KEY_FRAME
                | MediaCodec.BUFFER_FLAG_END_OF_STREAM);
        try {
            codec.queueInputBuffer(inputIndex, 0, sample.data.length,
                    sample.timeUs, flags);
        } catch (Exception e) {
            throw new IOException("queueInputBuffer failed: " + e, e);
        }
        encoded.removeFirst();
        return true;
    }

    private boolean queueCodecEos() throws IOException {
        if (!codecStarted || codecEosQueued) {
            return false;
        }
        int inputIndex;
        try {
            inputIndex = codec.dequeueInputBuffer(0);
        } catch (Exception e) {
            throw new IOException("dequeueInputBuffer(EOS) failed: " + e, e);
        }
        if (inputIndex < 0) {
            return false;
        }
        try {
            codec.queueInputBuffer(inputIndex, 0, 0, 0L,
                    MediaCodec.BUFFER_FLAG_END_OF_STREAM);
        } catch (Exception e) {
            throw new IOException("queueInputBuffer(EOS) failed: " + e, e);
        }
        codecEosQueued = true;
        return true;
    }

    private boolean drainCodecOutputOnce(long timeoutUs) throws IOException {
        if (!codecStarted) {
            return false;
        }
        int outputIndex;
        try {
            outputIndex = codec.dequeueOutputBuffer(bufferInfo, timeoutUs);
        } catch (Exception e) {
            throw new IOException("dequeueOutputBuffer failed: " + e, e);
        }
        if (outputIndex == MediaCodec.INFO_TRY_AGAIN_LATER) {
            return false;
        }
        if (outputIndex == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
            updateOutputFormat();
            return true;
        }
        if (outputIndex == MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED) {
            return true;
        }
        if (outputIndex < 0) {
            return false;
        }
        ByteBuffer output = codec.getOutputBuffer(outputIndex);
        boolean eos = (bufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0;
        if (output != null && bufferInfo.size > 0) {
            output.position(bufferInfo.offset);
            output.limit(bufferInfo.offset + bufferInfo.size);
            convertPcm(output);
        }
        try {
            codec.releaseOutputBuffer(outputIndex, false);
        } catch (Exception e) {
            throw new IOException("releaseOutputBuffer failed: " + e, e);
        }
        if (eos) {
            codecEosReceived = true;
            codecEosQueued = true;
        }
        return true;
    }

    private void updateOutputFormat() {
        MediaFormat out = codec.getOutputFormat();
        if (out.containsKey(MediaFormat.KEY_PCM_ENCODING)) {
            pcmEncoding = out.getInteger(MediaFormat.KEY_PCM_ENCODING);
        }
        if (out.containsKey(MediaFormat.KEY_CHANNEL_COUNT)) {
            codecOutputChannels = out.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
        }
        if (out.containsKey(MediaFormat.KEY_SAMPLE_RATE)) {
            codecOutputRate = out.getInteger(MediaFormat.KEY_SAMPLE_RATE);
        }
    }

    private void convertPcm(ByteBuffer buffer) {
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        int outChannels = channels;
        int srcChannels = codecOutputChannels > 0 ? codecOutputChannels : outChannels;
        int bytesPerSample = bytesPerSample(pcmEncoding);
        if (bytesPerSample <= 0) {
            // Unknown encoding: treat as 16-bit.
            bytesPerSample = 2;
            pcmEncoding = AudioFormat.ENCODING_PCM_16BIT;
        }
        int bytesPerFrame = bytesPerSample * srcChannels;
        int frames = buffer.remaining() / bytesPerFrame;
        if (frames <= 0) {
            return;
        }
        float[] converted = new float[frames * outChannels];
        int pos = buffer.position();
        for (int f = 0; f < frames; f++) {
            int base = pos + f * bytesPerFrame;
            float l;
            float r;
            if (srcChannels == 1) {
                l = readFloat(buffer, base, pcmEncoding);
                r = l;
            } else {
                l = readFloat(buffer, base, pcmEncoding);
                r = readFloat(buffer, base + bytesPerSample, pcmEncoding);
            }
            if (outChannels == 1) {
                converted[f] = (l + r) * 0.5f;
            } else {
                converted[f * 2] = l;
                converted[f * 2 + 1] = r;
            }
        }
        int offsetFrames = 0;
        if (dropOutputFrames > 0) {
            offsetFrames = (int) Math.min(dropOutputFrames, frames);
            dropOutputFrames -= offsetFrames;
        }
        int samplesToAppend = (frames - offsetFrames) * outChannels;
        if (samplesToAppend <= 0) {
            return;
        }
        if (decodedPos > 0) {
            int remaining = decodedLimit - decodedPos;
            System.arraycopy(decoded, decodedPos, decoded, 0, remaining);
            decodedPos = 0;
            decodedLimit = remaining;
        }
        int need = decodedLimit + samplesToAppend;
        if (decoded.length < need) {
            int grown = Math.max(need, decoded.length + decoded.length / 2 + 4096);
            decoded = Arrays.copyOf(decoded, grown);
        }
        System.arraycopy(converted, offsetFrames * outChannels,
                decoded, decodedLimit, samplesToAppend);
        decodedLimit += samplesToAppend;
    }

    private static int bytesPerSample(int encoding) {
        switch (encoding) {
            case AudioFormat.ENCODING_PCM_8BIT:
                return 1;
            case AudioFormat.ENCODING_PCM_16BIT:
                return 2;
            case AudioFormat.ENCODING_PCM_FLOAT:
            case AudioFormat.ENCODING_PCM_32BIT:
                return 4;
            case 21: // ENCODING_PCM_24BIT_PACKED (API 31 constant)
                return 3;
            default:
                return 0;
        }
    }

    private static float readFloat(ByteBuffer buffer, int offset, int encoding) {
        switch (encoding) {
            case AudioFormat.ENCODING_PCM_8BIT:
                return ((buffer.get(offset) & 0xFF) - 128) / 128f;
            case AudioFormat.ENCODING_PCM_16BIT:
                return buffer.getShort(offset) / 32768f;
            case AudioFormat.ENCODING_PCM_FLOAT:
                return buffer.getFloat(offset);
            case AudioFormat.ENCODING_PCM_32BIT:
                return buffer.getInt(offset) / 2147483648f;
            case 21: { // 24-bit packed little endian
                int b0 = buffer.get(offset) & 0xFF;
                int b1 = buffer.get(offset + 1) & 0xFF;
                int b2 = buffer.get(offset + 2);
                int v = (b2 << 16) | (b1 << 8) | b0;
                return v / 8388608f;
            }
            default:
                return 0f;
        }
    }

    private void releaseResources() {
        synchronized (resourceLock) {
            if (resourcesReleased) {
                return;
            }
            resourcesReleased = true;
        }
        if (codec != null) {
            try {
                if (codecStarted) {
                    codec.stop();
                }
            } catch (Exception ignored) {
            }
            try {
                codec.release();
            } catch (Exception ignored) {
            }
            codec = null;
            codecStarted = false;
        }
        if (extractor != null) {
            try {
                extractor.release();
            } catch (Exception ignored) {
            }
            extractor = null;
        }
        DataSource ds;
        synchronized (resourceLock) {
            ds = dataSource;
            dataSource = null;
        }
        if (ds != null) {
            try {
                ds.close();
            } catch (Exception ignored) {
            }
        }
    }

    // -------------------------------------------------------- extractor sink

    private final class ExtractorOutputImpl implements ExtractorOutput {
        @Override
        public TrackOutput track(int id, int type) {
            if (type == C.TRACK_TYPE_AUDIO) {
                return audioOutput;
            }
            return discardOutput;
        }

        @Override
        public void endTracks() {
        }

        @Override
        public void seekMap(SeekMap seekMap) {
            audioOutput.seekMap = seekMap;
            seekMapReported = true;
            long durationUs = seekMap.getDurationUs();
            if (durationUs != C.TIME_UNSET) {
                durationMs = durationUs / 1000L;
            }
        }
    }

    private final class AudioTrackOutput implements TrackOutput {
        Format format;
        SeekMap seekMap;

        @Override
        public void format(Format format) {
            if (format == null) {
                return;
            }
            if (format.sampleMimeType != null && format.sampleMimeType.startsWith("audio/")) {
                this.format = format;
                formatFound = true;
            }
        }

        @Override
        public int sampleData(DataReader input, int length, boolean allowEndOfInput,
                              int sampleDataPart) throws IOException {
            return readSampleData(input, length, allowEndOfInput);
        }

        @Override
        public void sampleData(ParsableByteArray data, int length, int sampleDataPart) {
            ensureSampleCapacity(sampleDataLen + length);
            data.readBytes(sampleData, sampleDataLen, length);
            sampleDataLen += length;
        }

        @Override
        public void sampleMetadata(long timeUs, int flags, int size, int offset,
                                   CryptoData cryptoData) {
            int end = sampleDataLen - offset;
            int start = end - size;
            if (start < 0 || size < 0 || end > sampleDataLen) {
                // Corrupt extractor accounting: reset to stay safe.
                sampleDataLen = 0;
                return;
            }
            byte[] data = Arrays.copyOfRange(sampleData, start, end);
            // Consume the sample (offset is normally zero).
            if (start == 0) {
                sampleDataLen = 0;
            } else if (end < sampleDataLen) {
                System.arraycopy(sampleData, end, sampleData, 0, sampleDataLen - end);
                sampleDataLen -= end;
            } else {
                sampleDataLen = start;
            }
            enqueueSample(data, timeUs, flags);
        }
    }

    private static final class DiscardTrackOutput implements TrackOutput {
        private byte[] scratch = new byte[16 * 1024];

        @Override
        public void format(Format format) {
        }

        @Override
        public int sampleData(DataReader input, int length, boolean allowEndOfInput,
                              int sampleDataPart) throws IOException {
            int total = 0;
            while (total < length) {
                int want = Math.min(length - total, scratch.length);
                int read = input.read(scratch, 0, want);
                if (read == C.RESULT_END_OF_INPUT) {
                    if (allowEndOfInput && total == 0) {
                        return C.RESULT_END_OF_INPUT;
                    }
                    if (allowEndOfInput) {
                        return total;
                    }
                    throw new EOFException();
                }
                total += read;
            }
            return total;
        }

        @Override
        public void sampleData(ParsableByteArray data, int length, int sampleDataPart) {
            data.skipBytes(length);
        }

        @Override
        public void sampleMetadata(long timeUs, int flags, int size, int offset,
                                   CryptoData cryptoData) {
        }
    }

    private int readSampleData(DataReader input, int length, boolean allowEndOfInput)
            throws IOException {
        int total = 0;
        while (total < length) {
            int want = Math.min(length - total, sampleScratch.length);
            int read = input.read(sampleScratch, 0, want);
            if (read == C.RESULT_END_OF_INPUT) {
                if (allowEndOfInput && total == 0) {
                    return C.RESULT_END_OF_INPUT;
                }
                if (allowEndOfInput) {
                    break;
                }
                throw new EOFException();
            }
            ensureSampleCapacity(sampleDataLen + read);
            System.arraycopy(sampleScratch, 0, sampleData, sampleDataLen, read);
            sampleDataLen += read;
            total += read;
        }
        return total;
    }

    private void ensureSampleCapacity(int needed) {
        if (sampleData.length < needed) {
            sampleData = Arrays.copyOf(sampleData,
                    Math.max(needed, sampleData.length * 2));
        }
    }

    private static final class EncodedSample {
        final byte[] data;
        final long timeUs;
        final int flags;

        EncodedSample(byte[] data, long timeUs, int flags) {
            this.data = data;
            this.timeUs = timeUs;
            this.flags = flags;
        }
    }
}
