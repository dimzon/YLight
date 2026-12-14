package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen487 {
private MilkGen487() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN, geiss + flexi - witchcraft (Grow Mix) (moebius remix).milk|M|init", new P0());
m.put("fiShbRaiN, geiss + flexi - witchcraft (Grow Mix) (moebius remix).milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q16");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.pow((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)), 1.5f))) * (0.029f)))));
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
private int _s34;
private int _s35;
private int _s36;
private int _s37;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("min_att");
_s1 = ctx.slotFor("decay_to");
_s2 = ctx.slotFor("fps");
_s3 = ctx.slotFor("decay_rate");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("beat");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("treb_att");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("prev_beat");
_s12 = ctx.slotFor("beat_level");
_s13 = ctx.slotFor("is_beat");
_s14 = ctx.slotFor("q7");
_s15 = ctx.slotFor("scale");
_s16 = ctx.slotFor("time");
_s17 = ctx.slotFor("angle");
_s18 = ctx.slotFor("translation_x");
_s19 = ctx.slotFor("translation_y");
_s20 = ctx.slotFor("a_r");
_s21 = ctx.slotFor("a_i");
_s22 = ctx.slotFor("b_r");
_s23 = ctx.slotFor("b_i");
_s24 = ctx.slotFor("translation_u");
_s25 = ctx.slotFor("translation_v");
_s26 = ctx.slotFor("q15");
_s27 = ctx.slotFor("q16");
_s28 = ctx.slotFor("q17");
_s29 = ctx.slotFor("q18");
_s30 = ctx.slotFor("c_inv_r");
_s31 = ctx.slotFor("c_inv_i");
_s32 = ctx.slotFor("q11");
_s33 = ctx.slotFor("q12");
_s34 = ctx.slotFor("bcad_r");
_s35 = ctx.slotFor("bcad_i");
_s36 = ctx.slotFor("q13");
_s37 = ctx.slotFor("q14");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.pow(0.999f, (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = ((Math.max((ctx.values[_s0]), (ctx.values[_s4]))))) != 0f ? ((ctx.values[_s5])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((ctx.values[_s6]), ((_t1 = ((Math.max((ctx.values[_s0]), (ctx.values[_s7]))))) != 0f ? ((ctx.values[_s8])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((ctx.values[_s6]), ((_t2 = ((Math.max((ctx.values[_s0]), (ctx.values[_s9]))))) != 0f ? ((ctx.values[_s10])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max((ctx.values[_s6]), (((((((ctx.values[_s11])) - ((ctx.values[_s1])))) * ((ctx.values[_s3])))) + ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s6])) - ((ctx.values[_s11])))) - (0.03f))) * (24.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((ctx.values[_s12])) > (0.5f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((Math.max((Math.max(((_t3 = ((ctx.values[_s4]))) != 0f ? ((ctx.values[_s5])) / _t3 : 0f), ((_t4 = ((ctx.values[_s9]))) != 0f ? ((ctx.values[_s10])) / _t4 : 0f))), ((_t5 = ((ctx.values[_s7]))) != 0f ? ((ctx.values[_s8])) / _t5 : 0f)))) - (0.82f))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s16])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.12f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((float) Math.cos((ctx.values[_s17])))) * ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((float) Math.sin((ctx.values[_s17])))) * ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.sin((((ctx.values[_s16])) * (0.1337f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((float) Math.cos((ctx.values[_s17])))) * ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((float) Math.sin((ctx.values[_s17])))) * ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t6 = ((((((ctx.values[_s26])) * ((ctx.values[_s26])))) + ((((ctx.values[_s27])) * ((ctx.values[_s27]))))))) != 0f ? ((ctx.values[_s26])) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((_t7 = ((((((ctx.values[_s26])) * ((ctx.values[_s26])))) + ((((ctx.values[_s27])) * ((ctx.values[_s27]))))))) != 0f ? ((ctx.values[_s27])) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((((ctx.values[_s20])) * ((ctx.values[_s30])))) - ((((ctx.values[_s21])) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((((ctx.values[_s20])) * ((ctx.values[_s31])))) - ((((ctx.values[_s21])) * ((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((((ctx.values[_s22])) * ((ctx.values[_s26])))) - ((((ctx.values[_s23])) * ((ctx.values[_s27])))))) - ((((((ctx.values[_s20])) * ((ctx.values[_s28])))) - ((((ctx.values[_s21])) * ((ctx.values[_s29]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((((((ctx.values[_s22])) * ((ctx.values[_s27])))) - ((((ctx.values[_s23])) * ((ctx.values[_s26])))))) - ((((((ctx.values[_s20])) * ((ctx.values[_s29])))) - ((((ctx.values[_s21])) * ((ctx.values[_s28]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((ctx.values[_s34])) * ((ctx.values[_s30])))) - ((((ctx.values[_s35])) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (((((ctx.values[_s34])) * ((ctx.values[_s31])))) - ((((ctx.values[_s35])) * ((ctx.values[_s30]))))))));
}
}
}
