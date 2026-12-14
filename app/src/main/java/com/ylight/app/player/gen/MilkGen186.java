package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen186 {
private MilkGen186() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Krash - interwoven (nightmare weft)_Phats_Maybe_Ill_Go_To_A_Party.milk|M|frame", new P0());
m.put("Krash - interwoven (nightmare weft)_Phats_Maybe_Ill_Go_To_A_Party.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("frame");
_s2 = ctx.slotFor("framethird");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("x2");
_s6 = ctx.slotFor("x3");
_s7 = ctx.slotFor("r1");
_s8 = ctx.slotFor("r2");
_s9 = ctx.slotFor("r3");
_s10 = ctx.slotFor("g1");
_s11 = ctx.slotFor("g2");
_s12 = ctx.slotFor("g3");
_s13 = ctx.slotFor("b1");
_s14 = ctx.slotFor("b2");
_s15 = ctx.slotFor("b3");
_s16 = ctx.slotFor("wave_x");
_s17 = ctx.slotFor("wave_r");
_s18 = ctx.slotFor("wave_g");
_s19 = ctx.slotFor("wave_b");
_s20 = ctx.slotFor("bass");
_s21 = ctx.slotFor("mid");
_s22 = ctx.slotFor("volume");
_s23 = ctx.slotFor("beatrate");
_s24 = ctx.slotFor("lastbeat");
_s25 = ctx.slotFor("meanbass_att");
_s26 = ctx.slotFor("bass_att");
_s27 = ctx.slotFor("peakbass_att");
_s28 = ctx.slotFor("beat");
_s29 = ctx.slotFor("dx");
_s30 = ctx.slotFor("ob_a");
_s31 = ctx.slotFor("mv_a");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (3.0f)) != 0f ? ((ctx.values[_s1])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.416f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.832f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.324f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.341f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.768f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.523f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.287f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.913f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.142f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.512f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.943f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.024f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.483f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.879f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.423f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.531f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.671f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.442f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.248f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.829f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.623f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.461f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.699f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.254f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.397f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.768f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.157f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.211f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.652f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.865f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.333f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.978f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.359f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((0.5f) + (((0.15f) * (((float) Math.sin(((0.475f) * ((ctx.values[_s3])))))))))) + (((0.15f) * (((float) Math.sin(((0.791f) * ((ctx.values[_s3])))))))))) + (((0.1f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s4])) : (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s10])) : (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s11])) : ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s13])) : (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s14])) : ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.3f) * ((((ctx.values[_s20])) + ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s23])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s23])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s22])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s22])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s23]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + (((((((ctx.values[_s24])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((0.1f) * ((((((ctx.values[_s25])) * (9.0f))) + ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.max((ctx.values[_s26]), (ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((ctx.values[_s22])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s27])) - ((ctx.values[_s26])))) < (((0.05f) * ((ctx.values[_s27]))))) ? 1f : 0f)))) * (((((((ctx.values[_s3])) - ((ctx.values[_s24])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s23])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.max((((ctx.values[_s28])) != 0f ? (((((((((ctx.values[_s3])) - ((ctx.values[_s24])))) < (((2.0f) * ((ctx.values[_s23]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s23])) * (9.0f))) + ((ctx.values[_s3])))) - ((ctx.values[_s24])))))) : ((ctx.values[_s23])))) : ((ctx.values[_s23]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s28])) * ((ctx.values[_s26])))) + (((((((1.0f) - ((ctx.values[_s28])))) * ((ctx.values[_s27])))) * (((((((((((ctx.values[_s3])) - ((ctx.values[_s24])))) > (((2.0f) * ((ctx.values[_s23]))))) ? 1f : 0f)) * (0.99f))) + (((((1.0f) - (((((((ctx.values[_s3])) - ((ctx.values[_s24])))) > (((2.0f) * ((ctx.values[_s23]))))) ? 1f : 0f)))) * (0.998f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s28])) * ((ctx.values[_s3])))) + (((((1.0f) - ((ctx.values[_s28])))) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.max((ctx.values[_s27]), ((1.1f) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s28])) != 0f ? (((1.0f) - (((2.0f) * ((EelRuntime.rand(ctx, 2.0f))))))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s28])) != 0f ? (0.0f) : (0.65f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s28])) != 0f ? (1.0f) : (0.05f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((0.004f) + (((5.0E-4f) * (((float) Math.sin(((((10.0f) * ((ctx.values[_s0])))) + (((0.459f) * ((ctx.values[_s1])))))))))))) + (((5.0E-4f) * (((float) Math.sin(((((14.0f) * ((ctx.values[_s0])))) + (((0.325f) * ((ctx.values[_s1])))))))))))) + (((5.0E-4f) * (((float) Math.sin(((1.231f) * ((ctx.values[_s1]))))))))))));
}
}
}
