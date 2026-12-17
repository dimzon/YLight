package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen267 {
private MilkGen267() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Destiny Star (Starbrust Mix).milk|M|frame", new P0());
m.put("Rovastar - Destiny Star (Starbrust Mix).milk|M|pixel", new P1());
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
private int _s17;
private int _s18;
private int _s19;
private int _s20;
private int _s21;
private int _s22;
private int _s23;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("mv_r");
_s2 = ctx.slotFor("mv_b");
_s3 = ctx.slotFor("mv_g");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("wave_r");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("wave_x");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("ob_a");
_s11 = ctx.slotFor("ob_r");
_s12 = ctx.slotFor("ob_b");
_s13 = ctx.slotFor("ob_g");
_s14 = ctx.slotFor("mv_y");
_s15 = ctx.slotFor("oldq8");
_s16 = ctx.slotFor("fps");
_s17 = ctx.slotFor("bass");
_s18 = ctx.slotFor("bass_att");
_s19 = ctx.slotFor("treb_att");
_s20 = ctx.slotFor("mid_att");
_s21 = ctx.slotFor("q8");
_s22 = ctx.slotFor("q7");
_s23 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.26f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.19f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.2f))) * (((float) Math.sin((((ctx.values[_s0])) * (0.13f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.13f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (((float) Math.sin((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (0.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((ctx.values[_s8])) + ((ctx.values[_s9])))) > (2.6f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (2.87f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (2.914f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (2.768f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 3.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s15])) + (((0.005f) * (((_t0 = ((ctx.values[_s16]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s17])))) + (((0.4f) * ((ctx.values[_s18])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s19])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s20]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.005f) * (((_t1 = ((ctx.values[_s16]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s17])))) + (((0.4f) * ((ctx.values[_s18])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s19])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s20]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s23])) + (((0.028f) * ((ctx.values[_s22])))))) - (0.05f)))));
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
