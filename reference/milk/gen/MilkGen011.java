package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen011 {
private MilkGen011() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Hard Drink (Half-Infinitea).milk|M|frame", new P0());
m.put("Aderrasi - Hard Drink (Half-Infinitea).milk|M|pixel", new P1());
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
private int _s28;
private int _s29;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("wave_x");
_s6 = ctx.slotFor("wave_y");
_s7 = ctx.slotFor("ob_r");
_s8 = ctx.slotFor("ob_b");
_s9 = ctx.slotFor("ob_g");
_s10 = ctx.slotFor("ib_r");
_s11 = ctx.slotFor("ib_b");
_s12 = ctx.slotFor("ib_g");
_s13 = ctx.slotFor("q1");
_s14 = ctx.slotFor("q2");
_s15 = ctx.slotFor("q3");
_s16 = ctx.slotFor("ocog");
_s17 = ctx.slotFor("bass");
_s18 = ctx.slotFor("bass_att");
_s19 = ctx.slotFor("cog");
_s20 = ctx.slotFor("q4");
_s21 = ctx.slotFor("orcog");
_s22 = ctx.slotFor("rcog");
_s23 = ctx.slotFor("q5");
_s24 = ctx.slotFor("pfthresh");
_s25 = ctx.slotFor("pfdx_r");
_s26 = ctx.slotFor("pfdy_r");
_s27 = ctx.slotFor("rg1");
_s28 = ctx.slotFor("rg2");
_s29 = ctx.slotFor("rg3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.6f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((4.1f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(1.0f))) + (((((((1.0f) - ((ctx.values[_s1])))) + (1.0f))) - ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((0.1f) * (((float) Math.sin(((1.2f) * ((ctx.values[_s0])))))))))) + (((0.1f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + (((0.2f) * (((float) Math.cos(((1.4f) * ((ctx.values[_s0])))))))))) - (((0.1f) * (((float) Math.cos(((0.4f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((Math.abs((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((Math.abs((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) - ((Math.abs((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s16])) + (((0.005f) * ((((((((ctx.values[_s17])) + ((ctx.values[_s18])))) + ((((ctx.values[_s17])) * ((ctx.values[_s18])))))) - (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s19])) < (30000.0f)) ? 1f : 0f)) * ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) + (((0.5f) * ((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s22])) < (20000.0f)) ? 1f : 0f)) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((ctx.values[_s18])) > ((ctx.values[_s24]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s18])) > ((ctx.values[_s24]))) ? 1f : 0f)))) * ((((((((ctx.values[_s24])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((((ctx.values[_s24])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s0])))))))) + (((((1.0f) - (((((ctx.values[_s24])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((((((ctx.values[_s24])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s0])))))))) + (((((1.0f) - (((((ctx.values[_s24])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.abs(((float) Math.sin(((2.3f) * ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((0.0f) * (((((ctx.values[_s27])) > (0.5f)) ? 1f : 0f)))) + (((1.0f) * (((((ctx.values[_s27])) < (0.25f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s24])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : ((ctx.values[_s29]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("q4");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("xy");
_s10 = ctx.slotFor("rad");
_s11 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - ((Math.abs(((0.025f) * (((float) Math.sin(((4.0f) * ((ctx.values[_s6]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((((float) Math.sin(((3.0f) * ((ctx.values[_s6])))))) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s7])))) + ((((((((float) Math.sin(((3.0f) * ((ctx.values[_s6])))))) < (0.0f)) ? 1f : 0f)) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((((3.0f) * ((ctx.values[_s3])))) * ((ctx.values[_s10])))) * (((float) Math.sin((((((ctx.values[_s0])) * (6.0f))) * (((3.0f) - ((ctx.values[_s10]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - (((0.35f) * (((((((ctx.values[_s9])) > (((0.45f) + (((0.75f) * (((float) Math.sin((((((ctx.values[_s6])) * (5.0f))) * ((ctx.values[_s0]))))))))))) ? 1f : 0f)) * (((((ctx.values[_s9])) < (((0.55f) + (((0.75f) * (((float) Math.sin((((((ctx.values[_s6])) * (5.0f))) * ((ctx.values[_s0]))))))))))) ? 1f : 0f))))))))));
}
}
}
