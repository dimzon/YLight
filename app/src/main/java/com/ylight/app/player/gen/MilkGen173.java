package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen173 {
private MilkGen173() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - What Is.milk|M|frame", new P0());
m.put("Idiot - What Is.milk|M|pixel", new P1());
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
private int _s41;
private int _s42;
private int _s43;
private int _s44;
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
_s11 = ctx.slotFor("react");
_s12 = ctx.slotFor("treb_effect");
_s13 = ctx.slotFor("Bass");
_s14 = ctx.slotFor("bass_Att");
_s15 = ctx.slotFor("bass_effect");
_s16 = ctx.slotFor("mid");
_s17 = ctx.slotFor("mid_effect");
_s18 = ctx.slotFor("vol_effect");
_s19 = ctx.slotFor("normal");
_s20 = ctx.slotFor("more");
_s21 = ctx.slotFor("less");
_s22 = ctx.slotFor("bass");
_s23 = ctx.slotFor("new_bass");
_s24 = ctx.slotFor("treb_Effect");
_s25 = ctx.slotFor("new_treb");
_s26 = ctx.slotFor("mid_Att");
_s27 = ctx.slotFor("new_mid");
_s28 = ctx.slotFor("new_vol");
_s29 = ctx.slotFor("change");
_s30 = ctx.slotFor("q1");
_s31 = ctx.slotFor("q2");
_s32 = ctx.slotFor("q3");
_s33 = ctx.slotFor("q4");
_s34 = ctx.slotFor("q5");
_s35 = ctx.slotFor("q6");
_s36 = ctx.slotFor("q7");
_s37 = ctx.slotFor("q8");
_s38 = ctx.slotFor("wave_R");
_s39 = ctx.slotFor("wave_b");
_s40 = ctx.slotFor("wave_g");
_s41 = ctx.slotFor("wave_G");
_s42 = ctx.slotFor("wavE_myster");
_s43 = ctx.slotFor("Q3");
_s44 = ctx.slotFor("wave_myster");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s4]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s4]))) ? 1f : 0f)))) * ((((((((ctx.values[_s4])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)))) * ((((((((ctx.values[_s6])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s2])) > ((ctx.values[_s7]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s8])) > ((ctx.values[_s7]))) ? 1f : 0f)))) * ((((((((ctx.values[_s7])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s4])) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.max((Math.max((ctx.values[_s10]), (ctx.values[_s1]))), (ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.max((Math.max((ctx.values[_s13]), (ctx.values[_s14]))), (ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.max((Math.max((ctx.values[_s16]), (ctx.values[_s2]))), (ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s15])) + ((ctx.values[_s12])))) + ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 7.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s13])) > ((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s22])) & (int) ((ctx.values[_s0]))))) : ((((ctx.values[_s15])) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s10])) > ((ctx.values[_s12]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s10])) & (int) ((ctx.values[_s5]))))) : ((((ctx.values[_s24])) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s16])) > ((ctx.values[_s17]))) ? 1f : 0f)) != 0f ? (((float) ((int) ((ctx.values[_s16])) & (int) ((ctx.values[_s26]))))) : ((((ctx.values[_s17])) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((ctx.values[_s23])) + ((ctx.values[_s25])))) + ((ctx.values[_s27])))) + (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((EelRuntime.nz(1.0f)) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((ctx.values[_s31])) > ((ctx.values[_s32]))) ? 1f : 0f)) != 0f ? (((((ctx.values[_s30])) > ((ctx.values[_s32]))) ? 1f : 0f)) : ((-(((((ctx.values[_s30])) > ((ctx.values[_s32]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((((((ctx.values[_s30])) > ((ctx.values[_s32]))) ? 1f : 0f)) != 0f ? (((((ctx.values[_s31])) > ((ctx.values[_s33]))) ? 1f : 0f)) : ((-(((((ctx.values[_s31])) > ((ctx.values[_s32]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((((ctx.values[_s34])) > ((ctx.values[_s35]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s34])) : ((-((ctx.values[_s35]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s35])) > ((ctx.values[_s36]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s35])) : ((-((ctx.values[_s36]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((0.5f) * (((float) Math.sin(((((ctx.values[_s30])) > ((ctx.values[_s31]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((1.0f) * (((float) Math.sin(((((ctx.values[_s32])) > ((ctx.values[_s31]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s40])) * (0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (((ctx.values[_s42])) - (((0.2f) * (((float) Math.sin(((((ctx.values[_s43])) > ((ctx.values[_s34]))) ? 1f : 0f))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("no_effect");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("q4");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("q6");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("raD");
_s13 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (5.0f)) ? 1f : 0f)) != 0f ? ((((((((((((ctx.values[_s1])) * (0f))) - ((((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s2])) + ((((-((ctx.values[_s2])))) * ((ctx.values[_s3])))))))))) * ((ctx.values[_s4])))) * (0f))))) - ((((((ctx.values[_s5])) * (0.05f))) * (((float) Math.sin((ctx.values[_s6])))))))) - ((((((ctx.values[_s7])) * (0.05f))) * (((float) Math.sin((((((ctx.values[_s8])) - ((ctx.values[_s5])))) + ((((ctx.values[_s7])) * ((ctx.values[_s4])))))))))))) - ((((ctx.values[_s1])) * (((float) Math.sin(((((ctx.values[_s9])) == ((ctx.values[_s10]))) ? 1f : 0f)))))))) : (((0.1f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s0])) > (5.0f)) ? 1f : 0f)) != 0f ? ((((((((ctx.values[_s11])) + ((((((ctx.values[_s12])) * (0.03f))) * (((float) Math.sin((((ctx.values[_s10])) + ((ctx.values[_s13])))))))))) - ((((((ctx.values[_s5])) * (0.05f))) * (((float) Math.sin((((ctx.values[_s6])) + ((ctx.values[_s8])))))))))) + ((((((((ctx.values[_s7])) * (0.1f))) * (0.25f))) * (((float) Math.sin((((ctx.values[_s13])) - ((ctx.values[_s3])))))))))) : (((1.0f) + (((0.1f) * (((float) Math.sin((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s9])) - ((((ctx.values[_s3])) * (((float) Math.sin(((((ctx.values[_s9])) > ((ctx.values[_s10]))) ? 1f : 0f))))))))));
}
}
}
