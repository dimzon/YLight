package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen244 {
private MilkGen244() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Aderrasi - Airs Of Change.milk|M|frame", new P0());
m.put("Rovastar & Aderrasi - Airs Of Change.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oldq8");
_s1 = ctx.slotFor("fps");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("q8");
_s9 = ctx.slotFor("wave_r");
_s10 = ctx.slotFor("time");
_s11 = ctx.slotFor("wave_g");
_s12 = ctx.slotFor("wave_b");
_s13 = ctx.slotFor("ib_r");
_s14 = ctx.slotFor("ib_g");
_s15 = ctx.slotFor("ib_b");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s0])) + (((0.003f) * (((((((((((((_t0 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7]))))), 6.0f))) / _t0 : 0f)) + (((_t1 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7]))))), 5.0f))) / _t1 : 0f)))) + (((_t2 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7]))))), 4.0f))) / _t2 : 0f)))) + (((_t3 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7]))))), 3.0f))) / _t3 : 0f)))) + (((_t4 = ((ctx.values[_s1]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7]))))), 2.0f))) / _t4 : 0f)))) + (((_t5 = ((ctx.values[_s1]))) != 0f ? (((((((((((((1.2f) * ((ctx.values[_s2])))) + (((0.4f) * ((ctx.values[_s3])))))) + (((0.1f) * ((ctx.values[_s4])))))) + (((0.1f) * ((ctx.values[_s5])))))) + (((0.1f) * ((ctx.values[_s6])))))) + (((0.1f) * ((ctx.values[_s7])))))) / _t5 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) + (((0.35f) * (((float) Math.sin(((4.0f) * ((ctx.values[_s10])))))))))) + (((0.15f) * (((float) Math.sin(((2.5f) * ((ctx.values[_s10]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) + (((0.35f) * (((float) Math.sin(((3.7f) * ((ctx.values[_s10])))))))))) + (((0.15f) * (((float) Math.sin(((2.11f) * ((ctx.values[_s10]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) + (((0.35f) * (((float) Math.sin(((3.84f) * ((ctx.values[_s10])))))))))) + (((0.15f) * (((float) Math.sin(((2.3f) * ((ctx.values[_s10]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s12]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("q8");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("ang");
_s7 = ctx.slotFor("rot");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((0.03975f) * (((float) Math.pow((((ctx.values[_s1])) * ((ctx.values[_s1]))), ((_t0 = ((((ctx.values[_s2])) * (2.0f)))) != 0f ? (4.0f) / _t0 : 0f)))))) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((0.03975f) * (((float) Math.pow((((ctx.values[_s1])) * ((ctx.values[_s1]))), ((_t1 = ((((ctx.values[_s2])) * (2.0f)))) != 0f ? (4.0f) / _t1 : 0f)))))) * (((float) Math.cos((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((0.125f) * (((float) Math.pow((ctx.values[_s1]), (((ctx.values[_s2])) * (6.0f))))))) * (((float) Math.cos((((ctx.values[_s6])) * (6.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) - (((((0.25f) * (((((((0.75f) * (((float) Math.sin(((1.25f) * ((ctx.values[_s3])))))))) * (((float) Math.pow((ctx.values[_s1]), ((_t2 = ((ctx.values[_s2]))) != 0f ? (1.0f) / _t2 : 0f)))))) * (((float) Math.sin(((1.45f) * ((ctx.values[_s3])))))))))) * (((float) Math.sin((ctx.values[_s3]))))))))));
}
}
}
