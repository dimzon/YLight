package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen246 {
private MilkGen246() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Idiot24-7 - Marphet's Shrine.milk|M|frame", new P0());
m.put("Rovastar & Idiot24-7 - Marphet's Shrine.milk|M|pixel", new P1());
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
private int _s18;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("Time");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_B");
_s4 = ctx.slotFor("wave_G");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("wave_g");
_s7 = ctx.slotFor("ib_r");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("ib_g");
_s10 = ctx.slotFor("mv_r");
_s11 = ctx.slotFor("mv_g");
_s12 = ctx.slotFor("mv_b");
_s13 = ctx.slotFor("mv_x");
_s14 = ctx.slotFor("mv_y");
_s15 = ctx.slotFor("warp");
_s16 = ctx.slotFor("bass_att");
_s17 = ctx.slotFor("bass");
_s18 = ctx.slotFor("q1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s1])) * (0.961f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (((float) Math.sin((((ctx.values[_s1])) * (0.131f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * (((float) Math.sin((((ctx.values[_s5])) * (0.312f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 1.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 48.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((((ctx.values[_s16])) + ((ctx.values[_s17])))) > (2.8f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s16])) + ((ctx.values[_s17])))) * (0.5f))) : (0.1f)))));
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
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((((((float) Math.tan((((ctx.values[_s1])) * (2.0f))))) == (0.0f)) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s0])))) : ((ctx.values[_s2])))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.1f) * (((float) Math.sin((((((ctx.values[_s2])) + (((0.4f) * ((ctx.values[_s5])))))) + (5.0f)))))))))));
}
}
}
