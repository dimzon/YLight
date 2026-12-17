package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen324 {
private MilkGen324() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen + Geiss + Martin - Ouboros (Metal Finish 2).milk|M|frame", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("treb_att");
_s2 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) + (((0.025f) * ((Math.max((ctx.values[_s0]), (ctx.values[_s1]))))))))));
}
}
}
