package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen083 {
private MilkGen083() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - intensive shader fractal.milk|M|init", new P0());
m.put("Flexi - intensive shader fractal.milk|M|frame", new P1());
m.put("Flexi - intensive shader fractal.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("y1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
private int _s31;
private int _s32;
private int _s33;
private int _s34;
private int _s35;
private int _s36;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("j1");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("j2");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("j3");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("n1");
_s9 = ctx.slotFor("n2");
_s10 = ctx.slotFor("q12");
_s11 = ctx.slotFor("q13");
_s12 = ctx.slotFor("q14");
_s13 = ctx.slotFor("k");
_s14 = ctx.slotFor("mid_att");
_s15 = ctx.slotFor("q5");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("rot");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("q1");
_s20 = ctx.slotFor("q2");
_s21 = ctx.slotFor("q3");
_s22 = ctx.slotFor("q4");
_s23 = ctx.slotFor("q9");
_s24 = ctx.slotFor("q10");
_s25 = ctx.slotFor("vol");
_s26 = ctx.slotFor("monitor");
_s27 = ctx.slotFor("res");
_s28 = ctx.slotFor("beat");
_s29 = ctx.slotFor("diff");
_s30 = ctx.slotFor("fps");
_s31 = ctx.slotFor("x");
_s32 = ctx.slotFor("y");
_s33 = ctx.slotFor("q21");
_s34 = ctx.slotFor("q22");
_s35 = ctx.slotFor("wave_x");
_s36 = ctx.slotFor("wave_y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s2])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s4])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s6])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s1])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((ctx.values[_s3])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s5])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s9])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.99f))) + ((EelRuntime.sqr((((ctx.values[_s14])) * (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s13])) * (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (-(0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (-(0.46f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sin((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.cos((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s7])) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sin((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.cos((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s8])) * (0.004f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s9])) * (0.004f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((ctx.values[_s2])) * (8.0f))) + ((((ctx.values[_s4])) * (4.0f))))) + ((((ctx.values[_s6])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) * (((((ctx.values[_s25])) > (17.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((ctx.values[_s25])) > ((ctx.values[_s27]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((1.0f) - ((ctx.values[_s28])))) * ((ctx.values[_s29])))) + ((((ctx.values[_s28])) * ((((ctx.values[_s25])) - ((ctx.values[_s27]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s28])) * ((((ctx.values[_s25])) + (((2.0f) * ((ctx.values[_s29])))))))) + (((((1.0f) - ((ctx.values[_s28])))) * ((((ctx.values[_s27])) - (((_t0 = ((ctx.values[_s30]))) != 0f ? ((((((((ctx.values[_s29])) * (0.04f))) + (0.12f))) * (60.0f))) / _t0 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.max(0.0f, (ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s28])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s28])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s32]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((1.0f) - ((ctx.values[_s20]))))));
}
}
public static final class P3 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q21");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("q22");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("v");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s4])) - ((ctx.values[_s1])))))) + ((EelRuntime.sqr((((ctx.values[_s5])) - ((ctx.values[_s3])))))))))), 0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s4])) - ((ctx.values[_s1])))) * ((ctx.values[_s8])))) * ((((ctx.values[_s6])) - ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((ctx.values[_s8])))) * ((((ctx.values[_s6])) - ((ctx.values[_s7]))))))));
}
}
}
