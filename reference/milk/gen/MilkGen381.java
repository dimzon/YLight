package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen381 {
private MilkGen381() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/EMPR - Random - They're so cute, Dad can I keep one!.milk|M|frame", new P0());
m.put("affected/EMPR - Random - They're so cute, Dad can I keep one!.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("mid_effect");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("bass_effect");
_s5 = ctx.slotFor("wave_g");
_s6 = ctx.slotFor("treb_effect");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("decay");
_s10 = ctx.slotFor("frame");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("att");
_s14 = ctx.slotFor("volume");
_s15 = ctx.slotFor("beatrate");
_s16 = ctx.slotFor("lastbeat");
_s17 = ctx.slotFor("meanbass_att");
_s18 = ctx.slotFor("bass_att");
_s19 = ctx.slotFor("peakbass_att");
_s20 = ctx.slotFor("beat");
_s21 = ctx.slotFor("effect");
_s22 = ctx.slotFor("q1");
_s23 = ctx.slotFor("monitor");
_s24 = ctx.slotFor("treb");
_s25 = ctx.slotFor("wave_y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.45f) * (((((0.6f) * (((float) Math.sin(((1.517f) * ((ctx.values[_s1])))))))) + (((0.4f) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.45f) * (((((0.6f) * (((float) Math.sin(((1.088f) * ((ctx.values[_s1])))))))) + (((0.4f) * ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.45f) * (((((0.6f) * (((float) Math.sin(((1.037f) * ((ctx.values[_s1])))))))) + (((0.4f) * ((ctx.values[_s6]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.013f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.02f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((0.01f) * ((((((_t0 = (5.0f)) != 0f ? ((ctx.values[_s10])) % _t0 : 0f)) < (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.3f) * ((((((ctx.values[_s11])) + ((ctx.values[_s12])))) + ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s15])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s15])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s14])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s14])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s15]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((((((ctx.values[_s16])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.1f) * ((((((ctx.values[_s17])) * (9.0f))) + ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max((ctx.values[_s18]), (ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((ctx.values[_s14])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s19])) - ((ctx.values[_s18])))) < (((0.05f) * ((ctx.values[_s19]))))) ? 1f : 0f)))) * (((((((ctx.values[_s1])) - ((ctx.values[_s16])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s15])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.max((((ctx.values[_s20])) != 0f ? (((((((((ctx.values[_s1])) - ((ctx.values[_s16])))) < (((2.0f) * ((ctx.values[_s15]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s15])) * (9.0f))) + ((ctx.values[_s1])))) - ((ctx.values[_s16])))))) : ((ctx.values[_s15])))) : ((ctx.values[_s15]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s20])) * ((ctx.values[_s18])))) + (((((((1.0f) - ((ctx.values[_s20])))) * ((ctx.values[_s19])))) * (((((((((((ctx.values[_s1])) - ((ctx.values[_s16])))) > (((2.0f) * ((ctx.values[_s15]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s1])) - ((ctx.values[_s16])))) > (((2.0f) * ((ctx.values[_s15]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s20])) * ((ctx.values[_s1])))) + (((((1.0f) - ((ctx.values[_s20])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max((ctx.values[_s19]), ((1.1f) * ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s20])) != 0f ? ((((((ctx.values[_s21])) + ((EelRuntime.rand(ctx, 5.0f))))) + (1.0f))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s21])) > (5.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s21])) - (6.0f))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s21])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s24])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s25])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s25])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s25])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s25])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s25]))))));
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("a");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("zoomexp");
_s12 = ctx.slotFor("rot");
_s13 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.04f) * (((float) Math.sin((((((ctx.values[_s1])) * (((float) (int) ((ctx.values[_s2])))))) + ((((ctx.values[_s3])) * (2.6f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s7])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s4])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s7])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) * ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) < (0.01f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) > (100.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s12])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s12])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) > (2.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (2.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s10])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s10])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s10]))))));
}
}
}
