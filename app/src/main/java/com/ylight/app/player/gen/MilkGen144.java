package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen144 {
private MilkGen144() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Tokamak Plus 4.milk|M|frame", new P0());
m.put("Geiss - Tokamak Plus 4.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("t2");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("cx");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("q2");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.98f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s5])) * (2.0f))) - (1.0f))) + (((0.6f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s7])) * (2.0f))) - (1.0f))) + (((0.6f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.03f) * (((float) Math.cos((((((ctx.values[_s0])) * (0.571f))) + (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.1f) * (((float) Math.cos((((((ctx.values[_s0])) * (0.492f))) + (1.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.1f) * (((float) Math.cos((((((ctx.values[_s0])) * (0.439f))) + (2.0f)))))))))));
}
}
public static final class P2 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("du");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("dv");
_s6 = ctx.slotFor("dist");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("ang2");
_s9 = ctx.slotFor("mult");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5])))) + ((((ctx.values[_s7])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.65f) * (((float) Math.sin((((ctx.values[_s6])) * (0.05f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) * (((float) Math.sin((((((ctx.values[_s8])) * (2.0f))) - (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s9])) * (((float) Math.cos((((((ctx.values[_s8])) * (2.0f))) - (1.5f)))))))));
}
}
}
