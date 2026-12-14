package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen099 {
private MilkGen099() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - science-fraction.milk|M|init", new P0());
m.put("Flexi - science-fraction.milk|M|pixel", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("y1");
_s2 = ctx.slotFor("x2");
_s3 = ctx.slotFor("y2");
_s4 = ctx.slotFor("x3");
_s5 = ctx.slotFor("y3");
_s6 = ctx.slotFor("x4");
_s7 = ctx.slotFor("y4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.5f)));
}
}
public static final class P3 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("d");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("t");
_s6 = ctx.slotFor("fps");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("q13");
_s9 = ctx.slotFor("q11");
_s10 = ctx.slotFor("q10");
_s11 = ctx.slotFor("w");
_s12 = ctx.slotFor("v");
_s13 = ctx.slotFor("X2");
_s14 = ctx.slotFor("Y2");
_s15 = ctx.slotFor("X1");
_s16 = ctx.slotFor("Y1");
_s17 = ctx.slotFor("dx1");
_s18 = ctx.slotFor("dy1");
_s19 = ctx.slotFor("dx2");
_s20 = ctx.slotFor("dy2");
_s21 = ctx.slotFor("dx");
_s22 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s0])) - (0.5f))) * ((((ctx.values[_s0])) - (0.5f))))) + ((((((ctx.values[_s1])) - (0.5f))) * ((((ctx.values[_s1])) - (0.5f)))))))))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((20.0f) - ((((ctx.values[_s3])) * (20.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((_t0 = ((ctx.values[_s6]))) != 0f ? ((((((ctx.values[_s7])) - (1.0f))) * (0.005f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s8])) * (200.0f))) + (((float) Math.sin((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s8])) * (50.0f))) + (((float) Math.sin((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s0])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s1])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((float) Math.sin((ctx.values[_s11])))) * ((ctx.values[_s13])))) - (((((float) Math.cos((ctx.values[_s11])))) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((float) Math.cos((ctx.values[_s11])))) * ((ctx.values[_s13])))) + (((((float) Math.sin((ctx.values[_s11])))) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.01f) * (((((float) Math.cos((((((((-((ctx.values[_s0])))) + ((ctx.values[_s1])))) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) + (((float) Math.sin((((((((ctx.values[_s0])) + ((ctx.values[_s1])))) * ((ctx.values[_s4])))) + ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.01f) * (((((float) Math.cos((((((((ctx.values[_s0])) - ((ctx.values[_s1])))) * ((ctx.values[_s4])))) - ((ctx.values[_s5])))))) + (((float) Math.sin((((((((-((ctx.values[_s0])))) - ((ctx.values[_s1])))) * ((ctx.values[_s4])))) - ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((float) Math.sin((-((ctx.values[_s11])))))) * ((ctx.values[_s17])))) - (((((float) Math.cos((-((ctx.values[_s11])))))) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((float) Math.cos((-((ctx.values[_s11])))))) * ((ctx.values[_s17])))) + (((((float) Math.sin((-((ctx.values[_s11])))))) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s12])) * ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s12])) * ((ctx.values[_s20]))))));
}
}
}
