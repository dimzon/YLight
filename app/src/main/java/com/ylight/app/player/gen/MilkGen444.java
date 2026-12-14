package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen444 {
private MilkGen444() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/shifter - dark tides (eo.s+phat_whisps of doom mix).milk|M|frame", new P0());
m.put("affected/shifter - dark tides (eo.s+phat_whisps of doom mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bl");
_s1 = ctx.slotFor("ul");
_s2 = ctx.slotFor("rate");
_s3 = ctx.slotFor("cha");
_s4 = ctx.slotFor("gv");
_s5 = ctx.slotFor("fps");
_s6 = ctx.slotFor("monitor");
_s7 = ctx.slotFor("wave_a");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("tin");
_s10 = ctx.slotFor("tic");
_s11 = ctx.slotFor("ra");
_s12 = ctx.slotFor("treb_avg");
_s13 = ctx.slotFor("treb");
_s14 = ctx.slotFor("mid_avg");
_s15 = ctx.slotFor("mid");
_s16 = ctx.slotFor("bass_avg");
_s17 = ctx.slotFor("bass");
_s18 = ctx.slotFor("rb");
_s19 = ctx.slotFor("vav");
_s20 = ctx.slotFor("q1");
_s21 = ctx.slotFor("q2");
_s22 = ctx.slotFor("q3");
_s23 = ctx.slotFor("db");
_s24 = ctx.slotFor("it");
_s25 = ctx.slotFor("bvb");
_s26 = ctx.slotFor("bd");
_s27 = ctx.slotFor("vm");
_s28 = ctx.slotFor("swi");
_s29 = ctx.slotFor("q4");
_s30 = ctx.slotFor("iter");
_s31 = ctx.slotFor("cm");
_s32 = ctx.slotFor("q5");
_s33 = ctx.slotFor("itar");
_s34 = ctx.slotFor("cma");
_s35 = ctx.slotFor("q6");
_s36 = ctx.slotFor("decay");
_s37 = ctx.slotFor("zoom");
_s38 = ctx.slotFor("sx");
_s39 = ctx.slotFor("sy");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 7.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 11.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s0]))) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s4])) < ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s5])) > ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) + ((ctx.values[_s3])))) : ((((ctx.values[_s4])) - ((ctx.values[_s3])))))) : ((((ctx.values[_s1])) - (0.1f))))) : ((((ctx.values[_s0])) + (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.min((((ctx.values[_s8])) - ((ctx.values[_s9]))), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s12])) * (((((_t0 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t0 : 0f)) - ((ctx.values[_s11])))))) + ((((ctx.values[_s11])) * ((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s14])) * (((((_t1 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t1 : 0f)) - ((ctx.values[_s11])))))) + ((((ctx.values[_s11])) * ((ctx.values[_s15]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s16])) * (((((_t2 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t2 : 0f)) - ((ctx.values[_s11])))))) + ((((ctx.values[_s11])) * ((ctx.values[_s17]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s19])) * (((((_t3 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t3 : 0f)) - ((ctx.values[_s18])))))) + ((((((ctx.values[_s18])) * ((((((ctx.values[_s17])) + ((ctx.values[_s13])))) + ((ctx.values[_s15])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s17])) - ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s24])) + ((ctx.values[_s10])))) * (((((ctx.values[_s24])) < (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.5f) * (((_t4 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s10])) * ((((((ctx.values[_s17])) * ((ctx.values[_s18])))) + (((((((_t5 = ((ctx.values[_s10]))) != 0f ? (1.0f) / _t5 : 0f)) - ((ctx.values[_s18])))) * ((ctx.values[_s25]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s17])) - ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s27])) - ((ctx.values[_s10])))) + ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s26])) - ((ctx.values[_s27])))) > (0.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((1.0f) - ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((((ctx.values[_s30])) > (30.0f)) ? 1f : 0f)) + (((((ctx.values[_s8])) == (0.0f)) ? 1f : 0f)))) != 0f ? ((((EelRuntime.rand(ctx, 3.0f))) + (1.0f))) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((((ctx.values[_s30])) + ((ctx.values[_s10])))) * (((1.0f) - (((((ctx.values[_s30])) > (30.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((((ctx.values[_s31])) == (0.0f)) ? 1f : 0f)) != 0f ? (3.0f) : ((ctx.values[_s31]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((((ctx.values[_s33])) > (5.0f)) ? 1f : 0f)) + (((((ctx.values[_s8])) == (0.0f)) ? 1f : 0f)))) != 0f ? (((float) (int) ((((ctx.values[_s19])) * (5.0f))))) : ((ctx.values[_s34]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((((ctx.values[_s33])) + ((ctx.values[_s10])))) * (((1.0f) - (((((ctx.values[_s33])) > (5.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((float) (int) ((((ctx.values[_s19])) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", 0.97f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", 1.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", 1.0f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
}
}
}
