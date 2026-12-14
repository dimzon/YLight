package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen388 {
private MilkGen388() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix03 madhatter_v2.milk|M|init", new P0());
m.put("affected/Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix03 madhatter_v2.milk|M|frame", new P1());
m.put("affected/Eo.S. - glowsticks v2 05 and proton lights (+Krash's beat code) _Phat_remix03 madhatter_v2.milk|M|pixel", new P2());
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
_s17 = ctx.slotFor("decay");
_s18 = ctx.slotFor("mid_att");
_s19 = ctx.slotFor("treb_att");
_s20 = ctx.slotFor("vol");
_s21 = ctx.slotFor("mtime");
_s22 = ctx.slotFor("fps");
_s23 = ctx.slotFor("q1");
_s24 = ctx.slotFor("warp");
_s25 = ctx.slotFor("cx");
_s26 = ctx.slotFor("cy");
_s27 = ctx.slotFor("cys");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.002f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s18])))) + ((ctx.values[_s19])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) * ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((((((ctx.values[_s20])) * (0.4f))) * ((ctx.values[_s14])))) * (((_t1 = ((ctx.values[_s22]))) != 0f ? (37.0f) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s21])) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((float) Math.sin((((ctx.values[_s21])) * (0.2f))))) * (0.4f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((((ctx.values[_s21])) * (0.33f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (EelRuntime.sgn((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s26])) * ((ctx.values[_s26])))) * ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s26])) * (0.4f))) + (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("treb");
_s1 = ctx.slotFor("var");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("rdd");
_s5 = ctx.slotFor("zm");
_s6 = ctx.slotFor("sx");
_s7 = ctx.slotFor("sy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((-(2.0f))) * ((ctx.values[_s0])))) * ((ctx.values[_s0])))) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((Math.max((Math.abs((((ctx.values[_s2])) - (0.5f)))), (Math.abs((((ctx.values[_s3])) - (0.5f))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((1.0f) + (((_t0 = (40.0f)) != 0f ? ((ctx.values[_s4])) / _t0 : 0f)))) + (((_t1 = (40.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s5]))));
}
}
}
