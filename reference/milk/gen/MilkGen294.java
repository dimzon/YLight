package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen294 {
private MilkGen294() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & Che - Inside The House Of Nil.milk|M|frame", new P0());
m.put("Rozzor & Che - Inside The House Of Nil.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("slowtime");
_s1 = ctx.slotFor("beat");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("vol_now");
_s8 = ctx.slotFor("frame");
_s9 = ctx.slotFor("vol_mean");
_s10 = ctx.slotFor("ib_r");
_s11 = ctx.slotFor("ib_g");
_s12 = ctx.slotFor("ib_b");
_s13 = ctx.slotFor("mv_r");
_s14 = ctx.slotFor("mv_g");
_s15 = ctx.slotFor("mv_b");
_s16 = ctx.slotFor("redneg");
_s17 = ctx.slotFor("greenneg");
_s18 = ctx.slotFor("blueneg");
_s19 = ctx.slotFor("wave_r");
_s20 = ctx.slotFor("wave_g");
_s21 = ctx.slotFor("wave_b");
_s22 = ctx.slotFor("dx");
_s23 = ctx.slotFor("dy");
_s24 = ctx.slotFor("q1");
_s25 = ctx.slotFor("q2");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((0.4f) * ((ctx.values[_s3])))) + (((0.1f) * ((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((_t0 = (50.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s9])) - (((0.5f) * ((((ctx.values[_s9])) - ((ctx.values[_s7])))))))) : (((0.1f) * ((((((ctx.values[_s9])) * (9.0f))) + ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s7])) > (((1.5f) * ((ctx.values[_s9]))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (-((Math.abs(((float) Math.cos((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.cos((ctx.values[_s2])))) * ((EelRuntime.sgn(((float) Math.cos((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (Math.abs(((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.cos((ctx.values[_s0])))) * ((EelRuntime.sgn(((float) Math.cos((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s13])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s14])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s15])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s16])) != 0f ? (((((EelRuntime.nz((ctx.values[_s17])) || EelRuntime.nz((ctx.values[_s18]))) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s13])))))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s17])) != 0f ? (((((((((ctx.values[_s17])) + ((ctx.values[_s18])))) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s14])))))) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s18])) != 0f ? (((1.0f) + ((ctx.values[_s15])))) : ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.sin((((ctx.values[_s0])) * (1.234f))))) * (0.0125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.cos((((ctx.values[_s0])) * (0.9666f))))) * (0.0125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s21]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q2");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("ang");
_s6 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.0f) + ((((((((((float) Math.sin(((1.7f) * ((ctx.values[_s0])))))) > ((-(0.5f)))) ? 1f : 0f)) * (0.1f))) * (((float) Math.sin(((((((2.0f) * ((ctx.values[_s0])))) + (((0.027f) * ((ctx.values[_s1])))))) + (((((((4.0f) * (((1.0f) + (((float) Math.sin(((((0.7f) * ((ctx.values[_s2])))) + ((ctx.values[_s0])))))))))) * (((float) Math.sin(((((0.05f) * ((ctx.values[_s0])))) + ((ctx.values[_s2])))))))) * ((ctx.values[_s3]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((0.1f) * (((float) Math.sin((ctx.values[_s0])))))) * (((float) Math.sin(((((((2.3f) * ((ctx.values[_s0])))) + (((0.027f) * ((ctx.values[_s1])))))) + (((((2.0f) * (((float) Math.sin(((((0.07f) * ((ctx.values[_s1])))) + (((1.2f) * ((ctx.values[_s2])))))))))) * ((((ctx.values[_s3])) + (((float) Math.sin((((ctx.values[_s2])) + ((((((((((((float) Math.sin((ctx.values[_s0])))) > (0.0f)) ? 1f : 0f)) * (4.0f))) * (((float) Math.sin((ctx.values[_s0])))))) * ((ctx.values[_s5]))))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((float) Math.sin(((((1.2f) * ((ctx.values[_s0])))) + (1.3f))))) > ((-(0.5f)))) ? 1f : 0f)) * ((ctx.values[_s6]))))));
}
}
}
