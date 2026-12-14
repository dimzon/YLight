package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen081 {
private MilkGen081() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - infused with the spiral.milk|M|init", new P0());
m.put("Flexi - infused with the spiral.milk|M|frame", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("j1");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("j2");
_s5 = ctx.slotFor("mid");
_s6 = ctx.slotFor("j3");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("n");
_s9 = ctx.slotFor("n1");
_s10 = ctx.slotFor("n2");
_s11 = ctx.slotFor("q2");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("q4");
_s14 = ctx.slotFor("k");
_s15 = ctx.slotFor("mid_att");
_s16 = ctx.slotFor("q5");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("warp");
_s19 = ctx.slotFor("rot");
_s20 = ctx.slotFor("aspectx");
_s21 = ctx.slotFor("q9");
_s22 = ctx.slotFor("aspecty");
_s23 = ctx.slotFor("q10");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.4f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s3])) * (4.0f))))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s5])) * (4.0f))))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.95f))) + ((((EelRuntime.sqr((((ctx.values[_s7])) * (4.0f))))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((ctx.values[_s2])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s4])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s6])) * (0.0052f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s9])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s10])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s14])) * (0.99f))) + ((EelRuntime.sqr((((ctx.values[_s15])) * (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s14])) * (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0016f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (-(0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
}
}
}
