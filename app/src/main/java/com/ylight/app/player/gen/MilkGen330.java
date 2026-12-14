package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen330 {
private MilkGen330() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen - Spiral Beats (Fluctuating Flowers).milk|M|frame", new P0());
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
private int _s19;
private int _s20;
private int _s21;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("fps");
_s6 = ctx.slotFor("dec_med");
_s7 = ctx.slotFor("dec_slow");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("beat");
_s11 = ctx.slotFor("avg");
_s12 = ctx.slotFor("peak");
_s13 = ctx.slotFor("t0");
_s14 = ctx.slotFor("is_beat");
_s15 = ctx.slotFor("x");
_s16 = ctx.slotFor("y");
_s17 = ctx.slotFor("z");
_s18 = ctx.slotFor("wave_mystery");
_s19 = ctx.slotFor("q1");
_s20 = ctx.slotFor("q2");
_s21 = ctx.slotFor("q3");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.45f) + (((0.45f) * (((float) Math.sin((((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (1.133f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.45f) + (((0.45f) * (((float) Math.sin((((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (1.333f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.45f) + (((0.45f) * (((float) Math.sin((((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (1.533f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow(0.9f, ((_t0 = ((ctx.values[_s5]))) != 0f ? (30.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.pow(0.99f, ((_t1 = ((ctx.values[_s5]))) != 0f ? (30.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((Math.max((ctx.values[_s1]), (ctx.values[_s8]))), (ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) * ((ctx.values[_s7])))) + ((((ctx.values[_s10])) * (((1.0f) - ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s10])) > (((((0.5f) + ((ctx.values[_s11])))) + ((ctx.values[_s12]))))) ? 1f : 0f)) * (((((ctx.values[_s0])) > ((((ctx.values[_s13])) + (0.2f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s14])) * ((ctx.values[_s0])))) + (((((1.0f) - ((ctx.values[_s14])))) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s14])) * ((ctx.values[_s10])))) + (((((((1.0f) - ((ctx.values[_s14])))) * ((ctx.values[_s12])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s14])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s14])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s14])) != 0f ? ((((EelRuntime.rand(ctx, 2.0f))) - (1.0f))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s15])) > ((ctx.values[_s16]))) ? 1f : 0f)) != 0f ? (0.0f) : ((-(1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s17]))));
}
}
}
