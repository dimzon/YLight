package com.ylight.app.pcm;

import com.ylight.app.dsp.CrossfadeMixer;
import com.ylight.app.dsp.DspChain;
import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.LoudnessMeter;
import com.ylight.app.dsp.PartitionedConvolver;
import com.ylight.app.dsp.SpectrumAnalyzer;
import com.ylight.app.innertube.Track;

import java.util.concurrent.Executor;
import java.util.function.LongSupplier;

/**
 * Own PCM playback engine. Decoupled from any Android player/Media3 sink:
 *
 * <pre>
 *  PcmSource A -> PcmBuffer A (lookahead) ─┐
 *                                          ├─ Crossfade / gapless ─ DspChain ─ SpectrumAnalyzer ─ output
 *  PcmSource B -> PcmBuffer B (lookahead) ─┘
 * </pre>
 *
 * <p>Decode workers run ahead by {@link Config#lookaheadMs}. When the current
 * track's decoder reaches EOS and enough frames are still buffered, the
 * crossfade is planned from the exact number of buffered frames (no duration
 * guesses, no timer). If the next track's head is not ready when the fade
 * must begin, the fade is skipped ("could not") and playback falls back to
 * normal gapless transition.
 *
 * <p>All public methods are synchronized on one lock; callbacks are invoked
 * on the caller's thread (the output thread for transition/buffering events).
 */
public final class PlaybackEngine {

    public static final int SAMPLE_RATE = PcmBuffer.SAMPLE_RATE;
    public static final int CHANNELS = PcmBuffer.CHANNELS;

    public interface Listener {
        /** Automatic transition: active output track changed (crossfade start or gapless). */
        void onTrackChanged(Track track, long positionMs);

        void onTrackError(Track track, Throwable error);

        void onBufferingChanged(boolean buffering);

        /** Active track exhausted and there is no next track. */
        void onEnded();

        default void onFadeStarted(long fadeFrames) {
        }
    }

    public static final class Config {
        /** How far decode workers run ahead of the output, ms. */
        public long lookaheadMs = 15_000L;
        /** Start preparing the next track when at most this much remains, ms. */
        public long prefetchLeadMs = 60_000L;
        /** Fades shorter than this are skipped. */
        public long minFadeMs = 500L;
        /** Cap the fade at one third of the track (short tracks). */
        public boolean clampFadeToThird = true;
        /** Monotonic milliseconds for VU/spectrum timestamps. */
        public LongSupplier clockMs = new LongSupplier() {
            @Override
            public long getAsLong() {
                return System.nanoTime() / 1_000_000L;
            }
        };
    }

    private static final class Slot {
        final Track track;
        final long startPositionMs;
        final PcmBuffer buffer;
        final PcmDecoderWorker worker;
        boolean started;
        boolean errorReported;

        Slot(Track track, long startPositionMs, PcmBuffer buffer, PcmDecoderWorker worker) {
            this.track = track;
            this.startPositionMs = startPositionMs;
            this.buffer = buffer;
            this.worker = worker;
        }
    }

    private final Object lock = new Object();
    private final PcmSourceFactory factory;
    private final Executor executor;
    private final Config config;
    private final Listener listener;
    private final long lookaheadFrames;
    private final DspChain dspChain = new DspChain();
    private final SpectrumAnalyzer spectrum;
    private final LoudnessMeter loudnessMeter = new LoudnessMeter();

    private Slot active;
    private Slot outgoing;
    private Slot next;
    private boolean fading;
    private long fadeFramesTotal;
    private long fadeFramesConsumed;
    private long activeStartMs;
    private long activeFramesRendered;
    private long scheduledFadeFrames;
    private boolean fadeEvaluated;
    private int crossfadeMs;
    private boolean buffering;
    private boolean endedNotified;
    private boolean loudnessMetering;
    private boolean loudnessReset;
    private volatile float momentaryLufs = Float.NaN;
    private float[] fadeScratch = new float[0];

