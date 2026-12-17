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
 * <p>The settings page writes through {@link #publish}; the audio processor
 * reads the volatile snapshot on the playback thread. Immutable
 * {@link DspSettings} plus a volatile reference make the handoff lock-free.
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
    private static final String KEY_DITHER = "dither";
    private static final String KEY_CONVOLVER = "convolver";
    private static final String KEY_CONVOLVER_PATH = "convolver_path";
    private static final String KEY_RESAMPLER = "resampler";
    private static final String KEY_REPLAY_GAIN = "replay_gain";
    private static final String KEY_RG_DB = "replay_gain_db";
    private static final String KEY_RG_PEAK = "replay_gain_peak";
    private static final String KEY_EQ_MODE = "eq_mode";
    private static final String KEY_PARAM_ENABLED = "parametric_enabled";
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

    private static volatile DspSettings cachedSettings;
    private static volatile float[] cachedGains;
    private static volatile float[] cachedImpulseResponse;
    private static volatile float[][] cachedHrir;
    private static volatile EqBand[] cachedParametric = NO_BANDS;
    private static volatile int cachedEqMode = EQ_GRAPHIC;
    private static volatile float headYawDeg;

    // Heavy FFT banks are built on control threads and only swapped on the
    // audio thread (see prepareBanks).
    private static volatile int audioChannels;
    private static volatile PartitionedConvolver[] preparedConvolvers;
    private static volatile PartitionedConvolver[] preparedHrir;
    private static float[] preparedIrSource;
    private static float[][] preparedHrirSource;
    private static int preparedChannels;

    /** Same-process observers (e.g. the playback service) of DSP changes. */
    public interface Listener {
        void onSettingsChanged();
    }

    private static final java.util.concurrent.CopyOnWriteArrayList<Listener> listeners =
            new java.util.concurrent.CopyOnWriteArrayList<>();

    public static void addListener(Listener listener) {
        listeners.addIfAbsent(listener);
    }

    public static void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    private DspController() {
    }

    public static DspSettings settings(Context context) {
        ensureLoaded(context);
        return cachedSettings;
    }

    public static float[] gains(Context context) {
        ensureLoaded(context);
        return cachedGains.clone();
    }

    public static int eqMode(Context context) {
        ensureLoaded(context);
        return cachedEqMode;
    }

    public static boolean parametricEnabled(Context context) {
        return eqMode(context) == EQ_PARAMETRIC;
    }

    public static EqBand[] parametricBands(Context context) {
        ensureLoaded(context);
        return cachedParametric.clone();
    }

    /**
     * Bands the chain should use for the current mode: none when off, the
     * stored parametric set, or the 10 graphic sliders.
     */
    public static EqBand[] activeEqBands(Context context, float[] graphicGains) {
        ensureLoaded(context);
        if (cachedEqMode == EQ_PARAMETRIC) {
            return cachedParametric;
        }
        if (cachedEqMode == EQ_OFF) {
            return NO_BANDS;
        }
        return GraphicEq.toBands(graphicGains);
    }

    /** Switches between Off, Graphic and Parametric, keeping all settings. */
    public static void setEqMode(Context context, int mode) {
        ensureLoaded(context);
        cachedEqMode = mode == EQ_OFF || mode == EQ_PARAMETRIC ? mode : EQ_GRAPHIC;
        DspSettings next = cachedSettings.toBuilder()
                .eqBands(activeEqBands(context, cachedGains))
                .build();
        publish(context, next, cachedGains);
    }

    /** Stores the parametric bands and switches the EQ mode. */
    public static void setParametric(Context context, EqBand[] bands, boolean enabled) {
        ensureLoaded(context);
        cachedParametric = bands.clone();
        cachedEqMode = enabled ? EQ_PARAMETRIC
                : (cachedEqMode == EQ_OFF ? EQ_OFF : EQ_GRAPHIC);
        DspSettings next = cachedSettings.toBuilder()
                .eqBands(activeEqBands(context, cachedGains))
                .build();
        publish(context, next, cachedGains);
    }

    /** Sets the preamp (AutoEq import carries its own preamp). */
    public static void setPreamp(Context context, float preampDb) {
        ensureLoaded(context);
        publish(context, cachedSettings.toBuilder().preampDb(preampDb).build(), cachedGains);
    }

    /**
     * Updates the per-track ReplayGain values without touching the user's
     * other settings. Called on every track transition.
     */
    public static void updateReplayGain(Context context, float gainDb, float peak) {
        DspSettings current = settings(context);
        if (current.replayGainDb == gainDb && current.replayGainPeak == peak) {
            return;
        }
        DspSettings next = current.toBuilder()
                .replayGainDb(gainDb)
                .replayGainPeak(peak)
                .build();
        if (current.replayGainEnabled) {
            publish(context, next, cachedGains);
        } else {
            // Not applied anyway: keep the snapshot fresh for a later enable
            // without writing SharedPreferences on every track transition.
            cachedSettings = next;
        }
    }

    /** Stores and publishes a new snapshot. Cheap enough for slider moves. */
    public static void publish(Context context, DspSettings settings, float[] gains) {
        cachedGains = gains.clone();
        prepareBanks();
        cachedSettings = settings;
        SharedPreferences.Editor editor = prefs(context).edit();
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
        editor.putBoolean(KEY_DITHER, settings.ditherEnabled);
        editor.putBoolean(KEY_CONVOLVER, settings.convolverEnabled);
        editor.putString(KEY_CONVOLVER_PATH, settings.convolverPath);
        editor.putBoolean(KEY_RESAMPLER, settings.resamplerEnabled);
        editor.putBoolean(KEY_REPLAY_GAIN, settings.replayGainEnabled);
        editor.putFloat(KEY_RG_DB, settings.replayGainDb);
        editor.putFloat(KEY_RG_PEAK, settings.replayGainPeak);
        EqBand[] parametric = cachedParametric;
        editor.putInt(KEY_EQ_MODE, cachedEqMode);
        editor.putBoolean(KEY_PARAM_ENABLED, cachedEqMode == EQ_PARAMETRIC);
        editor.putInt(KEY_PARAM_COUNT, parametric.length);
        for (int i = 0; i < parametric.length; i++) {
            editor.putString(KEY_PARAM_TYPE + i, parametric[i].type.name());
            editor.putFloat(KEY_PARAM_FREQ + i, parametric[i].freqHz);
            editor.putFloat(KEY_PARAM_GAIN + i, parametric[i].gainDb);
            editor.putFloat(KEY_PARAM_Q + i, parametric[i].q);
        }
        editor.apply();
        for (Listener listener : listeners) {
            listener.onSettingsChanged();
        }
    }

    private static void ensureLoaded(Context context) {
        if (cachedSettings != null) {
            return;
        }
        synchronized (DspController.class) {
            if (cachedSettings != null) {
                return;
            }
            SharedPreferences p = prefs(context);
            float[] gains = new float[GraphicEq.ISO_FREQS.length];
            for (int i = 0; i < gains.length; i++) {
                gains[i] = p.getFloat(KEY_BAND + i, 0f);
            }
            int paramCount = Math.max(0,
                    Math.min(MAX_PARAM_BANDS, p.getInt(KEY_PARAM_COUNT, 0)));
            EqBand[] parametric = new EqBand[paramCount];
            for (int i = 0; i < paramCount; i++) {
                parametric[i] = new EqBand(
                        parseType(p.getString(KEY_PARAM_TYPE + i, "PEAK")),
                        p.getFloat(KEY_PARAM_FREQ + i, 1000f),
                        p.getFloat(KEY_PARAM_GAIN + i, 0f),
                        p.getFloat(KEY_PARAM_Q + i, 1f));
            }
            int eqMode = p.getInt(KEY_EQ_MODE,
                    p.getBoolean(KEY_PARAM_ENABLED, false) ? EQ_PARAMETRIC : EQ_GRAPHIC);
            if (eqMode != EQ_OFF && eqMode != EQ_PARAMETRIC) {
                eqMode = EQ_GRAPHIC;
            }
            DspSettings settings = new DspSettings.Builder()
                    .direct(p.getBoolean(KEY_DIRECT, true))
                    .preampDb(p.getFloat(KEY_PREAMP, 0f))
                    .autoHeadroom(p.getBoolean(KEY_AUTO_HEADROOM, true))
                    .limiterEnabled(p.getBoolean(KEY_LIMITER, false))
                    .limiterCeilingDb(p.getFloat(KEY_CEILING, DEFAULT_CEILING_DB))
                    .limiterReleaseMs(p.getFloat(KEY_RELEASE, DEFAULT_RELEASE_MS))
                    .limiterLookaheadMs(p.getFloat(KEY_LOOKAHEAD, DEFAULT_LOOKAHEAD_MS))
                    .eqBands(eqMode == EQ_PARAMETRIC ? parametric
                            : eqMode == EQ_OFF ? NO_BANDS : GraphicEq.toBands(gains))
                    .crossfeedEnabled(p.getBoolean(KEY_CROSSFEED, false))
                    .crossfeedMix(p.getFloat(KEY_CROSSFEED_MIX, DEFAULT_CROSSFEED_MIX))
                    .stereoWidth(p.getFloat(KEY_WIDTH, 1f))
                    .balance(p.getFloat(KEY_BALANCE, 0f))
                    .compressorEnabled(p.getBoolean(KEY_COMPRESSOR, false))
                    .compressorThresholdDb(p.getFloat(KEY_COMP_THRESHOLD,
                            DEFAULT_COMP_THRESHOLD_DB))
                    .compressorRatio(p.getFloat(KEY_COMP_RATIO, DEFAULT_COMP_RATIO))
                    .compressorMakeupDb(p.getFloat(KEY_COMP_MAKEUP, 0f))
                    .binauralEnabled(p.getBoolean(KEY_BINAURAL, false))
                    .binauralMix(p.getFloat(KEY_BINAURAL_MIX, DEFAULT_BINAURAL_MIX))
                    .binauralAzimuthDeg(p.getFloat(KEY_BINAURAL_AZIMUTH,
                            DEFAULT_BINAURAL_AZIMUTH_DEG))
                    .binauralHrirEnabled(p.getBoolean(KEY_BINAURAL_HRIR, false))
                    .hrirPath(p.getString(KEY_HRIR_PATH, null))
                    .headTrackingEnabled(p.getBoolean(KEY_HEAD_TRACKING, false))
                    .ditherEnabled(p.getBoolean(KEY_DITHER, false))
                    .convolverEnabled(p.getBoolean(KEY_CONVOLVER, false))
                    .convolverPath(p.getString(KEY_CONVOLVER_PATH, null))
                    .resamplerEnabled(p.getBoolean(KEY_RESAMPLER, false))
                    .replayGainEnabled(p.getBoolean(KEY_REPLAY_GAIN, false))
                    .replayGainDb(p.getFloat(KEY_RG_DB, 0f))
                    .replayGainPeak(p.getFloat(KEY_RG_PEAK, 1f))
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
    public static float[] impulseResponse() {
        return cachedImpulseResponse;
    }

    /**
     * Loads the impulse response referenced by the persisted URI. Control
     * thread only (it reads a file); the audio thread just reads the cached
     * array.
     */
    public static void restoreImpulseResponse(Context context) {
        loadImpulseResponse(context, prefs(context).getString(KEY_CONVOLVER_PATH, null));
    }

    /** Loads and caches an impulse response from a content/file URI. */
    public static void loadImpulseResponse(Context context, String uriString) {
        cachedImpulseResponse = null;
        try (java.io.InputStream in = uriString == null || uriString.isEmpty()
                ? null : context.getContentResolver()
                .openInputStream(android.net.Uri.parse(uriString))) {
            if (in != null) {
                cachedImpulseResponse = com.ylight.app.dsp.WavReader.read(in).samples;
            }
        } catch (Exception ignored) {
            cachedImpulseResponse = null;
        }
        prepareBanks();
    }

    /** Current HRIR profile as {left, right}, or null. */
    public static float[][] hrirProfile() {
        return cachedHrir;
    }

    /** Loads the saved HRIR profile from its persisted URI (control thread). */
    public static void restoreHrirProfile(Context context) {
        loadHrirProfile(context, prefs(context).getString(KEY_HRIR_PATH, null));
    }

    /** Loads a two-channel HRIR WAV from a content/file URI. */
    public static void loadHrirProfile(Context context, String uriString) {
        cachedHrir = null;
        try (java.io.InputStream in = uriString == null || uriString.isEmpty()
                ? null : context.getContentResolver()
                .openInputStream(android.net.Uri.parse(uriString))) {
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
    public static float headYawDeg() {
        return headYawDeg;
    }

    public static void setHeadYawDeg(float yawDegrees) {
        headYawDeg = yawDegrees;
    }

    /**
     * Channel count of the audio currently rendered. Called from the player's
     * configure() (not from the audio callback), so the FFT banks can be built
     * for the right layout.
     */
    public static void setAudioChannels(int channels) {
        if (channels == audioChannels) {
            return;
        }
        audioChannels = channels;
        prepareBanks();
    }

    /** Pre-built convolver bank (one per channel, shared kernel), or null. */
    public static PartitionedConvolver[] preparedConvolvers() {
        return preparedConvolvers;
    }

    /** Pre-built HRIR bank {L-&gt;L, L-&gt;R, R-&gt;L, R-&gt;R}, or null. */
    public static PartitionedConvolver[] preparedHrir() {
        return preparedHrir;
    }

    /**
     * Rebuilds the FFT banks only when their source changed. Runs on control
     * threads (UI, service start, player configure), never on the audio
     * callback; the audio thread only reads the volatile references.
     */
    private static synchronized void prepareBanks() {
        int channels = audioChannels;
        if (channels > 0) {
            float[] ir = cachedImpulseResponse;
            if (ir != preparedIrSource || channels != preparedChannels) {
                preparedIrSource = ir;
                preparedChannels = channels;
                if (ir != null && ir.length > 0) {
                    PartitionedConvolver.Kernel kernel = PartitionedConvolver.kernel(
                            com.ylight.app.dsp.DspChain.CONVOLVER_BLOCK, ir);
                    PartitionedConvolver[] bank = new PartitionedConvolver[channels];
                    for (int c = 0; c < channels; c++) {
                        bank[c] = new PartitionedConvolver(kernel);
                    }
                    preparedConvolvers = bank;
                } else {
                    preparedConvolvers = null;
                }
            }
        }
        float[][] hrir = cachedHrir;
        if (hrir != preparedHrirSource) {
            preparedHrirSource = hrir;
            if (hrir != null && hrir.length >= 2) {
                PartitionedConvolver.Kernel left = PartitionedConvolver.kernel(
                        com.ylight.app.dsp.BinauralRenderer.HRIR_BLOCK, hrir[0]);
                PartitionedConvolver.Kernel right = PartitionedConvolver.kernel(
                        com.ylight.app.dsp.BinauralRenderer.HRIR_BLOCK, hrir[1]);
                preparedHrir = new PartitionedConvolver[]{
                        new PartitionedConvolver(left),
                        new PartitionedConvolver(right),
                        new PartitionedConvolver(right),
                        new PartitionedConvolver(left)};
            } else {
                preparedHrir = null;
            }
        }
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
