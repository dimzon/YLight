package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen068 {
private AvsGen068() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F2.0.1|0", new P0());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F4|0", new P1());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F4|3", new P2());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F5|0", new P3());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F5|1", new P4());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F5|2", new P5());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F5|3", new P6());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F7|0", new P7());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F7|1", new P8());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F7|2", new P9());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F7|3", new P10());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F8|0", new P11());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F8|1", new P12());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F8|2", new P13());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F8|3", new P14());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F10.0|0", new P15());
m.put("Winamp 5 Picks/fck - checkers with metaballs (skupers remix).avs|F10.2|0", new P16());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (25.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("p");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("lig");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("red");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (60.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t1 = (3.0f)) != 0f ? (((((float) Math.sin((ctx.values[_s3])))) * ((((((float) Math.sin((ctx.values[_s3])))) > (0.0f)) ? 1f : 0f)))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((1.0f) - ((ctx.values[_s0])))) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sqrt(Math.max(0f, (ctx.values[_s7]))))) * (2.0f))) - ((ctx.values[_s6]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 3.14159f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("k");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("fx1");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("fy1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("fx2");
_s8 = ctx.slotFor("x2");
_s9 = ctx.slotFor("fy3");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("fx3");
_s12 = ctx.slotFor("x3");
_s13 = ctx.slotFor("y3");
_s14 = ctx.slotFor("fx4");
_s15 = ctx.slotFor("x4");
_s16 = ctx.slotFor("fy4");
_s17 = ctx.slotFor("y4");
_s18 = ctx.slotFor("fx5");
_s19 = ctx.slotFor("x5");
_s20 = ctx.slotFor("fy5");
_s21 = ctx.slotFor("y5");
_s22 = ctx.slotFor("fx6");
_s23 = ctx.slotFor("x6");
_s24 = ctx.slotFor("fy6");
_s25 = ctx.slotFor("y6");
_s26 = ctx.slotFor("fx7");
_s27 = ctx.slotFor("x7");
_s28 = ctx.slotFor("fy7");
_s29 = ctx.slotFor("y7");
_s30 = ctx.slotFor("ss");
_s31 = ctx.slotFor("ps");
_s32 = ctx.slotFor("d1");
_s33 = ctx.slotFor("d2");
_s34 = ctx.slotFor("d3");
_s35 = ctx.slotFor("d4");
_s36 = ctx.slotFor("d5");
_s37 = ctx.slotFor("d6");
_s38 = ctx.slotFor("d7");
_s39 = ctx.slotFor("d");
_s40 = ctx.slotFor("r");
_s41 = ctx.slotFor("am");
_s42 = ctx.slotFor("alpha");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s2])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s1])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s2])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s1])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s2])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s1])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s2])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s1])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s2])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s1])) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s2])) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s1])) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s2])) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s8])) * ((ctx.values[_s8])))) + ((((ctx.values[_s10])) * ((ctx.values[_s10]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s12])) * ((ctx.values[_s12])))) + ((((ctx.values[_s13])) * ((ctx.values[_s13]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s15])) * ((ctx.values[_s15])))) + ((((ctx.values[_s17])) * ((ctx.values[_s17]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s19])) * ((ctx.values[_s19])))) + ((((ctx.values[_s21])) * ((ctx.values[_s21]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s23])) * ((ctx.values[_s23])))) + ((((ctx.values[_s25])) * ((ctx.values[_s25]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((float) Math.pow((Math.min(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s27])) * ((ctx.values[_s27])))) + ((((ctx.values[_s29])) * ((ctx.values[_s29]))))))))) * ((ctx.values[_s30]))), 1.0f)), (ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((((((((((((ctx.values[_s32])) * ((ctx.values[_s33])))) * ((ctx.values[_s34])))) * ((ctx.values[_s35])))) * ((ctx.values[_s36])))) * ((ctx.values[_s37])))) * ((ctx.values[_s38]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((float) Math.atan2((ctx.values[_s4]), (-((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((1.0f) - (((((((0.5f) - ((ctx.values[_s39])))) * ((ctx.values[_s41])))) * (2.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("k");
_s3 = ctx.slotFor("fx1");
_s4 = ctx.slotFor("rx1");
_s5 = ctx.slotFor("fy1");
_s6 = ctx.slotFor("ry1");
_s7 = ctx.slotFor("fx2");
_s8 = ctx.slotFor("rx2");
_s9 = ctx.slotFor("fy2");
_s10 = ctx.slotFor("ry2");
_s11 = ctx.slotFor("fx3");
_s12 = ctx.slotFor("rx3");
_s13 = ctx.slotFor("fy3");
_s14 = ctx.slotFor("ry3");
_s15 = ctx.slotFor("fx4");
_s16 = ctx.slotFor("rx4");
_s17 = ctx.slotFor("fy4");
_s18 = ctx.slotFor("ry4");
_s19 = ctx.slotFor("fx5");
_s20 = ctx.slotFor("rx5");
_s21 = ctx.slotFor("fy5");
_s22 = ctx.slotFor("ry5");
_s23 = ctx.slotFor("fx6");
_s24 = ctx.slotFor("rx6");
_s25 = ctx.slotFor("fy6");
_s26 = ctx.slotFor("ry6");
_s27 = ctx.slotFor("fx7");
_s28 = ctx.slotFor("rx7");
_s29 = ctx.slotFor("fy7");
_s30 = ctx.slotFor("ry7");
_s31 = ctx.slotFor("am");
_s32 = ctx.slotFor("amc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) * (1.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.9f))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.9f))) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * (0.9f))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) * (0.9f))) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) * (0.9f))) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.9f))) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) * (0.9f))) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) * (0.9f))) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s19])) * (0.9f))) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s21])) * (0.9f))) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s23])) * (0.9f))) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s25])) * (0.9f))) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s27])) * (0.9f))) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((ctx.values[_s29])) * (0.9f))) + ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((ctx.values[_s31])) * (0.9f))) + ((((ctx.values[_s32])) * (0.1f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("center");
_s1 = ctx.slotFor("rx1");
_s2 = ctx.slotFor("ry1");
_s3 = ctx.slotFor("rx2");
_s4 = ctx.slotFor("ry2");
_s5 = ctx.slotFor("rx3");
_s6 = ctx.slotFor("ry3");
_s7 = ctx.slotFor("rx4");
_s8 = ctx.slotFor("ry4");
_s9 = ctx.slotFor("rx5");
_s10 = ctx.slotFor("ry5");
_s11 = ctx.slotFor("rx6");
_s12 = ctx.slotFor("ry6");
_s13 = ctx.slotFor("rx7");
_s14 = ctx.slotFor("ry7");
_s15 = ctx.slotFor("amc");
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
float _t10;
float _t11;
float _t12;
float _t13;
float _t14;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t1 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((_t2 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((_t3 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t3 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((_t4 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t4 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((_t5 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t5 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((_t6 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t6 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((_t7 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t7 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((_t8 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t8 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((_t9 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t9 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((_t10 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t10 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((_t11 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t11 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((_t12 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t12 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((_t13 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t13 : 0f)) - (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((_t14 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t14 : 0f)) - (1.0f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ss");
_s1 = ctx.slotFor("ps");
_s2 = ctx.slotFor("center");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.3f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.2f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("p");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("mx");
_s5 = ctx.slotFor("k");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("my");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("lig");
_s10 = ctx.slotFor("blue");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("red");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (6.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) + (((((_t1 = (5.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (44.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s4])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t2 = (2.0f)) != 0f ? (((((float) Math.sin((ctx.values[_s3])))) * ((((((float) Math.sin((ctx.values[_s3])))) > (0.0f)) ? 1f : 0f)))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((1.0f) - ((ctx.values[_s0])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((float) Math.sqrt(Math.max(0f, (ctx.values[_s10]))))) * (2.0f))) - ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("k");
_s3 = ctx.slotFor("mxs");
_s4 = ctx.slotFor("g");
_s5 = ctx.slotFor("mys");
_s6 = ctx.slotFor("g2");
_s7 = ctx.slotFor("mx");
_s8 = ctx.slotFor("my");
_s9 = ctx.slotFor("t");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) * (1.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((ctx.values[_s3])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sin((ctx.values[_s5])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (0.1f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("g2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (3.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (3.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.8f, 0.0f))) / _t1 : 0f))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 500.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 3.14159f)));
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
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("p");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("mx");
_s5 = ctx.slotFor("k");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("my");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("lig");
_s10 = ctx.slotFor("blue");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("red");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) + (((((_t1 = (5.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (63.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s4])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t2 = (2.0f)) != 0f ? (((((float) Math.sin((ctx.values[_s3])))) * ((((((float) Math.sin((ctx.values[_s3])))) > (0.0f)) ? 1f : 0f)))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((1.0f) - ((ctx.values[_s0])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((float) Math.sqrt(Math.max(0f, (ctx.values[_s10]))))) * (2.0f))) - ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("k");
_s3 = ctx.slotFor("mxs");
_s4 = ctx.slotFor("g");
_s5 = ctx.slotFor("mys");
_s6 = ctx.slotFor("g2");
_s7 = ctx.slotFor("mx");
_s8 = ctx.slotFor("my");
_s9 = ctx.slotFor("t");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) * (1.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((ctx.values[_s3])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sin((ctx.values[_s5])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (0.1f)))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("g2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (3.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (3.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 1.0f, 0.0f))) / _t1 : 0f))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("p");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 3.14159f)));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (5.0f)))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.2f)))));
}
}
}
