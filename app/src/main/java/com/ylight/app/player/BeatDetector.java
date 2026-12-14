package com.ylight.app.player;

/**
 * Beat/drop detection from a stream of bass energy values, ported
 * from stefanbocane/Audio-Visualizer- (MIT): rolling ~0.35 s history,
 * z-score thresholds 1.3 (beat) / 2.2 (drop), 120 ms minimum
 * interval, BPM from the median of recent beat intervals.
 */
public final class BeatDetector {
    private static final int HISTORY_LENGTH = 21;
    private static final double BEAT_THRESHOLD_STDS = 1.3;
    private static final double DROP_THRESHOLD_STDS = 2.2;
    private static final long MIN_BEAT_INTERVAL_MS = 120;
    private static final int MAX_BEAT_TIMESTAMPS = 16;

    private final double[] history = new double[HISTORY_LENGTH];
    private int historyPos;
    private int historyCount;
    private final long[] beatTimes = new long[MAX_BEAT_TIMESTAMPS];
    private int beatTimeCount;
    private long lastBeatMs;
    private double bpm;

    public static final class Event {
        public final boolean drop;
        public final double intensity;
        public final double bpm;

        Event(boolean drop, double intensity, double bpm) {
            this.drop = drop;
            this.intensity = intensity;
            this.bpm = bpm;
        }
    }

    /** Returns a beat event when the current bass value spikes, else null. */
    public Event update(double bassEnergy) {
        return update(bassEnergy, System.nanoTime() / 1_000_000L);
    }

    public Event update(double bassEnergy, long nowMs) {
        history[historyPos] = bassEnergy;
        historyPos = (historyPos + 1) % HISTORY_LENGTH;
        if (historyCount < HISTORY_LENGTH) {
            historyCount++;
        }
        if (historyCount < 4) {
            return null;
        }
        double mean = 0;
        for (int i = 0; i < historyCount; i++) {
            mean += history[i];
        }
        mean /= historyCount;
        double var = 0;
        for (int i = 0; i < historyCount; i++) {
            double d = history[i] - mean;
            var += d * d;
        }
        double std = Math.sqrt(var / historyCount);
        if (std < 1e-10) {
            return null;
        }
        double deviation = (bassEnergy - mean) / std;
        if (deviation < BEAT_THRESHOLD_STDS) {
            return null;
        }
        if (nowMs - lastBeatMs < MIN_BEAT_INTERVAL_MS) {
            return null;
        }
        lastBeatMs = nowMs;
        if (beatTimeCount < MAX_BEAT_TIMESTAMPS) {
            beatTimes[beatTimeCount++] = nowMs;
        } else {
            System.arraycopy(beatTimes, 1, beatTimes, 0, MAX_BEAT_TIMESTAMPS - 1);
            beatTimes[MAX_BEAT_TIMESTAMPS - 1] = nowMs;
        }
        bpm = computeBpm();
        return new Event(deviation >= DROP_THRESHOLD_STDS, deviation, bpm);
    }

    public double bpm() {
        return bpm;
    }

    private double computeBpm() {
        if (beatTimeCount < 2) {
            return 0;
        }
        double[] intervals = new double[beatTimeCount - 1];
        for (int i = 0; i < intervals.length; i++) {
            intervals[i] = beatTimes[i + 1] - beatTimes[i];
        }
        java.util.Arrays.sort(intervals);
        double median = intervals[intervals.length / 2];
        if (median <= 0) {
            return 0;
        }
        double v = 60000.0 / median;
        return Math.max(60.0, Math.min(200.0, v));
    }

    public void reset() {
        historyCount = 0;
        historyPos = 0;
        beatTimeCount = 0;
        lastBeatMs = 0;
        bpm = 0;
    }
}
