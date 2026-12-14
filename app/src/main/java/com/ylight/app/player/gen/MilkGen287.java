package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen287 {
private MilkGen287() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Sunflower Passion.milk|M|frame", new P0());
m.put("Rovastar - Sunflower Passion.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("warp");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("cy");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("wave_a");
_s12 = ctx.slotFor("decay");
_s13 = ctx.slotFor("oldq8");
_s14 = ctx.slotFor("fps");
_s15 = ctx.slotFor("bass");
_s16 = ctx.slotFor("bass_att");
_s17 = ctx.slotFor("treb");
_s18 = ctx.slotFor("treb_att");
_s19 = ctx.slotFor("mid");
_s20 = ctx.slotFor("mid_att");
_s21 = ctx.slotFor("q8");
_s22 = ctx.slotFor("mybass");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.0f) + (((0.0f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.0f) + (((0.0f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.0f) + (((0.0f) * (((((0.6f) * (((float) Math.sin(((0.91f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.92f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.5f) + (((0.1f) * (((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) - (((0.1f) * (((float) Math.cos((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s13])) + (((5.0E-4f) * (((_t0 = ((ctx.values[_s14]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s15])))))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s18])))))) + (((0.1f) * ((ctx.values[_s19])))))) + (((0.1f) * ((ctx.values[_s20]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + (((0.01f) * ((((ctx.values[_s15])) + ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) + (((0.15f) * (((float) Math.sin((((ctx.values[_s22])) * (0.1789f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.4f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s22])) * (0.786f)))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("myx");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("myy");
_s6 = ctx.slotFor("myrad");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) - ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s3])) - ((ctx.values[_s4])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.1f) * (((_t0 = ((((ctx.values[_s6])) + (1.0f)))) != 0f ? ((ctx.values[_s5])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((-(0.1f))) * (((_t1 = ((((ctx.values[_s6])) + (1.0f)))) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))))));
}
}
}
