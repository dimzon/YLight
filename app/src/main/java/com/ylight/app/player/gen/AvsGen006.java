package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen006 {
private AvsGen006() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Duo - Hash the Planet.avs|F1.0|0", new P0());
m.put("Community Picks/Duo - Hash the Planet.avs|F1.0|1", new P1());
m.put("Community Picks/Duo - Hash the Planet.avs|F1.0|2", new P2());
m.put("Community Picks/Duo - Hash the Planet.avs|F1.0|3", new P3());
m.put("Community Picks/Duo - Hash the Planet.avs|F1.3|0", new P4());
m.put("Community Picks/Duo - Hash the Planet.avs|F1.3|1", new P5());
m.put("Community Picks/Duo - Hash the Planet.avs|F6.0|0", new P6());
m.put("Community Picks/Duo - Hash the Planet.avs|F6.0|1", new P7());
m.put("Community Picks/Duo - Hash the Planet.avs|F6.0|2", new P8());
m.put("Community Picks/Duo - Hash the Planet.avs|F6.0|3", new P9());
m.put("Community Picks/Duo - Hash the Planet.avs|F8|0", new P10());
m.put("Community Picks/Duo - Hash the Planet.avs|F8|1", new P11());
m.put("Community Picks/Duo - Hash the Planet.avs|F8|2", new P12());
m.put("Community Picks/Duo - Hash the Planet.avs|F8|3", new P13());
m.put("Community Picks/Duo - Hash the Planet.avs|F9|0", new P14());
m.put("Community Picks/Duo - Hash the Planet.avs|F9|1", new P15());
m.put("Community Picks/Duo - Hash the Planet.avs|F9|2", new P16());
m.put("Community Picks/Duo - Hash the Planet.avs|F9|3", new P17());
m.put("Community Picks/Duo - Hash the Planet.avs|F10|0", new P18());
m.put("Community Picks/Duo - Hash the Planet.avs|F10|1", new P19());
m.put("Community Picks/Duo - Hash the Planet.avs|F10|2", new P20());
m.put("Community Picks/Duo - Hash the Planet.avs|F10|3", new P21());
m.put("Community Picks/Duo - Hash the Planet.avs|F13|0", new P22());
m.put("Community Picks/Duo - Hash the Planet.avs|F13|1", new P23());
m.put("Community Picks/Duo - Hash the Planet.avs|F13|2", new P24());
m.put("Community Picks/Duo - Hash the Planet.avs|F13|3", new P25());
m.put("Community Picks/Duo - Hash the Planet.avs|F14|0", new P26());
m.put("Community Picks/Duo - Hash the Planet.avs|F14|1", new P27());
m.put("Community Picks/Duo - Hash the Planet.avs|F14|2", new P28());
m.put("Community Picks/Duo - Hash the Planet.avs|F14|3", new P29());
m.put("Community Picks/Duo - Hash the Planet.avs|F15|0", new P30());
m.put("Community Picks/Duo - Hash the Planet.avs|F15|1", new P31());
m.put("Community Picks/Duo - Hash the Planet.avs|F15|2", new P32());
m.put("Community Picks/Duo - Hash the Planet.avs|F15|3", new P33());
m.put("Community Picks/Duo - Hash the Planet.avs|F16|0", new P34());
m.put("Community Picks/Duo - Hash the Planet.avs|F16|1", new P35());
m.put("Community Picks/Duo - Hash the Planet.avs|F16|2", new P36());
m.put("Community Picks/Duo - Hash the Planet.avs|F16|3", new P37());
m.put("Community Picks/Duo - Hash the Planet.avs|F17|0", new P38());
m.put("Community Picks/Duo - Hash the Planet.avs|F17|1", new P39());
m.put("Community Picks/Duo - Hash the Planet.avs|F17|2", new P40());
m.put("Community Picks/Duo - Hash the Planet.avs|F17|3", new P41());
m.put("Community Picks/Duo - Hash the Planet.avs|F18|0", new P42());
m.put("Community Picks/Duo - Hash the Planet.avs|F18|1", new P43());
m.put("Community Picks/Duo - Hash the Planet.avs|F18|2", new P44());
m.put("Community Picks/Duo - Hash the Planet.avs|F18|3", new P45());
m.put("Community Picks/Duo - Hash the Planet.avs|F19|0", new P46());
m.put("Community Picks/Duo - Hash the Planet.avs|F19|1", new P47());
m.put("Community Picks/Duo - Hash the Planet.avs|F19|2", new P48());
m.put("Community Picks/Duo - Hash the Planet.avs|F19|3", new P49());
m.put("Community Picks/Duo - Hash the Planet.avs|F20|0", new P50());
m.put("Community Picks/Duo - Hash the Planet.avs|F20|1", new P51());
m.put("Community Picks/Duo - Hash the Planet.avs|F20|2", new P52());
m.put("Community Picks/Duo - Hash the Planet.avs|F20|3", new P53());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s3])) * (8.0f))) - (((((float) Math.sin((((((ctx.values[_s1])) * (20.0f))) - ((ctx.values[_s4])))))) * (8.0f))))) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * (200.0f))) + ((ctx.values[_s7])))))) - ((((ctx.values[_s3])) * (8.0f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s3]), 0.0f))) * (20.0f))) + (((float) Math.cos((((ctx.values[_s4])) * (0.5f)))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("sx");
_s2 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.megaGet(ctx, 2.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sf");
_s1 = ctx.slotFor("z");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.8f) + ((((ctx.values[_s0])) * (1.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s1]))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg06");
_s1 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s0]))));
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
private int _s37;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sd1");
_s1 = ctx.slotFor("px");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("pz");
_s6 = ctx.slotFor("sd2");
_s7 = ctx.slotFor("ssd1");
_s8 = ctx.slotFor("sd3");
_s9 = ctx.slotFor("i");
_s10 = ctx.slotFor("t");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("sz");
_s13 = ctx.slotFor("x1");
_s14 = ctx.slotFor("y1");
_s15 = ctx.slotFor("cx");
_s16 = ctx.slotFor("sx");
_s17 = ctx.slotFor("y2");
_s18 = ctx.slotFor("z2");
_s19 = ctx.slotFor("cy");
_s20 = ctx.slotFor("sy");
_s21 = ctx.slotFor("x3");
_s22 = ctx.slotFor("z3");
_s23 = ctx.slotFor("x");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("cv");
_s26 = ctx.slotFor("nc");
_s27 = ctx.slotFor("rp");
_s28 = ctx.slotFor("mp");
_s29 = ctx.slotFor("nm");
_s30 = ctx.slotFor("dc");
_s31 = ctx.slotFor("af");
_s32 = ctx.slotFor("v");
_s33 = ctx.slotFor("cf");
_s34 = ctx.slotFor("red");
_s35 = ctx.slotFor("green");
_s36 = ctx.slotFor("blue");
_s37 = ctx.slotFor("sf");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (262144.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) - (0.125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t1 = (65536.0f)) != 0f ? ((((((((ctx.values[_s0])) * (0.83f))) + ((((ctx.values[_s6])) * (2.29f))))) + (3491.0f))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t2 = (65536.0f)) != 0f ? ((((((((ctx.values[_s6])) * (0.89f))) + ((((ctx.values[_s8])) * (1.49f))))) + (4177.0f))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t3 = (65536.0f)) != 0f ? ((((((ctx.values[_s8])) * (1.79f))) + ((((ctx.values[_s0])) * (0.73f))))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t4 = (65536.0f)) != 0f ? ((ctx.values[_s6])) / _t4 : 0f)) + (1.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s9])) * (6.28f))) + (((((_t5 = (10.0f)) != 0f ? (((_t6 = (10.0f)) != 0f ? ((ctx.values[_s8])) % _t6 : 0f)) / _t5 : 0f)) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s1])) * ((ctx.values[_s11])))) + ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s4])) * ((ctx.values[_s11])))) - ((((ctx.values[_s1])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s14])) * ((ctx.values[_s15])))) + ((((ctx.values[_s5])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s5])) * ((ctx.values[_s15])))) - ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s13])) * ((ctx.values[_s19])))) + ((((ctx.values[_s18])) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s18])) * ((ctx.values[_s19])))) - ((((ctx.values[_s13])) * ((ctx.values[_s20])))))) + (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s22])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t7 = ((ctx.values[_s22]))) != 0f ? ((ctx.values[_s21])) / _t7 : 0f)) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((ctx.values[_s22])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t8 = ((ctx.values[_s22]))) != 0f ? ((ctx.values[_s17])) / _t8 : 0f)) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s25])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t9 = ((ctx.values[_s26]))) != 0f ? ((((ctx.values[_s27])) + (1.0f))) % _t9 : 0f)) : ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s25])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : ((((ctx.values[_s28])) + ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s27])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s25])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((EelRuntime.nz(((((((((ctx.values[_s23])) * ((ctx.values[_s23])))) + ((((ctx.values[_s24])) * ((ctx.values[_s24])))))) < (0.2f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s22])) > (2.35f)) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((((Math.abs((ctx.values[_s32])))) * (3.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : (((1.0f) - ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) * ((ctx.values[_s37]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) * ((ctx.values[_s37]))))));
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("sd1");
_s4 = ctx.slotFor("sd2");
_s5 = ctx.slotFor("sd3");
_s6 = ctx.slotFor("t");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 45239.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 6541.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 8992.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ry");
_s2 = ctx.slotFor("rx");
_s3 = ctx.slotFor("rz");
_s4 = ctx.slotFor("rxo");
_s5 = ctx.slotFor("ryo");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 300.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 1.2f)));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rx");
_s1 = ctx.slotFor("rxo");
_s2 = ctx.slotFor("ry");
_s3 = ctx.slotFor("ryo");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rzo");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("sx");
_s8 = ctx.slotFor("cy");
_s9 = ctx.slotFor("sy");
_s10 = ctx.slotFor("cz");
_s11 = ctx.slotFor("sz");
_s12 = ctx.slotFor("sf");
_s13 = ctx.slotFor("bf");
_s14 = ctx.slotFor("reg00");
_s15 = ctx.slotFor("reg01");
_s16 = ctx.slotFor("reg02");
_s17 = ctx.slotFor("reg03");
_s18 = ctx.slotFor("reg04");
_s19 = ctx.slotFor("reg05");
_s20 = ctx.slotFor("reg06");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) - ((((ctx.values[_s0])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) + ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s14, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 1, _s15, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 2, _s16, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 3, _s17, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 4, _s18, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 5, _s19, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 6, _s20, "=", (ctx.values[_s12]))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rxo");
_s1 = ctx.slotFor("ryo");
_s2 = ctx.slotFor("rzo");
_s3 = ctx.slotFor("bf");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * (0.7f))) - (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) * (0.9f))) - (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t3 : 0f)) * (0.35f))) + (0.05f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ry");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("rz");
_s3 = ctx.slotFor("rxo");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rzo");
_s6 = ctx.slotFor("t");
_s7 = ctx.slotFor("sf");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("cy");
_s11 = ctx.slotFor("sy");
_s12 = ctx.slotFor("cz");
_s13 = ctx.slotFor("sz");
_s14 = ctx.slotFor("bf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.1f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sd1");
_s1 = ctx.slotFor("sd2");
_s2 = ctx.slotFor("sd3");
_s3 = ctx.slotFor("py");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("px");
_s6 = ctx.slotFor("cz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("x1");
_s9 = ctx.slotFor("y1");
_s10 = ctx.slotFor("cx");
_s11 = ctx.slotFor("sx");
_s12 = ctx.slotFor("y2");
_s13 = ctx.slotFor("z2");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("sy");
_s16 = ctx.slotFor("x3");
_s17 = ctx.slotFor("z3");
_s18 = ctx.slotFor("dt");
_s19 = ctx.slotFor("x");
_s20 = ctx.slotFor("af");
_s21 = ctx.slotFor("y");
_s22 = ctx.slotFor("sf");
_s23 = ctx.slotFor("i");
_s24 = ctx.slotFor("col");
_s25 = ctx.slotFor("red");
_s26 = ctx.slotFor("green");
_s27 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2000.0f)) != 0f ? ((((((ctx.values[_s0])) * (411.0f))) + (911.0f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (2000.0f)) != 0f ? ((((((ctx.values[_s1])) * (1179.0f))) + (3791.0f))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (2000.0f)) != 0f ? ((((((ctx.values[_s2])) * (3273.0f))) + (6541.0f))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) - (1000.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s0])) - (1000.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s1])) - (1000.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) + ((((ctx.values[_s3])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s3])) * ((ctx.values[_s6])))) - ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s9])) * ((ctx.values[_s10])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s4])) * ((ctx.values[_s10])))) - ((((ctx.values[_s9])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s8])) * ((ctx.values[_s14])))) + ((((ctx.values[_s13])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((((ctx.values[_s13])) * ((ctx.values[_s14])))) - ((((ctx.values[_s8])) * ((ctx.values[_s15])))))) + (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s17])) > (0.001f)) ? 1f : 0f)) != 0f ? (((_t3 = ((ctx.values[_s17]))) != 0f ? (1.0f) / _t3 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s18])) != 0f ? ((((ctx.values[_s16])) * ((ctx.values[_s18])))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s18])) != 0f ? ((((((ctx.values[_s12])) * ((ctx.values[_s18])))) * ((ctx.values[_s20])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) * (((1.0f) + ((((ctx.values[_s22])) * (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (((1.0f) + ((((ctx.values[_s22])) * (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s18])) * (((((2.5f) + ((ctx.values[_s22])))) - ((((EelRuntime.visBandAvg(ctx.wave, ((((float) Math.sin((((ctx.values[_s23])) * (20.0f))))) * (20.0f)), 0.0f))) * (30.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s24]))));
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
_s0 = ctx.slotFor("reg00");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("reg01");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("reg02");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("reg03");
_s7 = ctx.slotFor("sy");
_s8 = ctx.slotFor("reg04");
_s9 = ctx.slotFor("cz");
_s10 = ctx.slotFor("reg05");
_s11 = ctx.slotFor("sz");
_s12 = ctx.slotFor("reg06");
_s13 = ctx.slotFor("sf");
_s14 = ctx.slotFor("x");
_s15 = ctx.slotFor("y");
_s16 = ctx.slotFor("h");
_s17 = ctx.slotFor("w");
_s18 = ctx.slotFor("af");
_s19 = ctx.slotFor("t");
_s20 = ctx.slotFor("ti");
_s21 = ctx.slotFor("bf");
_s22 = ctx.slotFor("bft");
_s23 = ctx.slotFor("sd1");
_s24 = ctx.slotFor("sd2");
_s25 = ctx.slotFor("sd3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t0 = ((ctx.values[_s16]))) != 0f ? ((ctx.values[_s17])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s20])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s21])) * (0.9f))) + ((((ctx.values[_s22])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 414.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 711.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", 414.0f)));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("bft");
_s2 = ctx.slotFor("sbo");
_s3 = ctx.slotFor("sbs");
_s4 = ctx.slotFor("li");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((_t0 = (10.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.wave, 0.79f, 0.0f))) * (100.0f))) % _t0 : 0f)))) != 0f ? ((ctx.values[_s2])) : (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) == (6.28f)) ? 1f : 0f)) != 0f ? (((((((_t1 = (2.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (256.0f))) % _t1 : 0f)) * (2.0f))) - (1.0f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sf");
_s1 = ctx.slotFor("pg");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("px");
_s6 = ctx.slotFor("py");
_s7 = ctx.slotFor("cz");
_s8 = ctx.slotFor("sz");
_s9 = ctx.slotFor("x1");
_s10 = ctx.slotFor("y1");
_s11 = ctx.slotFor("cx");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("y2");
_s14 = ctx.slotFor("z2");
_s15 = ctx.slotFor("cy");
_s16 = ctx.slotFor("sy");
_s17 = ctx.slotFor("x3");
_s18 = ctx.slotFor("z3");
_s19 = ctx.slotFor("x");
_s20 = ctx.slotFor("y");
_s21 = ctx.slotFor("c");
_s22 = ctx.slotFor("adc");
_s23 = ctx.slotFor("dc");
_s24 = ctx.slotFor("red");
_s25 = ctx.slotFor("green");
_s26 = ctx.slotFor("blue");
_s27 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) - ((((ctx.values[_s0])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) * (((float) Math.cos((((((((ctx.values[_s2])) * (((float) Math.PI)))) * (2.0f))) + ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) * (((float) Math.sin((((((((ctx.values[_s2])) * (((float) Math.PI)))) * (2.0f))) + ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s5])) * ((ctx.values[_s7])))) + ((((ctx.values[_s6])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s7])))) - ((((ctx.values[_s5])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s10])) * ((ctx.values[_s11])))) + ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s4])) * ((ctx.values[_s11])))) - ((((ctx.values[_s10])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s9])) * ((ctx.values[_s15])))) + ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s15])))) - ((((ctx.values[_s9])) * ((ctx.values[_s16])))))) + (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t0 = ((ctx.values[_s18]))) != 0f ? ((ctx.values[_s17])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t1 = ((ctx.values[_s18]))) != 0f ? ((ctx.values[_s13])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((((((ctx.values[_s21])) < ((((ctx.values[_s18])) - (1.9f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))) * (((float) Math.sin((((ctx.values[_s2])) * (20.0f))))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((((((Math.abs((((ctx.values[_s18])) * (0.1f))))) > (0.2f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))) * ((ctx.values[_s3])))) * (((float) Math.sin((((((((ctx.values[_s2])) * (20.0f))) - ((ctx.values[_s3])))) - ((((ctx.values[_s0])) * (8.0f))))))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) * (((0.5f) + ((((ctx.values[_s0])) * (0.7f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s20])) * (((0.5f) + ((((ctx.values[_s0])) * (0.7f))))))) * ((ctx.values[_s27]))))));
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("reg00");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("reg01");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("reg02");
_s10 = ctx.slotFor("cy");
_s11 = ctx.slotFor("reg03");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("reg04");
_s14 = ctx.slotFor("cz");
_s15 = ctx.slotFor("reg05");
_s16 = ctx.slotFor("sz");
_s17 = ctx.slotFor("reg06");
_s18 = ctx.slotFor("sf");
_s19 = ctx.slotFor("h");
_s20 = ctx.slotFor("w");
_s21 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t0 = ((ctx.values[_s19]))) != 0f ? ((ctx.values[_s20])) / _t0 : 0f))));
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
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
}
}
public static final class P21 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 80.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P22 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("nc");
_s10 = ctx.slotFor("rp");
_s11 = ctx.slotFor("py");
_s12 = ctx.slotFor("pz");
_s13 = ctx.slotFor("px");
_s14 = ctx.slotFor("cz");
_s15 = ctx.slotFor("sz");
_s16 = ctx.slotFor("x1");
_s17 = ctx.slotFor("y1");
_s18 = ctx.slotFor("cx");
_s19 = ctx.slotFor("sx");
_s20 = ctx.slotFor("y2");
_s21 = ctx.slotFor("z2");
_s22 = ctx.slotFor("cy");
_s23 = ctx.slotFor("sy");
_s24 = ctx.slotFor("x3");
_s25 = ctx.slotFor("z3");
_s26 = ctx.slotFor("x");
_s27 = ctx.slotFor("af");
_s28 = ctx.slotFor("y");
_s29 = ctx.slotFor("nm");
_s30 = ctx.slotFor("dc");
_s31 = ctx.slotFor("sf");
_s32 = ctx.slotFor("linesize");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.cos(((((_t0 = ((ctx.values[_s9]))) != 0f ? ((ctx.values[_s10])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin(((((_t1 = ((ctx.values[_s9]))) != 0f ? ((ctx.values[_s10])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s13])) * ((ctx.values[_s14])))) + ((((ctx.values[_s11])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s11])) * ((ctx.values[_s14])))) - ((((ctx.values[_s13])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s17])) * ((ctx.values[_s18])))) + ((((ctx.values[_s12])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s12])) * ((ctx.values[_s18])))) - ((((ctx.values[_s17])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s22])))) + ((((ctx.values[_s21])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((ctx.values[_s21])) * ((ctx.values[_s22])))) - ((((ctx.values[_s16])) * ((ctx.values[_s23])))))) + (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s25])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s25]))) != 0f ? ((ctx.values[_s24])) / _t2 : 0f)) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s25])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s25]))) != 0f ? ((ctx.values[_s20])) / _t3 : 0f)) * ((ctx.values[_s27])))) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s9]))) != 0f ? ((((ctx.values[_s10])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((ctx.values[_s25])) > (2.2f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s30])) != 0f ? (0.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s31])) * (2.0f)))));
}
}
public static final class P23 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("reg00");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("reg01");
_s6 = ctx.slotFor("sx");
_s7 = ctx.slotFor("reg02");
_s8 = ctx.slotFor("cy");
_s9 = ctx.slotFor("reg03");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("reg04");
_s12 = ctx.slotFor("cz");
_s13 = ctx.slotFor("reg05");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("reg06");
_s16 = ctx.slotFor("sf");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t0 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t0 : 0f))));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
}
}
public static final class P25 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P26 implements Eel.Program {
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
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("cg");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("cb");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("cv");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("nc");
_s9 = ctx.slotFor("rp");
_s10 = ctx.slotFor("px");
_s11 = ctx.slotFor("py");
_s12 = ctx.slotFor("pz");
_s13 = ctx.slotFor("mp");
_s14 = ctx.slotFor("y0");
_s15 = ctx.slotFor("z0");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("sz");
_s18 = ctx.slotFor("x1");
_s19 = ctx.slotFor("y1");
_s20 = ctx.slotFor("cx");
_s21 = ctx.slotFor("sx");
_s22 = ctx.slotFor("y2");
_s23 = ctx.slotFor("z2");
_s24 = ctx.slotFor("cy");
_s25 = ctx.slotFor("sy");
_s26 = ctx.slotFor("x3");
_s27 = ctx.slotFor("z3");
_s28 = ctx.slotFor("x");
_s29 = ctx.slotFor("af");
_s30 = ctx.slotFor("y");
_s31 = ctx.slotFor("nm");
_s32 = ctx.slotFor("dc");
_s33 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.0f) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.cos(((((_t0 = ((ctx.values[_s8]))) != 0f ? ((ctx.values[_s9])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin(((((_t1 = ((ctx.values[_s8]))) != 0f ? ((ctx.values[_s9])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s11])) * (((float) Math.cos((((ctx.values[_s13])) * (3.14f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s11])) * (((float) Math.sin((((ctx.values[_s13])) * (3.14f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s14])) * ((ctx.values[_s16])))) - ((((ctx.values[_s10])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s19])) * ((ctx.values[_s20])))) + ((((ctx.values[_s15])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s15])) * ((ctx.values[_s20])))) - ((((ctx.values[_s19])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s18])) * ((ctx.values[_s24])))) + ((((ctx.values[_s23])) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((((ctx.values[_s23])) * ((ctx.values[_s24])))) - ((((ctx.values[_s18])) * ((ctx.values[_s25])))))) + (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s27])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s26])) / _t2 : 0f)) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s27])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s22])) / _t3 : 0f)) * ((ctx.values[_s29])))) : ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s8]))) != 0f ? ((((ctx.values[_s9])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s13])) : ((((ctx.values[_s13])) + ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s6])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((ctx.values[_s27])) > (2.2f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s32])) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s32])) != 0f ? (0.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s32])) != 0f ? (0.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) * ((ctx.values[_s33]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) * ((ctx.values[_s33]))))));
}
}
public static final class P27 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("cr");
_s4 = ctx.slotFor("cg");
_s5 = ctx.slotFor("cb");
_s6 = ctx.slotFor("reg00");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("reg01");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("reg02");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("reg03");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("reg04");
_s15 = ctx.slotFor("cz");
_s16 = ctx.slotFor("reg05");
_s17 = ctx.slotFor("sz");
_s18 = ctx.slotFor("reg06");
_s19 = ctx.slotFor("sf");
_s20 = ctx.slotFor("h");
_s21 = ctx.slotFor("w");
_s22 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = ((ctx.values[_s20]))) != 0f ? ((ctx.values[_s21])) / _t0 : 0f))));
}
}
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
}
}
public static final class P29 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P30 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("af");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("sf");
_s5 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.cos((((ctx.values[_s0])) * (6.28f))))) * (0.44f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (6.28f))))) * (0.44f))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s1])) * ((ctx.values[_s1])))) + ((((ctx.values[_s3])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignMega(ctx, (ctx.values[_s5]), 1.0f)));
}
}
public static final class P31 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg06");
_s1 = ctx.slotFor("sf");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("w");
_s4 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
}
}
public static final class P32 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
}
}
public static final class P33 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 40.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.2f)));
}
}
public static final class P34 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("cs");
_s10 = ctx.slotFor("nc");
_s11 = ctx.slotFor("rp");
_s12 = ctx.slotFor("fc");
_s13 = ctx.slotFor("px");
_s14 = ctx.slotFor("py");
_s15 = ctx.slotFor("fs");
_s16 = ctx.slotFor("pz");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x1");
_s20 = ctx.slotFor("y1");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("y2");
_s24 = ctx.slotFor("z2");
_s25 = ctx.slotFor("cy");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("x3");
_s28 = ctx.slotFor("z3");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("af");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("nm");
_s33 = ctx.slotFor("c");
_s34 = ctx.slotFor("dc");
_s35 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.4f) + ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s6]), 0.0f))) * (0.075f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * (((((float) Math.cos(((((_t0 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) - ((((ctx.values[_s12])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * (((((float) Math.sin(((((_t1 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) + (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) * (1.57f))))))) + ((((ctx.values[_s15])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s13])) * ((ctx.values[_s17])))) + ((((ctx.values[_s14])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s14])) * ((ctx.values[_s17])))) - ((((ctx.values[_s13])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) * ((ctx.values[_s21])))) + ((((ctx.values[_s16])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s21])))) - ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s19])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s19])) * ((ctx.values[_s26])))))) + (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f)) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t3 : 0f)) * ((ctx.values[_s30])))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((-(((((((ctx.values[_s33])) > ((((ctx.values[_s28])) - (5.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))))) + ((((ctx.values[_s28])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s29])) * ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) * ((ctx.values[_s35]))))));
}
}
public static final class P35 implements Eel.Program {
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("fc");
_s6 = ctx.slotFor("fs");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P36 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
}
}
public static final class P37 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P38 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("cs");
_s10 = ctx.slotFor("nc");
_s11 = ctx.slotFor("rp");
_s12 = ctx.slotFor("fs");
_s13 = ctx.slotFor("px");
_s14 = ctx.slotFor("py");
_s15 = ctx.slotFor("fc");
_s16 = ctx.slotFor("pz");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x1");
_s20 = ctx.slotFor("y1");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("y2");
_s24 = ctx.slotFor("z2");
_s25 = ctx.slotFor("cy");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("x3");
_s28 = ctx.slotFor("z3");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("af");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("nm");
_s33 = ctx.slotFor("c");
_s34 = ctx.slotFor("dc");
_s35 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.2f) + ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s6]), 0.0f))) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * (((((float) Math.cos(((((_t0 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) - ((((ctx.values[_s12])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * (((((float) Math.sin(((((_t1 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) + (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) * (1.57f))))))) + ((((ctx.values[_s15])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s13])) * ((ctx.values[_s17])))) + ((((ctx.values[_s14])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s14])) * ((ctx.values[_s17])))) - ((((ctx.values[_s13])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) * ((ctx.values[_s21])))) + ((((ctx.values[_s16])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s21])))) - ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s19])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s19])) * ((ctx.values[_s26])))))) + (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f)) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t3 : 0f)) * ((ctx.values[_s30])))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((-(((((((ctx.values[_s33])) > ((((ctx.values[_s28])) - (5.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))))) + ((((ctx.values[_s28])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s29])) * ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) * ((ctx.values[_s35]))))));
}
}
public static final class P39 implements Eel.Program {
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("fc");
_s6 = ctx.slotFor("fs");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P40 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
}
}
public static final class P41 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P42 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("cs");
_s10 = ctx.slotFor("nc");
_s11 = ctx.slotFor("rp");
_s12 = ctx.slotFor("fs");
_s13 = ctx.slotFor("pz");
_s14 = ctx.slotFor("px");
_s15 = ctx.slotFor("fc");
_s16 = ctx.slotFor("py");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x1");
_s20 = ctx.slotFor("y1");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("y2");
_s24 = ctx.slotFor("z2");
_s25 = ctx.slotFor("cy");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("x3");
_s28 = ctx.slotFor("z3");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("af");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("nm");
_s33 = ctx.slotFor("c");
_s34 = ctx.slotFor("dc");
_s35 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.15f) + ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s6]), 0.0f))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * (((((float) Math.cos(((((_t0 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * (((((float) Math.sin(((((_t1 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) - (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) * (1.57f))))))) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s14])) * ((ctx.values[_s17])))) + ((((ctx.values[_s16])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s16])) * ((ctx.values[_s17])))) - ((((ctx.values[_s14])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) * ((ctx.values[_s21])))) + ((((ctx.values[_s13])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s13])) * ((ctx.values[_s21])))) - ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s19])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s19])) * ((ctx.values[_s26])))))) + (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f)) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t3 : 0f)) * ((ctx.values[_s30])))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((-(((((((ctx.values[_s33])) > ((((ctx.values[_s28])) - (5.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))))) + ((((ctx.values[_s28])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s29])) * ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) * ((ctx.values[_s35]))))));
}
}
public static final class P43 implements Eel.Program {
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("fc");
_s6 = ctx.slotFor("fs");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P44 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
}
}
public static final class P45 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P46 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("cs");
_s10 = ctx.slotFor("nc");
_s11 = ctx.slotFor("rp");
_s12 = ctx.slotFor("fs");
_s13 = ctx.slotFor("py");
_s14 = ctx.slotFor("pz");
_s15 = ctx.slotFor("fc");
_s16 = ctx.slotFor("px");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x1");
_s20 = ctx.slotFor("y1");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("y2");
_s24 = ctx.slotFor("z2");
_s25 = ctx.slotFor("cy");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("x3");
_s28 = ctx.slotFor("z3");
_s29 = ctx.slotFor("x");
_s30 = ctx.slotFor("af");
_s31 = ctx.slotFor("y");
_s32 = ctx.slotFor("nm");
_s33 = ctx.slotFor("c");
_s34 = ctx.slotFor("dc");
_s35 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.085f) + ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s6]), 0.0f))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * (((((float) Math.cos(((((_t0 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) + ((((ctx.values[_s12])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * (((((float) Math.sin(((((_t1 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) - (2.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) * (1.57f))))))) - ((((ctx.values[_s15])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s16])) * ((ctx.values[_s17])))) + ((((ctx.values[_s13])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s13])) * ((ctx.values[_s17])))) - ((((ctx.values[_s16])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) * ((ctx.values[_s21])))) + ((((ctx.values[_s14])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s14])) * ((ctx.values[_s21])))) - ((((ctx.values[_s20])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s19])) * ((ctx.values[_s25])))) + ((((ctx.values[_s24])) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s25])))) - ((((ctx.values[_s19])) * ((ctx.values[_s26])))))) + (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s27])) / _t2 : 0f)) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s28])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s28]))) != 0f ? ((ctx.values[_s23])) / _t3 : 0f)) * ((ctx.values[_s30])))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((-(((((((ctx.values[_s33])) > ((((ctx.values[_s28])) - (5.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))))) + ((((ctx.values[_s28])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s29])) * ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) * ((ctx.values[_s35]))))));
}
}
public static final class P47 implements Eel.Program {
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("fc");
_s6 = ctx.slotFor("fs");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P48 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
}
}
public static final class P49 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
public static final class P50 implements Eel.Program {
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
_s0 = ctx.slotFor("cr");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("green");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("cv");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("cb");
_s7 = ctx.slotFor("mp");
_s8 = ctx.slotFor("rad");
_s9 = ctx.slotFor("cs");
_s10 = ctx.slotFor("nc");
_s11 = ctx.slotFor("rp");
_s12 = ctx.slotFor("fc");
_s13 = ctx.slotFor("py");
_s14 = ctx.slotFor("fr");
_s15 = ctx.slotFor("px");
_s16 = ctx.slotFor("fs");
_s17 = ctx.slotFor("pz");
_s18 = ctx.slotFor("cz");
_s19 = ctx.slotFor("sz");
_s20 = ctx.slotFor("x1");
_s21 = ctx.slotFor("y1");
_s22 = ctx.slotFor("cx");
_s23 = ctx.slotFor("sx");
_s24 = ctx.slotFor("y2");
_s25 = ctx.slotFor("z2");
_s26 = ctx.slotFor("cy");
_s27 = ctx.slotFor("sy");
_s28 = ctx.slotFor("x3");
_s29 = ctx.slotFor("z3");
_s30 = ctx.slotFor("x");
_s31 = ctx.slotFor("af");
_s32 = ctx.slotFor("y");
_s33 = ctx.slotFor("nm");
_s34 = ctx.slotFor("c");
_s35 = ctx.slotFor("dc");
_s36 = ctx.slotFor("sf");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((11.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((((ctx.values[_s7])) * (1.57f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.1f) + ((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s6]), 0.0f))) * (0.35f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * (((((float) Math.cos(((((_t0 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s9])) * (((((float) Math.sin(((((_t1 = ((ctx.values[_s10]))) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)) * (6.28f))))) * ((ctx.values[_s8])))))) + ((Math.max(2.0f, (ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) * (1.57f))))))) - ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s15])) * ((ctx.values[_s18])))) + ((((ctx.values[_s13])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s13])) * ((ctx.values[_s18])))) - ((((ctx.values[_s15])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s21])) * ((ctx.values[_s22])))) + ((((ctx.values[_s17])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s17])) * ((ctx.values[_s22])))) - ((((ctx.values[_s21])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s20])) * ((ctx.values[_s26])))) + ((((ctx.values[_s25])) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((((ctx.values[_s25])) * ((ctx.values[_s26])))) - ((((ctx.values[_s20])) * ((ctx.values[_s27])))))) + (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s29])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t2 = ((ctx.values[_s29]))) != 0f ? ((ctx.values[_s28])) / _t2 : 0f)) : ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((((ctx.values[_s29])) > (0.1f)) ? 1f : 0f)) != 0f ? (((((_t3 = ((ctx.values[_s29]))) != 0f ? ((ctx.values[_s24])) / _t3 : 0f)) * ((ctx.values[_s31])))) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) + (1.0f))) % _t4 : 0f)) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s7])) + ((ctx.values[_s33]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((ctx.values[_s4])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (EelRuntime.megaGet(ctx, 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((-(((((((ctx.values[_s34])) > ((((ctx.values[_s29])) - (4.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))))) + ((((ctx.values[_s29])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) * ((ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s32])) * ((ctx.values[_s36]))))));
}
}
public static final class P51 implements Eel.Program {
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
_s0 = ctx.slotFor("rp");
_s1 = ctx.slotFor("mp");
_s2 = ctx.slotFor("cv");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("fc");
_s6 = ctx.slotFor("fs");
_s7 = ctx.slotFor("reg00");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("reg01");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("reg02");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("reg03");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("reg04");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("reg05");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("reg06");
_s20 = ctx.slotFor("sf");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.globals != null ? ctx.globals.regs[6] : ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((ctx.values[_s21]))) != 0f ? ((ctx.values[_s22])) / _t0 : 0f))));
}
}
public static final class P52 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
}
}
public static final class P53 implements Eel.Program {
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
_s1 = ctx.slotFor("nc");
_s2 = ctx.slotFor("nm");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rxo");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rzo");
_s9 = ctx.slotFor("sf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 261.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 25.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.019f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(0.023f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.2f)));
}
}
}
