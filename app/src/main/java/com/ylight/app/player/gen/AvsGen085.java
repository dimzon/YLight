package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen085 {
private AvsGen085() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.0|3", new P3());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.1|0", new P4());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.1|2", new P5());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F1.1|3", new P6());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F4|0", new P7());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F4|1", new P8());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F4|2", new P9());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F4|3", new P10());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F6|0", new P11());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F6|1", new P12());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F6|2", new P13());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F6|3", new P14());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F8|0", new P15());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F8|1", new P16());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F8|2", new P17());
m.put("Winamp 5 Picks/UnConeD -  Zero-G Maze.avs|F8|3", new P18());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) + ((((((ctx.values[_s3])) * (3.14159f))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((ctx.values[_s4])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s1]))))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("red");
_s3 = ctx.slotFor("go");
_s4 = ctx.slotFor("green");
_s5 = ctx.slotFor("bo");
_s6 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s1])))))) * (0.5f))) + (1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s3])))))) * (0.5f))) + (1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s5])))))) * (0.5f))) + (1.3f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ro");
_s1 = ctx.slotFor("go");
_s2 = ctx.slotFor("bo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("xx");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("yy");
_s6 = ctx.slotFor("ca");
_s7 = ctx.slotFor("sa");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + (((_t0 = (10.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) + (((_t1 = (10.0f)) != 0f ? ((ctx.values[_s4])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s2])) * ((ctx.values[_s6])))) + ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s5])) * ((ctx.values[_s6])))) - ((((ctx.values[_s2])) * ((ctx.values[_s7]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rv");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("dy");
_s3 = ctx.slotFor("ra");
_s4 = ctx.slotFor("ca");
_s5 = ctx.slotFor("sa");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 628.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("rv");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("dy");
_s3 = ctx.slotFor("ca");
_s4 = ctx.slotFor("sa");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 628.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("go");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("bo");
_s9 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.2f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t0 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t0 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t1 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s6])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t1 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((_t2 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t2 : 0f)) + (0.5f)))));
}
}
public static final class P8 implements Eel.Program {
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
public static final class P9 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("go");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("bo");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.5f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s6])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P12 implements Eel.Program {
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
public static final class P13 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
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
_s19 = ctx.slotFor("oy");
_s20 = ctx.slotFor("k1");
_s21 = ctx.slotFor("ox");
_s22 = ctx.slotFor("k2");
_s23 = ctx.slotFor("oz");
_s24 = ctx.slotFor("k3");
_s25 = ctx.slotFor("k");
_s26 = ctx.slotFor("ix");
_s27 = ctx.slotFor("iy");
_s28 = ctx.slotFor("iz");
_s29 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(((float) Math.cos((ctx.values[_s0])))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.6f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s4])) * ((ctx.values[_s7])))) - ((((ctx.values[_s5])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s4])) * ((ctx.values[_s8])))) + ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s10])) * ((ctx.values[_s11])))) - ((((ctx.values[_s6])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s10])) * ((ctx.values[_s12])))) + ((((ctx.values[_s6])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s9])) * ((ctx.values[_s15])))) - ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s9])) * ((ctx.values[_s16])))) + ((((ctx.values[_s14])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (Math.abs(((_t0 = ((ctx.values[_s13]))) != 0f ? ((((-(1.0f))) - ((ctx.values[_s19])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((ctx.values[_s20])) * ((ctx.values[_s13])))) < (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs(((_t1 = ((ctx.values[_s13]))) != 0f ? (((1.0f) - ((ctx.values[_s19])))) / _t1 : 0f)))) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.abs(((_t2 = ((ctx.values[_s17]))) != 0f ? ((((-(1.0f))) - ((ctx.values[_s21])))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((((ctx.values[_s22])) * ((ctx.values[_s17])))) < (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs(((_t3 = ((ctx.values[_s17]))) != 0f ? (((1.0f) - ((ctx.values[_s21])))) / _t3 : 0f)))) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (Math.abs(((_t4 = ((ctx.values[_s18]))) != 0f ? ((((-(1.0f))) - ((ctx.values[_s23])))) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((ctx.values[_s24])) * ((ctx.values[_s18])))) < (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs(((_t5 = ((ctx.values[_s18]))) != 0f ? (((1.0f) - ((ctx.values[_s23])))) / _t5 : 0f)))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.min((Math.min((Math.max((ctx.values[_s20]), (ctx.values[_s22]))), (Math.max((ctx.values[_s22]), (ctx.values[_s24]))))), (Math.max((ctx.values[_s20]), (ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s17])) * ((ctx.values[_s25])))) - ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s13])) * ((ctx.values[_s25])))) - ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s18])) * ((ctx.values[_s25])))) - ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s25])) == ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s26])))) : (((((((ctx.values[_s25])) == ((ctx.values[_s22]))) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s27])))) : ((-((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s25])) == ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : (((((((ctx.values[_s25])) == ((ctx.values[_s22]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) + ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s26])) * ((ctx.values[_s26])))) + ((((ctx.values[_s27])) * ((ctx.values[_s27])))))) + ((((ctx.values[_s28])) * ((ctx.values[_s28])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((_t6 = ((ctx.values[_s1]))) != 0f ? (2.0f) / _t6 : 0f)) - (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.asin(EelRuntime.clamp(((float) Math.sin((((ctx.values[_s2])) * (2.7f)))), -1f, 1f)))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.asin(EelRuntime.clamp(((float) Math.sin((((ctx.values[_s3])) * (2.7f)))), -1f, 1f)))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s29])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s29])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s29]))))))));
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
_s16 = ctx.slotFor("ox");
_s17 = ctx.slotFor("oy");
_s18 = ctx.slotFor("oz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + ((ctx.values[_s2])))) - (((((((0.03f) * (((float) Math.cos(((_t0 = (9.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))))) * (((float) Math.cos(((_t1 = (20.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)))))) * (((float) Math.sin(((float) Math.sin(((_t2 = (9.0f)) != 0f ? ((ctx.values[_s0])) / _t2 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) + (((((((0.03f) * (((float) Math.sin(((_t3 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)))))) * (((float) Math.cos(((_t4 = (22.0f)) != 0f ? ((ctx.values[_s0])) / _t4 : 0f)))))) * (((float) Math.sin(((float) Math.cos(((_t5 = (31.0f)) != 0f ? ((ctx.values[_s0])) / _t5 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + ((ctx.values[_s6])))) + (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + ((ctx.values[_s13])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s14])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + ((ctx.values[_s15])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.sin((((ctx.values[_s0])) * (0.5f))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.sin((((ctx.values[_s0])) * (0.53f))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.sin((((ctx.values[_s0])) * (0.57f))))) * (0.5f)))));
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
_s0 = ctx.slotFor("rxt");
_s1 = ctx.slotFor("ryt");
_s2 = ctx.slotFor("rzt");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t0 : 0f)) * ((EelRuntime.sgn((-((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t1 : 0f)) * ((EelRuntime.sgn((-((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (320.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t2 : 0f)) - (0.125f)))));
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
