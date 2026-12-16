package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen065 {
private AvsGen065() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F1.2|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F1.2|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F1.2|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F1.2|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F1.4.0|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F2.0.0|0", new P5());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F2.0.0|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F2.0.0|3", new P7());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F2.0.1|0", new P8());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F3|0", new P9());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F3|1", new P10());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F3|2", new P11());
m.put("Winamp 5 Picks/UnConeD - Zero-G Maze II.avs|F3|3", new P12());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("px");
_s2 = ctx.slotFor("py");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("pc");
_s6 = ctx.slotFor("cv");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, (((ctx.values[_s0])) * (0.5f)), 0.0f))) + ((((EelRuntime.rand(ctx, 2.0f))) * (0.01f))))) * (3.14f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((EelRuntime.visBandAvg(ctx.wave, (((((ctx.values[_s0])) * (0.5f))) + (0.5f)), 0.0f))) * (3.14f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((Math.abs((((ctx.values[_s1])) - ((ctx.values[_s3])))))) > ((Math.abs((((ctx.values[_s2])) - ((ctx.values[_s4]))))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s1])) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s4])) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("px");
_s2 = ctx.slotFor("py");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cv");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.1f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("hu");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("green");
_s5 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((ctx.values[_s2])))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((ctx.values[_s2])) + (2.09f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s2])) + (4.18f))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("hu");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 628.0f))) * (0.01f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
private int _s29;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("af");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("cz");
_s4 = ctx.slotFor("sz");
_s5 = ctx.slotFor("dx1");
_s6 = ctx.slotFor("dy1");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("dy2");
_s10 = ctx.slotFor("dz2");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("dx3");
_s14 = ctx.slotFor("dz3");
_s15 = ctx.slotFor("oz");
_s16 = ctx.slotFor("ozf");
_s17 = ctx.slotFor("k1");
_s18 = ctx.slotFor("oy");
_s19 = ctx.slotFor("k2");
_s20 = ctx.slotFor("ox");
_s21 = ctx.slotFor("k3");
_s22 = ctx.slotFor("iz");
_s23 = ctx.slotFor("k");
_s24 = ctx.slotFor("ix");
_s25 = ctx.slotFor("iy");
_s26 = ctx.slotFor("kw");
_s27 = ctx.slotFor("alpha");
_s28 = ctx.slotFor("d");
_s29 = ctx.slotFor("t");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) + (1.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (1.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s2])) * ((ctx.values[_s3])))) - ((((ctx.values[_s0])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s4])))) + ((((ctx.values[_s0])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s6])) * ((ctx.values[_s7])))) - (((0.9f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) + (((0.9f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s5])) * ((ctx.values[_s11])))) - ((((ctx.values[_s10])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s5])) * ((ctx.values[_s12])))) + ((((ctx.values[_s10])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t0 = ((ctx.values[_s14]))) != 0f ? ((((((ctx.values[_s15])) + ((ctx.values[_s16])))) + ((EelRuntime.sgn((ctx.values[_s14])))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s17])) < (0.0f)) ? 1f : 0f)) != 0f ? ((-(1000.0f))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s9]))) != 0f ? ((((ctx.values[_s18])) + ((EelRuntime.sgn((ctx.values[_s9])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) < (0.0f)) ? 1f : 0f)) != 0f ? ((-(1000.0f))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t2 = ((ctx.values[_s13]))) != 0f ? ((((ctx.values[_s20])) + ((EelRuntime.sgn((ctx.values[_s13])))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s21])) < (0.0f)) ? 1f : 0f)) != 0f ? ((-(1000.0f))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.max((Math.min((Math.max((ctx.values[_s17]), (ctx.values[_s19]))), (ctx.values[_s21]))), (Math.min((Math.max((ctx.values[_s19]), (ctx.values[_s21]))), (ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.min((ctx.values[_s19]), (ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((-((ctx.values[_s15])))) - ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((Math.abs((ctx.values[_s22])))) < (0.99f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((-((ctx.values[_s20])))) + ((((ctx.values[_s13])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((-((ctx.values[_s18])))) + ((((ctx.values[_s9])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((-((ctx.values[_s15])))) - ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((ctx.values[_s23])) == ((-(1000.0f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((1.0f) - ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s23])) == ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s24])) * ((EelRuntime.sgn((ctx.values[_s25])))))) : (((((((ctx.values[_s23])) == ((ctx.values[_s21]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s25])) * ((EelRuntime.sgn((ctx.values[_s24])))))) : ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s23])) == ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s22])) : (((((((ctx.values[_s23])) == ((ctx.values[_s21]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s22])) : ((((ctx.values[_s25])) * ((EelRuntime.sgn((ctx.values[_s22]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.sqrt(Math.max(0f, (((((EelRuntime.sqr((((ctx.values[_s24])) + ((ctx.values[_s20])))))) + ((EelRuntime.sqr((((ctx.values[_s25])) + ((ctx.values[_s18])))))))) + ((EelRuntime.sqr((((((ctx.values[_s22])) + ((ctx.values[_s15])))) + ((ctx.values[_s16])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s23])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((_t3 = ((ctx.values[_s28]))) != 0f ? (2.0f) / _t3 : 0f)) - (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s29])) * (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s28]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("md");
_s2 = ctx.slotFor("ct");
_s3 = ctx.slotFor("ox");
_s4 = ctx.slotFor("oy");
_s5 = ctx.slotFor("ozf");
_s6 = ctx.slotFor("dx1");
_s7 = ctx.slotFor("dy1");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("cn");
_s10 = ctx.slotFor("ozo");
_s11 = ctx.slotFor("rx");
_s12 = ctx.slotFor("ry");
_s13 = ctx.slotFor("k1");
_s14 = ctx.slotFor("sd");
_s15 = ctx.slotFor("rxo");
_s16 = ctx.slotFor("ryo");
_s17 = ctx.slotFor("rxt");
_s18 = ctx.slotFor("ryt");
_s19 = ctx.slotFor("pi");
_s20 = ctx.slotFor("rz");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("cy");
_s24 = ctx.slotFor("sy");
_s25 = ctx.slotFor("cz");
_s26 = ctx.slotFor("sz");
_s27 = ctx.slotFor("w");
_s28 = ctx.slotFor("h");
_s29 = ctx.slotFor("af");
_s30 = ctx.slotFor("bt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (3.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s0])) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (0.0914f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0411f))))))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0674f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0379f))))))) * (0.8f))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s0])) * (0.0471f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0346f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0493f))))))) * (0.8f))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s0])) * (0.0116f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0373f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0563f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0231f))))))))) * (1.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0311f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.061f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0115f))))))))) * (1.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (-((Math.max((Math.min((((((Math.abs((ctx.values[_s8])))) + (((1.0f) - ((ctx.values[_s9])))))) * (0.3f)), 0.3f)), 0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s8])) + ((ctx.values[_s10])))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s8])) < ((-(10.0f)))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s8])) + (30.0f))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((EelRuntime.nz(((((ctx.values[_s8])) > (3.0f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (3.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((EelRuntime.nz(((((Math.abs((ctx.values[_s8])))) < (0.11f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s1])) == (3.0f)) ? 1f : 0f))) ? 1f : 0f)) * ((EelRuntime.rand(ctx, 2.0f))))) * ((ctx.values[_s9])))) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((EelRuntime.nz(((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) && EelRuntime.nz(((((Math.max((Math.abs((ctx.values[_s11]))), (Math.abs((ctx.values[_s12])))))) < (0.1f)) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s1])) : (((((((ctx.values[_s2])) - ((ctx.values[_s0])))) > (((85.0f) + ((((EelRuntime.rand(ctx, 10.0f))) * (0.5f)))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s13])) != 0f ? (((((((Math.abs((ctx.values[_s11])))) < (0.1f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s14])) < (2.0f)) ? 1f : 0f)) != 0f ? (0.05f) : ((-(0.05f))))))) : ((((ctx.values[_s15])) * (((((ctx.values[_s1])) < (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s13])) != 0f ? (((((((Math.abs((ctx.values[_s12])))) < (0.1f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s14])) % _t0 : 0f)) != 0f ? (0.05f) : ((-(0.05f))))))) : ((((ctx.values[_s16])) * (((((ctx.values[_s1])) < (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s13])) != 0f ? (((0.1f) * ((((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f))))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s13])) != 0f ? (0.1f) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((Math.abs((ctx.values[_s12])))) > ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s12])) - (((((2.0f) * ((ctx.values[_s19])))) * ((EelRuntime.sgn((ctx.values[_s12])))))))) + ((ctx.values[_s16])))) : ((((ctx.values[_s12])) + ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((Math.abs((ctx.values[_s11])))) > ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s11])) - (((((2.0f) * ((ctx.values[_s19])))) * ((EelRuntime.sgn((ctx.values[_s11])))))))) + ((ctx.values[_s15])))) : ((((ctx.values[_s11])) + ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((((((((float) Math.sin((((ctx.values[_s0])) * (0.053f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.117f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0651f))))))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.cos((((ctx.values[_s11])) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.sin((((ctx.values[_s11])) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.cos((((ctx.values[_s12])) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((float) Math.sin((((ctx.values[_s12])) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((float) Math.cos((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((_t1 = ((ctx.values[_s27]))) != 0f ? ((ctx.values[_s28])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) * (0.8f))) + ((((ctx.values[_s17])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s16])) * (0.8f))) + ((((ctx.values[_s18])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((ctx.values[_s30])) - ((ctx.values[_s0])))) > (75.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rxt");
_s1 = ctx.slotFor("ryt");
_s2 = ctx.slotFor("md");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ct");
_s5 = ctx.slotFor("cn");
_s6 = ctx.slotFor("bt");
_s7 = ctx.slotFor("sd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((EelRuntime.rand(ctx, 100.0f))) * (0.01f))) * ((((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f))))) * (0.09f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((EelRuntime.rand(ctx, 100.0f))) * (0.01f))) * ((((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f))))) * (0.09f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s2])) : (((((((ctx.values[_s3])) - ((ctx.values[_s4])))) > (40.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) - ((((((EelRuntime.rand(ctx, 2.0f))) * ((EelRuntime.rand(ctx, 2.0f))))) * ((EelRuntime.rand(ctx, 2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((EelRuntime.rand(ctx, 9.0f))) != 0f ? ((ctx.values[_s7])) : ((EelRuntime.rand(ctx, 4.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rxt");
_s3 = ctx.slotFor("ryt");
_s4 = ctx.slotFor("md");
_s5 = ctx.slotFor("ozo");
_s6 = ctx.slotFor("cn");
_s7 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 100.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(0.0113f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s0])) + (77.0f)))));
}
}
}
