package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen073 {
private AvsGen073() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - scope to smoke.avs|F1|0", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((0.07f) * (((float) Math.cos((((((ctx.values[_s0])) * (16.0f))) + ((((ctx.values[_s1])) * (256.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (((0.9f) + (((((float) Math.sin((((ctx.values[_s0])) * (16.0f))))) * (0.02f)))))))));
}
}
}
