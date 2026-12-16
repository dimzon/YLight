package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen064 {
private AvsGen064() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.4|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.4|1", new P5());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.4|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F1.4|3", new P7());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F2|0", new P8());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F2|1", new P9());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F2|2", new P10());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F2|3", new P11());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F3|0", new P12());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F4|0", new P13());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F4|1", new P14());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F4|2", new P15());
m.put("Winamp 5 Picks/UnConeD - Reflectocube.avs|F4|3", new P16());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("hpi");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2])))))) * (1.414f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2])))))) * (1.414f)))));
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
_s1 = ctx.slotFor("hue");
_s2 = ctx.slotFor("red");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s0])))))) * (0.5f))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (2.09f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (4.18f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.2f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("hue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((EelRuntime.rand(ctx, 314.0f))) * (0.01f)))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("hpi");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (8.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.visBandAvg(ctx.wave, (((ctx.values[_s0])) * (0.5f)), 0.0f))) * (0.5f))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.visBandAvg(ctx.wave, (((((ctx.values[_s0])) * (0.5f))) + (0.5f)), 0.0f))) * (0.5f))) * ((ctx.values[_s1]))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.9f))) + (0.1f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
public static final class P9 implements Eel.Program {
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
_s1 = ctx.slotFor("hue");
_s2 = ctx.slotFor("red");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s0])))))) * (0.5f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (2.09f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (4.18f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.6f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("hue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((EelRuntime.rand(ctx, 314.0f))) * (0.01f)))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 2.0f)));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
private int _s29;
private int _s30;
private int _s31;
private int _s32;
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
_s14 = ctx.slotFor("oz");
_s15 = ctx.slotFor("wd");
_s16 = ctx.slotFor("k1");
_s17 = ctx.slotFor("oy");
_s18 = ctx.slotFor("k2");
_s19 = ctx.slotFor("ox");
_s20 = ctx.slotFor("k3");
_s21 = ctx.slotFor("k");
_s22 = ctx.slotFor("ix");
_s23 = ctx.slotFor("iy");
_s24 = ctx.slotFor("iz");
_s25 = ctx.slotFor("ol");
_s26 = ctx.slotFor("alpha");
_s27 = ctx.slotFor("cb");
_s28 = ctx.slotFor("sb");
_s29 = ctx.slotFor("ca");
_s30 = ctx.slotFor("sa");
_s31 = ctx.slotFor("cc");
_s32 = ctx.slotFor("sc");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s2])) * ((ctx.values[_s3])))) - ((((ctx.values[_s0])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s4])))) + ((((ctx.values[_s0])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s6])) * ((ctx.values[_s7])))) - (((1.0f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) + (((1.0f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s5])) * ((ctx.values[_s11])))) - ((((ctx.values[_s10])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * ((ctx.values[_s12])))) + ((((ctx.values[_s10])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((_t0 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s14])) - (((((((ctx.values[_s10])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s15])) : ((-((ctx.values[_s15])))))))) / _t0 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((_t1 = ((ctx.values[_s9]))) != 0f ? ((((ctx.values[_s17])) - (((((((ctx.values[_s9])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s15])) : ((-((ctx.values[_s15])))))))) / _t1 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((_t2 = ((ctx.values[_s13]))) != 0f ? ((((ctx.values[_s19])) - (((((((ctx.values[_s13])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s15])) : ((-((ctx.values[_s15])))))))) / _t2 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.max((Math.max((ctx.values[_s16]), (ctx.values[_s18]))), (ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((-((ctx.values[_s19])))) + ((((ctx.values[_s13])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((-((ctx.values[_s17])))) + ((((ctx.values[_s9])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((-((ctx.values[_s14])))) + ((((ctx.values[_s10])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((((((ctx.values[_s21])) == ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s23])) - ((ctx.values[_s17])))) : ((((ctx.values[_s22])) - ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs(((((((ctx.values[_s21])) == ((ctx.values[_s16]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s23])) - ((ctx.values[_s17])))) : ((((ctx.values[_s24])) - ((ctx.values[_s14]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.max((ctx.values[_s5]), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s21])) == ((-(1000.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : (((((ctx.values[_s25])) < ((((ctx.values[_s15])) * (2.0f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s26])) + ((((((ctx.values[_s26])) * (((((float) Math.cos((ctx.values[_s23])))) + (((float) Math.cos((ctx.values[_s22])))))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((ctx.values[_s21])) == ((ctx.values[_s20]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((ctx.values[_s21])) == ((ctx.values[_s18]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((ctx.values[_s21])) == ((ctx.values[_s16]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((EelRuntime.nz((ctx.values[_s26])) && EelRuntime.nz((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s13])))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((EelRuntime.nz((ctx.values[_s26])) && EelRuntime.nz((ctx.values[_s18]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s9])))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((EelRuntime.nz((ctx.values[_s26])) && EelRuntime.nz((ctx.values[_s16]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s10])))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s26])) != 0f ? ((-((ctx.values[_s22])))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s26])) != 0f ? ((-((ctx.values[_s23])))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s26])) != 0f ? ((-((ctx.values[_s24])))) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((EelRuntime.sqr((ctx.values[_s13])))) + ((EelRuntime.sqr((ctx.values[_s9])))))) + ((EelRuntime.sqr((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s24])))) + ((((ctx.values[_s9])) * ((ctx.values[_s23])))))) + ((((ctx.values[_s13])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((EelRuntime.sqr((ctx.values[_s24])))) + ((EelRuntime.sqr((ctx.values[_s23])))))) + ((EelRuntime.sqr((ctx.values[_s22])))))) - (30.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t3 = ((ctx.values[_s5]))) != 0f ? ((((ctx.values[_s6])) + (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s6])))) - ((((ctx.values[_s5])) * ((ctx.values[_s25]))))))))))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) - ((((ctx.values[_s13])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) - ((((ctx.values[_s9])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) - ((((ctx.values[_s10])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s23])) * ((ctx.values[_s27])))) - ((((ctx.values[_s24])) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s23])) * ((ctx.values[_s28])))) + ((((ctx.values[_s24])) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s22])) * ((ctx.values[_s29])))) - ((((ctx.values[_s24])) * ((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s22])) * ((ctx.values[_s30])))) + ((((ctx.values[_s24])) * ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s21])) * ((ctx.values[_s31])))) - ((((ctx.values[_s25])) * ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s21])) * ((ctx.values[_s32])))) + ((((ctx.values[_s25])) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((1.0f) - ((((ctx.values[_s0])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.asin(EelRuntime.clamp(((float) Math.sin(((float) Math.atan2((ctx.values[_s24]), (ctx.values[_s22]))))), -1f, 1f)))) * (2.546f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((-(((float) Math.atan2(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s24])))) + ((EelRuntime.sqr((ctx.values[_s22])))))))), (ctx.values[_s23])))))) * (3.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("ti");
_s2 = ctx.slotFor("pt");
_s3 = ctx.slotFor("ox");
_s4 = ctx.slotFor("oy");
_s5 = ctx.slotFor("oz");
_s6 = ctx.slotFor("ol");
_s7 = ctx.slotFor("rxo");
_s8 = ctx.slotFor("ryo");
_s9 = ctx.slotFor("ry");
_s10 = ctx.slotFor("rx");
_s11 = ctx.slotFor("rz");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("sy");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("sz");
_s18 = ctx.slotFor("bt");
_s19 = ctx.slotFor("w");
_s20 = ctx.slotFor("h");
_s21 = ctx.slotFor("af");
_s22 = ctx.slotFor("nv");
_s23 = ctx.slotFor("la");
_s24 = ctx.slotFor("x");
_s25 = ctx.slotFor("wd");
_s26 = ctx.slotFor("ca");
_s27 = ctx.slotFor("sa");
_s28 = ctx.slotFor("cb");
_s29 = ctx.slotFor("sb");
_s30 = ctx.slotFor("cc");
_s31 = ctx.slotFor("sc");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (0.16f))) + ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (0.3f))) + ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin((((ctx.values[_s2])) * (0.1231f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((ctx.values[_s2])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((((ctx.values[_s2])) * (0.0913f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.3f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((((EelRuntime.sqr((ctx.values[_s3])))) + ((EelRuntime.sqr((ctx.values[_s4])))))) + ((EelRuntime.sqr((ctx.values[_s5])))))))))) != 0f ? (2.5f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0373f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0563f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0631f))))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((float) Math.sin((((ctx.values[_s0])) * (0.0511f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.071f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0415f))))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((-(((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s5])))))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((-(((float) Math.atan2((ctx.values[_s4]), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s3])))) + ((EelRuntime.sqr((ctx.values[_s5]))))))))))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) + (0.01f))) + (((((((((float) Math.sin((((ctx.values[_s0])) * (0.053f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.117f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.0651f))))))))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.cos((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sin((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t1 = ((ctx.values[_s19]))) != 0f ? ((ctx.values[_s20])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.05f) * 0.5f)) + ((ctx.values[_s22])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (Math.max(0.0f, (Math.min(1.0f, (((((ctx.values[_s22])) - ((ctx.values[_s23])))) * (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((ctx.values[_s25])) + ((((ctx.values[_s24])) * (2.0f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((((ctx.values[_s0])) * (0.0117f))))) * (((float) Math.sin((((ctx.values[_s0])) * (0.00713f))))))) * (32.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((((ctx.values[_s0])) * (0.0061f))))) * (((float) Math.sin((((ctx.values[_s0])) * (0.0047f))))))) * (12.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((((ctx.values[_s0])) * (0.0047f))))) * (((float) Math.sin((((ctx.values[_s0])) * (0.00966f))))))) * (12.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((float) Math.sin((ctx.values[_s6]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("wd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.5f)));
}
}
public static final class P16 implements Eel.Program {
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("ry");
_s3 = ctx.slotFor("pt");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("la");
_s6 = ctx.slotFor("wd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
}
}
}
