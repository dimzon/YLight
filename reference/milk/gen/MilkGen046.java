package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen046 {
private MilkGen046() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. - heater core C_Phat's_class + sparks_mix.milk|M|frame", new P0());
m.put("Eo.S. - heater core C_Phat's_class + sparks_mix.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("mtime");
_s6 = ctx.slotFor("fps");
_s7 = ctx.slotFor("q7");
_s8 = ctx.slotFor("q8");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s4])) * (0.018f))) * (((_t0 = ((ctx.values[_s6]))) != 0f ? (70.0f) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s4]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(1.02f))) + ((((ctx.values[_s0])) * (10.0f)))))));
}
}
}
