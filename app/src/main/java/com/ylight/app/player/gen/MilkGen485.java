package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen485 {
private MilkGen485() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN - white scream firefly.milk|M|frame", new P0());
m.put("fiShbRaiN - white scream firefly.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("sx");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("wave_r");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("echo_zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((((ctx.values[_s0])) > (1.3f)) ? 1f : 0f)) * ((ctx.values[_s0])))) * (0.1f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("zoom");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("rad");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * (((float) Math.sin((ctx.values[_s1])))))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((((((((((((ctx.values[_s4])) > (0.4f)) ? 1f : 0f)) * (((((ctx.values[_s4])) < (0.6f)) ? 1f : 0f)))) * ((ctx.values[_s5])))) * (0.1f))) * ((ctx.values[_s6]))))))));
}
}
}
