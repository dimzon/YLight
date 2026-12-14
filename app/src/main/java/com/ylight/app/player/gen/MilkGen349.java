package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen349 {
private MilkGen349() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Unchained - Jaded Emotion.milk|M|frame", new P0());
m.put("Unchained - Jaded Emotion.milk|M|pixel", new P1());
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
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("ib_r");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("ib_g");
_s10 = ctx.slotFor("ib_b");
_s11 = ctx.slotFor("ib_a");
_s12 = ctx.slotFor("ib_size");
_s13 = ctx.slotFor("bass_att");
_s14 = ctx.slotFor("bass_thresh");
_s15 = ctx.slotFor("cx_residual");
_s16 = ctx.slotFor("treb_att");
_s17 = ctx.slotFor("treb_thresh");
_s18 = ctx.slotFor("cy_residual");
_s19 = ctx.slotFor("mid_att");
_s20 = ctx.slotFor("mid_thresh");
_s21 = ctx.slotFor("rot_residual");
_s22 = ctx.slotFor("cx");
_s23 = ctx.slotFor("cy");
_s24 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((((ctx.values[_s2])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((((ctx.values[_s4])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((ctx.values[_s6])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s8])) * (0.222f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s8])) * (0.333f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s8])) * (0.111f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.05f) * (((float) Math.sin((((ctx.values[_s8])) * (0.555f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((0.24f) * (((float) Math.sin((((ctx.values[_s8])) * (0.444f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)))) * ((((((((ctx.values[_s14])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s8])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((ctx.values[_s16])) > ((ctx.values[_s17]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s16])) > ((ctx.values[_s17]))) ? 1f : 0f)))) * ((((((((ctx.values[_s17])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((((((ctx.values[_s17])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s8])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s17])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((ctx.values[_s19])) > ((ctx.values[_s20]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s19])) > ((ctx.values[_s20]))) ? 1f : 0f)))) * ((((((((ctx.values[_s20])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((((((ctx.values[_s20])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s8])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s20])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s15])) + (((float) Math.sin((((ctx.values[_s8])) * (0.888f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s18])) + (((float) Math.sin((((ctx.values[_s8])) * (0.999f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s21])) * (3.0f)))));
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((((((ctx.values[_s1])) * (10.0f))) * (((float) Math.sin((((ctx.values[_s2])) * (0.666f))))))))) * (0.07f)))))));
}
}
}
