package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen292 {
private MilkGen292() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - eclectic interface (despair mix).milk|M|frame", new P0());
m.put("Rovastar - eclectic interface (despair mix).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("bass_effect");
_s8 = ctx.slotFor("mv_x");
_s9 = ctx.slotFor("mv_y");
_s10 = ctx.slotFor("mv_l");
_s11 = ctx.slotFor("mv_r");
_s12 = ctx.slotFor("mv_g");
_s13 = ctx.slotFor("wave_mystery");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (2.0f)) != 0f ? (((float) Math.sin(((1.24f) * ((ctx.values[_s0])))))) / _t0 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.5f) * (((float) Math.cos(((10.0f) * ((ctx.values[_s2])))))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (2.0f)) != 0f ? (((float) Math.cos(((10.0f) * ((ctx.values[_s4])))))) / _t1 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.max((((Math.max((ctx.values[_s2]), (ctx.values[_s6])))) - (1.2f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 64.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.05f) + (((0.3f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) + (0.31f))) + (((0.3f) * (((float) Math.sin(((0.67f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) + (0.41f))) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (1.34f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s7])) > (0.15f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s13])) : (2.0f)))));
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
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (10.0f)) != 0f ? (((float) Math.pow((-((ctx.values[_s0]))), 3.0f))) / _t0 : 0f)) - (((1.19f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin(((float) Math.pow((-((ctx.values[_s2]))), 3.0f))))) + (1.4f))) + (((0.0f) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((0.0145f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s3])))))))))) - (((0.01f) * (((float) Math.cos(((((0.5f) * ((ctx.values[_s3])))) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) - (((0.15f) * (((float) Math.sin((((ctx.values[_s3])) * (0.1568f))))))))) + (((0.1f) * (((float) Math.cos((((ctx.values[_s3])) * (0.05f)))))))))));
}
}
}
