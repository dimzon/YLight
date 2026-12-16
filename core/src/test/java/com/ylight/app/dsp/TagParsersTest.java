package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class TagParsersTest {

    @Test
    public void parsesReplayGainGain() {
        assertEquals(-7.23f, ReplayGain.parseGainDb("-7.23 dB"), 1e-4f);
        assertEquals(-7.23f, ReplayGain.parseGainDb("\u22127.23 dB"), 1e-4f);
        assertEquals(3f, ReplayGain.parseGainDb("+3.0 dB"), 1e-4f);
        assertTrue(Float.isNaN(ReplayGain.parseGainDb(null)));
        assertTrue(Float.isNaN(ReplayGain.parseGainDb("n/a")));
    }

    @Test
    public void parsesReplayGainPeak() {
        assertEquals(0.988f, ReplayGain.parsePeak("0.988"), 1e-6f);
        assertTrue(Float.isNaN(ReplayGain.parsePeak(null)));
    }

    @Test
    public void protectsAgainstClipping() {
        float protectedGain = ReplayGain.protectGain(6f, 0.9f, -0.5f);
        float ceiling = (float) Math.pow(10.0, -0.5f / 20.0);
        assertEquals(ceiling, 0.9f * (float) Math.pow(10.0, protectedGain / 20.0), 1e-3f);
        assertEquals(-3f, ReplayGain.protectGain(-3f, 0.9f, -0.5f), 0f);
        assertEquals(6f, ReplayGain.protectGain(6f, 0.1f, -0.5f), 1e-4f);
    }

    @Test
    public void parsesAutoEqProfile() {
        String text = "Preamp: -6.2 dB\n"
                + "Filter 1: ON PK Fc 105 Hz Gain -2.1 dB Q 0.70\n"
                + "Filter 2: ON LS Fc 200 Hz Gain 3.0 dB Q 0.70\n"
                + "Filter 3: ON HS Fc 10000 Hz Gain 1.5 dB Q 0.70\n"
                + "Filter 4: OFF PK Fc 3000 Hz Gain 9.0 dB Q 1.00\n"
                + "Filter 5: ON HP Fc 30 Hz Gain 0.0 dB Q 0.70\n";
        AutoEq.Profile profile = AutoEq.parse(text);
        assertEquals(-6.2f, profile.preampDb, 1e-4f);
        assertEquals(4, profile.bands.length);
        assertEquals(EqBand.Type.PEAK, profile.bands[0].type);
        assertEquals(105f, profile.bands[0].freqHz, 1e-4f);
        assertEquals(-2.1f, profile.bands[0].gainDb, 1e-4f);
        assertEquals(EqBand.Type.LOW_SHELF, profile.bands[1].type);
        assertEquals(EqBand.Type.HIGH_SHELF, profile.bands[2].type);
        assertEquals(EqBand.Type.HIGH_PASS, profile.bands[3].type);
    }

    @Test
    public void autoEqIgnoresJunk() {
        AutoEq.Profile profile = AutoEq.parse("hello world\nFilter 1: ON XX Fc 100 Hz Gain 1 dB Q 1");
        assertEquals(0f, profile.preampDb, 0f);
        assertEquals(0, profile.bands.length);
    }
}
