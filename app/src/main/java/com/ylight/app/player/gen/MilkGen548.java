package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen548 {
private MilkGen548() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter - spincycle c.milk|M|frame", new P0());
m.put("shifter - spincycle c.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tin");
_s3 = ctx.slotFor("tic");
_s4 = ctx.slotFor("ra");
_s5 = ctx.slotFor("treb_avg");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("mid_avg");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("bass_avg");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("rb");
_s12 = ctx.slotFor("vav");
_s13 = ctx.slotFor("tt");
_s14 = ctx.slotFor("mt");
_s15 = ctx.slotFor("bt");
_s16 = ctx.slotFor("vt");
_s17 = ctx.slotFor("sz");
_s18 = ctx.slotFor("q1");
_s19 = ctx.slotFor("q2");
_s20 = ctx.slotFor("q3");
_s21 = ctx.slotFor("q4");
_s22 = ctx.slotFor("q5");
_s23 = ctx.slotFor("q6");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.min((((ctx.values[_s1])) - ((ctx.values[_s2]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s5])) * (((((_t0 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t0 : 0f)) - ((ctx.values[_s4])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s7])) * (((((_t1 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t1 : 0f)) - ((ctx.values[_s4])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s9])) * (((((_t2 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t2 : 0f)) - ((ctx.values[_s4])))))) + ((((ctx.values[_s4])) * ((ctx.values[_s10]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s12])) * (((((_t3 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t3 : 0f)) - ((ctx.values[_s11])))))) + ((((((ctx.values[_s11])) * ((((((ctx.values[_s10])) + ((ctx.values[_s6])))) + ((ctx.values[_s8])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s3])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s3])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((((ctx.values[_s3])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((((((ctx.values[_s3])) * ((((((ctx.values[_s5])) + ((ctx.values[_s7])))) + ((ctx.values[_s9])))))) * (0.33333f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s13])) * (0.629f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s13])) * (0.107f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s13])) * (0.987f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s13])) * (0.456f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s14])) * (0.654f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s14])) * (0.355f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s14])) * (0.548f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s14])) * (0.875f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s15])) * (0.687f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s15])) * (0.318f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((0.5f) + ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s15])) * (0.465f))))))))) - ((((ctx.values[_s17])) * (((float) Math.sin((((ctx.values[_s15])) * (0.526f)))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("xd");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("yd");
_s6 = ctx.slotFor("dis");
_s7 = ctx.slotFor("des");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("an");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("q4");
_s14 = ctx.slotFor("mid");
_s15 = ctx.slotFor("q5");
_s16 = ctx.slotFor("q6");
_s17 = ctx.slotFor("bass");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))), 0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.0f) - ((((ctx.values[_s6])) * (0.7071068f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.pow((ctx.values[_s7]), 8.0f))) * ((-((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.acos(EelRuntime.clamp(((_t0 = ((ctx.values[_s6]))) != 0f ? ((Math.abs((ctx.values[_s2])))) / _t0 : 0f), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((EelRuntime.sgn((ctx.values[_s2])))) * (0.07f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((EelRuntime.sgn((ctx.values[_s5])))) * (0.07f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((((EelRuntime.sgn((ctx.values[_s2])))) * ((ctx.values[_s8])))) * (0.05f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((((((EelRuntime.sgn((ctx.values[_s5])))) * ((ctx.values[_s8])))) * (0.05f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7])))) * ((-(1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s12])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s13])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))), 0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.0f) - ((((ctx.values[_s6])) * (0.7071068f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.pow((ctx.values[_s7]), 8.0f))) * ((-((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.acos(EelRuntime.clamp(((_t1 = ((ctx.values[_s6]))) != 0f ? ((Math.abs((ctx.values[_s2])))) / _t1 : 0f), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((EelRuntime.sgn((ctx.values[_s2])))) * (0.07f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((EelRuntime.sgn((ctx.values[_s5])))) * (0.07f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((((EelRuntime.sgn((ctx.values[_s2])))) * ((ctx.values[_s14])))) * (0.05f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((((((EelRuntime.sgn((ctx.values[_s5])))) * ((ctx.values[_s14])))) * (0.05f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7])))) * ((-(1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s15])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s16])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))), 0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.0f) - ((((ctx.values[_s6])) * (0.7071068f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.pow((ctx.values[_s7]), 8.0f))) * ((-((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.acos(EelRuntime.clamp(((_t2 = ((ctx.values[_s6]))) != 0f ? ((Math.abs((ctx.values[_s2])))) / _t2 : 0f), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((EelRuntime.sgn((ctx.values[_s2])))) * (0.07f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((EelRuntime.sgn((ctx.values[_s5])))) * (0.07f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((((EelRuntime.sgn((ctx.values[_s2])))) * ((ctx.values[_s17])))) * (0.05f))) * (((float) Math.cos((ctx.values[_s9])))))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((((((((EelRuntime.sgn((ctx.values[_s5])))) * ((ctx.values[_s17])))) * (0.05f))) * (((float) Math.sin((ctx.values[_s9])))))) * ((ctx.values[_s7])))) * ((-(1.0f)))))))));
}
}
}
