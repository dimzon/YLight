package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen254 {
private MilkGen254() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar + Flexi + Loadus + Geiss - Tone-mapped FractalDrop 4 [moebius edit].milk|M|frame", new P0());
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
_s0 = ctx.slotFor("movement");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("monitor");
_s5 = ctx.slotFor("scale");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("angle");
_s8 = ctx.slotFor("translation_x");
_s9 = ctx.slotFor("translation_y");
_s10 = ctx.slotFor("a_r");
_s11 = ctx.slotFor("a_i");
_s12 = ctx.slotFor("b_r");
_s13 = ctx.slotFor("b_i");
_s14 = ctx.slotFor("translation_u");
_s15 = ctx.slotFor("translation_v");
_s16 = ctx.slotFor("q15");
_s17 = ctx.slotFor("q16");
_s18 = ctx.slotFor("q17");
_s19 = ctx.slotFor("q18");
_s20 = ctx.slotFor("c_inv_r");
_s21 = ctx.slotFor("c_inv_i");
_s22 = ctx.slotFor("q11");
_s23 = ctx.slotFor("q12");
_s24 = ctx.slotFor("bcad_r");
_s25 = ctx.slotFor("bcad_i");
_s26 = ctx.slotFor("q13");
_s27 = ctx.slotFor("q14");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((ctx.values[_s0])) + (((0.03f) * ((((ctx.values[_s1])) + ((ctx.values[_s2])))))))) + (((0.003f) * (((float) Math.pow((((ctx.values[_s1])) + (1.0f)), 3.0f))))))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.12f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.cos((ctx.values[_s7])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((ctx.values[_s7])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((((ctx.values[_s6])) * (0.1337f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.cos((ctx.values[_s7])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.sin((ctx.values[_s7])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((((((ctx.values[_s16])) * ((ctx.values[_s16])))) + ((((ctx.values[_s17])) * ((ctx.values[_s17]))))))) != 0f ? ((ctx.values[_s16])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t1 = ((((((ctx.values[_s16])) * ((ctx.values[_s16])))) + ((((ctx.values[_s17])) * ((ctx.values[_s17]))))))) != 0f ? ((ctx.values[_s17])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s10])) * ((ctx.values[_s20])))) - ((((ctx.values[_s11])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s10])) * ((ctx.values[_s21])))) - ((((ctx.values[_s11])) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((((ctx.values[_s12])) * ((ctx.values[_s16])))) - ((((ctx.values[_s13])) * ((ctx.values[_s17])))))) - ((((((ctx.values[_s10])) * ((ctx.values[_s18])))) - ((((ctx.values[_s11])) * ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((ctx.values[_s12])) * ((ctx.values[_s17])))) - ((((ctx.values[_s13])) * ((ctx.values[_s16])))))) - ((((((ctx.values[_s10])) * ((ctx.values[_s19])))) - ((((ctx.values[_s11])) * ((ctx.values[_s18]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s24])) * ((ctx.values[_s20])))) - ((((ctx.values[_s25])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s24])) * ((ctx.values[_s21])))) - ((((ctx.values[_s25])) * ((ctx.values[_s20]))))))));
}
}
}
