package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class SpectrumAnalyzerTest {

    @Test
    public void detectsToneAndMeasuresPeakVu() {
        SpectrumAnalyzer analyzer = new SpectrumAnalyzer(48000, 2,
                new java.util.function.LongSupplier() {
                    @Override
                    public long getAsLong() {
                        return 1000;
                    }
                });
        int frames = 48000; // 1 second at 48 kHz
        float[] buf = new float[frames * 2];
        double freq = 1000.0;
        for (int i = 0; i < frames; i++) {
            float s = (float) (0.5 * Math.sin(2 * Math.PI * freq * i / 48000.0));
            buf[i * 2] = s;
            buf[i * 2 + 1] = s;
        }
        // Feed in blocks like the real output pipeline.
        int pos = 0;
        while (pos < frames) {
            int n = Math.min(1024, frames - pos);
            analyzer.process(buf, pos * 2, n);
            pos += n;
        }
        float[] levels = new float[SpectrumAnalyzer.BARS];
        assertTrue(analyzer.copyLevels(levels));
        // Find the band containing ~1 kHz (bands are 30 * 400^(b/56)).
        int expectedBand = (int) Math.floor(
                Math.log(freq / 30.0) / Math.log(400.0) * SpectrumAnalyzer.BARS);
        assertTrue(levels[expectedBand] > 0.2f);
        assertTrue(analyzer.updatedMs() > 0);

        float[] vu = new float[4];
        assertTrue(analyzer.copyVuDb(vu));
        // peak = 0.5 -> about -6 dBFS
        assertEquals(-6.02, vu[0], 0.5);
        assertEquals(-6.02, vu[1], 0.5);

        float[] stereo = new float[512 * 2];
        assertTrue(analyzer.copyStereoWaveform(stereo));
        float[] mono = new float[512];
        assertTrue(analyzer.copyWaveform(mono));
        assertFalse(Double.isNaN(mono[0]));
    }

    @Test
    public void silentInputGivesFloorVu() {
        SpectrumAnalyzer analyzer = new SpectrumAnalyzer(48000, 2, null);
        float[] zeros = new float[1024 * 2];
        analyzer.process(zeros, 0, 1024);
        float[] vu = new float[4];
        assertTrue(analyzer.copyVuDb(vu));
        assertEquals(-60f, vu[0], 0.001f);
        assertEquals(-60f, vu[2], 0.001f);
    }
}
