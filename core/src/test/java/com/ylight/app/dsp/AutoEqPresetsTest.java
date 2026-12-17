package com.ylight.app.dsp;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public final class AutoEqPresetsTest {

    @Test
    public void indexIsNotEmpty() {
        assertFalse(AutoEqPresets.list().isEmpty());
    }

    @Test
    public void everyBundledProfileParsesAndFitsTheCascade() {
        List<AutoEqPresets.Preset> presets = AutoEqPresets.list();
        for (AutoEqPresets.Preset preset : presets) {
            AutoEq.Profile profile = AutoEqPresets.load(preset);
            assertNotNull(preset.name, profile);
            assertTrue(preset.name, profile.bands.length > 0);
            assertTrue(preset.name, profile.bands.length <= EqProcessor.MAX_BANDS);
            assertTrue(preset.name, profile.preampDb <= 0f && profile.preampDb >= -24f);
            for (EqBand band : profile.bands) {
                assertTrue(preset.name, band.freqHz >= 10f && band.freqHz <= 20000f);
                assertTrue(preset.name, band.q >= 0.1f && band.q <= 10f);
                assertTrue(preset.name, band.gainDb >= -24f && band.gainDb <= 24f);
            }
        }
    }

    @Test
    public void missingResourceYieldsNull() {
        AutoEqPresets.Preset missing =
                new AutoEqPresets.Preset("missing", "does-not-exist.txt");
        assertNull(AutoEqPresets.load(missing));
    }
}
