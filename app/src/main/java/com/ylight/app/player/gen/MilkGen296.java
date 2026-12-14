package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen296 {
private MilkGen296() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & Aderrasi - Canon.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("dy");
_s4 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((0.3f) * (((((((0.2f) * (((float) Math.sin(((1.0f) - ((ctx.values[_s1])))))))) * (5.0f))) - (((((0.2f) * (((float) Math.sin(((0.05f) * ((ctx.values[_s1])))))))) * (5.0f))))))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) > ((-(0.5f)))) ? 1f : 0f)) != 0f ? (((1.0f) - ((((ctx.values[_s0])) * (2.0f))))) : ((((ctx.values[_s0])) * ((ctx.values[_s2]))))))));
}
}
}
