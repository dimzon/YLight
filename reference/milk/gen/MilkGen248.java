package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen248 {
private MilkGen248() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Krash - Rainbow Deflection.milk|M|frame", new P0());
m.put("Rovastar & Krash - Rainbow Deflection.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("dy");
_s3 = ctx.slotFor("wave_x");
_s4 = ctx.slotFor("wave_r");
_s5 = ctx.slotFor("wave_g");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("treb_effect");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("net_effect");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("rot");
_s13 = ctx.slotFor("rot_residual");
_s14 = ctx.slotFor("bass_thresh");
_s15 = ctx.slotFor("time");
_s16 = ctx.slotFor("shift");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(5.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(5.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.0f) + (((float) Math.sin((((-((ctx.values[_s3])))) * (3.1415f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((float) Math.sin(((((2.0f) * ((ctx.values[_s3])))) * (3.1415f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((ctx.values[_s3])) * (3.1415f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) > (1.4f)) ? 1f : 0f)) != 0f ? (((float) Math.pow(0.99f, (ctx.values[_s7])))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s9])) > (((0.8f) * ((ctx.values[_s7]))))) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s9])) > ((ctx.values[_s14]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s9])) > ((ctx.values[_s14]))) ? 1f : 0f)))) * ((((((((ctx.values[_s14])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.tan((((ctx.values[_s15])) * (7.0f))))) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s16])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s16])) < ((-(0.1f)))) ? 1f : 0f)) != 0f ? ((-(0.1f))) : ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s16])) : ((ctx.values[_s13]))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("ang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((((float) Math.sin((ctx.values[_s1])))) == (0.0f)) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s0])))) : (0.05f)))))));
}
}
}
