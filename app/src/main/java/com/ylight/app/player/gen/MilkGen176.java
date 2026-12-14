package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen176 {
private MilkGen176() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Illusion & Rovastar - Clouded Bottle.milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("dy");
_s2 = ctx.slotFor("mv_l");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("mv_r");
_s5 = ctx.slotFor("mv_g");
_s6 = ctx.slotFor("mv_b");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("bass_effect");
_s10 = ctx.slotFor("decay");
_s11 = ctx.slotFor("wave_x");
_s12 = ctx.slotFor("warp");
_s13 = ctx.slotFor("wave_r");
_s14 = ctx.slotFor("wrap_s");
_s15 = ctx.slotFor("wave_g");
_s16 = ctx.slotFor("wave_b");
_s17 = ctx.slotFor("dx_residual");
_s18 = ctx.slotFor("dy_residual");
_s19 = ctx.slotFor("bass_thresh");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (5.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - (0.0035f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 3000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.499f) * (((float) Math.sin((((ctx.values[_s3])) * (1.12f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((0.123f) * (((float) Math.cos((((ctx.values[_s3])) * (1.83f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.4f) + (((0.79f) * (((float) Math.cos((((ctx.values[_s3])) * (0.45f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((((Math.max((ctx.values[_s7]), (ctx.values[_s8])))) - (1.3f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s9])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.96f) : (0.996f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.6f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s3])) * (0.724f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((2.0f) * (((float) Math.sin(((0.75f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((_t0 = (2.0f)) != 0f ? (((((float) Math.sin(((_t1 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f)))) - (((float) Math.cos((((ctx.values[_s3])) * (0.22f))))))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((0.5f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) - (((_t2 = (2.0f)) != 0f ? (((float) Math.sin((((ctx.values[_s3])) * (0.877f))))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.5f) - (((_t3 = (2.0f)) != 0f ? (((float) Math.cos((ctx.values[_s3])))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((((ctx.values[_s8])) > ((ctx.values[_s19]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s8])) > ((ctx.values[_s19]))) ? 1f : 0f)))) * ((((((((ctx.values[_s19])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((((ctx.values[_s19])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s3])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s19])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((((((ctx.values[_s19])) == (2.0f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s3])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s19])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s18]))))))));
}
}
}
