package com.ylight.app.player;

import android.os.SystemClock;

import androidx.media3.common.C;
import androidx.media3.common.audio.AudioProcessor;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/**
 * Passthrough {@link AudioProcessor} that taps the decoded PCM
 * stream and computes a log-banded magnitude spectrum for the
 * visualizer. Audio is forwarded byte-for-byte unchanged;
 * unsupported encodings deactivate the tap (the sink then
 * bypasses this processor entirely).
 */
public final class SpectrumAudioProcessor implements AudioProcessor {

    public static final int BARS = 56;
    private static final int WINDOW = 2048;
    private static final int HOP = 512;
    private static final int RING = 8192;

    private AudioFormat inputFormat;
    private boolean active;
    private boolean ended;
    private ByteBuffer pending;

    private final float[] ring = new float[RING];
    private int ringPos;
    private long totalSamples;
    private long analyzedAt = -1;

    private final float[] re = new float[WINDOW];
    private final float[] im = new float[WINDOW];
    private final float[] hann = new float[WINDOW];
    private final float[] scratchBins = new float[BARS];

    private final Object levelsLock = new Object();
    private final float[] levels = new float[BARS];
    private volatile long updatedMs;
    private float peakRef = 1f;

    public SpectrumAudioProcessor() {
        for (int i = 0; i < WINDOW; i++) {
            hann[i] = (float) (0.5 - 0.5 * Math.cos(2 * Math.PI * i / (WINDOW - 1)));
        }
    }

