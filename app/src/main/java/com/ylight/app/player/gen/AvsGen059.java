package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen059 {
private AvsGen059() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F1|0", new P0());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F1|1", new P1());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F1|2", new P2());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F1|3", new P3());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F3|0", new P4());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F3|1", new P5());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F3|2", new P6());
m.put("Winamp 5 Picks/Nic01 - Rototronik.avs|F3|3", new P7());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p");
_s1 = ctx.slotFor("p1");
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("s1");
_s4 = ctx.slotFor("i");
_s5 = ctx.slotFor("pi");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("z1");
_s9 = ctx.slotFor("c");
_s10 = ctx.slotFor("xc");
_s11 = ctx.slotFor("xs");
_s12 = ctx.slotFor("y2");
_s13 = ctx.slotFor("z2");
_s14 = ctx.slotFor("ys");
_s15 = ctx.slotFor("yc");
_s16 = ctx.slotFor("x2");
_s17 = ctx.slotFor("zc");
_s18 = ctx.slotFor("zs");
_s19 = ctx.slotFor("x");
_s20 = ctx.slotFor("y");
_s21 = ctx.slotFor("red");
_s22 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((_t0 = (20.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) + (1.0f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - ((((((_t1 = (20.0f)) != 0f ? ((ctx.values[_s0])) % _t1 : 0f)) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s4])) * ((ctx.values[_s5])))) * (4.0f))))) * ((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.cos((((((ctx.values[_s4])) * ((ctx.values[_s5])))) * (4.0f))))) * ((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t2 = (25.0f)) != 0f ? ((ctx.values[_s1])) % _t2 : 0f)) * (0.04f)), 0.0f))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t3 = (25.0f)) != 0f ? ((ctx.values[_s1])) % _t3 : 0f)) * (0.04f)), 0.0f))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((-(((((ctx.values[_s0])) < (500.0f)) ? 1f : 0f)))) * (0.5f))) + (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((2.0f) - ((((ctx.values[_s6])) * ((ctx.values[_s6])))))) - ((((ctx.values[_s7])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s7])) * ((ctx.values[_s10])))) - ((((ctx.values[_s8])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s7])) * ((ctx.values[_s11])))) + ((((ctx.values[_s8])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s13])) * ((ctx.values[_s14])))) + ((((ctx.values[_s6])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s13])) * ((ctx.values[_s15])))) - ((((ctx.values[_s6])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s16])) * ((ctx.values[_s17])))) - ((((ctx.values[_s12])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s12])) * ((ctx.values[_s17])))) + ((((ctx.values[_s16])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t4 = (((2.0f) + ((ctx.values[_s8]))))) != 0f ? ((ctx.values[_s6])) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t5 = (((2.0f) + ((ctx.values[_s8]))))) != 0f ? ((ctx.values[_s7])) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((1.0f) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s0])) == (500.0f)) ? 1f : 0f)) * (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) - ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rx");
_s1 = ctx.slotFor("rdx");
_s2 = ctx.slotFor("ry");
_s3 = ctx.slotFor("rdy");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rdz");
_s6 = ctx.slotFor("xs");
_s7 = ctx.slotFor("ys");
_s8 = ctx.slotFor("zs");
_s9 = ctx.slotFor("xc");
_s10 = ctx.slotFor("yc");
_s11 = ctx.slotFor("zc");
_s12 = ctx.slotFor("t");
_s13 = ctx.slotFor("p");
_s14 = ctx.slotFor("p1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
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
_s0 = ctx.slotFor("rdx");
_s1 = ctx.slotFor("rdy");
_s2 = ctx.slotFor("rdz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2500.0f)) != 0f ? (((_t1 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (500.0f))) - (250.0f))) % _t1 : 0f)) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t2 = (2500.0f)) != 0f ? (((_t3 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.05f, 0.0f))) * (500.0f))) - (250.0f))) % _t3 : 0f)) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t4 = (2500.0f)) != 0f ? (((_t5 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (500.0f))) - (250.0f))) % _t5 : 0f)) / _t4 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1000.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("p");
_s1 = ctx.slotFor("p1");
_s2 = ctx.slotFor("s1");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("z1");
_s8 = ctx.slotFor("xc");
_s9 = ctx.slotFor("xs");
_s10 = ctx.slotFor("y2");
_s11 = ctx.slotFor("z2");
_s12 = ctx.slotFor("ys");
_s13 = ctx.slotFor("yc");
_s14 = ctx.slotFor("x2");
_s15 = ctx.slotFor("zc");
_s16 = ctx.slotFor("zs");
_s17 = ctx.slotFor("x");
_s18 = ctx.slotFor("y");
_s19 = ctx.slotFor("red");
_s20 = ctx.slotFor("green");
_s21 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) + (1.0f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - ((((((_t1 = (10.0f)) != 0f ? ((ctx.values[_s0])) % _t1 : 0f)) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * (4.0f))))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * (4.0f))))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t2 = (25.0f)) != 0f ? ((ctx.values[_s1])) % _t2 : 0f)) * (0.04f)), 0.0f))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((EelRuntime.visBandAvg(ctx.wave, ((((_t3 = (25.0f)) != 0f ? ((ctx.values[_s1])) % _t3 : 0f)) * (0.04f)), 0.0f))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s0])) < (251.0f)) ? 1f : 0f)) * (0.5f))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * ((ctx.values[_s8])))) - ((((ctx.values[_s7])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) * ((ctx.values[_s9])))) + ((((ctx.values[_s7])) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s11])) * ((ctx.values[_s12])))) + ((((ctx.values[_s5])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) - ((((ctx.values[_s5])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s14])) * ((ctx.values[_s15])))) - ((((ctx.values[_s10])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s10])) * ((ctx.values[_s15])))) + ((((ctx.values[_s14])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t4 = (((2.0f) + ((ctx.values[_s7]))))) != 0f ? ((ctx.values[_s5])) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t5 = (((2.0f) + ((ctx.values[_s7]))))) != 0f ? ((ctx.values[_s6])) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((0.5f) - (((((ctx.values[_s0])) == (251.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s19]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rx");
_s1 = ctx.slotFor("rdx");
_s2 = ctx.slotFor("ry");
_s3 = ctx.slotFor("rdy");
_s4 = ctx.slotFor("rz");
_s5 = ctx.slotFor("rdz");
_s6 = ctx.slotFor("xs");
_s7 = ctx.slotFor("ys");
_s8 = ctx.slotFor("zs");
_s9 = ctx.slotFor("xc");
_s10 = ctx.slotFor("yc");
_s11 = ctx.slotFor("zc");
_s12 = ctx.slotFor("t");
_s13 = ctx.slotFor("p");
_s14 = ctx.slotFor("p1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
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
_s0 = ctx.slotFor("rdx");
_s1 = ctx.slotFor("rdy");
_s2 = ctx.slotFor("rdz");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2500.0f)) != 0f ? (((_t1 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (500.0f))) - (250.0f))) % _t1 : 0f)) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t2 = (2500.0f)) != 0f ? (((_t3 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.05f, 0.0f))) * (500.0f))) - (250.0f))) % _t3 : 0f)) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t4 = (2500.0f)) != 0f ? (((_t5 = (250.0f)) != 0f ? ((((((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (500.0f))) - (250.0f))) % _t5 : 0f)) / _t4 : 0f))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 500.0f)));
}
}
}
