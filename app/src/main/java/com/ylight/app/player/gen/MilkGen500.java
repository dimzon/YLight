package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen500 {
private MilkGen500() {}
public static void register(Map<String, Eel.Program> m) {
m.put("martin - disco mix 4.milk|M|init", new P0());
m.put("martin - disco mix 4.milk|M|frame", new P1());
m.put("martin - disco mix 4.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xk");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
private int _s37;
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
private int _s43;
private int _s44;
private int _s45;
private int _s46;
private int _s47;
private int _s48;
private int _s49;
private int _s50;
private int _s51;
private int _s52;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("fps");
_s1 = ctx.slotFor("dec_med");
_s2 = ctx.slotFor("dec_slow");
_s3 = ctx.slotFor("dec_xlow");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("mid");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("beat");
_s8 = ctx.slotFor("avg");
_s9 = ctx.slotFor("peak");
_s10 = ctx.slotFor("time");
_s11 = ctx.slotFor("t0");
_s12 = ctx.slotFor("is_beat");
_s13 = ctx.slotFor("index");
_s14 = ctx.slotFor("index2");
_s15 = ctx.slotFor("q20");
_s16 = ctx.slotFor("q21");
_s17 = ctx.slotFor("q22");
_s18 = ctx.slotFor("q23");
_s19 = ctx.slotFor("q24");
_s20 = ctx.slotFor("bass_att");
_s21 = ctx.slotFor("mid_att");
_s22 = ctx.slotFor("treb_att");
_s23 = ctx.slotFor("q26");
_s24 = ctx.slotFor("q27");
_s25 = ctx.slotFor("maxp");
_s26 = ctx.slotFor("peakx");
_s27 = ctx.slotFor("k1");
_s28 = ctx.slotFor("p1");
_s29 = ctx.slotFor("p2");
_s30 = ctx.slotFor("rott");
_s31 = ctx.slotFor("q1");
_s32 = ctx.slotFor("q2");
_s33 = ctx.slotFor("q3");
_s34 = ctx.slotFor("q4");
_s35 = ctx.slotFor("trig");
_s36 = ctx.slotFor("dir");
_s37 = ctx.slotFor("dir_");
_s38 = ctx.slotFor("dir__");
_s39 = ctx.slotFor("q5");
_s40 = ctx.slotFor("q6");
_s41 = ctx.slotFor("speed");
_s42 = ctx.slotFor("speed_");
_s43 = ctx.slotFor("movx");
_s44 = ctx.slotFor("movy");
_s45 = ctx.slotFor("q7");
_s46 = ctx.slotFor("q8");
_s47 = ctx.slotFor("tilt");
_s48 = ctx.slotFor("tilt_");
_s49 = ctx.slotFor("monitor");
_s50 = ctx.slotFor("q9");
_s51 = ctx.slotFor("q10");
_s52 = ctx.slotFor("q12");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
float _t8;
float _t9;
float _t10;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.pow(0.8f, ((_t0 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.pow(0.95f, ((_t1 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.pow(0.995f, ((_t2 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.max((Math.max((ctx.values[_s4]), (ctx.values[_s5]))), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * ((ctx.values[_s2])))) + ((((ctx.values[_s7])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s7])) > (((((0.2f) + ((ctx.values[_s8])))) + ((ctx.values[_s9]))))) ? 1f : 0f)) * (((((ctx.values[_s10])) > ((((ctx.values[_s11])) + (0.2f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s12])) * ((ctx.values[_s10])))) + (((((1.0f) - ((ctx.values[_s12])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s12])) * ((ctx.values[_s7])))) + (((((((1.0f) - ((ctx.values[_s12])))) * ((ctx.values[_s9])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t3 = (16.0f)) != 0f ? ((((ctx.values[_s13])) + ((ctx.values[_s12])))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t4 = (2.0f)) != 0f ? ((((ctx.values[_s14])) + ((((ctx.values[_s12])) * (((EelRuntime.nz((ctx.values[_s13]))) ? 0f : 1f)))))) % _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) + ((ctx.values[_s21])))) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s13])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((ctx.values[_s17])) > (((1.5f) * ((ctx.values[_s25]))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.max((ctx.values[_s25]), (ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s12])) * ((((((_t5 = (3.0f)) != 0f ? ((ctx.values[_s13])) % _t5 : 0f)) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s27])) * ((((ctx.values[_s28])) + (1.0f))))) + (((((1.0f) - ((ctx.values[_s27])))) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((ctx.values[_s1])) * ((ctx.values[_s29])))) + (((((1.0f) - ((ctx.values[_s1])))) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t6 = (4.0f)) != 0f ? ((((ctx.values[_s29])) * (3.1416f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((float) Math.cos((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((float) Math.sin((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (-((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s19])) * (((EelRuntime.nz(((_t7 = (4.0f)) != 0f ? ((ctx.values[_s13])) % _t7 : 0f))) ? 0f : 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((ctx.values[_s36])) + (((_t8 = (2.0f)) != 0f ? ((((((ctx.values[_s35])) * ((ctx.values[_s23])))) * (((((_t9 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t9 : 0f)) - (0.5f))))) / _t8 : 0f)))) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (((((ctx.values[_s37])) * ((ctx.values[_s2])))) + ((((ctx.values[_s36])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((ctx.values[_s38])) * ((ctx.values[_s2])))) + ((((ctx.values[_s37])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((float) Math.cos((ctx.values[_s38]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((float) Math.sin((ctx.values[_s38]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((((ctx.values[_s41])) * (((EelRuntime.nz((ctx.values[_s35]))) ? 0f : 1f)))) + (((_t10 = ((ctx.values[_s0]))) != 0f ? ((((((ctx.values[_s35])) * ((ctx.values[_s23])))) * (5.0f))) / _t10 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (((((ctx.values[_s42])) * ((ctx.values[_s2])))) + ((((ctx.values[_s41])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (((ctx.values[_s43])) + ((((ctx.values[_s42])) * ((ctx.values[_s40]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (((ctx.values[_s44])) + ((((ctx.values[_s42])) * ((ctx.values[_s39]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", (ctx.values[_s43]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s46, "=", (ctx.values[_s44]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s47, "=", (((ctx.values[_s36])) - ((ctx.values[_s38]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s48, "=", (((((ctx.values[_s2])) * ((ctx.values[_s48])))) + (((((1.0f) - ((ctx.values[_s2])))) * ((ctx.values[_s47]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s49, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s50, "=", ((float) Math.cos((((ctx.values[_s48])) * ((ctx.values[_s42]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s51, "=", ((float) Math.sin((((ctx.values[_s48])) * ((ctx.values[_s42]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s52, "=", (ctx.values[_s10]))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.3f)));
}
}
}
