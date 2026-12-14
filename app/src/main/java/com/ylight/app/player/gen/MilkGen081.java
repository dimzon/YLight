package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen081 {
private MilkGen081() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - intensive shader fractal [suksma comp shader mix].milk|M|init", new P0());
m.put("Flexi - intensive shader fractal [suksma comp shader mix].milk|M|frame", new P1());
m.put("Flexi - intensive shader fractal [suksma comp shader mix].milk|M|pixel", new P3());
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
private int _s25;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("j1");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("j2");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("j3");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("n");
_s8 = ctx.slotFor("n1");
_s9 = ctx.slotFor("n2");
_s10 = ctx.slotFor("q12");
_s11 = ctx.slotFor("q13");
_s12 = ctx.slotFor("q14");
_s13 = ctx.slotFor("k");
_s14 = ctx.slotFor("mid_att");
_s15 = ctx.slotFor("q5");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("warp");
_s18 = ctx.slotFor("rot");
_s19 = ctx.slotFor("w");
_s20 = ctx.slotFor("q1");
_s21 = ctx.slotFor("q2");
_s22 = ctx.slotFor("q3");
_s23 = ctx.slotFor("q4");
_s24 = ctx.slotFor("q9");
_s25 = ctx.slotFor("q10");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s2])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s4])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s6])) * (4.0f))))) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s1])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((ctx.values[_s3])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s5])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s9])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.99f))) + ((EelRuntime.sqr((((ctx.values[_s14])) * (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s13])) * (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.995f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (-(0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (-(0.46f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.sin((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.cos((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((-((ctx.values[_s7])))) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.sin((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.cos((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s8])) * (0.004f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s9])) * (0.004f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("cx1");
_s4 = ctx.slotFor("cy1");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("d");
_s8 = ctx.slotFor("dir");
_s9 = ctx.slotFor("x1");
_s10 = ctx.slotFor("y1");
_s11 = ctx.slotFor("mid");
_s12 = ctx.slotFor("x2");
_s13 = ctx.slotFor("y2");
_s14 = ctx.slotFor("treb");
_s15 = ctx.slotFor("x3");
_s16 = ctx.slotFor("y3");
_s17 = ctx.slotFor("v");
_s18 = ctx.slotFor("dx");
_s19 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s2])) * (0.618f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s2])) * (1.618f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s0])) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s2])) * (2.618f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s2])) * (3.14f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((-((ctx.values[_s11])))) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((-((ctx.values[_s2])))) * (2.618f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((-((ctx.values[_s2])))) * (1.14f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((-((ctx.values[_s14])))) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s12])))) + ((ctx.values[_s15])))) * ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((((ctx.values[_s10])) + ((ctx.values[_s13])))) + ((ctx.values[_s16])))) * ((ctx.values[_s17]))))));
}
}
}
