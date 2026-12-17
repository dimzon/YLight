package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen130 {
private MilkGen130() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Geiss - Explosion 2.milk|M|frame", new P0());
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
private int _s18;
private int _s19;
private int _s20;
private int _s21;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("cx");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dy");
_s9 = ctx.slotFor("decay");
_s10 = ctx.slotFor("frame");
_s11 = ctx.slotFor("dx_residual");
_s12 = ctx.slotFor("dy_residual");
_s13 = ctx.slotFor("bass_att");
_s14 = ctx.slotFor("bass_thresh");
_s15 = ctx.slotFor("wave_x");
_s16 = ctx.slotFor("wave_y");
_s17 = ctx.slotFor("wave_mystery");
_s18 = ctx.slotFor("zoom");
_s19 = ctx.slotFor("q1");
_s20 = ctx.slotFor("q6");
_s21 = ctx.slotFor("q7");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.75f) + (((0.25f) * (((float) Math.sin(((((0.437f) * ((ctx.values[_s0])))) + (1.0f))))))))) + (((0.15f) * (((float) Math.sin(((((0.197f) * ((ctx.values[_s0])))) + (4.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.75f) + (((0.25f) * (((float) Math.sin(((((0.544f) * ((ctx.values[_s0])))) + (2.0f))))))))) + (((0.15f) * (((float) Math.sin(((((0.143f) * ((ctx.values[_s0])))) + (5.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.75f) + (((0.25f) * (((float) Math.sin(((((0.751f) * ((ctx.values[_s0])))) + (3.0f))))))))) + (((0.15f) * (((float) Math.sin(((((0.117f) * ((ctx.values[_s0])))) + (6.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.21f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.21f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.284f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.247f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((0.01f) * ((((((_t0 = (6.0f)) != 0f ? ((ctx.values[_s10])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)))) * ((((((((ctx.values[_s14])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((((ctx.values[_s14])) == (2.13f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s0])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s14])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((((ctx.values[_s14])) == (2.13f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s0])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s14])) == (2.13f)) ? 1f : 0f)))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) - ((((ctx.values[_s11])) * (7.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) - ((((ctx.values[_s12])) * (7.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s0])) * (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((0.008f) * (((((0.35f) * (((float) Math.sin(((((0.844f) * ((ctx.values[_s0])))) + (2.0f))))))) + (((0.55f) * (((float) Math.sin(((((1.743f) * ((ctx.values[_s0])))) + (5.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.03f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s7])) * (50.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s8])) * (50.0f)))));
}
}
}
