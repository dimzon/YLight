package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen406 {
private MilkGen406() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Rovastar - Jester's Calling 2.milk|M|init", new P0());
m.put("affected/Rovastar - Jester's Calling 2.milk|M|frame", new P1());
m.put("affected/Rovastar - Jester's Calling 2.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("Eff_test");
_s1 = ctx.slotFor("Eff_size");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 400.0f)));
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
private int _s47;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("frame");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("xamptarg");
_s7 = ctx.slotFor("xamp");
_s8 = ctx.slotFor("xpos");
_s9 = ctx.slotFor("xspeed");
_s10 = ctx.slotFor("xdir");
_s11 = ctx.slotFor("treb_att");
_s12 = ctx.slotFor("yamptarg");
_s13 = ctx.slotFor("yamp");
_s14 = ctx.slotFor("ypos");
_s15 = ctx.slotFor("yspeed");
_s16 = ctx.slotFor("ydir");
_s17 = ctx.slotFor("ib_r");
_s18 = ctx.slotFor("time");
_s19 = ctx.slotFor("ib_b");
_s20 = ctx.slotFor("ib_g");
_s21 = ctx.slotFor("beat");
_s22 = ctx.slotFor("treb");
_s23 = ctx.slotFor("ob_g");
_s24 = ctx.slotFor("ob_a");
_s25 = ctx.slotFor("ob_size");
_s26 = ctx.slotFor("mv_dx");
_s27 = ctx.slotFor("mv_dy");
_s28 = ctx.slotFor("mv_l");
_s29 = ctx.slotFor("mv_r");
_s30 = ctx.slotFor("mv_b");
_s31 = ctx.slotFor("mv_g");
_s32 = ctx.slotFor("mid_att");
_s33 = ctx.slotFor("volume");
_s34 = ctx.slotFor("beatrate");
_s35 = ctx.slotFor("lastbeat");
_s36 = ctx.slotFor("meanbass_att");
_s37 = ctx.slotFor("peakbass_att");
_s38 = ctx.slotFor("Eff_size");
_s39 = ctx.slotFor("Eff_test");
_s40 = ctx.slotFor("Old_Eff_size");
_s41 = ctx.slotFor("q5");
_s42 = ctx.slotFor("q6");
_s43 = ctx.slotFor("q4");
_s44 = ctx.slotFor("decay");
_s45 = ctx.slotFor("wave_r");
_s46 = ctx.slotFor("wave_g");
_s47 = ctx.slotFor("wave_b");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.167f) * ((((ctx.values[_s1])) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s4])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s3])))) * ((ctx.values[_s5]))), 0.5f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.5f) * ((((ctx.values[_s6])) - ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((Math.abs((ctx.values[_s8])))) > ((ctx.values[_s7]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s8])))))) : (((((((Math.abs((ctx.values[_s9])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s8])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s9])) + ((((ctx.values[_s10])) * ((ctx.values[_s7])))))) - ((ctx.values[_s8])))) - ((((((ctx.values[_s9])) * (0.055f))) * (((((Math.abs((ctx.values[_s8])))) < ((ctx.values[_s7]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.001f) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s4])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s3])))) * ((ctx.values[_s11]))), 0.5f))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((0.5f) * ((((ctx.values[_s12])) - ((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((Math.abs((ctx.values[_s14])))) > ((ctx.values[_s13]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s14])))))) : (((((((Math.abs((ctx.values[_s15])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((((ctx.values[_s15])) + ((((ctx.values[_s16])) * ((ctx.values[_s13])))))) - ((ctx.values[_s14])))) - ((((((ctx.values[_s15])) * (0.055f))) * (((((Math.abs((ctx.values[_s14])))) < ((ctx.values[_s13]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((0.001f) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((((2.0f) * (((float) Math.sin((((ctx.values[_s18])) * (4.132f))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((((2.0f) * (((float) Math.sin((((ctx.values[_s18])) * (4.042f))))))) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.3f) * (((float) Math.sin((((ctx.values[_s18])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s21])) * ((ctx.values[_s22])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.5f) + (((0.5f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + (((0.01f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.15f) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.15f) * ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", 0.15f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) - ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((1.0f) - ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((1.0f) - ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((0.15f) * ((((((((ctx.values[_s5])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) + ((ctx.values[_s32]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((ctx.values[_s34])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s33])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s34]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((((((ctx.values[_s35])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s18])) : ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.1f) * ((((((ctx.values[_s36])) * (9.0f))) + ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s5])) > ((ctx.values[_s37]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : ((ctx.values[_s37]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s33])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s37])) - ((ctx.values[_s5])))) < (((0.05f) * ((ctx.values[_s37]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s18])) - ((ctx.values[_s35])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s34])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (Math.max((((ctx.values[_s21])) != 0f ? (((((((((ctx.values[_s18])) - ((ctx.values[_s35])))) < (((2.0f) * ((ctx.values[_s34]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s34])) * (9.0f))) + ((ctx.values[_s18])))) - ((ctx.values[_s35])))))) : ((ctx.values[_s34])))) : ((ctx.values[_s34]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s21])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s18])) - ((ctx.values[_s35])))) > (((2.0f) * ((ctx.values[_s34]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s37])) * (0.95f))) : ((((ctx.values[_s37])) * (0.995f))))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s21])) != 0f ? ((ctx.values[_s18])) : ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (Math.max((((ctx.values[_s21])) != 0f ? ((ctx.values[_s5])) : ((ctx.values[_s37]))), ((1.1f) * ((ctx.values[_s36]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((((((ctx.values[_s38])) * (200.0f))) < (500.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((ctx.values[_s21])) != 0f ? (((((2.5f) * ((ctx.values[_s39])))) + (((0.0025f) * ((EelRuntime.rand(ctx, 500.0f))))))) : ((ctx.values[_s40]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (ctx.values[_s38]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (ctx.values[_s38]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s39])) != 0f ? ((((ctx.values[_s41])) * (3.0f))) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((3.0f) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", ((3.0f) * ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (((ctx.values[_s44])) + ((((ctx.values[_s39])) != 0f ? (0.0f) : (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s45, "=", ((1.0f) - ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s46, "=", ((1.0f) - ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s47, "=", ((1.0f) - ((ctx.values[_s19]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("q3");
_s5 = ctx.slotFor("q7");
_s6 = ctx.slotFor("q8");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("cy");
_s11 = ctx.slotFor("q6");
_s12 = ctx.slotFor("bass");
_s13 = ctx.slotFor("rot");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.4f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.3f) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((ctx.values[_s0])) < (((((0.1f) * ((ctx.values[_s3])))) + (0.3f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) != 0f ? (0.0f) : (((10.0f) + (((float) (int) (((1.0f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) != 0f ? (0.0f) : (((10.0f) + (((float) (int) (((1.0f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s4])) != 0f ? (0.5f) : (((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s7])) * ((ctx.values[_s5])))) - ((ctx.values[_s1]))))))) * (((_t0 = ((ctx.values[_s5]))) != 0f ? (1.0f) / _t0 : 0f)))) + (((0.1f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s4])) != 0f ? (0.5f) : (((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s9])) * ((ctx.values[_s6])))) - ((ctx.values[_s2]))))))) * (((_t1 = ((ctx.values[_s6]))) != 0f ? (1.0f) / _t1 : 0f)))) + (((0.1f) * ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s4])) != 0f ? (((((2.0f) * ((ctx.values[_s11])))) * ((ctx.values[_s0])))) : (((((((0.1f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s12])))))) + (((((0.0f) * ((ctx.values[_s8])))) * ((ctx.values[_s10]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s4])) != 0f ? (((((0.3f) + (((0.1f) * ((ctx.values[_s3])))))) + (((0.5f) * ((ctx.values[_s14])))))) : ((ctx.values[_s15]))))));
}
}
}
