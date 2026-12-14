package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen369 {
private MilkGen369() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot & Idiot24-7 - Unknown Power Source.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("ob_r");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("mid_Att");
_s3 = ctx.slotFor("ob_g");
_s4 = ctx.slotFor("ob_b");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 10.0f))) * (0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.rand(ctx, 10.0f))) * (((float) Math.sin(((((ctx.values[_s1])) > ((ctx.values[_s2]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((EelRuntime.rand(ctx, 10.0f))) * (0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.9f) + ((((ctx.values[_s5])) * (0.05f)))))));
}
}
}
