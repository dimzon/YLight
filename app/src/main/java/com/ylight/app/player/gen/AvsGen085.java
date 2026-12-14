package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen085 {
private AvsGen085() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Square Minded.avs|F2.1|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Square Minded.avs|F2.1|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Square Minded.avs|F2.1|2", new P2());
m.put("Winamp 5 Picks/Tuggummi - Square Minded.avs|F2.1|3", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("rt");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("asp");
_s7 = ctx.slotFor("pi4");
_s8 = ctx.slotFor("xt");
_s9 = ctx.slotFor("sxt2");
_s10 = ctx.slotFor("x1");
_s11 = ctx.slotFor("yt");
_s12 = ctx.slotFor("syt2");
_s13 = ctx.slotFor("y1");
_s14 = ctx.slotFor("x");
_s15 = ctx.slotFor("y");
_s16 = ctx.slotFor("c1");
_s17 = ctx.slotFor("pi20");
_s18 = ctx.slotFor("t");
_s19 = ctx.slotFor("c");
_s20 = ctx.slotFor("srt");
_s21 = ctx.slotFor("red");
_s22 = ctx.slotFor("sbt");
_s23 = ctx.slotFor("blue");
_s24 = ctx.slotFor("sgt");
_s25 = ctx.slotFor("green");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))) * (0.5f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s0])) * (2.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s5])))) * ((ctx.values[_s6])))) + (((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s7])))) + ((ctx.values[_s8])))))) * ((ctx.values[_s9])))))) - ((((ctx.values[_s9])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((((float) Math.cos((ctx.values[_s4])))) * ((ctx.values[_s5])))) * (0.75f))) + (((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s7])))) + ((ctx.values[_s11])))))) * ((ctx.values[_s12])))))) - ((((ctx.values[_s12])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s10])) * (2.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s13])) * (2.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((-((ctx.values[_s0])))) * (0.5f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((_t0 = ((((((ctx.values[_s0])) * (((float) Math.sin((((((((ctx.values[_s16])) * ((ctx.values[_s0])))) * ((ctx.values[_s17])))) - ((ctx.values[_s18])))))))) * (5.0f)))) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) * ((((ctx.values[_s0])) + (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s19])) * ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s19])) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s19])) * ((ctx.values[_s24]))))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("gps");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("w");
_s4 = ctx.slotFor("hw");
_s5 = ctx.slotFor("n");
_s6 = ctx.slotFor("asp");
_s7 = ctx.slotFor("rt");
_s8 = ctx.slotFor("rts");
_s9 = ctx.slotFor("p");
_s10 = ctx.slotFor("dim");
_s11 = ctx.slotFor("ct");
_s12 = ctx.slotFor("cts");
_s13 = ctx.slotFor("xt");
_s14 = ctx.slotFor("xts");
_s15 = ctx.slotFor("yt");
_s16 = ctx.slotFor("yts");
_s17 = ctx.slotFor("sxt");
_s18 = ctx.slotFor("syt");
_s19 = ctx.slotFor("xt2");
_s20 = ctx.slotFor("xts2");
_s21 = ctx.slotFor("yt2");
_s22 = ctx.slotFor("yts2");
_s23 = ctx.slotFor("sxt2");
_s24 = ctx.slotFor("syt2");
_s25 = ctx.slotFor("srt");
_s26 = ctx.slotFor("sbt");
_s27 = ctx.slotFor("sgt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (0.15f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) + ((ctx.values[_s3])))) * (1.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t0 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.sin((ctx.values[_s13])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.sin((ctx.values[_s15])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.sin((ctx.values[_s19])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((float) Math.sin((ctx.values[_s21])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((float) Math.sin(((2.07f) + ((ctx.values[_s11])))))) * (0.5f))) + (0.65f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((float) Math.sin(((4.18f) + ((ctx.values[_s11])))))) * (0.5f))) + (0.65f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((float) Math.sin((ctx.values[_s11])))) * (0.5f))) + (0.65f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gps");
_s1 = ctx.slotFor("p");
_s2 = ctx.slotFor("rc");
_s3 = ctx.slotFor("rts");
_s4 = ctx.slotFor("cts");
_s5 = ctx.slotFor("xts");
_s6 = ctx.slotFor("yts");
_s7 = ctx.slotFor("xts2");
_s8 = ctx.slotFor("yts2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f)) * (0.15f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.rand(ctx, 11.0f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s2]), 0.08f))) * (0.12f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.002f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.03f, 0.06f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.09f, 0.06f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.12f, 0.06f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.18f, 0.09f))) * (0.1f)))));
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
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("pi4");
_s2 = ctx.slotFor("pi20");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * (20.0f)))));
}
}
}
