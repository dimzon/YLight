package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen038 {
private AvsGen038() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/el-vis - spindle.avs|F3|1", new P0());
m.put("Community Picks/el-vis - spindle.avs|F3|2", new P1());
m.put("Community Picks/el-vis - spindle.avs|F3|3", new P2());
m.put("Community Picks/el-vis - spindle.avs|F4|0", new P3());
m.put("Community Picks/el-vis - spindle.avs|F4|1", new P4());
m.put("Community Picks/el-vis - spindle.avs|F4|3", new P5());
m.put("Community Picks/el-vis - spindle.avs|F5|0", new P6());
m.put("Community Picks/el-vis - spindle.avs|F5|1", new P7());
m.put("Community Picks/el-vis - spindle.avs|F5|2", new P8());
m.put("Community Picks/el-vis - spindle.avs|F5|3", new P9());
m.put("Community Picks/el-vis - spindle.avs|F6|0", new P10());
m.put("Community Picks/el-vis - spindle.avs|F6|1", new P11());
m.put("Community Picks/el-vis - spindle.avs|F6|2", new P12());
m.put("Community Picks/el-vis - spindle.avs|F6|3", new P13());
m.put("Community Picks/el-vis - spindle.avs|F7|0", new P14());
m.put("Community Picks/el-vis - spindle.avs|F7|1", new P15());
m.put("Community Picks/el-vis - spindle.avs|F7|2", new P16());
m.put("Community Picks/el-vis - spindle.avs|F7|3", new P17());
m.put("Community Picks/el-vis - spindle.avs|F8|0", new P18());
m.put("Community Picks/el-vis - spindle.avs|F8|1", new P19());
m.put("Community Picks/el-vis - spindle.avs|F8|2", new P20());
m.put("Community Picks/el-vis - spindle.avs|F8|3", new P21());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("fz");
_s3 = ctx.slotFor("bmz");
_s4 = ctx.slotFor("mz");
_s5 = ctx.slotFor("rtx");
_s6 = ctx.slotFor("rrx");
_s7 = ctx.slotFor("frx");
_s8 = ctx.slotFor("bfrx");
_s9 = ctx.slotFor("rx");
_s10 = ctx.slotFor("frz");
_s11 = ctx.slotFor("bfrz");
_s12 = ctx.slotFor("rz");
_s13 = ctx.slotFor("rdx");
_s14 = ctx.slotFor("ry");
_s15 = ctx.slotFor("rdy");
_s16 = ctx.slotFor("rdz");
_s17 = ctx.slotFor("p3");
_s18 = ctx.slotFor("xs");
_s19 = ctx.slotFor("ys");
_s20 = ctx.slotFor("zs");
_s21 = ctx.slotFor("xc");
_s22 = ctx.slotFor("yc");
_s23 = ctx.slotFor("zc");
_s24 = ctx.slotFor("mx");
_s25 = ctx.slotFor("my");
_s26 = ctx.slotFor("dst");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignMega(ctx, ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f), 11.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.8f) + (((0.4f) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) == ((ctx.values[_s6]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : ((((ctx.values[_s5])) + (9.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((40.0f) * (((float) Math.sin((ctx.values[_s7])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((40.0f) * (((float) Math.sin((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.sin(((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s9])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sin(((_t2 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s14])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.sin(((_t3 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s12])) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.cos(((_t4 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s9])) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.cos(((_t5 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s14])) / _t5 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.cos(((_t6 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s12])) / _t6 : 0f))))));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s18]), 1.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s19]), 2.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s20]), 3.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s21]), 4.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s22]), 5.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s23]), 6.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s24]), 7.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s25]), 8.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s4]), 9.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s26]), 10.0f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
_s1 = ctx.slotFor("rrx");
_s2 = ctx.slotFor("bfrz");
_s3 = ctx.slotFor("bfrx");
_s4 = ctx.slotFor("bmz");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (20.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) + (180.0f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (300.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (300.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
}
}
public static final class P2 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("mx");
_s2 = ctx.slotFor("my");
_s3 = ctx.slotFor("mz");
_s4 = ctx.slotFor("dst");
_s5 = ctx.slotFor("rx");
_s6 = ctx.slotFor("ry");
_s7 = ctx.slotFor("rz");
_s8 = ctx.slotFor("rdx");
_s9 = ctx.slotFor("rdy");
_s10 = ctx.slotFor("rdz");
_s11 = ctx.slotFor("p");
_s12 = ctx.slotFor("p2");
_s13 = ctx.slotFor("p3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((2.0f) * ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t0 = ((ctx.values[_s11]))) != 0f ? (180.0f) / _t0 : 0f))));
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
_s0 = ctx.slotFor("vt");
_s1 = ctx.slotFor("vd");
_s2 = ctx.slotFor("pt");
_s3 = ctx.slotFor("fct");
_s4 = ctx.slotFor("b");
_s5 = ctx.slotFor("i");
_s6 = ctx.slotFor("init");
_s7 = ctx.slotFor("$PI");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("fr");
_s10 = ctx.slotFor("rad");
_s11 = ctx.slotFor("x1");
_s12 = ctx.slotFor("y1");
_s13 = ctx.slotFor("z1");
_s14 = ctx.slotFor("xc");
_s15 = ctx.slotFor("xs");
_s16 = ctx.slotFor("y2");
_s17 = ctx.slotFor("z2");
_s18 = ctx.slotFor("ys");
_s19 = ctx.slotFor("yc");
_s20 = ctx.slotFor("x2");
_s21 = ctx.slotFor("z3");
_s22 = ctx.slotFor("zc");
_s23 = ctx.slotFor("zs");
_s24 = ctx.slotFor("x3");
_s25 = ctx.slotFor("y3");
_s26 = ctx.slotFor("mx");
_s27 = ctx.slotFor("x4");
_s28 = ctx.slotFor("my");
_s29 = ctx.slotFor("y4");
_s30 = ctx.slotFor("mz");
_s31 = ctx.slotFor("z4");
_s32 = ctx.slotFor("linesize");
_s33 = ctx.slotFor("dst");
_s34 = ctx.slotFor("div");
_s35 = ctx.slotFor("x");
_s36 = ctx.slotFor("y");
_s37 = ctx.slotFor("col");
_s38 = ctx.slotFor("red");
_s39 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignMega(ctx, ((((EelRuntime.nz(((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)) || EelRuntime.nz((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (((_t0 = (5.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s5]), 0.1f))) - ((EelRuntime.megaGet(ctx, (ctx.values[_s0])))))) / _t0 : 0f)) : ((((ctx.values[_s6])) * ((EelRuntime.megaGet(ctx, (ctx.values[_s1]))))))), (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignMega(ctx, (((((ctx.values[_s6])) * ((EelRuntime.megaGet(ctx, (ctx.values[_s0])))))) + ((((ctx.values[_s6])) * ((EelRuntime.megaGet(ctx, (ctx.values[_s1]))))))), (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((0.4f) + (((0.4f) * ((EelRuntime.megaGet(ctx, (ctx.values[_s0])))))))) * (((float) Math.pow(((float) Math.sin((((ctx.values[_s5])) * ((ctx.values[_s7]))))), 0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((((ctx.values[_s5])) * ((ctx.values[_s7])))) * (200.0f))) + ((((ctx.values[_s5])) * ((ctx.values[_s7])))))) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) * (((float) Math.cos((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((1.5f) * ((ctx.values[_s5])))) - (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s8])) * (((float) Math.sin((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s12])) * ((ctx.values[_s14])))) - ((((ctx.values[_s13])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s12])) * ((ctx.values[_s15])))) + ((((ctx.values[_s13])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s17])) * ((ctx.values[_s18])))) + ((((ctx.values[_s11])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s17])) * ((ctx.values[_s19])))) - ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s20])) * ((ctx.values[_s22])))) - ((((ctx.values[_s16])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s16])) * ((ctx.values[_s22])))) + ((((ctx.values[_s20])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s26])) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s28])) + ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s30])) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((2.0f) - ((((ctx.values[_s21])) * (6.0f))))) + ((((ctx.values[_s8])) * (6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((1.0f) + (((_t1 = ((ctx.values[_s33]))) != 0f ? ((ctx.values[_s31])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((_t2 = ((ctx.values[_s34]))) != 0f ? ((((EelRuntime.megaGet(ctx, 11.0f))) * ((ctx.values[_s27])))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((_t3 = ((ctx.values[_s34]))) != 0f ? ((ctx.values[_s29])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((((1.0f) + (((0.1f) * ((ctx.values[_s2])))))) * (((1.0f) - (((0.5f) * ((ctx.values[_s21])))))))) * ((ctx.values[_s8])))) * (((1.0f) + (((0.25f) * ((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((ctx.values[_s37])) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((ctx.values[_s37])) * ((ctx.values[_s37]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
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
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("vt");
_s2 = ctx.slotFor("vd");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("fct");
_s5 = ctx.slotFor("xs");
_s6 = ctx.slotFor("ys");
_s7 = ctx.slotFor("zs");
_s8 = ctx.slotFor("xc");
_s9 = ctx.slotFor("yc");
_s10 = ctx.slotFor("zc");
_s11 = ctx.slotFor("mx");
_s12 = ctx.slotFor("my");
_s13 = ctx.slotFor("mz");
_s14 = ctx.slotFor("dst");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 4000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 6000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s4])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (EelRuntime.megaGet(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (EelRuntime.megaGet(ctx, 5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (EelRuntime.megaGet(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.megaGet(ctx, 7.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (EelRuntime.megaGet(ctx, 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (EelRuntime.megaGet(ctx, 9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dst");
_s2 = ctx.slotFor("init");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 4000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P6 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pt");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("$PI");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("z1");
_s9 = ctx.slotFor("xc");
_s10 = ctx.slotFor("xs");
_s11 = ctx.slotFor("y2");
_s12 = ctx.slotFor("z2");
_s13 = ctx.slotFor("ys");
_s14 = ctx.slotFor("yc");
_s15 = ctx.slotFor("x2");
_s16 = ctx.slotFor("z3");
_s17 = ctx.slotFor("zc");
_s18 = ctx.slotFor("zs");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("mx");
_s22 = ctx.slotFor("x4");
_s23 = ctx.slotFor("my");
_s24 = ctx.slotFor("y4");
_s25 = ctx.slotFor("mz");
_s26 = ctx.slotFor("z4");
_s27 = ctx.slotFor("linesize");
_s28 = ctx.slotFor("dst");
_s29 = ctx.slotFor("div");
_s30 = ctx.slotFor("x");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("bt");
_s33 = ctx.slotFor("col");
_s34 = ctx.slotFor("blue");
_s35 = ctx.slotFor("green");
_s36 = ctx.slotFor("init");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) - ((((ctx.values[_s8])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s7])) * ((ctx.values[_s10])))) + ((((ctx.values[_s8])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s12])) * ((ctx.values[_s13])))) + ((((ctx.values[_s5])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s12])) * ((ctx.values[_s14])))) - ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s15])) * ((ctx.values[_s17])))) - ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) + ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s23])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s25])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((4.0f) - (((6.0f) * (((((ctx.values[_s2])) > (0.5f)) ? 1f : 0f)))))) - ((((ctx.values[_s16])) * (6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) + (((_t0 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s26])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t1 = ((ctx.values[_s29]))) != 0f ? ((((EelRuntime.megaGet(ctx, 11.0f))) * ((ctx.values[_s22])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((_t2 = ((ctx.values[_s29]))) != 0f ? ((ctx.values[_s24])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((((1.0f) - (((0.5f) * ((ctx.values[_s16])))))) * ((ctx.values[_s1])))) * (((0.7f) + ((((((ctx.values[_s0])) * (0.2f))) * (((((ctx.values[_s2])) > (0.5f)) ? 1f : 0f)))))))) * ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s33]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((((ctx.values[_s33])) * ((ctx.values[_s33])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", 1.0f)));
}
}
public static final class P7 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("fy");
_s2 = ctx.slotFor("bt");
_s3 = ctx.slotFor("yp");
_s4 = ctx.slotFor("xs");
_s5 = ctx.slotFor("ys");
_s6 = ctx.slotFor("zs");
_s7 = ctx.slotFor("xc");
_s8 = ctx.slotFor("yc");
_s9 = ctx.slotFor("zc");
_s10 = ctx.slotFor("mx");
_s11 = ctx.slotFor("my");
_s12 = ctx.slotFor("mz");
_s13 = ctx.slotFor("dst");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.1f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.9f) * (((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.megaGet(ctx, 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (EelRuntime.megaGet(ctx, 5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (EelRuntime.megaGet(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (EelRuntime.megaGet(ctx, 7.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.megaGet(ctx, 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (EelRuntime.megaGet(ctx, 9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dst");
_s2 = ctx.slotFor("init");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pt");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("$PI");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("z1");
_s9 = ctx.slotFor("xc");
_s10 = ctx.slotFor("xs");
_s11 = ctx.slotFor("y2");
_s12 = ctx.slotFor("z2");
_s13 = ctx.slotFor("ys");
_s14 = ctx.slotFor("yc");
_s15 = ctx.slotFor("x2");
_s16 = ctx.slotFor("z3");
_s17 = ctx.slotFor("zc");
_s18 = ctx.slotFor("zs");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("mx");
_s22 = ctx.slotFor("x4");
_s23 = ctx.slotFor("my");
_s24 = ctx.slotFor("y4");
_s25 = ctx.slotFor("mz");
_s26 = ctx.slotFor("z4");
_s27 = ctx.slotFor("linesize");
_s28 = ctx.slotFor("dst");
_s29 = ctx.slotFor("div");
_s30 = ctx.slotFor("x");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("bt");
_s33 = ctx.slotFor("col");
_s34 = ctx.slotFor("blue");
_s35 = ctx.slotFor("green");
_s36 = ctx.slotFor("init");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) - ((((ctx.values[_s8])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s7])) * ((ctx.values[_s10])))) + ((((ctx.values[_s8])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s12])) * ((ctx.values[_s13])))) + ((((ctx.values[_s5])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s12])) * ((ctx.values[_s14])))) - ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s15])) * ((ctx.values[_s17])))) - ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) + ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s23])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s25])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((4.0f) - (((6.0f) * (((((ctx.values[_s2])) > (0.5f)) ? 1f : 0f)))))) - ((((ctx.values[_s16])) * (6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) + (((_t0 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s26])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t1 = ((ctx.values[_s29]))) != 0f ? ((((EelRuntime.megaGet(ctx, 11.0f))) * ((ctx.values[_s22])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((_t2 = ((ctx.values[_s29]))) != 0f ? ((ctx.values[_s24])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((((1.0f) - (((0.5f) * ((ctx.values[_s16])))))) * ((ctx.values[_s1])))) * (((0.7f) + ((((((ctx.values[_s0])) * (0.2f))) * (((((ctx.values[_s2])) > (0.5f)) ? 1f : 0f)))))))) * ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s33]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((((ctx.values[_s33])) * ((ctx.values[_s33])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", 1.0f)));
}
}
public static final class P11 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("fy");
_s2 = ctx.slotFor("bt");
_s3 = ctx.slotFor("$PI");
_s4 = ctx.slotFor("yp");
_s5 = ctx.slotFor("xs");
_s6 = ctx.slotFor("ys");
_s7 = ctx.slotFor("zs");
_s8 = ctx.slotFor("xc");
_s9 = ctx.slotFor("yc");
_s10 = ctx.slotFor("zc");
_s11 = ctx.slotFor("mx");
_s12 = ctx.slotFor("my");
_s13 = ctx.slotFor("mz");
_s14 = ctx.slotFor("dst");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.1f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.9f) * (((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (EelRuntime.megaGet(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (EelRuntime.megaGet(ctx, 5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (EelRuntime.megaGet(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.megaGet(ctx, 7.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (EelRuntime.megaGet(ctx, 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (EelRuntime.megaGet(ctx, 9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
_s1 = ctx.slotFor("bfy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.1f) + (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dst");
_s2 = ctx.slotFor("init");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("$PI");
_s3 = ctx.slotFor("fy");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("xc");
_s9 = ctx.slotFor("xs");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("z2");
_s12 = ctx.slotFor("ys");
_s13 = ctx.slotFor("yc");
_s14 = ctx.slotFor("x2");
_s15 = ctx.slotFor("z3");
_s16 = ctx.slotFor("zc");
_s17 = ctx.slotFor("zs");
_s18 = ctx.slotFor("x3");
_s19 = ctx.slotFor("y3");
_s20 = ctx.slotFor("mx");
_s21 = ctx.slotFor("x4");
_s22 = ctx.slotFor("my");
_s23 = ctx.slotFor("y4");
_s24 = ctx.slotFor("mz");
_s25 = ctx.slotFor("z4");
_s26 = ctx.slotFor("linesize");
_s27 = ctx.slotFor("dst");
_s28 = ctx.slotFor("div");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("y");
_s31 = ctx.slotFor("col");
_s32 = ctx.slotFor("blue");
_s33 = ctx.slotFor("green");
_s34 = ctx.slotFor("init");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.8f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (80.0f))) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((-(0.7f))) - (((0.2f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) - ((((ctx.values[_s7])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s9])))) + ((((ctx.values[_s7])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) + ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) - ((((ctx.values[_s5])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s14])) * ((ctx.values[_s16])))) - ((((ctx.values[_s10])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s20])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s22])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s24])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((3.0f) - ((((ctx.values[_s15])) * (6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((1.0f) + (((_t0 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s25])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((_t1 = ((ctx.values[_s28]))) != 0f ? ((((EelRuntime.megaGet(ctx, 11.0f))) * ((ctx.values[_s21])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((1.0f) - (((0.5f) * ((ctx.values[_s15])))))) * (0.5f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((ctx.values[_s31])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 1.0f)));
}
}
public static final class P15 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("fy");
_s2 = ctx.slotFor("bt");
_s3 = ctx.slotFor("xs");
_s4 = ctx.slotFor("ys");
_s5 = ctx.slotFor("zs");
_s6 = ctx.slotFor("xc");
_s7 = ctx.slotFor("yc");
_s8 = ctx.slotFor("zc");
_s9 = ctx.slotFor("mx");
_s10 = ctx.slotFor("my");
_s11 = ctx.slotFor("mz");
_s12 = ctx.slotFor("dst");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.1f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.megaGet(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, 5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (EelRuntime.megaGet(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (EelRuntime.megaGet(ctx, 7.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (EelRuntime.megaGet(ctx, 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.megaGet(ctx, 9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dst");
_s2 = ctx.slotFor("init");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P18 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("$PI");
_s3 = ctx.slotFor("fy");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("xc");
_s9 = ctx.slotFor("xs");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("z2");
_s12 = ctx.slotFor("ys");
_s13 = ctx.slotFor("yc");
_s14 = ctx.slotFor("x2");
_s15 = ctx.slotFor("z3");
_s16 = ctx.slotFor("zc");
_s17 = ctx.slotFor("zs");
_s18 = ctx.slotFor("x3");
_s19 = ctx.slotFor("y3");
_s20 = ctx.slotFor("mx");
_s21 = ctx.slotFor("x4");
_s22 = ctx.slotFor("my");
_s23 = ctx.slotFor("y4");
_s24 = ctx.slotFor("mz");
_s25 = ctx.slotFor("z4");
_s26 = ctx.slotFor("linesize");
_s27 = ctx.slotFor("dst");
_s28 = ctx.slotFor("div");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("y");
_s31 = ctx.slotFor("col");
_s32 = ctx.slotFor("blue");
_s33 = ctx.slotFor("green");
_s34 = ctx.slotFor("init");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.8f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (80.0f))) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.7f) + (((0.2f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) - ((((ctx.values[_s7])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s9])))) + ((((ctx.values[_s7])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) + ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) - ((((ctx.values[_s5])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s14])) * ((ctx.values[_s16])))) - ((((ctx.values[_s10])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s20])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s22])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s24])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((3.0f) - ((((ctx.values[_s15])) * (6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((1.0f) + (((_t0 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s25])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((_t1 = ((ctx.values[_s28]))) != 0f ? ((((EelRuntime.megaGet(ctx, 11.0f))) * ((ctx.values[_s21])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((1.0f) - (((0.5f) * ((ctx.values[_s15])))))) * (0.5f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((ctx.values[_s31])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 1.0f)));
}
}
public static final class P19 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("fy");
_s2 = ctx.slotFor("bt");
_s3 = ctx.slotFor("xs");
_s4 = ctx.slotFor("ys");
_s5 = ctx.slotFor("zs");
_s6 = ctx.slotFor("xc");
_s7 = ctx.slotFor("yc");
_s8 = ctx.slotFor("zc");
_s9 = ctx.slotFor("mx");
_s10 = ctx.slotFor("my");
_s11 = ctx.slotFor("mz");
_s12 = ctx.slotFor("dst");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.1f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.megaGet(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, 5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (EelRuntime.megaGet(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (EelRuntime.megaGet(ctx, 7.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (EelRuntime.megaGet(ctx, 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.megaGet(ctx, 9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dst");
_s2 = ctx.slotFor("init");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
}
