package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen546 {
private MilkGen546() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter - feathers (angel wings).milk|M|frame", new P0());
m.put("shifter - feathers (angel wings).milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("it");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("radm");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("ang");
_s6 = ctx.slotFor("mod");
_s7 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (0.2f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.02f) * (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s1])))) * (20.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((ctx.values[_s5])) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s6])) * ((ctx.values[_s6])))) * ((ctx.values[_s6])))) * ((ctx.values[_s6])))) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.0f) + ((Math.abs(((0.01f) * ((ctx.values[_s6]))))))))));
}
}
}
