package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen257 {
private MilkGen257() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar + Loadus + Geiss - FractalDrop (Spinning Mix).milk|M|frame", new P0());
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
_s0 = ctx.slotFor("movement");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((ctx.values[_s0])) + (((0.1f) * ((Math.max(0.0f, (((((ctx.values[_s1])) + ((ctx.values[_s2])))) - (2.0f))))))))) + (((0.15f) * (((float) Math.pow((ctx.values[_s1]), 3.0f))))))) + (0.005f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
}
}
}
