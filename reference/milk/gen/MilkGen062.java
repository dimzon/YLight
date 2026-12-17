package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen062 {
private MilkGen062() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi + Martin - astral projection.milk|M|init", new P0());
m.put("Flexi + Martin - astral projection.milk|M|frame", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("vvb");
_s5 = ctx.slotFor("vvm");
_s6 = ctx.slotFor("vvt");
_s7 = ctx.slotFor("vb");
_s8 = ctx.slotFor("vm");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("vt");
_s11 = ctx.slotFor("q2");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("v");
_s14 = ctx.slotFor("d");
_s15 = ctx.slotFor("bb");
_s16 = ctx.slotFor("mm");
_s17 = ctx.slotFor("tt");
_s18 = ctx.slotFor("q4");
_s19 = ctx.slotFor("q5");
_s20 = ctx.slotFor("q6");
_s21 = ctx.slotFor("time");
_s22 = ctx.slotFor("q9");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.1f) * ((((ctx.values[_s1])) - ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) < (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s7])))) * (((float) Math.pow((ctx.values[_s1]), 2.0f))))) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s4])))) * ((ctx.values[_s7])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s8])))) * (((float) Math.pow((ctx.values[_s9]), 2.0f))))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s5])))) * ((ctx.values[_s8])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) * (0.85f))) + (((((((1.0f) - ((ctx.values[_s10])))) * (((float) Math.pow((ctx.values[_s2]), 2.0f))))) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.95f))) + (((((((1.0f) - ((ctx.values[_s6])))) * ((ctx.values[_s10])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s4])) - ((ctx.values[_s6])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) + ((((ctx.values[_s4])) * ((ctx.values[_s13])))))) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s16])) + ((((ctx.values[_s5])) * ((ctx.values[_s13])))))) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) + ((((ctx.values[_s6])) * ((ctx.values[_s13])))))) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((Math.abs((ctx.values[_s3])))) > (0.02f)) ? 1f : 0f)) != 0f ? (0.99f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s21])) * (0.14f)))))))))));
}
}
}
