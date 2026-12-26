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
    /** FFT block of the convolver stage; exposed for control-thread prep. */
    public static final int CONVOLVER_BLOCK = 128;

    /** One quantisation step of the real output format; 0 disables dither. */
    private float ditherLsb = 1f / 32768f;

    private final EqProcessor eq = new EqProcessor();
    private final Limiter limiter = new Limiter();
    private final Crossfeed crossfeed = new Crossfeed();
    private final StereoWidth stereo = new StereoWidth();
    private final Compressor compressor = new Compressor();
    private final BinauralRenderer binaural = new BinauralRenderer();
    private final Reverb reverb = new Reverb();
    private final Vinyl vinyl = new Vinyl();
    private final Dither dither = new Dither(0xC0FFEE);

    private PartitionedConvolver[] convolvers;
    private float[] impulseResponse;
    private float[] channelScratch = new float[0];
    private boolean convolverActive;

    private DspSettings settings = DspSettings.DIRECT;
    private DspSettings lastApplied;
    private int sampleRate = -1;
    private int channels = -1;

    private boolean active;
    private boolean eqActive;
    private boolean limiterActive;
    private boolean crossfeedActive;
    private boolean compressorActive;
    private boolean binauralActive;
    private boolean reverbActive;
    private boolean vinylActive;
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
        reverb.configure(sampleRateHz);
        vinyl.configure(sampleRateHz);
        if (convolvers != null && convolvers.length != channelCount) {
            // The prepared bank belongs to the old channel layout; the
            // adapter re-commits one for the new format.
            convolvers = null;
            convolverActive = false;
        }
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
        // One shared FFT kernel for all channels: same H, separate state.
        PartitionedConvolver.Kernel kernel =
                PartitionedConvolver.kernel(CONVOLVER_BLOCK, impulseResponse);
        convolvers = new PartitionedConvolver[channels];
        for (int c = 0; c < channels; c++) {
            convolvers[c] = new PartitionedConvolver(kernel);
        }
    }

    /**
     * Installs a pre-built convolver bank (one per channel, usually sharing a
     * kernel). Cheap reference swap, safe on the audio thread; the heavy FFT
     * work must happen on a control thread.
     */
    public void commitImpulseResponse(PartitionedConvolver[] bank) {
        convolvers = bank;
        convolverActive = bank != null && settings.convolverEnabled
                && !settings.isDirect();
    }

    /**
     * Installs a pre-built HRIR bank: {L-&gt;L, L-&gt;R, R-&gt;L, R-&gt;R}.
     * Cheap reference swap, safe on the audio thread.
     */
    public void commitHrirProfile(PartitionedConvolver[] bank) {
        if (bank == null || bank.length < 4) {
            binaural.commitHrir(null, null, null, null);
        } else {
            binaural.commitHrir(bank[0], bank[1], bank[2], bank[3]);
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

    /** Bands the EQ cascade had to drop in the last settings change. */
    public int droppedEqBands() {
        return eq.droppedBands();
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

    /**
     * Sets the dither step to one LSB of the actual output format. The audio
     * adapter calls this from configure(); 0 disables dither for float output.
     */
    public void setDitherLsb(float lsb) {
        ditherLsb = Math.max(0f, lsb);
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
        DspSettings prev = lastApplied;
        lastApplied = s;
        active = !s.isDirect();
        if (!active) {
            // Force a full re-apply when leaving direct mode.
            lastApplied = null;
            eqActive = false;
            limiterActive = false;
            crossfeedActive = false;
            compressorActive = false;
            binauralActive = false;
            reverbActive = false;
            reverb.reset();
            vinylActive = false;
            vinyl.reset();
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

        // Only recompute a module when its own parameters changed: a slider
        // move must not redo the trigonometry of all ten EQ bands.
        eqActive = s.hasEq();
        if (prev == null || !sameEq(prev.eqBands, s.eqBands)) {
            eq.setBands(eqActive ? s.eqBands : new EqBand[0], sampleRate);
        }

        limiterActive = s.limiterEnabled;
        if (prev == null || prev.limiterEnabled != s.limiterEnabled
                || prev.limiterCeilingDb != s.limiterCeilingDb
                || prev.limiterReleaseMs != s.limiterReleaseMs
                || prev.limiterLookaheadMs != s.limiterLookaheadMs) {
            limiter.setCeilingDb(s.limiterCeilingDb);
            limiter.setReleaseMs(s.limiterReleaseMs);
            limiter.setLookaheadMs(s.limiterLookaheadMs);
            limiter.setEnabled(limiterActive);
        }

        crossfeedActive = s.crossfeedEnabled;
        if (prev == null || prev.crossfeedMix != s.crossfeedMix
                || prev.crossfeedCutoffHz != s.crossfeedCutoffHz) {
            crossfeed.set(s.crossfeedMix, s.crossfeedCutoffHz);
        }

        if (prev == null || prev.stereoWidth != s.stereoWidth
                || prev.balance != s.balance) {
            stereo.set(s.stereoWidth, s.balance);
        }

        compressorActive = s.compressorEnabled;
        if (prev == null || prev.compressorEnabled != s.compressorEnabled
                || prev.compressorThresholdDb != s.compressorThresholdDb
                || prev.compressorRatio != s.compressorRatio
                || prev.compressorAttackMs != s.compressorAttackMs
                || prev.compressorReleaseMs != s.compressorReleaseMs
                || prev.compressorMakeupDb != s.compressorMakeupDb) {
            compressor.set(s.compressorEnabled, s.compressorThresholdDb,
                    s.compressorRatio, s.compressorAttackMs,
                    s.compressorReleaseMs, s.compressorMakeupDb);
        }

        binauralActive = s.binauralEnabled;
        if (prev == null || prev.binauralEnabled != s.binauralEnabled
                || prev.binauralMix != s.binauralMix
                || prev.binauralAzimuthDeg != s.binauralAzimuthDeg) {
            binaural.set(s.binauralEnabled, s.binauralMix, s.binauralAzimuthDeg);
        }
        if (prev == null || prev.binauralHrirEnabled != s.binauralHrirEnabled) {
            binaural.setHrirMode(s.binauralHrirEnabled);
        }
        reverbActive = s.reverbEnabled && s.reverbAmount > 0;
        reverb.set(s.reverbEnabled, s.reverbAmount, s.reverbRoom);
        vinylActive = s.vinylEnabled && s.vinylAmount > 0;
        vinyl.set(s.vinylEnabled, s.vinylAmount);

        convolverActive = s.convolverEnabled && convolvers != null;
        ditherActive = s.ditherEnabled;

        float newTarget = dbToLinear(s.effectivePreampDb());
        if (prev == null || newTarget != targetGain) {
            targetGain = newTarget;
            gainActive = Math.abs(targetGain - 1f) > 1e-6f;
            float rampSamples = Math.max(1f, sampleRate * GAIN_RAMP_MS / 1000f);
            gainStep = (targetGain - currentGain) / rampSamples;
        }
    }

    private static boolean sameEq(EqBand[] a, EqBand[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            EqBand x = a[i];
            EqBand y = b[i];
            if (x.type != y.type || x.freqHz != y.freqHz
                    || x.gainDb != y.gainDb || x.q != y.q) {
                return false;
            }
        }
        return true;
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
        if (reverbActive || reverb.isEngaged()) {
            reverb.process(buf, offset, frames, channels);
        }
        if (vinylActive) {
            vinyl.process(buf, offset, frames, channels);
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
        if (ditherActive && ditherLsb > 0f) {
            dither.process(buf, offset, frames, channels, ditherLsb);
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
        if (g == target) {
            // Steady state: no per-frame branch.
            for (int n = 0; n < frames; n++) {
                for (int c = 0; c < channels; c++) {
                    buf[i++] *= g;
                }
            }
            return;
        }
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
        reverb.reset();
        vinyl.reset();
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
