package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen059 {
private MilkGen059() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi + Geiss - Bipolar vs. Reaction Diffusion mix.milk|M|frame", new P0());
m.put("Flexi + Geiss - Bipolar vs. Reaction Diffusion mix.milk|M|pixel", new P2());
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
_s3 = ctx.slotFor("decay");
_s4 = ctx.slotFor("frame");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("dx");
_s7 = ctx.slotFor("dx_residual");
_s8 = ctx.slotFor("dy");
_s9 = ctx.slotFor("dy_residual");
_s10 = ctx.slotFor("bass_att");
_s11 = ctx.slotFor("bass_thresh");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.1f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.05f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.01f) * ((((((_t0 = (40.0f)) != 0f ? ((ctx.values[_s4])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.01f) * (((float) Math.sin((((ctx.values[_s1])) * (0.113f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.01f) * (((float) Math.sin((((ctx.values[_s1])) * (0.533f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.02f) * (((float) Math.sin((((ctx.values[_s1])) * ((-(0.323f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)))) * ((((((((ctx.values[_s11])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) * (0.0072f))) * (((float) Math.sin((((ctx.values[_s1])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) * (0.0054f))) * (((float) Math.sin((((ctx.values[_s1])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s9]))))))));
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
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.9615f) + ((((ctx.values[_s0])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (3.0f))) * (((1.0f) - (((float) Math.pow((((((ctx.values[_s0])) * (2.0f))) - (1.0f)), 2.0f)))))))));
}
}
}
