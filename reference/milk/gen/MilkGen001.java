package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen001 {
private MilkGen001() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi + Flexi - Airhandler (Last Breath - Calm) [moebius morbid vision edit].milk|M|frame", new P0());
m.put("Aderrasi + Flexi - Airhandler (Last Breath - Calm) [moebius morbid vision edit].milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("wave_x");
_s5 = ctx.slotFor("wave_y");
_s6 = ctx.slotFor("ob_r");
_s7 = ctx.slotFor("ob_g");
_s8 = ctx.slotFor("ob_b");
_s9 = ctx.slotFor("scale");
_s10 = ctx.slotFor("angle");
_s11 = ctx.slotFor("translation_x");
_s12 = ctx.slotFor("translation_y");
_s13 = ctx.slotFor("a_r");
_s14 = ctx.slotFor("a_i");
_s15 = ctx.slotFor("b_r");
_s16 = ctx.slotFor("b_i");
_s17 = ctx.slotFor("translation_u");
_s18 = ctx.slotFor("translation_v");
_s19 = ctx.slotFor("q15");
_s20 = ctx.slotFor("q16");
_s21 = ctx.slotFor("q17");
_s22 = ctx.slotFor("q18");
_s23 = ctx.slotFor("c_inv_r");
_s24 = ctx.slotFor("c_inv_i");
_s25 = ctx.slotFor("q11");
_s26 = ctx.slotFor("q12");
_s27 = ctx.slotFor("bcad_r");
_s28 = ctx.slotFor("bcad_i");
_s29 = ctx.slotFor("q13");
_s30 = ctx.slotFor("q14");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.33f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.2f) * (((float) Math.sin(((0.32f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.2f) * (((float) Math.cos(((0.32f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s1])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.12f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.cos((ctx.values[_s10])))) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sin((ctx.values[_s10])))) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin((((ctx.values[_s1])) * (0.1337f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((float) Math.cos((ctx.values[_s10])))) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((float) Math.sin((ctx.values[_s10])))) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t0 = ((((((ctx.values[_s19])) * ((ctx.values[_s19])))) + ((((ctx.values[_s20])) * ((ctx.values[_s20]))))))) != 0f ? ((ctx.values[_s19])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t1 = ((((((ctx.values[_s19])) * ((ctx.values[_s19])))) + ((((ctx.values[_s20])) * ((ctx.values[_s20]))))))) != 0f ? ((ctx.values[_s20])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s13])) * ((ctx.values[_s23])))) - ((((ctx.values[_s14])) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s13])) * ((ctx.values[_s24])))) - ((((ctx.values[_s14])) * ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s19])))) - ((((ctx.values[_s16])) * ((ctx.values[_s20])))))) - ((((((ctx.values[_s13])) * ((ctx.values[_s21])))) - ((((ctx.values[_s14])) * ((ctx.values[_s22]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s20])))) - ((((ctx.values[_s16])) * ((ctx.values[_s19])))))) - ((((((ctx.values[_s13])) * ((ctx.values[_s22])))) - ((((ctx.values[_s14])) * ((ctx.values[_s21]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((ctx.values[_s27])) * ((ctx.values[_s23])))) - ((((ctx.values[_s28])) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s27])) * ((ctx.values[_s24])))) - ((((ctx.values[_s28])) * ((ctx.values[_s23]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("ang");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.0095f) * (((((((float) Math.sin(((10.0f) * ((ctx.values[_s6])))))) + (((((float) Math.sin(((float) Math.sin((((((((ctx.values[_s2])) * (2.0f))) * (((float) Math.sin((ctx.values[_s2])))))) * ((ctx.values[_s7])))))))) * (0.3f))))) - (((((float) Math.cos((ctx.values[_s7])))) * (0.1f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((0.08f) * ((Math.abs(((0.746f) - ((ctx.values[_s7])))))))) * (((float) Math.sin(((((2.2f) * (((0.5f) - ((ctx.values[_s7])))))) + (((5.7f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s2]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s7])))))) * (((float) Math.sin(((0.733f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) < (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s7])))))) * (((float) Math.cos(((0.953f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((0.015f) * (((((0.5f) * ((Math.abs(3.0f))))) - ((ctx.values[_s7])))))) * (((((ctx.values[_s7])) < (1.5f)) ? 1f : 0f))))))));
}
}
}
