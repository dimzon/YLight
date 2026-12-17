package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen030 {
private AvsGen030() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/shock value - source of power.avs|F1|1", new P0());
m.put("Community Picks/shock value - source of power.avs|F1|2", new P1());
m.put("Community Picks/shock value - source of power.avs|F1|3", new P2());
m.put("Community Picks/shock value - source of power.avs|F2.3|0", new P3());
m.put("Community Picks/shock value - source of power.avs|F2.3|1", new P4());
m.put("Community Picks/shock value - source of power.avs|F2.3|3", new P5());
m.put("Community Picks/shock value - source of power.avs|F2.4|0", new P6());
m.put("Community Picks/shock value - source of power.avs|F2.4|1", new P7());
m.put("Community Picks/shock value - source of power.avs|F2.4|3", new P8());
m.put("Community Picks/shock value - source of power.avs|F3|0", new P9());
m.put("Community Picks/shock value - source of power.avs|F4.0.0|0", new P10());
m.put("Community Picks/shock value - source of power.avs|F4.0.0|1", new P11());
m.put("Community Picks/shock value - source of power.avs|F4.1|0", new P12());
m.put("Community Picks/shock value - source of power.avs|F4.3|0", new P13());
m.put("Community Picks/shock value - source of power.avs|F4.3|3", new P14());
m.put("Community Picks/shock value - source of power.avs|F6|0", new P15());
m.put("Community Picks/shock value - source of power.avs|F6|1", new P16());
m.put("Community Picks/shock value - source of power.avs|F6|2", new P17());
m.put("Community Picks/shock value - source of power.avs|F6|3", new P18());
m.put("Community Picks/shock value - source of power.avs|F7|0", new P19());
m.put("Community Picks/shock value - source of power.avs|F7|1", new P20());
m.put("Community Picks/shock value - source of power.avs|F7|2", new P21());
m.put("Community Picks/shock value - source of power.avs|F7|3", new P22());
m.put("Community Picks/shock value - source of power.avs|H10|frame", new P23());
m.put("Community Picks/shock value - source of power.avs|H10.0|frame", new P24());
m.put("Community Picks/shock value - source of power.avs|H10.1|frame", new P25());
m.put("Community Picks/shock value - source of power.avs|H10.1.0|frame", new P26());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tb");
_s3 = ctx.slotFor("gt");
_s4 = ctx.slotFor("timeb");
_s5 = ctx.slotFor("xmouse");
_s6 = ctx.slotFor("ymouse");
_s7 = ctx.slotFor("lmouse");
_s8 = ctx.slotFor("rmouse");
_s9 = ctx.slotFor("shift");
_s10 = ctx.slotFor("control");
_s11 = ctx.slotFor("backspace");
_s12 = ctx.slotFor("space");
_s13 = ctx.slotFor("right");
_s14 = ctx.slotFor("left");
_s15 = ctx.slotFor("up");
_s16 = ctx.slotFor("down");
_s17 = ctx.slotFor("bt2");
_s18 = ctx.slotFor("bb2");
_s19 = ctx.slotFor("reg20");
_s20 = ctx.slotFor("xpos");
_s21 = ctx.slotFor("ypos");
_s22 = ctx.slotFor("zpos");
_s23 = ctx.slotFor("xrot");
_s24 = ctx.slotFor("xt");
_s25 = ctx.slotFor("yrot");
_s26 = ctx.slotFor("yt");
_s27 = ctx.slotFor("zrot");
_s28 = ctx.slotFor("zt");
_s29 = ctx.slotFor("reg00");
_s30 = ctx.slotFor("reg01");
_s31 = ctx.slotFor("reg02");
_s32 = ctx.slotFor("reg03");
_s33 = ctx.slotFor("reg04");
_s34 = ctx.slotFor("reg05");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.getTime(ctx, (ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s18])) * (0.8f))) + ((((ctx.values[_s17])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 20, _s19, "=", ((1.0f) - ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((6.0f) - ((((ctx.values[_s18])) * (10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s29, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 1, _s30, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 2, _s31, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 3, _s32, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 4, _s33, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 5, _s34, "=", (ctx.values[_s27]))));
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
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("gt");
_s2 = ctx.slotFor("sp");
_s3 = ctx.slotFor("xt");
_s4 = ctx.slotFor("yt");
_s5 = ctx.slotFor("zt");
_s6 = ctx.slotFor("bt2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((_t0 = (256.0f)) != 0f ? ((EelRuntime.rand(ctx, 512.0f))) / _t0 : 0f)) - (1.0f))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((_t1 = (256.0f)) != 0f ? ((EelRuntime.rand(ctx, 512.0f))) / _t1 : 0f)) - (1.0f))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((_t2 = (256.0f)) != 0f ? ((EelRuntime.rand(ctx, 512.0f))) / _t2 : 0f)) - (1.0f))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.35f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.075f)));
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
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("hw");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * (0.3f))) + (0.1f))) + ((((ctx.values[_s1])) * (0.02f))))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (((float) Math.PI)))) * (1.8f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * (((float) Math.sin((ctx.values[_s4])))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s2])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((((ctx.values[_s0])) * (((float) Math.PI))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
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
private int _s29;
private int _s30;
private int _s31;
private int _s32;
private int _s33;
private int _s34;
private int _s35;
private int _s36;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("deltatime");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("framerate");
_s5 = ctx.slotFor("tb");
_s6 = ctx.slotFor("gt");
_s7 = ctx.slotFor("timeb");
_s8 = ctx.slotFor("xmouse");
_s9 = ctx.slotFor("ymouse");
_s10 = ctx.slotFor("inbounds");
_s11 = ctx.slotFor("xmousec");
_s12 = ctx.slotFor("ymousec");
_s13 = ctx.slotFor("lmouse");
_s14 = ctx.slotFor("rmouse");
_s15 = ctx.slotFor("shift");
_s16 = ctx.slotFor("control");
_s17 = ctx.slotFor("backspace");
_s18 = ctx.slotFor("space");
_s19 = ctx.slotFor("right");
_s20 = ctx.slotFor("left");
_s21 = ctx.slotFor("up");
_s22 = ctx.slotFor("down");
_s23 = ctx.slotFor("oh");
_s24 = ctx.slotFor("h");
_s25 = ctx.slotFor("ow");
_s26 = ctx.slotFor("w");
_s27 = ctx.slotFor("sizechange");
_s28 = ctx.slotFor("hw");
_s29 = ctx.slotFor("olm");
_s30 = ctx.slotFor("click");
_s31 = ctx.slotFor("delete");
_s32 = ctx.slotFor("alt");
_s33 = ctx.slotFor("home");
_s34 = ctx.slotFor("tab");
_s35 = ctx.slotFor("end");
_s36 = ctx.slotFor("linesize");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.getTime(ctx, (ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.9f))) + ((((ctx.values[_s2])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.getTime(ctx, (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) ((int) (((((Math.abs((ctx.values[_s8])))) < (1.0f)) ? 1f : 0f)) & (int) (((((Math.abs((ctx.values[_s9])))) < (1.0f)) ? 1f : 0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.min((Math.max((ctx.values[_s8]), (-(1.0f)))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.min((Math.max((ctx.values[_s9]), (-(1.0f)))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) ((int) ((ctx.values[_s13])) | (int) ((ctx.values[_s14])))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) ((int) (((EelRuntime.nz(((((ctx.values[_s23])) == ((ctx.values[_s24]))) ? 1f : 0f))) ? 0f : 1f)) | (int) (((EelRuntime.nz(((((ctx.values[_s25])) == ((ctx.values[_s26]))) ? 1f : 0f))) ? 0f : 1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t1 = ((ctx.values[_s26]))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((EelRuntime.nz((ctx.values[_s29]))) ? 0f : 1f)) * ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((_t2 = (350.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (((ctx.values[_s24])) * ((ctx.values[_s26]))))))) / _t2 : 0f)) * (3.0f)))));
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
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("hw");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s0])) * (0.3f))) + (0.1f))) + ((((ctx.values[_s1])) * (0.02f))))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s0])) * (((float) Math.PI)))) * (1.8f))) + (((float) Math.PI)))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * (((float) Math.sin((ctx.values[_s4])))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s2])) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((((ctx.values[_s0])) * (((float) Math.PI))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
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
private int _s36;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("deltatime");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("framerate");
_s5 = ctx.slotFor("tb");
_s6 = ctx.slotFor("gt");
_s7 = ctx.slotFor("timeb");
_s8 = ctx.slotFor("xmouse");
_s9 = ctx.slotFor("ymouse");
_s10 = ctx.slotFor("inbounds");
_s11 = ctx.slotFor("xmousec");
_s12 = ctx.slotFor("ymousec");
_s13 = ctx.slotFor("lmouse");
_s14 = ctx.slotFor("rmouse");
_s15 = ctx.slotFor("shift");
_s16 = ctx.slotFor("control");
_s17 = ctx.slotFor("backspace");
_s18 = ctx.slotFor("space");
_s19 = ctx.slotFor("right");
_s20 = ctx.slotFor("left");
_s21 = ctx.slotFor("up");
_s22 = ctx.slotFor("down");
_s23 = ctx.slotFor("oh");
_s24 = ctx.slotFor("h");
_s25 = ctx.slotFor("ow");
_s26 = ctx.slotFor("w");
_s27 = ctx.slotFor("sizechange");
_s28 = ctx.slotFor("hw");
_s29 = ctx.slotFor("olm");
_s30 = ctx.slotFor("click");
_s31 = ctx.slotFor("delete");
_s32 = ctx.slotFor("alt");
_s33 = ctx.slotFor("home");
_s34 = ctx.slotFor("tab");
_s35 = ctx.slotFor("end");
_s36 = ctx.slotFor("linesize");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.getTime(ctx, (ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.9f))) + ((((ctx.values[_s2])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.getTime(ctx, (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) ((int) (((((Math.abs((ctx.values[_s8])))) < (1.0f)) ? 1f : 0f)) & (int) (((((Math.abs((ctx.values[_s9])))) < (1.0f)) ? 1f : 0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.min((Math.max((ctx.values[_s8]), (-(1.0f)))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.min((Math.max((ctx.values[_s9]), (-(1.0f)))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) ((int) ((ctx.values[_s13])) | (int) ((ctx.values[_s14])))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) ((int) (((EelRuntime.nz(((((ctx.values[_s23])) == ((ctx.values[_s24]))) ? 1f : 0f))) ? 0f : 1f)) | (int) (((EelRuntime.nz(((((ctx.values[_s25])) == ((ctx.values[_s26]))) ? 1f : 0f))) ? 0f : 1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t1 = ((ctx.values[_s26]))) != 0f ? ((ctx.values[_s24])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((EelRuntime.nz((ctx.values[_s29]))) ? 0f : 1f)) * ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((_t2 = (350.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (((ctx.values[_s24])) * ((ctx.values[_s26]))))))) / _t2 : 0f)) * (3.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 80.0f)));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("reg20");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * ((ctx.globals != null ? ctx.globals.regs[20] : ctx.values[_s1]))))));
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
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("num");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("h");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch(((((EelRuntime.nz(((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))) ? 0f : 1f)) != 0f ? ((EelRuntime.assignMega(ctx, ((((((float) Math.sqrt(Math.max(0f, (ctx.values[_s1]))))) * (2.0f))) - (0.5f)), (ctx.values[_s2])))) : (0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((-(1.0f))) + (((_t1 = ((ctx.values[_s5]))) != 0f ? (1.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (EelRuntime.megaGet(ctx, (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (1.0f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("w");
_s2 = ctx.slotFor("n");
_s3 = ctx.slotFor("num");
_s4 = ctx.slotFor("linesize");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (8.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 4.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("sw");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("sh");
_s5 = ctx.slotFor("dy");
_s6 = ctx.slotFor("dz");
_s7 = ctx.slotFor("k");
_s8 = ctx.slotFor("x1");
_s9 = ctx.slotFor("y1");
_s10 = ctx.slotFor("z1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((((ctx.values[_s3])) * ((ctx.values[_s4])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t1 = ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))))) != 0f ? (((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s1])) * ((ctx.values[_s1])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s7])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s7])) * ((ctx.values[_s6])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t2 = (((float) Math.PI))) != 0f ? (((float) Math.atan2((ctx.values[_s8]), (ctx.values[_s9])))) / _t2 : 0f)) * (0.949f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s10])) - (0.325f)))));
}
}
public static final class P13 implements Eel.Program {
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("w");
_s3 = ctx.slotFor("sizex");
_s4 = ctx.slotFor("sizey");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (0.0075f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) * (0.0075f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("gg");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("num");
_s4 = ctx.slotFor("sp");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("rat");
_s8 = ctx.slotFor("x1");
_s9 = ctx.slotFor("z1");
_s10 = ctx.slotFor("sz");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("x2");
_s13 = ctx.slotFor("y2");
_s14 = ctx.slotFor("sy");
_s15 = ctx.slotFor("cy");
_s16 = ctx.slotFor("x3");
_s17 = ctx.slotFor("z2");
_s18 = ctx.slotFor("sx");
_s19 = ctx.slotFor("cx");
_s20 = ctx.slotFor("y3");
_s21 = ctx.slotFor("z3");
_s22 = ctx.slotFor("oz");
_s23 = ctx.slotFor("ox");
_s24 = ctx.slotFor("hw");
_s25 = ctx.slotFor("x");
_s26 = ctx.slotFor("oy");
_s27 = ctx.slotFor("y");
_s28 = ctx.slotFor("red");
_s29 = ctx.slotFor("green");
_s30 = ctx.slotFor("blue");
_s31 = ctx.slotFor("sw");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.6f))) * (3.0f))) + (1.0f)))));
EelRuntime.touch((((ctx.values[_s2])) != 0f ? ((EelRuntime.assignMega(ctx, ((((float) Math.sqrt(Math.max(0f, (ctx.values[_s1]))))) * ((EelRuntime.sgn((ctx.values[_s1]))))), (((ctx.values[_s3])) * (2.0f))))) : (0.0f)));
EelRuntime.touch((EelRuntime.assignMega(ctx, (((((EelRuntime.megaGet(ctx, (((((ctx.values[_s3])) * (2.0f))) + (1.0f))))) * ((ctx.values[_s4])))) + ((((EelRuntime.megaGet(ctx, (((ctx.values[_s3])) * (2.0f))))) * (((1.0f) - ((ctx.values[_s4]))))))), (((((ctx.values[_s3])) * (2.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.megaGet(ctx, (((((ctx.values[_s3])) * (2.0f))) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((((ctx.values[_s0])) * (400.0f))) * (((float) Math.PI)))) * ((ctx.values[_s7])))))) * (((float) Math.sin((((ctx.values[_s0])) * (((float) Math.PI)))))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((((ctx.values[_s0])) * (400.0f))) * (((float) Math.PI)))) * ((ctx.values[_s7])))))) * (((float) Math.sin((((ctx.values[_s0])) * (((float) Math.PI)))))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s8])) * ((ctx.values[_s10])))) - ((((ctx.values[_s6])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s8])) * ((ctx.values[_s11])))) + ((((ctx.values[_s6])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s12])) * ((ctx.values[_s14])))) - ((((ctx.values[_s9])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s12])) * ((ctx.values[_s15])))) + ((((ctx.values[_s9])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s13])) * ((ctx.values[_s18])))) - ((((ctx.values[_s17])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s13])) * ((ctx.values[_s19])))) + ((((ctx.values[_s17])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.max((((ctx.values[_s21])) + ((ctx.values[_s22]))), 0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((_t0 = ((ctx.values[_s21]))) != 0f ? ((((ctx.values[_s16])) + ((ctx.values[_s23])))) / _t0 : 0f)) * ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t1 = ((ctx.values[_s21]))) != 0f ? ((((ctx.values[_s20])) + ((ctx.values[_s26])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((-((((ctx.values[_s21])) - ((ctx.values[_s22])))))) * (0.5f))) + (0.375f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (-((ctx.values[_s31]))))));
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
private int _s36;
private int _s37;
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
private int _s43;
private int _s44;
private int _s45;
private int _s46;
private int _s47;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tb");
_s3 = ctx.slotFor("gt");
_s4 = ctx.slotFor("timeb");
_s5 = ctx.slotFor("xmouse");
_s6 = ctx.slotFor("ymouse");
_s7 = ctx.slotFor("lmouse");
_s8 = ctx.slotFor("rmouse");
_s9 = ctx.slotFor("shift");
_s10 = ctx.slotFor("control");
_s11 = ctx.slotFor("backspace");
_s12 = ctx.slotFor("space");
_s13 = ctx.slotFor("right");
_s14 = ctx.slotFor("left");
_s15 = ctx.slotFor("up");
_s16 = ctx.slotFor("down");
_s17 = ctx.slotFor("num");
_s18 = ctx.slotFor("sw");
_s19 = ctx.slotFor("rat");
_s20 = ctx.slotFor("n");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("linesize");
_s24 = ctx.slotFor("reg00");
_s25 = ctx.slotFor("ox");
_s26 = ctx.slotFor("reg03");
_s27 = ctx.slotFor("rx");
_s28 = ctx.slotFor("reg01");
_s29 = ctx.slotFor("oy");
_s30 = ctx.slotFor("reg04");
_s31 = ctx.slotFor("ry");
_s32 = ctx.slotFor("reg02");
_s33 = ctx.slotFor("oz");
_s34 = ctx.slotFor("reg05");
_s35 = ctx.slotFor("rz");
_s36 = ctx.slotFor("sx");
_s37 = ctx.slotFor("sy");
_s38 = ctx.slotFor("sz");
_s39 = ctx.slotFor("cx");
_s40 = ctx.slotFor("cy");
_s41 = ctx.slotFor("cz");
_s42 = ctx.slotFor("hw");
_s43 = ctx.slotFor("bt");
_s44 = ctx.slotFor("bbb");
_s45 = ctx.slotFor("bb");
_s46 = ctx.slotFor("b");
_s47 = ctx.slotFor("go");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.getTime(ctx, (ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((2000.0f) * ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.sqrt(Math.max(0f, (((ctx.values[_s21])) * ((ctx.values[_s22]))))))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s26])) + (((_t0 = (2.0f)) != 0f ? (((float) Math.PI)) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s30])) + (((_t1 = (2.0f)) != 0f ? (((float) Math.PI)) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s32]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s34])) + (((_t2 = (2.0f)) != 0f ? (((float) Math.PI)) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.sin((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((float) Math.sin((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((float) Math.sin((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((float) Math.cos((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((float) Math.cos((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((float) Math.cos((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((_t3 = ((ctx.values[_s22]))) != 0f ? ((ctx.values[_s21])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (((ctx.values[_s43])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (((((ctx.values[_s44])) * (0.9f))) + ((((ctx.values[_s43])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", (((ctx.values[_s44])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s47, "=", ((float) ((int) ((ctx.values[_s46])) | (int) (((EelRuntime.nz(((_t4 = (8.0f)) != 0f ? ((ctx.values[_s0])) % _t4 : 0f))) ? 0f : 1f)))))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("gt");
_s2 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sp");
_s1 = ctx.slotFor("rat");
_s2 = ctx.slotFor("k");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.6f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch(0f);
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
_s0 = ctx.slotFor("num");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("rat");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("z1");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("x2");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("sy");
_s12 = ctx.slotFor("cy");
_s13 = ctx.slotFor("x3");
_s14 = ctx.slotFor("z2");
_s15 = ctx.slotFor("sx");
_s16 = ctx.slotFor("cx");
_s17 = ctx.slotFor("y3");
_s18 = ctx.slotFor("z3");
_s19 = ctx.slotFor("oz");
_s20 = ctx.slotFor("ox");
_s21 = ctx.slotFor("hw");
_s22 = ctx.slotFor("x");
_s23 = ctx.slotFor("oy");
_s24 = ctx.slotFor("y");
_s25 = ctx.slotFor("red");
_s26 = ctx.slotFor("green");
_s27 = ctx.slotFor("blue");
_s28 = ctx.slotFor("sw");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.megaGet(ctx, (((((ctx.values[_s0])) * (2.0f))) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-((((((ctx.values[_s2])) * (2.0f))) - (1.0f))))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((((ctx.values[_s2])) * (400.0f))) * (((float) Math.PI)))) * ((ctx.values[_s4])))))) * (((float) Math.sin((((ctx.values[_s2])) * (((float) Math.PI)))))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((((((((ctx.values[_s2])) * (400.0f))) * (((float) Math.PI)))) * ((ctx.values[_s4])))))) * (((float) Math.sin((((ctx.values[_s2])) * (((float) Math.PI)))))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s5])) * ((ctx.values[_s7])))) - ((((ctx.values[_s3])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * ((ctx.values[_s8])))) + ((((ctx.values[_s3])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * ((ctx.values[_s11])))) - ((((ctx.values[_s6])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * ((ctx.values[_s12])))) + ((((ctx.values[_s6])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s10])) * ((ctx.values[_s15])))) - ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (Math.max((((ctx.values[_s18])) + ((ctx.values[_s19]))), 0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((_t0 = ((ctx.values[_s18]))) != 0f ? ((((ctx.values[_s13])) + ((ctx.values[_s20])))) / _t0 : 0f)) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t1 = ((ctx.values[_s18]))) != 0f ? ((((ctx.values[_s17])) + ((ctx.values[_s23])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((-((((ctx.values[_s18])) - ((ctx.values[_s19])))))) * (0.5f))) + (0.375f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (-((ctx.values[_s28]))))));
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
private int _s36;
private int _s37;
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
private int _s43;
private int _s44;
private int _s45;
private int _s46;
private int _s47;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tb");
_s3 = ctx.slotFor("gt");
_s4 = ctx.slotFor("timeb");
_s5 = ctx.slotFor("xmouse");
_s6 = ctx.slotFor("ymouse");
_s7 = ctx.slotFor("lmouse");
_s8 = ctx.slotFor("rmouse");
_s9 = ctx.slotFor("shift");
_s10 = ctx.slotFor("control");
_s11 = ctx.slotFor("backspace");
_s12 = ctx.slotFor("space");
_s13 = ctx.slotFor("right");
_s14 = ctx.slotFor("left");
_s15 = ctx.slotFor("up");
_s16 = ctx.slotFor("down");
_s17 = ctx.slotFor("num");
_s18 = ctx.slotFor("sw");
_s19 = ctx.slotFor("rat");
_s20 = ctx.slotFor("n");
_s21 = ctx.slotFor("h");
_s22 = ctx.slotFor("w");
_s23 = ctx.slotFor("linesize");
_s24 = ctx.slotFor("reg00");
_s25 = ctx.slotFor("ox");
_s26 = ctx.slotFor("reg03");
_s27 = ctx.slotFor("rx");
_s28 = ctx.slotFor("reg01");
_s29 = ctx.slotFor("oy");
_s30 = ctx.slotFor("reg04");
_s31 = ctx.slotFor("ry");
_s32 = ctx.slotFor("reg02");
_s33 = ctx.slotFor("oz");
_s34 = ctx.slotFor("reg05");
_s35 = ctx.slotFor("rz");
_s36 = ctx.slotFor("sx");
_s37 = ctx.slotFor("sy");
_s38 = ctx.slotFor("sz");
_s39 = ctx.slotFor("cx");
_s40 = ctx.slotFor("cy");
_s41 = ctx.slotFor("cz");
_s42 = ctx.slotFor("hw");
_s43 = ctx.slotFor("bt");
_s44 = ctx.slotFor("bbb");
_s45 = ctx.slotFor("bb");
_s46 = ctx.slotFor("b");
_s47 = ctx.slotFor("go");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.getTime(ctx, (ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((2000.0f) * ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.sqrt(Math.max(0f, (((ctx.values[_s21])) * ((ctx.values[_s22]))))))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.globals != null ? ctx.globals.regs[3] : ctx.values[_s26])) + (((_t0 = (2.0f)) != 0f ? (((float) Math.PI)) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.globals != null ? ctx.globals.regs[1] : ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.globals != null ? ctx.globals.regs[4] : ctx.values[_s30])) + (((_t1 = (2.0f)) != 0f ? (((float) Math.PI)) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.globals != null ? ctx.globals.regs[2] : ctx.values[_s32]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.globals != null ? ctx.globals.regs[5] : ctx.values[_s34])) + (((_t2 = (2.0f)) != 0f ? (((float) Math.PI)) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.sin((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((float) Math.sin((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((float) Math.sin((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((float) Math.cos((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((float) Math.cos((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((float) Math.cos((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((_t3 = ((ctx.values[_s22]))) != 0f ? ((ctx.values[_s21])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (((ctx.values[_s43])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (((((ctx.values[_s44])) * (0.9f))) + ((((ctx.values[_s43])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", (((ctx.values[_s44])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s47, "=", ((float) ((int) ((ctx.values[_s46])) | (int) (((EelRuntime.nz(((_t4 = (8.0f)) != 0f ? ((ctx.values[_s0])) % _t4 : 0f))) ? 0f : 1f)))))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("gt");
_s2 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.getTime(ctx, 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sp");
_s1 = ctx.slotFor("rat");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.6f)));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ta");
_s1 = ctx.slotFor("tt");
_s2 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((EelRuntime.getTime(ctx, (-(1.0f))))) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((Math.max((((ctx.values[_s1])) - ((((EelRuntime.sgn((((ctx.values[_s1])) - ((ctx.values[_s0])))))) * (0.02f)))), 0.0f)), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((ctx.values[_s1])) > (0.0f)) ? 1f : 0f))));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("on");
_s1 = ctx.slotFor("off");
_s2 = ctx.slotFor("done");
_s3 = ctx.slotFor("go");
_s4 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((EelRuntime.getTime(ctx, (-(1.0f))))) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((((ctx.values[_s1])) != 0f ? ((((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f))) + ((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f))))) : (0.0f)));
EelRuntime.touch(((((float) ((int) ((ctx.values[_s0])) & (int) (((EelRuntime.nz((ctx.values[_s2]))) ? 0f : 1f))))) != 0f ? ((((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f))) + ((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f))))) : ((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)))));
EelRuntime.touch(((((((EelRuntime.getTime(ctx, (-(1.0f))))) < (0.5f)) ? 1f : 0f)) != 0f ? ((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f))) : (0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
}
}
public static final class P25 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ta");
_s1 = ctx.slotFor("tt");
_s2 = ctx.slotFor("to");
_s3 = ctx.slotFor("go");
_s4 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((EelRuntime.getTime(ctx, (-(1.0f))))) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((Math.max((((ctx.values[_s1])) - ((((EelRuntime.sgn((((ctx.values[_s1])) - ((ctx.values[_s0])))))) * (0.02f)))), 0.0f)), 1.0f)))));
EelRuntime.touch(((((((EelRuntime.getTime(ctx, (-(1.0f))))) < (0.5f)) ? 1f : 0f)) != 0f ? ((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f))) : ((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) ((int) (((EelRuntime.nz(((((ctx.values[_s2])) == ((ctx.values[_s1]))) ? 1f : 0f))) ? 0f : 1f)) | (int) ((ctx.values[_s3])))))));
}
}
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ta");
_s1 = ctx.slotFor("tt");
_s2 = ctx.slotFor("alphain");
_s3 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((EelRuntime.getTime(ctx, (-(1.0f))))) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((Math.max((((ctx.values[_s1])) - ((((EelRuntime.sgn((((ctx.values[_s1])) - ((ctx.values[_s0])))))) * (0.02f)))), 0.0f)), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
}
}
}
