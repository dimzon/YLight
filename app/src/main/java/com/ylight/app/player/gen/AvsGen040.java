package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen040 {
private AvsGen040() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.4|0", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.4|3", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.5|0", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F1.5|3", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F2|0", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F2|1", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F2|2", new P9());
m.put("Winamp 5 Picks/S_KuPeRS - Arctic Rainbow.avs|F3|0", new P10());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xm1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ym1");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("h1");
_s7 = ctx.slotFor("d1");
_s8 = ctx.slotFor("bm1");
_s9 = ctx.slotFor("rm1");
_s10 = ctx.slotFor("bm2");
_s11 = ctx.slotFor("xm2");
_s12 = ctx.slotFor("ym2");
_s13 = ctx.slotFor("d2");
_s14 = ctx.slotFor("rm2");
_s15 = ctx.slotFor("xm3");
_s16 = ctx.slotFor("ym3");
_s17 = ctx.slotFor("d3");
_s18 = ctx.slotFor("rm3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((((float) Math.sin((((((ctx.values[_s4])) * ((ctx.values[_s6])))) + ((ctx.values[_s7])))))) * ((ctx.values[_s8])))))) + ((((ctx.values[_s9])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s1])))) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s3])))) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((((float) Math.sin((((((ctx.values[_s4])) * (4.0f))) + ((ctx.values[_s13])))))) * ((ctx.values[_s10])))))) + ((((ctx.values[_s14])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s11])))) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s12])))) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((((float) Math.sin((((((ctx.values[_s4])) * (4.0f))) + ((ctx.values[_s17])))))) * ((ctx.values[_s8])))))) + ((((ctx.values[_s18])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4])))) - ((ctx.values[_s16]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("x1r");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("y1r");
_s4 = ctx.slotFor("xm1");
_s5 = ctx.slotFor("ym1");
_s6 = ctx.slotFor("d1");
_s7 = ctx.slotFor("d1r");
_s8 = ctx.slotFor("r1");
_s9 = ctx.slotFor("r1r");
_s10 = ctx.slotFor("rm1");
_s11 = ctx.slotFor("x2");
_s12 = ctx.slotFor("x2r");
_s13 = ctx.slotFor("y2");
_s14 = ctx.slotFor("y2r");
_s15 = ctx.slotFor("xm2");
_s16 = ctx.slotFor("ym2");
_s17 = ctx.slotFor("d2");
_s18 = ctx.slotFor("d2r");
_s19 = ctx.slotFor("r2");
_s20 = ctx.slotFor("r2r");
_s21 = ctx.slotFor("rm2");
_s22 = ctx.slotFor("x3");
_s23 = ctx.slotFor("x3r");
_s24 = ctx.slotFor("y3");
_s25 = ctx.slotFor("y3r");
_s26 = ctx.slotFor("xm3");
_s27 = ctx.slotFor("ym3");
_s28 = ctx.slotFor("d3");
_s29 = ctx.slotFor("d3r");
_s30 = ctx.slotFor("r3");
_s31 = ctx.slotFor("r3r");
_s32 = ctx.slotFor("rm3");
_s33 = ctx.slotFor("b1");
_s34 = ctx.slotFor("b2");
_s35 = ctx.slotFor("bm1");
_s36 = ctx.slotFor("bm2");
_s37 = ctx.slotFor("h1");
_s38 = ctx.slotFor("h1c");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t0 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s8])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * (0.93f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sin((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t1 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s20])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.sin((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) + ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) + ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((_t2 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s31])))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) * (0.92f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((ctx.values[_s33])) * (0.92f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((ctx.values[_s34])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((_t3 = (((25.0f) - ((ctx.values[_s33]))))) != 0f ? (1.0f) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((_t4 = (((30.0f) + ((ctx.values[_s34]))))) != 0f ? (1.0f) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((_t5 = (20.0f)) != 0f ? ((((((ctx.values[_s37])) * (19.0f))) + ((ctx.values[_s38])))) / _t5 : 0f))));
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
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1r");
_s1 = ctx.slotFor("r1r");
_s2 = ctx.slotFor("x1r");
_s3 = ctx.slotFor("y1r");
_s4 = ctx.slotFor("d2r");
_s5 = ctx.slotFor("r2r");
_s6 = ctx.slotFor("x2r");
_s7 = ctx.slotFor("y2r");
_s8 = ctx.slotFor("d3r");
_s9 = ctx.slotFor("r3r");
_s10 = ctx.slotFor("x3r");
_s11 = ctx.slotFor("y3r");
_s12 = ctx.slotFor("b1");
_s13 = ctx.slotFor("b2");
_s14 = ctx.slotFor("h1c");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t5 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t6 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t8 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t8 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((_t9 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t9 : 0f)) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((_t10 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t10 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((_t11 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t11 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((_t12 = (2.0f)) != 0f ? ((EelRuntime.rand(ctx, 8.0f))) / _t12 : 0f)) + (1.0f)))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(0.99f))) + (((_t0 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
}
}
public static final class P5 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.99f) + (((_t0 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("r1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1");
_s1 = ctx.slotFor("r1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.95f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1r");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s0])))) / _t0 : 0f))));
}
}
}
