package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen223 {
private MilkGen223() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat_Rovastar_Eo.S. square_faces_v2.milk|M|frame", new P0());
m.put("Phat_Rovastar_Eo.S. square_faces_v2.milk|M|pixel", new P1());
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
private int _s23;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("counter2");
_s2 = ctx.slotFor("counter1");
_s3 = ctx.slotFor("cdelay2");
_s4 = ctx.slotFor("colorcounter");
_s5 = ctx.slotFor("cdelay1");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ib_g");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("q3");
_s12 = ctx.slotFor("decay");
_s13 = ctx.slotFor("musictime");
_s14 = ctx.slotFor("mid");
_s15 = ctx.slotFor("xpos");
_s16 = ctx.slotFor("ypos");
_s17 = ctx.slotFor("q4");
_s18 = ctx.slotFor("q5");
_s19 = ctx.slotFor("time");
_s20 = ctx.slotFor("ob_r");
_s21 = ctx.slotFor("ob_g");
_s22 = ctx.slotFor("ob_b");
_s23 = ctx.slotFor("ib_size");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s2])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s4])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f))) : (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s5])) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) + (1.0f))) : ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) * (((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) + (2.1f))))) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((float) Math.sin((ctx.values[_s2]))))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) * (((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) * (0.5f))))) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s2])) + (1.75f))) * (0.4f))))) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) + (2.0f))))) : (0.0f)))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s2])) + (2.1f))))) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((ctx.values[_s2])))) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.9999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((((((ctx.values[_s14])) * ((ctx.values[_s14])))) * ((ctx.values[_s14])))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.sin((((ctx.values[_s13])) * (0.6f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.sin((((ctx.values[_s13])) * (0.4f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.3f) - (((0.3f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s19])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s19])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.6f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s19])) * (2.924f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.35f) - (((0.3f) * (((float) Math.cos((((ctx.values[_s19])) * (0.816f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s19])) * (3.034f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s19])) * (2.547f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s19])) * (1.431f)))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q4");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("cy");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("rd");
_s8 = ctx.slotFor("zm");
_s9 = ctx.slotFor("ag");
_s10 = ctx.slotFor("star");
_s11 = ctx.slotFor("sx");
_s12 = ctx.slotFor("sy");
_s13 = ctx.slotFor("bass_att");
_s14 = ctx.slotFor("rot");
_s15 = ctx.slotFor("bass");
_s16 = ctx.slotFor("dx");
_s17 = ctx.slotFor("dy");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((((ctx.values[_s5])) - (0.5f))) - ((ctx.values[_s1])))) * (2.0f))))) + ((EelRuntime.sqr((((((((ctx.values[_s6])) - (0.5f))) + ((ctx.values[_s3])))) * (1.5f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.atan(((_t0 = ((((((ctx.values[_s5])) - (0.5f))) - ((ctx.values[_s1]))))) != 0f ? ((((((ctx.values[_s6])) - (0.5f))) + ((ctx.values[_s3])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin(((_t1 = (5.0f)) != 0f ? ((ctx.values[_s9])) / _t1 : 0f)))) * (((2.0f) - ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((_t2 = (20.0f)) != 0f ? ((ctx.values[_s10])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t3 = ((ctx.values[_s7]))) != 0f ? (((((_t4 = ((((ctx.values[_s7])) + (7.0f)))) != 0f ? (((((ctx.values[_s7])) > (0.7f)) ? 1f : 0f)) / _t4 : 0f)) * ((((ctx.values[_s13])) * (0.1f))))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t5 = ((((ctx.values[_s7])) * (5.0f)))) != 0f ? (((((((float) Math.sin((((ctx.values[_s5])) * (50.0f))))) * ((((ctx.values[_s15])) * (0.005f))))) * ((ctx.values[_s9])))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t6 = ((((ctx.values[_s7])) * (5.0f)))) != 0f ? (((((((float) Math.cos((((ctx.values[_s6])) * (50.0f))))) * ((((ctx.values[_s15])) * (0.005f))))) * ((ctx.values[_s9])))) / _t6 : 0f))));
}
}
}
