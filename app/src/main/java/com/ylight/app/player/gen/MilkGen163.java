package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen163 {
private MilkGen163() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Vertigo.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("xd");
_s4 = ctx.slotFor("yd");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("dy");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("treb_att");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s1])))) - (((((float) Math.cos((ctx.values[_s0])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.cos((ctx.values[_s0])))) * ((ctx.values[_s1])))) + (((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.0015f) * (((float) Math.sin((((ctx.values[_s3])) * (20.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.0015f) * (((float) Math.sin((((ctx.values[_s4])) * (20.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.015f) * (((float) Math.sin((((((ctx.values[_s0])) * (0.35f))) + ((((ctx.values[_s8])) * (0.1f)))))))))))));
}
}
}
