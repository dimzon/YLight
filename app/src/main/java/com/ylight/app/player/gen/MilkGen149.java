package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen149 {
private MilkGen149() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Blame Hoffman.milk|M|pixel", new P1());
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("timem");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("treb_att");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("bass_att");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.02f) * (((float) Math.sin((((((ctx.values[_s1])) + ((((ctx.values[_s2])) * (10.0f))))) + ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.02f) * (((float) Math.cos((((((ctx.values[_s5])) + ((((ctx.values[_s6])) * (10.0f))))) + ((ctx.values[_s7]))))))))))));
}
}
}
