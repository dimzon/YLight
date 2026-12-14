package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen090 {
private AvsGen090() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F1.2|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F1.2|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F1.2|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F1.2|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F3|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F3|1", new P5());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F3|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Mercury.avs|F3|3", new P7());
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
_s0 = ctx.slotFor("red");
_s1 = ctx.slotFor("sd1");
_s2 = ctx.slotFor("sd4");
_s3 = ctx.slotFor("sd2");
_s4 = ctx.slotFor("sd3");
_s5 = ctx.slotFor("px");
_s6 = ctx.slotFor("py");
_s7 = ctx.slotFor("pz");
_s8 = ctx.slotFor("x1");
_s9 = ctx.slotFor("cz");
_s10 = ctx.slotFor("sz");
_s11 = ctx.slotFor("y1");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("y2");
_s15 = ctx.slotFor("z2");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("sy");
_s18 = ctx.slotFor("x3");
_s19 = ctx.slotFor("z3");
_s20 = ctx.slotFor("iz");
_s21 = ctx.slotFor("x");
_s22 = ctx.slotFor("af");
_s23 = ctx.slotFor("y");
_s24 = ctx.slotFor("i");
_s25 = ctx.slotFor("green");
_s26 = ctx.slotFor("blue");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (10000.0f)) != 0f ? ((((((((ctx.values[_s1])) * (41.0f))) + ((((ctx.values[_s2])) * (5.11f))))) + (7191.0f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (10000.0f)) != 0f ? ((((((ctx.values[_s3])) * (23.0f))) + (2377.0f))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (10000.0f)) != 0f ? ((((((((ctx.values[_s4])) * (17.0f))) + ((((ctx.values[_s3])) * (0.5117f))))) + (1371.0f))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t3 = (10000.0f)) != 0f ? ((((((ctx.values[_s2])) * (511.0f))) + (2314.0f))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((_t4 = (1000.0f)) != 0f ? ((ctx.values[_s1])) % _t4 : 0f)) * (0.002f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((_t5 = (1000.0f)) != 0f ? ((ctx.values[_s3])) % _t5 : 0f)) * (0.002f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((_t6 = (1000.0f)) != 0f ? ((ctx.values[_s4])) % _t6 : 0f)) * (0.002f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t7 = (((float) Math.sqrt(Math.max(0f, (((((EelRuntime.sqr((ctx.values[_s5])))) + ((EelRuntime.sqr((ctx.values[_s6])))))) + ((EelRuntime.sqr((ctx.values[_s7])))))))))) != 0f ? (1.0f) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s8])) < (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s5])) * ((ctx.values[_s9])))) + ((((ctx.values[_s6])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s9])))) - ((((ctx.values[_s5])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) + ((((ctx.values[_s7])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s7])) * ((ctx.values[_s12])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s8])) * ((ctx.values[_s16])))) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s16])))) - ((((ctx.values[_s8])) * ((ctx.values[_s17])))))) + (1.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? (((_t8 = ((ctx.values[_s19]))) != 0f ? (1.0f) / _t8 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) * ((ctx.values[_s20])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s14])) * ((ctx.values[_s20])))) * ((ctx.values[_s22])))) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * ((((((ctx.values[_s20])) * (3.0f))) - (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s24]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s0])) * (1.5f)))));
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
_s12 = ctx.slotFor("sd1");
_s13 = ctx.slotFor("sd2");
_s14 = ctx.slotFor("sd3");
_s15 = ctx.slotFor("sd4");
_s16 = ctx.slotFor("h");
_s17 = ctx.slotFor("w");
_s18 = ctx.slotFor("af");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 1213.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 4147.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 321.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 1211.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t0 = ((ctx.values[_s16]))) != 0f ? ((ctx.values[_s17])) / _t0 : 0f))));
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
_s0 = ctx.slotFor("rxo");
_s1 = ctx.slotFor("ryo");
_s2 = ctx.slotFor("rzo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((Math.min(0.03f, (Math.abs((ctx.values[_s0])))))) * ((EelRuntime.sgn((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((Math.min(0.03f, (Math.abs((ctx.values[_s1])))))) * ((EelRuntime.sgn((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((Math.min(0.02f, (Math.abs((ctx.values[_s2])))))) * ((EelRuntime.sgn((ctx.values[_s2]))))))));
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
_s1 = ctx.slotFor("ryo");
_s2 = ctx.slotFor("rzo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.001f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0017f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("df");
_s5 = ctx.slotFor("ro");
_s6 = ctx.slotFor("xc");
_s7 = ctx.slotFor("h");
_s8 = ctx.slotFor("yc");
_s9 = ctx.slotFor("w");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.sin(((float) Math.sin(((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.sin((ctx.values[_s1])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((ctx.values[_s1])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s3])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * ((ctx.values[_s0])))) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((ctx.values[_s7]))) != 0f ? (((((((((float) Math.sin((ctx.values[_s1])))) * ((ctx.values[_s0])))) + ((ctx.values[_s8])))) * ((ctx.values[_s9])))) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dti");
_s2 = ctx.slotFor("dt");
_s3 = ctx.slotFor("ro");
_s4 = ctx.slotFor("df");
_s5 = ctx.slotFor("xc");
_s6 = ctx.slotFor("yc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.05f))) - ((((ctx.values[_s1])) * (0.38f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((float) Math.sin((((ctx.values[_s2])) + (((float) Math.cos((ctx.values[_s0])))))))) * (((float) Math.cos((((((ctx.values[_s2])) * (0.317f))) + ((ctx.values[_s3])))))))) * (0.12f))) + (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (0.015f))) + ((((ctx.values[_s1])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + (((((((((float) Math.sin((((ctx.values[_s0])) * (0.71f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.453f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.391f))))))))) * (0.09f))))) + (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.cos((ctx.values[_s3])))) * (0.5f))) * (((1.0f) - ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.5f))) * (((1.0f) - ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.3f) * 0.5f)) * (4.0f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dt");
_s1 = ctx.slotFor("mvo");
_s2 = ctx.slotFor("t");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
