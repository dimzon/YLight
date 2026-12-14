package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen279 {
private MilkGen279() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Harlequin's Liquid Dragon.milk|M|frame", new P0());
m.put("Rovastar - Harlequin's Liquid Dragon.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("ob_r");
_s2 = ctx.slotFor("ob_g");
_s3 = ctx.slotFor("ob_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("ib_size");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ib_g");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("bass_att");
_s13 = ctx.slotFor("treb");
_s14 = ctx.slotFor("treb_att");
_s15 = ctx.slotFor("mid");
_s16 = ctx.slotFor("mid_att");
_s17 = ctx.slotFor("volume");
_s18 = ctx.slotFor("frame");
_s19 = ctx.slotFor("xamptarg");
_s20 = ctx.slotFor("xamp");
_s21 = ctx.slotFor("xpos");
_s22 = ctx.slotFor("xspeed");
_s23 = ctx.slotFor("xdir");
_s24 = ctx.slotFor("xaccel");
_s25 = ctx.slotFor("q2");
_s26 = ctx.slotFor("yamptarg");
_s27 = ctx.slotFor("yamp");
_s28 = ctx.slotFor("ypos");
_s29 = ctx.slotFor("yspeed");
_s30 = ctx.slotFor("ydir");
_s31 = ctx.slotFor("yaccel");
_s32 = ctx.slotFor("q4");
_s33 = ctx.slotFor("q5");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.7f) - (((0.3f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s0])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (1.724f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) - (((0.35f) * (((float) Math.cos((((ctx.values[_s0])) * (1.196f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (3.034f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (2.147f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (3.431f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((0.005f) * (((float) Math.sin((((ctx.values[_s0])) * (0.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - (((0.005f) * (((float) Math.sin((((ctx.values[_s0])) * (0.2f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.15f) * ((((((((((((ctx.values[_s11])) + ((ctx.values[_s12])))) + ((ctx.values[_s13])))) + ((ctx.values[_s14])))) + ((ctx.values[_s15])))) + ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s18])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s17])))) * ((ctx.values[_s12]))), 0.5f))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.5f) * ((((ctx.values[_s19])) - ((ctx.values[_s20]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((Math.abs((ctx.values[_s21])))) > ((ctx.values[_s20]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s21])))))) : (((((((Math.abs((ctx.values[_s22])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s21])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((((ctx.values[_s23])) * ((ctx.values[_s20])))) - ((ctx.values[_s21])))) - ((((((ctx.values[_s22])) * (0.055f))) * (((((Math.abs((ctx.values[_s21])))) < ((ctx.values[_s20]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s22])) + ((((ctx.values[_s23])) * ((ctx.values[_s20])))))) - ((ctx.values[_s21])))) - ((((((ctx.values[_s22])) * (0.055f))) * (((((Math.abs((ctx.values[_s21])))) < ((ctx.values[_s20]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (((0.001f) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s18])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s17])))) * ((ctx.values[_s14]))), 0.5f))) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + (((0.5f) * ((((ctx.values[_s26])) - ((ctx.values[_s27]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((Math.abs((ctx.values[_s28])))) > ((ctx.values[_s27]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s28])))))) : (((((((Math.abs((ctx.values[_s29])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s28])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s30]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((((ctx.values[_s30])) * ((ctx.values[_s27])))) - ((ctx.values[_s28])))) - ((((((ctx.values[_s29])) * (0.055f))) * (((((Math.abs((ctx.values[_s28])))) < ((ctx.values[_s27]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((((ctx.values[_s29])) + ((((ctx.values[_s30])) * ((ctx.values[_s27])))))) - ((ctx.values[_s28])))) - ((((((ctx.values[_s29])) * (0.055f))) * (((((Math.abs((ctx.values[_s28])))) < ((ctx.values[_s27]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) + (((0.001f) * ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (Math.max((((Math.max((ctx.values[_s11]), (ctx.values[_s12])))) - (1.2f)), 0.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("box");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("q4");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("q2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.8f) * (((((_t0 = (2.0f)) != 0f ? (((2.0f) * ((ctx.values[_s0])))) % _t0 : 0f)) + (((_t1 = (2.0f)) != 0f ? (((2.0f) * ((ctx.values[_s1])))) % _t1 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((2.0f) * ((ctx.values[_s3])))) + (7.7f))) + (((0.3f) * (((((float) Math.sin(((((float) Math.pow((ctx.values[_s0]), 3.0f))) + (((0.137f) * ((ctx.values[_s4])))))))) - (((float) Math.cos(((((float) Math.pow((ctx.values[_s1]), 3.0f))) + (((0.213f) * ((ctx.values[_s4]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s2])) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) * (0.1f))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s2])) > (1.0f)) ? 1f : 0f)) != 0f ? (((0.5f) * (((float) Math.sin(((((0.5f) * ((ctx.values[_s7])))) + (((0.385f) * ((ctx.values[_s4])))))))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s7])) + (((2.0f) * ((ctx.values[_s10]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.11f) * (((float) Math.sin(((((((float) Math.sqrt(Math.max(0f, 2.0f)))) - ((ctx.values[_s7])))) - (((18.0f) * ((ctx.values[_s12]))))))))))))));
}
}
}
