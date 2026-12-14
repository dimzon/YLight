package com.ylight.app.player;

import java.util.HashMap;
import java.util.Random;

/**
 * Data side of the EEL preset scripting used by the AVS and MilkDrop
 * engines. There is deliberately no parser or interpreter here:
 * preset code blocks were transpiled to Java classes at build time
 * (see gen/GeneratedEel) which execute against these contexts.
 * Unknown variables read as 0 and are created on assignment.
 */
public final class Eel {

    private Eel() {
    }

    /**
     * Shared global register file (AVS reg00-reg99 + gmegabuf buffer).
     * One instance per engine, shared by all effect contexts so code in
     * one effect can publish state (rotation matrices etc.) to others.
     * Null means "no sharing" (local variables only, e.g. MilkEngine).
     */
    public static final class Globals {
        public final float[] regs = new float[100];
        public final float[] mega = new float[65536];
    }

    public static final class Context {
        private final HashMap<String, Integer> index = new HashMap<>();
        public float[] values = new float[64];
        public float[] spec;
        public float[] wave;
        public Globals globals;
        public final Random random = new Random(1234);

        private static int regIndex(String name) {
            if (name == null || name.length() != 5 || !name.startsWith("reg")) {
                return -1;
            }
            char a = name.charAt(3);
            char b = name.charAt(4);
            if (a < '0' || a > '9' || b < '0' || b > '9') {
                return -1;
            }
            return (a - '0') * 10 + (b - '0');
        }

        public float get(String name) {
            if ("$pi".equals(name)) {
                return (float) Math.PI;
            }
            if ("$e".equals(name)) {
                return (float) Math.E;
            }
            if (globals != null) {
                int ri = regIndex(name);
                if (ri >= 0) {
                    return globals.regs[ri];
                }
            }
            Integer slot = index.get(name);
            return slot == null ? 0f : values[slot];
        }

        public void set(String name, float value) {
            if (globals != null) {
                int ri = regIndex(name);
                if (ri >= 0) {
                    globals.regs[ri] = value;
                    return;
                }
            }
            // slotFor() may grow the values array; resolve it before
            // touching the field, otherwise the store hits the
            // pre-growth array.
            int s = slotFor(name);
            values[s] = value;
        }

        /** Returns the slot for a variable, creating it on first use. */
        public int slotFor(String name) {
            Integer slot = index.get(name);
            if (slot == null) {
                slot = index.size();
                index.put(name, slot);
                if (slot >= values.length) {
                    float[] grown = new float[values.length * 2];
                    System.arraycopy(values, 0, grown, 0, values.length);
                    values = grown;
                }
            }
            return slot;
        }

        public float arrayGet(String name, float at) {
            float[] arr = "spec".equals(name) ? spec
                    : "wave".equals(name) ? wave : null;
            if (arr == null || at < 0f || at >= arr.length) {
                return 0f;
            }
            return arr[(int) at];
        }

        public void arraySet(String name, float at, float value) {
            float[] arr = "spec".equals(name) ? spec
                    : "wave".equals(name) ? wave : null;
            if (arr != null && at >= 0f && at < arr.length) {
                arr[(int) at] = value;
            }
        }
    }

    public interface Program {
        void exec(Context ctx);
    }
}
