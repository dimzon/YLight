package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen272 {
private MilkGen272() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Fractopia (Galaxy Swirl Mix).milk|M|init", new P0());
m.put("Rovastar - Fractopia (Galaxy Swirl Mix).milk|M|frame", new P1());
m.put("Rovastar - Fractopia (Galaxy Swirl Mix).milk|M|pixel", new P2());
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
private int _s22;
private int _s23;
private int _s24;
private int _s25;
private int _s26;
private int _s27;
private int _s28;
private int _s29;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("att");
_s4 = ctx.slotFor("volume");
_s5 = ctx.slotFor("xpos");
_s6 = ctx.slotFor("wave_x");
_s7 = ctx.slotFor("ypos");
_s8 = ctx.slotFor("wave_y");
_s9 = ctx.slotFor("time");
_s10 = ctx.slotFor("mv_r");
_s11 = ctx.slotFor("mv_g");
_s12 = ctx.slotFor("mv_b");
_s13 = ctx.slotFor("x_pos");
_s14 = ctx.slotFor("q1");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("wave_a");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("movement");
_s19 = ctx.slotFor("fps");
_s20 = ctx.slotFor("bass_att");
_s21 = ctx.slotFor("treb_att");
_s22 = ctx.slotFor("rot");
_s23 = ctx.slotFor("cx");
_s24 = ctx.slotFor("cy");
_s25 = ctx.slotFor("q4");
_s26 = ctx.slotFor("ob_b");
_s27 = ctx.slotFor("ob_g");
_s28 = ctx.slotFor("ob_r");
_s29 = ctx.slotFor("wrap");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.3f) * ((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((((ctx.values[_s5])) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) + (((0.499f) * (((((0.6f) * (((float) Math.sin(((3.98f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.5f) + (((0.499f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((0.499f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s13])) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((1.0f) - ((((ctx.values[_s7])) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((0.5f) * (((_t0 = ((ctx.values[_s19]))) != 0f ? ((((((ctx.values[_s1])) + ((ctx.values[_s20])))) + (((0.075f) * (((float) Math.pow((((((ctx.values[_s1])) + (((0.6f) * ((ctx.values[_s20])))))) + (((0.2f) * ((ctx.values[_s21]))))), 3.0f))))))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) > (10000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((-(0.04f))) + (((0.01f) * (((((((float) Math.sin((((ctx.values[_s18])) * (0.696f))))) + (((float) Math.cos((((ctx.values[_s18])) * (0.463f))))))) + (((float) Math.sin((((ctx.values[_s18])) * (0.365f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((0.0f) + (((0.1f) * (((((((float) Math.sin((((ctx.values[_s18])) * (0.247f))))) + (((float) Math.cos((((ctx.values[_s18])) * (0.373f))))))) + (((float) Math.sin((((ctx.values[_s18])) * (0.187f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.0f) + (((0.1f) * (((((((float) Math.sin((((ctx.values[_s18])) * (0.317f))))) + (((float) Math.cos((((ctx.values[_s18])) * (0.209f))))))) + (((float) Math.sin((((ctx.values[_s18])) * (0.109f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s25])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s18])) * (3.816f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s25])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s18])) * (0.744f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s25])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s18])) * (0.707f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s1])) + ((ctx.values[_s20])))) < (3.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.99f) + (((0.0035f) * (((((((float) Math.sin((((ctx.values[_s18])) * (0.217f))))) + (((float) Math.cos((((ctx.values[_s18])) * (0.413f))))))) + (((float) Math.sin((((ctx.values[_s18])) * (0.311f)))))))))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * (((((2.0f) * ((ctx.values[_s3])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((2.0f) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s3])) * ((ctx.values[_s3]))))))))));
}
}
}
