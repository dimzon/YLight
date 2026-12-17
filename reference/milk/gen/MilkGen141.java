package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen141 {
private MilkGen141() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Spiral Artifact.milk|M|init", new P0());
m.put("Geiss - Spiral Artifact.milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot_sum");
_s1 = ctx.slotFor("q2");
_s2 = ctx.slotFor("q3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.07f) + (((((0.04f) * ((EelRuntime.rand(ctx, 1000.0f))))) * (0.001f))))) + (((((0.03f) * ((EelRuntime.rand(ctx, 1000.0f))))) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.035f) + (((((0.06f) * ((((((EelRuntime.rand(ctx, 1000.0f))) + ((EelRuntime.rand(ctx, 1000.0f))))) + ((EelRuntime.rand(ctx, 1000.0f))))))) * (3.33E-4f)))))));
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
private int _s19;
private int _s20;
private int _s21;
private int _s22;
private int _s23;
private int _s24;
private int _s25;
private int _s26;
private int _s27;
private int _s28;
private int _s29;
private int _s30;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("q2");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("q3");
_s10 = ctx.slotFor("rot_sum");
_s11 = ctx.slotFor("q1");
_s12 = ctx.slotFor("q5");
_s13 = ctx.slotFor("rot_sim");
_s14 = ctx.slotFor("q6");
_s15 = ctx.slotFor("monitor");
_s16 = ctx.slotFor("min_att");
_s17 = ctx.slotFor("decay_to");
_s18 = ctx.slotFor("fps");
_s19 = ctx.slotFor("decay_rate");
_s20 = ctx.slotFor("bass_att");
_s21 = ctx.slotFor("bass");
_s22 = ctx.slotFor("beat");
_s23 = ctx.slotFor("mid_att");
_s24 = ctx.slotFor("mid");
_s25 = ctx.slotFor("treb_att");
_s26 = ctx.slotFor("treb");
_s27 = ctx.slotFor("prev_beat");
_s28 = ctx.slotFor("beat_level");
_s29 = ctx.slotFor("is_beat");
_s30 = ctx.slotFor("wave_a");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((1.98f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((3.047f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((2.835f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((2.081f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((3.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) - (1.0f))) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (-((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 2.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.pow(0.999f, (ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = ((Math.max((ctx.values[_s16]), (ctx.values[_s20]))))) != 0f ? ((ctx.values[_s21])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s22]), ((_t1 = ((Math.max((ctx.values[_s16]), (ctx.values[_s23]))))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s22]), ((_t2 = ((Math.max((ctx.values[_s16]), (ctx.values[_s25]))))) != 0f ? ((ctx.values[_s26])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s22]), (((((((ctx.values[_s27])) - ((ctx.values[_s17])))) * ((ctx.values[_s19])))) + ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s22])) - ((ctx.values[_s27])))) - (0.02f))) * (24.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((ctx.values[_s28])) > (0.5f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s28]))));
}
}
}
