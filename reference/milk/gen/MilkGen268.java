package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen268 {
private MilkGen268() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Explosive Minds.milk|M|frame", new P0());
m.put("Rovastar - Explosive Minds.milk|M|pixel", new P1());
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
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("treb_att");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("mid_att");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("ob_r");
_s9 = ctx.slotFor("ob_b");
_s10 = ctx.slotFor("ob_g");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("bass");
_s13 = ctx.slotFor("q1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s7])) * (5.12f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s7])) * (6.112f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s7])) * (7.212f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s11])) + (((((float) Math.pow((((ctx.values[_s12])) + ((ctx.values[_s1]))), 3.0f))) * (0.005f))))) - (0.02f)))));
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
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s2])) * (25.0f))))))) * (0.05f)))))));
}
}
}
