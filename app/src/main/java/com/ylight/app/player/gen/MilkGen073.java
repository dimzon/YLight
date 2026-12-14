package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen073 {
private MilkGen073() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - braggadocio.milk|M|init", new P0());
m.put("Flexi - braggadocio.milk|M|frame", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("cl2");
_s1 = ctx.slotFor("q7");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("q1");
_s5 = ctx.slotFor("vvb");
_s6 = ctx.slotFor("vvm");
_s7 = ctx.slotFor("vvt");
_s8 = ctx.slotFor("vb");
_s9 = ctx.slotFor("wb");
_s10 = ctx.slotFor("vm");
_s11 = ctx.slotFor("mid");
_s12 = ctx.slotFor("vt");
_s13 = ctx.slotFor("wt");
_s14 = ctx.slotFor("q2");
_s15 = ctx.slotFor("q3");
_s16 = ctx.slotFor("v");
_s17 = ctx.slotFor("d");
_s18 = ctx.slotFor("bb");
_s19 = ctx.slotFor("mm");
_s20 = ctx.slotFor("tt");
_s21 = ctx.slotFor("q4");
_s22 = ctx.slotFor("q5");
_s23 = ctx.slotFor("q6");
_s24 = ctx.slotFor("decay");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0E-4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.1f) * ((((ctx.values[_s2])) - ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s7])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s8])))) * (((float) Math.pow((ctx.values[_s2]), 2.0f))))) * (0.0011f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s5])))) * ((ctx.values[_s8])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) * (0.65f))) + (((((((1.0f) - ((ctx.values[_s9])))) * ((ctx.values[_s8])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s10])))) * (((float) Math.pow((ctx.values[_s11]), 2.0f))))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s6])))) * ((ctx.values[_s10])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s12])))) * (((float) Math.pow((ctx.values[_s3]), 2.0f))))) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s7])))) * ((ctx.values[_s12])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.65f))) + (((((((1.0f) - ((ctx.values[_s13])))) * ((ctx.values[_s12])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-((((((((ctx.values[_s5])) - ((ctx.values[_s9])))) - ((ctx.values[_s7])))) + ((ctx.values[_s13])))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.min(((0.5f) + ((((ctx.values[_s5])) * (15.0f)))), 1.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.min(((0.5f) + ((((ctx.values[_s7])) * (15.0f)))), 1.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s18])) + ((((ctx.values[_s5])) * ((ctx.values[_s16])))))) - ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s19])) + ((((ctx.values[_s6])) * ((ctx.values[_s16])))))) - ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s20])) + ((((ctx.values[_s7])) * ((ctx.values[_s16])))))) - ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.0f)));
}
}
}
