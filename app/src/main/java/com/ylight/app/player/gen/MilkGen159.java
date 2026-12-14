package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen159 {
private MilkGen159() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - The Thing That Lives Between.milk|M|frame", new P0());
m.put("Goody - The Thing That Lives Between.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("bass_flop");
_s1 = ctx.slotFor("old_bass_flop");
_s2 = ctx.slotFor("treb_flop");
_s3 = ctx.slotFor("old_treb_flop");
_s4 = ctx.slotFor("mid_flop");
_s5 = ctx.slotFor("old_mid_flop");
_s6 = ctx.slotFor("pulse");
_s7 = ctx.slotFor("chaos");
_s8 = ctx.slotFor("entropy");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("bass_thresh");
_s11 = ctx.slotFor("treb_att");
_s12 = ctx.slotFor("treb_thresh");
_s13 = ctx.slotFor("mid_att");
_s14 = ctx.slotFor("mid_thresh");
_s15 = ctx.slotFor("bass_changed");
_s16 = ctx.slotFor("mid_changed");
_s17 = ctx.slotFor("treb_changed");
_s18 = ctx.slotFor("bass_residual");
_s19 = ctx.slotFor("treb_residual");
_s20 = ctx.slotFor("mid_residual");
_s21 = ctx.slotFor("time");
_s22 = ctx.slotFor("rot");
_s23 = ctx.slotFor("q1");
_s24 = ctx.slotFor("q2");
_s25 = ctx.slotFor("q3");
_s26 = ctx.slotFor("q4");
_s27 = ctx.slotFor("q5");
_s28 = ctx.slotFor("q7");
_s29 = ctx.slotFor("q6");
_s30 = ctx.slotFor("q8");
_s31 = ctx.slotFor("bass");
_s32 = ctx.slotFor("redsine");
_s33 = ctx.slotFor("mid");
_s34 = ctx.slotFor("greensine");
_s35 = ctx.slotFor("treb");
_s36 = ctx.slotFor("bluesine");
_s37 = ctx.slotFor("redif");
_s38 = ctx.slotFor("greenif");
_s39 = ctx.slotFor("blueif");
_s40 = ctx.slotFor("wave_r");
_s41 = ctx.slotFor("wave_g");
_s42 = ctx.slotFor("wave_b");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.9f) + (((0.1f) * (((float) Math.sin((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s6])) == ((-(20.0f)))) ? 1f : 0f)) != 0f ? (((((((((1.0f) + ((ctx.values[_s0])))) + ((ctx.values[_s2])))) + ((ctx.values[_s4])))) + ((EelRuntime.rand(ctx, 2.0f))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((ctx.values[_s9])) > ((ctx.values[_s10]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s9])) > ((ctx.values[_s10]))) ? 1f : 0f)))) * ((((((((ctx.values[_s10])) - (1.3f))) * ((ctx.values[_s7])))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.abs((((ctx.values[_s0])) - (((((ctx.values[_s10])) == (2.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s11])) > ((ctx.values[_s12]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s11])) > ((ctx.values[_s12]))) ? 1f : 0f)))) * ((((((((ctx.values[_s12])) - (1.3f))) * ((ctx.values[_s7])))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.abs((((ctx.values[_s2])) - (((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)))) * ((((((((ctx.values[_s14])) - (1.3f))) * ((ctx.values[_s7])))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.abs((((ctx.values[_s4])) - (((((ctx.values[_s14])) == (2.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((EelRuntime.nz(((((ctx.values[_s1])) == ((ctx.values[_s0]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((EelRuntime.nz(((((ctx.values[_s5])) == ((ctx.values[_s4]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((EelRuntime.nz(((((ctx.values[_s3])) == ((ctx.values[_s2]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s15])) * (((float) Math.sin((((((ctx.values[_s6])) * (0.1f))) * ((ctx.values[_s8])))))))) + (((((EelRuntime.nz((ctx.values[_s15]))) ? 0f : 1f)) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s17])) * (((float) Math.sin((((((ctx.values[_s6])) * (0.1f))) * ((ctx.values[_s8])))))))) + (((((EelRuntime.nz((ctx.values[_s17]))) ? 0f : 1f)) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s16])) * (((float) Math.sin((((((ctx.values[_s6])) * (0.1f))) * ((ctx.values[_s8])))))))) + (((((EelRuntime.nz((ctx.values[_s16]))) ? 0f : 1f)) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((Math.abs((ctx.values[_s6])))) > (20.0f)) ? 1f : 0f)) != 0f ? ((-(20.0f))) : ((((ctx.values[_s6])) + ((((((((ctx.values[_s10])) + ((ctx.values[_s14])))) + ((ctx.values[_s12])))) * (0.032f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.02f) * (((float) Math.cos((((((((ctx.values[_s6])) * (0.05f))) + ((((ctx.values[_s21])) * (0.05f))))) + ((((ctx.values[_s8])) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((float) Math.cos(((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s6])) / _t0 : 0f)) + ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((float) Math.sin((((((ctx.values[_s25])) * ((ctx.values[_s23])))) + ((((ctx.values[_s28])) * ((ctx.values[_s24]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((((((((ctx.values[_s23])) > (0.0f)) ? 1f : 0f)) + (((((ctx.values[_s24])) > (0.0f)) ? 1f : 0f)))) + (((((ctx.values[_s25])) > (0.0f)) ? 1f : 0f)))) + (((((((ctx.values[_s25])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s2])))))) + (((((((ctx.values[_s24])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s0])))))) + (((((((ctx.values[_s23])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s31])))) * (((float) Math.sin((((ctx.values[_s21])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s33])))) * (((float) Math.sin((((ctx.values[_s21])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s35])))) * (((float) Math.sin((ctx.values[_s21]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s31])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s32])) : (((((((ctx.values[_s37])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s37])) * (0.95f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((((((ctx.values[_s33])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s34])) : (((((((ctx.values[_s38])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s38])) * (0.95f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((((ctx.values[_s35])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s36])) : (((((((ctx.values[_s39])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s39])) * (0.95f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (ctx.values[_s37]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (ctx.values[_s38]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s39]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("q4");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((1.0f) + (((0.05f) * (((((ctx.values[_s0])) > (0.15f)) ? 1f : 0f)))))) + (((1.0f) * ((Math.abs((((((((ctx.values[_s1])) * (0.2f))) * ((ctx.values[_s0])))) + ((((ctx.values[_s0])) * (((float) Math.sin((ctx.values[_s2]))))))))))))))));
}
}
}
