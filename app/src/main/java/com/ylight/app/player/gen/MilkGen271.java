package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen271 {
private MilkGen271() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Fractopia (Fantic Dancing Lights Mix).milk|M|init", new P0());
m.put("Rovastar - Fractopia (Fantic Dancing Lights Mix).milk|M|frame", new P1());
m.put("Rovastar - Fractopia (Fantic Dancing Lights Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q4");
_s1 = ctx.slotFor("q5");
_s2 = ctx.slotFor("q6");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((0.249f) + (((0.5f) * ((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.249f) + (((0.5f) * ((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.249f) + (((0.5f) * ((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))))))));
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
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("movement");
_s2 = ctx.slotFor("fps");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("q4");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("ob_g");
_s9 = ctx.slotFor("ob_r");
_s10 = ctx.slotFor("wrap");
_s11 = ctx.slotFor("decay");
_s12 = ctx.slotFor("rot");
_s13 = ctx.slotFor("zoom");
_s14 = ctx.slotFor("mv_r");
_s15 = ctx.slotFor("mv_g");
_s16 = ctx.slotFor("mv_b");
_s17 = ctx.slotFor("mv_dy");
_s18 = ctx.slotFor("mv_dx");
_s19 = ctx.slotFor("warp");
_s20 = ctx.slotFor("dx");
_s21 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.5f) * (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + (((0.075f) * (((float) Math.pow((((((ctx.values[_s3])) + (((0.6f) * ((ctx.values[_s4])))))) + (((0.2f) * ((ctx.values[_s5]))))), 3.0f))))))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (10000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (3.816f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (0.744f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (0.707f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s3])) + ((ctx.values[_s4])))) > (3.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", 0.98f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.03f) * (((float) Math.sin((((ctx.values[_s1])) * (0.34f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.035f) * (((((((float) Math.sin((((ctx.values[_s1])) * (0.217f))))) + (((float) Math.cos((((ctx.values[_s1])) * (0.413f))))))) + (((float) Math.sin((((ctx.values[_s1])) * (0.311f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.01f) * (((float) Math.sin((((ctx.values[_s1])) * (5.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((5.0E-4f) * ((((ctx.values[_s3])) + ((ctx.values[_s4]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("myy");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("myx");
_s4 = ctx.slotFor("dx");
_s5 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) - (0.250025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((2.0f) * (((((2.0f) * ((ctx.values[_s3])))) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((2.0f) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s3])) * ((ctx.values[_s3]))))))))))));
}
}
}
