package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen477 {
private MilkGen477() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN - psychotic meltdown.milk|M|frame", new P0());
m.put("fiShbRaiN - psychotic meltdown.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("cy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (1.4f)) ? 1f : 0f)) != 0f ? ((((EelRuntime.rand(ctx, 10.0f))) * (0.1f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) > (1.4f)) ? 1f : 0f)) != 0f ? ((((EelRuntime.rand(ctx, 10.0f))) * (0.1f))) : ((ctx.values[_s3]))))));
}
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
private int _s8;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("zoom");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("ang");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("dy");
_s8 = ctx.slotFor("dx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((((float) Math.pow((ctx.values[_s1]), (ctx.values[_s2])))) * (0.2f))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((((((((((float) Math.pow((ctx.values[_s4]), (ctx.values[_s5])))) * (0.04f))) * ((ctx.values[_s2])))) * (((float) Math.sin((ctx.values[_s6])))))) * (((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((((((((ctx.values[_s1])) > (1.3f)) ? 1f : 0f)) * (((float) Math.sin((ctx.values[_s6])))))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((((ctx.values[_s4])) > (1.3f)) ? 1f : 0f)) * (((float) Math.sin((((ctx.values[_s6])) * (0.23f))))))) * (0.03f)))))));
}
}
}
