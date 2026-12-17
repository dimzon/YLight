package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen256 {
private MilkGen256() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar + Geiss - Snapshot Of Space (LSB mix).milk|M|frame", new P0());
m.put("Rovastar + Geiss - Snapshot Of Space (LSB mix).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("mv_r");
_s5 = ctx.slotFor("mv_b");
_s6 = ctx.slotFor("mv_g");
_s7 = ctx.slotFor("oldq8");
_s8 = ctx.slotFor("fps");
_s9 = ctx.slotFor("bass");
_s10 = ctx.slotFor("bass_att");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("treb_att");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("mid_att");
_s15 = ctx.slotFor("q8");
_s16 = ctx.slotFor("bass_thresh");
_s17 = ctx.slotFor("q5_residual");
_s18 = ctx.slotFor("q6_residual");
_s19 = ctx.slotFor("dx");
_s20 = ctx.slotFor("dy");
_s21 = ctx.slotFor("q1");
_s22 = ctx.slotFor("monitor");
_s23 = ctx.slotFor("mv_a");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.1f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.1f) * (((((0.6f) * (((float) Math.sin(((0.91f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.92f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s7])) + (((3.0E-4f) * (((_t0 = ((ctx.values[_s8]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s9])))))) + (((0.4f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s13])))))) + (((0.1f) * ((ctx.values[_s14]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s16]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s16]))) ? 1f : 0f)))) * ((((((((ctx.values[_s16])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((((ctx.values[_s16])) == (2.0f)) ? 1f : 0f)) * (0.0064f))) * (((float) Math.sin((((ctx.values[_s15])) * (5.0f))))))) + (((((1.0f) - (((((ctx.values[_s16])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((((((ctx.values[_s16])) == (2.0f)) ? 1f : 0f)) * (0.0048f))) * (((float) Math.sin((((ctx.values[_s15])) * (6.0f))))))) + (((((1.0f) - (((((ctx.values[_s16])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.03f) * (((_t1 = ((ctx.values[_s8]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s9])))))) + (((0.4f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s13])))))) + (((0.1f) * ((ctx.values[_s14]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s9])) - (1.2f)))));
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
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("zoomexp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.9f) + (((0.1f) * ((ctx.values[_s0])))))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((2.0f) * ((ctx.values[_s2]))))));
}
}
}
