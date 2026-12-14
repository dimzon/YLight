package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen042 {
private AvsGen042() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/s_kupers - gace.avs|F1.1|0", new P0());
m.put("Community Picks/s_kupers - gace.avs|F1.1|1", new P1());
m.put("Community Picks/s_kupers - gace.avs|F1.1|2", new P2());
m.put("Community Picks/s_kupers - gace.avs|F1.3.3|0", new P3());
m.put("Community Picks/s_kupers - gace.avs|F1.3.3|3", new P4());
m.put("Community Picks/s_kupers - gace.avs|F1.3.4|0", new P5());
m.put("Community Picks/s_kupers - gace.avs|F1.3.4|3", new P6());
m.put("Community Picks/s_kupers - gace.avs|F1.3.5|0", new P7());
m.put("Community Picks/s_kupers - gace.avs|F1.3.5|3", new P8());
m.put("Community Picks/s_kupers - gace.avs|F1.3.6|0", new P9());
m.put("Community Picks/s_kupers - gace.avs|F1.3.6|3", new P10());
m.put("Community Picks/s_kupers - gace.avs|F1.3.7|0", new P11());
m.put("Community Picks/s_kupers - gace.avs|F1.3.7|3", new P12());
m.put("Community Picks/s_kupers - gace.avs|F1.3.8|0", new P13());
m.put("Community Picks/s_kupers - gace.avs|F1.3.8|3", new P14());
m.put("Community Picks/s_kupers - gace.avs|F1.3.9|0", new P15());
m.put("Community Picks/s_kupers - gace.avs|F1.3.9|3", new P16());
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
_s0 = ctx.slotFor("cr1");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("sr1");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("xm2");
_s5 = ctx.slotFor("xi");
_s6 = ctx.slotFor("ym2");
_s7 = ctx.slotFor("yi");
_s8 = ctx.slotFor("xm3");
_s9 = ctx.slotFor("ym3");
_s10 = ctx.slotFor("x1");
_s11 = ctx.slotFor("y1");
_s12 = ctx.slotFor("cr2");
_s13 = ctx.slotFor("sr2");
_s14 = ctx.slotFor("xm");
_s15 = ctx.slotFor("ym");
_s16 = ctx.slotFor("eqi");
_s17 = ctx.slotFor("rad");
_s18 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((((ctx.values[_s2])) * ((ctx.values[_s3])))))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s1])))) - ((((ctx.values[_s0])) * ((ctx.values[_s3])))))) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s5])) - ((((((ctx.values[_s8])) * ((ctx.values[_s5])))) * ((ctx.values[_s5])))))) + (((((((2.0f) * ((ctx.values[_s5])))) * ((ctx.values[_s7])))) * ((ctx.values[_s9])))))) + ((((((ctx.values[_s8])) * ((ctx.values[_s7])))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((((((((-(2.0f))) * ((ctx.values[_s8])))) * ((ctx.values[_s5])))) * ((ctx.values[_s7])))) - ((((((ctx.values[_s5])) * ((ctx.values[_s5])))) * ((ctx.values[_s9])))))) + ((ctx.values[_s7])))) + ((((((ctx.values[_s7])) * ((ctx.values[_s7])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s12])) * ((ctx.values[_s10])))) + ((((ctx.values[_s13])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s13])) * ((ctx.values[_s10])))) - ((((ctx.values[_s12])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t0 = ((((EelRuntime.sqr((((ctx.values[_s1])) - ((ctx.values[_s14])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) - ((ctx.values[_s15]))))))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s14])) + ((((((ctx.values[_s17])) * ((((ctx.values[_s1])) - ((ctx.values[_s14])))))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s15])) + ((((((ctx.values[_s17])) * ((((ctx.values[_s3])) - ((ctx.values[_s15])))))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((_t1 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t1 : 0f)) * (2.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xm");
_s1 = ctx.slotFor("xmc");
_s2 = ctx.slotFor("ym");
_s3 = ctx.slotFor("ymc");
_s4 = ctx.slotFor("xm2");
_s5 = ctx.slotFor("xm2c");
_s6 = ctx.slotFor("ym2");
_s7 = ctx.slotFor("ym2c");
_s8 = ctx.slotFor("xm3");
_s9 = ctx.slotFor("xm3c");
_s10 = ctx.slotFor("ym3");
_s11 = ctx.slotFor("ym3c");
_s12 = ctx.slotFor("rad");
_s13 = ctx.slotFor("radc");
_s14 = ctx.slotFor("r1");
_s15 = ctx.slotFor("r1r");
_s16 = ctx.slotFor("r2");
_s17 = ctx.slotFor("r2r");
_s18 = ctx.slotFor("cr1");
_s19 = ctx.slotFor("sr1");
_s20 = ctx.slotFor("cr2");
_s21 = ctx.slotFor("sr2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.9f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.9f))) + ((((ctx.values[_s7])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.9f))) + ((((ctx.values[_s9])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) * (0.9f))) + ((((ctx.values[_s11])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) * (0.9f))) + ((((ctx.values[_s13])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.cos((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sin((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.cos((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sin((ctx.values[_s16]))))));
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
_s0 = ctx.slotFor("xmc");
_s1 = ctx.slotFor("ymc");
_s2 = ctx.slotFor("xm2c");
_s3 = ctx.slotFor("ym2c");
_s4 = ctx.slotFor("xm3c");
_s5 = ctx.slotFor("ym3c");
_s6 = ctx.slotFor("radc");
_s7 = ctx.slotFor("r1r");
_s8 = ctx.slotFor("r2r");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f)) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t4 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t5 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t6 : 0f)) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t8 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t8 : 0f)) - (0.05f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.25f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P5 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.25f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-((ctx.values[_s0]))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P7 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-((ctx.values[_s0])))) + (1.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - (1.0f)))));
}
}
public static final class P10 implements Eel.Program {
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
public static final class P11 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) + (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P12 implements Eel.Program {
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
public static final class P13 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) - (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
}
}
public static final class P14 implements Eel.Program {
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
public static final class P15 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.75f))) - (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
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
}
