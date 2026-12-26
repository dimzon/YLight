package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** JVM tests for the vinyl effect (KB-17). */
public class VinylTest {

    private static Vinyl vinyl(int amount) {
        Vinyl v = new Vinyl();
        v.configure(48_000);
        v.set(amount > 0, amount);
        return v;
    }

    @Test
    public void offLeavesFramesAlone() {
        Vinyl v = vinyl(0);
        assertFalse(v.isActive());
        float[] frame = {0.4f, -0.4f};
        v.process(frame, 0, 1, 2);
        assertEquals(0.4f, frame[0], 0f);
        assertEquals(-0.4f, frame[1], 0f);
    }

    @Test
    public void addsNoiseAndCrackle() {
        Vinyl v = vinyl(100);
        float[] buf = new float[48_000 * 2];
        // Silence in: only the vinyl noise/crackle should come out.
        v.process(buf, 0, 48_000, 2);
        float energy = 0f;
        float peak = 0f;
        for (float x : buf) {
            energy += x * x;
            peak = Math.max(peak, Math.abs(x));
        }
        assertTrue("noise energy " + energy, energy > 0f);
        // Some click should have fired over a second at full amount.
        assertTrue("a click happened, peak " + peak, peak > 0.01f);
    }

    @Test
    public void limitsTheBand() {
        // A 20 kHz tone is above the record's top; the effect must cut it.
        Vinyl v = vinyl(100);
        int n = 48_000;
        float[] in = new float[n * 2];
        for (int i = 0; i < n; i++) {
            float s = (float) Math.sin(2.0 * Math.PI * 20_000 * i / 48_000);
            in[i * 2] = s;
            in[i * 2 + 1] = s;
        }
        float inEnergy = energy(in);
        v.process(in, 0, n, 2);
        float outEnergy = energy(in);
        assertTrue("20 kHz cut: in " + inEnergy + " out " + outEnergy,
                outEnergy < inEnergy * 0.1f);
    }

    @Test
    public void passesMidBandMostlyThrough() {
        // A 1 kHz tone is in the record's band: it should survive.
        Vinyl v = vinyl(30);
        int n = 48_000;
        float[] in = new float[n * 2];
        for (int i = 0; i < n; i++) {
            float s = (float) Math.sin(2.0 * Math.PI * 1_000 * i / 48_000);
            in[i * 2] = s;
            in[i * 2 + 1] = s;
        }
        float inEnergy = energy(in);
        v.process(in, 0, n, 2);
        float outEnergy = energy(in);
        // The delay smears the steady tone a little, but most energy survives.
        assertTrue("1 kHz survives: in " + inEnergy + " out " + outEnergy,
                outEnergy > inEnergy * 0.3f);
    }

    @Test
    public void noNaNOrRunaway() {
        Vinyl v = vinyl(100);
        float[] buf = new float[2_048];
        java.util.Random random = new java.util.Random(1);
        for (int i = 0; i < buf.length; i++) {
            buf[i] = random.nextFloat() * 2f - 1f;
        }
        for (int block = 0; block < 50; block++) {
            v.process(buf, 0, buf.length / 2, 2);
        }
        for (float x : buf) {
            assertFalse(Float.isNaN(x));
            assertFalse(Float.isInfinite(x));
        }
    }

    @Test
    public void clampAmount() {
        assertEquals(0, Vinyl.clampAmount(-5));
        assertEquals(Vinyl.AMOUNT_MAX, Vinyl.clampAmount(999));
        assertEquals(42, Vinyl.clampAmount(42));
    }

    private static float energy(float[] buf) {
        float e = 0f;
        for (float x : buf) {
            e += x * x;
        }
        return e;
    }
}
