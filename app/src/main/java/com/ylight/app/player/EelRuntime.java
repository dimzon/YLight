package com.ylight.app.player;

/**
 * Runtime helpers called by the transpiled EEL programs (see gen/):
 * assignment operators, epsilon logic and the EEL builtin functions
 * whose evaluation order/arity cannot be expressed as inline Java.
 * There is no EEL parser or tree-walking interpreter in the app;
 * preset scripts were transpiled to plain Java at build time.
 */
public final class EelRuntime {

    private EelRuntime() {
    }

    public static void touch(float v) {
    }

    // EEL isnonzero(): fabs(x) > g_closefact (0.00001), evallib cfunc.c.
    public static boolean nz(float v) {
        return Math.abs(v) > 0.00001f;
    }

    public static float clamp(float v, float lo, float hi) {
        return v < lo ? lo : Math.min(v, hi);
    }

    public static float sgn(float v) {
        return v > 0f ? 1f : v < 0f ? -1f : 0f;
    }

    public static float sqr(float v) {
        return v * v;
    }

    public static float rand(Eel.Context ctx, float limit) {
        return ctx.random.nextFloat() * limit;
    }

    public static float getTime(Eel.Context ctx, float sc) {
        float now = ctx.get("time");
        if ((sc > -1.001f && sc < -0.999f) || (sc > -2.001f && sc < -1.999f)) {
            return now;
        }
        return now - sc;
    }

    public static float megaGet(Eel.Context ctx, float at) {
        if (ctx.globals == null) {
            return 0f;
        }
        int idx = (int) at;
        if (idx < 0 || idx >= ctx.globals.mega.length) {
            return 0f;
        }
        return ctx.globals.mega[idx];
    }

    public static float sig(float x, float c) {
        float t = (float) (1.0 + Math.exp(-x * c));
        return t != 0f ? 1f / t : 0f;
    }

    // AVS getosc/getspec band average (avs_eelif.cpp getvis).
    public static float visBandAvg(float[] data, float band, float width) {
        if (data == null || data.length == 0) {
            return 0f;
        }
        int bc = (int) (band * 576f);
        int bw = (int) (width * 576f);
        // getvis centers the band: bc -= bw/2, then clamps like the
        // original (avs_eelif.cpp).
        if (bw < 1) {
            bw = 1;
        }
        bc -= bw / 2;
        if (bc < 0) {
            bw += bc;
            bc = 0;
        }
        if (bc > 575) {
            bc = 575;
        }
        if (bc + bw > data.length) {
            bw = data.length - bc;
        }
        if (bw < 1) {
            return 0f;
        }
        float sum = 0f;
        for (int i = 0; i < bw; i++) {
            sum += data[bc + i];
        }
        return sum / bw;
    }

    private static float applyAssign(String op, float cur, float rv) {
        switch (op) {
            case "+=":
                return cur + rv;
            case "-=":
                return cur - rv;
            case "*=":
                return cur * rv;
            case "/=":
                return rv != 0f ? cur / rv : 0f;
            case "%=":
                return rv != 0f ? cur % rv : 0f;
            default:
                return rv;
        }
    }

    private static float varCur(Eel.Context ctx, int kind, int reg, int slot) {
        if (kind == 1) {
            return ctx.globals != null ? ctx.globals.regs[reg] : ctx.values[slot];
        }
        if (kind == 2) {
            return (float) Math.PI;
        }
        if (kind == 3) {
            return (float) Math.E;
        }
        return ctx.values[slot];
    }

    private static void varStore(Eel.Context ctx, int kind, int reg, int slot, float v) {
        if (kind == 1 && ctx.globals != null) {
            ctx.globals.regs[reg] = v;
        } else {
            ctx.values[slot] = v;
        }
    }

    // kind: 0 slot variable, 1 regNN, 2 $pi, 3 $e.
    public static float assignVar(Eel.Context ctx, int kind, int reg, int slot,
                                  String op, float rv) {
        float nv = applyAssign(op, varCur(ctx, kind, reg, slot), rv);
        varStore(ctx, kind, reg, slot, nv);
        return nv;
    }

    public static float preIncVar(Eel.Context ctx, int kind, int reg, int slot, float delta) {
        float nv = varCur(ctx, kind, reg, slot) + delta;
        varStore(ctx, kind, reg, slot, nv);
        return nv;
    }

    public static float postIncVar(Eel.Context ctx, int kind, int reg, int slot, float delta) {
        float old = varCur(ctx, kind, reg, slot);
        varStore(ctx, kind, reg, slot, old + delta);
        return old;
    }

    public static float assignIndex(Eel.Context ctx, String name, String op,
                                    float rv, float idx1, float idx2) {
        float cur = ctx.arrayGet(name, idx1);
        float nv = applyAssign(op, cur, rv);
        ctx.arraySet(name, idx2, nv);
        return nv;
    }

    public static float setIndex(Eel.Context ctx, String name, float value, float idx) {
        ctx.arraySet(name, idx, value);
        return value;
    }

    public static float assignMega(Eel.Context ctx, float value, float at) {
        if (ctx.globals != null) {
            int idx = (int) at;
            if (idx >= 0 && idx < ctx.globals.mega.length) {
                ctx.globals.mega[idx] = value;
            }
        }
        return value;
    }
}
