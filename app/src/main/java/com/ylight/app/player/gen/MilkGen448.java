package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen448 {
private MilkGen448() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/shifter - lazerspecs_phat_edit.milk|M|frame", new P0());
m.put("affected/shifter - lazerspecs_phat_edit.milk|M|pixel", new P1());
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
private int _s15;
private int _s16;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("arot");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("decay");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("tin");
_s7 = ctx.slotFor("tic");
_s8 = ctx.slotFor("ra");
_s9 = ctx.slotFor("vav");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("vt");
_s14 = ctx.slotFor("q3");
_s15 = ctx.slotFor("q4");
_s16 = ctx.slotFor("q5");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.5708f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.min((((ctx.values[_s5])) - ((ctx.values[_s6]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 12.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s7])) * ((((((ctx.values[_s9])) * (((((_t0 = ((ctx.values[_s7]))) != 0f ? (1.0f) / _t0 : 0f)) - ((ctx.values[_s8])))))) + ((((((ctx.values[_s8])) * ((((((ctx.values[_s10])) + ((ctx.values[_s11])))) + ((ctx.values[_s12])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s7])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s5])) * (24.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.6f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-(1.0f)))));
}
}
}
