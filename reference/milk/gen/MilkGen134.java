package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen134 {
private MilkGen134() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Liquid Beats (janky ripple warp reflecto).milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.2f) * (((((0.9f) * (((float) Math.sin(((((2.753f) * ((ctx.values[_s1])))) + (0.0f))))))) + (((0.4f) * (((float) Math.sin(((((2.315f) * ((ctx.values[_s1])))) + (1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.1f) * (((((0.9f) * (((float) Math.sin(((((3.183f) * ((ctx.values[_s1])))) + (3.0f))))))) + (((0.4f) * (((float) Math.sin(((((2.006f) * ((ctx.values[_s1])))) + (4.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.1f) * (((((0.9f) * (((float) Math.sin(((((2.393f) * ((ctx.values[_s1])))) + (5.0f))))))) + (((0.4f) * (((float) Math.sin(((((2.733f) * ((ctx.values[_s1])))) + (2.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.013f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.02f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.471f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.297f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.379f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.351f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.02f) * (((((((float) Math.sin((((ctx.values[_s1])) * (2.134f))))) + (((float) Math.sin((((ctx.values[_s1])) * (1.7134f))))))) + (((float) Math.sin((((ctx.values[_s1])) * (2.834f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.0025f) * (((((((float) Math.sin((((ctx.values[_s1])) * (1.134f))))) + (((float) Math.sin((((ctx.values[_s1])) * (0.7134f))))))) + (((float) Math.sin((((ctx.values[_s1])) * (2.334f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.0025f) * (((((((float) Math.sin((((ctx.values[_s1])) * (1.8834f))))) + (((float) Math.sin((((ctx.values[_s1])) * (1.0144f))))))) + (((float) Math.sin((((ctx.values[_s1])) * (1.334f)))))))))))));
}
}
}
