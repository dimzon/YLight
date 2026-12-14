package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen116 {
private MilkGen116() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Forum collaboration thread - second try #6c1.5 [Goody(2), Stahlregen (3.5), fed (1)].milk|M|frame", new P0());
m.put("Forum collaboration thread - second try #6c1.5 [Goody(2), Stahlregen (3.5), fed (1)].milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("q3");
_s5 = ctx.slotFor("wave_mystery");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((((0.43f) * ((ctx.values[_s0])))) + (((0.12f) * ((ctx.values[_s1]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((((0.63f) * ((ctx.values[_s0])))) + (((0.14f) * ((ctx.values[_s1]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((((0.83f) * ((ctx.values[_s0])))) + (((0.16f) * ((ctx.values[_s1]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((EelRuntime.rand(ctx, 150.0f))) * (0.01f))) - ((((EelRuntime.rand(ctx, 150.0f))) * (0.01f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("xv");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("yv");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (0.333f))))) * ((ctx.values[_s1])))) - (((((float) Math.cos((((ctx.values[_s0])) * (0.667f))))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.cos((((ctx.values[_s0])) * (0.333f))))) * ((ctx.values[_s3])))) + (((((float) Math.sin((((ctx.values[_s0])) * (0.667f))))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.075f) * (((float) Math.sin((((ctx.values[_s1])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.075f) * (((float) Math.sin((((ctx.values[_s3])) * (3.1f)))))))))));
}
}
}
