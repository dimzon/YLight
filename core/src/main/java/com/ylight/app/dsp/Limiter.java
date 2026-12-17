package com.ylight.app.dsp;

/**
 * Look-ahead peak limiter, linked across channels.
 *
 * <p>The gain is derived from the maximum peak inside the look-ahead window
 * (monotonic queue, O(1) amortised), so the output can never exceed the
 * ceiling: every output sample is multiplied by a gain that already accounts
 * for its own peak and for the next {@code lookahead} samples.
 *
 * <p>Latency equals the look-ahead length. No allocation happens in
 * {@link #process}; buffers are (re)allocated only from configuration calls.
 */
public final class Limiter {

    private int channels = -1;
    private int sampleRate = -1;
    private int lookahead;
    private int maxLookahead;

    private float ceiling = dbToLinear(-0.5f);
    private float releaseMs = 150f;
    private float releaseCoeff = 1f;
    private float lookaheadMs = 2f;
    private boolean enabled;

    private float[] delay = new float[0];
    private int pos;

    private long[] qIndex = new long[1];
    private float[] qPeak = new float[1];
    private int qHead;
    private int qSize;
    private int qCapacity = 1;

    private long frameIndex;
    private float envelope = 1f;

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0) {
            throw new IllegalArgumentException("sampleRate: " + sampleRateHz);
        }
        if (channelCount <= 0 || channelCount > 8) {
            throw new IllegalArgumentException("channels: " + channelCount);
        }
        this.sampleRate = sampleRateHz;
        this.channels = channelCount;
        updateReleaseCoeff();
        allocate();
    }

    public void setEnabled(boolean value) {
        enabled = value;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setCeilingDb(float db) {
        float clamped = Math.max(-60f, Math.min(0f, db));
        ceiling = dbToLinear(clamped);
    }

    public void setReleaseMs(float ms) {
        releaseMs = Math.max(1f, Math.min(2000f, ms));
        updateReleaseCoeff();
    }

    public void setLookaheadMs(float ms) {
        float clamped = Math.max(0f, Math.min(10f, ms));
        if (clamped == lookaheadMs) {
            return;
        }
        lookaheadMs = clamped;
        if (sampleRate > 0 && !enabled) {
            // While running, apply on the next reset()/flush instead: clearing
            // the delay line mid-playback clicks.
            lookahead = Math.min(maxLookahead,
                    Math.max(0, Math.round(lookaheadMs * 0.001f * sampleRate)));
            reset();
        }
    }

    public int latencyFrames() {
        return lookahead;
    }

    /** Current gain, exposed for tests and meters. */
    public float currentGain() {
        return envelope;
    }

    private void updateReleaseCoeff() {
        if (sampleRate <= 0) {
            return;
        }
        releaseCoeff = (float) (1.0 - Math.exp(-1.0 / (releaseMs * 0.001 * sampleRate)));
    }

    private void allocate() {
        // Allocate for the maximum look-ahead once: changing the slider
        // afterwards must not allocate on the playback thread.
        maxLookahead = Math.round(10f * 0.001f * sampleRate);
        lookahead = Math.min(maxLookahead,
                Math.max(0, Math.round(lookaheadMs * 0.001f * sampleRate)));
        delay = new float[maxLookahead * channels];
        qCapacity = maxLookahead + 1;
        qIndex = new long[qCapacity];
        qPeak = new float[qCapacity];
        reset();
    }

    public void reset() {
        if (sampleRate > 0) {
            // Pick up a look-ahead change that was deferred while running.
            lookahead = Math.min(maxLookahead,
                    Math.max(0, Math.round(lookaheadMs * 0.001f * sampleRate)));
        }
        pos = 0;
        qHead = 0;
        qSize = 0;
        frameIndex = 0;
        envelope = 1f;
        for (int i = 0; i < delay.length; i++) {
            delay[i] = 0f;
        }
    }

    /** Processes one interleaved block in place. */
    public void process(float[] buf, int offset, int frames) {
        if (!enabled || channels <= 0) {
            return;
        }
        for (int n = 0; n < frames; n++) {
            int i = offset + n * channels;

            float peak = 0f;
            for (int c = 0; c < channels; c++) {
                float abs = Math.abs(buf[i + c]);
                if (abs > peak) {
                    peak = abs;
                }
            }

            // Keep only indices inside [frameIndex - lookahead, frameIndex].
            long oldest = frameIndex - lookahead;
            while (qSize > 0 && qIndex[qHead] < oldest) {
                qHead++;
                if (qHead >= qCapacity) {
                    qHead = 0;
                }
                qSize--;
            }

            // Monotonic decreasing queue of peaks.
            while (qSize > 0) {
                int last = qHead + qSize - 1;
                if (last >= qCapacity) {
                    last -= qCapacity;
                }
                if (qPeak[last] <= peak) {
                    qSize--;
                } else {
                    break;
                }
            }
            int tail = qHead + qSize;
            if (tail >= qCapacity) {
                tail -= qCapacity;
            }
            qIndex[tail] = frameIndex;
            qPeak[tail] = peak;
            qSize++;

            float maxPeak = qPeak[qHead];
            float desired = maxPeak > ceiling ? ceiling / maxPeak : 1f;
            if (desired < envelope) {
                envelope = desired;
            } else {
                envelope += releaseCoeff * (desired - envelope);
            }

            if (lookahead > 0) {
                int d = pos * channels;
                for (int c = 0; c < channels; c++) {
                    float out = delay[d + c] * envelope;
                    delay[d + c] = buf[i + c];
                    buf[i + c] = out;
                }
                pos++;
                if (pos >= lookahead) {
                    pos = 0;
                }
            } else {
                for (int c = 0; c < channels; c++) {
                    buf[i + c] *= envelope;
                }
            }
            frameIndex++;
        }
    }

    private static float dbToLinear(float db) {
        return (float) Math.pow(10.0, db / 20.0);
    }
}
