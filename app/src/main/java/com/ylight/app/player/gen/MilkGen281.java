package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen281 {
private MilkGen281() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Parallel Universe.milk|M|frame", new P0());
m.put("Rovastar - Parallel Universe.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("xwave_a");
_s3 = ctx.slotFor("ib_b");
_s4 = ctx.slotFor("ib_r");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("q8");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("q7");
_s9 = ctx.slotFor("q6");
_s10 = ctx.slotFor("warp");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("treb_att");
_s13 = ctx.slotFor("q5");
_s14 = ctx.slotFor("monitor");
_s15 = ctx.slotFor("ib_g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (2.314f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.7f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (1.867f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s5])) > (1.2f)) ? 1f : 0f)) != 0f ? (((2.0f) * ((ctx.values[_s5])))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) > (1.2f)) ? 1f : 0f)) != 0f ? (((2.0f) * ((ctx.values[_s7])))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((ctx.values[_s5])) + ((ctx.values[_s7])))) > (2.3f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + ((ctx.values[_s7])))) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((ctx.values[_s11])) + ((ctx.values[_s12])))) > (2.8f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s13]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("myx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("myy");
_s4 = ctx.slotFor("q1");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("dy");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("q6");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.1f) * (((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.05f) * ((((ctx.values[_s0])) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * ((Math.abs(((float) Math.sin(((50.0f) * ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s4])) * ((Math.abs(((float) Math.sin(((50.0f) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((0.2f) * ((ctx.values[_s4])))) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((0.2f) * ((ctx.values[_s4])))) * ((ctx.values[_s9]))))));
}
}
}
