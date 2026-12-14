package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen547 {
private MilkGen547() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter - liquid circuitry.milk|M|frame", new P0());
m.put("shifter - liquid circuitry.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("volume");
_s3 = ctx.slotFor("beatrate");
_s4 = ctx.slotFor("lastbeat");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("meanbass_att");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("peakbass_att");
_s9 = ctx.slotFor("beat");
_s10 = ctx.slotFor("zoom");
_s11 = ctx.slotFor("decay");
_s12 = ctx.slotFor("warp");
_s13 = ctx.slotFor("wave_a");
_s14 = ctx.slotFor("tin");
_s15 = ctx.slotFor("tic");
_s16 = ctx.slotFor("q2");
_s17 = ctx.slotFor("q1");
_s18 = ctx.slotFor("vol");
_s19 = ctx.slotFor("alt");
_s20 = ctx.slotFor("q5");
_s21 = ctx.slotFor("q8");
_s22 = ctx.slotFor("q9");
_s23 = ctx.slotFor("sw");
_s24 = ctx.slotFor("an");
_s25 = ctx.slotFor("q7");
_s26 = ctx.slotFor("q10");
_s27 = ctx.slotFor("q11");
_s28 = ctx.slotFor("sp");
_s29 = ctx.slotFor("q12");
_s30 = ctx.slotFor("monitor");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.3f) * ((((ctx.values[_s0])) + ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s2])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s2])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.05f) * ((((((ctx.values[_s6])) * (19.0f))) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((ctx.values[_s7]), (ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((ctx.values[_s2])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s8])) - ((ctx.values[_s7])))) < (((0.05f) * ((ctx.values[_s8]))))) ? 1f : 0f)))) * (((((((ctx.values[_s5])) - ((ctx.values[_s4])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s3])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.max((((ctx.values[_s9])) != 0f ? (((((((((ctx.values[_s5])) - ((ctx.values[_s4])))) < (((2.0f) * ((ctx.values[_s3]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s3])) * (9.0f))) + ((ctx.values[_s5])))) - ((ctx.values[_s4])))))) : ((ctx.values[_s3])))) : ((ctx.values[_s3]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s9])) * ((ctx.values[_s7])))) + (((((((1.0f) - ((ctx.values[_s9])))) * ((ctx.values[_s8])))) * (((((((((((ctx.values[_s5])) - ((ctx.values[_s4])))) > (((2.0f) * ((ctx.values[_s3]))))) ? 1f : 0f)) * (0.96f))) + (((((1.0f) - (((((((ctx.values[_s5])) - ((ctx.values[_s4])))) > (((2.0f) * ((ctx.values[_s3]))))) ? 1f : 0f)))) * (0.996f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s9])) * ((ctx.values[_s5])))) + (((((1.0f) - ((ctx.values[_s9])))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((ctx.values[_s8]), ((1.1f) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.min((((ctx.values[_s5])) - ((ctx.values[_s14]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((((((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s19])) + ((ctx.values[_s0])))) + ((ctx.values[_s1])))) / _t0 : 0f)) - ((ctx.values[_s18])))) * ((ctx.values[_s15])))) * (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s18])) * ((ctx.values[_s18])))) * ((ctx.values[_s18])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((float) Math.sin((ctx.values[_s5])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.sin((((ctx.values[_s5])) * (0.75f))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.abs((((ctx.values[_s23])) - ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + ((((((ctx.values[_s15])) * (0.5f))) * (((1.0f) - (((2.0f) * ((ctx.values[_s23]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((1.0f) + (((((((float) Math.pow((ctx.values[_s21]), 2.0f))) + (((float) Math.pow((ctx.values[_s22]), 2.0f))))) * (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.cos((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) + ((((((((ctx.values[_s15])) * ((ctx.values[_s18])))) * ((ctx.values[_s18])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s29]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
}
}
}
