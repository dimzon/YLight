package com.ylight.app.dsp;

/**
 * Vinyl record effect, after the equalizer (like the reverb): the surface
 * noise, dust crackle, the limited bandwidth of a record and a little
 * wow/flutter pitch drift.
 *
 * <p>Pure Java, no allocations on the audio thread beyond the fixed delay
 * lines. At 0% it passes frames through untouched. The three parts can be
 * pushed far enough to sound broken; the limiter after the chain catches the
 * peaks the clicks add.
 *
 * <p>Only the front pair of a multi-channel frame is processed.
 */
public final class Vinyl {

    public static final int AMOUNT_MAX = 100;

    /** The band a record carries: below the rumble and above the hiss, gone. */
    private static final float HIGHPASS_HZ = 35f;
    private static final float LOWPASS_HZ = 13_000f;

    /** Wow (slow) and flutter (faster) LFO rates and the deepest pitch wobble. */
    private static final float WOW_HZ = 0.55f;
    private static final float FLUTTER_HZ = 6.2f;
    /** Peak pitch drift, in semitone-like fraction: about +/-0.25% of the speed. */
    private static final float WOW_DEPTH = 0.0022f;
    private static final float FLUTTER_DEPTH = 0.0006f;
    /** Fraction of a second the delay line spans (enough for the drift above). */
    private static final float DELAY_MS = 2.0f;

    /** Surface noise and crackle scale with the amount. */
    private static final float NOISE_LEVEL = 0.0035f;
    private static final float NOISE_LP = 0.22f;
    private static final float CRACKLE_RATE = 2.4f;      // clicks per second at 100%
    private static final float CRACKLE_LEVEL = 0.10f;
    private static final float CRACKLE_DECAY = 0.9955f;   // per-sample exponential tail

    private int sampleRate = 44100;

    // Band limit.
    private final Biquad[] highPass = {new Biquad(), new Biquad()};
    private final Biquad[] lowPass = {new Biquad(), new Biquad()};

    // Wow/flutter: a short modulated delay per channel.
    private float[][] delay;
    private int delayLen;
    private int writeAt;
    private double wowPhase;
    private double flutterPhase;

    // Noise + crackle.
    private long rng = 0x9E3779B97F4A7C15L;
    private float noiseL, noiseR;
    private float crackleEnv;
    private int crackleHold;

    private int amount;

    public static int clampAmount(int value) {
        return Math.max(0, Math.min(AMOUNT_MAX, value));
    }

    /** Sets the rates and the band filters; call from the control thread. */
    public void configure(int sampleRateHz) {
        int rate = Math.max(1, sampleRateHz);
        if (rate == sampleRate && delay != null) {
            return;
        }
        sampleRate = rate;
        for (int c = 0; c < 2; c++) {
            highPass[c].setHighPass(rate, HIGHPASS_HZ, 0.71f);
            lowPass[c].setLowPass(rate, Math.min(LOWPASS_HZ, rate * 0.45f), 0.71f);
        }
        delayLen = Math.max(4, (int) (rate * DELAY_MS / 1000f) + 2);
        delay = new float[2][delayLen];
        writeAt = 0;
    }

    /** What the user wants: on/off and the amount 0..100. */
    public void set(boolean enabled, int value) {
        amount = enabled ? clampAmount(value) : 0;
    }

    public boolean isActive() {
        return amount > 0;
    }

    /** Drops the noise tail, the delay lines and the filter state. */
    public void reset() {
        noiseL = noiseR = 0f;
        crackleEnv = 0f;
        crackleHold = 0;
        wowPhase = flutterPhase = 0.0;
        writeAt = 0;
        for (int c = 0; c < 2; c++) {
            highPass[c].reset();
            lowPass[c].reset();
            if (delay != null) {
                java.util.Arrays.fill(delay[c], 0f);
            }
        }
    }

    /** xorshift64 noise source; deterministic, cheap. */
    private float nextNoise() {
        rng ^= rng << 13;
        rng ^= rng >>> 7;
        rng ^= rng << 17;
        // In -1..1.
        return ((rng >>> 11) & 0x3FFFF) / 131071.5f - 1f;
    }

    /** Adds the record to an interleaved block in place. */
    public void process(float[] buf, int offset, int frames, int channels) {
        if (buf == null || frames <= 0 || channels <= 0 || amount <= 0) {
            return;
        }
        if (delay == null) {
            configure(sampleRate);
        }
        float t = amount / 100f;
        float noiseGain = NOISE_LEVEL * t;
        // Wow/flutter: the read pointer drifts a fraction of a second off the
        // write pointer; the depth is that fraction, scaled by the amount.
        float depthSeconds = (WOW_DEPTH + FLUTTER_DEPTH) * t;
        float depthSamples = depthSeconds * sampleRate;
        float wowInc = (float) (2.0 * Math.PI * WOW_HZ / sampleRate);
        float flutterInc = (float) (2.0 * Math.PI * FLUTTER_HZ / sampleRate);
        float centre = delayLen * 0.5f;
        float clicksPerSample = CRACKLE_RATE * t / sampleRate;

        for (int n = 0; n < frames; n++) {
            int i = offset + n * channels;
            float l = buf[i];
            float r = channels >= 2 ? buf[i + 1] : l;

            // Wow/flutter: read the delay line a little early/late.
            wowPhase += wowInc;
            flutterPhase += flutterInc;
            if (wowPhase > Math.PI * 2) wowPhase -= Math.PI * 2;
            if (flutterPhase > Math.PI * 2) flutterPhase -= Math.PI * 2;
            float drift = (float) (Math.sin(wowPhase) + Math.sin(flutterPhase)) * 0.5f;
            float readOffset = centre + drift * depthSamples;
            l = readDelay(0, l, readOffset);
            r = readDelay(1, r, readOffset);

            // Band limit.
            l = lowPass[0].processSample(highPass[0].processSample(l));
            r = lowPass[1].processSample(highPass[1].processSample(r));

            // Surface noise: one-pole low-passed white noise, stereo.
            noiseL += NOISE_LP * (nextNoise() - noiseL);
            noiseR += NOISE_LP * (nextNoise() - noiseR);

            // Crackle: random clicks with an exponential tail.
            if (crackleHold <= 0 && nextNoise() * 0.5f + 0.5f < clicksPerSample) {
                crackleEnv = CRACKLE_LEVEL * (0.4f + 0.6f * Math.abs(nextNoise()));
                crackleHold = 1;
            }
            float click = crackleEnv;
            crackleEnv *= CRACKLE_DECAY;
            if (crackleEnv < 1e-5f) {
                crackleEnv = 0f;
                crackleHold = 0;
            }

            buf[i] = l + noiseL * noiseGain + click * (0.8f + 0.4f * nextNoise());
            if (channels >= 2) {
                buf[i + 1] = r + noiseR * noiseGain + click * (0.8f + 0.4f * nextNoise());
            }
            writeAt++;
        }
    }

    private float readDelay(int channel, float input, float readOffset) {
        float[] line = delay[channel];
        line[writeAt % delayLen] = input;
        float readAt = writeAt - readOffset;
        int i0 = (int) Math.floor(readAt);
        float frac = (float) (readAt - i0);
        int a = ((i0 % delayLen) + delayLen) % delayLen;
        int b = (a + 1) % delayLen;
        return line[a] + frac * (line[b] - line[a]);
    }
}
