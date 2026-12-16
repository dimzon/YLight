package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen092 {
private AvsGen092() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/pulsing shit.avs|F0.0|0", new P0());
m.put("Winamp 5 Picks/pulsing shit.avs|F0.1|0", new P1());
m.put("Winamp 5 Picks/pulsing shit.avs|F0.1|1", new P2());
m.put("Winamp 5 Picks/pulsing shit.avs|F0.1|2", new P3());
m.put("Winamp 5 Picks/pulsing shit.avs|F0.1|3", new P4());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (0.75f)) != 0f ? (((((float) Math.asin(EelRuntime.clamp((((ctx.values[_s0])) * (0.75f)), -1f, 1f)))) * (0.95f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.02f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("rv");
_s5 = ctx.slotFor("rv2");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("gv");
_s8 = ctx.slotFor("gv2");
_s9 = ctx.slotFor("green");
_s10 = ctx.slotFor("bv");
_s11 = ctx.slotFor("bv2");
_s12 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) * ((ctx.values[_s0])))) + ((((ctx.values[_s5])) * (((1.0f) - ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s7])) * ((ctx.values[_s0])))) + ((((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s10])) * ((ctx.values[_s0])))) + ((((ctx.values[_s11])) * (((1.0f) - ((ctx.values[_s0]))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rvs2");
_s1 = ctx.slotFor("rv2");
_s2 = ctx.slotFor("gvs2");
_s3 = ctx.slotFor("gv2");
_s4 = ctx.slotFor("bvs2");
_s5 = ctx.slotFor("bv2");
_s6 = ctx.slotFor("rvs");
_s7 = ctx.slotFor("rv");
_s8 = ctx.slotFor("bvs");
_s9 = ctx.slotFor("bv");
_s10 = ctx.slotFor("gvs");
_s11 = ctx.slotFor("gv");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (0.1f))) + ((((ctx.values[_s1])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * (0.1f))) + ((((ctx.values[_s3])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s4])) * (0.1f))) + ((((ctx.values[_s5])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (0.1f))) + ((((ctx.values[_s7])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s8])) * (0.1f))) + ((((ctx.values[_s9])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s10])) * (0.1f))) + ((((ctx.values[_s11])) * (0.9f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rvs");
_s1 = ctx.slotFor("rvs2");
_s2 = ctx.slotFor("gvs");
_s3 = ctx.slotFor("gvs2");
_s4 = ctx.slotFor("bvs");
_s5 = ctx.slotFor("bvs2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (3.0f)))));
}
}
}
