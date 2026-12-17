package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen059 {
private AvsGen059() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.3|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.3|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.3|3", new P2());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.4|0", new P3());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.4|1", new P4());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.4|3", new P5());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.6|0", new P6());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.6|1", new P7());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.6|3", new P8());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.7|0", new P9());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.7|1", new P10());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F1.7|3", new P11());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F3|0", new P12());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F4|0", new P13());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F4|1", new P14());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F4|2", new P15());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F4|3", new P16());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F5.0|0", new P17());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F5.0|1", new P18());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F5.0|2", new P19());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F5.0|3", new P20());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F8|0", new P21());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F8|1", new P22());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F8|2", new P23());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F8|3", new P24());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F9|0", new P25());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F9|1", new P26());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F9|2", new P27());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F9|3", new P28());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F10|0", new P29());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F10|1", new P30());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F10|2", new P31());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F10|3", new P32());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F11|0", new P33());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F11|1", new P34());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F11|2", new P35());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F11|3", new P36());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F13|0", new P37());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F13|1", new P38());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F13|2", new P39());
m.put("Winamp 5 Picks/UnConeD - Containment.avs|F13|3", new P40());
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("cb");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("cr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((_t0 = (1000.0f)) != 0f ? ((((-((ctx.values[_s0])))) * (1000.0f))) % _t0 : 0f)) * (0.001f))) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s2]), 0.0f))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s4])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("cr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("cg");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("cb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("cg");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("cb");
_s8 = ctx.slotFor("blue");
_s9 = ctx.slotFor("cr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((_t0 = (1000.0f)) != 0f ? ((((-((ctx.values[_s0])))) * (1000.0f))) % _t0 : 0f)) * (0.001f))) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s2]), 0.0f))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s4])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("cr");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("cg");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("cb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.021f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
}
}
public static final class P5 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lp");
_s1 = ctx.slotFor("ll");
_s2 = ctx.slotFor("lx");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((EelRuntime.rand(ctx, 10.0f)))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((EelRuntime.nz((ctx.values[_s0])) && EelRuntime.nz(((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s2])) + ((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))))) - (1.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s2])) * (0.05f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s3]), 0.0f))) * (3.0f))))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 40.0f)))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 30.0f)));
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
_s0 = ctx.slotFor("lp");
_s1 = ctx.slotFor("ll");
_s2 = ctx.slotFor("lx");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((EelRuntime.rand(ctx, 10.0f)))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((EelRuntime.nz((ctx.values[_s0])) && EelRuntime.nz(((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s2])) + ((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))))) - (1.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s2])) * (0.05f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s3]), 0.0f))) * (3.0f))))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.25f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 40.0f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 30.0f)));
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
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.318f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("af");
_s2 = ctx.slotFor("dy");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("cz");
_s5 = ctx.slotFor("sz");
_s6 = ctx.slotFor("dx1");
_s7 = ctx.slotFor("dy1");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("dy2");
_s11 = ctx.slotFor("dz2");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("dx3");
_s15 = ctx.slotFor("oz");
_s16 = ctx.slotFor("ox");
_s17 = ctx.slotFor("alpha");
_s18 = ctx.slotFor("k");
_s19 = ctx.slotFor("ix");
_s20 = ctx.slotFor("oy");
_s21 = ctx.slotFor("iy");
_s22 = ctx.slotFor("iz");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s3])) * ((ctx.values[_s4])))) - ((((ctx.values[_s2])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s3])) * ((ctx.values[_s5])))) + ((((ctx.values[_s2])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s7])) * ((ctx.values[_s8])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s6])) * ((ctx.values[_s12])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s13])))) + ((((ctx.values[_s11])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((EelRuntime.sqr((ctx.values[_s11])))) + ((EelRuntime.sqr((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((-(2.0f))) * ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) + ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.sqr((ctx.values[_s7])))) - (((((4.0f) * ((ctx.values[_s6])))) * ((((((EelRuntime.sqr((ctx.values[_s15])))) + ((EelRuntime.sqr((ctx.values[_s16])))))) - (0.1f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((_t0 = ((ctx.values[_s6]))) != 0f ? ((((-((ctx.values[_s7])))) - (((float) Math.sqrt(Math.max(0f, (ctx.values[_s3]))))))) / _t0 : 0f)) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) != 0f ? (((((ctx.values[_s18])) > (0.0f)) ? 1f : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((-((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((-((ctx.values[_s20])))) + ((((ctx.values[_s10])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((-((ctx.values[_s15])))) + ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.asin(EelRuntime.clamp(((float) Math.sin(((float) Math.atan2((ctx.values[_s22]), (ctx.values[_s19]))))), -1f, 1f)))) * (0.318f))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s21])) * (4.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) * ((Math.min(1.0f, ((7.0f) - ((((Math.abs((((ctx.values[_s21])) + (0.2f))))) * (20.0f)))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("w");
_s16 = ctx.slotFor("h");
_s17 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s1])) * (0.14f))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t1 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s16])) / _t1 : 0f))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P16 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("af");
_s2 = ctx.slotFor("dy");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("cz");
_s5 = ctx.slotFor("sz");
_s6 = ctx.slotFor("dx1");
_s7 = ctx.slotFor("dy1");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("dy2");
_s11 = ctx.slotFor("dz2");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("dx3");
_s15 = ctx.slotFor("oz");
_s16 = ctx.slotFor("ox");
_s17 = ctx.slotFor("alpha");
_s18 = ctx.slotFor("k");
_s19 = ctx.slotFor("ix");
_s20 = ctx.slotFor("oy");
_s21 = ctx.slotFor("iy");
_s22 = ctx.slotFor("iz");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s3])) * ((ctx.values[_s4])))) - ((((ctx.values[_s2])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s3])) * ((ctx.values[_s5])))) + ((((ctx.values[_s2])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s7])) * ((ctx.values[_s8])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s6])) * ((ctx.values[_s12])))) - ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s13])))) + ((((ctx.values[_s11])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((EelRuntime.sqr((ctx.values[_s11])))) + ((EelRuntime.sqr((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((-(2.0f))) * ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) + ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.sqr((ctx.values[_s7])))) - (((((4.0f) * ((ctx.values[_s6])))) * ((((((EelRuntime.sqr((ctx.values[_s15])))) + ((EelRuntime.sqr((ctx.values[_s16])))))) - (0.1f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((_t0 = ((ctx.values[_s6]))) != 0f ? ((((-((ctx.values[_s7])))) + (((float) Math.sqrt(Math.max(0f, (ctx.values[_s3]))))))) / _t0 : 0f)) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) != 0f ? (((((ctx.values[_s18])) > (0.0f)) ? 1f : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((-((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((-((ctx.values[_s20])))) + ((((ctx.values[_s10])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((-((ctx.values[_s15])))) + ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.asin(EelRuntime.clamp(((float) Math.sin(((float) Math.atan2((ctx.values[_s22]), (ctx.values[_s19]))))), -1f, 1f)))) * (0.318f))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s21])) * (4.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) * ((Math.min(1.0f, ((7.0f) - ((((Math.abs((((ctx.values[_s21])) + (0.2f))))) * (20.0f)))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("w");
_s16 = ctx.slotFor("h");
_s17 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s1])) * (0.14f))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (-(((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t1 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s16])) / _t1 : 0f))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("px");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("py");
_s6 = ctx.slotFor("ox");
_s7 = ctx.slotFor("oy");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("x1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("cx");
_s14 = ctx.slotFor("sx");
_s15 = ctx.slotFor("y2");
_s16 = ctx.slotFor("z2");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("dt");
_s22 = ctx.slotFor("x");
_s23 = ctx.slotFor("af");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("ip");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((ctx.values[_s2])))) * (0.31f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.31f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.575f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s3])) * ((ctx.values[_s9])))) - ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s3])) * ((ctx.values[_s10])))) + ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * ((ctx.values[_s14])))) + ((((ctx.values[_s12])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) - ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s18])))) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s16])) > (0.01f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t0 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) != 0f ? ((((ctx.values[_s19])) * ((ctx.values[_s21])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s21])) != 0f ? ((((((ctx.values[_s20])) * ((ctx.values[_s21])))) * ((ctx.values[_s23])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s21])) - (0.5f))) * (((1.0f) - ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s26]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.sin((((ctx.values[_s1])) * (0.14f))))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t1 : 0f))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("mf");
_s3 = ctx.slotFor("mt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 15.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("px");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("py");
_s6 = ctx.slotFor("ox");
_s7 = ctx.slotFor("oy");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("x1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("cx");
_s14 = ctx.slotFor("sx");
_s15 = ctx.slotFor("y2");
_s16 = ctx.slotFor("z2");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("dt");
_s22 = ctx.slotFor("x");
_s23 = ctx.slotFor("af");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("ip");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((ctx.values[_s2])))) * (0.33f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.33f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s3])) * ((ctx.values[_s9])))) - ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s3])) * ((ctx.values[_s10])))) + ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * ((ctx.values[_s14])))) + ((((ctx.values[_s12])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) - ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s18])))) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s16])) > (0.01f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t0 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) != 0f ? ((((ctx.values[_s19])) * ((ctx.values[_s21])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s21])) != 0f ? ((((((ctx.values[_s20])) * ((ctx.values[_s21])))) * ((ctx.values[_s23])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s21])) - (0.5f))) * (((1.0f) - ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s26]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.sin((((ctx.values[_s1])) * (0.14f))))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t1 : 0f))));
}
}
public static final class P27 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("mf");
_s3 = ctx.slotFor("mt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 15.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("px");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("py");
_s6 = ctx.slotFor("ox");
_s7 = ctx.slotFor("oy");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("x1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("cx");
_s14 = ctx.slotFor("sx");
_s15 = ctx.slotFor("y2");
_s16 = ctx.slotFor("z2");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("dt");
_s22 = ctx.slotFor("x");
_s23 = ctx.slotFor("af");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("ip");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((ctx.values[_s2])))) * (0.31f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.31f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.175f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s3])) * ((ctx.values[_s9])))) - ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s3])) * ((ctx.values[_s10])))) + ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * ((ctx.values[_s14])))) + ((((ctx.values[_s12])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) - ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s18])))) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s16])) > (0.01f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t0 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) != 0f ? ((((ctx.values[_s19])) * ((ctx.values[_s21])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s21])) != 0f ? ((((((ctx.values[_s20])) * ((ctx.values[_s21])))) * ((ctx.values[_s23])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s21])) - (0.5f))) * (((1.0f) - ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s26]))));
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
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.sin((((ctx.values[_s1])) * (0.14f))))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t1 : 0f))));
}
}
public static final class P31 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P32 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("mf");
_s3 = ctx.slotFor("mt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 15.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P33 implements Eel.Program {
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
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("px");
_s4 = ctx.slotFor("pz");
_s5 = ctx.slotFor("py");
_s6 = ctx.slotFor("ox");
_s7 = ctx.slotFor("oy");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("x1");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("cx");
_s14 = ctx.slotFor("sx");
_s15 = ctx.slotFor("y2");
_s16 = ctx.slotFor("z2");
_s17 = ctx.slotFor("cz");
_s18 = ctx.slotFor("sz");
_s19 = ctx.slotFor("x3");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("dt");
_s22 = ctx.slotFor("x");
_s23 = ctx.slotFor("af");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("ip");
_s26 = ctx.slotFor("red");
_s27 = ctx.slotFor("green");
_s28 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.cos((ctx.values[_s2])))) * (0.33f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.33f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s3])) * ((ctx.values[_s9])))) - ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s3])) * ((ctx.values[_s10])))) + ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * ((ctx.values[_s14])))) + ((((ctx.values[_s12])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s11])) * ((ctx.values[_s17])))) - ((((ctx.values[_s15])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s11])) * ((ctx.values[_s18])))) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s16])) > (0.01f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t0 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) != 0f ? ((((ctx.values[_s19])) * ((ctx.values[_s21])))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s21])) != 0f ? ((((((ctx.values[_s20])) * ((ctx.values[_s21])))) * ((ctx.values[_s23])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s21])) - (0.5f))) * (((1.0f) - ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s26]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.sin((((ctx.values[_s1])) * (0.14f))))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t1 : 0f))));
}
}
public static final class P35 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P36 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("mf");
_s3 = ctx.slotFor("mt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 15.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
_s0 = ctx.slotFor("ip");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("tpi");
_s3 = ctx.slotFor("u");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("px");
_s6 = ctx.slotFor("pz");
_s7 = ctx.slotFor("py");
_s8 = ctx.slotFor("j");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("ox");
_s11 = ctx.slotFor("oy");
_s12 = ctx.slotFor("oz");
_s13 = ctx.slotFor("cy");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("x1");
_s16 = ctx.slotFor("z1");
_s17 = ctx.slotFor("cx");
_s18 = ctx.slotFor("sx");
_s19 = ctx.slotFor("y2");
_s20 = ctx.slotFor("z2");
_s21 = ctx.slotFor("cz");
_s22 = ctx.slotFor("sz");
_s23 = ctx.slotFor("x3");
_s24 = ctx.slotFor("y3");
_s25 = ctx.slotFor("dt");
_s26 = ctx.slotFor("af");
_s27 = ctx.slotFor("ti");
_s28 = ctx.slotFor("red");
_s29 = ctx.slotFor("cg");
_s30 = ctx.slotFor("green");
_s31 = ctx.slotFor("cb");
_s32 = ctx.slotFor("blue");
_s33 = ctx.slotFor("cr");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (20.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) * (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((ctx.values[_s3])))) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((ctx.values[_s3])))) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t0 = (100.0f)) != 0f ? ((((((((((ctx.values[_s5])) * (10.1f))) + ((((ctx.values[_s7])) * (11.1f))))) + ((((ctx.values[_s6])) * (13.1f))))) * (100.0f))) % _t0 : 0f)) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.1f) + ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s8]), 0.0f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) - (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s6])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * ((ctx.values[_s14])))) + ((((ctx.values[_s6])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s7])) * ((ctx.values[_s17])))) - ((((ctx.values[_s16])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s7])) * ((ctx.values[_s18])))) + ((((ctx.values[_s16])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s15])) * ((ctx.values[_s21])))) - ((((ctx.values[_s19])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s15])) * ((ctx.values[_s22])))) + ((((ctx.values[_s19])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s20])) > (0.01f)) ? 1f : 0f)) != 0f ? (((_t1 = ((ctx.values[_s20]))) != 0f ? (1.0f) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s25])) != 0f ? ((((ctx.values[_s23])) * ((ctx.values[_s25])))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s25])) != 0f ? ((((((ctx.values[_s24])) * ((ctx.values[_s25])))) * ((ctx.values[_s26])))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((ctx.values[_s25])) * (0.2f))) + ((((EelRuntime.sqr((ctx.values[_s27])))) * (0.3f))))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s25])) * ((((((ctx.values[_s0])) * (0.75f))) + (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s28])) * ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s28])) * ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) * ((ctx.values[_s33]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("ox");
_s3 = ctx.slotFor("oy");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("ot");
_s6 = ctx.slotFor("rz");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rx");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("cz");
_s14 = ctx.slotFor("sz");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("w");
_s19 = ctx.slotFor("af");
_s20 = ctx.slotFor("ip");
_s21 = ctx.slotFor("hu");
_s22 = ctx.slotFor("cr");
_s23 = ctx.slotFor("cg");
_s24 = ctx.slotFor("cb");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (0.02f))) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s1])))) * (((float) Math.cos((((((ctx.values[_s1])) * (0.379f))) + (1.0f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.141f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((((float) Math.sin((((ctx.values[_s1])) * (0.91f))))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.71f))))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((((-((ctx.values[_s1])))) * (0.41f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s1])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((_t0 = (((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))) != 0f ? (0.4f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.sin((((ctx.values[_s1])) * (0.14f))))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.471f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(((float) Math.atan2((-((ctx.values[_s2]))), (ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((((ctx.values[_s3])) - (0.2f)), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((ctx.values[_s17]))) != 0f ? ((ctx.values[_s18])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.min(1.0f, ((((((float) Math.sin((ctx.values[_s21])))) * (0.5f))) + (1.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.min(1.0f, ((((((float) Math.sin((((ctx.values[_s21])) + (2.09f))))) * (0.5f))) + (1.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (Math.min(1.0f, ((((((float) Math.sin((((ctx.values[_s21])) + (4.18f))))) * (0.5f))) + (1.2f)))))));
}
}
public static final class P39 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("hu");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.rand(ctx, 628.0f))) * (0.01f)))));
}
}
public static final class P40 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("mf");
_s3 = ctx.slotFor("mt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
}
