package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen432 {
private MilkGen432() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/martin - silversmith.milk|M|init", new P0());
m.put("affected/martin - silversmith.milk|M|frame", new P1());
m.put("affected/martin - silversmith.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("step");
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("fps");
_s1 = ctx.slotFor("dec_med");
_s2 = ctx.slotFor("dec_slow");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("beat");
_s7 = ctx.slotFor("avg");
_s8 = ctx.slotFor("peak");
_s9 = ctx.slotFor("time");
_s10 = ctx.slotFor("t0");
_s11 = ctx.slotFor("is_beat");
_s12 = ctx.slotFor("index");
_s13 = ctx.slotFor("index2");
_s14 = ctx.slotFor("q20");
_s15 = ctx.slotFor("q21");
_s16 = ctx.slotFor("q22");
_s17 = ctx.slotFor("q23");
_s18 = ctx.slotFor("q24");
_s19 = ctx.slotFor("bass_att");
_s20 = ctx.slotFor("mid_att");
_s21 = ctx.slotFor("treb_att");
_s22 = ctx.slotFor("q26");
_s23 = ctx.slotFor("q27");
_s24 = ctx.slotFor("q28");
_s25 = ctx.slotFor("k1");
_s26 = ctx.slotFor("p1");
_s27 = ctx.slotFor("p2");
_s28 = ctx.slotFor("rott");
_s29 = ctx.slotFor("q1");
_s30 = ctx.slotFor("q2");
_s31 = ctx.slotFor("q3");
_s32 = ctx.slotFor("q4");
_s33 = ctx.slotFor("step");
_s34 = ctx.slotFor("p3");
_s35 = ctx.slotFor("q30");
_s36 = ctx.slotFor("p4");
_s37 = ctx.slotFor("q31");
_s38 = ctx.slotFor("vol");
_s39 = ctx.slotFor("q5");
_s40 = ctx.slotFor("q6");
_s41 = ctx.slotFor("q7");
_s42 = ctx.slotFor("q10");
_s43 = ctx.slotFor("zoom");
_s44 = ctx.slotFor("rot");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.pow(0.7f, ((_t0 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.pow(0.99f, ((_t1 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((Math.max((ctx.values[_s3]), (ctx.values[_s4]))), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * ((ctx.values[_s2])))) + ((((ctx.values[_s6])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s6])) > (((((0.0f) + ((ctx.values[_s7])))) + ((ctx.values[_s8]))))) ? 1f : 0f)) * (((((ctx.values[_s9])) > ((((ctx.values[_s10])) + (0.2f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s11])) * ((ctx.values[_s9])))) + (((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s11])) * ((ctx.values[_s6])))) + (((((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s8])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t2 = (16.0f)) != 0f ? ((((ctx.values[_s12])) + ((ctx.values[_s11])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t3 = (2.0f)) != 0f ? ((((ctx.values[_s13])) + ((((ctx.values[_s11])) * (((EelRuntime.nz((ctx.values[_s12]))) ? 0f : 1f)))))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s19])) + ((ctx.values[_s20])))) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s12])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s11])) * ((((((_t4 = (2.0f)) != 0f ? ((ctx.values[_s12])) % _t4 : 0f)) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s25])) * ((((ctx.values[_s26])) + (1.0f))))) + (((((1.0f) - ((ctx.values[_s25])))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s1])) * ((ctx.values[_s27])))) + (((((1.0f) - ((ctx.values[_s1])))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t5 = (8.0f)) != 0f ? ((((ctx.values[_s27])) * (3.1416f))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((float) Math.cos((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((float) Math.sin((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (-((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s29]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((ctx.values[_s33])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((ctx.values[_s34])) * ((ctx.values[_s2])))) + (((((1.0f) - ((ctx.values[_s2])))) * ((ctx.values[_s33]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s33]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((ctx.values[_s2])) * ((ctx.values[_s36])))) + (((((1.0f) - ((ctx.values[_s2])))) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (ctx.values[_s36]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((_t6 = ((ctx.values[_s38]))) != 0f ? ((ctx.values[_s19])) / _t6 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((((_t7 = ((ctx.values[_s38]))) != 0f ? ((ctx.values[_s20])) / _t7 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((((_t8 = ((ctx.values[_s38]))) != 0f ? ((ctx.values[_s21])) / _t8 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((0.3f) * ((Math.abs(((float) Math.sin(((_t9 = (5.0f)) != 0f ? ((ctx.values[_s9])) / _t9 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (-(0.001f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
}
