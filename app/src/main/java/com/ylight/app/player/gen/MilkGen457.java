package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen457 {
private MilkGen457() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/yin - 191 - Temporal singularities.milk|M|init", new P0());
m.put("affected/yin - 191 - Temporal singularities.milk|M|frame", new P1());
m.put("affected/yin - 191 - Temporal singularities.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("flip");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-(1.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("decay");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("mid_att");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("prevVol");
_s6 = ctx.slotFor("vol");
_s7 = ctx.slotFor("avgBass");
_s8 = ctx.slotFor("prevAvgBass");
_s9 = ctx.slotFor("bass");
_s10 = ctx.slotFor("AvgBass");
_s11 = ctx.slotFor("q4");
_s12 = ctx.slotFor("sure");
_s13 = ctx.slotFor("interval");
_s14 = ctx.slotFor("lastbeat");
_s15 = ctx.slotFor("frame");
_s16 = ctx.slotFor("FPS");
_s17 = ctx.slotFor("pbass");
_s18 = ctx.slotFor("dbass");
_s19 = ctx.slotFor("maxdbass");
_s20 = ctx.slotFor("beat");
_s21 = ctx.slotFor("cheat");
_s22 = ctx.slotFor("lastFlip");
_s23 = ctx.slotFor("flip");
_s24 = ctx.slotFor("wave_mystery");
_s25 = ctx.slotFor("lastBeat");
_s26 = ctx.slotFor("ob_size");
_s27 = ctx.slotFor("time");
_s28 = ctx.slotFor("f");
_s29 = ctx.slotFor("ob_r");
_s30 = ctx.slotFor("ob_g");
_s31 = ctx.slotFor("ob_b");
_s32 = ctx.slotFor("wave_g");
_s33 = ctx.slotFor("wave_b");
_s34 = ctx.slotFor("q1");
_s35 = ctx.slotFor("amt");
_s36 = ctx.slotFor("q2");
_s37 = ctx.slotFor("q3");
_s38 = ctx.slotFor("BPM");
_s39 = ctx.slotFor("pctg");
_s40 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
float _t8;
float _t9;
float _t10;
float _t11;
float _t12;
float _t13;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t0 = (3.0f)) != 0f ? (((0.75f) * ((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))))) / _t0 : 0f)) + (((0.25f) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((((ctx.values[_s9])) - ((ctx.values[_s10])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((((((ctx.values[_s7])) * (1.001f))) - (((0.999f) * ((ctx.values[_s8]))))), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.min((ctx.values[_s11]), 0.006f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s12])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.6f) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s13])) == (0.0f)) ? 1f : 0f)) != 0f ? (40.0f) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s14])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s15])) - ((ctx.values[_s16])))) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t1 = ((ctx.values[_s16]))) != 0f ? ((((ctx.values[_s9])) - ((ctx.values[_s17])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s18])) > (((0.6f) * ((ctx.values[_s19]))))) ? 1f : 0f)) * (((((((ctx.values[_s15])) - ((ctx.values[_s14])))) > (((_t2 = (3.0f)) != 0f ? ((ctx.values[_s16])) / _t2 : 0f))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s20])) * (((((Math.abs((((ctx.values[_s15])) - ((((ctx.values[_s13])) + ((ctx.values[_s14])))))))) < (((_t3 = (5.0f)) != 0f ? ((ctx.values[_s16])) / _t3 : 0f))) ? 1f : 0f)))) != 0f ? ((Math.min(((0.095f) + ((ctx.values[_s12]))), 1.0f))) : ((((((ctx.values[_s20])) * ((((ctx.values[_s12])) - (0.095f))))) + (((((((1.0f) - ((ctx.values[_s20])))) * ((ctx.values[_s12])))) * (0.9996f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.max(0.5f, (ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((((ctx.values[_s15])) > ((((((ctx.values[_s14])) + ((ctx.values[_s13])))) + (((float) (int) (((_t4 = (10.0f)) != 0f ? ((ctx.values[_s16])) / _t4 : 0f))))))) ? 1f : 0f)) * (((((ctx.values[_s12])) > (0.91f)) ? 1f : 0f)))) != 0f ? (1.0f) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s21])) != 0f ? (1.0f) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s21])) != 0f ? (((0.95f) * ((ctx.values[_s12])))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max((((ctx.values[_s19])) * (0.999f)), (ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max(0.012f, (ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.min(0.02f, (ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s20])) != 0f ? ((((ctx.values[_s15])) - ((ctx.values[_s14])))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s20])) != 0f ? ((((ctx.values[_s15])) - ((((ctx.values[_s21])) * (((float) (int) (((_t5 = (10.0f)) != 0f ? ((ctx.values[_s16])) / _t5 : 0f)))))))) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((((((_t6 = ((ctx.values[_s7]))) != 0f ? ((ctx.values[_s9])) / _t6 : 0f)) > (2.0f)) ? 1f : 0f)) * (((((((ctx.values[_s15])) - ((ctx.values[_s22])))) > (100.0f)) ? 1f : 0f)))) * ((ctx.values[_s20])))) != 0f ? ((ctx.values[_s15])) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s15])) == ((ctx.values[_s22]))) ? 1f : 0f)) != 0f ? ((((Math.abs((ctx.values[_s23])))) - (1.0f))) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t7 = ((ctx.values[_s16]))) != 0f ? (((((((((((ctx.values[_s15])) - ((ctx.values[_s25])))) < (((_t8 = (8.0f)) != 0f ? ((ctx.values[_s16])) / _t8 : 0f))) ? 1f : 0f)) * (0.08f))) * ((((ctx.values[_s15])) - ((ctx.values[_s25])))))) / _t7 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (Math.abs(((float) Math.cos(((((((_t9 = (8.0f)) != 0f ? ((ctx.values[_s27])) / _t9 : 0f)) + (0.54f))) + (((float) Math.sin(((((_t10 = (3.0f)) != 0f ? ((ctx.values[_s27])) / _t10 : 0f)) + (1.075f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((1.0f) * ((ctx.values[_s28])))) + (((1.0f) * (((1.0f) - ((ctx.values[_s28]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((0.3f) * ((ctx.values[_s28])))) + (((1.0f) * (((1.0f) - ((ctx.values[_s28]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((0.3f) * ((ctx.values[_s28])))) + (((0.3f) * (((1.0f) - ((ctx.values[_s28]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((_t11 = ((ctx.values[_s13]))) != 0f ? ((((ctx.values[_s15])) - ((ctx.values[_s14])))) / _t11 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((ctx.values[_s28])) > (0.8f)) ? 1f : 0f)) * (((((ctx.values[_s28])) < (1.0f)) ? 1f : 0f)))) * ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (Math.max(0.0f, (ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (Math.min((ctx.values[_s28]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((0.4f) + (((0.6f) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((0.4f) + (((0.6f) * (((1.0f) - ((ctx.values[_s28]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((_t12 = (2.0f)) != 0f ? (((3.1416f) * ((((ctx.values[_s24])) + (1.0f))))) / _t12 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.25f) * (((float) Math.cos((((ctx.values[_s27])) + ((((Math.abs(((((2.0f) * (((float) Math.sin((((((ctx.values[_s27])) * (2.0f))) + (2.311f))))))) * ((((ctx.values[_s6])) - ((ctx.values[_s35])))))))) * (((float) Math.sin((((((ctx.values[_s27])) * (7.45f))) + (0.876f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (-((ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s35])) + (((0.05f) * ((((ctx.values[_s6])) - ((ctx.values[_s35]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((ctx.values[_s38])) + (((0.01f) * (((((_t13 = ((ctx.values[_s13]))) != 0f ? (((60.0f) * ((ctx.values[_s16])))) / _t13 : 0f)) - ((ctx.values[_s38]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((((0.0f) * ((ctx.values[_s39])))) + (((1.0f) * ((ctx.values[_s38]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("ttan1");
_s6 = ctx.slotFor("ttan2");
_s7 = ctx.slotFor("IsLeftYtonosY");
_s8 = ctx.slotFor("dist");
_s9 = ctx.slotFor("totX");
_s10 = ctx.slotFor("totY");
_s11 = ctx.slotFor("dx");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("prevRot");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((((ctx.values[_s1])) - (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((float) Math.tan((((ctx.values[_s2])) + (1.5708f))))) * ((((ctx.values[_s0])) - ((ctx.values[_s3])))))) - ((ctx.values[_s1])))) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.tan((((ctx.values[_s2])) + (1.5708f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s5])) * ((EelRuntime.sgn(((3.1416f) - ((ctx.values[_s2])))))))) > (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s6])) * ((ctx.values[_s6])))) + (1.0f))))))) != 0f ? ((Math.abs((ctx.values[_s5])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t1 = (((0.5f) - ((ctx.values[_s4]))))) != 0f ? (((((((0.5f) * (((float) Math.cos((ctx.values[_s2])))))) * ((EelRuntime.sgn((((ctx.values[_s7])) - (0.5f))))))) * ((EelRuntime.sqr((ctx.values[_s8])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t2 = (((0.5f) - ((ctx.values[_s4]))))) != 0f ? ((((((((-(0.5f))) * (((float) Math.sin((ctx.values[_s2])))))) * ((EelRuntime.sgn((((ctx.values[_s7])) - (0.5f))))))) * ((EelRuntime.sqr((ctx.values[_s8])))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((1.0f) - (((_t3 = ((Math.abs(((0.5f) - ((ctx.values[_s4]))))))) != 0f ? (((((25.0f) * ((ctx.values[_s14])))) * (((float) Math.sqrt(Math.max(0f, ((float) Math.pow(((0.5f) - ((ctx.values[_s8]))), 3.0f)))))))) / _t3 : 0f))))));
}
}
}
