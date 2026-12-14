package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen280 {
private MilkGen280() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Inner Thoughts (Frantic Thoughts Mix).milk|M|init", new P0());
m.put("Rovastar - Inner Thoughts (Frantic Thoughts Mix).milk|M|frame", new P1());
m.put("Rovastar - Inner Thoughts (Frantic Thoughts Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q8");
_s1 = ctx.slotFor("q7");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("warp");
_s7 = ctx.slotFor("ob_r");
_s8 = ctx.slotFor("ob_g");
_s9 = ctx.slotFor("ob_b");
_s10 = ctx.slotFor("time");
_s11 = ctx.slotFor("ib_r");
_s12 = ctx.slotFor("ib_g");
_s13 = ctx.slotFor("ib_b");
_s14 = ctx.slotFor("oldq8");
_s15 = ctx.slotFor("fps");
_s16 = ctx.slotFor("bass_att");
_s17 = ctx.slotFor("treb_att");
_s18 = ctx.slotFor("mid_att");
_s19 = ctx.slotFor("q8");
_s20 = ctx.slotFor("oldq7");
_s21 = ctx.slotFor("q7");
_s22 = ctx.slotFor("wave_a");
_s23 = ctx.slotFor("dy");
_s24 = ctx.slotFor("dx");
_s25 = ctx.slotFor("q6");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
float _t8;
float _t9;
float _t10;
float _t11;
float _t12;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.2f) * ((((ctx.values[_s0])) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.2f) * ((((ctx.values[_s2])) - (1.2f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((0.2f) * ((((ctx.values[_s4])) - (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.0f) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((1.0f) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.75f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s10])) * (0.4123f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.25f) + (((0.25f) * (((float) Math.cos((((ctx.values[_s10])) * (0.87f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.23f) * ((ctx.values[_s10]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s14])) + (((0.003f) * (((((((((((((_t0 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 6.0f))) / _t0 : 0f)) + (((_t1 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 5.0f))) / _t1 : 0f)))) + (((_t2 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 4.0f))) / _t2 : 0f)))) + (((_t3 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 3.0f))) / _t3 : 0f)))) + (((_t4 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 2.0f))) / _t4 : 0f)))) + (((_t5 = ((ctx.values[_s15]))) != 0f ? (((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18])))))) / _t5 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s20])) + (((0.001f) * (((_t6 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 7.0f))) / _t6 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((0.5f) + (((0.01f) * (((float) Math.sin(((0.786f) * ((ctx.values[_s21]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.1f) * (((float) Math.sin(((1.143f) * ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((15.0f) + (((0.1f) * (((((((((((((_t7 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 6.0f))) / _t7 : 0f)) + (((_t8 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 5.0f))) / _t8 : 0f)))) + (((_t9 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 4.0f))) / _t9 : 0f)))) + (((_t10 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 3.0f))) / _t10 : 0f)))) + (((_t11 = ((ctx.values[_s15]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18]))))), 2.0f))) / _t11 : 0f)))) + (((_t12 = ((ctx.values[_s15]))) != 0f ? (((((((((((((1.2f) * ((ctx.values[_s0])))) + (((0.4f) * ((ctx.values[_s16])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s17])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s18])))))) / _t12 : 0f))))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dy");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q7");
_s3 = ctx.slotFor("q6");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.008f) * (((float) Math.cos((((((((ctx.values[_s1])) - (0.5f))) - (((0.1f) * (((float) Math.sin((ctx.values[_s2])))))))) * ((ctx.values[_s3]))))))))))));
}
}
}
