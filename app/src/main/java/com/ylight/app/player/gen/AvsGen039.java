package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen039 {
private AvsGen039() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/fUk - afterburner remix.avs|F1|0", new P0());
m.put("Community Picks/fUk - afterburner remix.avs|F1|3", new P2());
m.put("Community Picks/fUk - afterburner remix.avs|F2.0|0", new P3());
m.put("Community Picks/fUk - afterburner remix.avs|F2.0|1", new P4());
m.put("Community Picks/fUk - afterburner remix.avs|F2.0|3", new P5());
m.put("Community Picks/fUk - afterburner remix.avs|F3.1|0", new P6());
m.put("Community Picks/fUk - afterburner remix.avs|F3.1|1", new P7());
m.put("Community Picks/fUk - afterburner remix.avs|F3.1|3", new P8());
m.put("Community Picks/fUk - afterburner remix.avs|F3.2|0", new P9());
m.put("Community Picks/fUk - afterburner remix.avs|F3.2|1", new P10());
m.put("Community Picks/fUk - afterburner remix.avs|F3.2|3", new P11());
m.put("Community Picks/fUk - afterburner remix.avs|F3.4|0", new P12());
m.put("Community Picks/fUk - afterburner remix.avs|F3.4|1", new P13());
m.put("Community Picks/fUk - afterburner remix.avs|F3.4|2", new P14());
m.put("Community Picks/fUk - afterburner remix.avs|F3.4|3", new P15());
m.put("Community Picks/fUk - afterburner remix.avs|F3.5|0", new P16());
m.put("Community Picks/fUk - afterburner remix.avs|F3.5|1", new P17());
m.put("Community Picks/fUk - afterburner remix.avs|F3.5|2", new P18());
m.put("Community Picks/fUk - afterburner remix.avs|F3.5|3", new P19());
m.put("Community Picks/fUk - afterburner remix.avs|F3.6|0", new P20());
m.put("Community Picks/fUk - afterburner remix.avs|F3.6|1", new P21());
m.put("Community Picks/fUk - afterburner remix.avs|F3.6|2", new P22());
m.put("Community Picks/fUk - afterburner remix.avs|F3.6|3", new P23());
m.put("Community Picks/fUk - afterburner remix.avs|F6|0", new P24());
m.put("Community Picks/fUk - afterburner remix.avs|F6|3", new P26());
m.put("Community Picks/fUk - afterburner remix.avs|F7|0", new P27());
m.put("Community Picks/fUk - afterburner remix.avs|F7|3", new P29());
m.put("Community Picks/fUk - afterburner remix.avs|F8|0", new P30());
m.put("Community Picks/fUk - afterburner remix.avs|F8|3", new P32());
m.put("Community Picks/fUk - afterburner remix.avs|F9|0", new P33());
m.put("Community Picks/fUk - afterburner remix.avs|F9|3", new P35());
m.put("Community Picks/fUk - afterburner remix.avs|F10|0", new P36());
m.put("Community Picks/fUk - afterburner remix.avs|F10|3", new P38());
m.put("Community Picks/fUk - afterburner remix.avs|F11|0", new P39());
m.put("Community Picks/fUk - afterburner remix.avs|F11|3", new P41());
m.put("Community Picks/fUk - afterburner remix.avs|F13|0", new P42());
m.put("Community Picks/fUk - afterburner remix.avs|F13|2", new P44());
m.put("Community Picks/fUk - afterburner remix.avs|F13|3", new P45());
m.put("Community Picks/fUk - afterburner remix.avs|F15.1|0", new P46());
m.put("Community Picks/fUk - afterburner remix.avs|F15.1|1", new P47());
m.put("Community Picks/fUk - afterburner remix.avs|F15.1|2", new P48());
m.put("Community Picks/fUk - afterburner remix.avs|F15.1|3", new P49());
m.put("Community Picks/fUk - afterburner remix.avs|F15.2|0", new P50());
m.put("Community Picks/fUk - afterburner remix.avs|F15.2|1", new P51());
m.put("Community Picks/fUk - afterburner remix.avs|F15.2|3", new P52());
m.put("Community Picks/fUk - afterburner remix.avs|F15.4|0", new P53());
m.put("Community Picks/fUk - afterburner remix.avs|F15.4|1", new P54());
m.put("Community Picks/fUk - afterburner remix.avs|F15.9|0", new P56());
m.put("Community Picks/fUk - afterburner remix.avs|F15.9|1", new P57());
m.put("Community Picks/fUk - afterburner remix.avs|F15.9|3", new P58());
m.put("Community Picks/fUk - afterburner remix.avs|F15.10|0", new P59());
m.put("Community Picks/fUk - afterburner remix.avs|F15.10|1", new P60());
m.put("Community Picks/fUk - afterburner remix.avs|F15.10|3", new P61());
m.put("Community Picks/fUk - afterburner remix.avs|F15.11|0", new P62());
m.put("Community Picks/fUk - afterburner remix.avs|F15.11|1", new P63());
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
_s0 = ctx.slotFor("skip");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("low");
_s3 = ctx.slotFor("oneL");
_s4 = ctx.slotFor("twoL");
_s5 = ctx.slotFor("curML");
_s6 = ctx.slotFor("threeL");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("oneM");
_s9 = ctx.slotFor("twoM");
_s10 = ctx.slotFor("curMM");
_s11 = ctx.slotFor("threeM");
_s12 = ctx.slotFor("hi");
_s13 = ctx.slotFor("oneH");
_s14 = ctx.slotFor("twoH");
_s15 = ctx.slotFor("curMH");
_s16 = ctx.slotFor("threeH");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.8f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.max((ctx.values[_s2]), (ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.max((ctx.values[_s2]), (ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.max((ctx.values[_s2]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((ctx.values[_s2]), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.04f))) - ((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.4f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((ctx.values[_s7]), (ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((ctx.values[_s7]), (ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((ctx.values[_s7]), (ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((ctx.values[_s7]), (ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.abs((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.0f))) - ((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.004f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (Math.max((ctx.values[_s12]), (ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.max((ctx.values[_s12]), (ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.max((ctx.values[_s12]), (ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((ctx.values[_s12]), (ctx.values[_s16]))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("avgH");
_s2 = ctx.slotFor("avgL");
_s3 = ctx.slotFor("avgM");
_s4 = ctx.slotFor("reg00");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s4, "=", 1.0f)));
EelRuntime.touch(0f);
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("red");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.pow((ctx.values[_s1]), 1.0f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("reg00");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s1, "=", 0.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 80.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("c");
_s4 = ctx.slotFor("sw1");
_s5 = ctx.slotFor("sw2");
_s6 = ctx.slotFor("skip");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.5f))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((EelRuntime.nz(((EelRuntime.nz(((((ctx.values[_s3])) == ((ctx.values[_s4]))) ? 1f : 0f)) || EelRuntime.nz(((((ctx.values[_s3])) == ((ctx.values[_s5]))) ? 1f : 0f))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("sw1");
_s2 = ctx.slotFor("sw2");
_s3 = ctx.slotFor("reg30");
_s4 = ctx.slotFor("bri");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.globals != null ? ctx.globals.regs[30] : ctx.values[_s3])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s5])) * (0.9f)))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bri");
_s2 = ctx.slotFor("rs");
_s3 = ctx.slotFor("mini");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 6.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.7f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("sw1");
_s6 = ctx.slotFor("sw2");
_s7 = ctx.slotFor("skip");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((EelRuntime.nz(((((EelRuntime.nz(((((((ctx.values[_s0])) < ((((ctx.values[_s5])) + (2.0f)))) ? 1f : 0f)) * (((((ctx.values[_s0])) > ((((ctx.values[_s5])) - (2.0f)))) ? 1f : 0f)))) || EelRuntime.nz(((((((ctx.values[_s0])) < ((((ctx.values[_s6])) + (2.0f)))) ? 1f : 0f)) * (((((ctx.values[_s0])) > ((((ctx.values[_s6])) - (2.0f)))) ? 1f : 0f))))) ? 1f : 0f)) * ((ctx.values[_s1]))))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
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
private int _s6;
private int _s7;
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("reg32");
_s2 = ctx.slotFor("sw");
_s3 = ctx.slotFor("sw1");
_s4 = ctx.slotFor("sw2");
_s5 = ctx.slotFor("bri");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) != 0f ? ((((EelRuntime.rand(ctx, 40.0f))) + (81.0f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s1])) * ((ctx.values[_s5])))) + (((((((ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s1])) > (0.95f)) ? 1f : 0f)) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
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
_s1 = ctx.slotFor("bri");
_s2 = ctx.slotFor("rs");
_s3 = ctx.slotFor("mini");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 160.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("v1");
_s4 = ctx.slotFor("skip");
_s5 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((ctx.values[_s1])) > ((ctx.values[_s3]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("v1");
_s2 = ctx.slotFor("bri");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.max((((ctx.values[_s1])) - (0.05f)), (EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) * (0.9f)))));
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
_s0 = ctx.slotFor("reg32");
_s1 = ctx.slotFor("sw");
_s2 = ctx.slotFor("sw1");
_s3 = ctx.slotFor("sw2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((EelRuntime.nz((ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s0]))) ? 0f : 1f)) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((((EelRuntime.rand(ctx, 40.0f))) + (81.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) : ((ctx.values[_s3]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bri");
_s2 = ctx.slotFor("rs");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("v1");
_s4 = ctx.slotFor("skip");
_s5 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((-((ctx.values[_s1])))) * (0.5f))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((ctx.values[_s1])) > ((ctx.values[_s3]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("v1");
_s2 = ctx.slotFor("br1");
_s3 = ctx.slotFor("blue");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.max((((ctx.values[_s1])) - (0.05f)), (EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) * (0.9f)))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg32");
_s1 = ctx.slotFor("sw");
_s2 = ctx.slotFor("sw1");
_s3 = ctx.slotFor("sw2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((EelRuntime.nz((ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s0]))) ? 0f : 1f)) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((((EelRuntime.rand(ctx, 40.0f))) + (81.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) : ((ctx.values[_s3]))))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bri");
_s2 = ctx.slotFor("rs");
_s3 = ctx.slotFor("mini");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-((ctx.values[_s1])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("si");
_s2 = ctx.slotFor("v1");
_s3 = ctx.slotFor("bri");
_s4 = ctx.slotFor("blue");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sin((((EelRuntime.getTime(ctx, 0.0f))) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((((ctx.values[_s2])) - (0.05f)), (EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) + ((((ctx.values[_s2])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * (0.7f)))));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg32");
_s1 = ctx.slotFor("sw");
_s2 = ctx.slotFor("sw1");
_s3 = ctx.slotFor("sw2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((EelRuntime.nz((ctx.globals != null ? ctx.globals.regs[32] : ctx.values[_s0]))) ? 0f : 1f)) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((((EelRuntime.rand(ctx, 40.0f))) + (81.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) : ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bri");
_s2 = ctx.slotFor("rs");
_s3 = ctx.slotFor("mini");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P29 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P32 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P35 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P38 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("line");
_s2 = ctx.slotFor("hw");
_s3 = ctx.slotFor("index");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("mz");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("z");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("reg99");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("c");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((EelRuntime.megaGet(ctx, (ctx.values[_s3])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) != 0f ? ((ctx.values[_s1])) : ((EelRuntime.megaGet(ctx, (ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s4])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (1.0f)))));
}
}
public static final class P41 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
}
}
public static final class P42 implements Eel.Program {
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
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("st");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("pix");
_s4 = ctx.slotFor("i");
_s5 = ctx.slotFor("ys");
_s6 = ctx.slotFor("mx2");
_s7 = ctx.slotFor("x1");
_s8 = ctx.slotFor("y1");
_s9 = ctx.slotFor("reg83");
_s10 = ctx.slotFor("z1");
_s11 = ctx.slotFor("z");
_s12 = ctx.slotFor("x");
_s13 = ctx.slotFor("reg99");
_s14 = ctx.slotFor("y");
_s15 = ctx.slotFor("reg97");
_s16 = ctx.slotFor("red");
_s17 = ctx.slotFor("green");
_s18 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f)) != 0f ? ((((ctx.values[_s2])) - ((ctx.values[_s3])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((((((ctx.values[_s1])) * (0.45f))) - (0.225f))) * ((ctx.values[_s4])))) * ((ctx.values[_s5])))) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s2])) + ((ctx.globals != null ? ctx.globals.regs[83] : ctx.values[_s9])))) - (0.15f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t1 = (((1.0f) + ((((ctx.values[_s10])) * (0.5f)))))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s7])) * ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s8])) * ((ctx.values[_s11])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 97, _s15, "=", (Math.min((ctx.values[_s10]), (ctx.globals != null ? ctx.globals.regs[97] : ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s11])) * (0.013f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
}
}
public static final class P44 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("get");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("w");
_s4 = ctx.slotFor("reg99");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * ((ctx.values[_s0])))) * (1.0E-6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 99, _s4, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
}
}
public static final class P45 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("speed");
_s1 = ctx.slotFor("mx");
_s2 = ctx.slotFor("my");
_s3 = ctx.slotFor("newx");
_s4 = ctx.slotFor("newy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.3f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.7f)));
}
}
public static final class P46 implements Eel.Program {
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
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("st");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("pix");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("reg80");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("reg81");
_s8 = ctx.slotFor("y1");
_s9 = ctx.slotFor("reg83");
_s10 = ctx.slotFor("z1");
_s11 = ctx.slotFor("z");
_s12 = ctx.slotFor("x");
_s13 = ctx.slotFor("reg99");
_s14 = ctx.slotFor("y");
_s15 = ctx.slotFor("reg97");
_s16 = ctx.slotFor("i");
_s17 = ctx.slotFor("red");
_s18 = ctx.slotFor("green");
_s19 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((EelRuntime.nz((ctx.values[_s1]))) ? 0f : 1f)) != 0f ? ((((ctx.values[_s2])) - ((ctx.values[_s3])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s1])) * (0.33333334f))) * (((float) Math.PI)))) * (2.0f))) + (((((float) Math.PI)) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s4])))) * ((ctx.values[_s2])))) + ((ctx.globals != null ? ctx.globals.regs[80] : ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.globals != null ? ctx.globals.regs[81] : ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s2])))) + ((ctx.globals != null ? ctx.globals.regs[83] : ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t1 = (((1.0f) + ((((ctx.values[_s10])) * (0.5f)))))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s6])) * ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s8])) * ((ctx.values[_s11])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 97, _s15, "=", (Math.min((ctx.values[_s10]), (ctx.globals != null ? ctx.globals.regs[97] : ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.min((((ctx.values[_s16])) * (3.0f)), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
}
}
public static final class P47 implements Eel.Program {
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
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("pix");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("reg98");
_s6 = ctx.slotFor("reg84");
_s7 = ctx.slotFor("linesize");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? (2.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t1 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((4.0f) * ((ctx.globals != null ? ctx.globals.regs[98] : ctx.values[_s5])))) * ((ctx.globals != null ? ctx.globals.regs[84] : ctx.values[_s6]))))));
}
}
public static final class P48 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("get");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("w");
_s4 = ctx.slotFor("reg99");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * ((ctx.values[_s0])))) * (1.0E-6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 99, _s4, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
}
}
public static final class P49 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("speed");
_s1 = ctx.slotFor("mx");
_s2 = ctx.slotFor("my");
_s3 = ctx.slotFor("newx");
_s4 = ctx.slotFor("newy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.3f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.7f)));
}
}
public static final class P50 implements Eel.Program {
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
public static final class P51 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg98");
_s1 = ctx.slotFor("reg84");
_s2 = ctx.slotFor("sizex");
_s3 = ctx.slotFor("sizey");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.globals != null ? ctx.globals.regs[98] : ctx.values[_s0])) * (0.48f))) * ((ctx.globals != null ? ctx.globals.regs[84] : ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
}
}
public static final class P52 implements Eel.Program {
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
_s0 = ctx.slotFor("reg83");
_s1 = ctx.slotFor("z1");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("reg80");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("reg81");
_s8 = ctx.slotFor("reg99");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(0.15f))) + ((ctx.globals != null ? ctx.globals.regs[83] : ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) - (0.5f))) * (0.16f))) + ((ctx.globals != null ? ctx.globals.regs[80] : ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.globals != null ? ctx.globals.regs[81] : ctx.values[_s7])) * ((ctx.values[_s2])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s8]))))));
}
}
public static final class P53 implements Eel.Program {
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
_s0 = ctx.slotFor("row");
_s1 = ctx.slotFor("clm");
_s2 = ctx.slotFor("ef");
_s3 = ctx.slotFor("n");
_s4 = ctx.slotFor("ofx");
_s5 = ctx.slotFor("ofy");
_s6 = ctx.slotFor("mox");
_s7 = ctx.slotFor("moy");
_s8 = ctx.slotFor("startx");
_s9 = ctx.slotFor("starty");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s0]))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((2.0f) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((2.0f) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((-(1.0f))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((-(1.0f))) - ((ctx.values[_s5]))))));
}
}
public static final class P54 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lig");
_s1 = ctx.slotFor("b");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("z1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.max(0.0f, (Math.min(1.0f, (((((ctx.values[_s0])) + ((ctx.values[_s1])))) - (0.03f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P56 implements Eel.Program {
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
public static final class P57 implements Eel.Program {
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
_s0 = ctx.slotFor("reg98");
_s1 = ctx.slotFor("reg84");
_s2 = ctx.slotFor("sizex");
_s3 = ctx.slotFor("sizey");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.globals != null ? ctx.globals.regs[98] : ctx.values[_s0])) * (0.4f))) * ((ctx.globals != null ? ctx.globals.regs[84] : ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.5f)));
}
}
public static final class P58 implements Eel.Program {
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
_s0 = ctx.slotFor("reg83");
_s1 = ctx.slotFor("z1");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("reg80");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("reg81");
_s8 = ctx.slotFor("reg99");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(0.15f))) + ((ctx.globals != null ? ctx.globals.regs[83] : ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) - (0.5f))) * (0.16f))) + ((ctx.globals != null ? ctx.globals.regs[80] : ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.globals != null ? ctx.globals.regs[81] : ctx.values[_s7])) * ((ctx.values[_s2])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s8]))))));
}
}
public static final class P59 implements Eel.Program {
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
public static final class P60 implements Eel.Program {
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
_s0 = ctx.slotFor("reg98");
_s1 = ctx.slotFor("reg84");
_s2 = ctx.slotFor("sizex");
_s3 = ctx.slotFor("sizey");
_s4 = ctx.slotFor("lig");
_s5 = ctx.slotFor("b");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.globals != null ? ctx.globals.regs[98] : ctx.values[_s0])) * (0.3f))) * ((ctx.globals != null ? ctx.globals.regs[84] : ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.max(0.0f, (Math.min(0.5f, (((((ctx.values[_s4])) + ((ctx.values[_s5])))) - (0.015f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.1f) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + ((((ctx.values[_s4])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.5f)));
}
}
public static final class P61 implements Eel.Program {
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
_s0 = ctx.slotFor("reg83");
_s1 = ctx.slotFor("z1");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("reg80");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("reg81");
_s8 = ctx.slotFor("reg99");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(0.13f))) + ((ctx.globals != null ? ctx.globals.regs[83] : ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (((1.0f) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) - (0.5f))) * (0.16f))) + ((ctx.globals != null ? ctx.globals.regs[80] : ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.globals != null ? ctx.globals.regs[81] : ctx.values[_s7])) * ((ctx.values[_s2])))) * ((ctx.globals != null ? ctx.globals.regs[99] : ctx.values[_s8]))))));
}
}
public static final class P62 implements Eel.Program {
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
_s0 = ctx.slotFor("row");
_s1 = ctx.slotFor("clm");
_s2 = ctx.slotFor("ef");
_s3 = ctx.slotFor("n");
_s4 = ctx.slotFor("ofx");
_s5 = ctx.slotFor("ofy");
_s6 = ctx.slotFor("mox");
_s7 = ctx.slotFor("moy");
_s8 = ctx.slotFor("startx");
_s9 = ctx.slotFor("starty");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s0]))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((2.0f) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((2.0f) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((-(1.0f))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((-(1.0f))) - ((ctx.values[_s5]))))));
}
}
public static final class P63 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("lig");
_s1 = ctx.slotFor("b");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("z1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.max(0.0f, (Math.min(0.5f, (((((ctx.values[_s0])) + ((ctx.values[_s1])))) - (0.015f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
}
