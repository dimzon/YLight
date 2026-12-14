package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen106 {
private MilkGen106() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - when monopolies were the future [simple warp + non-reactive moebius].milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("scale");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("angle");
_s3 = ctx.slotFor("translation_x");
_s4 = ctx.slotFor("translation_y");
_s5 = ctx.slotFor("a_r");
_s6 = ctx.slotFor("a_i");
_s7 = ctx.slotFor("b_r");
_s8 = ctx.slotFor("b_i");
_s9 = ctx.slotFor("translation_u");
_s10 = ctx.slotFor("translation_v");
_s11 = ctx.slotFor("q15");
_s12 = ctx.slotFor("q16");
_s13 = ctx.slotFor("q17");
_s14 = ctx.slotFor("q18");
_s15 = ctx.slotFor("c_inv_r");
_s16 = ctx.slotFor("c_inv_i");
_s17 = ctx.slotFor("q11");
_s18 = ctx.slotFor("q12");
_s19 = ctx.slotFor("bcad_r");
_s20 = ctx.slotFor("bcad_i");
_s21 = ctx.slotFor("q13");
_s22 = ctx.slotFor("q14");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.12f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.sin((((ctx.values[_s1])) * (0.1337f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t0 = ((((((ctx.values[_s11])) * ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12]))))))) != 0f ? ((ctx.values[_s11])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t1 = ((((((ctx.values[_s11])) * ((ctx.values[_s11])))) + ((((ctx.values[_s12])) * ((ctx.values[_s12]))))))) != 0f ? ((ctx.values[_s12])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s5])) * ((ctx.values[_s15])))) - ((((ctx.values[_s6])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s5])) * ((ctx.values[_s16])))) - ((((ctx.values[_s6])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s7])) * ((ctx.values[_s11])))) - ((((ctx.values[_s8])) * ((ctx.values[_s12])))))) - ((((((ctx.values[_s5])) * ((ctx.values[_s13])))) - ((((ctx.values[_s6])) * ((ctx.values[_s14]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s7])) * ((ctx.values[_s12])))) - ((((ctx.values[_s8])) * ((ctx.values[_s11])))))) - ((((((ctx.values[_s5])) * ((ctx.values[_s14])))) - ((((ctx.values[_s6])) * ((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s19])) * ((ctx.values[_s15])))) - ((((ctx.values[_s20])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s19])) * ((ctx.values[_s16])))) - ((((ctx.values[_s20])) * ((ctx.values[_s15]))))))));
}
}
}
