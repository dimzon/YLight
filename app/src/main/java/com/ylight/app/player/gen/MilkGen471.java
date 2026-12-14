package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen471 {
private MilkGen471() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN - a quiet death.milk|M|frame", new P0());
m.put("fiShbRaiN - a quiet death.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.sin((ctx.values[_s1])))) * (0.002f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("rad");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((Math.abs(((float) Math.sin((ctx.values[_s1])))))) * ((ctx.values[_s2])))) * (0.04f)))))));
}
}
}
