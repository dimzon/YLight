package com.ylight.app.dsp;

import java.util.Arrays;
import java.util.function.LongSupplier;

/**
 * Spectrum / waveform / VU analyzer on canonical float PCM. Runs on the
 * output thread after the DSP chain, so the visualizer reflects exactly what
 * is sent to the audio output. Pure Java; same bands/curve as the former
 * Media3 tap so existing visualizer renderers behave identically.
 */
public final class SpectrumAnalyzer {

    public static final int BARS = 56;
    public static final float LEVEL_CURVE_EXP = 0.65f;
    private static final int WINDOW = 2048;
    private static final int HOP = 512;
    private static final int RING = 8192;
    private static final float DB_FLOOR = -60f;

    private final LongSupplier clockMs;
    private final int sampleRate;
    private final int channels;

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
    private final int[] bandLo = new int[BARS];
    private final int[] bandHi = new int[BARS];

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

    public SpectrumAnalyzer(int sampleRate, int channels, LongSupplier clockMs) {
        if (sampleRate <= 0 || (channels != 1 && channels != 2)) {
            throw new IllegalArgumentException("bad format");
        }
        this.sampleRate = sampleRate;
        this.channels = channels;
        this.clockMs = clockMs != null ? clockMs
                : new LongSupplier() {
                    @Override
                    public long getAsLong() {
                        return System.nanoTime() / 1_000_000L;
                    }
                };
        for (int i = 0; i < WINDOW; i++) {
            hann[i] = (float) (0.5 - 0.5 * Math.cos(2 * Math.PI * i / (WINDOW - 1)));
        }
        Arrays.fill(vuDb, DB_FLOOR);
        Arrays.fill(vuPeak, DB_FLOOR);
        Arrays.fill(vuRms, DB_FLOOR);
        buildBands();
    }

    private void buildBands() {
        int bins = WINDOW / 2 - 1;
        float freqPerBin = sampleRate / (float) WINDOW;
        for (int b = 0; b < BARS; b++) {
            double f0 = 30.0 * Math.pow(400.0, (double) b / BARS);
            double f1 = 30.0 * Math.pow(400.0, (double) (b + 1) / BARS);
            int lo = Math.max(1, (int) (f0 / freqPerBin));
            int hi = Math.min(bins - 1, (int) (f1 / freqPerBin));
            bandLo[b] = lo;
            bandHi[b] = Math.max(hi, lo);
        }
    }

    /** Analyzes interleaved float frames at the canonical format. */
    public void process(float[] buf, int offsetSamples, int frames) {
        if (frames <= 0) {
            return;
        }
        float peak0 = 0f;
        float peak1 = 0f;
        double sq0 = 0;
        double sq1 = 0;
        synchronized (ringLock) {
            int base = offsetSamples;
            for (int f = 0; f < frames; f++) {
                int off = base + f * channels;
                float s0 = buf[off];
                float s1 = channels == 1 ? s0 : buf[off + 1];
                peak0 = Math.max(peak0, Math.abs(s0));
                peak1 = Math.max(peak1, Math.abs(s1));
                sq0 += (double) s0 * s0;
                sq1 += (double) s1 * s1;
                ring[ringPos] = (s0 + s1) * 0.5f;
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
        updateVu(peak0, peak1, sq0, sq1, frames);
    }

    private void updateVu(float peak0, float peak1, double sq0, double sq1, int frames) {
        long now = clockMs.getAsLong();
        float dt = lastVuMs > 0 ? (now - lastVuMs) : 16f;
        if (dt < 0) {
            dt = 0;
        }
        lastVuMs = now;
        float decay = dt * 0.06f;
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

    private static float toDb(float amp) {
        if (amp <= 1e-6f) {
            return DB_FLOOR;
        }
        return Math.max(20f * (float) Math.log10(amp), DB_FLOOR);
    }

    private void computeSpectrum() {
        int start = (int) ((totalSamples - WINDOW) % RING);
        for (int i = 0; i < WINDOW; i++) {
            re[i] = ring[(start + i) % RING] * hann[i];
            im[i] = 0f;
        }
        fft(re, im);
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
        updatedMs = clockMs.getAsLong();
    }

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

    public void reset() {
        synchronized (ringLock) {
            ringPos = 0;
            totalSamples = 0;
            analyzedAt = -1;
        }
        synchronized (levelsLock) {
            Arrays.fill(levels, 0f);
        }
        updatedMs = 0;
        peakRef = 1f;
        synchronized (vuLock) {
            Arrays.fill(vuDb, DB_FLOOR);
            Arrays.fill(vuPeak, DB_FLOOR);
            Arrays.fill(vuRms, DB_FLOOR);
        }
        vuUpdatedMs = 0;
        lastVuMs = 0;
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
