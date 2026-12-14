package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen266 {
private MilkGen266() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Cerebral Parasites (Attack Mix).milk|M|frame", new P0());
m.put("Rovastar - Cerebral Parasites (Attack Mix).milk|M|pixel", new P1());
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
_s1 = ctx.slotFor("ob_r");
_s2 = ctx.slotFor("ob_g");
_s3 = ctx.slotFor("ob_b");
_s4 = ctx.slotFor("ib_r");
_s5 = ctx.slotFor("ib_g");
_s6 = ctx.slotFor("ib_b");
_s7 = ctx.slotFor("wave_a");
_s8 = ctx.slotFor("oldq8");
_s9 = ctx.slotFor("fps");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("bass_att");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("treb_att");
_s14 = ctx.slotFor("mid");
_s15 = ctx.slotFor("mid_att");
_s16 = ctx.slotFor("q8");
_s17 = ctx.slotFor("q7");
_s18 = ctx.slotFor("dx");
_s19 = ctx.slotFor("dy");
_s20 = ctx.slotFor("monitor");
_s21 = ctx.slotFor("warp");
_s22 = ctx.slotFor("zoom");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (1.324f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s0])) * (1.371f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((2.332f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s0])) * (1.424f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.25f) + (((0.25f) * (((float) Math.cos((((ctx.values[_s0])) * (1.871f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s8])) + (((3.0E-4f) * (((_t0 = ((ctx.values[_s9]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s10])))))) + (((0.4f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s13])))))) + (((0.1f) * ((ctx.values[_s14])))))) + (((0.1f) * ((ctx.values[_s15]))))), 6.0f))) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.002f) * (((_t1 = ((ctx.values[_s9]))) != 0f ? (((float) Math.pow(((((((((((((1.0f) + (((1.2f) * ((ctx.values[_s10])))))) + (((0.4f) * ((ctx.values[_s11])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s13])))))) + (((0.1f) * ((ctx.values[_s14])))))) + (((0.1f) * ((ctx.values[_s15]))))), 6.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s17])) * (1.0542f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s17])) * (1.187f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.1f) * (((float) Math.sin((ctx.values[_s16]))))))));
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
_s1 = ctx.slotFor("q7");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("q8");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.05f) * ((ctx.values[_s1])))))) + (((((float) Math.log(Math.max(1e-12f, ((((float) Math.sqrt(Math.max(0f, 2.0f)))) - ((ctx.values[_s2]))))))) - (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin(((1.156f) * ((ctx.values[_s3]))))))));
}
}
}
