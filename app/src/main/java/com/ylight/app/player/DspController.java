package com.ylight.app.player;

import android.content.Context;
import android.content.SharedPreferences;

import com.ylight.app.dsp.DspSettings;
import com.ylight.app.dsp.EqBand;
import com.ylight.app.dsp.GraphicEq;
import com.ylight.app.dsp.PartitionedConvolver;

/**
 * Persists and publishes the DSP configuration.
 *
 * <p>One instance per process, created by {@code AppWiring}. The settings
 * pages write through {@link #publish}; the audio processor reads the volatile
 * snapshot on the playback thread. Immutable {@link DspSettings} plus a
 * volatile reference make the handoff lock-free.
 */
public final class DspController {

    private static final String PREFS = "ylight_dsp";
    private static final String KEY_DIRECT = "direct";
    private static final String KEY_PREAMP = "preamp_db";
    private static final String KEY_AUTO_HEADROOM = "auto_headroom";
    private static final String KEY_LIMITER = "limiter";
    private static final String KEY_CEILING = "limiter_ceiling_db";
    private static final String KEY_RELEASE = "limiter_release_ms";
    private static final String KEY_LOOKAHEAD = "limiter_lookahead_ms";
    private static final String KEY_BAND = "band_";
    private static final String KEY_CROSSFEED = "crossfeed";
    private static final String KEY_CROSSFEED_MIX = "crossfeed_mix";
    private static final String KEY_WIDTH = "stereo_width";
    private static final String KEY_BALANCE = "balance";
    private static final String KEY_COMPRESSOR = "compressor";
    private static final String KEY_COMP_THRESHOLD = "compressor_threshold_db";
    private static final String KEY_COMP_RATIO = "compressor_ratio";
    private static final String KEY_COMP_MAKEUP = "compressor_makeup_db";
    private static final String KEY_BINAURAL = "binaural";
    private static final String KEY_BINAURAL_MIX = "binaural_mix";
    private static final String KEY_BINAURAL_AZIMUTH = "binaural_azimuth_deg";
    private static final String KEY_BINAURAL_HRIR = "binaural_hrir";
    private static final String KEY_HRIR_PATH = "hrir_path";
    private static final String KEY_HEAD_TRACKING = "head_tracking";
    private static final String KEY_CONVOLVER = "convolver";
    private static final String KEY_CONVOLVER_PATH = "convolver_path";
    private static final String KEY_REVERB = "reverb";
    private static final String KEY_REVERB_AMOUNT = "reverb_amount";
    private static final String KEY_REVERB_ROOM = "reverb_room";
    private static final String KEY_VINYL = "vinyl";
    private static final String KEY_VINYL_AMOUNT = "vinyl_amount";
    private static final String KEY_REPLAY_GAIN = "replay_gain";
    private static final String KEY_RG_DB = "replay_gain_db";
    private static final String KEY_RG_PEAK = "replay_gain_peak";
    private static final String KEY_CROSSFADE_MS = "crossfade_ms";
    private static final String KEY_EQ_MODE = "eq_mode";
    private static final String KEY_PARAM_COUNT = "parametric_count";
    private static final String KEY_PARAM_TYPE = "parametric_type_";
    private static final String KEY_PARAM_FREQ = "parametric_freq_";
    private static final String KEY_PARAM_GAIN = "parametric_gain_";
    private static final String KEY_PARAM_Q = "parametric_q_";

    /** Matches the hard cap of the core EQ cascade. */
    public static final int MAX_PARAM_BANDS = 16;

    /** EQ modes; the configured bands survive switching between them. */
    public static final int EQ_OFF = 0;
    public static final int EQ_GRAPHIC = 1;
    public static final int EQ_PARAMETRIC = 2;
    private static final EqBand[] NO_BANDS = new EqBand[0];

