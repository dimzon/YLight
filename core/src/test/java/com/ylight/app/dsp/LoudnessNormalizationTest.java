package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** JVM tests for the stream loudness normalization (KB-04). */
public class LoudnessNormalizationTest {

    @Test
    public void offsetsMatchTheReference() {
        assertEquals(0f, LoudnessNormalization.offsetDb(LoudnessNormalization.NORMAL), 1e-6f);
        assertEquals(3f, LoudnessNormalization.offsetDb(LoudnessNormalization.LOUD), 1e-6f);
        assertEquals(-5f, LoudnessNormalization.offsetDb(LoudnessNormalization.QUIET), 1e-6f);
    }

    @Test
    public void quietSongIsTurnedUpLoudSongDown() {
        // Measured +6.86 dB louder than the target (the live fixture value):
        // Normal turns it down by 6.86 dB.
        assertEquals(-6.86f, LoudnessNormalization.gainDb(6.86f,
                LoudnessNormalization.NORMAL), 1e-4f);
        // At the target: no change.
        assertEquals(0f, LoudnessNormalization.gainDb(0f,
                LoudnessNormalization.NORMAL), 1e-6f);
        // 4 dB below the target: Normal boosts by 4 dB.
        assertEquals(4f, LoudnessNormalization.gainDb(-4f,
                LoudnessNormalization.NORMAL), 1e-6f);
        // Loud level adds 3 dB relative to Normal.
        assertEquals(3f - 6.86f, LoudnessNormalization.gainDb(6.86f,
                LoudnessNormalization.LOUD), 1e-4f);
        // Quiet level is 5 dB below Normal.
        assertEquals(-5f - 6.86f, LoudnessNormalization.gainDb(6.86f,
                LoudnessNormalization.QUIET), 1e-4f);
    }

    @Test
    public void boostIsCappedAndOffOrUnknownIsNoGain() {
        // A very quiet stream (-30 dB): boosted only up to the 6 dB cap.
        assertEquals(LoudnessNormalization.MAX_BOOST_DB,
                LoudnessNormalization.gainDb(-30f, LoudnessNormalization.NORMAL), 1e-6f);
        assertTrue(Float.isNaN(LoudnessNormalization.gainDb(2f,
                LoudnessNormalization.OFF)));
        assertTrue(Float.isNaN(LoudnessNormalization.gainDb(Float.NaN,
                LoudnessNormalization.NORMAL)));
        assertEquals(LoudnessNormalization.OFF,
                LoudnessNormalization.clampMode(99));
    }

    @Test
    public void dspSettingsCarryNormalizationGain() {
        // Normalization gain is added to the static preamp and activates the chain.
        DspSettings s = new DspSettings.Builder()
                .normalizationDb(-6.5f)
                .build();
        assertFalse("normalization activates the chain", s.isDirect());
        assertEquals(-6.5f, s.effectivePreampDb(), 1e-4f);
        // A zero gain changes nothing.
        DspSettings zero = new DspSettings.Builder().build();
        assertEquals(0f, zero.effectivePreampDb(), 1e-6f);
    }
}
