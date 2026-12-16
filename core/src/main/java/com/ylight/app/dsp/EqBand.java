package com.ylight.app.dsp;

/**
 * One EQ band description: filter type, frequency, gain and Q.
 *
 * <p>Immutable and Android-free. For high-pass/low-pass/band-pass/notch the
 * gain is ignored.
 */
public final class EqBand {

    public enum Type { PEAK, LOW_SHELF, HIGH_SHELF, HIGH_PASS, LOW_PASS, BAND_PASS, NOTCH }

    public final Type type;
    public final float freqHz;
    public final float gainDb;
    public final float q;

    public EqBand(Type type, float freqHz, float gainDb, float q) {
        if (type == null) {
            throw new IllegalArgumentException("type");
        }
        if (!(freqHz > 0f) || Float.isInfinite(freqHz) || Float.isNaN(freqHz)) {
            throw new IllegalArgumentException("freqHz: " + freqHz);
        }
        if (Float.isNaN(gainDb) || Float.isInfinite(gainDb)) {
            throw new IllegalArgumentException("gainDb: " + gainDb);
        }
        if (!(q > 0f) || Float.isInfinite(q) || Float.isNaN(q)) {
            throw new IllegalArgumentException("q: " + q);
        }
        this.type = type;
        this.freqHz = freqHz;
        this.gainDb = gainDb;
        this.q = q;
    }

    /** Applies this band to a biquad section at the given sample rate. */
    public void applyTo(Biquad biquad, double sampleRate) {
        switch (type) {
            case PEAK:
                biquad.setPeaking(sampleRate, freqHz, gainDb, q);
                break;
            case LOW_SHELF:
                biquad.setLowShelf(sampleRate, freqHz, gainDb);
                break;
            case HIGH_SHELF:
                biquad.setHighShelf(sampleRate, freqHz, gainDb);
                break;
            case HIGH_PASS:
                biquad.setHighPass(sampleRate, freqHz, q);
                break;
            case LOW_PASS:
                biquad.setLowPass(sampleRate, freqHz, q);
                break;
            case BAND_PASS:
                biquad.setBandPass(sampleRate, freqHz, q);
                break;
            case NOTCH:
                biquad.setNotch(sampleRate, freqHz, q);
                break;
            default:
                throw new IllegalStateException("unknown type " + type);
        }
    }

    /** True when the band does not change the signal at all. */
    public boolean isIdentity() {
        switch (type) {
            case PEAK:
            case LOW_SHELF:
            case HIGH_SHELF:
                return gainDb == 0f;
            default:
                // Frequency-selective filters always change something.
                return false;
        }
    }
}
