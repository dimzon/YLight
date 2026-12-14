package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen462 {
private MilkGen462() {}
public static void register(Map<String, Eel.Program> m) {
m.put("cope - ferrofluid [Flexis minor remix].milk|M|frame", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w_andsomelongstring");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.98f))) + ((((((ctx.values[_s1])) - ((ctx.values[_s2])))) * (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.asin(EelRuntime.clamp(1.0f, -1f, 1f)))) * (0.5f))) + ((((ctx.values[_s0])) * (0.04f)))))));
}
}
}
