package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen172 {
private MilkGen172() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - Tentacle Dreams.milk|M|frame", new P0());
m.put("Idiot - Tentacle Dreams.milk|M|pixel", new P1());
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
private int _s40;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("treb_Att");
_s2 = ctx.slotFor("mid_att");
_s3 = ctx.slotFor("vol_att");
_s4 = ctx.slotFor("bass_thresh");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("treb_thresh");
_s7 = ctx.slotFor("mid_thresh");
_s8 = ctx.slotFor("mid_mid_att");
_s9 = ctx.slotFor("vol_thresh");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("treb_effect");
_s12 = ctx.slotFor("Bass");
_s13 = ctx.slotFor("bass_Att");
_s14 = ctx.slotFor("bass_effect");
_s15 = ctx.slotFor("mid");
_s16 = ctx.slotFor("mid_effect");
_s17 = ctx.slotFor("vol_effect");
_s18 = ctx.slotFor("vol");
_s19 = ctx.slotFor("react");
_s20 = ctx.slotFor("bass");
_s21 = ctx.slotFor("new_bass");
_s22 = ctx.slotFor("treb_Effect");
_s23 = ctx.slotFor("new_treb");
_s24 = ctx.slotFor("mid_Att");
_s25 = ctx.slotFor("new_mid");
_s26 = ctx.slotFor("new_vol");
_s27 = ctx.slotFor("change");
_s28 = ctx.slotFor("q1");
_s29 = ctx.slotFor("q2");
_s30 = ctx.slotFor("q3");
_s31 = ctx.slotFor("q4");
_s32 = ctx.slotFor("q5");
_s33 = ctx.slotFor("q6");
_s34 = ctx.slotFor("q7");
_s35 = ctx.slotFor("q8");
_s36 = ctx.slotFor("wave_r");
_s37 = ctx.slotFor("time");
_s38 = ctx.slotFor("wave_b");
_s39 = ctx.slotFor("wave_g");
_s40 = ctx.slotFor("wave_mystery");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s4]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s4]))) ? 1f : 0f)))) * ((((((((ctx.values[_s4])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)))) * ((((((((ctx.values[_s6])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s2])) > ((ctx.values[_s7]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s8])) > ((ctx.values[_s7]))) ? 1f : 0f)))) * ((((((((ctx.values[_s7])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s4])) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((Math.max((ctx.values[_s10]), (ctx.values[_s1]))), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.max((Math.max((ctx.values[_s12]), (ctx.values[_s13]))), (ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((Math.max((ctx.values[_s15]), (ctx.values[_s2]))), (ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s14])) + ((ctx.values[_s11])))) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s19])) > ((ctx.values[_s14]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s20])) & (int) ((ctx.values[_s0]))))) : ((((ctx.values[_s14])) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s19])) > ((ctx.values[_s11]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s10])) & (int) ((ctx.values[_s5]))))) : ((((ctx.values[_s22])) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s19])) > ((ctx.values[_s16]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s15])) & (int) ((ctx.values[_s24]))))) : ((((ctx.values[_s16])) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((((ctx.values[_s21])) + ((ctx.values[_s23])))) + ((ctx.values[_s25])))) + (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((EelRuntime.nz(1.0f)) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.4f) + (((0.3f) * (0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((0.3f) + (((0.6f) * (((float) Math.sin((((ctx.values[_s37])) + ((ctx.values[_s29]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s37])) - ((ctx.values[_s28]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (((ctx.values[_s40])) + (((0.2f) * (((float) Math.sin((((((ctx.values[_s37])) * (0.53f))) - ((ctx.values[_s30]))))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("q5");
_s2 = ctx.slotFor("Q3");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("q2");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("Q1");
_s10 = ctx.slotFor("Rad");
_s11 = ctx.slotFor("q6");
_s12 = ctx.slotFor("x");
_s13 = ctx.slotFor("dx");
_s14 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((0.3f) * (0f))) * ((ctx.values[_s0])))) * (((float) Math.sin(((0f) != 0f ? ((ctx.values[_s1])) : ((-((ctx.values[_s1])))))))))) * ((ctx.values[_s0])))) - (((0.2f) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0f) != 0f ? ((((ctx.values[_s4])) + (((0.5f) * (0f))))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0f) != 0f ? ((((ctx.values[_s5])) + (((0.5f) * (((float) Math.sin((((((((ctx.values[_s6])) - (((((0.3f) * ((ctx.values[_s0])))) * (((float) Math.cos((((ctx.values[_s7])) - (0.3f))))))))) - (0.2f))) - ((((ctx.values[_s0])) * (((float) Math.sin((ctx.values[_s1])))))))))))))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) - (((((((0.1f) * ((ctx.values[_s0])))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s10])))))) - (((0.02f) * (((float) Math.sin((((((ctx.values[_s11])) - ((ctx.values[_s12])))) + ((((ctx.values[_s6])) * (((float) Math.sin((ctx.values[_s7]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((((ctx.values[_s13])) * (0f))) * (((float) Math.sin((ctx.values[_s1])))))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - ((((((((ctx.values[_s14])) * (((float) Math.sin((((ctx.values[_s7])) + ((((ctx.values[_s0])) * (((float) Math.sin((ctx.values[_s9])))))))))))) * (((float) Math.sin((ctx.values[_s11])))))) * ((ctx.values[_s6]))))))));
}
}
}
