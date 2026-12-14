package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen141 {
private MilkGen141() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Skin Dots Multi-layer 3.milk|M|frame", new P0());
m.put("Geiss - Skin Dots Multi-layer 3.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("decay");
_s7 = ctx.slotFor("frame");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("wave_mystery");
_s11 = ctx.slotFor("bass_att");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.98f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - (((0.01f) * ((((((_t0 = (20.0f)) != 0f ? ((ctx.values[_s7])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.7f) * (((((0.01f) * (((float) Math.cos((((((ctx.values[_s1])) * (0.317f))) + (1.0f))))))) + (((0.01f) * (((float) Math.cos((((((ctx.values[_s1])) * (0.1132f))) + (4.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.5f) * (((((0.01f) * (((float) Math.cos((((((ctx.values[_s1])) * (0.214f))) + (3.0f))))))) + (((0.01f) * (((float) Math.cos((((((ctx.values[_s1])) * (0.2732f))) + (2.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s1])) * (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((Math.min(0.3f, ((((float) Math.pow((Math.max(0.0f, (((ctx.values[_s11])) - (1.0f)))), 2.0f))) * (0.2f)))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("time");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.005f) * (((float) Math.cos((((((ctx.values[_s1])) * (5.0f))) + ((((ctx.values[_s2])) * (1.5f)))))))))))));
}
}
}
