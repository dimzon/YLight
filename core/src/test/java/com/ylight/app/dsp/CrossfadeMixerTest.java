package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public final class CrossfadeMixerTest {

    @Test
    public void equalPowerGainsSumToUnityEnergy() {
        assertEquals(1f, CrossfadeMixer.gainOut(0.0), 1e-6);
        assertEquals(0f, CrossfadeMixer.gainIn(0.0), 1e-6);
        assertEquals(0f, CrossfadeMixer.gainOut(1.0), 1e-6);
        assertEquals(1f, CrossfadeMixer.gainIn(1.0), 1e-6);
        for (double p = 0.0; p <= 1.0; p += 0.05) {
            float out = CrossfadeMixer.gainOut(p);
            float in = CrossfadeMixer.gainIn(p);
            assertEquals(1.0, (double) out * out + (double) in * in, 1e-6);
        }
        assertEquals(1f, CrossfadeMixer.gainOut(-2.0), 1e-6);
        assertEquals(1f, CrossfadeMixer.gainIn(2.0), 1e-6);
    }
}
