package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen269 {
private MilkGen269() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Destiny Star (Starbrust Mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q8");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q1");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("q2");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.05f) * (((float) Math.sin((ctx.values[_s0])))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = (200.0f)) != 0f ? (((float) Math.sin(((_t1 = ((ctx.values[_s3]))) != 0f ? (((1000.0f) + (((float) Math.sin((ctx.values[_s0])))))) / _t1 : 0f)))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t2 = (200.0f)) != 0f ? (((float) Math.cos(((_t3 = ((ctx.values[_s5]))) != 0f ? (((1000.0f) + (((float) Math.sin((ctx.values[_s0])))))) / _t3 : 0f)))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((((((ctx.values[_s4])) * (100.0f))) * ((ctx.values[_s6]))))))));
}
}
}