    public PlaybackEngine(PcmSourceFactory factory, Executor decodeExecutor,
                          Config config, Listener listener) {
        if (factory == null || decodeExecutor == null) {
            throw new IllegalArgumentException("factory and executor are required");
        }
        this.factory = factory;
        this.executor = decodeExecutor;
        this.config = config != null ? config : new Config();
        this.listener = listener;
        this.lookaheadFrames = Math.max(1L,
                this.config.lookaheadMs * SAMPLE_RATE / 1000L);
        dspChain.configure(SAMPLE_RATE, CHANNELS);
        dspChain.setDitherLsb(0f);
        loudnessMeter.configure(SAMPLE_RATE, CHANNELS);
        spectrum = new SpectrumAnalyzer(SAMPLE_RATE, CHANNELS, this.config.clockMs);
    }

    // ------------------------------------------------------------ control

    /** Starts a track from scratch, cancelling everything that was loaded. */
    public void startTrack(Track track, long positionMs) {
        synchronized (lock) {
            cancelAllLocked();
            if (track == null) {
                return;
            }
            dspChain.reset();
            spectrum.reset();
            active = createSlot(track, Math.max(0L, positionMs), true);
            activeStartMs = active.startPositionMs;
            activeFramesRendered = 0;
            fading = false;
            fadeEvaluated = false;
            scheduledFadeFrames = 0;
            buffering = false;
            endedNotified = false;
            maybeStartPrefetchLocked();
        }
    }

    /**
     * Sets (or replaces) the next track. Its decode worker starts immediately
     * when the remaining time of the active track reaches
     * {@link Config#prefetchLeadMs} (or immediately if duration is unknown).
     */
    public void setNext(Track track) {
        synchronized (lock) {
            if (track == null) {
                cancelSlotLocked(next);
                next = null;
                return;
            }
            if (next != null && next.track.videoId != null
                    && next.track.videoId.equals(track.videoId)) {
                return;
            }
            cancelSlotLocked(next);
            next = createSlot(track, 0L, false);
            maybeStartPrefetchLocked();
        }
    }

    /** Seeks the active track to positionMs; keeps the prefetched next track. */
    public void seek(long positionMs) {
        synchronized (lock) {
            if (active == null) {
                return;
            }
            Track track = active.track;
            long target = Math.max(0L, positionMs);
            cancelSlotLocked(active);
            cancelSlotLocked(outgoing);
            outgoing = null;
            fading = false;
            fadeFramesTotal = 0;
            fadeFramesConsumed = 0;
            dspChain.reset();
            spectrum.reset();
            loudnessReset = true;
            active = createSlot(track, target, true);
            activeStartMs = target;
            activeFramesRendered = 0;
            fadeEvaluated = false;
            scheduledFadeFrames = 0;
            buffering = false;
            endedNotified = false;
            setBufferingLocked(false);
            maybeStartPrefetchLocked();
        }
    }

    /**
     * Manual skip: promotes the prefetched next track immediately, dropping
     * the current one (and any fade in progress). Returns false when there
     * is no next track loaded.
     */
    public boolean skipToNext() {
        synchronized (lock) {
            if (next == null) {
                return false;
            }
            Slot newActive = next;
            next = null;
            cancelSlotLocked(active);
            cancelSlotLocked(outgoing);
            active = newActive;
            outgoing = null;
            fading = false;
            fadeFramesTotal = 0;
            fadeFramesConsumed = 0;
            activeStartMs = active.startPositionMs;
            activeFramesRendered = 0;
            fadeEvaluated = false;
            scheduledFadeFrames = 0;
            buffering = false;
            endedNotified = false;
            if (!active.started) {
                startSlotLocked(active);
            }
            setBufferingLocked(false);
            if (listener != null) {
                listener.onTrackChanged(active.track, active.startPositionMs);
            }
            maybeStartPrefetchLocked();
            return true;
        }
    }

    public void stop() {
        synchronized (lock) {
            cancelAllLocked();
            setBufferingLocked(false);
        }
    }

    public void setCrossfadeMs(int fadeMs) {
        synchronized (lock) {
            int value = Math.max(0, fadeMs);
            if (crossfadeMs == value) {
                return;
            }
            crossfadeMs = value;
            if (!fading) {
                fadeEvaluated = false;
            }
        }
    }

