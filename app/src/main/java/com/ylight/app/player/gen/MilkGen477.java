package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen477 {
private MilkGen477() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN - crystal glasses.milk|M|frame", new P0());
m.put("fiShbRaiN - crystal glasses.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dy");
_s1 = ctx.slotFor("treb");
_s2 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((((((((ctx.values[_s1])) > (1.0f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * (((float) Math.sin((ctx.values[_s2])))))) * (0.3f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("treb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * (0.01f))) * (((float) Math.sin((((ctx.values[_s2])) * (0.01f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((((((((ctx.values[_s1])) * ((ctx.values[_s4])))) * (0.05f))) * (((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f))))))));
}
}
}
