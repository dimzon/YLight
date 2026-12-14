package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen067 {
private MilkGen067() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi + fiShbRaiN - witchcraft [complex terraforming].milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("scale");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("angle");
_s6 = ctx.slotFor("translation_x");
_s7 = ctx.slotFor("translation_y");
_s8 = ctx.slotFor("a_r");
_s9 = ctx.slotFor("a_i");
_s10 = ctx.slotFor("b_r");
_s11 = ctx.slotFor("b_i");
_s12 = ctx.slotFor("translation_u");
_s13 = ctx.slotFor("translation_v");
_s14 = ctx.slotFor("q15");
_s15 = ctx.slotFor("q16");
_s16 = ctx.slotFor("q17");
_s17 = ctx.slotFor("q18");
_s18 = ctx.slotFor("c_inv_r");
_s19 = ctx.slotFor("c_inv_i");
_s20 = ctx.slotFor("q11");
_s21 = ctx.slotFor("q12");
_s22 = ctx.slotFor("bcad_r");
_s23 = ctx.slotFor("bcad_i");
_s24 = ctx.slotFor("q13");
_s25 = ctx.slotFor("q14");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.5f) + ((((ctx.values[_s1])) * (0.02f))))) - ((((ctx.values[_s2])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.04f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((((ctx.values[_s4])) * (0.4f))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t0 = ((((((ctx.values[_s14])) * ((ctx.values[_s14])))) + ((((ctx.values[_s15])) * ((ctx.values[_s15]))))))) != 0f ? ((ctx.values[_s14])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((((((ctx.values[_s14])) * ((ctx.values[_s14])))) + ((((ctx.values[_s15])) * ((ctx.values[_s15]))))))) != 0f ? ((ctx.values[_s15])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s8])) * ((ctx.values[_s18])))) - ((((ctx.values[_s9])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s8])) * ((ctx.values[_s19])))) - ((((ctx.values[_s9])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s14])))) - ((((ctx.values[_s11])) * ((ctx.values[_s15])))))) - ((((((ctx.values[_s8])) * ((ctx.values[_s16])))) - ((((ctx.values[_s9])) * ((ctx.values[_s17]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((ctx.values[_s10])) * ((ctx.values[_s15])))) - ((((ctx.values[_s11])) * ((ctx.values[_s14])))))) - ((((((ctx.values[_s8])) * ((ctx.values[_s17])))) - ((((ctx.values[_s9])) * ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s22])) * ((ctx.values[_s18])))) - ((((ctx.values[_s23])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s22])) * ((ctx.values[_s19])))) - ((((ctx.values[_s23])) * ((ctx.values[_s18]))))))));
}
}
}
