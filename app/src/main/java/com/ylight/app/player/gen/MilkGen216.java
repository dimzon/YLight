package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen216 {
private MilkGen216() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Supernova Meltdown.milk|M|frame", new P0());
m.put("ORB - Supernova Meltdown.milk|M|pixel", new P2());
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
private int _s29;
private int _s30;
private int _s31;
private int _s32;
private int _s33;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("basstime2");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("mid");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("basssum");
_s9 = ctx.slotFor("time");
_s10 = ctx.slotFor("stickybit");
_s11 = ctx.slotFor("volAvg");
_s12 = ctx.slotFor("sample1");
_s13 = ctx.slotFor("volAvg2");
_s14 = ctx.slotFor("sample2");
_s15 = ctx.slotFor("bit2");
_s16 = ctx.slotFor("edge");
_s17 = ctx.slotFor("diff");
_s18 = ctx.slotFor("q3");
_s19 = ctx.slotFor("difftime");
_s20 = ctx.slotFor("q2");
_s21 = ctx.slotFor("monitor");
_s22 = ctx.slotFor("rarr");
_s23 = ctx.slotFor("decay_r");
_s24 = ctx.slotFor("decay_g");
_s25 = ctx.slotFor("decay_b");
_s26 = ctx.slotFor("xxx");
_s27 = ctx.slotFor("yyy");
_s28 = ctx.slotFor("zzz");
_s29 = ctx.slotFor("norm");
_s30 = ctx.slotFor("ZZZ");
_s31 = ctx.slotFor("q5");
_s32 = ctx.slotFor("q6");
_s33 = ctx.slotFor("q7");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (1000.0f)) ? 1f : 0f)) != 0f ? (1000.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s4])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.pow((((((ctx.values[_s1])) + ((ctx.values[_s5])))) + ((ctx.values[_s6]))), 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s9])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((ctx.values[_s7])) * (((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s7])) * (((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((EelRuntime.nz(((((ctx.values[_s15])) == ((ctx.values[_s10]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - ((((((ctx.values[_s11])) * ((ctx.values[_s16])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((ctx.values[_s13])) * ((ctx.values[_s16])))) * (((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((((ctx.values[_s12])) * ((ctx.values[_s16])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - ((((((ctx.values[_s14])) * ((ctx.values[_s16])))) * (((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (((_t2 = ((ctx.values[_s14]))) != 0f ? ((ctx.values[_s13])) / _t2 : 0f))) != 0f ? ((ctx.values[_s8])) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t3 = (((_t4 = ((ctx.values[_s12]))) != 0f ? ((ctx.values[_s11])) / _t4 : 0f))) != 0f ? ((ctx.values[_s8])) / _t3 : 0f)) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s9])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s17])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) > (2000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((Math.abs(((float) Math.cos((ctx.values[_s9])))))) * (3.14f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((0.5f) + (((0.2f) * ((Math.abs(((float) Math.sin((((ctx.values[_s17])) + ((ctx.values[_s22]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.5f) + (((0.25f) * ((Math.abs(((float) Math.cos((((ctx.values[_s17])) + ((ctx.values[_s22]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((0.5f) + (((0.3f) * ((Math.abs(((float) Math.atan((((ctx.values[_s17])) + ((ctx.values[_s22]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((((ctx.values[_s19])) * (0.89f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.sin((((ctx.values[_s19])) * (0.99f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.sin((((ctx.values[_s19])) * (0.74f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((_t6 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s26])) * ((ctx.values[_s26])))) + ((((ctx.values[_s27])) * ((ctx.values[_s27])))))) + ((((ctx.values[_s28])) * ((ctx.values[_s28])))))))))) != 0f ? (1.0f) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) * ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) * ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) * ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s30]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s28]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q3");
_s1 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) + (((0.05f) * ((ctx.values[_s0]))))))));
}
}
}