    public int crossfadeMs() {
        synchronized (lock) {
            return crossfadeMs;
        }
    }

    // --------------------------------------------------------------- state

    public Track activeTrack() {
        synchronized (lock) {
            return active != null ? active.track : null;
        }
    }

    public Track nextTrack() {
        synchronized (lock) {
            return next != null ? next.track : null;
        }
    }

    public long positionMs() {
        synchronized (lock) {
            return positionMsLocked();
        }
    }

    public long durationMs() {
        synchronized (lock) {
            return active != null ? active.worker.durationMs() : -1L;
        }
    }

    public long bufferedPositionMs() {
        synchronized (lock) {
            if (active == null) {
                return 0L;
            }
            long pos = positionMsLocked();
            long dur = active.worker.durationMs();
            long buffered = pos + active.buffer.framesAvailable() * 1000L / SAMPLE_RATE;
            if (dur > 0 && buffered > dur) {
                buffered = dur;
            }
            return buffered;
        }
    }

    public boolean isBuffering() {
        synchronized (lock) {
            return buffering;
        }
    }

    public boolean isFading() {
        synchronized (lock) {
            return fading;
        }
    }

    public boolean isEnded() {
        synchronized (lock) {
            return endedNotified;
        }
    }

    public int sampleRate() {
        return SAMPLE_RATE;
    }

    public int channels() {
        return CHANNELS;
    }

    // ---------------------------------------------------------------- DSP

    public void setDspSettings(DspSettings settings) {
        synchronized (lock) {
            dspChain.setSettings(settings == null ? DspSettings.DIRECT : settings);
        }
    }

    public void commitDspBanks(PartitionedConvolver[] convolvers,
                               PartitionedConvolver[] hrir, float headYawDeg) {
        synchronized (lock) {
            dspChain.commitImpulseResponse(convolvers);
            dspChain.commitHrirProfile(hrir);
            dspChain.setHeadYawDeg(headYawDeg);
        }
    }

    public void setHeadYawDeg(float yawDeg) {
        synchronized (lock) {
            dspChain.setHeadYawDeg(yawDeg);
        }
    }

    public void setLoudnessMetering(boolean enabled) {
        synchronized (lock) {
            loudnessMetering = enabled;
            if (!enabled) {
                momentaryLufs = Float.NaN;
            }
        }
    }

    public void resetLoudnessMeter() {
        synchronized (lock) {
            loudnessReset = true;
        }
    }

    public float momentaryLufs() {
        return momentaryLufs;
    }

    public SpectrumAnalyzer spectrum() {
        return spectrum;
    }

    // -------------------------------------------------------------- render

