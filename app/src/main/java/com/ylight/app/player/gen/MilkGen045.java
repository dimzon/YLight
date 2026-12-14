package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen045 {
private MilkGen045() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix07 recursive demons.milk|M|init", new P0());
m.put("Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix07 recursive demons.milk|M|frame", new P1());
m.put("Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix07 recursive demons.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mv_x");
_s1 = ctx.slotFor("mv_y");
_s2 = ctx.slotFor("nut");
_s3 = ctx.slotFor("stp");
_s4 = ctx.slotFor("stq");
_s5 = ctx.slotFor("rtp");
_s6 = ctx.slotFor("rtq");
_s7 = ctx.slotFor("wvr");
_s8 = ctx.slotFor("decay");
_s9 = ctx.slotFor("dcsp");
_s10 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 64.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 48.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("att");
_s4 = ctx.slotFor("volume");
_s5 = ctx.slotFor("beatrate");
_s6 = ctx.slotFor("lastbeat");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("meanbass_att");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("peakbass_att");
_s11 = ctx.slotFor("beat");
_s12 = ctx.slotFor("beatcounter");
_s13 = ctx.slotFor("mode");
_s14 = ctx.slotFor("flip");
_s15 = ctx.slotFor("monitor");
_s16 = ctx.slotFor("q8");
_s17 = ctx.slotFor("angadv");
_s18 = ctx.slotFor("q7");
_s19 = ctx.slotFor("decay");
_s20 = ctx.slotFor("mid_att");
_s21 = ctx.slotFor("treb_att");
_s22 = ctx.slotFor("vol");
_s23 = ctx.slotFor("mtime");
_s24 = ctx.slotFor("fps");
_s25 = ctx.slotFor("q1");
_s26 = ctx.slotFor("warp");
_s27 = ctx.slotFor("cx");
_s28 = ctx.slotFor("cy");
_s29 = ctx.slotFor("cys");
_s30 = ctx.slotFor("rot");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.3f) * ((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s5])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s4])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s4])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.1f) * ((((((ctx.values[_s8])) * (9.0f))) + ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((ctx.values[_s9]), (ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.max((((ctx.values[_s11])) != 0f ? (((((((((ctx.values[_s7])) - ((ctx.values[_s6])))) < (((2.0f) * ((ctx.values[_s5]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s5])) * (9.0f))) + ((ctx.values[_s7])))) - ((ctx.values[_s6])))))) : ((ctx.values[_s5])))) : ((ctx.values[_s5]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s11])) * ((ctx.values[_s9])))) + (((((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s10])))) * (((((((((((ctx.values[_s7])) - ((ctx.values[_s6])))) > (((2.0f) * ((ctx.values[_s5]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s7])) - ((ctx.values[_s6])))) > (((2.0f) * ((ctx.values[_s5]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s11])) * ((ctx.values[_s7])))) + (((((1.0f) - ((ctx.values[_s11])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((ctx.values[_s10]), ((1.1f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((ctx.values[_s4])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s10])) - ((ctx.values[_s9])))) < (((0.05f) * ((ctx.values[_s10]))))) ? 1f : 0f)))) * (((((((ctx.values[_s7])) - ((ctx.values[_s6])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s5])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s11])) * ((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s12])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? (((1.0f) - ((ctx.values[_s13])))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((2.0f) * ((ctx.values[_s13])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s17])) > (5.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.95f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.002f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s20])))) + ((ctx.values[_s21])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + ((((((((ctx.values[_s22])) * (0.1f))) * ((ctx.values[_s14])))) * (((_t1 = ((ctx.values[_s24]))) != 0f ? (37.0f) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s23])) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((float) Math.sin((((ctx.values[_s23])) * (0.2f))))) * (0.4f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((float) Math.sin((((ctx.values[_s23])) * (0.33f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (EelRuntime.sgn((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s28])) * ((ctx.values[_s28])))) * ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((ctx.values[_s28])) * (0.4f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((float) Math.sin((((ctx.values[_s7])) * (0.25f))))) * (0.31f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("treb");
_s1 = ctx.slotFor("tbr");
_s2 = ctx.slotFor("var");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("ag");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("q7");
_s10 = ctx.slotFor("star");
_s11 = ctx.slotFor("rdd");
_s12 = ctx.slotFor("zm");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("sy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.7f) + ((((ctx.values[_s0])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((-(2.0f))) * ((ctx.values[_s1])))) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.atan(((_t0 = ((((((ctx.values[_s3])) - (0.5f))) - ((((ctx.values[_s4])) - (0.5f)))))) != 0f ? ((((((ctx.values[_s5])) - (0.5f))) - ((((ctx.values[_s6])) - (0.5f))))) / _t0 : 0f)))) * (1.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin((((ctx.values[_s8])) * ((ctx.values[_s9])))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((Math.max((Math.abs((((ctx.values[_s3])) - (0.5f)))), (Math.abs((((ctx.values[_s5])) - (0.5f))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((1.0f) + (((_t1 = (40.0f)) != 0f ? ((ctx.values[_s11])) / _t1 : 0f)))) + (((_t2 = (40.0f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f)))) + ((((ctx.values[_s10])) * (0.003f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
}
}
}
