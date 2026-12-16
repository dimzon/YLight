package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen019 {
private AvsGen019() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.1|0", new P0());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.1|1", new P1());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.1|2", new P2());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.1|3", new P3());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.2|0", new P4());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.2|1", new P5());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.2|2", new P6());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.2|3", new P7());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.3|0", new P8());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.3|1", new P9());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.3|2", new P10());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.3|3", new P11());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F1.1.4|0", new P12());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F2|0", new P13());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F2|1", new P14());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F2|2", new P15());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F3|0", new P16());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F3|1", new P17());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F3|2", new P18());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.0|0", new P19());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.0|1", new P20());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.0|3", new P21());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.1|0", new P22());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.2|0", new P23());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.2|1", new P24());
m.put("Community Picks/amphirion - Ex Deux Mechanica.avs|F4.2|2", new P25());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("pz");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("cz");
_s6 = ctx.slotFor("sz");
_s7 = ctx.slotFor("x2");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("x3");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("y3");
_s14 = ctx.slotFor("z3");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t0 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (10.0f))) % _t0 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (9.0f))) % _t1 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s1])) * ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s2])) * ((ctx.values[_s8])))) - ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s7])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s10])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s4])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t2 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s11])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t3 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s13])) / _t3 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
_s4 = ctx.slotFor("zt");
_s5 = ctx.slotFor("ztd");
_s6 = ctx.slotFor("px");
_s7 = ctx.slotFor("px1");
_s8 = ctx.slotFor("py");
_s9 = ctx.slotFor("py1");
_s10 = ctx.slotFor("pz");
_s11 = ctx.slotFor("pz1");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("cx");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("cz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.cos((ctx.values[_s4]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
_s2 = ctx.slotFor("ztd");
_s3 = ctx.slotFor("px1");
_s4 = ctx.slotFor("py1");
_s5 = ctx.slotFor("pz1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.1f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 300.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
private int _s15;
private int _s16;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("pz");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("cz");
_s6 = ctx.slotFor("sz");
_s7 = ctx.slotFor("x2");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("x3");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("y3");
_s14 = ctx.slotFor("z3");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t0 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (10.0f))) % _t0 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (9.0f))) % _t1 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s1])) * ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s2])) * ((ctx.values[_s8])))) - ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s7])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s10])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s4])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t2 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s11])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t3 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s13])) / _t3 : 0f))));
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
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
private int _s17;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
_s4 = ctx.slotFor("zt");
_s5 = ctx.slotFor("ztd");
_s6 = ctx.slotFor("px");
_s7 = ctx.slotFor("px1");
_s8 = ctx.slotFor("py");
_s9 = ctx.slotFor("py1");
_s10 = ctx.slotFor("pz");
_s11 = ctx.slotFor("pz1");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("cx");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("cz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.cos((ctx.values[_s4]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
_s2 = ctx.slotFor("ztd");
_s3 = ctx.slotFor("px1");
_s4 = ctx.slotFor("py1");
_s5 = ctx.slotFor("pz1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.1f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 300.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("pz");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("cz");
_s6 = ctx.slotFor("sz");
_s7 = ctx.slotFor("x2");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("x3");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("y3");
_s14 = ctx.slotFor("z3");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t0 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (10.0f))) % _t0 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.visBandAvg(ctx.wave, ((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s0])) * (9.0f))) % _t1 : 0f), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s1])) * ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s2])) * ((ctx.values[_s8])))) - ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s7])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s10])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s4])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t2 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s11])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t3 = (((2.0f) - ((ctx.values[_s14]))))) != 0f ? ((ctx.values[_s13])) / _t3 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
_s4 = ctx.slotFor("zt");
_s5 = ctx.slotFor("ztd");
_s6 = ctx.slotFor("px");
_s7 = ctx.slotFor("px1");
_s8 = ctx.slotFor("py");
_s9 = ctx.slotFor("py1");
_s10 = ctx.slotFor("pz");
_s11 = ctx.slotFor("pz1");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("cx");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("cz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.cos((ctx.values[_s4]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
_s2 = ctx.slotFor("ztd");
_s3 = ctx.slotFor("px1");
_s4 = ctx.slotFor("py1");
_s5 = ctx.slotFor("pz1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.1f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 300.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.98f)))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((ctx.values[_s1])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((float) Math.sin((ctx.values[_s3])))) * (0.5f)))))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (0.05f)))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("rt");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((((ctx.values[_s2])) - (2.1f)))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rt");
_s1 = ctx.slotFor("rtd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rtd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((((ctx.values[_s0])) - ((ctx.values[_s3])))))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((ctx.values[_s4])) - ((ctx.values[_s5]))))))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 80.0f)));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.125f)))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((ctx.values[_s1])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((float) Math.sin((ctx.values[_s3])))) * (0.5f)))))));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P25 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (0.05f)))));
}
}
}
