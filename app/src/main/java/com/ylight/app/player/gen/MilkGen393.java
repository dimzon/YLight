package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen393 {
private MilkGen393() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Esotic & Rozzer - The Dark Side Of My Moon.milk|M|init", new P0());
m.put("affected/Esotic & Rozzer - The Dark Side Of My Moon.milk|M|frame", new P1());
m.put("affected/Esotic & Rozzer - The Dark Side Of My Moon.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("my_rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.01f)));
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
private int _s45;
private int _s46;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ob_size");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("mv_l");
_s3 = ctx.slotFor("wave_y");
_s4 = ctx.slotFor("mv_b");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("wave_mode");
_s7 = ctx.slotFor("zoomexp");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("slowtime");
_s10 = ctx.slotFor("crest");
_s11 = ctx.slotFor("sy");
_s12 = ctx.slotFor("mv_x");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("ib_size");
_s15 = ctx.slotFor("mv_y");
_s16 = ctx.slotFor("ob_a");
_s17 = ctx.slotFor("warp");
_s18 = ctx.slotFor("decay");
_s19 = ctx.slotFor("ib_g");
_s20 = ctx.slotFor("cy");
_s21 = ctx.slotFor("wave_mystery");
_s22 = ctx.slotFor("mv_g");
_s23 = ctx.slotFor("ib_b");
_s24 = ctx.slotFor("mv_a");
_s25 = ctx.slotFor("mv_r");
_s26 = ctx.slotFor("ib_a");
_s27 = ctx.slotFor("ob_g");
_s28 = ctx.slotFor("ob_b");
_s29 = ctx.slotFor("ob_r");
_s30 = ctx.slotFor("wave_x");
_s31 = ctx.slotFor("ib_r");
_s32 = ctx.slotFor("bass");
_s33 = ctx.slotFor("bass_att");
_s34 = ctx.slotFor("treb");
_s35 = ctx.slotFor("mid");
_s36 = ctx.slotFor("vol_now");
_s37 = ctx.slotFor("frame");
_s38 = ctx.slotFor("vol_mean");
_s39 = ctx.slotFor("beat");
_s40 = ctx.slotFor("time");
_s41 = ctx.slotFor("q2");
_s42 = ctx.slotFor("q3");
_s43 = ctx.slotFor("my_beat");
_s44 = ctx.slotFor("my_rot");
_s45 = ctx.slotFor("rot");
_s46 = ctx.slotFor("zoom_target");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.2189465f) * ((EelRuntime.rand(ctx, ((float) (int) ((((ctx.values[_s0])) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((EelRuntime.nz((((ctx.values[_s3])) + ((ctx.values[_s4]))))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((-(1.0f))) * ((Math.abs(((2.4f) * (((float) Math.log10(Math.max(1e-12f, (((ctx.values[_s5])) * ((ctx.values[_s6])))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.47f) + (((0.5f) * ((Math.abs(((float) Math.sin((ctx.values[_s9]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((ctx.values[_s11])) * ((ctx.values[_s10])))) < ((((ctx.values[_s4])) * ((ctx.values[_s12]))))) ? 1f : 0f)) != 0f ? ((EelRuntime.sig((((ctx.values[_s2])) * ((ctx.values[_s13]))), (((ctx.values[_s14])) * ((ctx.values[_s15])))))) : ((((ctx.values[_s16])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s18])) + ((ctx.values[_s19])))) < ((((ctx.values[_s20])) * ((ctx.values[_s0]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s21])) * ((ctx.values[_s17])))) : ((((ctx.values[_s21])) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.68256116f) * ((Math.abs((((ctx.values[_s24])) - ((ctx.values[_s25]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.sig((EelRuntime.sig((((ctx.values[_s3])) * ((ctx.values[_s7]))), (((ctx.values[_s26])) * ((ctx.values[_s19]))))), (((ctx.values[_s23])) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((Math.max(0.0f, (((Math.abs(((float) Math.sin((ctx.values[_s9])))))) - (0.3f))))) + (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((Math.max((((-(1.8153574f))) * (((float) Math.log10(Math.max(1e-12f, (((ctx.values[_s28])) * ((ctx.values[_s26])))))))), (((ctx.values[_s10])) * ((ctx.values[_s5])))))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((0.3f) * ((EelRuntime.sgn(((((((((ctx.values[_s21])) * ((ctx.values[_s3])))) == ((((ctx.values[_s12])) * ((ctx.values[_s16]))))) ? 1f : 0f)) != 0f ? (((0.7105291f) * (((float) Math.log(Math.max(1e-12f, (((ctx.values[_s29])) * ((ctx.values[_s17]))))))))) : ((((ctx.values[_s30])) * ((ctx.values[_s11])))))))))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((1.0f) - ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((1.0f) - ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((1.0f) - ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s7])) < (0.5f)) ? 1f : 0f)) != 0f ? (0.5f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s7])) > (500.0f)) ? 1f : 0f)) != 0f ? (500.0f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s13])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(6.0f))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s13])) > (1.0f)) ? 1f : 0f)) != 0f ? (6.0f) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((0.4f) * ((ctx.values[_s32])))) + (((0.1f) * ((((((ctx.values[_s33])) + ((ctx.values[_s34])))) + ((ctx.values[_s35]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((((_t0 = (50.0f)) != 0f ? ((ctx.values[_s37])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s38])) - (((0.5f) * ((((ctx.values[_s38])) - ((ctx.values[_s36])))))))) : (((0.1f) * ((((((ctx.values[_s38])) * (9.0f))) + ((ctx.values[_s36]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((((ctx.values[_s36])) > (((1.15f) * ((ctx.values[_s38]))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s39])) * ((ctx.values[_s40]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((float) Math.sin((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (((ctx.values[_s43])) + (((1.0f) * ((ctx.values[_s39]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", ((((((ctx.values[_s43])) > (4.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s43]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", ((((((ctx.values[_s44])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s44])) + (((0.005f) * ((ctx.values[_s38])))))) : ((((ctx.values[_s44])) - (((0.02f) * ((ctx.values[_s38]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", ((((((ctx.values[_s44])) > (0.23f)) ? 1f : 0f)) != 0f ? (0.1f) : ((ctx.values[_s44]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", ((((((ctx.values[_s44])) < ((-(0.6f)))) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s44]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", (ctx.values[_s44]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s46, "=", ((0.8f) + ((((ctx.values[_s41])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((((((ctx.values[_s46])) - ((ctx.values[_s1])))) * (0.2f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q2");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("warp");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("q3");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("ang");
_s8 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.36676717f) * (((float) Math.pow((((ctx.values[_s0])) - ((ctx.values[_s1]))), (((ctx.values[_s0])) * ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.8233523f) * (((float) Math.pow((((-(0.69122636f))) * (((float) Math.log10(Math.max(1e-12f, (((ctx.values[_s3])) * ((ctx.values[_s0])))))))), (((ctx.values[_s2])) * ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((-(0.51261795f))) * (((float) Math.sqrt(Math.max(0f, (((ctx.values[_s5])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) < (0.01f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (100.0f)) ? 1f : 0f)) != 0f ? (500.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) > (2.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) * (0.5f)))));
}
}
}
