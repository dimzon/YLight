package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen060 {
private AvsGen060() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Neon Coaster.avs|F3|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Neon Coaster.avs|F3|3", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("ooz");
_s3 = ctx.slotFor("oz");
_s4 = ctx.slotFor("oox");
_s5 = ctx.slotFor("ox");
_s6 = ctx.slotFor("ooy");
_s7 = ctx.slotFor("oy");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("ry");
_s10 = ctx.slotFor("rrz");
_s11 = ctx.slotFor("mf");
_s12 = ctx.slotFor("rz");
_s13 = ctx.slotFor("t");
_s14 = ctx.slotFor("n");
_s15 = ctx.slotFor("cx");
_s16 = ctx.slotFor("sx");
_s17 = ctx.slotFor("cy");
_s18 = ctx.slotFor("sy");
_s19 = ctx.slotFor("cz");
_s20 = ctx.slotFor("sz");
_s21 = ctx.slotFor("pc");
_s22 = ctx.slotFor("hi");
_s23 = ctx.slotFor("hu");
_s24 = ctx.slotFor("cr");
_s25 = ctx.slotFor("cg");
_s26 = ctx.slotFor("cb");
_s27 = ctx.slotFor("h");
_s28 = ctx.slotFor("w");
_s29 = ctx.slotFor("hp");
_s30 = ctx.slotFor("mx");
_s31 = ctx.slotFor("my");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((EelRuntime.nz(((((ctx.values[_s0])) < (5.02f)) ? 1f : 0f)) || EelRuntime.nz(((((ctx.values[_s0])) > (9.86f)) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.atan2(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s2])) - ((ctx.values[_s3])))))) + ((EelRuntime.sqr((((ctx.values[_s4])) - ((ctx.values[_s5])))))))))), (((ctx.values[_s6])) - ((ctx.values[_s7])))))) - (1.57f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s1])) != 0f ? (((((float) Math.atan2((((ctx.values[_s2])) - ((ctx.values[_s3]))), (((ctx.values[_s4])) - ((ctx.values[_s5])))))) - (1.57f))) : ((((-(1.57f))) * ((EelRuntime.sgn((((ctx.values[_s4])) - ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s10])) + (((((1.0f) - ((ctx.values[_s1])))) * (((1.57f) + (((((((1.57f) * ((EelRuntime.sgn((((ctx.values[_s4])) - ((ctx.values[_s5])))))))) * (((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s11])) % _t0 : 0f)) != 0f ? (1.0f) : ((-(1.0f))))))) * (((((((ctx.values[_s11])) < (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((_t1 = ((ctx.values[_s14]))) != 0f ? (1.0f) / _t1 : 0f)) * (((((((ctx.values[_s11])) < (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s13])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s13])) + (1.0f))) : (((((((ctx.values[_s13])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s13])) - (1.0f))) : ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s13])) * (31.82f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.cos((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.sin((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.cos((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.sin((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((float) Math.sin((ctx.values[_s23])))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((float) Math.sin((((ctx.values[_s23])) + (2.09f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((float) Math.sin((((ctx.values[_s23])) + (4.18f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t2 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s28])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + (((0.005f) * ((ctx.values[_s11]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("oox");
_s6 = ctx.slotFor("ooy");
_s7 = ctx.slotFor("ooz");
_s8 = ctx.slotFor("rrz");
_s9 = ctx.slotFor("mf");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 480.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (4.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.0f))) * (200.0f))) % _t0 : 0f))));
}
}
}
