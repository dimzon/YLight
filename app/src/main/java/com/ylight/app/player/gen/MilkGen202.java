package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen202 {
private MilkGen202() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Magma Pool.milk|M|frame", new P0());
m.put("ORB - Magma Pool.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("q5");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("vol");
_s9 = ctx.slotFor("basssum");
_s10 = ctx.slotFor("time");
_s11 = ctx.slotFor("stickybit");
_s12 = ctx.slotFor("volAvg");
_s13 = ctx.slotFor("sample1");
_s14 = ctx.slotFor("volAvg2");
_s15 = ctx.slotFor("sample2");
_s16 = ctx.slotFor("bit2");
_s17 = ctx.slotFor("edge");
_s18 = ctx.slotFor("diff");
_s19 = ctx.slotFor("q3");
_s20 = ctx.slotFor("q6");
_s21 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.006f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.pow((((((ctx.values[_s1])) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))), 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s10])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((ctx.values[_s8])) * (((((ctx.values[_s11])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((ctx.values[_s11])) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s8])) * (((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((EelRuntime.nz(((((ctx.values[_s16])) == ((ctx.values[_s11]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((((ctx.values[_s12])) * ((ctx.values[_s17])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - ((((((ctx.values[_s14])) * ((ctx.values[_s17])))) * (((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((ctx.values[_s13])) * ((ctx.values[_s17])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) - ((((((ctx.values[_s15])) * ((ctx.values[_s17])))) * (((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s11])) == (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (((_t2 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s14])) / _t2 : 0f))) != 0f ? ((ctx.values[_s9])) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t3 = (((_t4 = ((ctx.values[_s13]))) != 0f ? ((ctx.values[_s12])) / _t4 : 0f))) != 0f ? ((ctx.values[_s9])) / _t3 : 0f)) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s10])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s18])) - (1.0f))) * (5.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
}
