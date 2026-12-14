package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen551 {
private MilkGen551() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter - tumbling cubes (ripples) Phat_parallel_planes_mix.milk|M|frame", new P0());
m.put("shifter - tumbling cubes (ripples) Phat_parallel_planes_mix.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("vol");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("mid_att");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("tin");
_s8 = ctx.slotFor("tic");
_s9 = ctx.slotFor("tm");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("decay");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.1f) * ((((((ctx.values[_s1])) * (9.0f))) + ((((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))) * (0.333333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((((ctx.values[_s8])) * ((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))))) * (0.43333f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 1.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.95f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.999f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (10.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
}
}
}
