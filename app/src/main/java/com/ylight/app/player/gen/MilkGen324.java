package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen324 {
private MilkGen324() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen + Flexi - dots (layered).milk|M|frame", new P0());
}
public static final class P0 implements Eel.Program {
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
_s0 = ctx.slotFor("count");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (9.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) + (1.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((1.0f) + (((0.065f) * ((ctx.values[_s4])))))) + (((0.05f) * ((ctx.values[_s5]))))))));
}
}
}
