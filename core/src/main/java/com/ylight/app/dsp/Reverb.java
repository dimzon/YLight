package com.ylight.app.dsp;

/**
 * Reverb on everything the app plays, after the equalizer: Freeverb (Jezar's,
 * public domain), eight damped combs per side into four all-passes, the right
 * side's a little longer than the left's so the two sides differ.
 *
 * <p>Java port of ytm-rs/Aeri (Kinada) audio/reverb.rs (GPL-3.0). The mix
 * glides to its target over RAMP_MS so turning it up or down never clicks; at
 * 0 it passes frames through untouched and releases its delay lines. Only the
 * front pair of a multi-channel frame gets it.
 */
public final class Reverb {

    /** How long it rings: about a second, two and three. */
    public static final int ROOM = 0;
    public static final int HALL = 1;
    public static final int BIG_HALL = 2;

    public static final int AMOUNT_MAX = 100;

    /** The combs' and all-passes' lengths at 44.1 kHz, in samples. */
    private static final int[] COMBS = {1116, 1188, 1277, 1356, 1422, 1491, 1557, 1617};
    private static final int[] ALLPASSES = {556, 441, 341, 225};
    /** How much longer the right side's are. */
    private static final int SPREAD = 23;
    /** What goes into the combs: eight of them add up, each ringing, so it's small. */
    private static final float INPUT_GAIN = 0.015f;
    /** Keeps a dying tail out of denormals, which are slow: far below hearing. */
    private static final float NOT_DENORMAL = 1e-20f;
    /** The reverb's level at 100%, and how far the song itself comes down there. */
    private static final float MAX_WET = 0.6f;
    private static final float DRY_DIP = 0.25f;
    /** How long turning it up or down takes: long enough to let a tail go without a click. */
    private static final float RAMP_MS = 50f;

    /** A delay whose output goes back in through a low-pass: one echo, losing its highs. */
    private static final class Comb {
        final float[] line;
        int at;
        float store;

        Comb(int len) {
            line = new float[Math.max(1, len)];
        }

        float run(float input, float feedback, float damp) {
            float out = line[at];
            store = out + (store - out) * damp;
            line[at] = input + store * feedback;
            at = at + 1 == line.length ? 0 : at + 1;
            return out;
        }
    }

    /** Smears the combs' echoes into a wash without coloring them. */
    private static final class Allpass {
        final float[] line;
        int at;

        Allpass(int len) {
            line = new float[Math.max(1, len)];
        }

        float run(float input) {
            float delayed = line[at];
            line[at] = input + delayed * 0.5f;
            at = at + 1 == line.length ? 0 : at + 1;
            return delayed - input;
        }
    }

    private static final class Side {
        final Comb[] combs;
        final Allpass[] allpasses;

        Side(double scale, int spread) {
            combs = new Comb[COMBS.length];
            for (int i = 0; i < COMBS.length; i++) {
                combs[i] = new Comb(scaled(COMBS[i], spread, scale));
            }
            allpasses = new Allpass[ALLPASSES.length];
            for (int i = 0; i < ALLPASSES.length; i++) {
                allpasses[i] = new Allpass(scaled(ALLPASSES[i], spread, scale));
            }
        }

        private static int scaled(int n, int spread, double scale) {
            return Math.max(1, (int) Math.round((n + spread) * scale));
        }

        float run(float input, float feedback, float damp) {
            float wet = 0f;
            for (Comb comb : combs) {
                wet += comb.run(input, feedback, damp);
            }
            for (Allpass allpass : allpasses) {
                wet = allpass.run(wet);
            }
            return wet;
        }
    }

    private int sampleRate = 44100;
    private double scale = 1.0;
    /** How far the mix glides per frame. */
    private float step = MAX_WET / (44100f * RAMP_MS / 1000f);
    /** The mix it's gliding to, 0 to MAX_WET, and where it is. */
    private float want;
    private float mix;
    private float feedback;
    private float damp;
    /** Both sides' delay lines, only while it's on. */
    private Side[] sides;

    public static int clampRoom(int room) {
        return room < ROOM || room > BIG_HALL ? ROOM : room;
    }

    public static int clampAmount(int amount) {
        return Math.max(0, Math.min(AMOUNT_MAX, amount));
    }

    /** The combs' feedback (how long it rings) and damping (how soon highs die out). */
    static float feedbackFor(int room) {
        switch (clampRoom(room)) {
            case HALL:
                return 0.88f;
            case BIG_HALL:
                return 0.93f;
            default:
                return 0.80f;
        }
    }

    static float dampFor(int room) {
        switch (clampRoom(room)) {
            case HALL:
                return 0.25f;
            case BIG_HALL:
                return 0.20f;
            default:
                return 0.35f;
        }
    }

    /** Sets the delay lengths for the device rate; call from the control thread. */
    public void configure(int sampleRateHz) {
        int rate = Math.max(1, sampleRateHz);
        if (rate == sampleRate && sides != null) {
            return;
        }
        sampleRate = rate;
        scale = rate / 44100.0;
        step = MAX_WET / Math.max(1f, rate * RAMP_MS / 1000f);
        sides = null;
    }

    /** What the user wants: on/off, amount 0..100, and the room. */
    public void set(boolean enabled, int amount, int room) {
        int a = clampAmount(amount);
        want = enabled && a > 0 ? a / 100f * MAX_WET : 0f;
        feedback = feedbackFor(room);
        damp = dampFor(room);
    }

    /** True while a pass still has to run: a mix to glide to, or a tail to ring out. */
    public boolean isEngaged() {
        return want > 0f || mix > 0f;
    }

    /** Drops the room: delay lines and the current mix, e.g. on a chain reset. */
    public void reset() {
        sides = null;
        mix = 0f;
    }

    /**
     * Adds the room to an interleaved block in place. Returns false when it is
     * off and done: frames are exactly as they came.
     */
    public boolean process(float[] buf, int offset, int frames, int channels) {
        if (buf == null || frames <= 0 || channels <= 0) {
            return false;
        }
        if (mix == 0f && want == 0f) {
            return false;
        }
        boolean processed = false;
        for (int n = 0; n < frames; n++) {
            if (mix != want) {
                mix = mix < want ? Math.min(want, mix + step) : Math.max(want, mix - step);
            }
            if (mix == 0f) {
                sides = null;
                continue;
            }
            int i = offset + n * channels;
            float l = buf[i];
            float r = channels >= 2 ? buf[i + 1] : l;
            float input = (l + r) * INPUT_GAIN + NOT_DENORMAL;
            if (sides == null) {
                sides = new Side[]{new Side(scale, 0), new Side(scale, SPREAD)};
            }
            float wetL = sides[0].run(input, feedback, damp);
            float wetR = sides[1].run(input, feedback, damp);
            float dry = 1f - DRY_DIP * mix / MAX_WET;
            if (channels == 1) {
                buf[i] = l * dry + mix * (wetL + wetR) * 0.5f;
            } else {
                buf[i] = l * dry + mix * wetL;
                buf[i + 1] = r * dry + mix * wetR;
            }
            processed = true;
        }
        if (mix == 0f) {
            sides = null;
        }
        return processed;
    }
}
