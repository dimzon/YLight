package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen197 {
private MilkGen197() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Dark Omen.milk|M|frame", new P0());
m.put("ORB - Dark Omen.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("q5");
_s6 = ctx.slotFor("state");
_s7 = ctx.slotFor("monitor");
_s8 = ctx.slotFor("q3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (6.0E-4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) > (5.0f)) ? 1f : 0f)) != 0f ? ((-(4.0f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((ctx.values[_s1])) > (1.5f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
}
