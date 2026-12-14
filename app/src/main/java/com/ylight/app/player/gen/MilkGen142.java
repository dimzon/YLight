package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen142 {
private MilkGen142() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Swirlie 4.milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_x");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_y");
_s3 = ctx.slotFor("wave_r");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("blah");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("ib_r");
_s13 = ctx.slotFor("ib_g");
_s14 = ctx.slotFor("ib_b");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.29f) * (((((0.6f) * (((float) Math.sin(((2.121f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.621f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.29f) * (((((0.6f) * (((float) Math.sin(((1.742f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((2.322f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.823f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.916f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.023f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.808f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.949f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = ((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))))) != 0f ? (0.5f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.21f) * ((ctx.values[_s1])))))))) + (((0.3f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.3f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.14f) * (((float) Math.sin(((0.194f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.37f) * (((((0.6f) * (((float) Math.sin(((0.274f) * ((ctx.values[_s1])))))))) + (((0.1f) * (((float) Math.sin(((0.394f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.324f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.244f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.264f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s1])) * (0.5413f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s1])) * (0.6459f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s1])) * (0.7354f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t1 = ((((((ctx.values[_s12])) + ((ctx.values[_s13])))) + ((ctx.values[_s14]))))) != 0f ? (12.4f) / _t1 : 0f)) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) * ((ctx.values[_s6]))))));
}
}
}
