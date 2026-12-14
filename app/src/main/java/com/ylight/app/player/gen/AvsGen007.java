package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen007 {
private AvsGen007() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Jay-Fatboy - Pieces of a Dead world.avs|F4|0", new P0());
m.put("Community Picks/Jay-Fatboy - Pieces of a Dead world.avs|F4|1", new P1());
m.put("Community Picks/Jay-Fatboy - Pieces of a Dead world.avs|F4|2", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin(((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)))))) * (((float) Math.cos(((((_t2 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t2 : 0f)) + (((_t3 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin(((((_t4 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) - (((_t5 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t5 : 0f)))))) * (((float) Math.cos(((((_t6 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t6 : 0f)) + (((_t7 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t7 : 0f))))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("j");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - ((ctx.values[_s1])))) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((((ctx.values[_s2])) * (2.0f))))) - (0.08f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("b");
_s2 = ctx.slotFor("u");
_s3 = ctx.slotFor("j");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (110.0f)) != 0f ? ((EelRuntime.rand(ctx, ((10.0f) + (0.2f))))) / _t1 : 0f))));
}
}
}