    /**
     * Renders up to maxFrames canonical frames (48 kHz stereo) into
     * {@code out}, starting at index 0. The result is already mixed,
     * DSP-processed and fed to the spectrum analyzer. Returns frames
     * produced; 0 means buffering/underrun or ended.
     */
    public int render(float[] out, int maxFrames) {
        if (out == null || maxFrames <= 0) {
            return 0;
        }
        synchronized (lock) {
            if (active == null) {
                return 0;
            }
            reportNextErrorLocked();
            maybeStartPrefetchLocked();
            int produced = 0;
            while (produced < maxFrames && active != null) {
                if (fading) {
                    int want = (int) Math.min(maxFrames - produced,
                            fadeFramesTotal - fadeFramesConsumed);
                    if (want <= 0) {
                        finishOutgoingLocked();
                        continue;
                    }
                    int gotOut = outgoing.buffer.read(out, produced * CHANNELS, want);
                    if (gotOut <= 0) {
                        finishOutgoingLocked();
                        continue;
                    }
                    if (fadeScratch.length < gotOut * CHANNELS) {
                        fadeScratch = new float[gotOut * CHANNELS];
                    }
                    int gotIn = active.buffer.read(fadeScratch, 0, gotOut);
                    if (gotIn < gotOut) {
                        for (int i = gotIn * CHANNELS; i < gotOut * CHANNELS; i++) {
                            fadeScratch[i] = 0f;
                        }
                    }
                    int n = gotOut;
                    for (int i = 0; i < n; i++) {
                        double progress = fadeFramesTotal <= 1 ? 1.0
                                : (double) (fadeFramesConsumed + i) / (double) fadeFramesTotal;
                        float gOut = CrossfadeMixer.gainOut(progress);
                        float gIn = CrossfadeMixer.gainIn(progress);
                        int o = produced * CHANNELS + i * CHANNELS;
                        out[o] = out[o] * gOut + fadeScratch[i * CHANNELS] * gIn;
                        out[o + 1] = out[o + 1] * gOut + fadeScratch[i * CHANNELS + 1] * gIn;
                    }
                    fadeFramesConsumed += n;
                    activeFramesRendered += n;
                    produced += n;
                    if (fadeFramesConsumed >= fadeFramesTotal) {
                        finishOutgoingLocked();
                    }
                    continue;
                }

                if (active.buffer.framesAvailable() == 0) {
                    Throwable err = active.buffer.error();
                    if (err != null) {
                        if (!active.errorReported) {
                            active.errorReported = true;
                            if (listener != null) {
                                listener.onTrackError(active.track, err);
                            }
                        }
                        break;
                    }
                    if (active.buffer.isEos()) {
                        if (next != null && next.worker.error() != null) {
                            reportNextErrorLocked();
                        }
                        if (next != null && next.started
                                && next.buffer.framesAvailable() > 0) {
                            promoteNextLocked();
                            continue;
                        }
                        if (next != null && !next.started) {
                            maybeStartPrefetchLocked();
                        }
                        if (next == null) {
                            setBufferingLocked(false);
                            if (!endedNotified) {
                                endedNotified = true;
                                if (listener != null) {
                                    listener.onEnded();
                                }
                            }
                            break;
                        }
                        setBufferingLocked(true);
                        break;
                    }
                    setBufferingLocked(true);
                    break;
                }

                if (!fadeEvaluated && active.buffer.isEos()) {
                    evaluateFadeLocked();
                }
                int limit = maxFrames - produced;
                if (scheduledFadeFrames > 0) {
                    long avail = active.buffer.framesAvailable();
                    if (avail <= scheduledFadeFrames) {
                        if (tryStartFadeLocked()) {
                            continue;
                        }
                    } else {
                        limit = (int) Math.min(limit, avail - scheduledFadeFrames);
                    }
                }
                int got = active.buffer.read(out, produced * CHANNELS, limit);
                if (got <= 0) {
                    break;
                }
                activeFramesRendered += got;
                produced += got;
            }
            if (produced > 0) {
                setBufferingLocked(false);
                dspChain.process(out, 0, produced);
                if (loudnessMetering) {
                    if (loudnessReset) {
                        loudnessReset = false;
                        loudnessMeter.reset();
                    }
                    loudnessMeter.process(out, 0, produced);
                    momentaryLufs = (float) loudnessMeter.momentaryLufs();
                }
                spectrum.process(out, 0, produced);
            }
            return produced;
        }
    }

    // ------------------------------------------------------------ internals

    private Slot createSlot(Track track, long startPositionMs, boolean startNow) {
        PcmBuffer buffer = new PcmBuffer((int) Math.min(Integer.MAX_VALUE, lookaheadFrames));
        PcmDecoderWorker worker = new PcmDecoderWorker(
                track, startPositionMs, factory, buffer);
        Slot slot = new Slot(track, startPositionMs, buffer, worker);
        if (startNow) {
            slot.started = true;
            worker.start(executor);
        }
        return slot;
    }

    private void startSlotLocked(Slot slot) {
        if (slot != null && !slot.started) {
            slot.started = true;
            slot.worker.start(executor);
        }
    }

    private void cancelSlotLocked(Slot slot) {
        if (slot != null) {
            slot.worker.cancel();
        }
    }

    private void cancelAllLocked() {
        cancelSlotLocked(active);
        cancelSlotLocked(outgoing);
        cancelSlotLocked(next);
        active = null;
        outgoing = null;
        next = null;
        fading = false;
        fadeFramesTotal = 0;
        fadeFramesConsumed = 0;
        activeStartMs = 0;
        activeFramesRendered = 0;
        scheduledFadeFrames = 0;
        fadeEvaluated = false;
        endedNotified = false;
    }

