package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen099 {
private MilkGen099() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - smashing fractals [Geiss' bas relief finish].milk|M|init", new P0());
m.put("Flexi - smashing fractals [Geiss' bas relief finish].milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("y1");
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
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("xx1");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("xx2");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("yy1");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("y1");
_s8 = ctx.slotFor("spring");
_s9 = ctx.slotFor("grav");
_s10 = ctx.slotFor("resist");
_s11 = ctx.slotFor("bounce");
_s12 = ctx.slotFor("fps");
_s13 = ctx.slotFor("dt");
_s14 = ctx.slotFor("x3");
_s15 = ctx.slotFor("x2");
_s16 = ctx.slotFor("spx2");
_s17 = ctx.slotFor("y3");
_s18 = ctx.slotFor("y2");
_s19 = ctx.slotFor("spy2");
_s20 = ctx.slotFor("x4");
_s21 = ctx.slotFor("spx3");
_s22 = ctx.slotFor("y4");
_s23 = ctx.slotFor("spy3");
_s24 = ctx.slotFor("spx4");
_s25 = ctx.slotFor("spy4");
_s26 = ctx.slotFor("vx2");
_s27 = ctx.slotFor("vy2");
_s28 = ctx.slotFor("vx3");
_s29 = ctx.slotFor("vy3");
_s30 = ctx.slotFor("vx4");
_s31 = ctx.slotFor("vy4");
_s32 = ctx.slotFor("q1");
_s33 = ctx.slotFor("q2");
_s34 = ctx.slotFor("q3");
_s35 = ctx.slotFor("q4");
_s36 = ctx.slotFor("q5");
_s37 = ctx.slotFor("q6");
_s38 = ctx.slotFor("q7");
_s39 = ctx.slotFor("q8");
_s40 = ctx.slotFor("ry4");
_s41 = ctx.slotFor("monitor");
_s42 = ctx.slotFor("zoom");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.25f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.9f))) + ((((ctx.values[_s2])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.9f))) + ((((ctx.values[_s4])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.94f))) + ((((((ctx.values[_s4])) + ((ctx.values[_s2])))) * (0.0075f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + ((((((ctx.values[_s1])) - ((ctx.values[_s3])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.4f) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.75f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t0 = ((ctx.values[_s12]))) != 0f ? (((1.5E-4f) * (60.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((((ctx.values[_s6])) + ((ctx.values[_s14])))) - (((2.0f) * ((ctx.values[_s15])))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s7])) + ((ctx.values[_s17])))) - (((2.0f) * ((ctx.values[_s18])))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((ctx.values[_s15])) + ((ctx.values[_s20])))) - (((2.0f) * ((ctx.values[_s14])))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((ctx.values[_s18])) + ((ctx.values[_s22])))) - (((2.0f) * ((ctx.values[_s17])))))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s14])) - ((ctx.values[_s20])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((ctx.values[_s17])) - ((ctx.values[_s22])))) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s26])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s27])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((((ctx.values[_s19])) - ((ctx.values[_s9]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s28])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((((ctx.values[_s29])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((((ctx.values[_s23])) - ((ctx.values[_s9]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s30])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((((ctx.values[_s31])) * (((1.0f) - ((((ctx.values[_s10])) * ((ctx.values[_s13])))))))) + ((((ctx.values[_s13])) * ((((ctx.values[_s25])) - ((ctx.values[_s9]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s15])) > (0.1f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s26])) : ((((Math.abs((ctx.values[_s26])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s15])) < (0.9f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s26])) : ((((-((Math.abs((ctx.values[_s26])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s14])) > (0.1f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : ((((Math.abs((ctx.values[_s28])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s14])) < (0.9f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s28])) : ((((-((Math.abs((ctx.values[_s28])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s20])) > (0.1f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s30])) : ((((Math.abs((ctx.values[_s30])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s20])) < (0.9f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s30])) : ((((-((Math.abs((ctx.values[_s30])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s18])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s27])) : ((((Math.abs((ctx.values[_s27])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s18])) < (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s27])) : ((((-((Math.abs((ctx.values[_s27])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s17])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s29])) : ((((Math.abs((ctx.values[_s29])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s17])) < (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s29])) : ((((-((Math.abs((ctx.values[_s29])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s22])) > (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s31])) : ((((Math.abs((ctx.values[_s31])))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s22])) < (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s31])) : ((((-((Math.abs((ctx.values[_s31])))))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (ctx.values[_s40]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", 1.0004f)));
}
}
}
