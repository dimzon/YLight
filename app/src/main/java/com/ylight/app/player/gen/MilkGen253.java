package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen253 {
private MilkGen253() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Unchained - Ambrosia Mystic (Dark Heart Mix).milk|M|frame", new P0());
m.put("Rovastar & Unchained - Ambrosia Mystic (Dark Heart Mix).milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("q8");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.143f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (0.896f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) * (0.5f)))));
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
_s0 = ctx.slotFor("q8");
_s1 = ctx.slotFor("state_scalar");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("location");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("zoomexp");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (3.0f)) ? 1f : 0f)) != 0f ? ((-(0.1f))) : (((((((ctx.values[_s0])) == (2.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((((((ctx.values[_s2])) * (10.0f))) + ((ctx.values[_s3])))) + ((Math.abs(((((float) Math.pow(((1.0f) + ((ctx.values[_s4]))), (ctx.values[_s0])))) + (((_t0 = (5.0f)) != 0f ? ((((ctx.values[_s5])) * (10.0f))) % _t0 : 0f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((((0.08f) * ((ctx.values[_s1])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((0.02f) * ((ctx.values[_s1])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t1 = (((float) Math.pow((ctx.values[_s0]), (((ctx.values[_s0])) * (10.0f)))))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s4])) > (0.8f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s9]))))));
}
}
}
