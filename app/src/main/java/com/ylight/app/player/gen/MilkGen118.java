package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen118 {
private MilkGen118() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Fvese - Rebirth.milk|M|frame", new P0());
m.put("Fvese - Rebirth.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_b");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_y");
_s4 = ctx.slotFor("ypos");
_s5 = ctx.slotFor("q3");
_s6 = ctx.slotFor("wave_x");
_s7 = ctx.slotFor("xpos");
_s8 = ctx.slotFor("bass");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("bass_eff");
_s11 = ctx.slotFor("bass_thresh");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("vol");
_s15 = ctx.slotFor("time");
_s16 = ctx.slotFor("dx");
_s17 = ctx.slotFor("dy");
_s18 = ctx.slotFor("q2");
_s19 = ctx.slotFor("dx_residual");
_s20 = ctx.slotFor("dy_residual");
_s21 = ctx.slotFor("rot");
_s22 = ctx.slotFor("mytime");
_s23 = ctx.slotFor("ob_size");
_s24 = ctx.slotFor("ib_a");
_s25 = ctx.slotFor("ib_r");
_s26 = ctx.slotFor("ib_b");
_s27 = ctx.slotFor("ib_g");
_s28 = ctx.slotFor("q1");
_s29 = ctx.slotFor("rad");
_s30 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((((ctx.values[_s4])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - ((((ctx.values[_s7])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((((Math.max((ctx.values[_s8]), (ctx.values[_s9])))) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((ctx.values[_s9])) > ((ctx.values[_s11]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s9])) > ((ctx.values[_s11]))) ? 1f : 0f)))) * ((((((((ctx.values[_s11])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s8])) + ((ctx.values[_s12])))) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.005f) + ((((ctx.values[_s5])) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s15])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s15]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.005f) + ((((ctx.values[_s5])) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s15])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s15]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s15])) * (7.0f))))))) + ((((((ctx.values[_s18])) - (((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s15])) * (9.0f))))))) + ((((((ctx.values[_s18])) - (((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s5])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s15])))))))) + (((0.4f) * (((float) Math.sin(((0.479f) * ((ctx.values[_s15]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s22])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((1.0f) - ((ctx.values[_s22])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t5 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.sin((((((ctx.values[_s15])) * ((ctx.values[_s22])))) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.sin((((((ctx.values[_s15])) * ((ctx.values[_s22])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((Math.abs((((ctx.values[_s29])) - (0.5f))))) * ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s5]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("xpos");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("mytime");
_s7 = ctx.slotFor("ypos");
_s8 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.05f) * ((ctx.values[_s1])))))) + (((0.05f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.01f) * (((float) Math.atan((((ctx.values[_s2])) + ((((ctx.values[_s3])) * (((float) Math.sin((((((((ctx.values[_s4])) * ((ctx.values[_s5])))) * (10.0f))) + ((((ctx.values[_s6])) * (5.0f)))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.01f) * (((float) Math.atan((((ctx.values[_s2])) + ((((ctx.values[_s3])) * (((float) Math.sin((((((((ctx.values[_s7])) * ((ctx.values[_s8])))) * (10.0f))) + ((((ctx.values[_s6])) * (5.0f)))))))))))))))));
}
}
}
