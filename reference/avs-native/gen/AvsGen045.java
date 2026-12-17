package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen045 {
private AvsGen045() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Spirit Realm (Degnic's Plasmoid RMX).avs|F1.0.0|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Spirit Realm (Degnic's Plasmoid RMX).avs|F1.0.0|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Spirit Realm (Degnic's Plasmoid RMX).avs|F1.0.0|2", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Spirit Realm (Degnic's Plasmoid RMX).avs|F1.0.0|3", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Spirit Realm (Degnic's Plasmoid RMX).avs|F4|0", new P4());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("r2");
_s4 = ctx.slotFor("r3");
_s5 = ctx.slotFor("rx");
_s6 = ctx.slotFor("redf");
_s7 = ctx.slotFor("x1");
_s8 = ctx.slotFor("rz");
_s9 = ctx.slotFor("ry");
_s10 = ctx.slotFor("bluef");
_s11 = ctx.slotFor("y1");
_s12 = ctx.slotFor("greenf");
_s13 = ctx.slotFor("z1");
_s14 = ctx.slotFor("cz");
_s15 = ctx.slotFor("sz");
_s16 = ctx.slotFor("x1d");
_s17 = ctx.slotFor("y1d");
_s18 = ctx.slotFor("cx");
_s19 = ctx.slotFor("sx");
_s20 = ctx.slotFor("y2d");
_s21 = ctx.slotFor("z2d");
_s22 = ctx.slotFor("cy");
_s23 = ctx.slotFor("sy");
_s24 = ctx.slotFor("x3d");
_s25 = ctx.slotFor("z3d");
_s26 = ctx.slotFor("zi");
_s27 = ctx.slotFor("x");
_s28 = ctx.slotFor("y");
_s29 = ctx.slotFor("alpha");
_s30 = ctx.slotFor("hue");
_s31 = ctx.slotFor("lum");
_s32 = ctx.slotFor("sat");
_s33 = ctx.slotFor("red");
_s34 = ctx.slotFor("blue");
_s35 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (99.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.cos((((ctx.values[_s2])) - ((ctx.values[_s5])))))) * (((float) Math.sin((((ctx.values[_s4])) + ((ctx.values[_s6])))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((float) Math.sin((((ctx.values[_s2])) - ((ctx.values[_s8])))))) * (((float) Math.sin((((ctx.values[_s3])) + ((ctx.values[_s9])))))))) * (((float) Math.sin((((ctx.values[_s4])) + ((ctx.values[_s10])))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.cos((((ctx.values[_s4])) + ((ctx.values[_s12])))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s7])) * ((ctx.values[_s14])))) - ((((ctx.values[_s11])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s7])) * ((ctx.values[_s15])))) + ((((ctx.values[_s11])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s17])) * ((ctx.values[_s18])))) - ((((ctx.values[_s13])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s17])) * ((ctx.values[_s19])))) + ((((ctx.values[_s13])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s16])) * ((ctx.values[_s22])))) - ((((ctx.values[_s21])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s16])) * ((ctx.values[_s23])))) + ((((ctx.values[_s21])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t0 = ((((ctx.values[_s25])) + (3.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((((ctx.values[_s25])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s24])) * ((ctx.values[_s26])))) : ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((ctx.values[_s25])) + (3.0f))) > (0.1f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s20])) * ((ctx.values[_s26])))) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((((ctx.values[_s25])) + (2.4f))) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (99.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s29])) * (((((((((((float) Math.sin((ctx.values[_s30])))) + (1.0f))) * ((ctx.values[_s31])))) * (0.5f))) + ((ctx.values[_s32])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s29])) * (((((((((((float) Math.sin((((ctx.values[_s30])) + (2.09f))))) + (1.0f))) * ((ctx.values[_s31])))) * (0.5f))) + ((ctx.values[_s32])))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((_t3 = (3.0f)) != 0f ? ((((ctx.values[_s29])) * (((((((((((float) Math.sin((((ctx.values[_s30])) + (4.18f))))) + (1.0f))) * ((ctx.values[_s31])))) * (0.5f))) + ((ctx.values[_s32])))))) / _t3 : 0f))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sin((ctx.values[_s10]))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.02f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.9f, 0.02f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.4f, 0.02f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (15.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.02f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (15.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.02f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((-((Math.abs(((_t5 = (4.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.02f))) / _t5 : 0f)))))) - (0.05f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("ix");
_s3 = ctx.slotFor("iy");
_s4 = ctx.slotFor("iz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 299.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 5.0f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((((1.0f) - (((float) Math.sin((ctx.values[_s0])))))) + (0.5f)))))));
}
}
}
