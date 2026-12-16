package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen170 {
private MilkGen170() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - Star Of Annon.milk|M|frame", new P0());
m.put("Idiot - Star Of Annon.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("treb_att");
_s1 = ctx.slotFor("mid_att");
_s2 = ctx.slotFor("vol");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("vol_att");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("Bass_att");
_s9 = ctx.slotFor("new_bass");
_s10 = ctx.slotFor("new_treb");
_s11 = ctx.slotFor("new_mid");
_s12 = ctx.slotFor("q1");
_s13 = ctx.slotFor("bass_Att");
_s14 = ctx.slotFor("time");
_s15 = ctx.slotFor("bass_c");
_s16 = ctx.slotFor("q2");
_s17 = ctx.slotFor("treb_c");
_s18 = ctx.slotFor("q3");
_s19 = ctx.slotFor("mid_c");
_s20 = ctx.slotFor("q4");
_s21 = ctx.slotFor("vol_c");
_s22 = ctx.slotFor("Bass");
_s23 = ctx.slotFor("timE");
_s24 = ctx.slotFor("q5");
_s25 = ctx.slotFor("q6");
_s26 = ctx.slotFor("q7");
_s27 = ctx.slotFor("q8");
_s28 = ctx.slotFor("wave_mysyery");
_s29 = ctx.slotFor("wave_r");
_s30 = ctx.slotFor("wave_R");
_s31 = ctx.slotFor("wave_B");
_s32 = ctx.slotFor("wave_g");
_s33 = ctx.slotFor("ob_a");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (0.25f))) + ((((ctx.values[_s1])) * (0.25f))))) + (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((((ctx.values[_s3])) * (0.25f))) + (((0.5f) * (((float) Math.sin((ctx.values[_s2])))))))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s5])) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s5])) * (0.25f))) + (((0.5f) * (((float) Math.sin((((ctx.values[_s8])) * (0.25f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) * (0.25f))) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (0.25f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * (0.25f))) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (0.25f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s12])) - (((1.0f) * (((float) Math.sin(((float) ((int) ((ctx.values[_s13])) & (int) ((((ctx.values[_s14])) * (0.54f))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s16])) - (((1.0f) * (((float) Math.sin(((float) ((int) ((ctx.values[_s0])) & (int) ((((ctx.values[_s14])) * (0.44f))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s18])) - (((1.0f) * (((float) Math.sin(((float) ((int) ((ctx.values[_s1])) & (int) ((((ctx.values[_s14])) * (0.24f))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s20])) - (((1.0f) * (((float) Math.sin(((float) ((int) ((ctx.values[_s4])) & (int) ((((ctx.values[_s14])) * (0.64f))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin(((float) ((int) ((((ctx.values[_s22])) - ((ctx.values[_s9])))) & (int) ((((ctx.values[_s23])) * (0.63f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sin(((float) ((int) ((((ctx.values[_s6])) - ((ctx.values[_s10])))) & (int) ((((ctx.values[_s14])) * (0.43f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.sin(((float) ((int) ((((ctx.values[_s7])) - ((ctx.values[_s11])))) & (int) ((((ctx.values[_s14])) * (0.23f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.sin(((float) ((int) ((ctx.values[_s2])) & (int) ((((ctx.values[_s14])) * (0.65f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s13])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s29])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s14])) * (0.43f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) - (((0.2f) * (((float) Math.sin((((ctx.values[_s14])) * (0.54f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s32])) - (((0.4f) * (((float) Math.sin((((ctx.values[_s14])) * (0.34f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", 0.0f)));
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
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q6");
_s3 = ctx.slotFor("rad_cycle");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("rote");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("zoome");
_s11 = ctx.slotFor("q4");
_s12 = ctx.slotFor("Q3");
_s13 = ctx.slotFor("Q1");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1])))) * (60.0f))) * ((ctx.values[_s0])))) * (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) + (((0.1f) * (((float) Math.sin((((ctx.values[_s3])) * (((float) Math.sin((((ctx.values[_s0])) * (3.14f))))))))))))) + (((((0.01f) * (((float) Math.sin((ctx.values[_s5])))))) * (((float) Math.tan((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) + (((0.1f) * (((float) Math.sin((((((((((ctx.values[_s0])) * (3.14f))) * (((float) Math.sin((((ctx.values[_s8])) * (3.14f))))))) * (((float) Math.sin((ctx.values[_s9])))))) - ((ctx.values[_s6]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s10])) + (((((0.05f) * (((float) Math.sin((((((ctx.values[_s0])) * (3.14f))) * ((ctx.values[_s9])))))))) * (((float) Math.sin((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s6])) * ((ctx.values[_s0])))) + (((_t0 = (2.0f)) != 0f ? (((((((_t1 = (2.0f)) != 0f ? ((ctx.values[_s8])) / _t1 : 0f)) * (((float) Math.sin((ctx.values[_s12])))))) * (0f))) / _t0 : 0f)))) + (((((0.1f) * (((float) Math.sin((((ctx.values[_s8])) * (3.14f))))))) * (((float) Math.sin((ctx.values[_s13]))))))))));
}
}
}
