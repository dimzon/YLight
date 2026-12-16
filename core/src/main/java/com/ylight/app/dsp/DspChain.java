package com.ylight.app.dsp;

/**
 * Pure-Java DSP chain: gain (preamp/headroom/ReplayGain), EQ cascade, crossfeed,
 * stereo tools, binaural renderer, compressor, safety limiter and dither.
 *
 * <p>Direct mode is strict: when {@link DspSettings#isDirect()} is true the
 * chain reports {@link #isActive()} false and {@link #process} returns without
 * touching a single sample.
 *
 * <p>Not thread-safe. Configure and push settings from the control thread at a
 * block boundary; call process from the audio thread.
 */
public final class DspChain {

    private static final float GAIN_RAMP_MS = 15f;
    private static final float DITHER_LSB = 1f / 32768f;
    private static final int CONVOLVER_BLOCK = 128;

    private final EqProcessor eq = new EqProcessor();
    private final Limiter limiter = new Limiter();
    private final Crossfeed crossfeed = new Crossfeed();
    private final StereoWidth stereo = new StereoWidth();
    private final Compressor compressor = new Compressor();
    private final BinauralRenderer binaural = new BinauralRenderer();
    private final Dither dither = new Dither(0xC0FFEE);

    private PartitionedConvolver[] convolvers;
    private float[] impulseResponse;
    private float[] channelScratch = new float[0];
    private boolean convolverActive;

    private DspSettings settings = DspSettings.DIRECT;
    private int sampleRate = -1;
    private int channels = -1;

    private boolean active;
    private boolean eqActive;
    private boolean limiterActive;
    private boolean crossfeedActive;
    private boolean compressorActive;
    private boolean binauralActive;
    private boolean ditherActive;
    private boolean gainActive;
    private float currentGain = 1f;
    private float targetGain = 1f;
    private float gainStep;

    public void configure(int sampleRateHz, int channelCount) {
        if (sampleRateHz <= 0 || channelCount <= 0) {
            throw new IllegalArgumentException("bad format");
        }
        boolean formatChanged = sampleRateHz != sampleRate || channelCount != channels;
        sampleRate = sampleRateHz;
        channels = channelCount;
        eq.configure(channelCount);
        limiter.configure(sampleRateHz, channelCount);
        crossfeed.configure(sampleRateHz, channelCount);
        stereo.configure(channelCount);
        compressor.configure(sampleRateHz, channelCount);
        binaural.configure(sampleRateHz, channelCount);
        if (impulseResponse != null) {
            rebuildConvolvers();
        }
        if (formatChanged) {
            // Coefficients depend on the sample rate.
            applySettings(settings);
        }
    }

    /**
     * Sets the impulse response used by the convolver stage. The array is
     * treated as immutable and not copied; pass {@code null} to disable.
     * Call from the control thread: this allocates the partitioned FFT state.
     */
    public void setImpulseResponse(float[] impulse) {
        impulseResponse = impulse;
        rebuildConvolvers();
        convolverActive = convolvers != null
                && settings.convolverEnabled && !settings.isDirect();
    }

    private void rebuildConvolvers() {
        if (impulseResponse == null || impulseResponse.length == 0 || channels <= 0) {
            convolvers = null;
            return;
        }
        convolvers = new PartitionedConvolver[channels];
        for (int c = 0; c < channels; c++) {
            convolvers[c] = new PartitionedConvolver(CONVOLVER_BLOCK, impulseResponse);
        }
    }

    public void setSettings(DspSettings value) {
        settings = value == null ? DspSettings.DIRECT : value;
        if (sampleRate > 0) {
            applySettings(settings);
        }
    }

    public DspSettings settings() {
        return settings;
    }

    public boolean isActive() {
        return active;
    }

    /** Latency introduced by the chain, in frames. */
    public int latencyFrames() {
        int latency = limiterActive ? limiter.latencyFrames() : 0;
        if (convolverActive) {
            latency += CONVOLVER_BLOCK;
        }
        if (binauralActive) {
            latency += binaural.latencyFrames();
        }
        return latency;
    }

    /** Head yaw from the sensor layer; cheap enough to call per block. */
    public void setHeadYawDeg(float yawDegrees) {
        binaural.setHeadYawDeg(yawDegrees);
    }

    /**
     * Sets the measured HRIR profile (left ear, right ear). Treated as
     * immutable; allocates convolver state, so call from the control thread.
     */
    public void setHrirProfile(float[] leftEar, float[] rightEar) {
        binaural.setHrirProfile(leftEar, rightEar);
    }

