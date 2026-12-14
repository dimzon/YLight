package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen456 {
private MilkGen456() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/yin - 160 - Controversial.milk|M|init", new P0());
m.put("affected/yin - 160 - Controversial.milk|M|frame", new P1());
m.put("affected/yin - 160 - Controversial.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sure");
_s1 = ctx.slotFor("interval");
_s2 = ctx.slotFor("lastbeat");
_s3 = ctx.slotFor("frame");
_s4 = ctx.slotFor("FPS");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("pbass");
_s7 = ctx.slotFor("dbass");
_s8 = ctx.slotFor("maxdbass");
_s9 = ctx.slotFor("beat");
_s10 = ctx.slotFor("cheat");
_s11 = ctx.slotFor("q1");
_s12 = ctx.slotFor("warp");
_s13 = ctx.slotFor("q8");
_s14 = ctx.slotFor("lastBeat");
_s15 = ctx.slotFor("q7");
_s16 = ctx.slotFor("aa");
_s17 = ctx.slotFor("wave_g");
_s18 = ctx.slotFor("wave_b");
_s19 = ctx.slotFor("curang");
_s20 = ctx.slotFor("curscale");
_s21 = ctx.slotFor("cursc");
_s22 = ctx.slotFor("sx");
_s23 = ctx.slotFor("sy");
_s24 = ctx.slotFor("decay");
_s25 = ctx.slotFor("ob_a");
_s26 = ctx.slotFor("ib_a");
_s27 = ctx.slotFor("q6");
_s28 = ctx.slotFor("q5");
_s29 = ctx.slotFor("wave_x");
_s30 = ctx.slotFor("wave_y");
_s31 = ctx.slotFor("rot");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
float _t8;
float _t9;
float _t10;
float _t11;
float _t12;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.6f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (40.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s4])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t0 = ((ctx.values[_s4]))) != 0f ? ((((ctx.values[_s5])) - ((ctx.values[_s6])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s7])) > (((0.6f) * ((ctx.values[_s8]))))) ? 1f : 0f)) * (((((((ctx.values[_s3])) - ((ctx.values[_s2])))) > (((_t1 = (3.0f)) != 0f ? ((ctx.values[_s4])) / _t1 : 0f))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s9])) * (((((Math.abs((((ctx.values[_s3])) - ((((ctx.values[_s1])) + ((ctx.values[_s2])))))))) < (((_t2 = (5.0f)) != 0f ? ((ctx.values[_s4])) / _t2 : 0f))) ? 1f : 0f)))) != 0f ? ((Math.min(((0.095f) + ((ctx.values[_s0]))), 1.0f))) : ((((((ctx.values[_s9])) * ((((ctx.values[_s0])) - (0.095f))))) + (((((((1.0f) - ((ctx.values[_s9])))) * ((ctx.values[_s0])))) * (0.9996f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.max(0.5f, (ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((ctx.values[_s3])) > ((((((ctx.values[_s2])) + ((ctx.values[_s1])))) + (((float) (int) (((_t3 = (10.0f)) != 0f ? ((ctx.values[_s4])) / _t3 : 0f))))))) ? 1f : 0f)) * (((((ctx.values[_s0])) > (0.91f)) ? 1f : 0f)))) != 0f ? (1.0f) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s10])) != 0f ? (1.0f) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s10])) != 0f ? (((0.95f) * ((ctx.values[_s0])))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((((ctx.values[_s8])) * (0.999f)), (ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max(0.012f, (ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.min(0.02f, (ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s9])) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s2])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s9])) != 0f ? ((((ctx.values[_s3])) - ((((ctx.values[_s10])) * (((float) (int) (((_t4 = (10.0f)) != 0f ? ((ctx.values[_s4])) / _t4 : 0f)))))))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t5 = ((ctx.values[_s4]))) != 0f ? (55.0f) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.min(((_t6 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s14])))) / _t6 : 0f), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((0.97f) * ((ctx.values[_s19])))) - ((((((((ctx.values[_s11])) * (((0.4f) + (((_t7 = (100.0f)) != 0f ? ((((Math.max((ctx.values[_s5]), 1.5f))) * ((EelRuntime.rand(ctx, 20.0f))))) / _t7 : 0f)))))) * ((((-(1.0f))) + (((2.0f) * (((_t8 = (2.0f)) != 0f ? ((ctx.values[_s16])) % _t8 : 0f)))))))) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((1.0f) + (((0.97f) * ((ctx.values[_s20])))))) + ((((((ctx.values[_s13])) * (0.3f))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((1.0f) - ((((ctx.values[_s21])) - (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((1.0f) - (((0.2f) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((0.2f) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.3f) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((((_t9 = (4.0f)) != 0f ? ((ctx.values[_s16])) % _t9 : 0f)) < (2.0f)) ? 1f : 0f)) * ((((((((_t10 = (2.0f)) != 0f ? ((ctx.values[_s16])) % _t10 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((((((_t11 = (4.0f)) != 0f ? ((ctx.values[_s16])) % _t11 : 0f)) > (1.0f)) ? 1f : 0f)) * ((((((((_t12 = (2.0f)) != 0f ? ((ctx.values[_s16])) % _t12 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.5f) + (((((0.03f) * ((ctx.values[_s15])))) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((0.5f) + (((((0.03f) * ((ctx.values[_s15])))) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s19]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("q8");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("q7");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) - ((((ctx.values[_s1])) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((((((0.1f) * ((ctx.values[_s3])))) * (((((ctx.values[_s4])) < (0.7f)) ? 1f : 0f)))) * (((1.0f) + (((0.5f) * (((1.0f) - ((ctx.values[_s5]))))))))))))));
}
}
}
