package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen328 {
private MilkGen328() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen + Unchained - Psychedelic Flower Kung Fu (Corrupt).milk|M|frame", new P0());
m.put("Stahlregen + Unchained - Psychedelic Flower Kung Fu (Corrupt).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("count");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("aspectx");
_s5 = ctx.slotFor("q4");
_s6 = ctx.slotFor("aspecty");
_s7 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (9.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) + (1.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("timer_a");
_s2 = ctx.slotFor("timer_b");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("ripple_x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("ripple_y");
_s9 = ctx.slotFor("rad");
_s10 = ctx.slotFor("mid_att");
_s11 = ctx.slotFor("ripple_r");
_s12 = ctx.slotFor("ripple");
_s13 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((10.0f) * (((float) Math.sin((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((10.0f) * (((float) Math.sin((((ctx.values[_s0])) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s1])))) - ((ctx.values[_s2])))))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos((((((ctx.values[_s6])) * ((ctx.values[_s1])))) - ((ctx.values[_s2])))))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.cos((((((ctx.values[_s9])) * ((ctx.values[_s2])))) - ((ctx.values[_s1])))))) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s5])) + ((ctx.values[_s8])))) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s12])) * (0.1f)))))));
}
}
}
