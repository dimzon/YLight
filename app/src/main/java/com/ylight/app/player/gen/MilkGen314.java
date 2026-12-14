package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen314 {
private MilkGen314() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & Geiss + Rovastar + Illusion + Krash + Rozzor - Cyclopean Shift (Eyeless Mix).milk|M|frame", new P0());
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
private int _s25;
private int _s26;
private int _s27;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("xdecay");
_s8 = ctx.slotFor("wave_y");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dx_residual");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("dy_residual");
_s13 = ctx.slotFor("bass_att");
_s14 = ctx.slotFor("bass_thresh");
_s15 = ctx.slotFor("ib_r");
_s16 = ctx.slotFor("ib_b");
_s17 = ctx.slotFor("ib_g");
_s18 = ctx.slotFor("monitor");
_s19 = ctx.slotFor("mv_l");
_s20 = ctx.slotFor("mv_x");
_s21 = ctx.slotFor("mv_y");
_s22 = ctx.slotFor("mv_g");
_s23 = ctx.slotFor("mv_b");
_s24 = ctx.slotFor("bass");
_s25 = ctx.slotFor("mv_r");
_s26 = ctx.slotFor("mv_a");
_s27 = ctx.slotFor("wave_mystery");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.825f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.915f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.025f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.81f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.95f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.225f) * (((((0.6f) * (((float) Math.sin(((0.35f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.35f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.225f) * (((((0.6f) * (((float) Math.sin(((0.35f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.35f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.2f) * (((float) Math.sin(((1.85f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)))) * ((((((((ctx.values[_s14])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s1])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s1])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.max((Math.min(((0.5f) + ((ctx.values[_s0]))), 0.99f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((Math.min(((0.5f) + ((ctx.values[_s3]))), 0.99f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.max((Math.min(((0.5f) + ((ctx.values[_s2]))), 0.99f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((5.0f) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((1.7f) - (((((10.0f) * ((ctx.values[_s10])))) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((60.0f) - (((100.0f) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.5f) + (((30.0f) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((0.5f) + (((30.0f) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.min(((((0.5f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (0.415f))))))))) + (((0.25f) * ((((ctx.values[_s24])) - (1.0f)))))), 0.999f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", 0.41f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((2.0f) * ((ctx.values[_s14])))) + ((((ctx.values[_s1])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s27]))));
}
}
}
