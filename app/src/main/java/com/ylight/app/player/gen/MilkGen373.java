package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen373 {
private MilkGen373() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot - Building Block of color - Bitcore Tweak.milk|M|frame", new P0());
m.put("Zylot - Building Block of color - Bitcore Tweak.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_a");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("bass");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s0])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) > (0.3f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + (0.01f))) : (0.5f))) : (0.5f))) : (0.5f))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s0])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) > (0.3f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.5f))) : (0.5f))) : (0.5f))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s0])) > (0.3f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s0])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) < (0.7f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) > (0.3f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.5f))) : (0.5f))) : (0.5f))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) < (1.0f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s2])) + ((((ctx.values[_s0])) * ((-(0.4f))))))) + (((0.02f) * (((float) Math.sin((((ctx.values[_s5])) + ((((ctx.values[_s6])) * (2.0f))))))))))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((((ctx.values[_s2])) < (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + ((((((((((ctx.values[_s1])) - (0.5f))) + (((0.5f) * (((float) Math.sin((((ctx.values[_s5])) * (0.66f))))))))) * (0.2f))) * (((float) Math.sin((((ctx.values[_s5])) * (0.5f))))))))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((((((EelRuntime.rand(ctx, 50.0f))) - (25.0f))) * ((ctx.values[_s6])))) * (0.0045f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((((0.1f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s5])) * (0.3f))))))))) * (((((ctx.values[_s2])) < (1.0f)) ? 1f : 0f)))))) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (((((ctx.values[_s2])) > (0.0f)) ? 1f : 0f))))));
}
}
}