    @Override
    public AudioFormat configure(AudioFormat format) {
        inputFormat = format;
        ended = false;
        pending = null;
        active = format.encoding == C.ENCODING_PCM_16BIT
                || format.encoding == C.ENCODING_PCM_FLOAT
                || format.encoding == C.ENCODING_PCM_32BIT;
        resetRing();
        return format;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public void queueInput(ByteBuffer input) {
        if (active) {
            analyze(input);
        }
        pending = input;
    }

    @Override
    public void queueEndOfStream() {
        ended = true;
    }

    @Override
    public ByteBuffer getOutput() {
        ByteBuffer out = pending;
        pending = null;
        return out != null ? out : EMPTY_BUFFER;
    }

    @Override
    public boolean isEnded() {
        return ended && pending == null;
    }

    @Override
    public void flush() {
        pending = null;
        ended = false;
        resetRing();
    }

    @Override
    public void reset() {
        inputFormat = null;
        active = false;
        pending = null;
        ended = false;
        resetRing();
        synchronized (levelsLock) {
            Arrays.fill(levels, 0f);
        }
        updatedMs = 0;
        peakRef = 1f;
    }

    private void resetRing() {
        ringPos = 0;
        totalSamples = 0;
        analyzedAt = -1;
    }

    /** Copies the latest normalized levels; false if none computed yet. */
    public boolean copyLevels(float[] out) {
        synchronized (levelsLock) {
            if (updatedMs == 0) {
                return false;
            }
            System.arraycopy(levels, 0, out, 0, Math.min(out.length, BARS));
            return true;
        }
    }

    public long updatedMs() {
        return updatedMs;
    }

    private void analyze(ByteBuffer input) {
        int channels = Math.max(1, inputFormat.channelCount);
        int bytesPerFrame = inputFormat.bytesPerFrame;
        if (bytesPerFrame <= 0) {
            return;
        }
        ByteBuffer dup = input.duplicate();
        dup.order(ByteOrder.LITTLE_ENDIAN);
        int frames = dup.remaining() / bytesPerFrame;
        int base = dup.position();
        int encoding = inputFormat.encoding;
        for (int f = 0; f < frames; f++) {
            int off = base + f * bytesPerFrame;
            float sum = 0f;
            if (encoding == C.ENCODING_PCM_16BIT) {
                for (int ch = 0; ch < channels; ch++) {
                    sum += dup.getShort(off + ch * 2) / 32768f;
                }
            } else if (encoding == C.ENCODING_PCM_FLOAT) {
                for (int ch = 0; ch < channels; ch++) {
                    sum += dup.getFloat(off + ch * 4);
                }
            } else { // PCM_32BIT
                for (int ch = 0; ch < channels; ch++) {
                    sum += dup.getInt(off + ch * 4) / 2147483648f;
                }
            }
            ring[ringPos] = sum / channels;
            ringPos = (ringPos + 1) % RING;
            totalSamples++;
        }
        if (totalSamples - analyzedAt >= HOP && totalSamples >= WINDOW) {
            computeSpectrum();
            analyzedAt = totalSamples;
        }
    }

    private void computeSpectrum() {
        int start = (int) ((totalSamples - WINDOW) % RING);
        for (int i = 0; i < WINDOW; i++) {
            re[i] = ring[(start + i) % RING] * hann[i];
            im[i] = 0f;
        }
        fft(re, im);
        int sampleRate = inputFormat.sampleRate;
        int bins = WINDOW / 2 - 1;
        float freqPerBin = sampleRate / (float) WINDOW;
        float maxAvg = 0f;
        for (int b = 0; b < BARS; b++) {
            double f0 = 30.0 * Math.pow(400.0, (double) b / BARS);
            double f1 = 30.0 * Math.pow(400.0, (double) (b + 1) / BARS);
            int lo = Math.max(1, (int) (f0 / freqPerBin));
            int hi = Math.min(bins - 1, (int) (f1 / freqPerBin));
            if (hi < lo) {
                hi = lo;
            }
            double sum = 0;
            int n = 0;
            for (int i = lo; i <= hi; i++) {
                sum += Math.sqrt(re[i] * re[i] + im[i] * im[i]);
                n++;
            }
            float avg = n > 0 ? (float) (sum / n) : 0f;
            scratchBins[b] = avg;
            if (avg > maxAvg) {
                maxAvg = avg;
            }
        }
        peakRef = Math.max(peakRef * 0.97f, Math.max(maxAvg, 1f));
        float ref = peakRef * 1.4f;
        synchronized (levelsLock) {
            for (int b = 0; b < BARS; b++) {
                float v = scratchBins[b] / ref;
                if (v > 1f) {
                    v = 1f;
                }
                levels[b] = (float) Math.pow(v, 0.65);
            }
        }
        updatedMs = SystemClock.elapsedRealtime();
    }

    /** Iterative radix-2 FFT (decimation in time), in place. */
    private static void fft(float[] re, float[] im) {
        int n = re.length;
        for (int i = 1, j = 0; i < n; i++) {
            int bit = n >> 1;
            for (; (j & bit) != 0; bit >>= 1) {
                j ^= bit;
            }
            j ^= bit;
            if (i < j) {
                float t = re[i];
                re[i] = re[j];
                re[j] = t;
                t = im[i];
                im[i] = im[j];
                im[j] = t;
            }
        }
        for (int len = 2; len <= n; len <<= 1) {
            double ang = -2 * Math.PI / len;
            float wlenRe = (float) Math.cos(ang);
            float wlenIm = (float) Math.sin(ang);
            for (int i = 0; i < n; i += len) {
                float wRe = 1f;
                float wIm = 0f;
                for (int j = 0; j < len / 2; j++) {
                    int u = i + j;
                    int v = i + j + len / 2;
                    float vRe = re[v] * wRe - im[v] * wIm;
                    float vIm = re[v] * wIm + im[v] * wRe;
                    re[v] = re[u] - vRe;
                    im[v] = im[u] - vIm;
                    re[u] += vRe;
                    im[u] += vIm;
                    float nextWRe = wRe * wlenRe - wIm * wlenIm;
                    float nextWIm = wRe * wlenIm + wIm * wlenRe;
                    wRe = nextWRe;
                    wIm = nextWIm;
                }
            }
        }
    }
}
