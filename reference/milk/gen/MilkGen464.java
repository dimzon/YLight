package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen464 {
private MilkGen464() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fed - slowfast 1.1.milk|M|frame", new P0());
m.put("fed - slowfast 1.1.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("shift");
_s2 = ctx.slotFor("oldshift");
_s3 = ctx.slotFor("normalframez");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("crash");
_s7 = ctx.slotFor("rshift");
_s8 = ctx.slotFor("nex");
_s9 = ctx.slotFor("monitor");
_s10 = ctx.slotFor("wave_r");
_s11 = ctx.slotFor("wave_g");
_s12 = ctx.slotFor("wave_b");
_s13 = ctx.slotFor("warp");
_s14 = ctx.slotFor("q1");
_s15 = ctx.slotFor("zoom");
_s16 = ctx.slotFor("zoom1");
_s17 = ctx.slotFor("rot");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) * (((((ctx.values[_s5])) > (0.9f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs((((ctx.values[_s2])) - ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((ctx.values[_s7])) == (0.0f)) ? 1f : 0f)) * (1.0f))) + (((((((ctx.values[_s7])) == (1.0f)) ? 1f : 0f)) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) != 0f ? ((ctx.values[_s8])) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t0 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t1 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t2 = (200.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((ctx.values[_s4])) > (1.3f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s15])) + (0.15f))) - (((0.3f) * (((_t3 = (2.0f)) != 0f ? ((ctx.values[_s3])) % _t3 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s16])) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) - (0.1f))) + ((((ctx.values[_s7])) * (0.1f)))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((-(((((ctx.values[_s0])) < (0.4f)) ? 1f : 0f)))) * (0.007f))) + (((((((ctx.values[_s0])) > (0.6f)) ? 1f : 0f)) * (0.007f)))))));
}
}
}
