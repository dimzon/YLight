package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen255 {
private MilkGen255() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar + Flexi - Hurricane Nightmare (Moebius Mix).milk|M|frame", new P0());
m.put("Rovastar + Flexi - Hurricane Nightmare (Moebius Mix).milk|M|pixel", new P1());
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
private int _s30;
private int _s31;
private int _s32;
private int _s33;
private int _s34;
private int _s35;
private int _s36;
private int _s37;
private int _s38;
private int _s39;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("oldq8");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("q8");
_s8 = ctx.slotFor("monitor");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("rot");
_s11 = ctx.slotFor("mv_r");
_s12 = ctx.slotFor("mv_b");
_s13 = ctx.slotFor("mv_g");
_s14 = ctx.slotFor("mv_x");
_s15 = ctx.slotFor("mv_y");
_s16 = ctx.slotFor("mv_dx");
_s17 = ctx.slotFor("mv_dy");
_s18 = ctx.slotFor("scale");
_s19 = ctx.slotFor("angle");
_s20 = ctx.slotFor("translation_x");
_s21 = ctx.slotFor("translation_y");
_s22 = ctx.slotFor("a_r");
_s23 = ctx.slotFor("a_i");
_s24 = ctx.slotFor("b_r");
_s25 = ctx.slotFor("b_i");
_s26 = ctx.slotFor("translation_u");
_s27 = ctx.slotFor("translation_v");
_s28 = ctx.slotFor("q15");
_s29 = ctx.slotFor("q16");
_s30 = ctx.slotFor("q17");
_s31 = ctx.slotFor("q18");
_s32 = ctx.slotFor("c_inv_r");
_s33 = ctx.slotFor("c_inv_i");
_s34 = ctx.slotFor("q11");
_s35 = ctx.slotFor("q12");
_s36 = ctx.slotFor("bcad_r");
_s37 = ctx.slotFor("bcad_i");
_s38 = ctx.slotFor("q13");
_s39 = ctx.slotFor("q14");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.91f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.92f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) + (((((((((ctx.values[_s5])) + ((ctx.values[_s6])))) > (1.8f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s7])) + (((5.0E-4f) * (((float) Math.pow((((((ctx.values[_s5])) + ((ctx.values[_s6])))) - (1.0f)), 9.0f))))))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.023f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s7])))))))) + (((0.4f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s7]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s7])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s7]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 1.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 1.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.1f) * (((float) Math.sin(((1.1f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.1f) * (((float) Math.cos(((1.112f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s1])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.12f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.cos((ctx.values[_s19])))) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.sin((ctx.values[_s19])))) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((float) Math.sin((((ctx.values[_s1])) * (0.1337f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((float) Math.cos((ctx.values[_s19])))) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((float) Math.sin((ctx.values[_s19])))) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((_t0 = ((((((ctx.values[_s28])) * ((ctx.values[_s28])))) + ((((ctx.values[_s29])) * ((ctx.values[_s29]))))))) != 0f ? ((ctx.values[_s28])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((_t1 = ((((((ctx.values[_s28])) * ((ctx.values[_s28])))) + ((((ctx.values[_s29])) * ((ctx.values[_s29]))))))) != 0f ? ((ctx.values[_s29])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((ctx.values[_s22])) * ((ctx.values[_s32])))) - ((((ctx.values[_s23])) * ((ctx.values[_s33]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((((ctx.values[_s22])) * ((ctx.values[_s33])))) - ((((ctx.values[_s23])) * ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s28])))) - ((((ctx.values[_s25])) * ((ctx.values[_s29])))))) - ((((((ctx.values[_s22])) * ((ctx.values[_s30])))) - ((((ctx.values[_s23])) * ((ctx.values[_s31]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (((((((ctx.values[_s24])) * ((ctx.values[_s29])))) - ((((ctx.values[_s25])) * ((ctx.values[_s28])))))) - ((((((ctx.values[_s22])) * ((ctx.values[_s31])))) - ((((ctx.values[_s23])) * ((ctx.values[_s30]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((ctx.values[_s36])) * ((ctx.values[_s32])))) - ((((ctx.values[_s37])) * ((ctx.values[_s33]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((((ctx.values[_s36])) * ((ctx.values[_s33])))) - ((((ctx.values[_s37])) * ((ctx.values[_s32]))))))));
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
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("q8");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (((10.0f) * ((((((ctx.values[_s1])) + (0.2f))) + (((0.1f) * (((float) Math.sin((ctx.values[_s2]))))))))))) != 0f ? (1.0f) / _t0 : 0f))))));
}
}
}
