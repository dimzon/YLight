package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen402 {
private MilkGen402() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Flexi - lorenz attractor.milk|M|init", new P0());
m.put("affected/Flexi - lorenz attractor.milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("y1");
_s2 = ctx.slotFor("z1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("aspectx");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("aspecty");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("wave_a");
_s5 = ctx.slotFor("v");
_s6 = ctx.slotFor("j1");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("j2");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("j3");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("n");
_s13 = ctx.slotFor("n1");
_s14 = ctx.slotFor("n2");
_s15 = ctx.slotFor("q3");
_s16 = ctx.slotFor("q4");
_s17 = ctx.slotFor("q5");
_s18 = ctx.slotFor("a");
_s19 = ctx.slotFor("b");
_s20 = ctx.slotFor("c");
_s21 = ctx.slotFor("y1");
_s22 = ctx.slotFor("x1");
_s23 = ctx.slotFor("dx1");
_s24 = ctx.slotFor("z1");
_s25 = ctx.slotFor("dy1");
_s26 = ctx.slotFor("dz1");
_s27 = ctx.slotFor("d");
_s28 = ctx.slotFor("dd");
_s29 = ctx.slotFor("q11");
_s30 = ctx.slotFor("q12");
_s31 = ctx.slotFor("q13");
_s32 = ctx.slotFor("q14");
_s33 = ctx.slotFor("q15");
_s34 = ctx.slotFor("q16");
_s35 = ctx.slotFor("q17");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s7])) * (4.0f))))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s9])) * (4.0f))))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s11])) * (4.0f))))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((ctx.values[_s6])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s8])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s10])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s12])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s13])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s14])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 28.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = (3.0f)) != 0f ? (8.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s18])) * ((((ctx.values[_s21])) - ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s22])) * ((((ctx.values[_s19])) - ((ctx.values[_s24])))))) - ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s22])) * ((ctx.values[_s21])))) - ((((ctx.values[_s20])) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s23])) * ((ctx.values[_s23])))) + ((((ctx.values[_s25])) * ((ctx.values[_s25])))))) + ((((ctx.values[_s26])) * ((ctx.values[_s26])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + (((_t1 = ((ctx.values[_s28]))) != 0f ? ((((ctx.values[_s27])) * ((ctx.values[_s23])))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (((_t2 = ((ctx.values[_s28]))) != 0f ? ((((ctx.values[_s27])) * ((ctx.values[_s25])))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + (((_t3 = ((ctx.values[_s28]))) != 0f ? ((((ctx.values[_s27])) * ((ctx.values[_s26])))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s27]))));
}
}
}
