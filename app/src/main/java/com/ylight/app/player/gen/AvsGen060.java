package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen060 {
private AvsGen060() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F2.3|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F2.3|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F2.3|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F2.3|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F5|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F5|1", new P5());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F5|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F5|3", new P7());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F6|0", new P8());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F7|0", new P9());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F7|1", new P10());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F7|2", new P11());
m.put("Winamp 5 Picks/UnConeD - Cubic Flower.avs|F7|3", new P12());
}
public static final class P0 implements Eel.Program {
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("rf");
_s4 = ctx.slotFor("o");
_s5 = ctx.slotFor("do");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (20.0f)) != 0f ? (((float) Math.cos((((((ctx.values[_s2])) * ((ctx.values[_s3])))) + ((ctx.values[_s4])))))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s5]))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("o");
_s1 = ctx.slotFor("do");
_s2 = ctx.slotFor("dt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.25f))) + ((((ctx.values[_s2])) * (0.75f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("do");
_s1 = ctx.slotFor("rf");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (50.0f)) != 0f ? ((((EelRuntime.rand(ctx, 30.0f))) - (15.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.rand(ctx, 4.0f))) + (3.0f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tsc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("aa");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("go");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("bo");
_s10 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.8f))) - (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((_t0 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((ctx.values[_s0])) * (2.0f))))))) / _t0 : 0f)) + (0.5f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((_t1 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s7])))) + ((((ctx.values[_s0])) * (2.0f))))))) / _t1 : 0f)) + (0.5f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((_t2 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s9])))) + ((((ctx.values[_s0])) * (2.0f))))))) / _t2 : 0f)) + (0.5f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) + (1.0f))) - ((Math.min((((((ctx.values[_s6])) + ((ctx.values[_s8])))) + ((ctx.values[_s10]))), 1.0f)))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("aa");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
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
_s0 = ctx.slotFor("aa");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 40.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2.5f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("dx");
_s5 = ctx.slotFor("dy");
_s6 = ctx.slotFor("dz");
_s7 = ctx.slotFor("cz");
_s8 = ctx.slotFor("sz");
_s9 = ctx.slotFor("dx1");
_s10 = ctx.slotFor("dy1");
_s11 = ctx.slotFor("cx");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("dy2");
_s14 = ctx.slotFor("dz2");
_s15 = ctx.slotFor("cy");
_s16 = ctx.slotFor("sy");
_s17 = ctx.slotFor("dx3");
_s18 = ctx.slotFor("dz3");
_s19 = ctx.slotFor("k1");
_s20 = ctx.slotFor("k2");
_s21 = ctx.slotFor("k3");
_s22 = ctx.slotFor("k");
_s23 = ctx.slotFor("ix");
_s24 = ctx.slotFor("iy");
_s25 = ctx.slotFor("iz");
_s26 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s4])) * ((ctx.values[_s7])))) - ((((ctx.values[_s5])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s4])) * ((ctx.values[_s8])))) + ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s10])) * ((ctx.values[_s11])))) - ((((ctx.values[_s6])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s10])) * ((ctx.values[_s12])))) + ((((ctx.values[_s6])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s9])) * ((ctx.values[_s15])))) - ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s9])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.abs(((_t0 = ((ctx.values[_s13]))) != 0f ? ((-(1.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (Math.abs(((_t1 = ((ctx.values[_s17]))) != 0f ? ((-(1.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.abs(((_t2 = ((ctx.values[_s18]))) != 0f ? ((-(1.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.min((Math.min((ctx.values[_s19]), (ctx.values[_s20]))), (ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s17])) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s13])) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s18])) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s22])) == ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s23])))) : ((-((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s22])) == ((ctx.values[_s21]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s23])) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.max((Math.max(((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s23])) * ((ctx.values[_s23])))) + ((((ctx.values[_s24])) * ((ctx.values[_s24])))))))), ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s23])) * ((ctx.values[_s23])))) + ((((ctx.values[_s25])) * ((ctx.values[_s25])))))))))), ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s24])) * ((ctx.values[_s24])))) + ((((ctx.values[_s25])) * ((ctx.values[_s25])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((_t3 = ((ctx.values[_s1]))) != 0f ? (7.0f) / _t3 : 0f)) - (5.2f)))));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
private int _s15;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("rxo");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sx");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("sy");
_s11 = ctx.slotFor("cz");
_s12 = ctx.slotFor("sz");
_s13 = ctx.slotFor("rxt");
_s14 = ctx.slotFor("ryt");
_s15 = ctx.slotFor("rzt");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + ((ctx.values[_s2])))) - (((((((0.02f) * (((float) Math.cos(((_t0 = (11.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))))) * (((float) Math.cos(((_t1 = (20.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)))))) * (((float) Math.sin(((float) Math.sin(((_t2 = (9.0f)) != 0f ? ((ctx.values[_s0])) / _t2 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) + (((((((0.02f) * (((float) Math.sin(((_t3 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)))))) * (((float) Math.cos(((_t4 = (22.0f)) != 0f ? ((ctx.values[_s0])) / _t4 : 0f)))))) * (((float) Math.sin(((float) Math.cos(((_t5 = (31.0f)) != 0f ? ((ctx.values[_s0])) / _t5 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + ((ctx.values[_s6])))) + (((((((0.02f) * (((float) Math.sin(((_t6 = (12.0f)) != 0f ? ((ctx.values[_s0])) / _t6 : 0f)))))) * (((float) Math.cos(((_t7 = (23.0f)) != 0f ? ((ctx.values[_s0])) / _t7 : 0f)))))) * (((float) Math.sin(((float) Math.cos(((_t8 = (11.0f)) != 0f ? ((ctx.values[_s0])) / _t8 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t9 = (4.0f)) != 0f ? ((((((ctx.values[_s2])) * (3.0f))) + ((ctx.values[_s13])))) / _t9 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t10 = (4.0f)) != 0f ? ((((((ctx.values[_s4])) * (3.0f))) + ((ctx.values[_s14])))) / _t10 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t11 = (4.0f)) != 0f ? ((((((ctx.values[_s6])) * (3.0f))) + ((ctx.values[_s15])))) / _t11 : 0f))));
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
_s0 = ctx.slotFor("rxt");
_s1 = ctx.slotFor("ryt");
_s2 = ctx.slotFor("rzt");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t0 : 0f)) * ((EelRuntime.sgn((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t1 : 0f)) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t2 : 0f)) - (0.1f)))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("rx");
_s2 = ctx.slotFor("ry");
_s3 = ctx.slotFor("rz");
_s4 = ctx.slotFor("rxo");
_s5 = ctx.slotFor("ryo");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("rxt");
_s8 = ctx.slotFor("ryt");
_s9 = ctx.slotFor("rzt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.57f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
}
}
}
