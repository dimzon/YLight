package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen037 {
private MilkGen037() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. + Zylot - skylight (Stained Glass Majesty mix).milk|M|init", new P0());
m.put("Eo.S. + Zylot - skylight (Stained Glass Majesty mix).milk|M|frame", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mv_x");
_s1 = ctx.slotFor("mv_y");
_s2 = ctx.slotFor("nut");
_s3 = ctx.slotFor("stp");
_s4 = ctx.slotFor("stq");
_s5 = ctx.slotFor("rtp");
_s6 = ctx.slotFor("rtq");
_s7 = ctx.slotFor("wvr");
_s8 = ctx.slotFor("decay");
_s9 = ctx.slotFor("dcsp");
_s10 = ctx.slotFor("q1");
_s11 = ctx.slotFor("q2");
_s12 = ctx.slotFor("q3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 64.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 48.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
}
}
public static final class P1 implements Eel.Program {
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
private int _s15;
private int _s16;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("speed");
_s3 = ctx.slotFor("speedinv");
_s4 = ctx.slotFor("qa");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("qb");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("qc");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("time");
_s14 = ctx.slotFor("flux");
_s15 = ctx.slotFor("q4");
_s16 = ctx.slotFor("q5");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.0f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s7])) * ((ctx.values[_s2])))) + ((((ctx.values[_s8])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s10])) * ((ctx.values[_s2])))) + ((((ctx.values[_s11])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin(((_t0 = (2.0f)) != 0f ? ((ctx.values[_s13])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s14])) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s14]))));
}
}
}
