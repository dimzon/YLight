package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen106 {
private AvsGen106() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - bumpaphobia mk2.avs|F3|0", new P0());
m.put("Winamp 5 Picks/justin - bumpaphobia mk2.avs|F3|1", new P1());
m.put("Winamp 5 Picks/justin - bumpaphobia mk2.avs|F3|2", new P2());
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
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (63.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((50.0f) - (((((float) Math.cos(((_t1 = (10.0f)) != 0f ? ((((ctx.values[_s0])) - (31.0f))) / _t1 : 0f)))) * (30.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((50.0f) - (((((float) Math.sin(((_t2 = (10.0f)) != 0f ? ((((ctx.values[_s0])) - (31.0f))) / _t2 : 0f)))) * (30.0f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (5.0f)) != 0f ? ((((ctx.values[_s0])) - (2.0f))) % _t0 : 0f))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
}
