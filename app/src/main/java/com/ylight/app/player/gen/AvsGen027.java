package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen027 {
private AvsGen027() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Zevensoft - Ocean4.avs|F0|0", new P0());
m.put("Community Picks/Zevensoft - Ocean4.avs|F0|1", new P1());
m.put("Community Picks/Zevensoft - Ocean4.avs|F0|3", new P2());
m.put("Community Picks/Zevensoft - Ocean4.avs|F1.0|1", new P3());
m.put("Community Picks/Zevensoft - Ocean4.avs|F1.1|0", new P4());
m.put("Community Picks/Zevensoft - Ocean4.avs|F1.1|1", new P5());
m.put("Community Picks/Zevensoft - Ocean4.avs|F1.1|2", new P6());
m.put("Community Picks/Zevensoft - Ocean4.avs|F1.1|3", new P7());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.1|0", new P8());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.1|1", new P9());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.1|2", new P10());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.1|3", new P11());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.2.0|1", new P12());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.2.1|0", new P13());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.2.1|1", new P14());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.2.1|2", new P15());
m.put("Community Picks/Zevensoft - Ocean4.avs|F2.2.1|3", new P16());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.2|0", new P17());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.2|1", new P18());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.2|3", new P19());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.3|0", new P20());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.3|1", new P21());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.3|3", new P22());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.4|0", new P23());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.4|1", new P24());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.4|3", new P25());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.5|0", new P26());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.5|1", new P27());
m.put("Community Picks/Zevensoft - Ocean4.avs|F3.5|3", new P28());
m.put("Community Picks/Zevensoft - Ocean4.avs|F5|0", new P29());
m.put("Community Picks/Zevensoft - Ocean4.avs|F5|1", new P30());
m.put("Community Picks/Zevensoft - Ocean4.avs|F5|3", new P31());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.1|0", new P32());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.1|1", new P33());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.1|2", new P34());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.1|3", new P35());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.2|0", new P36());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.2|1", new P37());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.2|2", new P38());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.2|3", new P39());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.3|0", new P40());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.3|1", new P41());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.3|2", new P42());
m.put("Community Picks/Zevensoft - Ocean4.avs|F6.3|3", new P43());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lx");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("cang");
_s5 = ctx.slotFor("b1");
_s6 = ctx.slotFor("b2");
_s7 = ctx.slotFor("r1");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("r2");
_s10 = ctx.slotFor("g1");
_s11 = ctx.slotFor("g2");
_s12 = ctx.slotFor("blue");
_s13 = ctx.slotFor("red");
_s14 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.max((((((ctx.values[_s4])) - (0.5f))) * (2.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((Math.max((ctx.values[_s4]), 0.0f))) + ((Math.max((((-((ctx.values[_s4])))) * (0.5f)), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s4])) - (0.5f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((Math.max((((Math.abs((ctx.values[_s8])))) - (0.5f)), 0.0f))) + ((Math.max((ctx.values[_s4]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s4])) - (0.5f))) * (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((Math.max((((Math.abs((ctx.values[_s8])))) - (0.8f)), 0.0f))) + ((Math.max((ctx.values[_s4]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s2])) * ((((ctx.values[_s5])) - ((ctx.values[_s6])))))) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s2])) * ((((ctx.values[_s7])) - ((ctx.values[_s9])))))) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s2])) * ((((ctx.values[_s10])) - ((ctx.values[_s11])))))) + ((ctx.values[_s11]))))));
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
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("lx");
_s3 = ctx.slotFor("j");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("ang");
_s6 = ctx.slotFor("cang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s3])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((ctx.values[_s3])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.cos((((ctx.values[_s3])) * ((ctx.values[_s4]))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s1 = ctx.slotFor("bt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(1.0f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bi");
_s1 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.1f))) + ((((ctx.values[_s1])) * (0.9f)))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.spec, 0.1f, 0.1f) * 0.5f)) * (0.5f))) + (0.1f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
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
_s0 = ctx.slotFor("lr");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("p1");
_s4 = ctx.slotFor("tt");
_s5 = ctx.slotFor("p2");
_s6 = ctx.slotFor("p3");
_s7 = ctx.slotFor("lb");
_s8 = ctx.slotFor("xo");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("yo");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("j");
_s13 = ctx.slotFor("fb");
_s14 = ctx.slotFor("red");
_s15 = ctx.slotFor("green");
_s16 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2])))))) * ((ctx.values[_s3])))) + (((((float) Math.sin((((((ctx.values[_s1])) + ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s5])))))) + (((((float) Math.sin((((((ctx.values[_s1])) - ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s6])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s2])))))) * ((ctx.values[_s0])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (2.0f))))) * ((ctx.values[_s0])))) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((Math.abs((((ctx.values[_s12])) + (2.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((0.0625f) * ((ctx.values[_s7])))) * (1.0f))) * (((1.0f) - (((((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s8])) * ((ctx.values[_s8])))) * (0.25f))) + ((((ctx.values[_s10])) * ((ctx.values[_s10]))))))))) * (0.5f))))))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s14])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) * (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("cang");
_s4 = ctx.slotFor("xo");
_s5 = ctx.slotFor("yo");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("p1");
_s9 = ctx.slotFor("p1t");
_s10 = ctx.slotFor("p2");
_s11 = ctx.slotFor("p2t");
_s12 = ctx.slotFor("p3");
_s13 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (4.0f)) ? 1f : 0f)) != 0f ? ((((-(4.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s8])) * (9.0f))) + ((ctx.values[_s9])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) * (9.0f))) + ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s12])) * (9.0f))) + ((ctx.values[_s13])))) * (0.1f)))));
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
_s0 = ctx.slotFor("p1t");
_s1 = ctx.slotFor("p2t");
_s2 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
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
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("fs");
_s4 = ctx.slotFor("fov");
_s5 = ctx.slotFor("td");
_s6 = ctx.slotFor("tt");
_s7 = ctx.slotFor("j");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.005f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (3.0f)) != 0f ? (2.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("bt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(1.0f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bi");
_s1 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.1f))) + ((((ctx.values[_s1])) * (0.9f)))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.spec, 0.1f, 0.1f) * 0.5f)) * (0.5f))) + (0.1f)))));
}
}
public static final class P16 implements Eel.Program {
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
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("sp");
_s9 = ctx.slotFor("tx");
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("ty");
_s12 = ctx.slotFor("yp");
_s13 = ctx.slotFor("y");
_s14 = ctx.slotFor("l");
_s15 = ctx.slotFor("j");
_s16 = ctx.slotFor("ll");
_s17 = ctx.slotFor("rr");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("gr");
_s20 = ctx.slotFor("green");
_s21 = ctx.slotFor("br");
_s22 = ctx.slotFor("blue");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2000.0f)) != 0f ? ((((((((ctx.values[_s0])) * (28626.0f))) + (4120.0f))) + ((ctx.values[_s1])))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (2000.0f)) != 0f ? ((((((ctx.values[_s1])) * (98387.0f))) + (((5311.0f) * ((ctx.values[_s2])))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (2000.0f)) != 0f ? ((((((((ctx.values[_s2])) * (43198.0f))) + (6421.0f))) - ((ctx.values[_s0])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (1000.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (1000.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (1000.0f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t6 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s4])))))))))) != 0f ? (1.0f) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t7 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((ctx.values[_s3])) + ((ctx.values[_s9])))) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t8 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((((ctx.values[_s5])) + ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))) / _t8 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f)) != 0f ? (((((1.0f) - (((_t9 = (2.0f)) != 0f ? ((ctx.values[_s4])) / _t9 : 0f)))) - ((ctx.values[_s7])))) : ((-(10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((Math.abs((((ctx.values[_s15])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s17])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s19])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s21])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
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
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("br");
_s4 = ctx.slotFor("gr");
_s5 = ctx.slotFor("rr");
_s6 = ctx.slotFor("ty");
_s7 = ctx.slotFor("tx");
_s8 = ctx.slotFor("ba");
_s9 = ctx.slotFor("sxt");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("syt");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("szt");
_s14 = ctx.slotFor("sz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + (0.01f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t3 = (200.0f)) != 0f ? ((-((EelRuntime.rand(ctx, 100.0f))))) / _t3 : 0f)) - (0.5f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t4 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f)) - (1.0f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((Math.abs((((ctx.values[_s0])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s8]), 0.0f))) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s1])))) : ((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ba");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("syt");
_s7 = ctx.slotFor("szt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.rand(ctx, 200.0f)))));
}
}
public static final class P20 implements Eel.Program {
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
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("sp");
_s9 = ctx.slotFor("tx");
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("ty");
_s12 = ctx.slotFor("yp");
_s13 = ctx.slotFor("y");
_s14 = ctx.slotFor("l");
_s15 = ctx.slotFor("j");
_s16 = ctx.slotFor("ll");
_s17 = ctx.slotFor("rr");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("gr");
_s20 = ctx.slotFor("green");
_s21 = ctx.slotFor("br");
_s22 = ctx.slotFor("blue");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2000.0f)) != 0f ? ((((((((ctx.values[_s0])) * (28626.0f))) + (4120.0f))) + ((ctx.values[_s1])))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (2000.0f)) != 0f ? ((((((ctx.values[_s1])) * (98387.0f))) + (((5311.0f) * ((ctx.values[_s2])))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (2000.0f)) != 0f ? ((((((((ctx.values[_s2])) * (43198.0f))) + (6421.0f))) - ((ctx.values[_s0])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (1000.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (1000.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (1000.0f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t6 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s4])))))))))) != 0f ? (1.0f) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t7 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((ctx.values[_s3])) + ((ctx.values[_s9])))) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t8 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((((ctx.values[_s5])) + ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))) / _t8 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f)) != 0f ? (((((1.0f) - (((_t9 = (2.0f)) != 0f ? ((ctx.values[_s4])) / _t9 : 0f)))) - ((ctx.values[_s7])))) : ((-(10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((Math.abs((((ctx.values[_s15])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s17])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s19])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s21])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("br");
_s4 = ctx.slotFor("gr");
_s5 = ctx.slotFor("rr");
_s6 = ctx.slotFor("ty");
_s7 = ctx.slotFor("tx");
_s8 = ctx.slotFor("ba");
_s9 = ctx.slotFor("sxt");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("syt");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("szt");
_s14 = ctx.slotFor("sz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + (0.01f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t3 = (200.0f)) != 0f ? ((-((EelRuntime.rand(ctx, 100.0f))))) / _t3 : 0f)) - (0.5f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t4 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f)) - (1.0f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((Math.abs((((ctx.values[_s0])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s8]), 0.0f))) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s1])))) : ((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ba");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("syt");
_s7 = ctx.slotFor("szt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.rand(ctx, 200.0f)))));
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
private int _s20;
private int _s21;
private int _s22;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("sp");
_s9 = ctx.slotFor("tx");
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("ty");
_s12 = ctx.slotFor("yp");
_s13 = ctx.slotFor("y");
_s14 = ctx.slotFor("l");
_s15 = ctx.slotFor("j");
_s16 = ctx.slotFor("ll");
_s17 = ctx.slotFor("rr");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("gr");
_s20 = ctx.slotFor("green");
_s21 = ctx.slotFor("br");
_s22 = ctx.slotFor("blue");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2000.0f)) != 0f ? ((((((((ctx.values[_s0])) * (28626.0f))) + (4120.0f))) + ((ctx.values[_s1])))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (2000.0f)) != 0f ? ((((((ctx.values[_s1])) * (98387.0f))) + (((5311.0f) * ((ctx.values[_s2])))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (2000.0f)) != 0f ? ((((((((ctx.values[_s2])) * (43198.0f))) + (6421.0f))) - ((ctx.values[_s0])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (1000.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (1000.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (1000.0f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t6 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s4])))))))))) != 0f ? (1.0f) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t7 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((ctx.values[_s3])) + ((ctx.values[_s9])))) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t8 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((((ctx.values[_s5])) + ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))) / _t8 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f)) != 0f ? (((((1.0f) - (((_t9 = (2.0f)) != 0f ? ((ctx.values[_s4])) / _t9 : 0f)))) - ((ctx.values[_s7])))) : ((-(10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((Math.abs((((ctx.values[_s15])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s17])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s19])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s21])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
}
}
public static final class P24 implements Eel.Program {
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
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("br");
_s4 = ctx.slotFor("gr");
_s5 = ctx.slotFor("rr");
_s6 = ctx.slotFor("ty");
_s7 = ctx.slotFor("tx");
_s8 = ctx.slotFor("ba");
_s9 = ctx.slotFor("sxt");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("syt");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("szt");
_s14 = ctx.slotFor("sz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + (0.01f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t3 = (200.0f)) != 0f ? ((-((EelRuntime.rand(ctx, 100.0f))))) / _t3 : 0f)) - (0.5f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t4 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f)) - (1.0f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((Math.abs((((ctx.values[_s0])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s8]), 0.0f))) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s1])))) : ((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ba");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("syt");
_s7 = ctx.slotFor("szt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.rand(ctx, 200.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("z1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("sp");
_s9 = ctx.slotFor("tx");
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("ty");
_s12 = ctx.slotFor("yp");
_s13 = ctx.slotFor("y");
_s14 = ctx.slotFor("l");
_s15 = ctx.slotFor("j");
_s16 = ctx.slotFor("ll");
_s17 = ctx.slotFor("rr");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("gr");
_s20 = ctx.slotFor("green");
_s21 = ctx.slotFor("br");
_s22 = ctx.slotFor("blue");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2000.0f)) != 0f ? ((((((((ctx.values[_s0])) * (28626.0f))) + (4120.0f))) + ((ctx.values[_s1])))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (2000.0f)) != 0f ? ((((((ctx.values[_s1])) * (98387.0f))) + (((5311.0f) * ((ctx.values[_s2])))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (2000.0f)) != 0f ? ((((((((ctx.values[_s2])) * (43198.0f))) + (6421.0f))) - ((ctx.values[_s0])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (1000.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (1000.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (1000.0f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t6 = (((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s4])))))))))) != 0f ? (1.0f) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * ((ctx.values[_s6])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t7 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((ctx.values[_s3])) + ((ctx.values[_s9])))) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t8 = ((((ctx.values[_s4])) + (2.0f)))) != 0f ? ((((((ctx.values[_s5])) + ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12])))))) / _t8 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f)) != 0f ? (((((1.0f) - (((_t9 = (2.0f)) != 0f ? ((ctx.values[_s4])) / _t9 : 0f)))) - ((ctx.values[_s7])))) : ((-(10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((Math.abs((((ctx.values[_s15])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s17])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s19])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s14])) * ((ctx.values[_s21])))) * ((ctx.values[_s16])))) + (((((float) Math.pow(((1.0f) - ((ctx.values[_s7]))), 6.0f))) * ((ctx.values[_s16]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("br");
_s4 = ctx.slotFor("gr");
_s5 = ctx.slotFor("rr");
_s6 = ctx.slotFor("ty");
_s7 = ctx.slotFor("tx");
_s8 = ctx.slotFor("ba");
_s9 = ctx.slotFor("sxt");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("syt");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("szt");
_s14 = ctx.slotFor("sz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + (0.01f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t3 = (200.0f)) != 0f ? ((-((EelRuntime.rand(ctx, 100.0f))))) / _t3 : 0f)) - (0.5f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((_t4 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f)) - (1.0f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((Math.abs((((ctx.values[_s0])) + (0.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s8]), 0.0f))) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s1])))) : ((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
}
}
public static final class P28 implements Eel.Program {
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
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ba");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("syt");
_s7 = ctx.slotFor("szt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.rand(ctx, 200.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("cr");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dz");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("dy");
_s7 = ctx.slotFor("k");
_s8 = ctx.slotFor("oz");
_s9 = ctx.slotFor("yo");
_s10 = ctx.slotFor("xo");
_s11 = ctx.slotFor("myo");
_s12 = ctx.slotFor("myo2");
_s13 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (((float) Math.cos((((ctx.values[_s1])) * ((ctx.values[_s2])))))))) - (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((0.5f) * (((float) Math.cos((((ctx.values[_s1])) * ((ctx.values[_s2])))))))) + ((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.abs(((_t0 = ((ctx.values[_s6]))) != 0f ? (0.5f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((((((((((((ctx.values[_s4])) * ((ctx.values[_s7])))) * (2.0f))) + ((((ctx.values[_s8])) * (2.0f))))) + ((((((ctx.values[_s3])) * ((ctx.values[_s7])))) * (1.0f))))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t1 = ((ctx.values[_s7]))) != 0f ? (((float) Math.sin((((((((((((ctx.values[_s4])) * ((ctx.values[_s7])))) * (5.0f))) + ((((ctx.values[_s8])) * (4.0f))))) + ((((((ctx.values[_s3])) * ((ctx.values[_s7])))) * (2.0f))))) * ((ctx.values[_s2])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((((((((((((((ctx.values[_s4])) * ((ctx.values[_s7])))) * (1.0f))) + ((((ctx.values[_s8])) * (4.0f))))) + ((((((ctx.values[_s3])) * ((ctx.values[_s7])))) * (4.0f))))) - ((((ctx.values[_s8])) * (10.0f))))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((((((((((((((ctx.values[_s4])) * ((ctx.values[_s7])))) * (5.0f))) + ((((ctx.values[_s8])) * (4.0f))))) + ((((((ctx.values[_s3])) * ((ctx.values[_s7])))) * (3.0f))))) - ((((ctx.values[_s8])) * (20.0f))))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t2 = (3.0f)) != 0f ? ((((((ctx.values[_s9])) + ((ctx.values[_s11])))) + ((ctx.values[_s12])))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s5])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) + ((((ctx.values[_s10])) * (0.1f))))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + ((((ctx.values[_s9])) * (0.1f))))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (Math.max(((4.0f) - ((((ctx.values[_s7])) * (0.25f)))), 0.0f)))));
}
}
public static final class P30 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oz");
_s1 = ctx.slotFor("cr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.02f))) : ((((ctx.values[_s0])) + (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + (0.002f))) : ((((ctx.values[_s1])) + (0.001f)))))));
}
}
public static final class P31 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P32 implements Eel.Program {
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
_s0 = ctx.slotFor("lr");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("p1");
_s4 = ctx.slotFor("tt");
_s5 = ctx.slotFor("p2");
_s6 = ctx.slotFor("p3");
_s7 = ctx.slotFor("lb");
_s8 = ctx.slotFor("xo");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("yo");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("j");
_s13 = ctx.slotFor("fb");
_s14 = ctx.slotFor("red");
_s15 = ctx.slotFor("green");
_s16 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2])))))) * ((ctx.values[_s3])))) + (((((float) Math.sin((((((ctx.values[_s1])) + ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s5])))))) + (((((float) Math.sin((((((ctx.values[_s1])) - ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s6])))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s2])))))) * ((ctx.values[_s0])))) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (2.0f))))) * ((ctx.values[_s0])))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((Math.abs((((ctx.values[_s12])) + (2.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((-((ctx.values[_s10])))) > (0.5f)) ? 1f : 0f)) != 0f ? (((((((0.0625f) * ((ctx.values[_s7])))) * (1.0f))) * (((1.0f) - (((((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s8])) * ((ctx.values[_s8])))) * (0.25f))) + ((((ctx.values[_s10])) * ((ctx.values[_s10]))))))))) * (0.5f))))))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s14])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) * (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("cang");
_s4 = ctx.slotFor("xo");
_s5 = ctx.slotFor("yo");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("p1");
_s9 = ctx.slotFor("p1t");
_s10 = ctx.slotFor("p2");
_s11 = ctx.slotFor("p2t");
_s12 = ctx.slotFor("p3");
_s13 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (4.0f)) ? 1f : 0f)) != 0f ? ((((-(4.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s8])) * (9.0f))) + ((ctx.values[_s9])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) * (9.0f))) + ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s12])) * (9.0f))) + ((ctx.values[_s13])))) * (0.1f)))));
}
}
public static final class P34 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p1t");
_s1 = ctx.slotFor("p2t");
_s2 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("fs");
_s4 = ctx.slotFor("fov");
_s5 = ctx.slotFor("td");
_s6 = ctx.slotFor("tt");
_s7 = ctx.slotFor("j");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.005f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (3.0f)) != 0f ? (2.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
}
}
public static final class P36 implements Eel.Program {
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
_s0 = ctx.slotFor("lr");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("p1");
_s4 = ctx.slotFor("tt");
_s5 = ctx.slotFor("p2");
_s6 = ctx.slotFor("p3");
_s7 = ctx.slotFor("lb");
_s8 = ctx.slotFor("xo");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("yo");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("j");
_s13 = ctx.slotFor("fb");
_s14 = ctx.slotFor("red");
_s15 = ctx.slotFor("green");
_s16 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2])))))) * ((ctx.values[_s3])))) + (((((float) Math.sin((((((ctx.values[_s1])) + ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s5])))))) + (((((float) Math.sin((((((ctx.values[_s1])) - ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s6])))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s2])))))) * ((ctx.values[_s0])))) - ((((ctx.values[_s8])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (2.0f))))) * ((ctx.values[_s0])))) - ((((ctx.values[_s10])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((Math.abs((((ctx.values[_s12])) + (2.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((-((ctx.values[_s10])))) > (0.5f)) ? 1f : 0f)) != 0f ? (((((((0.0625f) * ((ctx.values[_s7])))) * (1.0f))) * (((1.0f) - (((((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s8])) * ((ctx.values[_s8])))) * (0.25f))) + ((((ctx.values[_s10])) * ((ctx.values[_s10]))))))))) * (0.5f))))))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s14])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) * (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("cang");
_s4 = ctx.slotFor("xo");
_s5 = ctx.slotFor("yo");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("p1");
_s9 = ctx.slotFor("p1t");
_s10 = ctx.slotFor("p2");
_s11 = ctx.slotFor("p2t");
_s12 = ctx.slotFor("p3");
_s13 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (4.0f)) ? 1f : 0f)) != 0f ? ((((-(4.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s8])) * (9.0f))) + ((ctx.values[_s9])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) * (9.0f))) + ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s12])) * (9.0f))) + ((ctx.values[_s13])))) * (0.1f)))));
}
}
public static final class P38 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p1t");
_s1 = ctx.slotFor("p2t");
_s2 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("fs");
_s4 = ctx.slotFor("fov");
_s5 = ctx.slotFor("td");
_s6 = ctx.slotFor("tt");
_s7 = ctx.slotFor("j");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.005f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (3.0f)) != 0f ? (2.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
}
}
public static final class P40 implements Eel.Program {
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
_s0 = ctx.slotFor("lr");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("p1");
_s4 = ctx.slotFor("tt");
_s5 = ctx.slotFor("p2");
_s6 = ctx.slotFor("p3");
_s7 = ctx.slotFor("lb");
_s8 = ctx.slotFor("xo");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("yo");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("j");
_s13 = ctx.slotFor("fb");
_s14 = ctx.slotFor("red");
_s15 = ctx.slotFor("green");
_s16 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2])))))) * ((ctx.values[_s3])))) + (((((float) Math.sin((((((ctx.values[_s1])) + ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s5])))))) + (((((float) Math.sin((((((ctx.values[_s1])) - ((ctx.values[_s4])))) * ((ctx.values[_s2])))))) * ((ctx.values[_s6])))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s2])))))) * ((ctx.values[_s0])))) + ((((ctx.values[_s8])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (2.0f))))) * ((ctx.values[_s0])))) + ((((ctx.values[_s10])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((Math.abs((((ctx.values[_s12])) + (2.5f))))) < (0.5f)) ? 1f : 0f)) != 0f ? (((((((-((ctx.values[_s10])))) > (0.5f)) ? 1f : 0f)) != 0f ? (((((((0.0625f) * ((ctx.values[_s7])))) * (1.0f))) * (((1.0f) - (((((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s8])) * ((ctx.values[_s8])))) * (0.25f))) + ((((ctx.values[_s10])) * ((ctx.values[_s10]))))))))) * (0.5f))))))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s14])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) * (0.5f)))));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("cang");
_s4 = ctx.slotFor("xo");
_s5 = ctx.slotFor("yo");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("p1");
_s9 = ctx.slotFor("p1t");
_s10 = ctx.slotFor("p2");
_s11 = ctx.slotFor("p2t");
_s12 = ctx.slotFor("p3");
_s13 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (4.0f)) ? 1f : 0f)) != 0f ? ((((-(4.0f))) + (0.002f))) : ((((ctx.values[_s0])) + (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s8])) * (9.0f))) + ((ctx.values[_s9])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) * (9.0f))) + ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s12])) * (9.0f))) + ((ctx.values[_s13])))) * (0.1f)))));
}
}
public static final class P42 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p1t");
_s1 = ctx.slotFor("p2t");
_s2 = ctx.slotFor("p3t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) * (0.005f))) + (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("fs");
_s4 = ctx.slotFor("fov");
_s5 = ctx.slotFor("td");
_s6 = ctx.slotFor("tt");
_s7 = ctx.slotFor("j");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.005f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (-(0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (3.0f)) != 0f ? (2.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
}
}
}
