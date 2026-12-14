package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen531 {
private MilkGen531() {}
public static void register(Map<String, Eel.Program> m) {
m.put("new/martin - cascade.milk|M|pixel", new P3());
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1.025f)) != 0f ? (1.0f) / _t0 : 0f))));
}
}
}
