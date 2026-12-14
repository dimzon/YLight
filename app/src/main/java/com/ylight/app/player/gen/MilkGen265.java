package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen265 {
private MilkGen265() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Altars Of Harlequin's Madness (Dark Disorder Mix).milk|M|init", new P0());
m.put("Rovastar - Altars Of Harlequin's Madness (Dark Disorder Mix).milk|M|frame", new P1());
m.put("Rovastar - Altars Of Harlequin's Madness (Dark Disorder Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q8");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oldq8");
_s1 = ctx.slotFor("fps");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("q8");
_s9 = ctx.slotFor("ob_r");
_s10 = ctx.slotFor("ob_g");
_s11 = ctx.slotFor("ob_b");
_s12 = ctx.slotFor("warp");
_s13 = ctx.slotFor("ib_size");
_s14 = ctx.slotFor("ib_r");
_s15 = ctx.slotFor("ib_g");
_s16 = ctx.slotFor("ib_b");
_s17 = ctx.slotFor("volume");
_s18 = ctx.slotFor("beatrate");
_s19 = ctx.slotFor("lastbeat");
_s20 = ctx.slotFor("time");
_s21 = ctx.slotFor("meanbass_att");
_s22 = ctx.slotFor("peakbass_att");
_s23 = ctx.slotFor("beat");
_s24 = ctx.slotFor("mybeat");
_s25 = ctx.slotFor("mybeat2");
_s26 = ctx.slotFor("oldq7");
_s27 = ctx.slotFor("q7");
_s28 = ctx.slotFor("oldq6");
_s29 = ctx.slotFor("q6");
_s30 = ctx.slotFor("oldq5");
_s31 = ctx.slotFor("q5");
_s32 = ctx.slotFor("oldq4");
_s33 = ctx.slotFor("q4");
_s34 = ctx.slotFor("Flag");
_s35 = ctx.slotFor("flag");
_s36 = ctx.slotFor("oldflag");
_s37 = ctx.slotFor("Ratio");
_s38 = ctx.slotFor("OldRatio");
_s39 = ctx.slotFor("ratio");
_s40 = ctx.slotFor("oldq3");
_s41 = ctx.slotFor("q3");
_s42 = ctx.slotFor("oldq2");
_s43 = ctx.slotFor("q2");
_s44 = ctx.slotFor("solarize");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s0])) + (((0.001f) * (((_t0 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.2f) * ((ctx.values[_s4])))))) + (((0.2f) * ((ctx.values[_s5])))))) + (((0.2f) * ((ctx.values[_s6])))))) + (((0.2f) * ((ctx.values[_s7]))))), 6.0f))) / _t0 : 0f)))))) + (((_t1 = ((ctx.values[_s1]))) != 0f ? (0.1f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.3f) - (((0.3f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s8])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s8])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.6f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s8])) * (2.924f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.35f) - (((0.3f) * (((float) Math.cos((((ctx.values[_s8])) * (0.816f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s8])) * (3.034f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s8])) * (2.547f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s8])) * (1.431f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.15f) * ((((((((ctx.values[_s3])) + ((ctx.values[_s2])))) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s17])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s20])) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.1f) * ((((((ctx.values[_s21])) * (9.0f))) + ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s3])) > ((ctx.values[_s22]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s3])) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s17])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s22])) - ((ctx.values[_s3])))) < (((0.05f) * ((ctx.values[_s22]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s20])) - ((ctx.values[_s19])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s18])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (Math.max((((ctx.values[_s23])) != 0f ? (((((((((ctx.values[_s20])) - ((ctx.values[_s19])))) < (((2.0f) * ((ctx.values[_s18]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s18])) * (9.0f))) + ((ctx.values[_s20])))) - ((ctx.values[_s19])))))) : ((ctx.values[_s18])))) : ((ctx.values[_s18]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s23])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s20])) - ((ctx.values[_s19])))) > (((2.0f) * ((ctx.values[_s18]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s22])) * (0.95f))) : ((((ctx.values[_s22])) * (0.995f))))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s20])) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s23])) != 0f ? ((((ctx.values[_s24])) + (1.0f))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((ctx.values[_s24])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s24])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? (((0.001f) + (((1.0E-4f) * ((EelRuntime.rand(ctx, 40.0f))))))) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? (((0.001f) + (((1.0E-4f) * ((EelRuntime.rand(ctx, 40.0f))))))) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s29]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? (((0.001f) + (((1.0E-4f) * ((EelRuntime.rand(ctx, 40.0f))))))) : ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? (((0.001f) + (((1.0E-4f) * ((EelRuntime.rand(ctx, 40.0f))))))) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s33]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", 0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (ctx.values[_s37]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? ((((ctx.values[_s35])) != 0f ? ((ctx.values[_s39])) : (((0.75f) * ((ctx.values[_s39])))))) : ((ctx.values[_s40]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (ctx.values[_s41]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (((((ctx.values[_s23])) * ((ctx.values[_s25])))) != 0f ? ((((ctx.values[_s35])) != 0f ? (((0.75f) * ((ctx.values[_s39])))) : ((ctx.values[_s39])))) : ((ctx.values[_s42]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s43]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (ctx.values[_s23]))));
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
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("box");
_s5 = ctx.slotFor("q8");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("q4");
_s10 = ctx.slotFor("q3");
_s11 = ctx.slotFor("q5");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("q6");
_s15 = ctx.slotFor("q7");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((0.7f) * (((float) Math.sqrt(Math.max(0f, 2.0f)))))) - ((ctx.values[_s0])))) + (((_t0 = (2.0f)) != 0f ? (((0.8f) * ((Math.abs((((((ctx.values[_s1])) * (3.0f))) - (((0.4f) * (((float) Math.sin((ctx.values[_s2])))))))))))) % _t0 : 0f)))) + (((_t1 = (2.0f)) != 0f ? (((0.8f) * ((Math.abs((((((ctx.values[_s3])) * (3.0f))) + (((0.4f) * (((float) Math.sin((ctx.values[_s2])))))))))))) % _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((8.3f) + (((((float) Math.sin((((ctx.values[_s1])) + (((0.137f) * ((ctx.values[_s5])))))))) - (((float) Math.cos((((ctx.values[_s3])) + (((0.213f) * ((ctx.values[_s5]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) * (0.1f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? (((((0.1f) * ((ctx.values[_s0])))) + (((float) Math.sin(((0.385f) * ((ctx.values[_s5])))))))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : ((((((ctx.values[_s9])) * (((float) Math.sin((((((ctx.values[_s3])) - (0.5f))) * ((ctx.values[_s10])))))))) + ((((ctx.values[_s11])) * (((float) Math.sin((((((ctx.values[_s3])) - (0.5f))) * ((ctx.values[_s12]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s13])) : ((((((ctx.values[_s14])) * (((float) Math.cos((((((ctx.values[_s1])) - (0.5f))) * ((ctx.values[_s12])))))))) + ((((ctx.values[_s15])) * (((float) Math.cos((((((ctx.values[_s1])) - (0.5f))) * ((ctx.values[_s10]))))))))))))));
}
}
}
