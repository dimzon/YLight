package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen033 {
private MilkGen033() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. + Phat - chasers 18 hallway.milk|M|init", new P0());
m.put("Eo.S. + Phat - chasers 18 hallway.milk|M|frame", new P1());
m.put("Eo.S. + Phat - chasers 18 hallway.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("mid_att");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("vol2");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("mtime");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("fps");
_s13 = ctx.slotFor("q1");
_s14 = ctx.slotFor("gamma");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.98f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s5])) + ((ctx.values[_s6])))) + ((ctx.values[_s7])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((((0.03f) * (((((((float) Math.sin((ctx.values[_s11])))) * (0.5f))) + (0.5f))))) * (((_t0 = ((ctx.values[_s12]))) != 0f ? (75.0f) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s10])) * (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((1.0f) + ((((Math.min((((ctx.values[_s4])) * (0.8f)), 1.0f))) * (0.7f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zm");
_s1 = ctx.slotFor("sx");
_s2 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.002f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
}
}
}
