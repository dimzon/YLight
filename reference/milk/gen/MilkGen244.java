package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen244 {
private MilkGen244() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Che - Definitly Not For The Epileptic (Inner Perspective Of Life Mix).milk|M|frame", new P0());
m.put("Rovastar & Che - Definitly Not For The Epileptic (Inner Perspective Of Life Mix).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("le");
_s4 = ctx.slotFor("th");
_s5 = ctx.slotFor("block");
_s6 = ctx.slotFor("pulse");
_s7 = ctx.slotFor("cycle");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("time");
_s10 = ctx.slotFor("wave_r");
_s11 = ctx.slotFor("wave_g");
_s12 = ctx.slotFor("wave_b");
_s13 = ctx.slotFor("mv_r");
_s14 = ctx.slotFor("mv_g");
_s15 = ctx.slotFor("mv_b");
_s16 = ctx.slotFor("ib_r");
_s17 = ctx.slotFor("ib_b");
_s18 = ctx.slotFor("ib_g");
_s19 = ctx.slotFor("ob_b");
_s20 = ctx.slotFor("ob_r");
_s21 = ctx.slotFor("ob_g");
_s22 = ctx.slotFor("zoom");
_s23 = ctx.slotFor("warp");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((1.4f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s1])))))) + (((0.5f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((EelRuntime.nz(((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)) && EelRuntime.nz(((((((ctx.values[_s3])) - ((ctx.values[_s4])))) > ((ctx.values[_s5]))) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s3])) + (((_t0 = ((((ctx.values[_s3])) + (10.0f)))) != 0f ? (114.0f) / _t0 : 0f)))) - (7.407f))) : ((((((ctx.values[_s4])) + (((_t1 = ((((ctx.values[_s4])) - (12.0f)))) != 0f ? ((((ctx.values[_s4])) * (0.07f))) / _t1 : 0f)))) + (((((((((ctx.values[_s4])) < (2.7f)) ? 1f : 0f)) * (0.1f))) * (((2.7f) - ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) != 0f ? ((((ctx.values[_s7])) + (1.0f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.825f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((0.915f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((1.025f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.81f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((0.95f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((0.75f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.825f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((0.95f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.775f) * ((ctx.values[_s9])))))))) + (((0.4f) * (((float) Math.sin(((1.025f) * ((ctx.values[_s9]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((1.0f) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.5f) * ((((ctx.values[_s12])) + ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.5f) * ((((ctx.values[_s10])) + ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) - (((((0.1f) - (((((((0.5f) * ((ctx.values[_s4])))) + (((0.2f) * ((ctx.values[_s3])))))) + ((ctx.values[_s6])))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.0f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-((ctx.values[_s0])))) + (((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((((ctx.values[_s2])) * (0.08f)))))));
}
}
}
