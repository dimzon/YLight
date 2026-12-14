package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen178 {
private MilkGen178() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Illusion - Dance Of The Planets.milk|M|frame", new P0());
m.put("Illusion - Dance Of The Planets.milk|M|pixel", new P1());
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
private int _s22;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("decay");
_s6 = ctx.slotFor("frame");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dx_residual");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("dy_residual");
_s11 = ctx.slotFor("bass_att");
_s12 = ctx.slotFor("bass_thresh");
_s13 = ctx.slotFor("q1");
_s14 = ctx.slotFor("q2");
_s15 = ctx.slotFor("wave_r");
_s16 = ctx.slotFor("wave_g");
_s17 = ctx.slotFor("wave_b");
_s18 = ctx.slotFor("ib_r");
_s19 = ctx.slotFor("ib_g");
_s20 = ctx.slotFor("ib_b");
_s21 = ctx.slotFor("bass");
_s22 = ctx.slotFor("ib_size");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.479f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.11f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + (0.05f))) + (((0.05f) * (((float) Math.sin((((ctx.values[_s1])) * (0.133f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((0.01f) * (((_t0 = (2.0f)) != 0f ? ((ctx.values[_s6])) % _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s11])) > ((ctx.values[_s12]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s11])) > ((ctx.values[_s12]))) ? 1f : 0f)))) * ((((((((ctx.values[_s12])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s1])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f)) * (0.012f))) * (((float) Math.sin((((ctx.values[_s1])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.444f) * (((float) Math.sin(((0.118f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.901f) * (((float) Math.sin(((0.568f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.111f) * (((float) Math.sin(((0.972f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s16])) + (((0.189f) * (((float) Math.sin(((0.111f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sin(((_t1 = (2.0f)) != 0f ? ((ctx.values[_s16])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.345f) * (((float) Math.sin(((0.888f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.065f) + (((0.014f) * ((ctx.values[_s21]))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("q2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((1.0f) - ((((((((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (((float) Math.sin((ctx.values[_s2])))))) * ((((ctx.values[_s3])) + ((ctx.values[_s4])))))) * (((float) Math.cos((((((ctx.values[_s1])) * (20.0f))) * (((float) Math.sin((((ctx.values[_s2])) * (0.5f))))))))))) * (10.0f)))))));
}
}
}
