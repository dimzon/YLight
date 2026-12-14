package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen074 {
private MilkGen074() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - cell tissue.milk|M|init", new P0());
m.put("Flexi - cell tissue.milk|M|frame", new P1());
m.put("Flexi - cell tissue.milk|M|pixel", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("vb");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("vvb");
_s3 = ctx.slotFor("vm");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("vvm");
_s6 = ctx.slotFor("vt");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("vvt");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("q3");
_s12 = ctx.slotFor("v");
_s13 = ctx.slotFor("bb");
_s14 = ctx.slotFor("mm");
_s15 = ctx.slotFor("tt");
_s16 = ctx.slotFor("q4");
_s17 = ctx.slotFor("q5");
_s18 = ctx.slotFor("q6");
_s19 = ctx.slotFor("pi3");
_s20 = ctx.slotFor("t");
_s21 = ctx.slotFor("c");
_s22 = ctx.slotFor("r");
_s23 = ctx.slotFor("g");
_s24 = ctx.slotFor("b");
_s25 = ctx.slotFor("ob_r");
_s26 = ctx.slotFor("ob_g");
_s27 = ctx.slotFor("ob_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s0])))) * (((float) Math.pow((ctx.values[_s1]), 2.0f))))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s2])))) * ((ctx.values[_s0])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s3])))) * (((float) Math.pow((ctx.values[_s4]), 2.0f))))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s5])))) * ((ctx.values[_s3])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s6])))) * (((float) Math.pow((ctx.values[_s7]), 2.0f))))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s8])))) * ((ctx.values[_s6])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s2])) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s5])) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((ctx.values[_s2])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - ((((ctx.values[_s5])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) - ((((ctx.values[_s8])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((3.1415f) * (2.0f))) * (0.3333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s16])) + ((ctx.values[_s17])))) + ((ctx.values[_s18])))) * (0.005f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.sin((ctx.values[_s20])))) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.sin((((ctx.values[_s20])) + ((ctx.values[_s19])))))) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((float) Math.sin((((ctx.values[_s20])) - ((ctx.values[_s19])))))) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.min(1.0f, (Math.max(0.0f, (ctx.values[_s24]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("q4");
_s4 = ctx.slotFor("q6");
_s5 = ctx.slotFor("rad");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("q3");
_s8 = ctx.slotFor("d");
_s9 = ctx.slotFor("xx");
_s10 = ctx.slotFor("yy");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("t");
_s13 = ctx.slotFor("xh");
_s14 = ctx.slotFor("yh");
_s15 = ctx.slotFor("w");
_s16 = ctx.slotFor("q2");
_s17 = ctx.slotFor("m");
_s18 = ctx.slotFor("wv");
_s19 = ctx.slotFor("wh");
_s20 = ctx.slotFor("ww");
_s21 = ctx.slotFor("ddx");
_s22 = ctx.slotFor("ddy");
_s23 = ctx.slotFor("rx");
_s24 = ctx.slotFor("ry");
_s25 = ctx.slotFor("v");
_s26 = ctx.slotFor("ax");
_s27 = ctx.slotFor("ay");
_s28 = ctx.slotFor("vx");
_s29 = ctx.slotFor("vy");
_s30 = ctx.slotFor("dx");
_s31 = ctx.slotFor("dy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.asin(EelRuntime.clamp(1.0f, -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((((ctx.values[_s3])) - ((ctx.values[_s4])))) * (0.4f))) + ((((((((ctx.values[_s5])) - (0.3f))) * ((((ctx.values[_s6])) - ((ctx.values[_s7])))))) * (2.0f))))) + ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s1])))) - (((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s1])))) + (((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s3])) - ((ctx.values[_s4])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((-(1.0f))) + ((((ctx.values[_s16])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s0])) - (((((float) Math.sin((ctx.values[_s15])))) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s0])) - (((((float) Math.cos((ctx.values[_s15])))) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((8.0f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s16])))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 1.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sin(((((((2.0f) * ((ctx.values[_s0])))) - ((ctx.values[_s18])))) - ((((ctx.values[_s1])) * ((ctx.values[_s20]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.sin(((((((2.0f) * ((ctx.values[_s0])))) - ((ctx.values[_s19])))) - ((((ctx.values[_s2])) * ((ctx.values[_s20]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s21])) * ((ctx.values[_s22])))) > (0.0f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s21]))) != 0f ? (((float) Math.sin((ctx.values[_s18])))) / _t0 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((ctx.values[_s22])) * ((ctx.values[_s22])))) > (0.0f)) ? 1f : 0f)) != 0f ? (((_t1 = ((ctx.values[_s22]))) != 0f ? (((float) Math.sin((ctx.values[_s19])))) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((-((ctx.values[_s16])))) * (0.1f))) * (((_t2 = ((ctx.values[_s20]))) != 0f ? ((ctx.values[_s8])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + (((((float) Math.sin((ctx.values[_s15])))) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + (((((float) Math.cos((ctx.values[_s15])))) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((ctx.values[_s23])) * ((ctx.values[_s24])))) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((((ctx.values[_s23])) * ((ctx.values[_s24])))) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((((((-((ctx.values[_s13])))) * ((ctx.values[_s23])))) * ((ctx.values[_s24])))) * ((ctx.values[_s8])))) + ((((ctx.values[_s28])) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((((((-((ctx.values[_s14])))) * ((ctx.values[_s23])))) * ((ctx.values[_s24])))) * ((ctx.values[_s8])))) + ((((ctx.values[_s29])) * (0.001f)))))));
}
}
}
