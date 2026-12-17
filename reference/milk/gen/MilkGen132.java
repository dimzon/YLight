package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen132 {
private MilkGen132() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Fog Tunnel.milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("cx");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.85f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.007f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.705f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.998f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.715f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.938f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.231f) * (((((0.6f) * (((float) Math.sin(((0.324f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.347f) * ((ctx.values[_s1]))))))))))))))));
}
}
}
