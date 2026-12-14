package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen176 {
private MilkGen176() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Illusion & Boz - Hot Air Balloon.milk|M|frame", new P0());
m.put("Illusion & Boz - Hot Air Balloon.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("sx");
_s5 = ctx.slotFor("bass");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.138f) * (((((0.19f) * (((float) Math.sin(((0.633f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.245f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.355f) * (((((0.57f) * (((float) Math.sin(((0.37f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.156f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.322f) * (((((0.601f) * (((float) Math.sin(((0.74f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.12f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((_t0 = (4.0f)) != 0f ? (((0.123f) * ((ctx.values[_s5])))) / _t0 : 0f))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.01f) + (((0.03f) * ((ctx.values[_s0]))))))));
}
}
}
