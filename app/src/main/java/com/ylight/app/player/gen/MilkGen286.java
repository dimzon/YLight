package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen286 {
private MilkGen286() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Torrid Tales.milk|M|init", new P0());
m.put("Rovastar - Torrid Tales.milk|M|frame", new P1());
m.put("Rovastar - Torrid Tales.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q8");
_s1 = ctx.slotFor("q1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.rand(ctx, 2.0f))) + (2.0f)))));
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
private int _s17;
private int _s18;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("oldq8");
_s9 = ctx.slotFor("fps");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("bass_att");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("treb_att");
_s14 = ctx.slotFor("mid");
_s15 = ctx.slotFor("mid_att");
_s16 = ctx.slotFor("q8");
_s17 = ctx.slotFor("wave_a");
_s18 = ctx.slotFor("ib_a");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.476f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.374f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s8])) + (((0.001f) * (((_t0 = ((ctx.values[_s9]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s10])))))) + (((0.4f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s13])))))) + (((0.1f) * ((ctx.values[_s14])))))) + (((0.1f) * ((ctx.values[_s15]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("q8");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("rot");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (200.0f)) != 0f ? (((float) Math.sin(((_t1 = ((ctx.values[_s0]))) != 0f ? (((1000.0f) + (((float) Math.sin((ctx.values[_s1])))))) / _t1 : 0f)))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (200.0f)) != 0f ? (((float) Math.cos(((_t3 = ((ctx.values[_s3]))) != 0f ? (((1000.0f) + (((float) Math.sin((ctx.values[_s1])))))) / _t3 : 0f)))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s4])) * (100.0f))) * ((ctx.values[_s2]))))));
}
}
}
