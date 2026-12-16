package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen079 {
private AvsGen079() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin and tag - brainbug 2 remix.avs|F1|0", new P0());
m.put("Winamp 5 Picks/justin and tag - brainbug 2 remix.avs|F3|0", new P1());
m.put("Winamp 5 Picks/justin and tag - brainbug 2 remix.avs|F3|1", new P2());
m.put("Winamp 5 Picks/justin and tag - brainbug 2 remix.avs|F3|2", new P3());
m.put("Winamp 5 Picks/justin and tag - brainbug 2 remix.avs|F3|3", new P4());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.sin((((((ctx.values[_s1])) * (3.14159f))) * (4.0f))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.99f) + (((0.04f) * (((float) Math.cos((((ctx.values[_s0])) * (32.0f))))))))) * ((ctx.values[_s1]))))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("rv");
_s6 = ctx.slotFor("poo");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("gv");
_s9 = ctx.slotFor("green");
_s10 = ctx.slotFor("bv");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (3.14159f))) * (128.0f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos(((_t0 = (64.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)))) * (0.7f))) + (((((float) Math.sin((ctx.values[_s2])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin(((_t1 = (64.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f)))) * (0.7f))) + (((((float) Math.cos((ctx.values[_s2])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s5])) * (((float) Math.cos((((((((ctx.values[_s0])) + ((ctx.values[_s6])))) * (3.14159f))) * (4.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s8])) * (((float) Math.sin((((((((ctx.values[_s0])) + ((ctx.values[_s6])))) * (3.14159f))) * (4.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s0])) + ((ctx.values[_s6])))) + (0.1f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("poo");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin(((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))) * (2.0f)))));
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
_s1 = ctx.slotFor("bv");
_s2 = ctx.slotFor("rv");
_s3 = ctx.slotFor("gv");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((80.0f) + ((EelRuntime.rand(ctx, 120.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.1f) + (((_t1 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.1f) + (((_t2 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("poo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.7f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
