package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class DspChainConvolverTest {

    private static DspChain configured() {
        DspChain chain = new DspChain();
        chain.configure(48000, 2);
        return chain;
    }

    @Test
    public void convolverDelaysByItsBlock() {
        DspChain chain = configured();
        chain.setImpulseResponse(new float[]{1f});
        chain.setSettings(new DspSettings.Builder().convolverEnabled(true).build());
        assertTrue(chain.isActive());
        assertEquals(128, chain.latencyFrames());

        float[] buf = new float[512 * 2];
        buf[0] = 1f;
        buf[1] = 1f;
        chain.process(buf, 0, 512);
        assertEquals(0f, buf[127 * 2], 0f);
        assertEquals(1f, buf[128 * 2], 1e-5f);
        assertEquals(1f, buf[128 * 2 + 1], 1e-5f);
    }

    @Test
    public void convolverAppliesTheSecondTap() {
        DspChain chain = configured();
        chain.setImpulseResponse(new float[]{1f, 0.5f});
        chain.setSettings(new DspSettings.Builder().convolverEnabled(true).build());
        float[] buf = new float[512 * 2];
        buf[0] = 1f;
        buf[1] = 1f;
        chain.process(buf, 0, 512);
        assertEquals(1f, buf[128 * 2], 1e-5f);
        assertEquals(0.5f, buf[129 * 2], 1e-5f);
    }

    @Test
    public void stereoChannelsStayIndependent() {
        DspChain chain = configured();
        chain.setImpulseResponse(new float[]{1f});
        chain.setSettings(new DspSettings.Builder().convolverEnabled(true).build());
        float[] buf = new float[512 * 2];
        buf[0] = 1f;
        chain.process(buf, 0, 512);
        assertEquals(1f, buf[128 * 2], 1e-5f);
        assertEquals(0f, buf[128 * 2 + 1], 0f);
    }

    @Test
    public void directModeIgnoresTheImpulseResponse() {
        DspChain chain = configured();
        chain.setImpulseResponse(new float[]{1f, 0.5f});
        chain.setSettings(DspSettings.DIRECT);
        float[] buf = new float[256 * 2];
        for (int i = 0; i < buf.length; i++) {
            buf[i] = (i % 17) - 8;
        }
        float[] expected = buf.clone();
        chain.process(buf, 0, 256);
        assertArrayEquals(expected, buf, 0f);
    }

    @Test
    public void hrirProfileAddsLatencyAndProcesses() {
        DspChain chain = configured();
        chain.setHrirProfile(new float[]{1f}, new float[]{0.5f});
        chain.setSettings(new DspSettings.Builder()
                .binauralEnabled(true)
                .binauralHrirEnabled(true)
                .build());
        assertEquals(64, chain.latencyFrames());
        float[] buf = new float[256 * 2];
        buf[0] = 1f;
        chain.process(buf, 0, 256);
        assertTrue(Math.abs(buf[64 * 2]) > 0f);
    }

    @Test
    public void enabledWithoutImpulseResponseDoesNothing() {
        DspChain chain = configured();
        chain.setSettings(new DspSettings.Builder().convolverEnabled(true).build());
        assertEquals(0, chain.latencyFrames());
        float[] buf = {0.1f, -0.2f, 0.3f, -0.4f};
        float[] expected = buf.clone();
        chain.process(buf, 0, 2);
        assertArrayEquals(expected, buf, 0f);
    }
}
