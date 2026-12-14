package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen411 {
private MilkGen411() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/fiShbRaiN - the dark side of the moon.milk|M|frame", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("mv_a");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sin((((ctx.values[_s0])) * (0.3f)))))));
}
}
}
