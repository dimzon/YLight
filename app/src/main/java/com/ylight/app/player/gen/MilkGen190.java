package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen190 {
private MilkGen190() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Acid Cycle Gas Giant.milk|M|init", new P0());
m.put("ORB - Acid Cycle Gas Giant.milk|M|frame", new P1());
m.put("ORB - Acid Cycle Gas Giant.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spintime");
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("vol");
_s7 = ctx.slotFor("basssum");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("stickybit");
_s10 = ctx.slotFor("volAvg");
_s11 = ctx.slotFor("sample1");
_s12 = ctx.slotFor("volAvg2");
_s13 = ctx.slotFor("sample2");
_s14 = ctx.slotFor("bit2");
_s15 = ctx.slotFor("edge");
_s16 = ctx.slotFor("diff");
_s17 = ctx.slotFor("q3");
_s18 = ctx.slotFor("difftime");
_s19 = ctx.slotFor("q2");
_s20 = ctx.slotFor("state");
_s21 = ctx.slotFor("spintime");
_s22 = ctx.slotFor("q8");
_s23 = ctx.slotFor("state2");
_s24 = ctx.slotFor("q9");
_s25 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))), 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (465.0f)) ? 1f : 0f)) != 0f ? (465.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((EelRuntime.nz(((((ctx.values[_s14])) == ((ctx.values[_s9]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - ((((((ctx.values[_s10])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((((ctx.values[_s12])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((ctx.values[_s13])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (((_t2 = ((ctx.values[_s13]))) != 0f ? ((ctx.values[_s12])) / _t2 : 0f))) != 0f ? ((ctx.values[_s7])) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t3 = (((_t4 = ((ctx.values[_s11]))) != 0f ? ((ctx.values[_s10])) / _t4 : 0f))) != 0f ? ((ctx.values[_s7])) / _t3 : 0f)) : ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s16])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) > (2000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((((ctx.values[_s16])) > (10.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((((ctx.values[_s3])) * (0.03f))) * ((((((((_t6 = (2.0f)) != 0f ? ((ctx.values[_s20])) % _t6 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + (((((ctx.values[_s16])) > (10.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s23])) > (10.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s23]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q3");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("fuzzy1");
_s7 = ctx.slotFor("fuzzy3");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("fuzzy2");
_s10 = ctx.slotFor("fuzzy4");
_s11 = ctx.slotFor("q2");
_s12 = ctx.slotFor("f1");
_s13 = ctx.slotFor("f2");
_s14 = ctx.slotFor("f3");
_s15 = ctx.slotFor("f4");
_s16 = ctx.slotFor("sum_fuzzy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.05f) - ((((ctx.values[_s0])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((2.0f) * ((ctx.values[_s1])))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s5])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((((ctx.values[_s11])) - (1.5707f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((((ctx.values[_s11])) + (1.5707f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((((ctx.values[_s11])) + (3.14f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) * (((((ctx.values[_s12])) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) * (((((ctx.values[_s13])) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) * (((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) * (((((ctx.values[_s15])) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((((((ctx.values[_s6])) * ((ctx.values[_s12])))) + ((((ctx.values[_s9])) * ((ctx.values[_s13])))))) - ((((ctx.values[_s7])) * ((ctx.values[_s14])))))) - ((((ctx.values[_s10])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.cos((ctx.values[_s16])))) * (1.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) + ((((ctx.values[_s16])) * (0.05f)))))));
}
}
}
