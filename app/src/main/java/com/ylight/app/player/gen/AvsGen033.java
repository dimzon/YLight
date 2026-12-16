package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen033 {
private AvsGen033() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F0|0", new P0());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F0|1", new P1());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F0|2", new P2());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F0|3", new P3());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F1|0", new P4());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F1|1", new P5());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F1|2", new P6());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F1|3", new P7());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F4|0", new P8());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F6|0", new P9());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F6|1", new P10());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F6|2", new P11());
m.put("Winamp 5 Picks/D&L - Life Is Violated.avs|F6|3", new P12());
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
_s0 = ctx.slotFor("ex");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("xa");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("ey");
_s5 = ctx.slotFor("ya");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("v");
_s9 = ctx.slotFor("dv");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) * ((ctx.values[_s1])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((((((float) Math.cos((ctx.values[_s7])))) * ((ctx.values[_s8])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((float) Math.sin((ctx.values[_s7])))) * ((ctx.values[_s8])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.abs((((ctx.values[_s8])) * (6.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("nxa");
_s4 = ctx.slotFor("lxa");
_s5 = ctx.slotFor("xa");
_s6 = ctx.slotFor("nya");
_s7 = ctx.slotFor("lya");
_s8 = ctx.slotFor("ya");
_s9 = ctx.slotFor("nxb");
_s10 = ctx.slotFor("lxb");
_s11 = ctx.slotFor("xb");
_s12 = ctx.slotFor("nyb");
_s13 = ctx.slotFor("lyb");
_s14 = ctx.slotFor("yb");
_s15 = ctx.slotFor("ex");
_s16 = ctx.slotFor("ey");
_s17 = ctx.slotFor("d");
_s18 = ctx.slotFor("r");
_s19 = ctx.slotFor("dv");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - (((((((float) Math.cos(((_t0 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s0])) * (3.1415f))) / _t0 : 0f)))) + (1.0f))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) - ((ctx.values[_s4])))) * ((ctx.values[_s2])))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s6])) - ((ctx.values[_s7])))) * ((ctx.values[_s2])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((ctx.values[_s9])) - ((ctx.values[_s10])))) * ((ctx.values[_s2])))) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((((ctx.values[_s12])) - ((ctx.values[_s13])))) * ((ctx.values[_s2])))) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s11])) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s14])) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s15])))) + ((EelRuntime.sqr((ctx.values[_s16])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.atan(((_t1 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s16])) / _t1 : 0f)))) + (((_t2 = (2.0f)) != 0f ? (3.1415f) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s17])) * (2.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("nxa");
_s3 = ctx.slotFor("lxa");
_s4 = ctx.slotFor("nya");
_s5 = ctx.slotFor("lya");
_s6 = ctx.slotFor("nxb");
_s7 = ctx.slotFor("lxb");
_s8 = ctx.slotFor("nyb");
_s9 = ctx.slotFor("lyb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("xa");
_s2 = ctx.slotFor("ya");
_s3 = ctx.slotFor("xb");
_s4 = ctx.slotFor("yb");
_s5 = ctx.slotFor("c");
_s6 = ctx.slotFor("f");
_s7 = ctx.slotFor("nxa");
_s8 = ctx.slotFor("nya");
_s9 = ctx.slotFor("nxb");
_s10 = ctx.slotFor("nyb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.75f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) * (0.02f)))));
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
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("dr");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("dd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("beatdiv");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("dl");
_s5 = ctx.slotFor("dt");
_s6 = ctx.slotFor("speed");
_s7 = ctx.slotFor("dr");
_s8 = ctx.slotFor("dd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? (((_t1 = ((ctx.values[_s2]))) != 0f ? ((((((ctx.values[_s0])) * (((float) Math.PI)))) * (2.0f))) / _t1 : 0f)) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s6])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - (((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s6]))))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("dt");
_s3 = ctx.slotFor("dl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("f");
_s2 = ctx.slotFor("dt");
_s3 = ctx.slotFor("dl");
_s4 = ctx.slotFor("beatdiv");
_s5 = ctx.slotFor("speed");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.15f)));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (((float) Math.cos((ctx.values[_s0]))))) != 0f ? (((float) Math.sin((ctx.values[_s0])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s1]))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dr");
_s1 = ctx.slotFor("speed");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("$PI");
_s1 = ctx.slotFor("dr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("speed");
_s1 = ctx.slotFor("$PI");
_s2 = ctx.slotFor("dr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) * ((ctx.values[_s1]))))));
}
}
}
