package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen192 {
private MilkGen192() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Acid Cycle [flexi composite].milk|M|init", new P0());
m.put("ORB - Acid Cycle [flexi composite].milk|M|frame", new P1());
m.put("ORB - Acid Cycle [flexi composite].milk|M|pixel", new P3());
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
_s20 = ctx.slotFor("spintime");
_s21 = ctx.slotFor("state");
_s22 = ctx.slotFor("q8");
_s23 = ctx.slotFor("monitor");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((((((ctx.values[_s3])) * (0.03f))) * ((((((((_t6 = (2.0f)) != 0f ? ((ctx.values[_s21])) % _t6 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (((((ctx.values[_s16])) > (10.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s20]))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q3");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.05f) - (((((float) Math.sin((ctx.values[_s0])))) * (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