    private void applySettings(DspSettings s) {
        active = !s.isDirect();
        if (!active) {
            eqActive = false;
            limiterActive = false;
            crossfeedActive = false;
            compressorActive = false;
            binauralActive = false;
            ditherActive = false;
            convolverActive = false;
            gainActive = false;
            currentGain = 1f;
            targetGain = 1f;
            gainStep = 0f;
            eq.setBands(new EqBand[0], sampleRate);
            limiter.setEnabled(false);
            compressor.set(false, -18f, 3f, 10f, 200f, 0f);
            binaural.set(false, 0.6f, 30f);
            return;
        }

        eqActive = s.hasEq();
        eq.setBands(eqActive ? s.eqBands : new EqBand[0], sampleRate);

        limiter.setCeilingDb(s.limiterCeilingDb);
        limiter.setReleaseMs(s.limiterReleaseMs);
        limiter.setLookaheadMs(s.limiterLookaheadMs);
        limiterActive = s.limiterEnabled;
        limiter.setEnabled(limiterActive);

        crossfeed.set(s.crossfeedMix, s.crossfeedCutoffHz);
        crossfeedActive = s.crossfeedEnabled;

        stereo.set(s.stereoWidth, s.balance);

        compressor.set(s.compressorEnabled, s.compressorThresholdDb,
                s.compressorRatio, s.compressorAttackMs,
                s.compressorReleaseMs, s.compressorMakeupDb);
        compressorActive = s.compressorEnabled;

        binaural.set(s.binauralEnabled, s.binauralMix, s.binauralAzimuthDeg);
        binaural.setHrirMode(s.binauralHrirEnabled);
        binauralActive = s.binauralEnabled;

        convolverActive = s.convolverEnabled && convolvers != null;

        ditherActive = s.ditherEnabled;

        targetGain = dbToLinear(s.effectivePreampDb());
        gainActive = Math.abs(targetGain - 1f) > 1e-6f;
        float rampSamples = Math.max(1f, sampleRate * GAIN_RAMP_MS / 1000f);
        gainStep = (targetGain - currentGain) / rampSamples;
    }

    /** Processes one interleaved block in place. */
    public void process(float[] buf, int offset, int frames) {
        if (!active) {
            return;
        }
        if (gainActive || targetGain != 1f) {
            applyGain(buf, offset, frames);
        }
        if (eqActive) {
            eq.process(buf, offset, frames);
        }
        if (crossfeedActive) {
            crossfeed.process(buf, offset, frames);
        }
        stereo.process(buf, offset, frames);
        if (binauralActive) {
            binaural.process(buf, offset, frames);
        }
        if (convolverActive) {
            processConvolver(buf, offset, frames);
        }
        if (compressorActive) {
            compressor.process(buf, offset, frames);
        }
        if (limiterActive) {
            limiter.process(buf, offset, frames);
        }
        if (ditherActive) {
            dither.process(buf, offset, frames, channels, DITHER_LSB);
        }
    }

    private void processConvolver(float[] buf, int offset, int frames) {
        if (channelScratch.length < frames) {
            channelScratch = new float[frames];
        }
        for (int c = 0; c < channels; c++) {
            for (int n = 0; n < frames; n++) {
                channelScratch[n] = buf[offset + n * channels + c];
            }
            convolvers[c].process(channelScratch, 0, frames);
            for (int n = 0; n < frames; n++) {
                buf[offset + n * channels + c] = channelScratch[n];
            }
        }
    }

    private void applyGain(float[] buf, int offset, int frames) {
        float g = currentGain;
        float step = gainStep;
        float target = targetGain;
        int i = offset;
        for (int n = 0; n < frames; n++) {
            // One ramp step per frame, not per interleaved sample.
            if (g != target) {
                g += step;
                if ((step >= 0f && g >= target) || (step < 0f && g <= target)) {
                    g = target;
                }
            }
            for (int c = 0; c < channels; c++) {
                buf[i++] *= g;
            }
        }
        currentGain = g;
        if (g == target) {
            gainActive = false;
        }
    }

    public void reset() {
        eq.reset();
        limiter.reset();
        crossfeed.reset();
        stereo.reset();
        compressor.reset();
        binaural.reset();
        if (convolvers != null) {
            for (PartitionedConvolver convolver : convolvers) {
                convolver.reset();
            }
        }
        currentGain = targetGain;
    }

    private static float dbToLinear(float db) {
        return (float) Math.pow(10.0, db / 20.0);
    }
}
