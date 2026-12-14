package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen111 {
private AvsGen111() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - joy.avs|F1|0", new P0());
m.put("Winamp 5 Picks/justin - joy.avs|F1|3", new P1());
m.put("Winamp 5 Picks/justin - joy.avs|F2|0", new P2());
m.put("Winamp 5 Picks/justin - joy.avs|F2|3", new P3());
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
_s0 = ctx.slotFor("sc");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(2.0f))) * ((((((ctx.values[_s1])) - (0.5f))) - ((((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (0.2f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.24f) + (((0.7f) * ((((((ctx.values[_s1])) - (0.5f))) + ((((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (2.0f)))))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (2.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s1])) * ((ctx.values[_s1]))))))))) / _t0 : 0f))));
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
_s0 = ctx.slotFor("sc");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(2.0f))) * ((((((ctx.values[_s1])) - (0.5f))) - ((((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (0.2f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(0.24f))) - (((0.7f) * ((((((ctx.values[_s1])) - (0.5f))) + ((((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (2.0f)))))))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (2.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s1])) * ((ctx.values[_s1]))))))))) / _t0 : 0f))));
}
}
}
