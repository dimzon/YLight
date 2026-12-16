package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen074 {
private AvsGen074() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - spiro.avs|F0|0", new P0());
m.put("Winamp 5 Picks/justin - spiro.avs|F2|0", new P1());
m.put("Winamp 5 Picks/justin - spiro.avs|F2|1", new P2());
m.put("Winamp 5 Picks/justin - spiro.avs|F2|2", new P3());
m.put("Winamp 5 Picks/justin - spiro.avs|F2|3", new P4());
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.95f) + (((((float) Math.cos((ctx.values[_s0])))) * (0.04f))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.2f) * (((float) Math.sin((((((ctx.values[_s1])) * (3.14159f))) * (8.0f))))))) + ((ctx.values[_s0]))))));
}
}
public static final class P1 implements Eel.Program {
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
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (3.14159f))) * (128.0f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos(((_t0 = (64.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)))) * (0.7f))) + (((((float) Math.sin((ctx.values[_s2])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin(((_t1 = (64.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f)))) * (0.7f))) + (((((float) Math.cos((ctx.values[_s2])))) * (0.3f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.01f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("dv");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((80.0f) + ((EelRuntime.rand(ctx, 120.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
}
