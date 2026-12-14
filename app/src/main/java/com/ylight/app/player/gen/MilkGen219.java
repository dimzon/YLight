package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen219 {
private MilkGen219() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat+fiShbRaiN+Eo.S_Mandala_Chasers_remix.milk|M|frame", new P0());
m.put("Phat+fiShbRaiN+Eo.S_Mandala_Chasers_remix.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wrap");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("mv_dx");
_s5 = ctx.slotFor("ib_a");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("vol");
_s9 = ctx.slotFor("mtime");
_s10 = ctx.slotFor("fps");
_s11 = ctx.slotFor("q1");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s1])) * (10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.005f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s3])) + ((ctx.values[_s6])))) + ((ctx.values[_s7])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((((ctx.values[_s8])) * (0.01f))) * (((_t0 = ((ctx.values[_s10]))) != 0f ? (55.0f) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s1])) * (0.5f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("sy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.005f) - (((_t0 = (100.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t1 = (600.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(1.0f)))));
}
}
}
