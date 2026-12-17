package com.ylight.app.dsp;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public final class DspChainTest {

    private static final int SR = 48000;
    private static final int CH = 2;

    private static DspChain configured() {
        DspChain chain = new DspChain();
        chain.configure(SR, CH);
        return chain;
    }

    private static float[] randomBuffer(int frames, long seed) {
        float[] buf = new float[frames * CH];
        Random random = new Random(seed);
        for (int i = 0; i < buf.length; i++) {
            buf[i] = random.nextFloat() * 2f - 1f;
        }
        return buf;
    }

    @Test
    public void directModeIsBitExact() {
        DspChain chain = configured();
        chain.setSettings(DspSettings.DIRECT);
        assertFalse(chain.isActive());
        float[] buf = randomBuffer(1024, 1);
        float[] expected = buf.clone();
        chain.process(buf, 0, 1024);
        assertArrayEquals(expected, buf, 0f);
    }

    @Test
    public void emptySettingsMeanDirect() {
        DspSettings settings = new DspSettings.Builder().build();
        assertTrue(settings.isDirect());
    }

    @Test
    public void flatGraphicEqMeansDirect() {
        DspSettings settings = new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(GraphicEq.flat()))
                .build();
        assertTrue(settings.isDirect());

        DspChain chain = configured();
        chain.setSettings(settings);
        assertFalse(chain.isActive());
        float[] buf = randomBuffer(1024, 2);
        float[] expected = buf.clone();
        chain.process(buf, 0, 1024);
        assertArrayEquals(expected, buf, 0f);
    }

    @Test
    public void graphicEqHasTenBandsWithShelvesAtEnds() {
        EqBand[] bands = GraphicEq.toBands(GraphicEq.flat());
        assertEquals(10, bands.length);
        assertEquals(EqBand.Type.LOW_SHELF, bands[0].type);
        assertEquals(EqBand.Type.HIGH_SHELF, bands[9].type);
        for (int i = 1; i < 9; i++) {
            assertEquals(EqBand.Type.PEAK, bands[i].type);
        }
    }

    @Test
    public void graphicEqRejectsWrongLength() {
        try {
            GraphicEq.toBands(new float[]{1, 2, 3});
            throw new AssertionError("expected IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // ok
        }
    }

    @Test
    public void limiterRespectsCeiling() {
        DspChain chain = configured();
        float ceilingDb = -0.5f;
        chain.setSettings(new DspSettings.Builder()
                .limiterEnabled(true)
                .limiterCeilingDb(ceilingDb)
                .build());
        assertTrue(chain.isActive());
        float ceiling = (float) Math.pow(10.0, ceilingDb / 20.0);

        float[] buf = new float[512 * CH];
        double phase = 0;
        for (int block = 0; block < 100; block++) {
            for (int n = 0; n < 512; n++) {
                float x = (float) Math.sin(phase);
                phase += 2 * Math.PI * 1000.0 / SR;
                buf[n * CH] = x;
                buf[n * CH + 1] = x;
            }
            chain.process(buf, 0, 512);
            for (float v : buf) {
                assertTrue(Math.abs(v) <= ceiling + 1e-5f);
            }
        }
    }

    @Test
    public void eqPlusLimiterRespectsCeiling() {
        DspChain chain = configured();
        float[] gains = GraphicEq.flat();
        gains[5] = 12f;
        chain.setSettings(new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(gains))
                .limiterEnabled(true)
                .limiterCeilingDb(-1f)
                .build());
        float ceiling = (float) Math.pow(10.0, -1f / 20.0);

        float[] buf = new float[512 * CH];
        double phase = 0;
        for (int block = 0; block < 100; block++) {
            for (int n = 0; n < 512; n++) {
                float x = (float) (0.5 * Math.sin(phase));
                phase += 2 * Math.PI * 1000.0 / SR;
                buf[n * CH] = x;
                buf[n * CH + 1] = x;
            }
            chain.process(buf, 0, 512);
            for (float v : buf) {
                assertTrue(Math.abs(v) <= ceiling + 1e-5f);
            }
        }
    }

    @Test
    public void latencyIsZeroWithoutLimiterAndLookaheadWithIt() {
        DspChain chain = configured();
        chain.setSettings(new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(GraphicEq.flat()))
                .build());
        assertEquals(0, chain.latencyFrames());

        chain.setSettings(new DspSettings.Builder()
                .limiterEnabled(true)
                .limiterLookaheadMs(2f)
                .build());
        assertEquals(Math.round(2f * 0.001f * SR), chain.latencyFrames());
    }

    @Test
    public void switchingBackToDirectLeavesSamplesUntouched() {
        DspChain chain = configured();
        float[] gains = GraphicEq.flat();
        gains[0] = 9f;
        chain.setSettings(new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(gains))
                .build());
        float[] warm = randomBuffer(512, 3);
        chain.process(warm, 0, 512);

        chain.setSettings(DspSettings.DIRECT);
        assertFalse(chain.isActive());
        float[] buf = randomBuffer(1024, 4);
        float[] expected = buf.clone();
        chain.process(buf, 0, 1024);
        assertArrayEquals(expected, buf, 0f);
    }

    @Test
    public void stereoChannelsAreIndependent() {
        DspChain chain = configured();
        float[] gains = GraphicEq.flat();
        gains[5] = 6f;
        chain.setSettings(new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(gains))
                .build());

        int frames = 4096;
        float[] buf = new float[frames * CH];
        for (int n = 0; n < frames; n++) {
            buf[n * CH] = (float) Math.sin(2 * Math.PI * 1000 * n / SR);
            buf[n * CH + 1] = 0f;
        }
        chain.process(buf, 0, frames);
        float maxRight = 0f;
        for (int n = 0; n < frames; n++) {
            maxRight = Math.max(maxRight, Math.abs(buf[n * CH + 1]));
        }
        assertEquals(0f, maxRight, 0f);
    }

    @Test
    public void preampRampsToTargetWithoutOvershoot() {
        DspChain chain = configured();
        chain.setSettings(new DspSettings.Builder()
                .preampDb(-6f)
                .autoHeadroom(false)
                .build());
        float target = (float) Math.pow(10.0, -6f / 20.0);

        int frames = 512;
        float[] buf = new float[frames * CH];
        for (int block = 0; block < 20; block++) {
            for (int i = 0; i < buf.length; i++) {
                buf[i] = 1f;
            }
            chain.process(buf, 0, frames);
        }
        assertEquals(target, buf[buf.length - 1], 1e-4f);
        // Ramp is monotonic and never above the target.
        for (float v : buf) {
            assertTrue(v <= target + 1e-4f);
        }
    }

    @Test
    public void extraEqBandsAreDroppedAndReported() {
        DspChain chain = configured();
        int requested = EqProcessor.MAX_BANDS + 4;
        EqBand[] bands = new EqBand[requested];
        for (int i = 0; i < requested; i++) {
            bands[i] = new EqBand(EqBand.Type.PEAK, 100f + i * 100f, 1f, 1f);
        }
        chain.setSettings(new DspSettings.Builder().eqBands(bands).build());
        assertEquals(4, chain.droppedEqBands());
    }

    @Test
    public void ditherWithZeroLsbIsANoOp() {
        DspChain chain = configured();
        chain.setDitherLsb(0f);
        chain.setSettings(new DspSettings.Builder().ditherEnabled(true).build());
        float[] buf = randomBuffer(256, 9);
        float[] expected = buf.clone();
        chain.process(buf, 0, 256);
        assertArrayEquals(expected, buf, 0f);
    }

    @Test
    public void autoHeadroomCompensatesPositiveEqGain() {
        float[] gains = GraphicEq.flat();
        gains[3] = 6f;
        DspSettings settings = new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(gains))
                .build();
        assertEquals(-6f, settings.headroomDb(), 1e-6f);
        assertEquals(-6f, settings.effectivePreampDb(), 1e-6f);

        DspSettings manual = new DspSettings.Builder()
                .eqBands(GraphicEq.toBands(gains))
                .autoHeadroom(false)
                .build();
        assertEquals(0f, manual.headroomDb(), 0f);
    }
}
