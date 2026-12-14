package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen435 {
private MilkGen435() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/martin - starfield sectors.milk|M|pixel", new P2());
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("zoom");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) + (((_t0 = (25.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))))));
}
}
}
