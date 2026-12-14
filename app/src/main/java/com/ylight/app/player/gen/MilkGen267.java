package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen267 {
private MilkGen267() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Dark Ritual (Star Of Destiny Denied Mix).milk|M|init", new P0());
m.put("Rovastar - Dark Ritual (Star Of Destiny Denied Mix).milk|M|frame", new P1());
m.put("Rovastar - Dark Ritual (Star Of Destiny Denied Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oldq8");
_s1 = ctx.slotFor("q8");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("mv_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("mv_g");
_s4 = ctx.slotFor("mv_b");
_s5 = ctx.slotFor("oldq8");
_s6 = ctx.slotFor("fps");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("treb_att");
_s11 = ctx.slotFor("mid");
_s12 = ctx.slotFor("mid_att");
_s13 = ctx.slotFor("q8");
_s14 = ctx.slotFor("q1");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("q3");
_s17 = ctx.slotFor("q4");
_s18 = ctx.slotFor("volume");
_s19 = ctx.slotFor("beatrate");
_s20 = ctx.slotFor("lastbeat");
_s21 = ctx.slotFor("meanbass_att");
_s22 = ctx.slotFor("peakbass_att");
_s23 = ctx.slotFor("beat");
_s24 = ctx.slotFor("ob_a");
_s25 = ctx.slotFor("bass_thresh");
_s26 = ctx.slotFor("q5_residual");
_s27 = ctx.slotFor("q6_residual");
_s28 = ctx.slotFor("q5");
_s29 = ctx.slotFor("q6");
_s30 = ctx.slotFor("wave_a");
_s31 = ctx.slotFor("zoom");
_s32 = ctx.slotFor("monitor");
_s33 = ctx.slotFor("q7");
_s34 = ctx.slotFor("dx");
_s35 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.98f) * ((ctx.values[_s2])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s2])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s2])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s5])) + (((0.005f) * (((_t0 = ((ctx.values[_s6]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s7])))) + (((0.4f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.62f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s13])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s13]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.62f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s13])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s13]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.62f) * (((((0.6f) * (((float) Math.sin(((0.174f) * ((-((ctx.values[_s13])))))))))) + (((0.4f) * (((float) Math.sin(((0.364f) * ((ctx.values[_s13]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.62f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s13])))))))) + (((0.4f) * (((float) Math.sin(((0.271f) * ((-((ctx.values[_s13]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.15f) * ((((((((ctx.values[_s8])) + ((ctx.values[_s7])))) + ((ctx.values[_s11])))) + ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s18])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s20])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.1f) * ((((((ctx.values[_s21])) * (9.0f))) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s8])) > ((ctx.values[_s22]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s18])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s22])) - ((ctx.values[_s8])))) < (((0.05f) * ((ctx.values[_s22]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s20])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s19])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max((((ctx.values[_s23])) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s20])))) < (((2.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s19])) * (9.0f))) + ((ctx.values[_s2])))) - ((ctx.values[_s20])))))) : ((ctx.values[_s19])))) : ((ctx.values[_s19]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s23])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s20])))) > (((2.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s22])) * (0.95f))) : ((((ctx.values[_s22])) * (0.995f))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((EelRuntime.nz((ctx.values[_s23]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s8])) > ((ctx.values[_s25]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s8])) > ((ctx.values[_s25]))) ? 1f : 0f)))) * ((((((((ctx.values[_s25])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((((((ctx.values[_s25])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s2])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s25])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((((((ctx.values[_s25])) == (2.0f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s2])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s25])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((1.0f) - ((Math.abs(((4.0f) * ((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) - ((Math.abs(((4.0f) * ((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", 1000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((0.05f) * (((_t1 = ((ctx.values[_s6]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s7])))))) + (((0.4f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9])))))) + (((0.1f) * ((ctx.values[_s10])))))) + (((0.1f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", 0.5f)));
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
private int _s16;
private int _s17;
private int _s18;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("du");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("dv");
_s6 = ctx.slotFor("dist");
_s7 = ctx.slotFor("ang2");
_s8 = ctx.slotFor("q5");
_s9 = ctx.slotFor("mult");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("q4");
_s14 = ctx.slotFor("q6");
_s15 = ctx.slotFor("rad");
_s16 = ctx.slotFor("q7");
_s17 = ctx.slotFor("rot");
_s18 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = ((((ctx.values[_s6])) + (0.4f)))) != 0f ? ((ctx.values[_s8])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) - (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((ctx.values[_s9])) * (((float) Math.cos((((ctx.values[_s7])) - (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t1 = ((((ctx.values[_s6])) + (0.4f)))) != 0f ? ((ctx.values[_s14])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s7])) + (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((ctx.values[_s9])) * (((float) Math.cos((((ctx.values[_s7])) + (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((-(0.1f))) * ((ctx.values[_s15])))) * ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((1.01f) + ((((((ctx.values[_s15])) * (0.15f))) * ((ctx.values[_s16]))))))));
}
}
}
