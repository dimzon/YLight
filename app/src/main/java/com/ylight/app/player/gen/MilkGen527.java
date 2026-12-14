package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen527 {
private MilkGen527() {}
public static void register(Map<String, Eel.Program> m) {
m.put("new/Serge - MilkDrop2077.R004.milk|M|init", new P0());
m.put("new/Serge - MilkDrop2077.R004.milk|M|frame", new P1());
m.put("new/Serge - MilkDrop2077.R004.milk|M|pixel", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mv_x");
_s1 = ctx.slotFor("mv_y");
_s2 = ctx.slotFor("nut");
_s3 = ctx.slotFor("stp");
_s4 = ctx.slotFor("stq");
_s5 = ctx.slotFor("rtp");
_s6 = ctx.slotFor("rtq");
_s7 = ctx.slotFor("wvr");
_s8 = ctx.slotFor("decay");
_s9 = ctx.slotFor("dcsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 64.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 48.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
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
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("warp");
_s3 = ctx.slotFor("mid_att");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("q2");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("mvol");
_s9 = ctx.slotFor("mvolB");
_s10 = ctx.slotFor("q8");
_s11 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.058f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) * (0.198f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((((Math.min((ctx.values[_s5]), 2.0f))) * (0.6f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s7])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))) * (0.33f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) - (0.00547f))) + ((((ctx.values[_s8])) * (0.00547f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((ctx.values[_s9]), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.min((ctx.values[_s9]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) + (((((((((float) Math.sin((((((ctx.values[_s0])) * (9.0f))) + ((((ctx.values[_s1])) * (0.202f))))))) * (0.39f))) + (0.39f))) * (0.033f)))))));
}
}
}
