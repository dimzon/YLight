package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen458 {
private MilkGen458() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/yin - 300 - Daydreamer.milk|M|frame", new P0());
m.put("affected/yin - 300 - Daydreamer.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("warp");
_s2 = ctx.slotFor("ib_size");
_s3 = ctx.slotFor("ib_a");
_s4 = ctx.slotFor("ob_size");
_s5 = ctx.slotFor("FPS");
_s6 = ctx.slotFor("ob_a");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("bass");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("c1");
_s13 = ctx.slotFor("c2");
_s14 = ctx.slotFor("ob_r");
_s15 = ctx.slotFor("ob_g");
_s16 = ctx.slotFor("ob_b");
_s17 = ctx.slotFor("q1");
_s18 = ctx.slotFor("q2");
_s19 = ctx.slotFor("q3");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.01f) + (((0.02f) * (((_t0 = (100.0f)) != 0f ? ((ctx.values[_s5])) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.min(((((0.99f) * ((ctx.values[_s7])))) + (((0.01f) * ((((((ctx.values[_s8])) + ((ctx.values[_s9])))) + ((ctx.values[_s10]))))))), 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((0.333f) * ((((ctx.values[_s7])) + (1.0f))))) * ((ctx.values[_s11])))) + (3.34f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((0.87f) * ((ctx.values[_s11])))) + (2.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.abs(((float) Math.cos((((ctx.values[_s12])) + (((float) Math.sin((ctx.values[_s13]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (Math.abs(((float) Math.sin((((ctx.values[_s12])) + (((float) Math.cos((ctx.values[_s13]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.abs(((float) Math.sin((((ctx.values[_s12])) + (((float) Math.sin((ctx.values[_s13]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.18f) * (((float) Math.cos(((((((0.354f) * ((ctx.values[_s11])))) + (0.54f))) + (((float) Math.cos(((((0.521f) * ((ctx.values[_s11])))) + (1.432f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0.075f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sqrt(Math.max(0f, ((0.995f) * (((((0.5f) * ((ctx.values[_s11])))) - (((float) (int) (((0.5f) * ((ctx.values[_s11])))))))))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((((((ctx.values[_s1])) < (0.45f)) ? 1f : 0f)) * ((EelRuntime.sqr(((1.0f) - (((_t0 = (0.45f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)))))))) * (5.0f)))))));
}
}
}
