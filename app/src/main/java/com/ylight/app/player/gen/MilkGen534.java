package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen534 {
private MilkGen534() {}
public static void register(Map<String, Eel.Program> m) {
m.put("nil - Vortex of Vortices.milk|M|frame", new P0());
m.put("nil - Vortex of Vortices.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sin((((ctx.values[_s0])) * (2.345f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s0])) * (1.456f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin((((ctx.values[_s0])) * (1.789f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((((((ctx.values[_s1])) > (0.666f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * (0.01f))) : ((((ctx.values[_s1])) * (0.1f))))))) + (((((float) Math.sin((((ctx.values[_s2])) + ((((ctx.values[_s3])) * (0.534f))))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((((((((ctx.values[_s1])) + ((((ctx.values[_s3])) * (0.666f))))) + ((((ctx.values[_s4])) * (0.2f))))) * (9.0f))))) * (0.2f)))));
}
}
}
