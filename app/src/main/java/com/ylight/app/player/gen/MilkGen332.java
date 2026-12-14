package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen332 {
private MilkGen332() {}
public static void register(Map<String, Eel.Program> m) {
m.put("TEcHNO & SandStorm - Psychodelic Highway.milk|M|frame", new P0());
m.put("TEcHNO & SandStorm - Psychodelic Highway.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_mystery");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("cy");
_s5 = ctx.slotFor("mv_x");
_s6 = ctx.slotFor("mv_y");
_s7 = ctx.slotFor("wave_r");
_s8 = ctx.slotFor("wave_g");
_s9 = ctx.slotFor("wave_b");
_s10 = ctx.slotFor("mv_g");
_s11 = ctx.slotFor("mv_r");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("mv_b");
_s14 = ctx.slotFor("ib_size");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("ib_r");
_s17 = ctx.slotFor("ib_g");
_s18 = ctx.slotFor("ib_b");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (0.51f))))))) * ((-(1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((((float) Math.sin((ctx.values[_s0])))) * ((((((((float) Math.sin((ctx.values[_s0])))) > (0.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + ((ctx.values[_s3])))) : (1.3f))))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((((float) Math.cos((ctx.values[_s0])))) * ((((((((float) Math.sin((ctx.values[_s0])))) < (0.0f)) ? 1f : 0f)) != 0f ? ((((-(1.0f))) + ((ctx.values[_s3])))) : (1.3f))))) * (0.6f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((float) Math.sin(((_t0 = (1.8f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) - (((((float) Math.sin(((_t1 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)))) * (3.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((float) Math.sin((((ctx.values[_s0])) * (0.74f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((float) Math.sin((((ctx.values[_s0])) * (0.83f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) * ((Math.abs(((float) Math.sin((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + ((((ctx.values[_s3])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (1.5f))))))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (1.53f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((Math.abs(((float) Math.sin((((ctx.values[_s0])) * (1.51f))))))) * (0.45f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.1f)))))));
}
}
}
