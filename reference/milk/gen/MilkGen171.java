package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen171 {
private MilkGen171() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - Subnormal Trance (Remix).milk|M|frame", new P0());
m.put("Idiot - Subnormal Trance (Remix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("q3");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("q4");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("q5");
_s11 = ctx.slotFor("mid_Att");
_s12 = ctx.slotFor("q6");
_s13 = ctx.slotFor("Q1");
_s14 = ctx.slotFor("q7");
_s15 = ctx.slotFor("Q5");
_s16 = ctx.slotFor("q8");
_s17 = ctx.slotFor("wave_r");
_s18 = ctx.slotFor("wave_b");
_s19 = ctx.slotFor("wave_g");
_s20 = ctx.slotFor("Q7");
_s21 = ctx.slotFor("ob_r");
_s22 = ctx.slotFor("wave_B");
_s23 = ctx.slotFor("ob_b");
_s24 = ctx.slotFor("ob_g");
_s25 = ctx.slotFor("ib_r");
_s26 = ctx.slotFor("ib_g");
_s27 = ctx.slotFor("ib_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) ((int) ((ctx.values[_s0])) & (int) ((((ctx.values[_s1])) * (0.43f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) ((int) ((ctx.values[_s3])) & (int) ((((ctx.values[_s1])) * (0.63f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) ((int) ((ctx.values[_s5])) & (int) ((((ctx.values[_s1])) * (0.76f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) ((int) ((ctx.values[_s7])) & (int) ((((ctx.values[_s1])) * (0.61f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) ((int) ((ctx.values[_s9])) & (int) ((((ctx.values[_s1])) * (0.27f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) ((int) ((ctx.values[_s11])) & (int) ((((ctx.values[_s1])) * (0.23f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0f) != 0f ? ((((ctx.values[_s6])) - ((((ctx.values[_s4])) * (((float) Math.sin((ctx.values[_s13])))))))) : ((((ctx.values[_s4])) - ((((ctx.values[_s2])) * (((float) Math.sin((ctx.values[_s6]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0f) != 0f ? ((((ctx.values[_s4])) - ((((ctx.values[_s2])) * (((float) Math.sin((ctx.values[_s15])))))))) : ((((ctx.values[_s10])) - ((((ctx.values[_s12])) * (((float) Math.sin((ctx.values[_s14]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((0.6f) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((0.3f) * (((float) Math.sin((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) * (((float) Math.sin((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s19]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q6");
_s3 = ctx.slotFor("rad_cycle");
_s4 = ctx.slotFor("q3");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("ang");
_s7 = ctx.slotFor("q2");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("radx");
_s10 = ctx.slotFor("y");
_s11 = ctx.slotFor("rady");
_s12 = ctx.slotFor("q1");
_s13 = ctx.slotFor("snare");
_s14 = ctx.slotFor("x2");
_s15 = ctx.slotFor("y2");
_s16 = ctx.slotFor("smear");
_s17 = ctx.slotFor("Q1");
_s18 = ctx.slotFor("rot");
_s19 = ctx.slotFor("Rad");
_s20 = ctx.slotFor("Q2");
_s21 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1])))) * (60.0f))) * ((ctx.values[_s0])))) * (((float) Math.sin((ctx.values[_s2])))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((0.03f) * (((float) Math.sin((((((ctx.values[_s0])) * (3.14f))) * (((float) Math.sin((ctx.values[_s4])))))))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s5])) - (((0.03f) * (((float) Math.sin((((((ctx.values[_s6])) * (3.14f))) * (((float) Math.sin((ctx.values[_s7]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((0.3f) - ((ctx.values[_s0])))) + ((ctx.values[_s1])))) < (((((0.3f) + ((ctx.values[_s0])))) - ((ctx.values[_s1]))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((0.3f) - ((ctx.values[_s0])))) + ((ctx.values[_s10])))) < (((((0.3f) + ((ctx.values[_s0])))) - ((ctx.values[_s10]))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((((((((((((1.0f) * ((ctx.values[_s0])))) - ((ctx.values[_s1])))) - ((ctx.values[_s10])))) < ((((((((((ctx.values[_s1])) - ((ctx.values[_s0])))) - (0.3f))) - ((ctx.values[_s1])))) - ((((((ctx.values[_s10])) * ((ctx.values[_s5])))) * ((ctx.values[_s8]))))))) ? 1f : 0f)) * (((float) Math.sin((((((ctx.values[_s12])) - ((ctx.values[_s5])))) + ((ctx.values[_s8])))))))) * ((ctx.values[_s5])))) * ((ctx.values[_s8])))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s1])) > ((ctx.values[_s0]))) ? 1f : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s10])) > ((ctx.values[_s0]))) ? 1f : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((((((ctx.values[_s0])) - (0.03f))) == ((((ctx.values[_s6])) * ((ctx.values[_s0]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s16])) * (((float) Math.sin((ctx.values[_s17])))))) : ((((((ctx.values[_s18])) - (((((((((((_t0 = (2.0f)) != 0f ? (((_t1 = (2.0f)) != 0f ? (((_t2 = (2.0f)) != 0f ? (((_t3 = (2.0f)) != 0f ? (((0.1f) * ((ctx.values[_s6])))) / _t3 : 0f)) / _t2 : 0f)) / _t1 : 0f)) / _t0 : 0f)) * ((ctx.values[_s19])))) * (((float) Math.sin((ctx.values[_s19])))))) * (((float) Math.sin((ctx.values[_s4])))))) * (((float) Math.sin((((((ctx.values[_s3])) + (((0.3f) * (((float) Math.sin((ctx.values[_s12])))))))) + (0.1f))))))))) + (((0.03f) * (((float) Math.sin((ctx.values[_s20])))))))))) + (((0.01f) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((ctx.values[_s21])) - (((0.05f) * (((float) Math.sin((((((((ctx.values[_s6])) * ((ctx.values[_s0])))) * (3.14f))) * (((float) Math.sin((ctx.values[_s12])))))))))))) - (((0.05f) * (((float) Math.sin((((((ctx.values[_s0])) * (3.14f))) * (((float) Math.sin((ctx.values[_s20])))))))))))) + (((0.05f) * (((float) Math.sin((((((ctx.values[_s6])) * (3.14f))) * (((float) Math.sin((ctx.values[_s4]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s18])) + (((((0.03f) * (((float) Math.sin((((ctx.values[_s6])) * (3.14f))))))) * ((ctx.values[_s0])))))) + (((((0.02f) * (((float) Math.sin((((ctx.values[_s12])) - ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (3.14f))))))))) * (((float) Math.sin((ctx.values[_s12]))))))))));
}
}
}
