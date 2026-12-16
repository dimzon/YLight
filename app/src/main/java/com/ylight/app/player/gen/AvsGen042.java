package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen042 {
private AvsGen042() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.2.0|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.2.0|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.2.0|3", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.2.1|0", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.4|0", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.4|1", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.4|3", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.5|0", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.5|1", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.5|3", new P9());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.6|0", new P10());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.6|1", new P11());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.0.6|3", new P12());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.2|0", new P13());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.2|1", new P14());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.2|2", new P15());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.2|3", new P16());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.3|0", new P17());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.3|1", new P18());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.3|2", new P19());
m.put("Winamp 5 Picks/S_KuPeRS - Hexual Healing.avs|F1.3|3", new P20());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) - (0.5f)))));
}
}
public static final class P1 implements Eel.Program {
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
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t0 = (6.0f)) != 0f ? (((_t1 = (6.0f)) != 0f ? ((((((((ctx.values[_s2])) * (0.5f))) + (0.5f))) * (6.0f))) % _t1 : 0f)) / _t0 : 0f)) - (0.5f)))));
}
}
public static final class P5 implements Eel.Program {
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
public static final class P6 implements Eel.Program {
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
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
}
}
public static final class P8 implements Eel.Program {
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
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(0.5f)))));
}
}
public static final class P11 implements Eel.Program {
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
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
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
_s0 = ctx.slotFor("rg1");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("s2");
_s3 = ctx.slotFor("rg2");
_s4 = ctx.slotFor("rg3");
_s5 = ctx.slotFor("z1");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("cy");
_s9 = ctx.slotFor("sy");
_s10 = ctx.slotFor("x1d");
_s11 = ctx.slotFor("z1d");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("y2d");
_s15 = ctx.slotFor("z2d");
_s16 = ctx.slotFor("cz");
_s17 = ctx.slotFor("sz");
_s18 = ctx.slotFor("x3d");
_s19 = ctx.slotFor("y3d");
_s20 = ctx.slotFor("zi");
_s21 = ctx.slotFor("x");
_s22 = ctx.slotFor("xasp");
_s23 = ctx.slotFor("y");
_s24 = ctx.slotFor("yasp");
_s25 = ctx.slotFor("alpha");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.asin(EelRuntime.clamp(((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((((ctx.values[_s2])) * ((ctx.values[_s0]))))))), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.asin(EelRuntime.clamp(((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s1])))) + ((((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (1.2f)))))), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.asin(EelRuntime.clamp(((float) Math.sin((((((ctx.values[_s4])) * ((ctx.values[_s1])))) + ((((((ctx.values[_s2])) * ((ctx.values[_s4])))) * (1.1f)))))), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s0])) * (20.0f))) - (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s3])) * (20.0f))) - (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s4])) * (20.0f))) - (19.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) - ((((ctx.values[_s5])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s9])))) + ((((ctx.values[_s5])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s7])) * ((ctx.values[_s12])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s7])) * ((ctx.values[_s13])))) + ((((ctx.values[_s11])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) - ((((ctx.values[_s14])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s10])) * ((ctx.values[_s17])))) + ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((((ctx.values[_s15])) + (3.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((((((ctx.values[_s15])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) * ((ctx.values[_s20])))) : ((ctx.values[_s21])))) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((((ctx.values[_s15])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s19])) * ((ctx.values[_s20])))) : ((ctx.values[_s23])))) * ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((((ctx.values[_s15])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))) * ((Math.min(((((_t1 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s6])) * ((ctx.values[_s6])))) + ((((ctx.values[_s7])) * ((ctx.values[_s7])))))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))) != 0f ? (1.0f) / _t1 : 0f)) * (20.0f)), 1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s25]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("m");
_s1 = ctx.slotFor("rg1");
_s2 = ctx.slotFor("rg2");
_s3 = ctx.slotFor("rg3");
_s4 = ctx.slotFor("rx");
_s5 = ctx.slotFor("rxo");
_s6 = ctx.slotFor("ry");
_s7 = ctx.slotFor("ryo");
_s8 = ctx.slotFor("rz");
_s9 = ctx.slotFor("rzo");
_s10 = ctx.slotFor("cx");
_s11 = ctx.slotFor("sx");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("cz");
_s15 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * (0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * (0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s8]))))));
}
}
public static final class P15 implements Eel.Program {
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
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) != 0f ? (((_t2 = (6.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t2 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((EelRuntime.nz((ctx.values[_s2]))) ? 0f : 1f))));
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
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("w");
_s4 = ctx.slotFor("h");
_s5 = ctx.slotFor("xasp");
_s6 = ctx.slotFor("yasp");
_s7 = ctx.slotFor("s2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 250.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.min(((_t0 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s4])) / _t0 : 0f), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.min(((_t1 = ((ctx.values[_s4]))) != 0f ? ((ctx.values[_s3])) / _t1 : 0f), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, 2.0f))))));
}
}
public static final class P17 implements Eel.Program {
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("zl");
_s5 = ctx.slotFor("z1");
_s6 = ctx.slotFor("cz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("x1d");
_s9 = ctx.slotFor("y1d");
_s10 = ctx.slotFor("cx");
_s11 = ctx.slotFor("sx");
_s12 = ctx.slotFor("y2d");
_s13 = ctx.slotFor("z2d");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("sy");
_s16 = ctx.slotFor("x3d");
_s17 = ctx.slotFor("z3d");
_s18 = ctx.slotFor("k1");
_s19 = ctx.slotFor("k2");
_s20 = ctx.slotFor("k3");
_s21 = ctx.slotFor("k4");
_s22 = ctx.slotFor("k");
_s23 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.8f) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s1])) * ((ctx.values[_s6])))) - ((((ctx.values[_s3])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s1])) * ((ctx.values[_s7])))) + ((((ctx.values[_s3])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s9])) * ((ctx.values[_s10])))) - ((((ctx.values[_s5])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * ((ctx.values[_s11])))) + ((((ctx.values[_s5])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s8])) * ((ctx.values[_s14])))) - ((((ctx.values[_s13])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s8])) * ((ctx.values[_s15])))) + ((((ctx.values[_s13])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (Math.abs(((_t0 = ((((ctx.values[_s16])) - ((((ctx.values[_s12])) * (0.5f)))))) != 0f ? ((-(1.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.abs(((_t1 = ((ctx.values[_s12]))) != 0f ? ((-(1.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (Math.abs(((_t2 = ((ctx.values[_s17]))) != 0f ? ((-(1.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.abs(((_t3 = ((((ctx.values[_s16])) + ((((ctx.values[_s12])) * (0.5f)))))) != 0f ? ((-(1.0f))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.min((ctx.values[_s18]), (Math.min((ctx.values[_s19]), (Math.min((ctx.values[_s20]), (ctx.values[_s21]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s22])) * ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s22])) * ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s22])) == ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f))) * (((1.0f) - ((((Math.abs((ctx.values[_s17])))) * (1.2f)))))))));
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
_s12 = ctx.slotFor("zm");
_s13 = ctx.slotFor("zmr");
_s14 = ctx.slotFor("zl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * (0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) * (0.93f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sin((ctx.values[_s12])))) * (0.1f)))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rxo");
_s1 = ctx.slotFor("ryo");
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("rzo");
_s4 = ctx.slotFor("zmr");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (12.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) != 0f ? (((_t2 = (6.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t2 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((1.0f) - ((ctx.values[_s2])))) != 0f ? (((_t3 = (6.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.9f, 0.01f))) / _t3 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((EelRuntime.nz((ctx.values[_s2]))) ? 0f : 1f))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("s");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
}