    private long positionMsLocked() {
        return activeStartMs + activeFramesRendered * 1000L / SAMPLE_RATE;
    }

    private void maybeStartPrefetchLocked() {
        if (next == null || next.started || active == null) {
            return;
        }
        if (!active.worker.isOpened()) {
            // Wait until the active source is open: its duration decides
            // whether it is time to prefetch the next track yet.
            return;
        }
        long duration = active.worker.durationMs();
        long position = positionMsLocked();
        if (duration > 0) {
            if (duration - position <= config.prefetchLeadMs) {
                startSlotLocked(next);
            }
        } else {
            // Unknown duration: start fetching early to be safe.
            startSlotLocked(next);
        }
    }

    /** Periodic maintenance; call from the control ticker as well as render. */
    public void tick() {
        synchronized (lock) {
            maybeStartPrefetchLocked();
        }
    }

    private void reportNextErrorLocked() {
        if (next != null && next.worker.error() != null && !next.errorReported) {
            next.errorReported = true;
            if (listener != null) {
                listener.onTrackError(next.track, next.worker.error());
            }
        }
    }

    private void evaluateFadeLocked() {
        fadeEvaluated = true;
        scheduledFadeFrames = 0;
        if (crossfadeMs <= 0 || active == null || fading || outgoing != null) {
            return;
        }
        if (!active.buffer.isEos()) {
            return;
        }
        long remaining = active.buffer.framesAvailable();
        if (remaining <= 0) {
            return;
        }
        long desired = (long) crossfadeMs * SAMPLE_RATE / 1000L;
        long fade = Math.min(desired, remaining);
        long duration = active.worker.durationMs();
        long totalFrames = duration > 0
                ? duration * SAMPLE_RATE / 1000L
                : activeFramesRendered + remaining;
        if (config.clampFadeToThird && totalFrames > 0) {
            long third = totalFrames / 3L;
            if (third > 0) {
                fade = Math.min(fade, third);
            }
        }
        long minFade = config.minFadeMs * SAMPLE_RATE / 1000L;
        if (fade < minFade) {
            return;
        }
        scheduledFadeFrames = fade;
    }

    private boolean tryStartFadeLocked() {
        long fade = scheduledFadeFrames;
        scheduledFadeFrames = 0;
        fadeEvaluated = true;
        if (fade <= 0 || active == null || next == null) {
            return false;
        }
        long avail = active.buffer.framesAvailable();
        if (avail < fade) {
            fade = avail;
        }
        long minFade = config.minFadeMs * SAMPLE_RATE / 1000L;
        if (fade < minFade) {
            return false;
        }
        if (!next.started || next.worker.error() != null
                || next.buffer.framesAvailable() < fade) {
            // "Could not": the next stream is not ready for the fade.
            return false;
        }
        outgoing = active;
        active = next;
        next = null;
        fading = true;
        fadeFramesTotal = fade;
        fadeFramesConsumed = 0;
        activeStartMs = active.startPositionMs;
        activeFramesRendered = 0;
        fadeEvaluated = false;
        endedNotified = false;
        if (listener != null) {
            listener.onFadeStarted(fade);
            listener.onTrackChanged(active.track, active.startPositionMs);
        }
        maybeStartPrefetchLocked();
        return true;
    }

    private void finishOutgoingLocked() {
        cancelSlotLocked(outgoing);
        outgoing = null;
        fading = false;
        fadeFramesTotal = 0;
        fadeFramesConsumed = 0;
    }

    private void promoteNextLocked() {
        Slot old = active;
        active = next;
        next = null;
        activeStartMs = active.startPositionMs;
        activeFramesRendered = 0;
        fadeEvaluated = false;
        scheduledFadeFrames = 0;
        endedNotified = false;
        cancelSlotLocked(old);
        if (listener != null) {
            listener.onTrackChanged(active.track, active.startPositionMs);
        }
        maybeStartPrefetchLocked();
    }

    private void setBufferingLocked(boolean value) {
        if (buffering == value) {
            return;
        }
        buffering = value;
        if (listener != null) {
            listener.onBufferingChanged(value);
        }
    }
}
