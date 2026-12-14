package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen549 {
private MilkGen549() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter - tadpole evolution (static mix).milk|M|frame", new P0());
m.put("shifter - tadpole evolution (static mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tin");
_s3 = ctx.slotFor("tic");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("mid_att");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("ra");
_s9 = ctx.slotFor("treb_avg");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("mid_avg");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("bass_avg");
_s14 = ctx.slotFor("bass");
_s15 = ctx.slotFor("vav");
_s16 = ctx.slotFor("tt");
_s17 = ctx.slotFor("mt");
_s18 = ctx.slotFor("bt");
_s19 = ctx.slotFor("vt");
_s20 = ctx.slotFor("slide");
_s21 = ctx.slotFor("sp");
_s22 = ctx.slotFor("toc");
_s23 = ctx.slotFor("q1");
_s24 = ctx.slotFor("q2");
_s25 = ctx.slotFor("q3");
_s26 = ctx.slotFor("q4");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.min((((ctx.values[_s1])) - ((ctx.values[_s2]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) * (0.333333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t0 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t0 : 0f)) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s9])) * (((((_t1 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t1 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s10]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s11])) * (((((_t2 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t2 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s13])) * (((((_t3 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t3 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s14]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s15])) * (((((_t4 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t4 : 0f)) - ((ctx.values[_s8])))))) + ((((((ctx.values[_s8])) * ((((((ctx.values[_s14])) + ((ctx.values[_s10])))) + ((ctx.values[_s12])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((((ctx.values[_s3])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((((ctx.values[_s3])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s3])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s3])) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((Math.abs((((ctx.values[_s15])) - ((ctx.values[_s20])))))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((ctx.values[_s20])) > ((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s20])) - ((((ctx.values[_s3])) * ((ctx.values[_s21])))))) : ((((ctx.values[_s20])) + ((((ctx.values[_s3])) * ((ctx.values[_s21])))))))) + (((((((1.0f) - ((ctx.values[_s22])))) * ((ctx.values[_s15])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s19])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (4.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s15])) * (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s19]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("ti");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("mod");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("xsec");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("ysec");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("sx");
_s14 = ctx.slotFor("q4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * ((-(0.6f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((ctx.values[_s2])) + ((ctx.values[_s1])))) * (6.2832f))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s5])) > ((ctx.values[_s4]))) ? 1f : 0f)) * (((((ctx.values[_s5])) < (((1.0f) - ((ctx.values[_s4]))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s4]))) ? 1f : 0f)) * (((((ctx.values[_s7])) < (((1.0f) - ((ctx.values[_s4]))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s6])) + ((ctx.values[_s8])))) != 0f ? ((ctx.values[_s9])) : (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s6])) + ((ctx.values[_s8])))) != 0f ? ((ctx.values[_s10])) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s6])) + ((ctx.values[_s8])))) != 0f ? ((ctx.values[_s11])) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s6])) + ((ctx.values[_s8])))) != 0f ? (((0.9f) + ((ctx.values[_s12])))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((1.0f) - (((2.0f) * (((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f)))))) * (((1.0f) - (((2.0f) * (((((ctx.values[_s7])) > (0.5f)) ? 1f : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s6])) + ((ctx.values[_s8])))) != 0f ? ((ctx.values[_s3])) : ((((ctx.values[_s14])) * ((ctx.values[_s4]))))))));
}
}
}
