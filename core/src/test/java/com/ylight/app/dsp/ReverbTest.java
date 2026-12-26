package com.ylight.app.dsp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/** JVM tests for the Freeverb port (KB-05), from Kinada audio/reverb.rs. */
public class ReverbTest {

    private static Reverb reverb(int amount, int room) {
        Reverb r = new Reverb();
        r.configure(48_000);
        r.set(amount > 0, amount, room);
        return r;
    }

    @Test
    public void offLeavesFramesAloneAndKeepsNothing() {
        Reverb r = reverb(0, Reverb.HALL);
        float[] frame = {0.3f, -0.7f};
        assertFalse(r.isEngaged());
        assertFalse(r.process(frame, 0, 1, 2));
        assertEquals(0.3f, frame[0], 0f);
        assertEquals(-0.7f, frame[1], 0f);
    }

    @Test
    public void aClickRingsOnLongerInABiggerRoom() {
        float room = tail(Reverb.ROOM);
        float hall = tail(Reverb.HALL);
        float big = tail(Reverb.BIG_HALL);
        assertTrue("room tail " + room, room > 0f);
        assertTrue("room < hall: " + room + " / " + hall, room < hall);
        assertTrue("hall < big: " + hall + " / " + big, hall < big);
    }

    private static float tail(int room) {
        Reverb r = reverb(100, room);
        float energy = 0f;
        float[] frame = new float[2];
        for (int n = 0; n < 48_000; n++) {
            frame[0] = n == 0 ? 1f : 0f;
            frame[1] = frame[0];
            r.process(frame, 0, 1, 2);
            if (n >= 24_000) {
                energy += frame[0] * frame[0] + frame[1] * frame[1];
            }
        }
        return energy;
    }

    @Test
    public void turnedOffItGlidesOutThenLetsGo() {
        Reverb r = reverb(50, Reverb.HALL);
        float[] frame = new float[2];
        for (int n = 0; n < 4_800; n++) {
            float music = (float) Math.sin(n * 0.37) * 0.5f;
            frame[0] = music;
            frame[1] = (float) Math.sin((n + 1) * 0.37) * 0.5f;
            r.process(frame, 0, 1, 2);
        }
        r.set(false, 50, Reverb.HALL);
        int frames = 0;
        while (r.process(new float[]{0f, 0f}, 0, 1, 2)) {
            frames++;
            assertTrue("frames " + frames, frames < 4_800);
        }
        // Half the way at 50%: 25 ms at 48 kHz.
        assertTrue("frames " + frames, frames >= 1_100 && frames <= 1_300);
        assertFalse("engaged", r.isEngaged());
        float[] untouched = {0.25f, 0.5f};
        assertFalse(r.process(untouched, 0, 1, 2));
        assertEquals(0.25f, untouched[0], 0f);
        assertEquals(0.5f, untouched[1], 0f);
    }

    @Test
    public void turnedOnItFadesIn() {
        Reverb r = new Reverb();
        r.configure(48_000);
        r.set(true, 100, Reverb.BIG_HALL);
        float[] frame = {0.5f, 0.5f};
        assertTrue(r.process(frame, 0, 1, 2));
        assertTrue(Math.abs(frame[0] - 0.5f) < 0.001f);
    }

    @Test
    public void monoAndMultichannelFramesSurvive() {
        // Mono: both sides average into the single channel.
        Reverb mono = reverb(30, Reverb.ROOM);
        float[] m = new float[16];
        m[0] = 0.4f;
        assertTrue(mono.process(m, 0, 16, 1));
        for (float v : m) {
            assertFalse(Float.isNaN(v));
            assertTrue(Math.abs(v) < 2f);
        }
        // Stereo: only the front pair is touched; extra channels stay as they were.
        Reverb surround = reverb(30, Reverb.HALL);
        float[] s = {0.4f, -0.4f, 0.123f, -0.456f};
        assertTrue(surround.process(s, 0, 1, 4));
        assertEquals(0.123f, s[2], 0f);
        assertEquals(-0.456f, s[3], 0f);
        assertFalse(Float.isNaN(s[0]));
        assertFalse(Float.isNaN(s[1]));
    }

    @Test
    public void chainAppliesReverb() {
        DspChain chain = new DspChain();
        chain.configure(48_000, 2);
        chain.setSettings(new DspSettings.Builder()
                .reverbEnabled(true).reverbAmount(60).reverbRoom(Reverb.HALL)
                .build());
        assertTrue(chain.isActive());
        float[] buf = new float[4_800 * 2];
        buf[0] = 1f;
        buf[1] = 1f;
        chain.process(buf, 0, 4_800);
        float energy = 0f;
        for (int i = 2_000; i < buf.length; i++) {
            energy += buf[i] * buf[i];
        }
        assertTrue("reverb tail in the chain: " + energy, energy > 0f);
        // Direct mode is strict: reverb off/bypassed changes nothing.
        chain.setSettings(DspSettings.DIRECT);
        assertFalse(chain.isActive());
    }

    @Test
    public void roomsAndAmountsClamp() {
        assertEquals(Reverb.ROOM, Reverb.clampRoom(-1));
        assertEquals(Reverb.ROOM, Reverb.clampRoom(99));
        assertEquals(Reverb.AMOUNT_MAX, Reverb.clampAmount(999));
        assertEquals(0, Reverb.clampAmount(-5));
        assertTrue(Reverb.feedbackFor(Reverb.ROOM) < Reverb.feedbackFor(Reverb.HALL));
        assertTrue(Reverb.feedbackFor(Reverb.HALL) < Reverb.feedbackFor(Reverb.BIG_HALL));
    }
}
