package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen221 {
private MilkGen221() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat_Eo.S. Eyes_spiral_mix.milk|M|frame", new P0());
m.put("Phat_Eo.S. Eyes_spiral_mix.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("q3");
_s11 = ctx.slotFor("decay");
_s12 = ctx.slotFor("musictime");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("fps");
_s15 = ctx.slotFor("basstime");
_s16 = ctx.slotFor("bass");
_s17 = ctx.slotFor("xpos");
_s18 = ctx.slotFor("ypos");
_s19 = ctx.slotFor("q4");
_s20 = ctx.slotFor("q5");
_s21 = ctx.slotFor("q6");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((ctx.values[_s1])))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((ctx.values[_s1])) + (2.1f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((ctx.values[_s1])) + (4.2f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s3])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.98f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((((((ctx.values[_s13])) * ((ctx.values[_s13])))) * (0.003f))) * (((_t0 = ((ctx.values[_s14]))) != 0f ? (75.0f) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((((((((ctx.values[_s16])) * ((ctx.values[_s16])))) * (0.03f))) * (((_t1 = ((ctx.values[_s14]))) != 0f ? (75.0f) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.sin((((ctx.values[_s12])) * (0.6f))))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.sin((((ctx.values[_s12])) * (0.4f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s15]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q4");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("cy");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("nx");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("ny");
_s9 = ctx.slotFor("rd");
_s10 = ctx.slotFor("ag");
_s11 = ctx.slotFor("zm");
_s12 = ctx.slotFor("q6");
_s13 = ctx.slotFor("shapechange");
_s14 = ctx.slotFor("rad");
_s15 = ctx.slotFor("star");
_s16 = ctx.slotFor("treb");
_s17 = ctx.slotFor("sx");
_s18 = ctx.slotFor("sy");
_s19 = ctx.slotFor("time");
_s20 = ctx.slotFor("rot");
_s21 = ctx.slotFor("dx");
_s22 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s5])) - (0.5f))) - ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s7])) - (0.5f))) + ((ctx.values[_s3])))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s6])))) + ((EelRuntime.sqr((ctx.values[_s8])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.atan(((_t0 = ((ctx.values[_s6]))) != 0f ? ((ctx.values[_s8])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.1f) - (((_t1 = (4.0f)) != 0f ? ((ctx.values[_s9])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((float) Math.sin((((ctx.values[_s12])) * (0.2f))))) * (5.0f))) + (5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((float) Math.sin((((((ctx.values[_s10])) * (((2.0f) + ((ctx.values[_s13])))))) + ((ctx.values[_s12])))))) * (((1.0f) - ((ctx.values[_s14])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s15])))) * (3.0f))) - (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s16])))) * ((ctx.values[_s16])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((ctx.values[_s15])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((((((ctx.values[_s9])) > (0.7f)) ? 1f : 0f)) * ((((ctx.values[_s9])) - (0.7f))))) * (((float) Math.sin((((ctx.values[_s19])) * (0.3f))))))) * (0.6f))) * ((-(((float) Math.sin((((ctx.values[_s10])) * (4.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((float) Math.sin((((ctx.values[_s7])) * (40.0f))))) * ((((ctx.values[_s1])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.cos((((ctx.values[_s5])) * (40.0f))))) * ((((ctx.values[_s1])) * (0.05f)))))));
}
}
}
