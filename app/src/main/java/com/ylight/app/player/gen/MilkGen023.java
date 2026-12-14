package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen023 {
private MilkGen023() {}
public static void register(Map<String, Eel.Program> m) {
m.put("BrainStain-Blackwidow.milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_x");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_y");
_s3 = ctx.slotFor("wave_r");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("rot");
_s7 = ctx.slotFor("decay");
_s8 = ctx.slotFor("frame");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("bass_att");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.0f) * (((((0.0f) * (((float) Math.sin(((2.121f) * ((ctx.values[_s1])))))))) + (((0.0f) * (((float) Math.sin(((1.621f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.0f) * (((((0.0f) * (((float) Math.sin(((1.742f) * ((ctx.values[_s1])))))))) + (((0.0f) * (((float) Math.sin(((2.322f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.5f) * (((((0.5f) * (((float) Math.sin(((0.823f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.916f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.5f) * (((((0.5f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.023f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.5f) * (((((0.5f) * (((float) Math.sin(((0.808f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.949f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.01f) * (((float) Math.sin((((ctx.values[_s1])) + (0.01f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) - (((0.0f) * ((((((_t0 = (30.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((((ctx.values[_s10])) - (1.0f))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.023f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s1]))))))))))))))));
}
}
}
