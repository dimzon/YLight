package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen533 {
private MilkGen533() {}
public static void register(Map<String, Eel.Program> m) {
m.put("nil - Disco Comet.milk|M|frame", new P0());
m.put("nil - Disco Comet.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.abs(((float) Math.sin((((ctx.values[_s0])) * (7.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.abs(((float) Math.sin((((ctx.values[_s0])) * (7.1f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.abs(((float) Math.sin((((ctx.values[_s0])) * (7.2f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((ctx.values[_s0])) * (1.234f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((((ctx.values[_s0])) * (0.983f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((((((float) Math.sin((((ctx.values[_s1])) * (5.0f))))) * (((float) Math.sin((ctx.values[_s2])))))) * (0.2f))))) + (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((float) Math.sin((((ctx.values[_s1])) * (0.2f)))))))));
}
}
}
