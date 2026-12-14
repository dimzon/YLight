package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen411 {
private MilkGen411() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Rozzor & Esotic - PPL (NWI) Mandala Chill Color Reactive Texture Tweaked.milk|M|frame", new P0());
m.put("affected/Rozzor & Esotic - PPL (NWI) Mandala Chill Color Reactive Texture Tweaked.milk|M|pixel", new P1());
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
_s9 = ctx.slotFor("sy");
_s10 = ctx.slotFor("ob_r");
_s11 = ctx.slotFor("mv_x");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("ib_size");
_s14 = ctx.slotFor("mv_y");
_s15 = ctx.slotFor("ob_a");
_s16 = ctx.slotFor("warp");
_s17 = ctx.slotFor("mv_a");
_s18 = ctx.slotFor("mv_r");
_s19 = ctx.slotFor("ib_a");
_s20 = ctx.slotFor("ib_g");
_s21 = ctx.slotFor("ib_b");
_s22 = ctx.slotFor("bass");
_s23 = ctx.slotFor("bass_att");
_s24 = ctx.slotFor("treb");
_s25 = ctx.slotFor("mid");
_s26 = ctx.slotFor("vol_now");
_s27 = ctx.slotFor("frame");
_s28 = ctx.slotFor("vol_mean");
_s29 = ctx.slotFor("beat");
_s30 = ctx.slotFor("slowtime");
_s31 = ctx.slotFor("time");
_s32 = ctx.slotFor("q2");
_s33 = ctx.slotFor("temp_b");
_s34 = ctx.slotFor("temp_g");
_s35 = ctx.slotFor("temp_r");
_s36 = ctx.slotFor("ob_g");
_s37 = ctx.slotFor("ob_b");
_s38 = ctx.slotFor("ib_r");
_s39 = ctx.slotFor("wave_g");
_s40 = ctx.slotFor("wave_r");
_s41 = ctx.slotFor("beatcount");
_s42 = ctx.slotFor("q3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.2189465f) * ((EelRuntime.rand(ctx, ((float) (int) ((((ctx.values[_s0])) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((EelRuntime.nz((((ctx.values[_s3])) + ((ctx.values[_s4]))))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((-(1.9620862f))) * ((Math.abs(((1.407002f) * (((float) Math.log10(Math.max(1e-12f, (((ctx.values[_s5])) * ((ctx.values[_s6])))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s9])) * ((ctx.values[_s10])))) < ((((ctx.values[_s4])) * ((ctx.values[_s11]))))) ? 1f : 0f)) != 0f ? ((EelRuntime.sig((((ctx.values[_s2])) * ((ctx.values[_s12]))), (((ctx.values[_s13])) * ((ctx.values[_s14])))))) : ((((ctx.values[_s15])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.68256116f) * ((Math.abs((((ctx.values[_s17])) - ((ctx.values[_s18]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.sig((EelRuntime.sig((((ctx.values[_s3])) * ((ctx.values[_s7]))), (((ctx.values[_s19])) * ((ctx.values[_s20]))))), (((ctx.values[_s21])) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s7])) < (0.01f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s7])) > (100.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s12])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s12])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) > (64.0f)) ? 1f : 0f)) != 0f ? (64.0f) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) > (5.0f)) ? 1f : 0f)) != 0f ? (5.0f) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((0.4f) * ((ctx.values[_s22])))) + (((0.1f) * ((((((ctx.values[_s23])) + ((ctx.values[_s24])))) + ((ctx.values[_s25]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((_t0 = (50.0f)) != 0f ? ((ctx.values[_s27])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s28])) - (((0.5f) * ((((ctx.values[_s28])) - ((ctx.values[_s26])))))))) : (((0.1f) * ((((((ctx.values[_s28])) * (9.0f))) + ((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s26])) > (((1.15f) * ((ctx.values[_s28]))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) + ((((ctx.values[_s29])) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((float) Math.sin((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s32])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((float) Math.cos((ctx.values[_s30])))) + ((Math.abs(((float) Math.cos((ctx.values[_s30]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (Math.abs(((float) Math.sin((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((((((-(1.0f))) * (((float) Math.cos((ctx.values[_s30])))))) + ((Math.abs((((-(1.0f))) * (((float) Math.cos((ctx.values[_s30])))))))))) + (((0.2f) * (((((float) Math.cos(((float) Math.sin((ctx.values[_s30])))))) + ((((Math.abs(((float) Math.cos(((float) Math.sin((ctx.values[_s30])))))))) + (((float) Math.cos(((float) Math.sin((ctx.values[_s30]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s35])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s35])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s35])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((((ctx.values[_s34])) > (0.5f)) ? 1f : 0f)) != 0f ? (0.5f) : (((((((ctx.values[_s34])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s34])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s33])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s33])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s33])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((1.0f) - (((((((ctx.values[_s35])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s35])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s35])))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((1.0f) - (((((((ctx.values[_s34])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s34])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s34])))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((1.0f) - (((((((ctx.values[_s33])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s33])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s33])))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s33]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((1.0f) - ((ctx.values[_s34]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((1.0f) - (((((((ctx.values[_s37])) == (1.0f)) ? 1f : 0f)) * ((ctx.values[_s35]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s41])) + ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s41]))));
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
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.36676717f) * (((float) Math.pow((((ctx.values[_s0])) - ((ctx.values[_s1]))), (((ctx.values[_s0])) * ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.8233523f) * (((float) Math.pow((((-(0.69122636f))) * (((float) Math.log10(Math.max(1e-12f, (((ctx.values[_s3])) * ((ctx.values[_s0])))))))), (((ctx.values[_s2])) * ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((-(0.51261795f))) * (((float) Math.sqrt(Math.max(0f, (((ctx.values[_s5])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) < (0.01f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (100.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) > (2.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s6]))))));
}
}
}
