package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen281 {
private MilkGen281() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Jester's Surreal Tornado.milk|M|frame", new P0());
m.put("Rovastar - Jester's Surreal Tornado.milk|M|pixel", new P1());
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
private int _s22;
private int _s23;
private int _s24;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("thresh");
_s7 = ctx.slotFor("dx_r");
_s8 = ctx.slotFor("dy_r");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("mv_l");
_s14 = ctx.slotFor("mv_y");
_s15 = ctx.slotFor("mv_dy");
_s16 = ctx.slotFor("mv_r");
_s17 = ctx.slotFor("mv_b");
_s18 = ctx.slotFor("mv_g");
_s19 = ctx.slotFor("zoom");
_s20 = ctx.slotFor("wave_r");
_s21 = ctx.slotFor("wave_b");
_s22 = ctx.slotFor("wave_g");
_s23 = ctx.slotFor("ob_r");
_s24 = ctx.slotFor("ob_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.6f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (0.894f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.43f) + (((0.13f) * (((float) Math.sin((((ctx.values[_s1])) * (7.143f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.33f) * (((float) Math.sin((((ctx.values[_s1])) * (0.465f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)))) * ((((((((ctx.values[_s6])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((ctx.values[_s6])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s6])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s6])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s6])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((1.1f) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.1f) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s9])) + (((((((((ctx.values[_s11])) + ((ctx.values[_s5])))) > (2.6f)) ? 1f : 0f)) != 0f ? (((11.0f) * ((ctx.values[_s7])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) * (15.0f))) + (((((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f)) != 0f ? (((0.04f) + (((0.01f) * (((float) Math.sin((((ctx.values[_s1])) * (0.573f))))))))) : ((((-(0.04f))) + (((0.01f) * (((float) Math.sin((((ctx.values[_s1])) * (0.573f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 10000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (-(0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.7f) + (((0.148f) * ((((ctx.values[_s2])) + ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((1.0f) - (((0.2f) * ((((ctx.values[_s2])) + ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.6f) + (((0.19f) * ((((ctx.values[_s3])) + ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s19])) - (((0.02f) * ((ctx.values[_s6])))))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.5f) * ((((ctx.values[_s2])) + ((ctx.values[_s3]))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q2");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * (((1.0f) - ((ctx.values[_s1]))))))));
}
}
}
