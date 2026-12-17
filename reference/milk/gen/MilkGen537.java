package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen537 {
private MilkGen537() {}
public static void register(Map<String, Eel.Program> m) {
m.put("phat_2C-B6.milk|M|init", new P0());
m.put("phat_2C-B6.milk|M|frame", new P1());
m.put("phat_2C-B6.milk|M|pixel", new P2());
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
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("ib_g");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("ob_g");
_s9 = ctx.slotFor("ob_r");
_s10 = ctx.slotFor("sx");
_s11 = ctx.slotFor("sy");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-(0.97f))) - (((((((((float) Math.sin((ctx.values[_s1])))) * (0.5f))) + (0.5f))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin(((_t0 = (6.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.cos(((_t1 = (7.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin(((_t2 = (8.0f)) != 0f ? ((ctx.values[_s1])) / _t2 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin(((((_t3 = (8.0f)) != 0f ? ((ctx.values[_s1])) / _t3 : 0f)) + (0.9f))))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((((_t4 = (7.0f)) != 0f ? ((ctx.values[_s1])) / _t4 : 0f)) + (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.cos(((_t5 = (6.0f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)))) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) + (((((((((float) Math.sin((ctx.values[_s1])))) * (0.5f))) + (0.5f))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) + (((((((((float) Math.cos((ctx.values[_s1])))) * (0.5f))) + (0.5f))) * (0.02f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("warp");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((-(1.0f))) * (((((((((((float) Math.sin(((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))) * (0.5f))) + (0.5f))) * (3.0f))) * ((ctx.values[_s1])))))) + (((((((((((float) Math.cos(((_t1 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)))) * (0.5f))) + (0.5f))) * (3.0f))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s2])))))) * (0.01f))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s1])))))) * (0.01f))) * ((ctx.values[_s4]))))));
}
}
}
