package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen110 {
private MilkGen110() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi, fishbrain + Martin - witchery.milk|M|init", new P0());
m.put("Flexi, fishbrain + Martin - witchery.milk|M|frame", new P1());
m.put("Flexi, fishbrain + Martin - witchery.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c_x");
_s1 = ctx.slotFor("c_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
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
_s0 = ctx.slotFor("aspectx");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("aspecty");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("warp");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("vol");
_s11 = ctx.slotFor("m");
_s12 = ctx.slotFor("monitor");
_s13 = ctx.slotFor("res");
_s14 = ctx.slotFor("beat");
_s15 = ctx.slotFor("diff");
_s16 = ctx.slotFor("fps");
_s17 = ctx.slotFor("r");
_s18 = ctx.slotFor("c_x");
_s19 = ctx.slotFor("c_y");
_s20 = ctx.slotFor("v");
_s21 = ctx.slotFor("q3");
_s22 = ctx.slotFor("q4");
_s23 = ctx.slotFor("q5");
_s24 = ctx.slotFor("q6");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s7])) * (8.0f))) + ((((ctx.values[_s8])) * (5.0f))))) + ((((ctx.values[_s9])) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) * (0.96f))) + ((((ctx.values[_s10])) * (0.06f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s10])) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s13]))) ? 1f : 0f)) * (((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)))) * (((((ctx.values[_s10])) > (10.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((1.0f) - ((ctx.values[_s14])))) * ((ctx.values[_s15])))) + ((((ctx.values[_s14])) * ((((ctx.values[_s10])) - ((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s14])) * ((((ctx.values[_s10])) + ((((ctx.values[_s11])) * (0.15f))))))) + (((((1.0f) - ((ctx.values[_s14])))) * ((((ctx.values[_s13])) - (((_t0 = ((ctx.values[_s16]))) != 0f ? (((((0.15f) + ((((ctx.values[_s15])) * (0.03f))))) * (60.0f))) / _t0 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (Math.max(0.0f, (ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s14])) != 0f ? (((((0.02f) * ((((EelRuntime.rand(ctx, 200.0f))) - (100.0f))))) * (0.01f))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s14])) != 0f ? (((0.5f) + (((((0.5f) * ((((EelRuntime.rand(ctx, 200.0f))) - (100.0f))))) * (0.01f))))) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s14])) != 0f ? (((0.5f) + (((((0.5f) * ((((EelRuntime.rand(ctx, 200.0f))) - (100.0f))))) * (0.01f))))) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s14])) != 0f ? (((0.035f) + (((((0.025f) * ((((EelRuntime.rand(ctx, 200.0f))) - (100.0f))))) * (0.01f))))) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s14]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("q4");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("q5");
_s6 = ctx.slotFor("v");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.pow(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) - ((ctx.values[_s1])))))) + ((EelRuntime.sqr((((ctx.values[_s2])) - ((ctx.values[_s3])))))))))), 0.5f))) - (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * ((((ctx.values[_s0])) - ((ctx.values[_s1])))))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s6])) * ((((ctx.values[_s2])) - ((ctx.values[_s3])))))) * ((ctx.values[_s4]))))));
}
}
}
