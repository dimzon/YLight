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
    // Display curve applied to linear magnitude ratios: level = ratio^EXP.
    // Reference-exact modes (TinyVis) invert it to recover the linear ratio.
    public static final float LEVEL_CURVE_EXP = 0.65f;
    private static final int WINDOW = 2048;
    private static final int HOP = 512;
    private static final int RING = 8192;

    private AudioFormat inputFormat;
    private boolean active;
    private boolean ended;
    private ByteBuffer pending;

    private final float[] ring = new float[RING];
    private final float[] ringL = new float[RING];
    private final float[] ringR = new float[RING];
    private int ringPos;
    private long totalSamples;
    private long analyzedAt = -1;

    private final float[] re = new float[WINDOW];
    private final float[] im = new float[WINDOW];
    private final float[] hann = new float[WINDOW];
    private final float[] scratchBins = new float[BARS];
    private int[] bandLo;
    private int[] bandHi;
    private int bandRate = -1;

    private final Object ringLock = new Object();
    private final Object vuLock = new Object();
    private final float[] vuDb = new float[4]; // peakL, peakR, rmsL, rmsR
    private final float[] vuPeak = new float[2];
    private final float[] vuRms = new float[2];
    private volatile long vuUpdatedMs;
    private long lastVuMs;

    private final Object levelsLock = new Object();
    private final float[] levels = new float[BARS];
    private volatile long updatedMs;
    private float peakRef = 1f;

    public SpectrumAudioProcessor() {
        for (int i = 0; i < WINDOW; i++) {
            hann[i] = (float) (0.5 - 0.5 * Math.cos(2 * Math.PI * i / (WINDOW - 1)));
        }
        Arrays.fill(vuDb, -60f);
        Arrays.fill(vuPeak, -60f);
        Arrays.fill(vuRms, -60f);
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
        buildBands(format.sampleRate);
        return format;
    }

    private void buildBands(int sampleRate) {
        if (sampleRate <= 0 || sampleRate == bandRate) {
            return;
        }
        int bins = WINDOW / 2 - 1;
        float freqPerBin = sampleRate / (float) WINDOW;
        bandLo = new int[BARS];
        bandHi = new int[BARS];
        for (int b = 0; b < BARS; b++) {
            double f0 = 30.0 * Math.pow(400.0, (double) b / BARS);
            double f1 = 30.0 * Math.pow(400.0, (double) (b + 1) / BARS);
            int lo = Math.max(1, (int) (f0 / freqPerBin));
            int hi = Math.min(bins - 1, (int) (f1 / freqPerBin));
            bandLo[b] = lo;
            bandHi[b] = Math.max(hi, lo);
        }
        bandRate = sampleRate;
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
        resetVu();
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
        resetVu();
    }

    private void resetRing() {
        synchronized (ringLock) {
            ringPos = 0;
            totalSamples = 0;
            analyzedAt = -1;
        }
    }

    /** Copies the newest mono samples in chronological order. */
    public boolean copyWaveform(float[] out) {
        synchronized (ringLock) {
            if (totalSamples < 256) {
                return false;
            }
            int n = (int) Math.min(out.length, totalSamples);
            int start = (int) ((totalSamples - n) % RING);
            for (int i = 0; i < n; i++) {
                out[i] = ring[(start + i) % RING];
            }
            return true;
        }
    }

    /** Copies newest interleaved stereo samples (L,R,L,R,...). */
    public boolean copyStereoWaveform(float[] out) {
        synchronized (ringLock) {
            if (totalSamples < 256) {
                return false;
            }
            int frames = (int) Math.min(out.length / 2, totalSamples);
            int start = (int) ((totalSamples - frames) % RING);
            for (int i = 0; i < frames; i++) {
                int idx = (start + i) % RING;
                out[2 * i] = ringL[idx];
                out[2 * i + 1] = ringR[idx];
            }
            return true;
        }
    }

    /** Copies peak/RMS levels in dBFS: [peakL, peakR, rmsL, rmsR]. */
    public boolean copyVuDb(float[] out) {
        synchronized (vuLock) {
            if (vuUpdatedMs == 0) {
                return false;
            }
            System.arraycopy(vuDb, 0, out, 0, Math.min(out.length, 4));
            return true;
        }
    }

    public long vuUpdatedMs() {
        return vuUpdatedMs;
    }

    private static float toDb(float amp) {
        if (amp <= 1e-6f) {
            return -60f;
        }
        return Math.max(20f * (float) Math.log10(amp), -60f);
    }

    private void resetVu() {
        synchronized (vuLock) {
            Arrays.fill(vuDb, -60f);
            Arrays.fill(vuPeak, -60f);
            Arrays.fill(vuRms, -60f);
        }
        vuUpdatedMs = 0;
        lastVuMs = 0;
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
        float peak0 = 0f;
        float peak1 = 0f;
        double sq0 = 0;
        double sq1 = 0;
        synchronized (ringLock) {
            for (int f = 0; f < frames; f++) {
                int off = base + f * bytesPerFrame;
                float sum = 0f;
                float s0 = 0f;
                float s1 = 0f;
                for (int ch = 0; ch < channels; ch++) {
                    float s;
                    if (encoding == C.ENCODING_PCM_16BIT) {
                        s = dup.getShort(off + ch * 2) / 32768f;
                    } else if (encoding == C.ENCODING_PCM_FLOAT) {
                        s = dup.getFloat(off + ch * 4);
                    } else { // PCM_32BIT
                        s = dup.getInt(off + ch * 4) / 2147483648f;
                    }
                    sum += s;
                    if (ch == 0) {
                        s0 = s;
                    } else if (ch == 1) {
                        s1 = s;
                    }
                }
                if (channels == 1) {
                    s1 = s0;
                }
                peak0 = Math.max(peak0, Math.abs(s0));
                peak1 = Math.max(peak1, Math.abs(s1));
                sq0 += (double) s0 * s0;
                sq1 += (double) s1 * s1;
                ring[ringPos] = sum / channels;
                ringL[ringPos] = s0;
                ringR[ringPos] = s1;
                ringPos = (ringPos + 1) % RING;
                totalSamples++;
            }
            if (totalSamples - analyzedAt >= HOP && totalSamples >= WINDOW) {
                computeSpectrum();
                analyzedAt = totalSamples;
            }
        }
        if (frames > 0) {
            updateVu(peak0, peak1, sq0, sq1, frames);
        }
    }

    private void updateVu(float peak0, float peak1, double sq0, double sq1, int frames) {
        long now = SystemClock.elapsedRealtime();
        float dt = lastVuMs > 0 ? (now - lastVuMs) : 16f;
        lastVuMs = now;
        float decay = dt * 0.06f; // 60 dB/s peak-hold falloff
        float alpha = 1f - (float) Math.exp(-dt / 120f);
        float[] instPeak = {toDb(peak0), toDb(peak1)};
        float[] instRms = {
                toDb((float) Math.sqrt(sq0 / frames)),
                toDb((float) Math.sqrt(sq1 / frames))};
        synchronized (vuLock) {
            for (int ch = 0; ch < 2; ch++) {
                vuPeak[ch] = Math.max(instPeak[ch], vuPeak[ch] - decay);
                vuRms[ch] += alpha * (instRms[ch] - vuRms[ch]);
                vuDb[ch] = vuPeak[ch];
                vuDb[2 + ch] = vuRms[ch];
            }
        }
        vuUpdatedMs = now;
    }

    private void computeSpectrum() {
        int start = (int) ((totalSamples - WINDOW) % RING);
        for (int i = 0; i < WINDOW; i++) {
            re[i] = ring[(start + i) % RING] * hann[i];
            im[i] = 0f;
        }
        fft(re, im);
        int sampleRate = inputFormat.sampleRate;
        if (bandLo == null || bandRate != sampleRate) {
            buildBands(sampleRate);
        }
        float maxAvg = 0f;
        for (int b = 0; b < BARS; b++) {
            int lo = bandLo[b];
            int hi = bandHi[b];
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
                levels[b] = (float) Math.pow(v, LEVEL_CURVE_EXP);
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
