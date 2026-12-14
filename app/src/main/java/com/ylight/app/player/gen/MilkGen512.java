package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen512 {
private MilkGen512() {}
public static void register(Map<String, Eel.Program> m) {
m.put("martin - no religion.milk|M|init", new P0());
m.put("martin - no religion.milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dirx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
_s14 = ctx.slotFor("index3");
_s15 = ctx.slotFor("q20");
_s16 = ctx.slotFor("q21");
_s17 = ctx.slotFor("q22");
_s18 = ctx.slotFor("q23");
_s19 = ctx.slotFor("q24");
_s20 = ctx.slotFor("q26");
_s21 = ctx.slotFor("ava");
_s22 = ctx.slotFor("k1");
_s23 = ctx.slotFor("p1");
_s24 = ctx.slotFor("p2");
_s25 = ctx.slotFor("rott");
_s26 = ctx.slotFor("q1");
_s27 = ctx.slotFor("q2");
_s28 = ctx.slotFor("q27");
_s29 = ctx.slotFor("q28");
_s30 = ctx.slotFor("mov");
_s31 = ctx.slotFor("mov_");
_s32 = ctx.slotFor("movez");
_s33 = ctx.slotFor("q30");
_s34 = ctx.slotFor("movex");
_s35 = ctx.slotFor("movey");
_s36 = ctx.slotFor("q18");
_s37 = ctx.slotFor("q19");
_s38 = ctx.slotFor("q16");
_s39 = ctx.slotFor("q15");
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
float _t11;
float _t12;
float _t13;
float _t14;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.pow(0.7f, ((_t0 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.pow(0.9f, ((_t1 = ((ctx.values[_s0]))) != 0f ? (30.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((Math.max((ctx.values[_s3]), (ctx.values[_s4]))), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * ((ctx.values[_s2])))) + ((((ctx.values[_s6])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s6])) > (((((0.2f) + ((ctx.values[_s7])))) + ((ctx.values[_s8]))))) ? 1f : 0f)) * (((((ctx.values[_s9])) > ((((ctx.values[_s10])) + (0.2f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s11])) * ((ctx.values[_s9])))) + (((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s11])) * ((ctx.values[_s6])))) + (((((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s8])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t2 = (8.0f)) != 0f ? ((((ctx.values[_s12])) + ((ctx.values[_s11])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t3 = (4.0f)) != 0f ? ((((ctx.values[_s13])) + ((((ctx.values[_s11])) * (((EelRuntime.nz((ctx.values[_s12]))) ? 0f : 1f)))))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t4 = (3.0f)) != 0f ? ((((ctx.values[_s14])) + ((((((ctx.values[_s11])) * (((EelRuntime.nz((ctx.values[_s12]))) ? 0f : 1f)))) * (((EelRuntime.nz((ctx.values[_s13]))) ? 0f : 1f)))))) % _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s21])) * ((ctx.values[_s2])))) + ((((ctx.values[_s20])) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s11])) * ((((((_t5 = (2.0f)) != 0f ? ((ctx.values[_s12])) % _t5 : 0f)) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s22])) * ((((ctx.values[_s23])) + (1.0f))))) + (((((1.0f) - ((ctx.values[_s22])))) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s1])) * ((ctx.values[_s24])))) + (((((1.0f) - ((ctx.values[_s1])))) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((_t6 = (4.0f)) != 0f ? ((((ctx.values[_s24])) * (3.1416f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.cos((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.sin((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((8.0f) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.5f) + (((_t7 = (10.0f)) != 0f ? (((float) Math.sin(((_t8 = (7.0f)) != 0f ? ((ctx.values[_s9])) / _t8 : 0f)))) / _t7 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s11])) * ((ctx.values[_s20])))) + (((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((ctx.values[_s1])) * ((ctx.values[_s31])))) + (((((1.0f) - ((ctx.values[_s1])))) * ((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s32])) + (((((_t9 = ((ctx.values[_s0]))) != 0f ? (0.1f) / _t9 : 0f)) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s32]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((ctx.values[_s34])) + (((((_t10 = ((ctx.values[_s0]))) != 0f ? (0.2f) / _t10 : 0f)) * (((float) Math.sin((ctx.values[_s25]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s35])) + (((((_t11 = ((ctx.values[_s0]))) != 0f ? (0.2f) / _t11 : 0f)) * (((float) Math.cos((ctx.values[_s25]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((_t12 = (4.0f)) != 0f ? ((((ctx.values[_s28])) + (2.0f))) / _t12 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((_t13 = (3.0f)) != 0f ? ((ctx.values[_s28])) / _t13 : 0f)) + (((_t14 = (8.0f)) != 0f ? ((ctx.values[_s9])) / _t14 : 0f))))));
}
}
}
