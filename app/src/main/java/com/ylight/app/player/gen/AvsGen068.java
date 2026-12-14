package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen068 {
private AvsGen068() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F2|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F2|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F2|2", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F2|3", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F3|0", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F3|1", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F3|2", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F3|3", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F4|0", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F4|1", new P9());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F4|2", new P10());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F4|3", new P11());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F5|0", new P12());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F5|1", new P13());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F5|2", new P14());
m.put("Winamp 5 Picks/S_KuPeRS - Texering 002.avs|F5|3", new P15());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("d1");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("z1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("x1");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("sz");
_s10 = ctx.slotFor("x1d");
_s11 = ctx.slotFor("y1d");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("y2d");
_s15 = ctx.slotFor("z2d");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("sy");
_s18 = ctx.slotFor("x3d");
_s19 = ctx.slotFor("z3d");
_s20 = ctx.slotFor("zi");
_s21 = ctx.slotFor("x");
_s22 = ctx.slotFor("y");
_s23 = ctx.slotFor("w");
_s24 = ctx.slotFor("h");
_s25 = ctx.slotFor("alpha");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s7])) * ((ctx.values[_s8])))) - ((((ctx.values[_s6])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) + ((((ctx.values[_s6])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) - ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) + ((((ctx.values[_s5])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) - ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s17])))) + ((((ctx.values[_s15])) * ((ctx.values[_s16])))))) + (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((ctx.values[_s19]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) * ((ctx.values[_s20])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s14])) * ((ctx.values[_s20])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (((_t1 = ((ctx.values[_s23]))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s19])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t2 = (2.0f)) != 0f ? (((((((ctx.values[_s3])) < (5.9f)) ? 1f : 0f)) != 0f ? (((_t3 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t3 : 0f)) : (0.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t4 = (4.0f)) != 0f ? (((((((ctx.values[_s3])) < (5.7f)) ? 1f : 0f)) != 0f ? (((_t5 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t5 : 0f)) : (0.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t6 = (8.0f)) != 0f ? (((((((ctx.values[_s3])) < (5.5f)) ? 1f : 0f)) != 0f ? (((_t7 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t7 : 0f)) : (0.0f))) / _t6 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.min((((ctx.values[_s0])) + (0.08f)), 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("s");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ryo");
_s4 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (7.9f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * ((ctx.values[_s0])))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t2 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rx");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rxo");
_s6 = ctx.slotFor("ryo");
_s7 = ctx.slotFor("rzo");
_s8 = ctx.slotFor("rxt");
_s9 = ctx.slotFor("ryt");
_s10 = ctx.slotFor("rzt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("d1");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("sz");
_s10 = ctx.slotFor("x1d");
_s11 = ctx.slotFor("y1d");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("y2d");
_s15 = ctx.slotFor("z2d");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("sy");
_s18 = ctx.slotFor("x3d");
_s19 = ctx.slotFor("z3d");
_s20 = ctx.slotFor("zi");
_s21 = ctx.slotFor("x");
_s22 = ctx.slotFor("y");
_s23 = ctx.slotFor("w");
_s24 = ctx.slotFor("h");
_s25 = ctx.slotFor("alpha");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) - ((((ctx.values[_s6])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s9])))) + ((((ctx.values[_s6])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) - ((((ctx.values[_s7])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) + ((((ctx.values[_s7])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) - ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s17])))) + ((((ctx.values[_s15])) * ((ctx.values[_s16])))))) + (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((ctx.values[_s19]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) * ((ctx.values[_s20])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s14])) * ((ctx.values[_s20])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (((_t1 = ((ctx.values[_s23]))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s19])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t2 = (2.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.9f)) ? 1f : 0f)) != 0f ? (((_t3 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t3 : 0f)) : (0.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t4 = (4.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.7f)) ? 1f : 0f)) != 0f ? (((_t5 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t5 : 0f)) : (0.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t6 = (8.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.5f)) ? 1f : 0f)) != 0f ? (((_t7 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t7 : 0f)) : (0.0f))) / _t6 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.min((((ctx.values[_s0])) + (0.08f)), 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("s");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ryo");
_s4 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (7.9f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * ((ctx.values[_s0])))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t2 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rx");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rxo");
_s6 = ctx.slotFor("ryo");
_s7 = ctx.slotFor("rzo");
_s8 = ctx.slotFor("rxt");
_s9 = ctx.slotFor("ryt");
_s10 = ctx.slotFor("rzt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("d1");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("z1");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("sz");
_s10 = ctx.slotFor("x1d");
_s11 = ctx.slotFor("y1d");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("y2d");
_s15 = ctx.slotFor("z2d");
_s16 = ctx.slotFor("cy");
_s17 = ctx.slotFor("sy");
_s18 = ctx.slotFor("x3d");
_s19 = ctx.slotFor("z3d");
_s20 = ctx.slotFor("zi");
_s21 = ctx.slotFor("x");
_s22 = ctx.slotFor("y");
_s23 = ctx.slotFor("w");
_s24 = ctx.slotFor("h");
_s25 = ctx.slotFor("alpha");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) - ((((ctx.values[_s7])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s9])))) + ((((ctx.values[_s7])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) - ((((ctx.values[_s6])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) + ((((ctx.values[_s6])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) - ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s17])))) + ((((ctx.values[_s15])) * ((ctx.values[_s16])))))) + (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((ctx.values[_s19]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) * ((ctx.values[_s20])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s19])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s14])) * ((ctx.values[_s20])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (((_t1 = ((ctx.values[_s23]))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s19])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t2 = (2.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.9f)) ? 1f : 0f)) != 0f ? (((_t3 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t3 : 0f)) : (0.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t4 = (4.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.7f)) ? 1f : 0f)) != 0f ? (((_t5 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t5 : 0f)) : (0.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t6 = (8.0f)) != 0f ? (((((((ctx.values[_s3])) < (7.5f)) ? 1f : 0f)) != 0f ? (((_t7 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s25])) / _t7 : 0f)) : (0.0f))) / _t6 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.min((((ctx.values[_s0])) + (0.08f)), 8.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("s");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ryo");
_s4 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (7.9f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * ((ctx.values[_s0])))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t2 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rx");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rxo");
_s6 = ctx.slotFor("ryo");
_s7 = ctx.slotFor("rzo");
_s8 = ctx.slotFor("rxt");
_s9 = ctx.slotFor("ryt");
_s10 = ctx.slotFor("rzt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("r2");
_s4 = ctx.slotFor("bluef");
_s5 = ctx.slotFor("greenf");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("redf");
_s9 = ctx.slotFor("z1");
_s10 = ctx.slotFor("cz");
_s11 = ctx.slotFor("sz");
_s12 = ctx.slotFor("x1d");
_s13 = ctx.slotFor("y1d");
_s14 = ctx.slotFor("cx");
_s15 = ctx.slotFor("sx");
_s16 = ctx.slotFor("y2d");
_s17 = ctx.slotFor("z2d");
_s18 = ctx.slotFor("cy");
_s19 = ctx.slotFor("sy");
_s20 = ctx.slotFor("x3d");
_s21 = ctx.slotFor("z3d");
_s22 = ctx.slotFor("zi");
_s23 = ctx.slotFor("x");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("alpha");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("blue");
_s28 = ctx.slotFor("green");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (99.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((((((ctx.values[_s2])) - ((((ctx.values[_s4])) * (1.53f))))) + (0.0776f))))) * (((float) Math.cos((((ctx.values[_s3])) + ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((((ctx.values[_s2])) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((((ctx.values[_s3])) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s6])) * ((ctx.values[_s10])))) - ((((ctx.values[_s7])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s6])) * ((ctx.values[_s11])))) + ((((ctx.values[_s7])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s13])) * ((ctx.values[_s14])))) - ((((ctx.values[_s9])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s13])) * ((ctx.values[_s15])))) + ((((ctx.values[_s9])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s12])) * ((ctx.values[_s18])))) - ((((ctx.values[_s17])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s12])) * ((ctx.values[_s19])))) + ((((ctx.values[_s17])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = ((((ctx.values[_s21])) + (3.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s21])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s20])) * ((ctx.values[_s22])))) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((ctx.values[_s21])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s16])) * ((ctx.values[_s22])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s21])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t1 = (7.0f)) != 0f ? ((((ctx.values[_s25])) * (((((1.0f) + (((_t2 = (4.0f)) != 0f ? (((float) Math.sin((ctx.values[_s8])))) / _t2 : 0f)))) - (((_t3 = (4.0f)) != 0f ? ((ctx.values[_s21])) / _t3 : 0f)))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t4 = (20.0f)) != 0f ? ((((ctx.values[_s25])) * (((((1.0f) + (((_t5 = (4.0f)) != 0f ? (((float) Math.sin((ctx.values[_s4])))) / _t5 : 0f)))) - ((ctx.values[_s21])))))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t6 = (12.0f)) != 0f ? ((((ctx.values[_s25])) * (((((1.0f) + (((_t7 = (3.0f)) != 0f ? (((float) Math.sin((ctx.values[_s5])))) / _t7 : 0f)))) - (((_t8 = (2.0f)) != 0f ? ((ctx.values[_s21])) / _t8 : 0f)))))) / _t6 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("redf");
_s1 = ctx.slotFor("redr");
_s2 = ctx.slotFor("greenf");
_s3 = ctx.slotFor("greenr");
_s4 = ctx.slotFor("bluef");
_s5 = ctx.slotFor("bluer");
_s6 = ctx.slotFor("rx");
_s7 = ctx.slotFor("rxo");
_s8 = ctx.slotFor("ry");
_s9 = ctx.slotFor("ryo");
_s10 = ctx.slotFor("rz");
_s11 = ctx.slotFor("rzo");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("sy");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) * (0.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.cos(((float) Math.sin((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin(((float) Math.sin((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sin((ctx.values[_s10]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("redr");
_s1 = ctx.slotFor("greenr");
_s2 = ctx.slotFor("bluer");
_s3 = ctx.slotFor("rxo");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t5 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t5 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rx");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rxo");
_s6 = ctx.slotFor("ryo");
_s7 = ctx.slotFor("rzo");
_s8 = ctx.slotFor("rxt");
_s9 = ctx.slotFor("ryt");
_s10 = ctx.slotFor("rzt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
}
}
}
