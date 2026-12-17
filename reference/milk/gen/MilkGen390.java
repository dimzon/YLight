package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen390 {
private MilkGen390() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Eo.s and PieturP - AlienSpaceshipInvasion 2.milk|M|frame", new P0());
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
private int _s14;
private int _s15;
private int _s16;
private int _s17;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("decay");
_s2 = ctx.slotFor("warp");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("sy");
_s7 = ctx.slotFor("when");
_s8 = ctx.slotFor("mm");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("mt");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("rot");
_s13 = ctx.slotFor("zoom");
_s14 = ctx.slotFor("monitor");
_s15 = ctx.slotFor("time");
_s16 = ctx.slotFor("cx");
_s17 = ctx.slotFor("cy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((((((ctx.values[_s9])) * ((ctx.values[_s9])))) * ((ctx.values[_s9])))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s8])) < (628.0f)) ? 1f : 0f)) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((ctx.values[_s11])) * ((ctx.values[_s11])))) * ((ctx.values[_s11])))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s10])) < (628.0f)) ? 1f : 0f)) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s7])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((float) Math.sin((((ctx.values[_s10])) * (0.1f))))) * (2.0f))) + (2.0f))) : (0.0f))) - (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s7])) == (0.0f)) ? 1f : 0f)) != 0f ? (((1.0f) - (((((((float) Math.sin((ctx.values[_s8])))) * (0.2f))) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((float) Math.sin((ctx.values[_s15])))) * (0.035f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((float) Math.cos((ctx.values[_s15])))) * (0.035f))) + (0.5f)))));
}
}
}
