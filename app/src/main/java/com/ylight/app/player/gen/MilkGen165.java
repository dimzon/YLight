package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen165 {
private MilkGen165() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Hexcollie - Personal Mashup3 [Flexi's portal mix].milk|M|init", new P0());
m.put("Hexcollie - Personal Mashup3 [Flexi's portal mix].milk|M|frame", new P1());
m.put("Hexcollie - Personal Mashup3 [Flexi's portal mix].milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dle");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("le");
_s4 = ctx.slotFor("th");
_s5 = ctx.slotFor("pulse");
_s6 = ctx.slotFor("pulsefreq");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("lastpulse");
_s9 = ctx.slotFor("beatfreq");
_s10 = ctx.slotFor("lastbeat");
_s11 = ctx.slotFor("bt");
_s12 = ctx.slotFor("hccp");
_s13 = ctx.slotFor("btblock");
_s14 = ctx.slotFor("beat");
_s15 = ctx.slotFor("thccl");
_s16 = ctx.slotFor("q1");
_s17 = ctx.slotFor("leccl");
_s18 = ctx.slotFor("q2");
_s19 = ctx.slotFor("dle");
_s20 = ctx.slotFor("bccl");
_s21 = ctx.slotFor("wave_r");
_s22 = ctx.slotFor("wave_g");
_s23 = ctx.slotFor("wave_b");
_s24 = ctx.slotFor("ib_r");
_s25 = ctx.slotFor("ib_g");
_s26 = ctx.slotFor("ib_b");
_s27 = ctx.slotFor("mv_r");
_s28 = ctx.slotFor("mv_g");
_s29 = ctx.slotFor("mv_b");
_s30 = ctx.slotFor("mv_a");
_s31 = ctx.slotFor("echo_alpha");
_s32 = ctx.slotFor("eo");
_s33 = ctx.slotFor("q3");
_s34 = ctx.slotFor("q4");
_s35 = ctx.slotFor("echo_orient");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((1.4f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s1])))))) + (((0.5f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s5])) != 0f ? (((((0.8f) * ((ctx.values[_s6])))) + (((0.2f) * ((((ctx.values[_s7])) - ((ctx.values[_s8])))))))) : ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s7])) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t0 = (((((0.5f) * ((ctx.values[_s9])))) + (((0.5f) * ((ctx.values[_s6]))))))) != 0f ? ((((ctx.values[_s7])) - ((ctx.values[_s10])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((_t1 = ((((ctx.values[_s11])) + (0.2f)))) != 0f ? (0.03f) / _t1 : 0f)) + (((0.5f) * (((((EelRuntime.nz(((((ctx.values[_s11])) > (0.8f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s11])) < (1.2f)) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (((((float) Math.pow(((float) Math.sin((((((ctx.values[_s11])) - (1.0f))) * (7.854f)))), 4.0f))) - (1.0f))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((EelRuntime.nz(((((ctx.values[_s3])) > ((((ctx.values[_s4])) + ((ctx.values[_s12]))))) ? 1f : 0f)) && EelRuntime.nz((ctx.values[_s13]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((1.0f) - (((((ctx.values[_s3])) > ((((ctx.values[_s4])) + ((ctx.values[_s12]))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s14])) != 0f ? ((ctx.values[_s7])) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s14])) != 0f ? (((((0.8f) * ((ctx.values[_s9])))) + (((0.2f) * ((((ctx.values[_s7])) - ((ctx.values[_s10])))))))) : ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s3])) + (((_t2 = ((((ctx.values[_s3])) + (10.0f)))) != 0f ? (114.0f) / _t2 : 0f)))) - (7.407f))) : ((((((ctx.values[_s4])) + (((_t3 = ((((ctx.values[_s4])) - (12.0f)))) != 0f ? ((((ctx.values[_s4])) * (0.07f))) / _t3 : 0f)))) + (((((((((ctx.values[_s4])) < (2.7f)) ? 1f : 0f)) * (0.1f))) * (((2.7f) - ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (6.0f)) ? 1f : 0f)) != 0f ? (6.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((((ctx.values[_s4])) - (2.5144f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s15])) + (((0.2f) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((((ctx.values[_s19])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s14])) != 0f ? ((-((ctx.values[_s19])))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((0.1f) + (((0.8f) * ((EelRuntime.sqr(((float) Math.sin(((0.011f) * ((ctx.values[_s15])))))))))))) + (((0.1f) * (((float) Math.sin((((ctx.values[_s17])) * (0.061f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((0.1f) + (((0.8f) * ((EelRuntime.sqr(((float) Math.sin(((0.013f) * ((ctx.values[_s15])))))))))))) + (((0.1f) * (((float) Math.cos((((ctx.values[_s17])) * (0.067f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((0.1f) + (((0.8f) * ((EelRuntime.sqr(((float) Math.cos(((0.017f) * ((ctx.values[_s15])))))))))))) + (((0.1f) * (((float) Math.sin((((ctx.values[_s17])) * (0.065f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + (((0.1f) * (((float) Math.sin(((((1.3f) * ((ctx.values[_s7])))) + (((0.012f) * ((ctx.values[_s17]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + (((0.1f) * (((float) Math.sin(((((1.7f) * ((ctx.values[_s7])))) + (((0.019f) * ((ctx.values[_s17]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + (((0.1f) * (((float) Math.sin(((((1.9f) * ((ctx.values[_s7])))) + (((0.017f) * ((ctx.values[_s17]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.5f) * ((((ctx.values[_s24])) + ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.5f) * ((((ctx.values[_s25])) + ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.5f) * ((((ctx.values[_s26])) + ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((0.5f) * ((EelRuntime.sqr(((float) Math.sin(((((0.01f) * ((ctx.values[_s17])))) + ((ctx.values[_s20]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((0.5f) + (((0.2f) * (((float) Math.cos(((((0.07f) * ((ctx.values[_s17])))) + (((0.02f) * ((ctx.values[_s15]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((EelRuntime.nz((((((_t4 = (3.0f)) != 0f ? ((ctx.values[_s20])) % _t4 : 0f)) == (0.0f)) ? 1f : 0f)) && EelRuntime.nz((ctx.values[_s14]))) ? 1f : 0f)) != 0f ? ((EelRuntime.rand(ctx, 4.0f))) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((((ctx.values[_s32])) == (2.0f)) ? 1f : 0f)) + (((((ctx.values[_s32])) == (1.0f)) ? 1f : 0f)))) * ((((((_t5 = (2.0f)) != 0f ? ((ctx.values[_s20])) % _t5 : 0f)) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((((ctx.values[_s32])) == (0.0f)) ? 1f : 0f)) + (((((ctx.values[_s32])) == (3.0f)) ? 1f : 0f)))) * ((((((_t6 = (2.0f)) != 0f ? ((ctx.values[_s20])) % _t6 : 0f)) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s32]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("dqv");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("rot");
_s7 = ctx.slotFor("q3");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("q4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (0.5f)) ? 1f : 0f)) - (((((ctx.values[_s1])) > (0.5f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin(((((((float) Math.sin((((((ctx.values[_s3])) * (((13.0f) + (((5.0f) * (((float) Math.sin(((0.01f) * ((ctx.values[_s4])))))))))))) + (((0.06f) * ((ctx.values[_s4])))))))) * ((ctx.values[_s5])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((1.0f) + ((((((((ctx.values[_s7])) != 0f ? ((ctx.values[_s2])) : (1.0f))) * (0.1f))) * (((float) Math.sin(((((7.0f) * ((ctx.values[_s8])))) + (((0.03f) * ((ctx.values[_s4]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s10])) != 0f ? (((((((ctx.values[_s3])) < (((0.8f) * ((EelRuntime.sqr(((float) Math.sin(((0.016f) * ((ctx.values[_s4]))))))))))) ? 1f : 0f)) != 0f ? (((0.75f) + (((0.4f) * (((float) Math.cos(((0.021f) * ((ctx.values[_s4])))))))))) : ((ctx.values[_s9])))) : ((ctx.values[_s9]))))));
}
}
}
