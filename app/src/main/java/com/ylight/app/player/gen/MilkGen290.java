package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen290 {
private MilkGen290() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - VooV's Organic Light.milk|M|frame", new P0());
m.put("Rovastar - VooV's Organic Light.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("oldq8");
_s5 = ctx.slotFor("fps");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("treb_att");
_s10 = ctx.slotFor("mid");
_s11 = ctx.slotFor("mid_att");
_s12 = ctx.slotFor("q8");
_s13 = ctx.slotFor("ib_r");
_s14 = ctx.slotFor("ib_g");
_s15 = ctx.slotFor("ib_b");
_s16 = ctx.slotFor("q7");
_s17 = ctx.slotFor("ob_size");
_s18 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.123f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.576f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.5f) * (((float) Math.cos((((ctx.values[_s0])) * (1.465f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s4])) + (((5.0E-4f) * (((_t0 = ((ctx.values[_s5]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s6])))))) + (((0.4f) * ((ctx.values[_s7])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.123f) * ((ctx.values[_s12]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s12])) * (1.576f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((0.5f) * (((float) Math.cos((((ctx.values[_s12])) * (1.465f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((1.0E-4f) * (((_t1 = ((ctx.values[_s5]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s6])))))) + (((0.4f) * ((ctx.values[_s7])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.95f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s12]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("zoom");
_s4 = ctx.slotFor("dx");
_s5 = ctx.slotFor("q8");
_s6 = ctx.slotFor("dy");
_s7 = ctx.slotFor("q7");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.1f) * (((float) Math.pow((-((ctx.values[_s0]))), 3.0f))))) - (((1.18f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((2.0f) * (((float) Math.sin((-((ctx.values[_s2])))))))) + (1.3f))) + (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.09f) * (((float) Math.sin((((ctx.values[_s5])) * (0.785f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.09f) * (((float) Math.sin((((ctx.values[_s5])) * (0.675f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s7]))))));
}
}
}
