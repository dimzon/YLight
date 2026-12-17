package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen536 {
private MilkGen536() {}
public static void register(Map<String, Eel.Program> m) {
m.put("phat + Eo.S. - TesellatingFractal_Mix3.milk|M|init", new P0());
m.put("phat + Eo.S. - TesellatingFractal_Mix3.milk|M|frame", new P1());
m.put("phat + Eo.S. - TesellatingFractal_Mix3.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("sy");
_s7 = ctx.slotFor("mv_r");
_s8 = ctx.slotFor("mv_g");
_s9 = ctx.slotFor("mv_b");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.004f) + (((((((((float) Math.cos(((_t0 = (10.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)))) * (0.5f))) + (0.5f))) * (0.004f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.36f) + (((((((((float) Math.cos(((_t1 = (1.3f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.39f) + (((((((((float) Math.sin(((_t2 = (1.4f)) != 0f ? ((ctx.values[_s1])) / _t2 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.882f) + (((((((float) Math.sin(((((_t3 = (1.5f)) != 0f ? ((ctx.values[_s1])) / _t3 : 0f)) + (0.9f))))) + (((0.5f) * (0.5f))))) * (0.1f)))))));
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
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("adv");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("warp");
_s6 = ctx.slotFor("var3");
_s7 = ctx.slotFor("var1");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("var2");
_s10 = ctx.slotFor("var4");
_s11 = ctx.slotFor("rad");
_s12 = ctx.slotFor("rot");
_s13 = ctx.slotFor("dx");
_s14 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s0]))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((-(1.0f))) * (((((((((((((float) Math.sin((((ctx.values[_s2])) * (3.0f))))) * (0.5f))) + (0.5f))) * (3.0f))) * ((((ctx.values[_s3])) - (0.5f))))) * (2.0f))))) + (((((((((((((float) Math.cos((((ctx.values[_s2])) * (3.0f))))) * (0.5f))) + (0.5f))) * (3.0f))) * ((((ctx.values[_s4])) - (0.5f))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((((float) Math.sin((ctx.values[_s2])))) * (0.5f))) + (0.5f))) * (12.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((((((float) Math.sin((((ctx.values[_s2])) * (16.0f))))) * (10.0f))) > (9.0f)) ? 1f : 0f)) * (((float) Math.sin((((ctx.values[_s2])) * (2.0f))))))) * (0.09f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((float) Math.sin((((((ctx.values[_s8])) * ((ctx.values[_s6])))) + ((((ctx.values[_s2])) * (2.0f))))))) > (0.6f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((float) Math.sin(((_t0 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)))) > ((-(0.5f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s10])) != 0f ? ((((((((ctx.values[_s7])) * ((ctx.values[_s9])))) * ((ctx.values[_s11])))) * ((ctx.values[_s11])))) : (((((float) Math.sin(((_t1 = (10.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f)))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s0])) * (((((float) Math.sin((ctx.values[_s2])))) * (0.002f))))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s0])) * (((((float) Math.cos((ctx.values[_s2])))) * (0.002f))))) * ((ctx.values[_s3]))))));
}
}
}
