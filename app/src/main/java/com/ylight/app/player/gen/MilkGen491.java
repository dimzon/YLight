package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen491 {
private MilkGen491() {}
public static void register(Map<String, Eel.Program> m) {
m.put("flexi - moebius transformation [random texture mix].milk|M|init", new P0());
m.put("flexi - moebius transformation [random texture mix].milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("scale");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("angle");
_s3 = ctx.slotFor("translation_x");
_s4 = ctx.slotFor("translation_y");
_s5 = ctx.slotFor("iscale");
_s6 = ctx.slotFor("iangle");
_s7 = ctx.slotFor("itranslation_u");
_s8 = ctx.slotFor("itranslation_v");
_s9 = ctx.slotFor("a_r");
_s10 = ctx.slotFor("a_i");
_s11 = ctx.slotFor("b_r");
_s12 = ctx.slotFor("b_i");
_s13 = ctx.slotFor("c_r");
_s14 = ctx.slotFor("c_i");
_s15 = ctx.slotFor("d_r");
_s16 = ctx.slotFor("d_i");
_s17 = ctx.slotFor("c_inv_r");
_s18 = ctx.slotFor("c_inv_i");
_s19 = ctx.slotFor("ac_r");
_s20 = ctx.slotFor("ac_i");
_s21 = ctx.slotFor("bcad_r");
_s22 = ctx.slotFor("bcad_i");
_s23 = ctx.slotFor("mu_r");
_s24 = ctx.slotFor("mu_i");
_s25 = ctx.slotFor("q1");
_s26 = ctx.slotFor("q2");
_s27 = ctx.slotFor("q3");
_s28 = ctx.slotFor("q4");
_s29 = ctx.slotFor("q5");
_s30 = ctx.slotFor("q6");
_s31 = ctx.slotFor("q7");
_s32 = ctx.slotFor("q8");
_s33 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((-(((float) Math.cos((ctx.values[_s6])))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((-(((float) Math.sin((ctx.values[_s6])))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t0 = ((((((ctx.values[_s13])) * ((ctx.values[_s13])))) + ((((ctx.values[_s14])) * ((ctx.values[_s14]))))))) != 0f ? ((ctx.values[_s13])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t1 = ((((((ctx.values[_s13])) * ((ctx.values[_s13])))) + ((((ctx.values[_s14])) * ((ctx.values[_s14]))))))) != 0f ? ((ctx.values[_s14])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s9])) * ((ctx.values[_s17])))) - ((((ctx.values[_s10])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s9])) * ((ctx.values[_s18])))) - ((((ctx.values[_s10])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((ctx.values[_s11])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14])))))) - ((((((ctx.values[_s9])) * ((ctx.values[_s15])))) - ((((ctx.values[_s10])) * ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s11])) * ((ctx.values[_s14])))) - ((((ctx.values[_s12])) * ((ctx.values[_s13])))))) - ((((((ctx.values[_s9])) * ((ctx.values[_s16])))) - ((((ctx.values[_s10])) * ((ctx.values[_s15]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s21])) * ((ctx.values[_s17])))) - ((((ctx.values[_s22])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s21])) * ((ctx.values[_s18])))) - ((((ctx.values[_s22])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s21]))));
}
}
}
