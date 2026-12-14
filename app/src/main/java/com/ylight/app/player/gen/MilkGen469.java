package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen469 {
private MilkGen469() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN + Flexi - witchcraft unleashed.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("db");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bb");
_s5 = ctx.slotFor("dt");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("tt");
_s8 = ctx.slotFor("dm");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("mm");
_s11 = ctx.slotFor("q13");
_s12 = ctx.slotFor("q14");
_s13 = ctx.slotFor("w");
_s14 = ctx.slotFor("q16");
_s15 = ctx.slotFor("q11");
_s16 = ctx.slotFor("q12");
_s17 = ctx.slotFor("q17");
_s18 = ctx.slotFor("q18");
_s19 = ctx.slotFor("q15");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.001f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.98f))) + ((((ctx.values[_s3])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((ctx.values[_s2])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.98f))) + ((((ctx.values[_s6])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.98f))) + ((((ctx.values[_s9])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s8])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.5f) + (((((float) Math.sin((((((ctx.values[_s4])) - ((ctx.values[_s10])))) * (0.1f))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((((float) Math.sin((((((ctx.values[_s7])) - ((ctx.values[_s10])))) * (0.1f))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s4])) - ((ctx.values[_s7])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.5f) - ((((((ctx.values[_s2])) - ((ctx.values[_s5])))) * (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sin((-((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((float) Math.cos((-((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t0 = ((ctx.values[_s14]))) != 0f ? (1.0f) / _t0 : 0f))));
}
}
}
