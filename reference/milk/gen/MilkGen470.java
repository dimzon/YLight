package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen470 {
private MilkGen470() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN + geiss - witchcraft (Stahl's Mirror Crossfire Mix).milk|M|frame", new P0());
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
_s0 = ctx.slotFor("q2");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("q3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.95f) * ((ctx.values[_s0])))) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.95f) * ((ctx.values[_s2])))) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.95f) * ((ctx.values[_s3])))) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.33f)))))))))));
}
}
}
