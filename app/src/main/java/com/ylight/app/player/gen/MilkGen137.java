package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen137 {
private MilkGen137() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Myriad Spirals.milk|M|init", new P0());
m.put("Geiss - Myriad Spirals.milk|M|frame", new P1());
m.put("Geiss - Myriad Spirals.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q10");
_s1 = ctx.slotFor("my_rot");
_s2 = ctx.slotFor("my_zoom");
_s3 = ctx.slotFor("s");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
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
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
private int _s43;
private int _s44;
private int _s45;
private int _s46;
private int _s47;
private int _s48;
private int _s49;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("dx");
_s5 = ctx.slotFor("dy");
_s6 = ctx.slotFor("decay");
_s7 = ctx.slotFor("frame");
_s8 = ctx.slotFor("dx_residual");
_s9 = ctx.slotFor("dy_residual");
_s10 = ctx.slotFor("bass_att");
_s11 = ctx.slotFor("bass_thresh");
_s12 = ctx.slotFor("wave_x");
_s13 = ctx.slotFor("wave_y");
_s14 = ctx.slotFor("wave_mystery");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("new_rot");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("new_zoom");
_s19 = ctx.slotFor("warp");
_s20 = ctx.slotFor("new_warp");
_s21 = ctx.slotFor("cx");
_s22 = ctx.slotFor("new_cx");
_s23 = ctx.slotFor("cy");
_s24 = ctx.slotFor("new_cy");
_s25 = ctx.slotFor("new_s");
_s26 = ctx.slotFor("rg");
_s27 = ctx.slotFor("mid_att");
_s28 = ctx.slotFor("q9");
_s29 = ctx.slotFor("fps");
_s30 = ctx.slotFor("decay_rate");
_s31 = ctx.slotFor("min_att");
_s32 = ctx.slotFor("decay_to");
_s33 = ctx.slotFor("bass");
_s34 = ctx.slotFor("beat");
_s35 = ctx.slotFor("mid");
_s36 = ctx.slotFor("treb_att");
_s37 = ctx.slotFor("treb");
_s38 = ctx.slotFor("prev_beat");
_s39 = ctx.slotFor("beat_level");
_s40 = ctx.slotFor("is_beat");
_s41 = ctx.slotFor("wave_a");
_s42 = ctx.slotFor("my_rot");
_s43 = ctx.slotFor("my_zoom");
_s44 = ctx.slotFor("my_warp");
_s45 = ctx.slotFor("my_cx");
_s46 = ctx.slotFor("my_cy");
_s47 = ctx.slotFor("my_s");
_s48 = ctx.slotFor("s");
_s49 = ctx.slotFor("q11");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.85f) + (((0.25f) * (((float) Math.sin(((((0.437f) * ((ctx.values[_s0])))) + (1.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.85f) + (((0.25f) * (((float) Math.sin(((((0.544f) * ((ctx.values[_s0])))) + (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.85f) + (((0.25f) * (((float) Math.sin(((((0.751f) * ((ctx.values[_s0])))) + (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.284f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.247f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - (((0.01f) * ((((((_t0 = (6.0f)) != 0f ? ((ctx.values[_s7])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)))) * ((((((((ctx.values[_s11])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s11])) == (2.13f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s0])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s11])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((ctx.values[_s11])) == (2.13f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s0])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s11])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((ctx.values[_s8])) * (7.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((ctx.values[_s9])) * (7.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s0])) * (37.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) + (((0.013f) * (((((0.6f) * (((float) Math.sin(((17.381f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((11.579f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s17])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((((20.1934f) * ((ctx.values[_s0])))) + (3.0f))))))) + (((0.4f) * (((float) Math.sin(((((16.307f) * ((ctx.values[_s0])))) + (9.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s19])) + (((0.34f) * (((((0.6f) * (((float) Math.sin(((13.5442f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((22.543f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) + (((0.31f) * (((((0.6f) * (((float) Math.sin(((16.374f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((26.294f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s23])) + (((0.31f) * (((((0.6f) * (((float) Math.sin(((18.393f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((37.223f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (Math.max((((ctx.values[_s26])) * (0.77f)), ((0.02f) + (((0.5f) * ((Math.min(2.0f, (((Math.max(0.0f, (((ctx.values[_s27])) - (1.0f))))) * (1.3f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((float) Math.pow(0.993f, (ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 2.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((_t1 = ((Math.max((ctx.values[_s31]), (ctx.values[_s10]))))) != 0f ? ((ctx.values[_s33])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (Math.max((ctx.values[_s34]), ((_t2 = ((Math.max((ctx.values[_s31]), (ctx.values[_s27]))))) != 0f ? ((ctx.values[_s35])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (Math.max((ctx.values[_s34]), ((_t3 = ((Math.max((ctx.values[_s31]), (ctx.values[_s36]))))) != 0f ? ((ctx.values[_s37])) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (Math.max((ctx.values[_s34]), (((((((ctx.values[_s38])) - ((ctx.values[_s32])))) * ((ctx.values[_s30])))) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((((((ctx.values[_s34])) - ((ctx.values[_s38])))) - (0.07f))) * (24.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((((ctx.values[_s39])) > (0.5f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (ctx.values[_s34]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s39])) + (1.65f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s42])))) + ((((ctx.values[_s40])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s43])))) + ((((ctx.values[_s40])) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s44])))) + ((((ctx.values[_s40])) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s45])))) + ((((ctx.values[_s40])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s46])))) + ((((ctx.values[_s40])) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s48, "=", ((((((1.0f) - ((ctx.values[_s40])))) * ((ctx.values[_s47])))) + ((((ctx.values[_s40])) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s46, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s47, "=", (ctx.values[_s48]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s49, "=", (ctx.values[_s48]))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("ang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((((ctx.values[_s1])) * (7.0f))))) * (0.02f)))))));
}
}
}
