package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen047 {
private AvsGen047() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/zamuz - big bang.avs|F2|0", new P0());
m.put("Community Picks/zamuz - big bang.avs|F9.1|0", new P1());
m.put("Community Picks/zamuz - big bang.avs|F9.1|1", new P2());
m.put("Community Picks/zamuz - big bang.avs|F9.1|2", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.cos((((((ctx.values[_s0])) * (3.0f))) - (0.18f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("sr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (10.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("sr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + (((_t0 = (1.1f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? (0.1f) / _t1 : 0f))))));
}
}
}
