package com.ylight.app.pcm;

import java.io.Closeable;
import java.io.IOException;

/**
 * Decoded raw PCM of one track at its native sample rate and channel layout.
 *
 * <p>Implementations may be backed by a local file, the automatic cache,
 * the network, or a test double. The engine never cares where the samples
 * come from: it pumps this source into a lookahead {@link PcmBuffer} and
 * normalizes it to the canonical 48 kHz stereo format with
 * {@link PcmNormalizer}.
 *
 * <p>{@link #read} is called from a decode worker thread. It may block until
 * at least one frame is available; {@link #close()} must unblock a pending
 * read and release the underlying decoder/data source.
 */
public interface PcmSource extends Closeable {

    /** Native sample rate of the samples returned by {@link #read}, Hz. */
    int sampleRate();

    /** Native channel count (1 or 2) of the samples returned by {@link #read}. */
    int channels();

    /** Track duration in milliseconds, or -1 when unknown. */
    long durationMs();

    /**
     * Reads up to {@code maxFrames} interleaved float frames (samples in
     * [-1, 1]) into {@code out}, starting at sample index 0.
     *
     * @return number of frames read (&gt; 0), 0 when temporarily no data is
     *         available, or -1 at end of stream.
     */
    int read(float[] out, int maxFrames) throws IOException;

    @Override
    void close();
}
