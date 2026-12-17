package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen069 {
private AvsGen069() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - new interferences rule.avs|F1|0", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.94f))) + (((((float) Math.sin((((((ctx.values[_s1])) * (3.14159f))) * (8.0f))))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.94f))) + (((((float) Math.sin((((((ctx.values[_s0])) * (3.14159f))) * (8.0f))))) * (0.03f)))))));
}
}
}
