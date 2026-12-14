package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen235 {
private MilkGen235() {}
public static void register(Map<String, Eel.Program> m) {
m.put("PieturP - IT_MIGHT_BE_EVIL_phat_remix.milk|M|frame", new P0());
m.put("PieturP - IT_MIGHT_BE_EVIL_phat_remix.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("decay");
_s2 = ctx.slotFor("warp");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("sy");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("mm");
_s9 = ctx.slotFor("mt");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("q1");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("q3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = ((ctx.values[_s7]))) != 0f ? (5.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.pow((ctx.values[_s10]), 3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s8])) * (1.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s9])) * (0.03f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("q3");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("q2");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("cy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s4])) * (255.0f))) * ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.cos((((((ctx.values[_s7])) * (255.0f))) * ((ctx.values[_s5])))))) * (0.5f))) + (0.5f)))));
}
}
}
