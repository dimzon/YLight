package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen039 {
private AvsGen039() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/fUk - ice cube.avs|F3|0", new P0());
m.put("Community Picks/fUk - ice cube.avs|F3|1", new P1());
m.put("Community Picks/fUk - ice cube.avs|F3|2", new P2());
m.put("Community Picks/fUk - ice cube.avs|F3|3", new P3());
m.put("Community Picks/fUk - ice cube.avs|F5|0", new P4());
m.put("Community Picks/fUk - ice cube.avs|F5|1", new P5());
m.put("Community Picks/fUk - ice cube.avs|F5|2", new P6());
m.put("Community Picks/fUk - ice cube.avs|F5|3", new P7());
m.put("Community Picks/fUk - ice cube.avs|F7|0", new P8());
m.put("Community Picks/fUk - ice cube.avs|F7|1", new P9());
m.put("Community Picks/fUk - ice cube.avs|F7|2", new P10());
m.put("Community Picks/fUk - ice cube.avs|F7|3", new P11());
m.put("Community Picks/fUk - ice cube.avs|F9|0", new P12());
m.put("Community Picks/fUk - ice cube.avs|F9|1", new P13());
m.put("Community Picks/fUk - ice cube.avs|F9|2", new P14());
m.put("Community Picks/fUk - ice cube.avs|F9|3", new P15());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y1");
_s2 = ctx.slotFor("mx");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("cz");
_s5 = ctx.slotFor("sz");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (4.0f))) - (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s3])) * ((ctx.values[_s4])))) + ((((ctx.values[_s1])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s1])) * ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * ((ctx.values[_s5]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("ef");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("sw7");
_s5 = ctx.slotFor("sw6");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("sw9");
_s10 = ctx.slotFor("dm");
_s11 = ctx.slotFor("mx");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((_t0 = (5.0f)) != 0f ? ((Math.abs((ctx.values[_s1])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((((ctx.values[_s2])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (20.0f)) != 0f ? (((((((ctx.values[_s2])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) / _t1 : 0f)) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((_t2 = (40.0f)) != 0f ? (((((((ctx.values[_s2])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) / _t2 : 0f)) * ((((ctx.values[_s4])) + (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((((ctx.values[_s10])) * (0.458f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ef");
_s1 = ctx.slotFor("sw4");
_s2 = ctx.slotFor("sw7");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((((ctx.values[_s0])) + (11.0f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((Math.max(0.0f, ((((_t0 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.3f))))) % _t0 : 0f)) - (1.0f))))) : ((ctx.values[_s2]))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("P");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P4 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y1");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("mx");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("cz");
_s6 = ctx.slotFor("sz");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (4.0f))) - (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (5.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s4])) * ((ctx.values[_s5])))) + ((((ctx.values[_s1])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s1])) * ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))));
}
}
public static final class P5 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("ef");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("sw7");
_s5 = ctx.slotFor("sw6");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("sw9");
_s10 = ctx.slotFor("dm");
_s11 = ctx.slotFor("mx");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((_t0 = (5.0f)) != 0f ? ((Math.abs((ctx.values[_s1])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((((ctx.values[_s2])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (20.0f)) != 0f ? (((((((ctx.values[_s2])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) / _t1 : 0f)) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((_t2 = (40.0f)) != 0f ? (((((((ctx.values[_s2])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) / _t2 : 0f)) * ((((ctx.values[_s4])) + (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((((ctx.values[_s10])) * (0.458f)))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ef");
_s1 = ctx.slotFor("sw4");
_s2 = ctx.slotFor("sw7");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((((ctx.values[_s0])) + (11.0f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((Math.max(0.0f, ((((_t0 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.3f))))) % _t0 : 0f)) - (1.0f))))) : ((ctx.values[_s2]))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("P");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P8 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("nu");
_s1 = ctx.slotFor("sw");
_s2 = ctx.slotFor("sw2");
_s3 = ctx.slotFor("num");
_s4 = ctx.slotFor("si");
_s5 = ctx.slotFor("c");
_s6 = ctx.slotFor("f");
_s7 = ctx.slotFor("g");
_s8 = ctx.slotFor("k");
_s9 = ctx.slotFor("i");
_s10 = ctx.slotFor("x1");
_s11 = ctx.slotFor("y1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("zs");
_s14 = ctx.slotFor("zc");
_s15 = ctx.slotFor("x2");
_s16 = ctx.slotFor("y2");
_s17 = ctx.slotFor("ys");
_s18 = ctx.slotFor("yc");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("z2");
_s21 = ctx.slotFor("xs");
_s22 = ctx.slotFor("xc");
_s23 = ctx.slotFor("y3");
_s24 = ctx.slotFor("z3");
_s25 = ctx.slotFor("cx2");
_s26 = ctx.slotFor("sx2");
_s27 = ctx.slotFor("y4");
_s28 = ctx.slotFor("z4");
_s29 = ctx.slotFor("mz");
_s30 = ctx.slotFor("z5");
_s31 = ctx.slotFor("k1");
_s32 = ctx.slotFor("x");
_s33 = ctx.slotFor("y");
_s34 = ctx.slotFor("col");
_s35 = ctx.slotFor("rt3");
_s36 = ctx.slotFor("dst3");
_s37 = ctx.slotFor("p");
_s38 = ctx.slotFor("sw5");
_s39 = ctx.slotFor("col2");
_s40 = ctx.slotFor("t1");
_s41 = ctx.slotFor("red");
_s42 = ctx.slotFor("blue");
_s43 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (29.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? (((1.0f) - ((ctx.values[_s2])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((28.0f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) != 0f ? ((-((ctx.values[_s4])))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((EelRuntime.nz((ctx.values[_s5]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((((((ctx.values[_s5])) * (0.1f))) * ((ctx.values[_s4])))) * (((1.0f) - ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s7])) : ((-((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s8])) : ((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s9]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((-(0.65f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s10])) * ((ctx.values[_s13])))) + ((((ctx.values[_s11])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s10])) * ((ctx.values[_s14])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s15])) * ((ctx.values[_s17])))) + ((((ctx.values[_s12])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s15])) * ((ctx.values[_s18])))) - ((((ctx.values[_s12])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s16])) * ((ctx.values[_s21])))) + ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s22])))) - ((((ctx.values[_s20])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s23])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s28])) + ((ctx.values[_s29])))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((_t0 = (((1.0f) + (((_t1 = (3.0f)) != 0f ? ((ctx.values[_s30])) / _t1 : 0f))))) != 0f ? ((ctx.values[_s19])) / _t0 : 0f)) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((_t2 = (((1.0f) + (((_t3 = (3.0f)) != 0f ? ((ctx.values[_s30])) / _t3 : 0f))))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((((ctx.values[_s24])) + (1.0f))) * (((1.0f) - ((ctx.values[_s5])))))) * (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((float) Math.atan2((ctx.values[_s11]), (ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s10])) * ((ctx.values[_s10])))) + ((((ctx.values[_s11])) * ((ctx.values[_s11])))))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((((((((((((ctx.values[_s12])) + ((ctx.values[_s11])))) * ((ctx.values[_s37])))) * (((((ctx.values[_s38])) == (3.0f)) ? 1f : 0f)))) + ((((((((ctx.values[_s36])) * ((ctx.values[_s37])))) * (2.0f))) * (((((ctx.values[_s38])) == (2.0f)) ? 1f : 0f)))))) + ((((ctx.values[_s35])) * (((((ctx.values[_s38])) == (0.0f)) ? 1f : 0f)))))) + ((((((ctx.values[_s11])) * ((ctx.values[_s37])))) * (((((ctx.values[_s38])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s34])) * ((((((float) Math.sin((((ctx.values[_s39])) - ((ctx.values[_s40])))))) < (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s41]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (ctx.values[_s41]))));
}
}
public static final class P9 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("k1");
_s3 = ctx.slotFor("ef");
_s4 = ctx.slotFor("t1");
_s5 = ctx.slotFor("v");
_s6 = ctx.slotFor("cm");
_s7 = ctx.slotFor("sw6");
_s8 = ctx.slotFor("sw8");
_s9 = ctx.slotFor("mz");
_s10 = ctx.slotFor("si");
_s11 = ctx.slotFor("nu");
_s12 = ctx.slotFor("num");
_s13 = ctx.slotFor("f");
_s14 = ctx.slotFor("g");
_s15 = ctx.slotFor("t");
_s16 = ctx.slotFor("sw2");
_s17 = ctx.slotFor("p");
_s18 = ctx.slotFor("sw7");
_s19 = ctx.slotFor("rx");
_s20 = ctx.slotFor("sw3");
_s21 = ctx.slotFor("ry");
_s22 = ctx.slotFor("rz");
_s23 = ctx.slotFor("xs");
_s24 = ctx.slotFor("ys");
_s25 = ctx.slotFor("zs");
_s26 = ctx.slotFor("xc");
_s27 = ctx.slotFor("yc");
_s28 = ctx.slotFor("zc");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.max((((ctx.values[_s3])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((Math.abs((ctx.values[_s5])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s7])) * ((EelRuntime.sgn((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t1 = (20.0f)) != 0f ? (((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s17])))) / _t1 : 0f)) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (2.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.sin((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((float) Math.sin((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((float) Math.sin((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.cos((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.cos((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.cos((ctx.values[_s22]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ef");
_s1 = ctx.slotFor("sw4");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("sw8");
_s4 = ctx.slotFor("sw3");
_s5 = ctx.slotFor("sw5");
_s6 = ctx.slotFor("sw7");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((EelRuntime.sgn((ctx.values[_s2])))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) != 0f ? (((_t0 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.3f))))) % _t0 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((((ctx.values[_s0])) + (11.0f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.4f))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) != 0f ? (((((_t2 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.2f))))) % _t2 : 0f)) + (1.0f))) : ((ctx.values[_s6]))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("p2");
_s3 = ctx.slotFor("cx2");
_s4 = ctx.slotFor("sx2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.1415927f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 392.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos(((_t1 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin(((_t2 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t2 : 0f))))));
}
}
public static final class P12 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("nu");
_s1 = ctx.slotFor("sw");
_s2 = ctx.slotFor("sw2");
_s3 = ctx.slotFor("num");
_s4 = ctx.slotFor("si");
_s5 = ctx.slotFor("c");
_s6 = ctx.slotFor("f");
_s7 = ctx.slotFor("g");
_s8 = ctx.slotFor("k");
_s9 = ctx.slotFor("i");
_s10 = ctx.slotFor("x1");
_s11 = ctx.slotFor("y1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("zs");
_s14 = ctx.slotFor("zc");
_s15 = ctx.slotFor("x2");
_s16 = ctx.slotFor("y2");
_s17 = ctx.slotFor("ys");
_s18 = ctx.slotFor("yc");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("z2");
_s21 = ctx.slotFor("xs");
_s22 = ctx.slotFor("xc");
_s23 = ctx.slotFor("y3");
_s24 = ctx.slotFor("z3");
_s25 = ctx.slotFor("cx2");
_s26 = ctx.slotFor("sx2");
_s27 = ctx.slotFor("y4");
_s28 = ctx.slotFor("z4");
_s29 = ctx.slotFor("mz");
_s30 = ctx.slotFor("z5");
_s31 = ctx.slotFor("k1");
_s32 = ctx.slotFor("x");
_s33 = ctx.slotFor("y");
_s34 = ctx.slotFor("col");
_s35 = ctx.slotFor("rt3");
_s36 = ctx.slotFor("dst3");
_s37 = ctx.slotFor("p");
_s38 = ctx.slotFor("sw5");
_s39 = ctx.slotFor("col2");
_s40 = ctx.slotFor("t1");
_s41 = ctx.slotFor("red");
_s42 = ctx.slotFor("blue");
_s43 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (29.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? (((1.0f) - ((ctx.values[_s2])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((28.0f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) != 0f ? ((-((ctx.values[_s4])))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((EelRuntime.nz((ctx.values[_s5]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((((((ctx.values[_s5])) * (0.1f))) * ((ctx.values[_s4])))) * (((1.0f) - ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s7])) : ((-((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s8])) : ((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s9]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((-(0.65f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s10])) * ((ctx.values[_s13])))) + ((((ctx.values[_s11])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s10])) * ((ctx.values[_s14])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s15])) * ((ctx.values[_s17])))) + ((((ctx.values[_s12])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s15])) * ((ctx.values[_s18])))) - ((((ctx.values[_s12])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s16])) * ((ctx.values[_s21])))) + ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s22])))) - ((((ctx.values[_s20])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s23])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s28])) + ((ctx.values[_s29])))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((_t0 = (((1.0f) + (((_t1 = (3.0f)) != 0f ? ((ctx.values[_s30])) / _t1 : 0f))))) != 0f ? ((ctx.values[_s19])) / _t0 : 0f)) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((_t2 = (((1.0f) + (((_t3 = (3.0f)) != 0f ? ((ctx.values[_s30])) / _t3 : 0f))))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((((ctx.values[_s24])) + (1.0f))) * (((1.0f) - ((ctx.values[_s5])))))) * (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((float) Math.atan2((ctx.values[_s11]), (ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s10])) * ((ctx.values[_s10])))) + ((((ctx.values[_s11])) * ((ctx.values[_s11])))))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((((((((((((ctx.values[_s12])) + ((ctx.values[_s11])))) * ((ctx.values[_s37])))) * (((((ctx.values[_s38])) == (3.0f)) ? 1f : 0f)))) + ((((((((ctx.values[_s36])) * ((ctx.values[_s37])))) * (2.0f))) * (((((ctx.values[_s38])) == (2.0f)) ? 1f : 0f)))))) + ((((ctx.values[_s35])) * (((((ctx.values[_s38])) == (0.0f)) ? 1f : 0f)))))) + ((((((ctx.values[_s11])) * ((ctx.values[_s37])))) * (((((ctx.values[_s38])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s34])) * ((((((float) Math.sin((((ctx.values[_s39])) - ((ctx.values[_s40])))))) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s41]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (ctx.values[_s41]))));
}
}
public static final class P13 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("k1");
_s3 = ctx.slotFor("ef");
_s4 = ctx.slotFor("t1");
_s5 = ctx.slotFor("v");
_s6 = ctx.slotFor("cm");
_s7 = ctx.slotFor("sw6");
_s8 = ctx.slotFor("sw8");
_s9 = ctx.slotFor("mz");
_s10 = ctx.slotFor("si");
_s11 = ctx.slotFor("nu");
_s12 = ctx.slotFor("num");
_s13 = ctx.slotFor("f");
_s14 = ctx.slotFor("g");
_s15 = ctx.slotFor("t");
_s16 = ctx.slotFor("sw2");
_s17 = ctx.slotFor("p");
_s18 = ctx.slotFor("sw7");
_s19 = ctx.slotFor("rx");
_s20 = ctx.slotFor("sw3");
_s21 = ctx.slotFor("ry");
_s22 = ctx.slotFor("rz");
_s23 = ctx.slotFor("xs");
_s24 = ctx.slotFor("ys");
_s25 = ctx.slotFor("zs");
_s26 = ctx.slotFor("xc");
_s27 = ctx.slotFor("yc");
_s28 = ctx.slotFor("zc");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.max((((ctx.values[_s3])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((Math.abs((ctx.values[_s5])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s7])) * ((EelRuntime.sgn((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t1 = (20.0f)) != 0f ? (((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s17])))) / _t1 : 0f)) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + ((((ctx.values[_s7])) * (((((ctx.values[_s20])) == (2.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.sin((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((float) Math.sin((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((float) Math.sin((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.cos((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.cos((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.cos((ctx.values[_s22]))))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ef");
_s1 = ctx.slotFor("sw4");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("sw8");
_s4 = ctx.slotFor("sw3");
_s5 = ctx.slotFor("sw5");
_s6 = ctx.slotFor("sw7");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((EelRuntime.sgn((ctx.values[_s2])))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) != 0f ? (((_t0 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.3f))))) % _t0 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((((ctx.values[_s0])) + (11.0f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.4f))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) != 0f ? (((((_t2 = (10.0f)) != 0f ? (((10.0f) * ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))))) * (0.2f))))) % _t2 : 0f)) + (1.0f))) : ((ctx.values[_s6]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("p2");
_s3 = ctx.slotFor("cx2");
_s4 = ctx.slotFor("sx2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.1415927f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 392.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos(((_t1 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin(((_t2 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t2 : 0f))))));
}
}
}
