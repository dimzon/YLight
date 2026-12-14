package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen239 {
private MilkGen239() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Reenen & Telek - Slow Shift Matrix (bb4.5 (Dynamic Beat) Mix).milk|M|init", new P0());
m.put("Reenen & Telek - Slow Shift Matrix (bb4.5 (Dynamic Beat) Mix).milk|M|frame", new P1());
m.put("Reenen & Telek - Slow Shift Matrix (bb4.5 (Dynamic Beat) Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 10000.0f)))));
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
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
private int _s20;
private int _s21;
private int _s22;
private int _s23;
private int _s24;
private int _s25;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("fps");
_s2 = ctx.slotFor("rate");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bv");
_s5 = ctx.slotFor("tt");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("bthresh");
_s8 = ctx.slotFor("beat");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("bthresh2");
_s11 = ctx.slotFor("beat2");
_s12 = ctx.slotFor("ow");
_s13 = ctx.slotFor("wave_x");
_s14 = ctx.slotFor("dx");
_s15 = ctx.slotFor("dy");
_s16 = ctx.slotFor("rot");
_s17 = ctx.slotFor("cx");
_s18 = ctx.slotFor("cy");
_s19 = ctx.slotFor("ib_r");
_s20 = ctx.slotFor("ib_g");
_s21 = ctx.slotFor("ib_b");
_s22 = ctx.slotFor("mid_att");
_s23 = ctx.slotFor("treb_att");
_s24 = ctx.slotFor("ib_a");
_s25 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((((ctx.values[_s1])) + (2.0f)))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (0.1f))) + (((0.7f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((ctx.values[_s4])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s3])) * ((ctx.values[_s6])))) > ((ctx.values[_s7]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s8])) * (15.0f))) + (((((1.0f) - ((ctx.values[_s8])))) * ((((((((ctx.values[_s7])) - (4.5f))) * ((ctx.values[_s2])))) + (4.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((ctx.values[_s9])) > ((ctx.values[_s10]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s11])) * (15.0f))) + (((((1.0f) - ((ctx.values[_s11])))) * ((((((((ctx.values[_s10])) - (1.5f))) * ((ctx.values[_s2])))) + (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s11])) * (3.0f))) + (((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s8])) != 0f ? ((EelRuntime.rand(ctx, 32768.0f))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((0.3f) * (((float) Math.sin((((ctx.values[_s5])) * (0.12f))))))) + (((10.0f) * (((float) Math.sin((((ctx.values[_s5])) * (0.015f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((0.39f) * (((float) Math.sin((((ctx.values[_s5])) * (0.21f))))))) + (((20.0f) * (((float) Math.sin((((ctx.values[_s5])) * (0.041f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((1.0f) * (((float) Math.sin((((ctx.values[_s5])) * (0.15f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((float) Math.sin((((ctx.values[_s5])) * (0.16f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((float) Math.cos((((ctx.values[_s5])) * (0.46f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((float) Math.sin((((ctx.values[_s5])) * (0.51f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((float) Math.sin((((ctx.values[_s5])) * (0.71f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((float) Math.sin((((ctx.values[_s5])) * (0.81f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((1.0f) - (((float) Math.pow(0.5f, ((_t1 = (3.0f)) != 0f ? ((((((ctx.values[_s22])) + ((ctx.values[_s6])))) + ((ctx.values[_s23])))) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((1.0f) - (((float) Math.pow(0.5f, (((((ctx.values[_s22])) + ((ctx.values[_s6])))) + ((ctx.values[_s23]))))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.8f) - (((0.2f) * (((float) Math.pow(((1.0f) - ((ctx.values[_s0]))), 1.0f)))))))));
}
}
}
