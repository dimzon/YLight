package com.ylight.app.player;

import android.media.audiofx.Visualizer;
import android.os.SystemClock;
import android.util.Log;

/**
 * Spectrum level provider shared by the fullscreen visualizer and
 * the artwork overlay: primarily the post-DSP PCM analyzer in the
 * playback engine, falling back to the HAL Visualizer on the engine's
 * AudioTrack session where that works.
 */
public final class SpectrumSource {

    private static final String TAG = "SpectrumSource";
    private static final int BARS = com.ylight.app.dsp.SpectrumAnalyzer.BARS;

    private final Object vizLock = new Object();
    private Visualizer visualizer;
    private int visualizerSession = -1;
    /** Audio session whose HAL Visualizer already failed; retried only on change. */
    private int failedSession = -2;
    private byte[] fft;
    private float peakRef = 1f;
    private final float[] scratch = new float[BARS];
    private int[] bandLo;
    private int[] bandHi;
    private int bandKeyFftLen = -1;
    private int bandKeyRate = -1;

    /** (Re)creates the HAL Visualizer when the audio session changes. */
    public void ensure() {
        if (PlaybackService.spectrumUpdatedMs() > 0) {
            return; // PCM tap works; do not fight the broken HAL.
        }
        synchronized (vizLock) {
            int session = PlaybackService.audioSessionId();
            if (visualizer != null && session == visualizerSession) {
                return;
            }
            if (visualizer == null && session == failedSession) {
                return; // this device has no HAL Visualizer for this session
            }
            releaseLocked();
            try {
                visualizer = createVisualizer(session);
                visualizerSession = session;
            } catch (Exception e) {
                try {
                    visualizer = createVisualizer(0);
                    visualizerSession = 0;
                } catch (Exception e2) {
                    Log.w(TAG, "visualizer unavailable: " + e2);
                    visualizer = null;
                    visualizerSession = -1;
                    failedSession = session;
                }
            }
        }
    }

    private Visualizer createVisualizer(int session) throws Exception {
        Visualizer viz = new Visualizer(session);
        try {
            int[] range = viz.getCaptureSizeRange();
            int size = Math.min(range[1], 1024);
            if (size < range[0]) {
                size = range[0];
            }
            viz.setCaptureSize(size);
            fft = new byte[size];
        } catch (Exception e) {
            fft = new byte[512];
        }
        viz.setEnabled(true);
        return viz;
    }

    public void release() {
        synchronized (vizLock) {
            releaseLocked();
        }
    }

    private void releaseLocked() {
        if (visualizer != null) {
            try {
                visualizer.setEnabled(false);
            } catch (Exception ignored) {
            }
            try {
                visualizer.release();
            } catch (Exception ignored) {
            }
            visualizer = null;
            visualizerSession = -1;
        }
    }

    /** Fills out[0..BARS) with normalized log-band magnitudes. */
    public void fillLevels(float[] out) {
        long updated = PlaybackService.spectrumUpdatedMs();
        if (updated > 0 && SystemClock.elapsedRealtime() - updated < 600
                && PlaybackService.copySpectrumLevels(scratch)) {
            System.arraycopy(scratch, 0, out, 0, BARS);
            return;
        }
        synchronized (vizLock) {
            if (visualizer == null || fft == null) {
                decay(out);
                return;
            }
            try {
                if (visualizer.getFft(fft) != Visualizer.SUCCESS) {
                    decay(out);
                    return;
                }
            } catch (Exception e) {
                decay(out);
                return;
            }
            int srMilli = visualizer.getSamplingRate();
            float sampleRate = srMilli > 200_000 ? srMilli / 1000f : srMilli;
            if (sampleRate < 1000f) {
                sampleRate = 44100f;
            }
            int bins = fft.length / 2 - 1;
            float freqPerBin = sampleRate / fft.length;
            if (bandLo == null || bandKeyFftLen != fft.length
                    || bandKeyRate != srMilli) {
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
                bandKeyFftLen = fft.length;
                bandKeyRate = srMilli;
            }
            float maxAvg = 0f;
            for (int b = 0; b < BARS; b++) {
                int lo = bandLo[b];
                int hi = bandHi[b];
                double sum = 0;
                int n = 0;
                for (int i = lo; i <= hi; i++) {
                    double re = fft[2 * i];
                    double im = fft[2 * i + 1];
                    sum += Math.sqrt(re * re + im * im);
                    n++;
                }
                float avg = n > 0 ? (float) (sum / n) : 0f;
                scratch[b] = avg;
                if (avg > maxAvg) {
                    maxAvg = avg;
                }
            }
            peakRef = Math.max(peakRef * 0.97f, Math.max(maxAvg, 1f));
            float ref = peakRef * 1.4f;
            for (int b = 0; b < BARS; b++) {
                float v = scratch[b] / ref;
                if (v > 1f) {
                    v = 1f;
                }
                out[b] = (float) Math.pow(v, 0.65);
            }
        }
    }

    private static void decay(float[] out) {
        for (int i = 0; i < out.length; i++) {
            out[i] *= 0.9f;
        }
    }
}
