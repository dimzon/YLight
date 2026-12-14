package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen015 {
private MilkGen015() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - See.milk|M|frame", new P0());
m.put("Aderrasi - See.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("wave_x");
_s6 = ctx.slotFor("wave_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.25f) * (((float) Math.sin(((1.4f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.25f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((0.25f) * (((float) Math.sin(((1.7f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.11f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + (((0.25f) * (((float) Math.sin(((1.84f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.3f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (((0.051f) * (((float) Math.sin(((1.23f) * ((ctx.values[_s1])))))))))) - (((0.08f) * (((float) Math.sin(((0.2f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + (((0.01f) * (((float) Math.cos(((1.24f) * ((ctx.values[_s1])))))))))) - (((0.05f) * (((float) Math.cos(((0.1f) * ((ctx.values[_s1]))))))))))));
}
}
public static final class P1 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("ang");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("bass");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("sy");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("sx");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.2f) * (((float) Math.sin((((((ctx.values[_s6])) * (((0.5f) - ((ctx.values[_s7])))))) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((((((((ctx.values[_s3])) * (5.0f))) * ((((((ctx.values[_s7])) * (((float) Math.sin((((ctx.values[_s2])) + (((((float) Math.cos(((12.0f) * ((ctx.values[_s6])))))) * (((0.5f) - ((ctx.values[_s7])))))))))))) * (((float) Math.cos((ctx.values[_s9])))))))) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((ctx.values[_s4])) * (5.0f))) * ((((((ctx.values[_s7])) * (((float) Math.cos((((ctx.values[_s2])) + (((((float) Math.sin(((12.0f) * ((ctx.values[_s6])))))) * (((0.5f) - ((ctx.values[_s7])))))))))))) * (((float) Math.sin((ctx.values[_s9]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((((0.7f) * ((ctx.values[_s7])))) * (((float) Math.cos(((2.0f) - (((_t0 = ((ctx.values[_s12]))) != 0f ? ((((((ctx.values[_s6])) * (12.0f))) * (((float) Math.sin((ctx.values[_s2])))))) / _t0 : 0f)))))))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((((0.7f) * ((ctx.values[_s7])))) * (((float) Math.sin(((2.0f) - (((_t1 = ((ctx.values[_s12]))) != 0f ? ((((((ctx.values[_s6])) * (12.0f))) * (((float) Math.cos((ctx.values[_s2])))))) / _t1 : 0f)))))))) * ((ctx.values[_s4]))))))));
}
}
}
