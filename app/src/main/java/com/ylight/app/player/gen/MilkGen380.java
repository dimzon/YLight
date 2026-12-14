package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen380 {
private MilkGen380() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot - Rush.milk|M|frame", new P0());
m.put("Zylot - Rush.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((Math.abs((((ctx.values[_s0])) - (0.5f))))) > (0.04f)) ? 1f : 0f)) != 0f ? (((((((Math.abs((((ctx.values[_s1])) - (0.5f))))) > (0.04f)) ? 1f : 0f)) != 0f ? (1.2f) : (1.0f))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((ctx.values[_s0])) - (0.5f))) > (0.025f)) ? 1f : 0f)) != 0f ? (((((((Math.abs((((ctx.values[_s1])) - (0.5f))))) < (0.025f)) ? 1f : 0f)) != 0f ? (0.02f) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((ctx.values[_s0])) - (0.5f))) < ((-(0.025f)))) ? 1f : 0f)) != 0f ? (((((((Math.abs((((ctx.values[_s1])) - (0.5f))))) < (0.025f)) ? 1f : 0f)) != 0f ? ((-(0.02f))) : ((ctx.values[_s3])))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((ctx.values[_s1])) - (0.5f))) > (0.025f)) ? 1f : 0f)) != 0f ? (((((((Math.abs((((ctx.values[_s0])) - (0.5f))))) < (0.02f)) ? 1f : 0f)) != 0f ? (0.02f) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((ctx.values[_s1])) - (0.5f))) < ((-(0.025f)))) ? 1f : 0f)) != 0f ? (((((((Math.abs((((ctx.values[_s0])) - (0.5f))))) < (0.02f)) ? 1f : 0f)) != 0f ? ((-(0.02f))) : ((ctx.values[_s4])))) : ((ctx.values[_s4]))))));
}
}
}
