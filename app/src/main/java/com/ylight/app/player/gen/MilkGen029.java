package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen029 {
private MilkGen029() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. + Phat - CAT Scan (Nirvana flux).milk|M|frame", new P0());
m.put("Eo.S. + Phat - CAT Scan (Nirvana flux).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("mtime");
_s5 = ctx.slotFor("q7");
_s6 = ctx.slotFor("q8");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("g");
_s9 = ctx.slotFor("b");
_s10 = ctx.slotFor("q1");
_s11 = ctx.slotFor("q2");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("mv_x");
_s14 = ctx.slotFor("mv_y");
_s15 = ctx.slotFor("mv_a");
_s16 = ctx.slotFor("decay");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((ctx.values[_s3])) * (0.018f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s4])) * (0.3f))) + (0.0f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((float) Math.sin((((((ctx.values[_s4])) * (0.3f))) + (2.1f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((((((ctx.values[_s4])) * (0.3f))) + (4.2f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((float) Math.sin((((ctx.values[_s4])) * (0.25f))))) * (6.0f))) + (9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((float) Math.sin((((ctx.values[_s4])) * (0.25f))))) * (6.0f))) + (9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((1.0f) - (((((((((float) Math.sin((((ctx.values[_s4])) * (0.25f))))) * (0.5f))) + (0.5f))) * (0.7f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((1.0f) - (((((((((float) Math.sin((((ctx.values[_s4])) * (0.25f))))) * (0.5f))) + (0.5f))) * (0.01f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("flux");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin((((ctx.values[_s0])) * (0.3f))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(1.02f))) + ((((ctx.values[_s2])) * (((9.0f) + ((ctx.values[_s1]))))))))));
}
}
}
