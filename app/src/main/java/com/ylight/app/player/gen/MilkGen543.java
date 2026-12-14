package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen543 {
private MilkGen543() {}
public static void register(Map<String, Eel.Program> m) {
m.put("raron + flexi - milkdrop fibers on fire.milk|M|init", new P0());
m.put("raron + flexi - milkdrop fibers on fire.milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("q4");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("q6");
_s5 = ctx.slotFor("q8");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("wave_x");
_s8 = ctx.slotFor("wave_y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s0])) * (0.4f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (0.14f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (0.21f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s0])) * (0.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.1f) + (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.1f) + (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t1 : 0f))))));
}
}
}
