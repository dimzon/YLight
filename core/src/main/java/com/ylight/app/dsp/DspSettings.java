package com.ylight.app.dsp;

/**
 * Immutable DSP configuration snapshot.
 *
 * <p>{@link #isDirect()} is the single source of truth for the direct mode:
 * either the user switched it on, or nothing in the chain can change the
 * signal. The audio adapter must report itself inactive in that case so the
 * player bypasses the processor completely.
 */
public final class DspSettings {

    public final boolean direct;
    public final float preampDb;
    public final boolean autoHeadroom;
    public final EqBand[] eqBands;
    public final boolean limiterEnabled;
    public final float limiterCeilingDb;
    public final float limiterReleaseMs;
    public final float limiterLookaheadMs;

    public final boolean crossfeedEnabled;
    public final float crossfeedMix;
    public final float crossfeedCutoffHz;

    public final float stereoWidth;
    public final float balance;

    public final boolean compressorEnabled;
    public final float compressorThresholdDb;
    public final float compressorRatio;
    public final float compressorAttackMs;
    public final float compressorReleaseMs;
    public final float compressorMakeupDb;

    public final boolean binauralEnabled;
    public final float binauralMix;
    public final float binauralAzimuthDeg;
    public final boolean binauralHrirEnabled;
    public final String hrirPath;
    public final boolean headTrackingEnabled;

    public final boolean ditherEnabled;

    public final boolean convolverEnabled;
    public final String convolverPath;

    /** Freeverb room: on/off, amount 0..100 and room size (Reverb.ROOM..BIG_HALL). */
    public final boolean reverbEnabled;
    public final int reverbAmount;
    public final int reverbRoom;

    /** Vinyl record effect: on/off and the amount 0..100. */
    public final boolean vinylEnabled;
    public final int vinylAmount;

    public final boolean replayGainEnabled;
    public final float replayGainDb;
    public final float replayGainPeak;

    /**
     * Per-track stream loudness normalization gain, in dB; 0 = none. Not a
     * user setting: set from the track's measured loudness on track start.
     */
    public final float normalizationDb;

    /** Crossfade between tracks, in milliseconds; 0 = off (gapless). */
    public final int crossfadeMs;

    public static final DspSettings DIRECT = new Builder().direct(true).build();

    private DspSettings(Builder b) {
        this.direct = b.direct;
        this.preampDb = b.preampDb;
        this.autoHeadroom = b.autoHeadroom;
        this.eqBands = b.eqBands.clone();
        this.limiterEnabled = b.limiterEnabled;
        this.limiterCeilingDb = b.limiterCeilingDb;
        this.limiterReleaseMs = b.limiterReleaseMs;
        this.limiterLookaheadMs = b.limiterLookaheadMs;
        this.crossfeedEnabled = b.crossfeedEnabled;
        this.crossfeedMix = b.crossfeedMix;
        this.crossfeedCutoffHz = b.crossfeedCutoffHz;
        this.stereoWidth = b.stereoWidth;
        this.balance = b.balance;
        this.compressorEnabled = b.compressorEnabled;
        this.compressorThresholdDb = b.compressorThresholdDb;
        this.compressorRatio = b.compressorRatio;
        this.compressorAttackMs = b.compressorAttackMs;
        this.compressorReleaseMs = b.compressorReleaseMs;
        this.compressorMakeupDb = b.compressorMakeupDb;
        this.binauralEnabled = b.binauralEnabled;
        this.binauralMix = b.binauralMix;
        this.binauralAzimuthDeg = b.binauralAzimuthDeg;
        this.binauralHrirEnabled = b.binauralHrirEnabled;
        this.hrirPath = b.hrirPath;
        this.headTrackingEnabled = b.headTrackingEnabled;
        this.ditherEnabled = b.ditherEnabled;
        this.convolverEnabled = b.convolverEnabled;
        this.convolverPath = b.convolverPath;
        this.reverbEnabled = b.reverbEnabled;
        this.reverbAmount = b.reverbAmount;
        this.reverbRoom = b.reverbRoom;
        this.vinylEnabled = b.vinylEnabled;
        this.vinylAmount = b.vinylAmount;
        this.replayGainEnabled = b.replayGainEnabled;
        this.replayGainDb = b.replayGainDb;
        this.replayGainPeak = b.replayGainPeak;
        this.normalizationDb = b.normalizationDb;
        this.crossfadeMs = b.crossfadeMs;
    }

