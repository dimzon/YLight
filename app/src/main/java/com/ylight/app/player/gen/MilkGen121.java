package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen121 {
private MilkGen121() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Fvese - Zoom Effects (Remix 3).milk|M|frame", new P0());
m.put("Fvese - Zoom Effects (Remix 3).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("vol");
_s9 = ctx.slotFor("bass_eff");
_s10 = ctx.slotFor("bass_thresh");
_s11 = ctx.slotFor("dx");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("q3");
_s14 = ctx.slotFor("x");
_s15 = ctx.slotFor("xpos");
_s16 = ctx.slotFor("q1");
_s17 = ctx.slotFor("q2");
_s18 = ctx.slotFor("dx_r");
_s19 = ctx.slotFor("y");
_s20 = ctx.slotFor("ypos");
_s21 = ctx.slotFor("dy_r");
_s22 = ctx.slotFor("rot");
_s23 = ctx.slotFor("mytime");
_s24 = ctx.slotFor("rad");
_s25 = ctx.slotFor("q4");
_s26 = ctx.slotFor("q5");
_s27 = ctx.slotFor("q6");
_s28 = ctx.slotFor("wave_x");
_s29 = ctx.slotFor("wave_y");
_s30 = ctx.slotFor("ib_r");
_s31 = ctx.slotFor("ib_b");
_s32 = ctx.slotFor("ib_g");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s1])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s1])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.931f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.15f) * ((((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((((Math.max((ctx.values[_s5]), (ctx.values[_s4])))) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((ctx.values[_s4])) > ((ctx.values[_s10]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s4])) > ((ctx.values[_s10]))) ? 1f : 0f)))) * ((((((((ctx.values[_s10])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.005f) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.005f) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s13])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s14])) > ((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s11])) * ((ctx.values[_s16])))) - ((ctx.values[_s15])))) : ((((((ctx.values[_s11])) + ((ctx.values[_s17])))) - ((ctx.values[_s15])))))) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s13])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s19])) > ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s12])) * ((ctx.values[_s16])))) - ((ctx.values[_s20])))) : ((((((ctx.values[_s12])) + ((ctx.values[_s17])))) - ((ctx.values[_s20])))))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + (((0.05f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.479f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.7f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t0 = ((ctx.values[_s8]))) != 0f ? (0.5f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t1 = ((ctx.values[_s8]))) != 0f ? (0.5f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s23])))) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.cos((((((ctx.values[_s1])) * ((ctx.values[_s23])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((Math.abs((((ctx.values[_s24])) - (0.5f))))) * ((((ctx.values[_s17])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((float) Math.sin((((((ctx.values[_s1])) * (0.7f))) * (0.5f))))) + ((((ctx.values[_s18])) * ((ctx.values[_s21])))))) + ((((ctx.values[_s11])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((float) Math.sin((((((ctx.values[_s1])) * (0.7f))) * (0.2f))))) + ((((ctx.values[_s18])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((0.1f) * (((float) Math.atan((Math.abs((((-((ctx.values[_s24])))) + (0.5f))))))))) * ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.5f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s1])) + (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.5f) + (((0.1f) * (((float) Math.cos((((ctx.values[_s1])) + (((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s13])) + ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s17])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s16])) + ((ctx.values[_s13]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("q4");
_s6 = ctx.slotFor("xpos");
_s7 = ctx.slotFor("q5");
_s8 = ctx.slotFor("q6");
_s9 = ctx.slotFor("ypos");
_s10 = ctx.slotFor("zoom");
_s11 = ctx.slotFor("rad");
_s12 = ctx.slotFor("dx_r");
_s13 = ctx.slotFor("dy_r");
_s14 = ctx.slotFor("time");
_s15 = ctx.slotFor("dx");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * ((ctx.values[_s1])))) : (((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * (((1.0f) - ((ctx.values[_s1])))))) : (((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * ((ctx.values[_s4])))) : (((0.9f) * (((1.0f) - ((ctx.values[_s4])))))))))))) + (((((((ctx.values[_s5])) < (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * ((ctx.values[_s6])))) : (((((((ctx.values[_s7])) == (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * (((1.0f) - ((ctx.values[_s6])))))) : (((((((ctx.values[_s8])) > (0.0f)) ? 1f : 0f)) != 0f ? (((0.3f) * ((ctx.values[_s9])))) : (((0.3f) * (((1.0f) - ((ctx.values[_s9])))))))))))))) + (0.7f))) - (((0.03f) * ((Math.min((((ctx.values[_s8])) + ((ctx.values[_s3]))), 0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.01f) * (((float) Math.atan(((((_t0 = (0.1f)) != 0f ? ((ctx.values[_s11])) / _t0 : 0f)) * (((float) Math.sin((((((((ctx.values[_s12])) * ((ctx.values[_s13])))) * (20.0f))) + ((((ctx.values[_s14])) * (5.0f)))))))))))))));
}
}
}
