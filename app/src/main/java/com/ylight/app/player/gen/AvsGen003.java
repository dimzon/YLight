package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen003 {
private AvsGen003() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Degnic - Fury (extreme remix) by fsk.avs|F2|0", new P0());
m.put("Community Picks/Degnic - Fury (extreme remix) by fsk.avs|F2|1", new P1());
m.put("Community Picks/Degnic - Fury (extreme remix) by fsk.avs|F2|2", new P2());
m.put("Community Picks/Degnic - Fury (extreme remix) by fsk.avs|F5.1|0", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("sb");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("sz");
_s4 = ctx.slotFor("d1");
_s5 = ctx.slotFor("tg");
_s6 = ctx.slotFor("g");
_s7 = ctx.slotFor("r1");
_s8 = ctx.slotFor("d");
_s9 = ctx.slotFor("s");
_s10 = ctx.slotFor("alpha");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2])))) - ((((((ctx.values[_s4])) * ((ctx.values[_s5])))) * (3.0f))))) + ((((ctx.values[_s6])) * (0.7f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (1.2f)) != 0f ? ((((ctx.values[_s4])) * ((ctx.values[_s4])))) / _t0 : 0f)) * (((float) Math.sin((((ctx.values[_s8])) - ((((Math.abs(((float) Math.sin((((ctx.values[_s7])) * (2.0f))))))) * (((float) Math.cos((((ctx.values[_s8])) * ((ctx.values[_s8]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s4])) * (3.0f))) + ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("z");
_s1 = ctx.slotFor("z1");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("bb");
_s4 = ctx.slotFor("b2");
_s5 = ctx.slotFor("sb");
_s6 = ctx.slotFor("tg");
_s7 = ctx.slotFor("g1");
_s8 = ctx.slotFor("g");
_s9 = ctx.slotFor("si");
_s10 = ctx.slotFor("g2");
_s11 = ctx.slotFor("s");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((ctx.values[_s3])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((((ctx.values[_s7])) - ((ctx.values[_s6])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) + ((ctx.values[_s6])))) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((ctx.values[_s9])))) * (0.2f))) + (0.6f)))));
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
_s0 = ctx.slotFor("z1");
_s1 = ctx.slotFor("z2");
_s2 = ctx.slotFor("b2");
_s3 = ctx.slotFor("g1");
_s4 = ctx.slotFor("g2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 16.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 16.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (4.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 1.0f, 0.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (3.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) / _t4 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.95f)))));
}
}
}