    /** True when the chain must not touch the samples at all. */
    public boolean isDirect() {
        if (direct) {
            return true;
        }
        if (preampDb != 0f || limiterEnabled || crossfeedEnabled
                || stereoWidth != 1f || balance != 0f || compressorEnabled
                || binauralEnabled || ditherEnabled || convolverEnabled
                || (replayGainEnabled && replayGainDb != 0f)
                || normalizationDb != 0f
                || (reverbEnabled && reverbAmount > 0)
                || (vinylEnabled && vinylAmount > 0)
                || crossfadeMs > 0) {
            return false;
        }
        for (EqBand band : eqBands) {
            if (!band.isIdentity()) {
                return false;
            }
        }
        return true;
    }

    public boolean hasEq() {
        for (EqBand band : eqBands) {
            if (!band.isIdentity()) {
                return true;
            }
        }
        return false;
    }

    /** Sum of positive EQ gains: a safe upper bound for the needed headroom. */
    public float eqMaxGainDb() {
        float max = 0f;
        for (EqBand band : eqBands) {
            if (band.type == EqBand.Type.PEAK
                    || band.type == EqBand.Type.LOW_SHELF
                    || band.type == EqBand.Type.HIGH_SHELF) {
                max += Math.max(0f, band.gainDb);
            }
        }
        return max;
    }

    public float headroomDb() {
        return autoHeadroom ? -Math.max(0f, eqMaxGainDb()) : 0f;
    }

    /** Static gain before the EQ, including ReplayGain and stream normalization. */
    public float effectivePreampDb() {
        float gain = preampDb + headroomDb() + normalizationDb;
        if (replayGainEnabled) {
            gain += ReplayGain.protectGain(replayGainDb, replayGainPeak,
                    limiterCeilingDb);
        }
        return gain;
    }

    /** Copies this snapshot into a builder, for changing one field at a time. */
    public Builder toBuilder() {
        return new Builder()
                .direct(direct)
                .preampDb(preampDb)
                .autoHeadroom(autoHeadroom)
                .eqBands(eqBands)
                .limiterEnabled(limiterEnabled)
                .limiterCeilingDb(limiterCeilingDb)
                .limiterReleaseMs(limiterReleaseMs)
                .limiterLookaheadMs(limiterLookaheadMs)
                .crossfeedEnabled(crossfeedEnabled)
                .crossfeedMix(crossfeedMix)
                .crossfeedCutoffHz(crossfeedCutoffHz)
                .stereoWidth(stereoWidth)
                .balance(balance)
                .compressorEnabled(compressorEnabled)
                .compressorThresholdDb(compressorThresholdDb)
                .compressorRatio(compressorRatio)
                .compressorAttackMs(compressorAttackMs)
                .compressorReleaseMs(compressorReleaseMs)
                .compressorMakeupDb(compressorMakeupDb)
                .binauralEnabled(binauralEnabled)
                .binauralMix(binauralMix)
                .binauralAzimuthDeg(binauralAzimuthDeg)
                .binauralHrirEnabled(binauralHrirEnabled)
                .hrirPath(hrirPath)
                .headTrackingEnabled(headTrackingEnabled)
                .ditherEnabled(ditherEnabled)
                .convolverEnabled(convolverEnabled)
                .convolverPath(convolverPath)
                .reverbEnabled(reverbEnabled)
                .reverbAmount(reverbAmount)
                .reverbRoom(reverbRoom)
                .vinylEnabled(vinylEnabled)
                .vinylAmount(vinylAmount)
                .replayGainEnabled(replayGainEnabled)
                .replayGainDb(replayGainDb)
                .replayGainPeak(replayGainPeak)
                .normalizationDb(normalizationDb)
                .crossfadeMs(crossfadeMs);
    }

    public static final class Builder {
        private boolean direct;
        private float preampDb;
        private boolean autoHeadroom = true;
        private EqBand[] eqBands = new EqBand[0];
        private boolean limiterEnabled;
        private float limiterCeilingDb = -0.5f;
        private float limiterReleaseMs = 150f;
        private float limiterLookaheadMs = 2f;

        private boolean crossfeedEnabled;
        private float crossfeedMix = 0.5f;
        private float crossfeedCutoffHz = 700f;

        private float stereoWidth = 1f;
        private float balance;

        private boolean compressorEnabled;
        private float compressorThresholdDb = -18f;
        private float compressorRatio = 3f;
        private float compressorAttackMs = 10f;
        private float compressorReleaseMs = 200f;
        private float compressorMakeupDb;

        private boolean binauralEnabled;
        private float binauralMix = 0.6f;
        private float binauralAzimuthDeg = 30f;
        private boolean binauralHrirEnabled;
        private String hrirPath;
        private boolean headTrackingEnabled;

