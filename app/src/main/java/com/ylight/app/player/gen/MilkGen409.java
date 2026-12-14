package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen409 {
private MilkGen409() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Rovastar & Zylot - Crystal Ball (Many Visions Mix).milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_a");
_s2 = ctx.slotFor("oldq8");
_s3 = ctx.slotFor("fps");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("mid_att");
_s10 = ctx.slotFor("q8");
_s11 = ctx.slotFor("q7");
_s12 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s2])) + (((3.0E-4f) * (((_t0 = ((ctx.values[_s3]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s4])))))) + (((0.4f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.003f) * (((_t1 = ((ctx.values[_s3]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s4])))))) + (((0.4f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7])))))) + (((0.1f) * ((ctx.values[_s8])))))) + (((0.1f) * ((ctx.values[_s9]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) + (((0.005f) * ((ctx.values[_s11]))))))));
}
}
}
