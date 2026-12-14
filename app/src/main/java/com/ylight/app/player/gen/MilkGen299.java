package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen299 {
private MilkGen299() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & Rovastar - Shame Turns inTo Change.milk|M|frame", new P0());
m.put("Rozzor & Rovastar - Shame Turns inTo Change.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("bass_thresh");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("treb_thresh");
_s4 = ctx.slotFor("bass_on");
_s5 = ctx.slotFor("treb_on");
_s6 = ctx.slotFor("swapcolour");
_s7 = ctx.slotFor("red_aim");
_s8 = ctx.slotFor("green_aim");
_s9 = ctx.slotFor("blue_aim");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("blue");
_s13 = ctx.slotFor("GREEN");
_s14 = ctx.slotFor("wave_r");
_s15 = ctx.slotFor("wave_g");
_s16 = ctx.slotFor("BLUE");
_s17 = ctx.slotFor("wave_b");
_s18 = ctx.slotFor("slowtime");
_s19 = ctx.slotFor("time");
_s20 = ctx.slotFor("rot");
_s21 = ctx.slotFor("ying");
_s22 = ctx.slotFor("mid_on");
_s23 = ctx.slotFor("any_on");
_s24 = ctx.slotFor("yin");
_s25 = ctx.slotFor("ob_r");
_s26 = ctx.slotFor("ob_b");
_s27 = ctx.slotFor("ob_g");
_s28 = ctx.slotFor("mv_r");
_s29 = ctx.slotFor("mv_b");
_s30 = ctx.slotFor("mv_g");
_s31 = ctx.slotFor("ib_r");
_s32 = ctx.slotFor("ib_b");
_s33 = ctx.slotFor("ib_g");
_s34 = ctx.slotFor("bass");
_s35 = ctx.slotFor("q1");
_s36 = ctx.slotFor("yang");
_s37 = ctx.slotFor("dx");
_s38 = ctx.slotFor("dy");
_s39 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.4f))) * (0.85f))) + (1.4f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((ctx.values[_s2])) > ((ctx.values[_s3]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s2])) > ((ctx.values[_s3]))) ? 1f : 0f)))) * ((((((((ctx.values[_s3])) - (1.5f))) * (0.75f))) + (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((ctx.values[_s1])) > (1.8f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((ctx.values[_s3])) > (1.9f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s6])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s6])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.5f) : (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s6])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((ctx.values[_s7])) - ((ctx.values[_s10])))) * (((((((ctx.values[_s6])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.65f) : (0.45f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((ctx.values[_s8])) - ((ctx.values[_s11])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((((ctx.values[_s9])) - ((ctx.values[_s12])))) * (((((((ctx.values[_s6])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.45f) : (0.65f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s10])) + (((0.2f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.15f) * ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s11])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s18])) + (((EelRuntime.nz(((_t0 = (41.0f)) != 0f ? ((((ctx.values[_s19])) * (100.0f))) % _t0 : 0f))) ? 0f : 1f)))) + (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.1f) * (((float) Math.sin((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s21])) < (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((EelRuntime.nz(((_t1 = (3.0f)) != 0f ? ((((((ctx.values[_s4])) + ((ctx.values[_s22])))) + ((ctx.values[_s5])))) % _t1 : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s23])) != 0f ? ((((ctx.values[_s21])) + (((EelRuntime.nz(((_t2 = (3.0f)) != 0f ? ((((ctx.values[_s19])) * (10.0f))) % _t2 : 0f))) ? 0f : 1f)))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t3 = (2.0f)) != 0f ? ((ctx.values[_s21])) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((-(1.0f))) * (((float) Math.cos((ctx.values[_s21])))))) + ((Math.abs((((-(1.0f))) * (((float) Math.cos((ctx.values[_s21]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((float) Math.cos((ctx.values[_s21])))) + ((Math.abs(((float) Math.cos((ctx.values[_s21]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.abs(((float) Math.sin((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.7f) - (((0.2f) * (((float) Math.sin((((ctx.values[_s19])) * (0.683f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.9f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s19])) * (0.832f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((0.2f) + (((0.17f) * (((float) Math.sin((((ctx.values[_s19])) * (1.03f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.7f) + (((0.148f) * ((((ctx.values[_s31])) + ((ctx.values[_s32]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) - (((0.2f) * ((((ctx.values[_s31])) + ((ctx.values[_s32]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((0.6f) + (((0.19f) * ((((ctx.values[_s33])) + ((ctx.values[_s31]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((0.32f) + (((_t4 = (20.0f)) != 0f ? ((((ctx.values[_s34])) + ((((ctx.values[_s0])) * (2.0f))))) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (((ctx.values[_s24])) != 0f ? (((float) Math.sin((ctx.values[_s18])))) : (((((((ctx.values[_s24])) == ((ctx.values[_s36]))) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s37]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((ctx.values[_s24])) != 0f ? (((0.01f) * (((float) Math.cos((ctx.values[_s18])))))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((EelRuntime.nz((ctx.values[_s24]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (ctx.values[_s23]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("cx");
_s4 = ctx.slotFor("rad");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (((_t0 = (5.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s1])) * (1.1f))) - ((ctx.values[_s0])))))) / _t0 : 0f)) : (((_t1 = (15.0f)) != 0f ? (((float) Math.log10(Math.max(1e-12f, ((_t2 = ((ctx.values[_s0]))) != 0f ? (1.0f) / _t2 : 0f))))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.75f) * (((float) Math.sin((((ctx.values[_s4])) + ((ctx.values[_s1]))))))))))));
}
}
}
