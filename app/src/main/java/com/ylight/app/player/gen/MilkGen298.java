package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen298 {
private MilkGen298() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & Neuro - Starover (Semicolon Mix).milk|M|frame", new P0());
m.put("Rozzor & Neuro - Starover (Semicolon Mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("ob_r");
_s5 = ctx.slotFor("ob_g");
_s6 = ctx.slotFor("ob_b");
_s7 = ctx.slotFor("ib_r");
_s8 = ctx.slotFor("ib_g");
_s9 = ctx.slotFor("ib_b");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("bass_att");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("treb_att");
_s14 = ctx.slotFor("mid");
_s15 = ctx.slotFor("mid_att");
_s16 = ctx.slotFor("volume");
_s17 = ctx.slotFor("frame");
_s18 = ctx.slotFor("xamptarg");
_s19 = ctx.slotFor("xamp");
_s20 = ctx.slotFor("xpos");
_s21 = ctx.slotFor("xspeed");
_s22 = ctx.slotFor("xdir");
_s23 = ctx.slotFor("xaccel");
_s24 = ctx.slotFor("dx");
_s25 = ctx.slotFor("yamptarg");
_s26 = ctx.slotFor("yamp");
_s27 = ctx.slotFor("ypos");
_s28 = ctx.slotFor("yspeed");
_s29 = ctx.slotFor("ydir");
_s30 = ctx.slotFor("yaccel");
_s31 = ctx.slotFor("cy");
_s32 = ctx.slotFor("dy");
_s33 = ctx.slotFor("cx");
_s34 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.3f) * (((float) Math.sin((((ctx.values[_s1])) * (1.254f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.3f) * (((float) Math.sin((((ctx.values[_s1])) * (0.952f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.3f) * (((float) Math.sin((((ctx.values[_s1])) * (0.824f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (1.324f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s1])) * (1.371f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((2.332f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (1.424f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.25f) + (((0.25f) * (((float) Math.cos((((ctx.values[_s1])) * (1.871f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((2.273f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.15f) * ((((((((((((ctx.values[_s10])) + ((ctx.values[_s11])))) + ((ctx.values[_s12])))) + ((ctx.values[_s13])))) + ((ctx.values[_s14])))) + ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s17])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s16])))) * ((ctx.values[_s11]))), 0.5f))) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((0.5f) * ((((ctx.values[_s18])) - ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((Math.abs((ctx.values[_s20])))) > ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s20])))))) : (((((((Math.abs((ctx.values[_s21])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s20])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((ctx.values[_s22])) * ((ctx.values[_s19])))) - ((ctx.values[_s20])))) - ((((((ctx.values[_s21])) * (0.055f))) * (((((Math.abs((ctx.values[_s20])))) < ((ctx.values[_s19]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((ctx.values[_s21])) + ((((ctx.values[_s22])) * ((ctx.values[_s19])))))) - ((ctx.values[_s20])))) - ((((((ctx.values[_s21])) * (0.055f))) * (((((Math.abs((ctx.values[_s20])))) < ((ctx.values[_s19]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.001f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s17])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s16])))) * ((ctx.values[_s13]))), 0.5f))) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + (((0.5f) * ((((ctx.values[_s25])) - ((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((Math.abs((ctx.values[_s27])))) > ((ctx.values[_s26]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s27])))))) : (((((((Math.abs((ctx.values[_s28])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s27])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((((ctx.values[_s29])) * ((ctx.values[_s26])))) - ((ctx.values[_s27])))) - ((((((ctx.values[_s28])) * (0.055f))) * (((((Math.abs((ctx.values[_s27])))) < ((ctx.values[_s26]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) - ((ctx.values[_s31]))))));
EelRuntime.touch((((((((ctx.values[_s28])) + ((((ctx.values[_s29])) * ((ctx.values[_s26])))))) - ((ctx.values[_s27])))) - ((((((ctx.values[_s28])) * (0.055f))) * (((((Math.abs((ctx.values[_s27])))) < ((ctx.values[_s26]))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + (((0.001f) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s33]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("myzoom");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.log(Math.max(1e-12f, ((((float) Math.sqrt(Math.max(0f, 2.0f)))) - ((ctx.values[_s0]))))))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (0.4f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s1])) : (((((0.5f) * (((float) Math.sqrt(Math.max(0f, 2.0f)))))) - ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos((ctx.values[_s1]))))));
}
}
}