    public static final float DEFAULT_CEILING_DB = -0.5f;
    public static final float DEFAULT_RELEASE_MS = 150f;
    public static final float DEFAULT_LOOKAHEAD_MS = 2f;
    public static final float DEFAULT_CROSSFEED_MIX = 0.5f;
    public static final float DEFAULT_COMP_THRESHOLD_DB = -18f;
    public static final float DEFAULT_COMP_RATIO = 3f;
    public static final float DEFAULT_BINAURAL_MIX = 0.6f;
    public static final float DEFAULT_BINAURAL_AZIMUTH_DEG = 30f;

    private final Context context;
    private final SharedPreferences prefs;

    private volatile DspSettings cachedSettings;
    private volatile float[] cachedGains;
    private volatile float[] cachedImpulseResponse;
    private volatile float[][] cachedHrir;
    /** URI the cached audio files were successfully loaded from. */
    private volatile String loadedIrUri;
    private volatile String loadedHrirUri;
    private volatile EqBand[] cachedParametric = NO_BANDS;
    private volatile int cachedEqMode = EQ_GRAPHIC;
    private volatile float headYawDeg;

    // Heavy FFT banks are built on control threads and only swapped on the
    // audio thread (see prepareBanks).
    private volatile int audioChannels;
    private volatile PartitionedConvolver[] preparedConvolvers;
    private volatile PartitionedConvolver[] preparedHrir;
    private float[] preparedIrSource;
    private float[][] preparedHrirSource;
    private int preparedChannels;

    /** Same-process observers (e.g. the playback service) of DSP changes. */
    public interface Listener {
        void onSettingsChanged();
    }

    private final java.util.concurrent.CopyOnWriteArrayList<Listener> listeners =
            new java.util.concurrent.CopyOnWriteArrayList<>();

