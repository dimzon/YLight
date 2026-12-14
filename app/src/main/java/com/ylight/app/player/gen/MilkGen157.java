package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen157 {
private MilkGen157() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - The Shakes.milk|M|frame", new P0());
m.put("Goody - The Shakes.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("q4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(1.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.6f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.4f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.2f) * ((ctx.values[_s0]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xm");
_s4 = ctx.slotFor("ym");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("treb_att");
_s7 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (0.2f))))) * ((((ctx.values[_s1])) - (0.5f))))) - (((((float) Math.cos((((ctx.values[_s0])) * (0.2f))))) * ((((ctx.values[_s2])) - (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.cos((((ctx.values[_s0])) * (0.2f))))) * ((((ctx.values[_s1])) - (0.5f))))) + (((((float) Math.sin((((ctx.values[_s0])) * (0.2f))))) * ((((ctx.values[_s2])) - (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.005f) * (((float) Math.cos((((((((ctx.values[_s4])) * (18.0f))) + (((0.1f) * ((((ctx.values[_s0])) * (0.11f))))))) + (((0.35f) * ((ctx.values[_s6]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.005f) * (((float) Math.sin((((((((ctx.values[_s3])) * (18.0f))) + (((0.1f) * ((((ctx.values[_s0])) * (0.09f))))))) + (((0.35f) * ((ctx.values[_s6]))))))))))))));
}
}
}
