package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen051 {
private AvsGen051() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F4.2|0", new P0());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F4.2|3", new P1());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F4.3|0", new P2());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F4.3|3", new P3());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F5|0", new P4());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F5|1", new P5());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F5|2", new P6());
m.put("Winamp 5 Picks/Duo - Alien Heart.avs|F5|3", new P7());
}
public static final class P0 implements Eel.Program {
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
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("v");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((((EelRuntime.visBandAvg(ctx.spec, 0.1f, 0.0f) * 0.5f)) != 0f ? (0.0f) : ((((ctx.values[_s4])) * (5.0f)))))))));
}
}
public static final class P1 implements Eel.Program {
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("v");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f)) != 0f ? (0.0f) : ((((ctx.values[_s4])) * (5.0f)))))))));
}
}
public static final class P3 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xs");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yc");
_s4 = ctx.slotFor("px");
_s5 = ctx.slotFor("py");
_s6 = ctx.slotFor("pz");
_s7 = ctx.slotFor("xc");
_s8 = ctx.slotFor("x1");
_s9 = ctx.slotFor("y1");
_s10 = ctx.slotFor("rot");
_s11 = ctx.slotFor("pfz");
_s12 = ctx.slotFor("z1");
_s13 = ctx.slotFor("z2");
_s14 = ctx.slotFor("z3");
_s15 = ctx.slotFor("z4");
_s16 = ctx.slotFor("pf");
_s17 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((_t0 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) * (2.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s4])) * ((ctx.values[_s1])))) - ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s4])) * ((ctx.values[_s7])))) + ((((ctx.values[_s5])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.max(((0.1f) + (((float) Math.sin((((ctx.values[_s10])) * (0.2f)))))), ((float) Math.sin((((((ctx.values[_s6])) + ((((((ctx.values[_s6])) * (3.14159f))) * (0.2f))))) + ((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((1.0f) + ((((EelRuntime.sqr(((_t2 = ((ctx.values[_s6]))) != 0f ? ((ctx.values[_s12])) / _t2 : 0f)))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sqrt(Math.max(0f, (ctx.values[_s13]))))) + ((((ctx.values[_s10])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t3 = ((ctx.values[_s14]))) != 0f ? ((ctx.values[_s13])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s8])) + (((_t4 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s8])) / _t4 : 0f)))) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s9])) + (((_t5 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s9])) / _t5 : 0f)))) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s15])) - (0.8f)))));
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
_s0 = ctx.slotFor("pfx");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("dv");
_s3 = ctx.slotFor("xs");
_s4 = ctx.slotFor("xc");
_s5 = ctx.slotFor("pfy");
_s6 = ctx.slotFor("pby");
_s7 = ctx.slotFor("ys");
_s8 = ctx.slotFor("yc");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("pfr");
_s11 = ctx.slotFor("pfz");
_s12 = ctx.slotFor("pbz");
_s13 = ctx.slotFor("pf");
_s14 = ctx.slotFor("pfs");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin(((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos(((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin(((_t2 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s5])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos(((_t3 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s5])) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) + ((ctx.values[_s10])))) - ((((ctx.values[_s9])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bc");
_s1 = ctx.slotFor("lmt");
_s2 = ctx.slotFor("bcn");
_s3 = ctx.slotFor("pfr");
_s4 = ctx.slotFor("pbx");
_s5 = ctx.slotFor("pby");
_s6 = ctx.slotFor("pbz");
_s7 = ctx.slotFor("pfs");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t1 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f)) - (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t2 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) - (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s6])) != 0f ? (0.0f) : (0.1f))) : (((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? (((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) : (((_t5 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t5 : 0f))))));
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
_s0 = ctx.slotFor("dv");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("pby");
_s3 = ctx.slotFor("pfr");
_s4 = ctx.slotFor("pfs");
_s5 = ctx.slotFor("bc");
_s6 = ctx.slotFor("lmt");
_s7 = ctx.slotFor("bcn");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (-(3.0f)))));
}
}
}
