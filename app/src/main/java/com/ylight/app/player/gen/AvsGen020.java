package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen020 {
private AvsGen020() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.1|0", new P0());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.1|1", new P1());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.1|2", new P2());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.1|3", new P3());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.2|0", new P4());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.2|1", new P5());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.2|2", new P6());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.2|3", new P7());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.4|0", new P8());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.4|2", new P10());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.4|3", new P11());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.5|0", new P12());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.5|2", new P14());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.5|3", new P15());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.7|0", new P16());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.7|2", new P18());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.7|3", new P19());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.8|0", new P20());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.8|2", new P22());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.8|3", new P23());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.9|0", new P24());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.9|2", new P26());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.9|3", new P27());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.10|0", new P28());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.10|2", new P30());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.10|3", new P31());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.11|0", new P32());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.11|2", new P34());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.11|3", new P35());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.12|0", new P36());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.12|2", new P38());
m.put("Community Picks/UnConeD - Daedalus.avs|F1.0.12|3", new P39());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sd1");
_s1 = ctx.slotFor("sd2");
_s2 = ctx.slotFor("sd3");
_s3 = ctx.slotFor("xo");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yo");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("d");
_s8 = ctx.slotFor("i");
_s9 = ctx.slotFor("pi");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1000.0f)) != 0f ? ((((((ctx.values[_s0])) * (11.0f))) + (71.0f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (1000.0f)) != 0f ? ((((((((ctx.values[_s1])) * (27.0f))) + (155.0f))) + ((((Math.abs(((float) Math.cos((ctx.values[_s2])))))) * (500.0f))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (1000.0f)) != 0f ? ((((((ctx.values[_s2])) * (13.0f))) + (708.0f))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (0.002f))) - (1.0f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s1])) * (0.002f))) - (1.0f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((Math.abs((ctx.values[_s4])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) - ((((EelRuntime.sgn((ctx.values[_s4])))) * (2.0f))))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((Math.abs((ctx.values[_s6])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s6])) - ((((EelRuntime.sgn((ctx.values[_s6])))) * (2.0f))))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s4])))) + ((EelRuntime.sqr((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.sqr(((_t3 = (((float) Math.sin((ctx.values[_s7]))))) != 0f ? ((ctx.values[_s7])) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((((ctx.values[_s8])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s10]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ssd1");
_s1 = ctx.slotFor("sd1");
_s2 = ctx.slotFor("ssd2");
_s3 = ctx.slotFor("sd2");
_s4 = ctx.slotFor("ssd3");
_s5 = ctx.slotFor("sd3");
_s6 = ctx.slotFor("dd");
_s7 = ctx.slotFor("dr");
_s8 = ctx.slotFor("xo");
_s9 = ctx.slotFor("yo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1000.0f)) != 0f ? ((((((ctx.values[_s0])) * (11.0f))) + (71.0f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t1 = (1000.0f)) != 0f ? ((((((((ctx.values[_s2])) * (27.0f))) + (155.0f))) + ((((Math.abs(((float) Math.cos((ctx.values[_s4])))))) * (500.0f))))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (1000.0f)) != 0f ? ((((((ctx.values[_s4])) * (13.0f))) + (708.0f))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((float) Math.sin((((ctx.values[_s7])) - ((ctx.values[_s6])))))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((float) Math.cos((ctx.values[_s6])))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((float) Math.sin((ctx.values[_s6])))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((Math.abs((ctx.values[_s8])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s8])) - ((((EelRuntime.sgn((ctx.values[_s8])))) * (2.0f))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((Math.abs((ctx.values[_s9])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s9])) - ((((EelRuntime.sgn((ctx.values[_s9])))) * (2.0f))))) : ((ctx.values[_s9]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 628.0f))) * (0.01f)))));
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
_s1 = ctx.slotFor("ssd1");
_s2 = ctx.slotFor("ssd2");
_s3 = ctx.slotFor("ssd3");
_s4 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 30.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 123.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 44.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 771.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gx");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gy");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("cr");
_s9 = ctx.slotFor("sr");
_s10 = ctx.slotFor("y");
_s11 = ctx.slotFor("d");
_s12 = ctx.slotFor("af");
_s13 = ctx.slotFor("i");
_s14 = ctx.slotFor("cv");
_s15 = ctx.slotFor("g");
_s16 = ctx.slotFor("red");
_s17 = ctx.slotFor("green");
_s18 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((0.6f) * ((ctx.values[_s2])))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s6])) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s8])))) - ((((ctx.values[_s4])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s2])) * ((ctx.values[_s9])))) + ((((ctx.values[_s4])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s6])))) + ((EelRuntime.sqr((ctx.values[_s10])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t0 = ((ctx.values[_s11]))) != 0f ? (((float) Math.sin((ctx.values[_s11])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s6])) * ((ctx.values[_s11])))) * (0.2f))) + (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((((ctx.values[_s10])) * ((ctx.values[_s11])))) * (0.2f))) * ((ctx.values[_s12])))) - (0.65f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s13]), 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == ((((ctx.values[_s15])) - (1.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + (1.0f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s14]))));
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
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("h");
_s1 = ctx.slotFor("w");
_s2 = ctx.slotFor("af");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("gy");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("tm");
_s8 = ctx.slotFor("lasttime");
_s9 = ctx.slotFor("dec");
_s10 = ctx.slotFor("rfz");
_s11 = ctx.slotFor("rgz");
_s12 = ctx.slotFor("rhz");
_s13 = ctx.slotFor("cr");
_s14 = ctx.slotFor("sr");
_s15 = ctx.slotFor("mfx");
_s16 = ctx.slotFor("mgx");
_s17 = ctx.slotFor("mfy");
_s18 = ctx.slotFor("mgy");
_s19 = ctx.slotFor("mhx");
_s20 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.pow(0.95f, ((30.0f) * ((((ctx.values[_s7])) - ((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s10])) + ((((((ctx.values[_s11])) - ((ctx.values[_s10])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) + ((((((ctx.values[_s12])) - ((ctx.values[_s11])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) + ((((((ctx.values[_s16])) - ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s17])) + ((((((ctx.values[_s18])) - ((ctx.values[_s17])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s16])) + ((((((ctx.values[_s19])) - ((ctx.values[_s16])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s18])) + ((((((ctx.values[_s20])) - ((ctx.values[_s18])))) * ((ctx.values[_s9]))))))));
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
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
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
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("md");
_s8 = ctx.slotFor("rfz");
_s9 = ctx.slotFor("mgx");
_s10 = ctx.slotFor("mgy");
_s11 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s0])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((EelRuntime.nz((ctx.values[_s7]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gx");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gy");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("esy");
_s9 = ctx.slotFor("esx");
_s10 = ctx.slotFor("cr");
_s11 = ctx.slotFor("sr");
_s12 = ctx.slotFor("y");
_s13 = ctx.slotFor("md");
_s14 = ctx.slotFor("t");
_s15 = ctx.slotFor("cv");
_s16 = ctx.slotFor("g");
_s17 = ctx.slotFor("red");
_s18 = ctx.slotFor("green");
_s19 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s10])))) - ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) + ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((Math.abs(((((((float) Math.sin((((((((ctx.values[_s13])) != 0f ? ((ctx.values[_s3])) : ((ctx.values[_s0])))) * (7.0f))) + ((ctx.values[_s14])))))) * (0.5f))) + (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == ((((ctx.values[_s16])) - (1.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + (1.0f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s15]))));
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
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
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
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("md");
_s8 = ctx.slotFor("rfz");
_s9 = ctx.slotFor("mgx");
_s10 = ctx.slotFor("mgy");
_s11 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s0])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((EelRuntime.nz((ctx.values[_s7]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("esy");
_s9 = ctx.slotFor("esx");
_s10 = ctx.slotFor("cr");
_s11 = ctx.slotFor("sr");
_s12 = ctx.slotFor("y");
_s13 = ctx.slotFor("md");
_s14 = ctx.slotFor("t");
_s15 = ctx.slotFor("cv");
_s16 = ctx.slotFor("g");
_s17 = ctx.slotFor("red");
_s18 = ctx.slotFor("green");
_s19 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s10])))) - ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) + ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((Math.abs(((((((float) Math.sin((((((((ctx.values[_s13])) != 0f ? ((ctx.values[_s3])) : ((ctx.values[_s0])))) * (7.0f))) + ((ctx.values[_s14])))))) * (0.5f))) + (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) == ((((ctx.values[_s16])) - (1.0f)))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s3])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) + (1.0f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s15]))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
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
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("md");
_s8 = ctx.slotFor("rfz");
_s9 = ctx.slotFor("mgx");
_s10 = ctx.slotFor("mgy");
_s11 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s0])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((EelRuntime.nz((ctx.values[_s7]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("i");
_s14 = ctx.slotFor("pi");
_s15 = ctx.slotFor("ti");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s13])) + (0.125f))) * ((ctx.values[_s14])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s15])) * (0.05f))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((float) Math.cos((ctx.values[_s13])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((float) Math.sin((ctx.values[_s13])))) * ((ctx.values[_s2])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.575f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("i");
_s14 = ctx.slotFor("pi");
_s15 = ctx.slotFor("ti");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s13])) + (0.125f))) * ((ctx.values[_s14])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s15])) * (0.05f))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((float) Math.cos((ctx.values[_s13])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((float) Math.sin((ctx.values[_s13])))) * ((ctx.values[_s2])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.575f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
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
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("i");
_s14 = ctx.slotFor("pi");
_s15 = ctx.slotFor("ti");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s13])) + (0.125f))) * ((ctx.values[_s14])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s15])) * (0.05f))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((float) Math.cos((ctx.values[_s13])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((float) Math.sin((ctx.values[_s13])))) * ((ctx.values[_s2])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.575f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("ti");
_s14 = ctx.slotFor("ph");
_s15 = ctx.slotFor("i");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s13])) * (0.05f))) + (0.1f))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((((ctx.values[_s14])) == (0.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (5.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (3.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (7.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s15])) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((((ctx.values[_s2])) * ((ctx.values[_s16])))) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((EelRuntime.nz(((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) + (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f))))) ? 0f : 1f)) != 0f ? (((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.875f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
}
}
public static final class P31 implements Eel.Program {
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 8.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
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
private int _s17;
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("ti");
_s14 = ctx.slotFor("ph");
_s15 = ctx.slotFor("i");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s13])) * (0.05f))) + (0.1f))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((((ctx.values[_s14])) == (0.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (5.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (3.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (7.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s15])) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((((ctx.values[_s2])) * ((ctx.values[_s16])))) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((EelRuntime.nz(((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) + (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f))))) ? 0f : 1f)) != 0f ? (((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.875f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 8.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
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
private int _s17;
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gy");
_s1 = ctx.slotFor("ig");
_s2 = ctx.slotFor("px");
_s3 = ctx.slotFor("gx");
_s4 = ctx.slotFor("py");
_s5 = ctx.slotFor("mhx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("mhy");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("esy");
_s10 = ctx.slotFor("esx");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
_s13 = ctx.slotFor("ti");
_s14 = ctx.slotFor("ph");
_s15 = ctx.slotFor("i");
_s16 = ctx.slotFor("af");
_s17 = ctx.slotFor("jk");
_s18 = ctx.slotFor("red");
_s19 = ctx.slotFor("green");
_s20 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s3])) * ((ctx.values[_s1])))) * (1.2f))) - (0.2f))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2])))))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((2.0f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.5f))))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s2])))) - ((((ctx.values[_s4])) * ((ctx.values[_s4])))))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.3f) * ((ctx.values[_s2])))) * ((ctx.values[_s4])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s6])) * (0.15f))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s11])))) - ((((ctx.values[_s4])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s12])))) + ((((ctx.values[_s4])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s13])) * (0.05f))) + (0.1f))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((((ctx.values[_s14])) == (0.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (5.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((((ctx.values[_s14])) == (3.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f))))) - (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f)))) - (((((((ctx.values[_s14])) == (7.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s15])) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((((ctx.values[_s2])) * ((ctx.values[_s16])))) * (0.23f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((EelRuntime.nz(((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) + (((((ctx.values[_s14])) == (4.0f)) ? 1f : 0f)))) + (((((ctx.values[_s14])) == (6.0f)) ? 1f : 0f))))) ? 0f : 1f)) != 0f ? (((((((float) Math.sin((ctx.values[_s17])))) * (0.125f))) + (0.875f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("md");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("rfz");
_s3 = ctx.slotFor("mfx");
_s4 = ctx.slotFor("mfy");
_s5 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("ig");
_s3 = ctx.slotFor("mhx");
_s4 = ctx.slotFor("mfx");
_s5 = ctx.slotFor("mfy");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("pi");
_s8 = ctx.slotFor("md");
_s9 = ctx.slotFor("rfz");
_s10 = ctx.slotFor("mgx");
_s11 = ctx.slotFor("mgy");
_s12 = ctx.slotFor("mhy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 8.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 23.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) - (1.0f)))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((EelRuntime.nz((ctx.values[_s8]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.74f, 0.0f))))) + ((EelRuntime.visBandAvg(ctx.wave, 0.55f, 0.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.41f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.78f, 0.0f))))) * (5.0f))))) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((EelRuntime.visBandAvg(ctx.wave, 0.71f, 0.0f))) + ((EelRuntime.visBandAvg(ctx.wave, 0.13f, 0.0f))))) * (5.0f))))) * (1.2f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s5]))));
}
}
}
