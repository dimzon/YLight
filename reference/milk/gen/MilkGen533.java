package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen533 {
private MilkGen533() {}
public static void register(Map<String, Eel.Program> m) {
m.put("phat + Eo.S. - 2ct2V6.milk|M|init", new P0());
m.put("phat + Eo.S. - 2ct2V6.milk|M|frame", new P1());
m.put("phat + Eo.S. - 2ct2V6.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
_s4 = ctx.slotFor("sx");
_s5 = ctx.slotFor("sy");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("ob_r");
_s9 = ctx.slotFor("ob_g");
_s10 = ctx.slotFor("ob_b");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.7f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin(((_t0 = (5.0f)) != 0f ? ((ctx.values[_s6])) / _t0 : 0f)))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.36f) + (((((((((float) Math.sin(((_t1 = (5.0f)) != 0f ? ((ctx.values[_s6])) / _t1 : 0f)))) * (0.5f))) + (0.5f))) * (0.6f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.49f) + (((((((((float) Math.sin(((_t2 = (14.0f)) != 0f ? ((ctx.values[_s6])) / _t2 : 0f)))) * (0.5f))) + (0.5f))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) + (((((((((float) Math.sin(((_t3 = (18.0f)) != 0f ? ((ctx.values[_s6])) / _t3 : 0f)))) * (0.5f))) + (0.5f))) * (0.5f)))))));
}
}
public static final class P2 implements Eel.Program {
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("adv");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("warp");
_s6 = ctx.slotFor("var1");
_s7 = ctx.slotFor("ang");
_s8 = ctx.slotFor("var2");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s0]))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((-(1.0f))) * (((((((((((((float) Math.sin((((ctx.values[_s2])) * (3.0f))))) * (0.5f))) + (0.5f))) * (3.0f))) * ((((ctx.values[_s3])) - (0.5f))))) * (2.0f))))) + (((((((((((((float) Math.cos((((ctx.values[_s2])) * (3.0f))))) * (0.5f))) + (0.5f))) * (3.0f))) * ((((ctx.values[_s4])) - (0.5f))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((((float) Math.sin((((ctx.values[_s2])) * (3.0f))))) * (10.0f))) > (9.0f)) ? 1f : 0f)) * (((float) Math.sin((((ctx.values[_s2])) * (6.0f))))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((float) Math.sin(((((_t0 = (6.0f)) != 0f ? ((ctx.values[_s7])) / _t0 : 0f)) + ((((ctx.values[_s2])) * (2.0f))))))) > (0.6f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (0.001f)))));
}
}
}
