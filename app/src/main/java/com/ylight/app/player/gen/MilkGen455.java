package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen455 {
private MilkGen455() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/yin - 140 - Ohm to the stars.milk|M|frame", new P0());
m.put("affected/yin - 140 - Ohm to the stars.milk|M|pixel", new P1());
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
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("wave_r");
_s13 = ctx.slotFor("wave_g");
_s14 = ctx.slotFor("wave_b");
_s15 = ctx.slotFor("q1");
_s16 = ctx.slotFor("ib_a");
_s17 = ctx.slotFor("ib_r");
_s18 = ctx.slotFor("ib_g");
_s19 = ctx.slotFor("ib_b");
_s20 = ctx.slotFor("lastBeat");
_s21 = ctx.slotFor("wave_mystery");
_s22 = ctx.slotFor("wave_a");
_s23 = ctx.slotFor("phase");
_s24 = ctx.slotFor("midphase");
_s25 = ctx.slotFor("sx");
_s26 = ctx.slotFor("sy");
_s27 = ctx.slotFor("q2");
_s28 = ctx.slotFor("q3");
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
float _t13;
float _t14;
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.8f) * ((Math.abs(((float) Math.cos(((((((0.07f) * ((ctx.values[_s11])))) + (0.532f))) + (((float) Math.sin(((((0.125f) * ((ctx.values[_s11])))) + (0.789f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.8f) * ((Math.abs(((float) Math.cos(((((((0.092f) * ((ctx.values[_s11])))) + (2.1f))) + (((float) Math.sin(((((0.045f) * ((ctx.values[_s11])))) + (1.52f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.8f) * ((Math.abs(((float) Math.cos(((((((0.1f) * ((ctx.values[_s11])))) + (1.452f))) + (((float) Math.sin(((((0.112f) * ((ctx.values[_s11])))) + (2.98f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((1.0f) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((1.0f) - ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((1.0f) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((1.0f) - (((1.5f) * ((Math.min(((_t5 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s20])))) / _t5 : 0f), 1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((_t6 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s20])))) / _t6 : 0f)) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((_t7 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s3])) % _t7 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s23])) + (1.0f))) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((_t8 = (18.0f)) != 0f ? ((ctx.values[_s23])) % _t8 : 0f)) == (17.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (Math.min(((_t9 = ((ctx.values[_s1]))) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s20])))) / _t9 : 0f), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((ctx.values[_s23])) == (15.0f)) ? 1f : 0f)) * ((((((_t10 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s3])) % _t10 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? ((-(1.0f))) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((((ctx.values[_s23])) == (26.0f)) ? 1f : 0f)) * ((((((_t11 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s3])) % _t11 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? ((-(1.0f))) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((((((_t12 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s3])) % _t12 : 0f)) == (0.0f)) ? 1f : 0f)) * ((((((float) Math.cos(((_t13 = (6.0f)) != 0f ? ((ctx.values[_s11])) / _t13 : 0f)))) < ((-(0.5f)))) ? 1f : 0f)))) != 0f ? (((((_t14 = (14.0f)) != 0f ? ((((ctx.values[_s23])) + ((EelRuntime.rand(ctx, 13.0f))))) % _t14 : 0f)) + (1.0f))) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("rot");
_s7 = ctx.slotFor("sx");
_s8 = ctx.slotFor("sy");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("dx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.0f) + (((0.01f) * (((float) Math.sin(((13.28f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.1f))) * ((((ctx.values[_s4])) - (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((((((ctx.values[_s2])) == (2.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.1f))) * (((0.5f) - ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((((((ctx.values[_s2])) == (5.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.1f))) * (((0.5f) - ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((((((ctx.values[_s2])) == (4.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.1f))) * ((((ctx.values[_s5])) - (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((((ctx.values[_s2])) == (3.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - (((((((((ctx.values[_s2])) == (6.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((((((((ctx.values[_s2])) == (7.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) - (((((((((ctx.values[_s2])) == (8.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) - (((((((((ctx.values[_s2])) == (9.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((((ctx.values[_s2])) == (10.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((((((((((ctx.values[_s2])) == (11.0f)) ? 1f : 0f)) * ((Math.abs(((0.5f) - ((ctx.values[_s4])))))))) * ((EelRuntime.sgn(((0.5f) - ((ctx.values[_s4])))))))) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((((((((((((ctx.values[_s2])) == (12.0f)) ? 1f : 0f)) * ((Math.abs(((0.5f) - ((ctx.values[_s5])))))))) * ((EelRuntime.sgn(((0.5f) - ((ctx.values[_s5])))))))) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - (((((((((((((ctx.values[_s2])) == (14.0f)) ? 1f : 0f)) * ((Math.abs(((0.5f) - ((ctx.values[_s5])))))))) * ((EelRuntime.sgn(((0.5f) - ((ctx.values[_s5])))))))) * ((ctx.values[_s3])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((((((((((((ctx.values[_s2])) == (13.0f)) ? 1f : 0f)) * ((Math.abs(((0.5f) - ((ctx.values[_s4])))))))) * ((EelRuntime.sgn(((0.5f) - ((ctx.values[_s4])))))))) * ((ctx.values[_s3])))) * (0.2f)))))));
}
}
}
