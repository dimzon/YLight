package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen079 {
private AvsGen079() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F1.2|0", new P3());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F1.2|1", new P4());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F6|0", new P5());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F7|0", new P6());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F7|1", new P7());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F7|2", new P8());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F8|0", new P9());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F8|1", new P10());
m.put("Winamp 5 Picks/Tuggummi - Magma Flow II.avs|F8|2", new P11());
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xs2");
_s2 = ctx.slotFor("xt");
_s3 = ctx.slotFor("x1");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("ys2");
_s6 = ctx.slotFor("yt");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("sxt");
_s9 = ctx.slotFor("ys");
_s10 = ctx.slotFor("xt2");
_s11 = ctx.slotFor("ysft");
_s12 = ctx.slotFor("xs");
_s13 = ctx.slotFor("yt2");
_s14 = ctx.slotFor("syt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((((((ctx.values[_s4])) * ((ctx.values[_s5])))) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((ctx.values[_s8])))) + (((((float) Math.cos((((((((ctx.values[_s4])) * ((ctx.values[_s9])))) + ((ctx.values[_s10])))) + ((ctx.values[_s3])))))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s11])))) + (((((float) Math.cos((((((((ctx.values[_s0])) * ((ctx.values[_s12])))) + ((ctx.values[_s13])))) + ((ctx.values[_s7])))))) * ((ctx.values[_s14]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("xt2");
_s3 = ctx.slotFor("xts2");
_s4 = ctx.slotFor("xt3");
_s5 = ctx.slotFor("xts3");
_s6 = ctx.slotFor("yt");
_s7 = ctx.slotFor("yts");
_s8 = ctx.slotFor("yt3");
_s9 = ctx.slotFor("yts3");
_s10 = ctx.slotFor("gps");
_s11 = ctx.slotFor("gp");
_s12 = ctx.slotFor("g");
_s13 = ctx.slotFor("sxt");
_s14 = ctx.slotFor("syt");
_s15 = ctx.slotFor("xs");
_s16 = ctx.slotFor("xs2");
_s17 = ctx.slotFor("yt2");
_s18 = ctx.slotFor("ys");
_s19 = ctx.slotFor("ys2");
_s20 = ctx.slotFor("ysft");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.01f, 0.01f) * 0.5f)) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((EelRuntime.sqr((((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (2.0f))))) + ((ctx.values[_s10])))) + ((ctx.values[_s11])))) * (0.0015f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((EelRuntime.sqr(((float) Math.sin((ctx.values[_s6])))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((4.0f) + (((((float) Math.sin((((ctx.values[_s2])) * (0.75f))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((2.0f) + (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((4.0f) + (((((float) Math.sin((((ctx.values[_s17])) * (0.75f))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((2.0f) + (((float) Math.sin((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.02f) + ((((((ctx.values[_s10])) + ((ctx.values[_s11])))) * (0.025f)))))));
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
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("xts2");
_s3 = ctx.slotFor("xts3");
_s4 = ctx.slotFor("yts");
_s5 = ctx.slotFor("yts2");
_s6 = ctx.slotFor("yts3");
_s7 = ctx.slotFor("gps");
_s8 = ctx.slotFor("gp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) * (1.5f)))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - ((((EelRuntime.sqr((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f))))) * (0.2f)))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sqrt(Math.max(0f, (ctx.values[_s0]))))) * (7.0f)))));
}
}
public static final class P5 implements Eel.Program {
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
_s1 = ctx.slotFor("w");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("h");
_s4 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((_t0 = ((ctx.values[_s1]))) != 0f ? (8.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((_t1 = ((ctx.values[_s3]))) != 0f ? (8.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.2f)));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("ts");
_s2 = ctx.slotFor("t2");
_s3 = ctx.slotFor("ts2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("bi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((ctx.values[_s0])))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((((float) Math.sin((ctx.values[_s2])))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.45f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ts");
_s1 = ctx.slotFor("ts2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 500.0f))) / _t0 : 0f)) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 500.0f))) / _t1 : 0f)) - (0.25f)))));
}
}
public static final class P8 implements Eel.Program {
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
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.sin((((ctx.values[_s0])) * (1.225f))))) * (0.475f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("ts");
_s2 = ctx.slotFor("gps");
_s3 = ctx.slotFor("gp");
_s4 = ctx.slotFor("g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.01f, 0.01f) * 0.5f)) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((EelRuntime.sqr((((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (2.0f))))) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (5.0E-4f)))));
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
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("ts");
_s2 = ctx.slotFor("gps");
_s3 = ctx.slotFor("gp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
}
}
}
