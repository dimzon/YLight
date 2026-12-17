package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen291 {
private MilkGen291() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Xtal.milk|M|frame", new P0());
m.put("Rovastar - Xtal.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("bass_effect");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("treb_effect");
_s10 = ctx.slotFor("ob_r");
_s11 = ctx.slotFor("ob_g");
_s12 = ctx.slotFor("ob_b");
_s13 = ctx.slotFor("ib_r");
_s14 = ctx.slotFor("ib_g");
_s15 = ctx.slotFor("ib_b");
_s16 = ctx.slotFor("sx");
_s17 = ctx.slotFor("sy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((_t0 = (2.0f)) != 0f ? (((float) Math.sin(((_t1 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (47.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.65f) + (((_t2 = (10.0f)) != 0f ? (((float) Math.sin((((ctx.values[_s0])) * (0.23f))))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max(0.0f, (((Math.max((ctx.values[_s4]), (ctx.values[_s5])))) - (1.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max(0.0f, (((Math.max((ctx.values[_s7]), (ctx.values[_s8])))) - (1.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.75f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s0])) * (0.4f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.25f) + (((0.25f) * (((float) Math.cos((((ctx.values[_s0])) * (0.87f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.23f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s16])) + (((0.05f) * ((ctx.values[_s5])))))) + (((0.5f) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) + (((0.05f) * ((ctx.values[_s5])))))) + (((0.5f) * ((ctx.values[_s9]))))))));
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
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("myrot");
_s3 = ctx.slotFor("zoom");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((_t0 = (3.0f)) != 0f ? (((float) Math.log(Math.max(1e-12f, ((((float) Math.sqrt(Math.max(0f, 2.0f)))) - ((ctx.values[_s0]))))))) / _t0 : 0f)) - (((0.01f) * (((float) Math.cos((((ctx.values[_s1])) + ((((ctx.values[_s0])) * (0.123f))))))))))) - (((0.018f) * (((float) Math.sin((((ctx.values[_s1])) - (((1.0f) - ((ctx.values[_s0])))))))))))) - (0.08f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) > (0.4f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (((0.5f) + (((1.1f) * ((ctx.values[_s0]))))))))));
}
}
}
