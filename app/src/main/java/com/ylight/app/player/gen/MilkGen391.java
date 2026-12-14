package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen391 {
private MilkGen391() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Eo.S. - repeater 15 - kaleidoscope b.milk|M|init", new P0());
m.put("affected/Eo.S. - repeater 15 - kaleidoscope b.milk|M|frame", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("att");
_s3 = ctx.slotFor("volume");
_s4 = ctx.slotFor("beatrate");
_s5 = ctx.slotFor("lastbeat");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("meanbass_att");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("peakbass_att");
_s10 = ctx.slotFor("beat");
_s11 = ctx.slotFor("beatcounter");
_s12 = ctx.slotFor("mode");
_s13 = ctx.slotFor("flip");
_s14 = ctx.slotFor("monitor");
_s15 = ctx.slotFor("q8");
_s16 = ctx.slotFor("decay");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("mid_att");
_s19 = ctx.slotFor("treb_att");
_s20 = ctx.slotFor("vol");
_s21 = ctx.slotFor("mtime");
_s22 = ctx.slotFor("fps");
_s23 = ctx.slotFor("mtimeb");
_s24 = ctx.slotFor("q1");
_s25 = ctx.slotFor("warp");
_s26 = ctx.slotFor("q4");
_s27 = ctx.slotFor("q2");
_s28 = ctx.slotFor("sx");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.3f) * ((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s4])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s3])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s3])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((((ctx.values[_s5])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.1f) * ((((((ctx.values[_s7])) * (9.0f))) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((ctx.values[_s8]), (ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.max((((ctx.values[_s10])) != 0f ? (((((((((ctx.values[_s6])) - ((ctx.values[_s5])))) < (((2.0f) * ((ctx.values[_s4]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s4])) * (9.0f))) + ((ctx.values[_s6])))) - ((ctx.values[_s5])))))) : ((ctx.values[_s4])))) : ((ctx.values[_s4]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s10])) * ((ctx.values[_s8])))) + (((((((1.0f) - ((ctx.values[_s10])))) * ((ctx.values[_s9])))) * (((((((((((ctx.values[_s6])) - ((ctx.values[_s5])))) > (((2.0f) * ((ctx.values[_s4]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s6])) - ((ctx.values[_s5])))) > (((2.0f) * ((ctx.values[_s4]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s10])) * ((ctx.values[_s6])))) + (((((1.0f) - ((ctx.values[_s10])))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((ctx.values[_s9]), ((1.1f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((ctx.values[_s3])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s9])) - ((ctx.values[_s8])))) < (((0.05f) * ((ctx.values[_s9]))))) ? 1f : 0f)))) * (((((((ctx.values[_s6])) - ((ctx.values[_s5])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s4])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s10])) * ((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s11])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? (((1.0f) - ((ctx.values[_s12])))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((2.0f) * ((ctx.values[_s12])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.98f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s8])) + ((ctx.values[_s18])))) + ((ctx.values[_s19])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) * ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((((((ctx.values[_s20])) * (0.05f))) * ((ctx.values[_s13])))) * (((_t1 = ((ctx.values[_s22]))) != 0f ? (65.0f) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + ((((((ctx.values[_s20])) * (0.1f))) * (((_t2 = ((ctx.values[_s22]))) != 0f ? (65.0f) / _t2 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s6])) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((Math.min((((ctx.values[_s20])) * (0.8f)), 1.0f))) * (0.1f))) + (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t3 = (30.0f)) != 0f ? ((ctx.values[_s23])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (-(1.0f)))));
}
}
}