        private boolean ditherEnabled;
        private boolean convolverEnabled;
        private String convolverPath;
        private boolean reverbEnabled;
        private int reverbAmount = 30;
        private int reverbRoom = Reverb.ROOM;
        private boolean vinylEnabled;
        private int vinylAmount = 50;

        private boolean replayGainEnabled;
        private float replayGainDb;
        private float replayGainPeak = 1f;
        private float normalizationDb;
        private int crossfadeMs;

        public Builder direct(boolean value) {
            this.direct = value;
            return this;
        }

        public Builder preampDb(float value) {
            this.preampDb = value;
            return this;
        }

        public Builder autoHeadroom(boolean value) {
            this.autoHeadroom = value;
            return this;
        }

        public Builder eqBands(EqBand[] value) {
            this.eqBands = value == null ? new EqBand[0] : value.clone();
            return this;
        }

        public Builder limiterEnabled(boolean value) {
            this.limiterEnabled = value;
            return this;
        }

        public Builder limiterCeilingDb(float value) {
            this.limiterCeilingDb = value;
            return this;
        }

        public Builder limiterReleaseMs(float value) {
            this.limiterReleaseMs = value;
            return this;
        }

        public Builder limiterLookaheadMs(float value) {
            this.limiterLookaheadMs = value;
            return this;
        }

        public Builder crossfeedEnabled(boolean value) {
            this.crossfeedEnabled = value;
            return this;
        }

        public Builder crossfeedMix(float value) {
            this.crossfeedMix = value;
            return this;
        }

        public Builder crossfeedCutoffHz(float value) {
            this.crossfeedCutoffHz = value;
            return this;
        }

        public Builder stereoWidth(float value) {
            this.stereoWidth = value;
            return this;
        }

        public Builder balance(float value) {
            this.balance = value;
            return this;
        }

        public Builder compressorEnabled(boolean value) {
            this.compressorEnabled = value;
            return this;
        }

        public Builder compressorThresholdDb(float value) {
            this.compressorThresholdDb = value;
            return this;
        }

        public Builder compressorRatio(float value) {
            this.compressorRatio = value;
            return this;
        }

        public Builder compressorAttackMs(float value) {
            this.compressorAttackMs = value;
            return this;
        }

        public Builder compressorReleaseMs(float value) {
            this.compressorReleaseMs = value;
            return this;
        }

        public Builder compressorMakeupDb(float value) {
            this.compressorMakeupDb = value;
            return this;
        }

        public Builder binauralEnabled(boolean value) {
            this.binauralEnabled = value;
            return this;
        }

        public Builder binauralMix(float value) {
            this.binauralMix = value;
            return this;
        }

        public Builder binauralAzimuthDeg(float value) {
            this.binauralAzimuthDeg = value;
            return this;
        }

        public Builder binauralHrirEnabled(boolean value) {
            this.binauralHrirEnabled = value;
            return this;
        }

        public Builder hrirPath(String value) {
            this.hrirPath = value;
            return this;
        }

        public Builder headTrackingEnabled(boolean value) {
            this.headTrackingEnabled = value;
            return this;
        }

        public Builder ditherEnabled(boolean value) {
            this.ditherEnabled = value;
            return this;
        }

        public Builder convolverEnabled(boolean value) {
            this.convolverEnabled = value;
            return this;
        }

        public Builder convolverPath(String value) {
            this.convolverPath = value;
            return this;
        }

        public Builder reverbEnabled(boolean value) {
            this.reverbEnabled = value;
            return this;
        }

        public Builder reverbAmount(int value) {
            this.reverbAmount = Reverb.clampAmount(value);
            return this;
        }

        public Builder reverbRoom(int value) {
            this.reverbRoom = Reverb.clampRoom(value);
            return this;
        }

        public Builder vinylEnabled(boolean value) {
            this.vinylEnabled = value;
            return this;
        }

        public Builder vinylAmount(int value) {
            this.vinylAmount = Vinyl.clampAmount(value);
            return this;
        }

        public Builder replayGainEnabled(boolean value) {
            this.replayGainEnabled = value;
            return this;
        }

        public Builder replayGainDb(float value) {
            this.replayGainDb = value;
            return this;
        }

        public Builder replayGainPeak(float value) {
            this.replayGainPeak = value;
            return this;
        }

        public Builder normalizationDb(float value) {
            this.normalizationDb = value;
            return this;
        }

        public Builder crossfadeMs(int value) {
            this.crossfadeMs = Math.max(0, value);
            return this;
        }

        public DspSettings build() {
            return new DspSettings(this);
        }
    }
}
