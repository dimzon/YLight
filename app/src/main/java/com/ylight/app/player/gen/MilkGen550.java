package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen550 {
private MilkGen550() {}
public static void register(Map<String, Eel.Program> m) {
m.put("yin - 051 - Van Gogh's nightmare (in depth) - bitcore tweak.milk|M|init", new P0());
m.put("yin - 051 - Van Gogh's nightmare (in depth) - bitcore tweak.milk|M|frame", new P1());
m.put("yin - 051 - Van Gogh's nightmare (in depth) - bitcore tweak.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("frame");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-(100.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_g");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_r");
_s4 = ctx.slotFor("wave_x");
_s5 = ctx.slotFor("warp");
_s6 = ctx.slotFor("frame");
_s7 = ctx.slotFor("diakPos");
_s8 = ctx.slotFor("diakRot");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q6");
_s11 = ctx.slotFor("q8");
_s12 = ctx.slotFor("q7");
_s13 = ctx.slotFor("q5");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("mid_att");
_s17 = ctx.slotFor("treb_att");
_s18 = ctx.slotFor("bass_att");
_s19 = ctx.slotFor("q3");
_s20 = ctx.slotFor("mid");
_s21 = ctx.slotFor("treb");
_s22 = ctx.slotFor("bass");
_s23 = ctx.slotFor("monitor");
_s24 = ctx.slotFor("v");
_s25 = ctx.slotFor("sx");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.abs(((float) Math.cos((((((((ctx.values[_s0])) * (1.4f))) + (0.89f))) + (((float) Math.sin((((((ctx.values[_s0])) * (2.1f))) + (0.73f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.abs(((float) Math.cos((((((ctx.values[_s0])) * (0.7f))) + (0.64f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (1.526f))) + (0.321f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + (0.368f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((_t0 = (500.0f)) != 0f ? ((ctx.values[_s6])) % _t0 : 0f)) < (200.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((_t1 = (500.0f)) != 0f ? ((ctx.values[_s6])) % _t1 : 0f)) < (100.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((_t2 = (500.0f)) != 0f ? ((ctx.values[_s6])) % _t2 : 0f)) > (400.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.125f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((float) Math.sin(((((((_t3 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t3 : 0f)) + (1.783f))) + (((float) Math.cos((((ctx.values[_s0])) + (2.814f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (EelRuntime.sgn(((float) Math.sin(((((((2.356f) * ((ctx.values[_s0])))) + (0.385f))) + (((2.0f) * (((float) Math.cos(((((0.6f) * ((ctx.values[_s0])))) + (2.9f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.375f) * (((1.0f) + ((((ctx.values[_s7])) * (((float) Math.sin(((((((float) Math.cos((((((ctx.values[_s0])) * (2.31f))) + (1.972f))))) + ((((ctx.values[_s0])) * (1.34f))))) + (1.69f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + ((((((ctx.values[_s7])) * (0.1f))) * (((float) Math.sin((((ctx.values[_s0])) + (((float) Math.cos((((((ctx.values[_s0])) * (3.0f))) + (0.256f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.625f) + ((((((((ctx.values[_s7])) * (2.0f))) * ((ctx.values[_s9])))) * (((float) Math.sin(((((((float) Math.cos((((((ctx.values[_s0])) * (0.67f))) + (0.711f))))) + ((((ctx.values[_s0])) * (2.1f))))) + (1.314f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.875f) - ((((((((ctx.values[_s7])) * (3.0f))) * ((ctx.values[_s9])))) * ((Math.abs(((float) Math.sin(((((((float) Math.cos(((((2.0f) * ((ctx.values[_s0])))) + (1.23f))))) + (((0.8f) * ((ctx.values[_s0])))))) + (1.72f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((0.18f) + (((_t4 = (11.0f)) != 0f ? ((((((ctx.values[_s16])) + ((ctx.values[_s17])))) + ((ctx.values[_s18])))) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s20])) + ((ctx.values[_s21])))) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s24])) == (9.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s24])) == (8.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s24])) == (7.0f)) ? 1f : 0f)) != 0f ? (0.5f) : (1.0f)))));
}
}
public static final class P2 implements Eel.Program {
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
_s0 = ctx.slotFor("q6");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("q7");
_s4 = ctx.slotFor("q1");
_s5 = ctx.slotFor("IsRow1");
_s6 = ctx.slotFor("q5");
_s7 = ctx.slotFor("q4");
_s8 = ctx.slotFor("IsRow2");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("Row3dist");
_s11 = ctx.slotFor("IsRow3");
_s12 = ctx.slotFor("time");
_s13 = ctx.slotFor("scroll");
_s14 = ctx.slotFor("dy");
_s15 = ctx.slotFor("q3");
_s16 = ctx.slotFor("moveX");
_s17 = ctx.slotFor("moveY");
_s18 = ctx.slotFor("dx");
_s19 = ctx.slotFor("zoom");
_s20 = ctx.slotFor("row2ang");
_s21 = ctx.slotFor("row2dist");
_s22 = ctx.slotFor("q8");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((_t0 = ((((EelRuntime.sqr((ctx.values[_s0])))) + ((EelRuntime.sqr(((1.0f) - ((ctx.values[_s0]))))))))) != 0f ? ((Math.abs((((((ctx.values[_s0])) * ((((ctx.values[_s1])) - (0.5f))))) + (((((1.0f) - ((ctx.values[_s0])))) * ((((ctx.values[_s2])) - ((ctx.values[_s3])))))))))) / _t0 : 0f)) < ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((_t1 = ((((EelRuntime.sqr((ctx.values[_s0])))) + ((EelRuntime.sqr(((1.0f) - ((ctx.values[_s0]))))))))) != 0f ? ((Math.abs(((((((1.0f) - ((ctx.values[_s0])))) * ((((ctx.values[_s1])) - ((ctx.values[_s6])))))) + ((((ctx.values[_s0])) * ((((ctx.values[_s2])) - ((ctx.values[_s7])))))))))) / _t1 : 0f)) < ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t2 = ((((EelRuntime.sqr((ctx.values[_s0])))) + ((EelRuntime.sqr(((1.0f) - ((ctx.values[_s0]))))))))) != 0f ? ((((((-((ctx.values[_s0])))) * ((((ctx.values[_s1])) - (0.5f))))) + (((((1.0f) - ((ctx.values[_s0])))) * ((((ctx.values[_s2])) - ((ctx.values[_s9])))))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((Math.abs((ctx.values[_s10])))) < ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (EelRuntime.sgn(((float) Math.sin(((((_t3 = (4.0f)) != 0f ? ((ctx.values[_s12])) / _t3 : 0f)) + (2.312f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((((((((((0.01f) * (((1.0f) - ((ctx.values[_s5])))))) * (((1.0f) - ((ctx.values[_s8])))))) * (((1.0f) - ((ctx.values[_s11])))))) * ((ctx.values[_s13])))) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s5])) * (0.006f))) * (((((float) Math.sin(((((38.0f) * ((((ctx.values[_s1])) - (0.5f))))) + ((((ctx.values[_s12])) * (3.0f))))))) + (((float) Math.sin(((((26.0f) * ((((ctx.values[_s2])) - ((ctx.values[_s3])))))) + ((((ctx.values[_s12])) * (1.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s5])) * (0.006f))) * (((((float) Math.sin(((((23.0f) * ((((ctx.values[_s1])) - (0.5f))))) + ((((ctx.values[_s12])) * (2.0f))))))) + (((float) Math.sin(((((40.0f) * ((((ctx.values[_s2])) - ((ctx.values[_s3])))))) + ((((ctx.values[_s12])) * (6.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s15])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((((5.0f) * ((ctx.values[_s15])))) * ((((ctx.values[_s16])) + ((ctx.values[_s17]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (-(((float) Math.atan2((((ctx.values[_s1])) - ((ctx.values[_s6]))), (((ctx.values[_s2])) - ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s1])) - ((ctx.values[_s6])))))) + ((EelRuntime.sqr((((ctx.values[_s2])) - ((ctx.values[_s7])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((((ctx.values[_s8])) * (0.03f))) * (((float) Math.cos((ctx.values[_s20])))))) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((((ctx.values[_s8])) * (0.03f))) * (((float) Math.sin((ctx.values[_s20])))))) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s15])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s15])) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((((ctx.values[_s8])) * (0.05f))) * (((1.0f) + (((((0.2f) * ((ctx.values[_s15])))) * (((float) Math.pow((((-(1.0f))) + ((ctx.values[_s21]))), 3.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.007f) * (((float) Math.sin((((ctx.values[_s12])) * (100.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((((((((0.1f) * ((ctx.values[_s11])))) * (((_t4 = ((ctx.values[_s4]))) != 0f ? ((ctx.values[_s10])) / _t4 : 0f)))) * (((float) Math.sin((((ctx.values[_s12])) * (3.0f))))))) * ((ctx.values[_s15]))))))));
}
}
}