    public DspController(Context context) {
        this.context = context.getApplicationContext();
        this.prefs = this.context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void addListener(Listener listener) {
        listeners.addIfAbsent(listener);
    }

    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    public DspSettings settings() {
        ensureLoaded();
        return cachedSettings;
    }

    public float[] gains() {
        ensureLoaded();
        return cachedGains.clone();
    }

    public int eqMode() {
        ensureLoaded();
        return cachedEqMode;
    }

    public boolean parametricEnabled() {
        return eqMode() == EQ_PARAMETRIC;
    }

    public EqBand[] parametricBands() {
        ensureLoaded();
        return cachedParametric.clone();
    }

    /** Number of stored parametric bands, without copying the array. */
    public int parametricBandCount() {
        ensureLoaded();
        return cachedParametric.length;
    }

    /**
     * Bands the chain should use for the current mode: none when off, the
     * stored parametric set, or the 10 graphic sliders.
     */
    public EqBand[] activeEqBands(float[] graphicGains) {
        ensureLoaded();
        if (cachedEqMode == EQ_PARAMETRIC) {
            return cachedParametric;
        }
        if (cachedEqMode == EQ_OFF) {
            return NO_BANDS;
        }
        return GraphicEq.toBands(graphicGains);
    }

    /** Switches between Off, Graphic and Parametric, keeping all settings. */
    public void setEqMode(int mode) {
        ensureLoaded();
        cachedEqMode = mode == EQ_OFF || mode == EQ_PARAMETRIC ? mode : EQ_GRAPHIC;
        DspSettings next = cachedSettings.toBuilder()
                .eqBands(activeEqBands(cachedGains))
                .build();
        publish(next, cachedGains);
    }

    /** Stores the parametric bands and switches the EQ mode. */
    public void setParametric(EqBand[] bands, boolean enabled) {
        ensureLoaded();
        cachedParametric = bands.clone();
        cachedEqMode = enabled ? EQ_PARAMETRIC
                : (cachedEqMode == EQ_OFF ? EQ_OFF : EQ_GRAPHIC);
        DspSettings next = cachedSettings.toBuilder()
                .eqBands(activeEqBands(cachedGains))
                .build();
        publish(next, cachedGains);
    }

    /** Sets the preamp (AutoEq import carries its own preamp). */
    public void setPreamp(float preampDb) {
        ensureLoaded();
        publish(cachedSettings.toBuilder().preampDb(preampDb).build(), cachedGains);
    }

    /**
     * Updates the per-track ReplayGain values without touching the user's
     * other settings. Called on every track transition.
     */
    public void updateReplayGain(float gainDb, float peak) {
        DspSettings current = settings();
        if (current.replayGainDb == gainDb && current.replayGainPeak == peak) {
            return;
        }
        DspSettings next = current.toBuilder()
                .replayGainDb(gainDb)
                .replayGainPeak(peak)
                .build();
        if (current.replayGainEnabled) {
            publish(next, cachedGains);
        } else {
            // Not applied anyway: keep the snapshot fresh for a later enable
            // without writing SharedPreferences on every track transition.
            cachedSettings = next;
        }
    }

    /**
     * Sets the current track's stream loudness normalization gain in dB
     * (0 = none). Not persisted: applied per track from its measured loudness.
     */
    public void updateNormalizationGain(float gainDb) {
        DspSettings current = settings();
        if (current.normalizationDb == gainDb) {
            return;
        }
        DspSettings next = current.toBuilder()
                .normalizationDb(gainDb)
                .build();
        if (current.direct) {
            // Direct mode bypasses the chain; keep the snapshot so turning
            // processing on mid-track picks the gain up.
            cachedSettings = next;
        } else {
            publish(next, cachedGains);
        }
    }

    /**
     * Resets every DSP setting: modules off, direct mode on, parametric bands
     * cleared and loaded impulse responses dropped.
     */
    public void resetAll() {
        float[] zeros = new float[GraphicEq.ISO_FREQS.length];
        cachedParametric = NO_BANDS;
        cachedEqMode = EQ_OFF;
        cachedImpulseResponse = null;
        loadedIrUri = null;
        cachedHrir = null;
        loadedHrirUri = null;
        headYawDeg = 0f;
        publish(DspSettings.DIRECT, zeros);
    }

    /** Stores and publishes a new snapshot. Cheap enough for slider moves. */
    public void publish(DspSettings settings, float[] gains) {
        cachedGains = gains.clone();
        prepareBanks();
        cachedSettings = settings;
        // Persisting goes through the full key set and rewrites the whole
        // prefs file; slider drags publish at up to 10 Hz, so the disk write
        // is debounced: one write half a second after the last change.
        schedulePersist();
        for (Listener listener : listeners) {
            listener.onSettingsChanged();
        }
    }

    private static final long PERSIST_DELAY_MS = 500;

    private final android.os.Handler persistHandler =
            new android.os.Handler(android.os.Looper.getMainLooper());
    private final Runnable persistRunnable = new Runnable() {
        @Override
        public void run() {
            persistNow();
        }
    };

    private void schedulePersist() {
        persistHandler.removeCallbacks(persistRunnable);
        persistHandler.postDelayed(persistRunnable, PERSIST_DELAY_MS);
    }

    /** Writes the current state to SharedPreferences; called on the main thread. */
    private void persistNow() {
        DspSettings settings = cachedSettings;
        if (settings == null) {
            return;
        }
        float[] gains = cachedGains;
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(KEY_DIRECT, settings.direct);
        editor.putFloat(KEY_PREAMP, settings.preampDb);
        editor.putBoolean(KEY_AUTO_HEADROOM, settings.autoHeadroom);
        editor.putBoolean(KEY_LIMITER, settings.limiterEnabled);
        editor.putFloat(KEY_CEILING, settings.limiterCeilingDb);
        editor.putFloat(KEY_RELEASE, settings.limiterReleaseMs);
        editor.putFloat(KEY_LOOKAHEAD, settings.limiterLookaheadMs);
        for (int i = 0; i < gains.length; i++) {
            editor.putFloat(KEY_BAND + i, gains[i]);
        }
        editor.putBoolean(KEY_CROSSFEED, settings.crossfeedEnabled);
        editor.putFloat(KEY_CROSSFEED_MIX, settings.crossfeedMix);
        editor.putFloat(KEY_WIDTH, settings.stereoWidth);
        editor.putFloat(KEY_BALANCE, settings.balance);
        editor.putBoolean(KEY_COMPRESSOR, settings.compressorEnabled);
        editor.putFloat(KEY_COMP_THRESHOLD, settings.compressorThresholdDb);
        editor.putFloat(KEY_COMP_RATIO, settings.compressorRatio);
        editor.putFloat(KEY_COMP_MAKEUP, settings.compressorMakeupDb);
        editor.putBoolean(KEY_BINAURAL, settings.binauralEnabled);
        editor.putFloat(KEY_BINAURAL_MIX, settings.binauralMix);
        editor.putFloat(KEY_BINAURAL_AZIMUTH, settings.binauralAzimuthDeg);
        editor.putBoolean(KEY_BINAURAL_HRIR, settings.binauralHrirEnabled);
        editor.putString(KEY_HRIR_PATH, settings.hrirPath);
        editor.putBoolean(KEY_HEAD_TRACKING, settings.headTrackingEnabled);
        editor.putBoolean(KEY_CONVOLVER, settings.convolverEnabled);
        editor.putString(KEY_CONVOLVER_PATH, settings.convolverPath);
        editor.putBoolean(KEY_REVERB, settings.reverbEnabled);
        editor.putInt(KEY_REVERB_AMOUNT, settings.reverbAmount);
        editor.putInt(KEY_REVERB_ROOM, settings.reverbRoom);
        editor.putBoolean(KEY_VINYL, settings.vinylEnabled);
        editor.putInt(KEY_VINYL_AMOUNT, settings.vinylAmount);
        editor.putBoolean(KEY_REPLAY_GAIN, settings.replayGainEnabled);
        editor.putFloat(KEY_RG_DB, settings.replayGainDb);
        editor.putFloat(KEY_RG_PEAK, settings.replayGainPeak);
        editor.putInt(KEY_CROSSFADE_MS, settings.crossfadeMs);
        EqBand[] parametric = cachedParametric;
        editor.putInt(KEY_EQ_MODE, cachedEqMode);
        editor.putInt(KEY_PARAM_COUNT, parametric.length);
        for (int i = 0; i < parametric.length; i++) {
            editor.putString(KEY_PARAM_TYPE + i, parametric[i].type.name());
            editor.putFloat(KEY_PARAM_FREQ + i, parametric[i].freqHz);
            editor.putFloat(KEY_PARAM_GAIN + i, parametric[i].gainDb);
            editor.putFloat(KEY_PARAM_Q + i, parametric[i].q);
        }
        editor.apply();
    }

    private void ensureLoaded() {
        if (cachedSettings != null) {
            return;
        }
        synchronized (this) {
            if (cachedSettings != null) {
                return;
            }
            float[] gains = new float[GraphicEq.ISO_FREQS.length];
            for (int i = 0; i < gains.length; i++) {
                gains[i] = prefs.getFloat(KEY_BAND + i, 0f);
            }
            int paramCount = Math.max(0,
                    Math.min(MAX_PARAM_BANDS, prefs.getInt(KEY_PARAM_COUNT, 0)));
            EqBand[] parametric = new EqBand[paramCount];
            for (int i = 0; i < paramCount; i++) {
                parametric[i] = new EqBand(
                        parseType(prefs.getString(KEY_PARAM_TYPE + i, "PEAK")),
                        prefs.getFloat(KEY_PARAM_FREQ + i, 1000f),
                        prefs.getFloat(KEY_PARAM_GAIN + i, 0f),
                        prefs.getFloat(KEY_PARAM_Q + i, 1f));
            }
            int eqMode = prefs.getInt(KEY_EQ_MODE, EQ_GRAPHIC);
            if (eqMode != EQ_OFF && eqMode != EQ_PARAMETRIC) {
                eqMode = EQ_GRAPHIC;
            }
            DspSettings settings = new DspSettings.Builder()
                    .direct(prefs.getBoolean(KEY_DIRECT, true))
                    .preampDb(prefs.getFloat(KEY_PREAMP, 0f))
                    .autoHeadroom(prefs.getBoolean(KEY_AUTO_HEADROOM, true))
                    .limiterEnabled(prefs.getBoolean(KEY_LIMITER, false))
                    .limiterCeilingDb(prefs.getFloat(KEY_CEILING, DEFAULT_CEILING_DB))
                    .limiterReleaseMs(prefs.getFloat(KEY_RELEASE, DEFAULT_RELEASE_MS))
                    .limiterLookaheadMs(prefs.getFloat(KEY_LOOKAHEAD, DEFAULT_LOOKAHEAD_MS))
                    .eqBands(eqMode == EQ_PARAMETRIC ? parametric
                            : eqMode == EQ_OFF ? NO_BANDS : GraphicEq.toBands(gains))
                    .crossfeedEnabled(prefs.getBoolean(KEY_CROSSFEED, false))
                    .crossfeedMix(prefs.getFloat(KEY_CROSSFEED_MIX, DEFAULT_CROSSFEED_MIX))
                    .stereoWidth(prefs.getFloat(KEY_WIDTH, 1f))
                    .balance(prefs.getFloat(KEY_BALANCE, 0f))
                    .compressorEnabled(prefs.getBoolean(KEY_COMPRESSOR, false))
                    .compressorThresholdDb(prefs.getFloat(KEY_COMP_THRESHOLD,
                            DEFAULT_COMP_THRESHOLD_DB))
                    .compressorRatio(prefs.getFloat(KEY_COMP_RATIO, DEFAULT_COMP_RATIO))
                    .compressorMakeupDb(prefs.getFloat(KEY_COMP_MAKEUP, 0f))
                    .binauralEnabled(prefs.getBoolean(KEY_BINAURAL, false))
                    .binauralMix(prefs.getFloat(KEY_BINAURAL_MIX, DEFAULT_BINAURAL_MIX))
                    .binauralAzimuthDeg(prefs.getFloat(KEY_BINAURAL_AZIMUTH,
                            DEFAULT_BINAURAL_AZIMUTH_DEG))
                    .binauralHrirEnabled(prefs.getBoolean(KEY_BINAURAL_HRIR, false))
                    .hrirPath(prefs.getString(KEY_HRIR_PATH, null))
                    .headTrackingEnabled(prefs.getBoolean(KEY_HEAD_TRACKING, false))
                    .convolverEnabled(prefs.getBoolean(KEY_CONVOLVER, false))
                    .convolverPath(prefs.getString(KEY_CONVOLVER_PATH, null))
                    .reverbEnabled(prefs.getBoolean(KEY_REVERB, false))
                    .reverbAmount(prefs.getInt(KEY_REVERB_AMOUNT, 30))
                    .reverbRoom(prefs.getInt(KEY_REVERB_ROOM, 0))
                    .vinylEnabled(prefs.getBoolean(KEY_VINYL, false))
                    .vinylAmount(prefs.getInt(KEY_VINYL_AMOUNT, 50))
                    .replayGainEnabled(prefs.getBoolean(KEY_REPLAY_GAIN, false))
                    .replayGainDb(prefs.getFloat(KEY_RG_DB, 0f))
                    .replayGainPeak(prefs.getFloat(KEY_RG_PEAK, 1f))
                    .crossfadeMs(prefs.getInt(KEY_CROSSFADE_MS, 0))
                    .build();
            cachedGains = gains;
            cachedParametric = parametric;
            cachedEqMode = eqMode;
            cachedSettings = settings;
        }
    }

    private static EqBand.Type parseType(String name) {
        try {
            return EqBand.Type.valueOf(name);
        } catch (RuntimeException e) {
            return EqBand.Type.PEAK;
        }
    }

    /** Currently loaded impulse response, or null. */
    public float[] impulseResponse() {
        return cachedImpulseResponse;
    }

    /**
     * Loads the impulse response referenced by the persisted URI. Control
     * thread only (it reads a file); the audio thread just reads the cached
     * array.
     */
    public void restoreImpulseResponse() {
        loadImpulseResponse(prefs.getString(KEY_CONVOLVER_PATH, null));
    }

    /**
     * Loads and caches an impulse response from a content/file URI. A source
     * that is already loaded (the service restores on startup, the DSP page
     * repeats the same restore) is not read again.
     */
    public void loadImpulseResponse(String uriString) {
        String uri = uriString == null || uriString.isEmpty() ? null : uriString;
        if (uri == null) {
            if (cachedImpulseResponse == null && loadedIrUri == null) {
                return;
            }
        } else if (uri.equals(loadedIrUri) && cachedImpulseResponse != null) {
            return;
        }
        loadedIrUri = uri;
        cachedImpulseResponse = null;
        try (java.io.InputStream in = uri == null ? null : context.getContentResolver()
                .openInputStream(android.net.Uri.parse(uri))) {
            if (in != null) {
                cachedImpulseResponse = com.ylight.app.dsp.WavReader.read(in).samples;
            }
        } catch (Exception ignored) {
            cachedImpulseResponse = null;
        }
        prepareBanks();
    }

    /** Current HRIR profile as {left, right}, or null. */
    public float[][] hrirProfile() {
        return cachedHrir;
    }

    /** Loads the saved HRIR profile from its persisted URI (control thread). */
    public void restoreHrirProfile() {
        loadHrirProfile(prefs.getString(KEY_HRIR_PATH, null));
    }

    /** Loads a two-channel HRIR WAV from a content/file URI. */
    public void loadHrirProfile(String uriString) {
        String uri = uriString == null || uriString.isEmpty() ? null : uriString;
        if (uri == null) {
            if (cachedHrir == null && loadedHrirUri == null) {
                return;
            }
        } else if (uri.equals(loadedHrirUri) && cachedHrir != null) {
            return;
        }
        loadedHrirUri = uri;
        cachedHrir = null;
        try (java.io.InputStream in = uri == null ? null : context.getContentResolver()
                .openInputStream(android.net.Uri.parse(uri))) {
            if (in != null) {
                com.ylight.app.dsp.WavReader.Wav wav =
                        com.ylight.app.dsp.WavReader.read(in);
                if (wav.channelData.length >= 2) {
                    cachedHrir = new float[][]{wav.channelData[0], wav.channelData[1]};
                }
            }
        } catch (Exception ignored) {
            cachedHrir = null;
        }
        prepareBanks();
    }

    /** Smoothed head yaw from the sensor layer, degrees. */
    public float headYawDeg() {
        return headYawDeg;
    }

    public void setHeadYawDeg(float yawDegrees) {
        headYawDeg = yawDegrees;
    }

    // ------------------------------------------------------- loudness meter

    private volatile float momentaryLufs = Float.NaN;
    /** Set from the control thread, consumed at a block boundary. */
    private volatile boolean loudnessReset;
    /** Refcount of visible UI surfaces that want live metering. */
    private volatile int meteringCount;

    /**
     * Turns on loudness metering while at least one UI surface (the DSP page)
     * is showing the indicator. The meter itself runs in the audio path and
     * costs ~1% of a core, hence the opt-in.
     */
    public void acquireLoudnessMetering() {
        meteringCount++;
    }

    public void releaseLoudnessMetering() {
        meteringCount = Math.max(0, meteringCount - 1);
        if (meteringCount == 0) {
            momentaryLufs = Float.NaN;
        }
    }

    /** True while at least one UI surface shows the indicator. */
    public boolean isLoudnessMetering() {
        return meteringCount > 0;
    }

    /** Momentary LUFS of the audio being rendered, NaN while unknown. */
    public float momentaryLufs() {
        return momentaryLufs;
    }

    /** Audio thread: publishes the value of the last closed window. */
    public void setMomentaryLufs(float lufs) {
        momentaryLufs = lufs;
    }

    /** Track boundary: restart the momentary/integrated statistics. */
    public void resetLoudnessMeter() {
        loudnessReset = true;
    }

    /** Audio thread: picks up a pending reset at a block boundary. */
    public boolean takeLoudnessReset() {
        if (loudnessReset) {
            loudnessReset = false;
            return true;
        }
        return false;
    }

    /**
     * Channel count of the audio currently rendered. Called from the player's
     * configure() (not from the audio callback), so the FFT banks can be built
     * for the right layout.
     */
    public void setAudioChannels(int channels) {
        if (channels == audioChannels) {
            return;
        }
        audioChannels = channels;
        prepareBanks();
    }

    /** Pre-built convolver bank (one per channel, shared kernel), or null. */
    public PartitionedConvolver[] preparedConvolvers() {
        return preparedConvolvers;
    }

    /** Pre-built HRIR bank {L-&gt;L, L-&gt;R, R-&gt;L, R-&gt;R}, or null. */
    public PartitionedConvolver[] preparedHrir() {
        return preparedHrir;
    }

    /**
     * Rebuilds the FFT banks only when their source changed. Runs on control
     * threads (UI, service start, player configure), never on the audio
     * callback; the audio thread only reads the volatile references.
     *
     * <p>The kernels are built outside the lock: {@link #publish} calls this
     * from the UI thread on every slider tick, and building must not block
     * it behind a background IR load.
     */
    private void prepareBanks() {
        float[] ir;
        int channels;
        float[][] hrir;
        boolean buildIr;
        boolean buildHrir;
        synchronized (this) {
            ir = cachedImpulseResponse;
            channels = audioChannels;
            hrir = cachedHrir;
            buildIr = channels > 0
                    && (ir != preparedIrSource || channels != preparedChannels);
            buildHrir = hrir != preparedHrirSource;
        }

        PartitionedConvolver[] irBank = null;
        if (buildIr && ir != null && ir.length > 0) {
            PartitionedConvolver.Kernel kernel = PartitionedConvolver.kernel(
                    com.ylight.app.dsp.DspChain.CONVOLVER_BLOCK, ir);
            irBank = new PartitionedConvolver[channels];
            for (int c = 0; c < channels; c++) {
                irBank[c] = new PartitionedConvolver(kernel);
            }
        }
        PartitionedConvolver[] hrirBank = null;
        if (buildHrir && hrir != null && hrir.length >= 2) {
            PartitionedConvolver.Kernel left = PartitionedConvolver.kernel(
                    com.ylight.app.dsp.BinauralRenderer.HRIR_BLOCK, hrir[0]);
            PartitionedConvolver.Kernel right = PartitionedConvolver.kernel(
                    com.ylight.app.dsp.BinauralRenderer.HRIR_BLOCK, hrir[1]);
            hrirBank = new PartitionedConvolver[]{
                    new PartitionedConvolver(left),
                    new PartitionedConvolver(right),
                    new PartitionedConvolver(right),
                    new PartitionedConvolver(left)};
        }

        synchronized (this) {
            // The source may have changed while we were building; a newer
            // prepareBanks() call owns the swap then.
            if (buildIr && ir == cachedImpulseResponse && channels == audioChannels) {
                preparedIrSource = ir;
                preparedChannels = channels;
                preparedConvolvers = irBank;
            }
            if (buildHrir && hrir == cachedHrir) {
                preparedHrirSource = hrir;
                preparedHrir = hrirBank;
            }
        }
    }
}
