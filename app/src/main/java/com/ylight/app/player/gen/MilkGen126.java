package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen126 {
private MilkGen126() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Confetti (Kaleidoscope Mix).milk|M|frame", new P0());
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
private int _s15;
private int _s16;
private int _s17;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("lum");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("decay");
_s11 = ctx.slotFor("frame");
_s12 = ctx.slotFor("dx_residual");
_s13 = ctx.slotFor("dy_residual");
_s14 = ctx.slotFor("bass_att");
_s15 = ctx.slotFor("bass_thresh");
_s16 = ctx.slotFor("wave_x");
_s17 = ctx.slotFor("wave_y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.65f) * (((((0.6f) * (((float) Math.sin(((31.437f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((20.97f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.65f) * (((((0.6f) * (((float) Math.sin(((31.344f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((20.841f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.65f) * (((((0.6f) * (((float) Math.sin(((31.251f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((21.055f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (0.3f))) + ((((ctx.values[_s2])) * (0.5f))))) + ((((ctx.values[_s3])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.2f))) + (((0.8f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.2f))) + (((0.8f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.2f))) + (((0.8f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.21f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.21f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.001f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.001f) * (((((0.6f) * (((float) Math.sin(((0.284f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.247f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - (((0.01f) * ((((((_t0 = (6.0f)) != 0f ? ((ctx.values[_s11])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((ctx.values[_s12])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s13])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((ctx.values[_s14])) > ((ctx.values[_s15]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s14])) > ((ctx.values[_s15]))) ? 1f : 0f)))) * ((((((((ctx.values[_s15])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((((((ctx.values[_s15])) == (2.13f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s1])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s15])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s12])))))) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((((((ctx.values[_s15])) == (2.13f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s1])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s15])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s13])))))) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) - ((((ctx.values[_s12])) * (7.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) - ((((ctx.values[_s13])) * (7.0f)))))));
}
}
}
