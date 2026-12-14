package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen117 {
private MilkGen117() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Fvese - Rebirth (Progression Rot Mix).milk|M|frame", new P0());
m.put("Fvese - Rebirth (Progression Rot Mix).milk|M|pixel", new P1());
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
private int _s24;
private int _s25;
private int _s26;
private int _s27;
private int _s28;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("vol");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dx_r");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("x");
_s15 = ctx.slotFor("xpos");
_s16 = ctx.slotFor("q2");
_s17 = ctx.slotFor("y");
_s18 = ctx.slotFor("ypos");
_s19 = ctx.slotFor("dy_r");
_s20 = ctx.slotFor("rot");
_s21 = ctx.slotFor("mytime");
_s22 = ctx.slotFor("rad");
_s23 = ctx.slotFor("wave_x");
_s24 = ctx.slotFor("wave_y");
_s25 = ctx.slotFor("monitor");
_s26 = ctx.slotFor("ib_r");
_s27 = ctx.slotFor("ib_b");
_s28 = ctx.slotFor("ib_g");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s1])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s1])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.931f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.15f) * ((((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s9])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s10])) - ((((((ctx.values[_s11])) * ((ctx.values[_s12])))) * (0.3f))))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s9])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s13])) - ((((((ctx.values[_s11])) * ((ctx.values[_s12])))) * (0.3f))))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s12])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s14])) > ((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s10])) - ((ctx.values[_s9])))) - ((ctx.values[_s15])))) : ((((((ctx.values[_s10])) + ((ctx.values[_s16])))) - ((ctx.values[_s15])))))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s12])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s17])) > ((ctx.values[_s18]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s13])) - ((ctx.values[_s9])))) - ((ctx.values[_s18])))) : ((((((ctx.values[_s13])) + ((ctx.values[_s16])))) - ((ctx.values[_s18])))))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.479f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.7f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s21])))) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s21])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((Math.abs((((ctx.values[_s22])) - (0.5f))))) * ((((ctx.values[_s16])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t0 = ((ctx.values[_s8]))) != 0f ? (0.5f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t1 = ((ctx.values[_s8]))) != 0f ? (0.5f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s9]))));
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("ypos");
_s6 = ctx.slotFor("q2");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("xpos");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((ctx.values[_s0])) + (((0.05f) * ((ctx.values[_s1])))))) + (((0.05f) * ((ctx.values[_s2])))))) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((((ctx.values[_s0])) - (1.0f))) * (0.16f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((((((((ctx.values[_s5])) * ((ctx.values[_s6])))) - ((ctx.values[_s2])))) * (((0.06f) + (((0.12f) * (((float) Math.sin((((ctx.values[_s7])) * (0.351f))))))))))))) + ((((((((ctx.values[_s8])) * ((ctx.values[_s6])))) - ((ctx.values[_s2])))) * (((0.06f) + (((0.12f) * (((float) Math.cos((((ctx.values[_s7])) * (0.351f)))))))))))))));
}
}
}
