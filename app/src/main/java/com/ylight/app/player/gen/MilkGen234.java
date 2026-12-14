package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen234 {
private MilkGen234() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat_remix_Eo.S. - zion square_mix.milk|M|frame", new P0());
m.put("Phat_remix_Eo.S. - zion square_mix.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) - (((((((((float) Math.sin((ctx.values[_s1])))) * (0.5f))) + (0.5f))) * (0.435f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.0f) - (((((((((float) Math.cos((ctx.values[_s1])))) * (0.5f))) + (0.5f))) * (0.435f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.01f)));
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("dmt");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((20.0f) + (((((((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s0])))) / _t0 : 0f)) * (8.0f))) * (((((ctx.values[_s0])) > (1.1f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) + (((((((_t1 = (28.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s2])) * ((ctx.values[_s1])))) + (((float) Math.sin((ctx.values[_s3])))))))) / _t1 : 0f)) + (((_t2 = (28.0f)) != 0f ? (((float) Math.cos((((((ctx.values[_s4])) * ((ctx.values[_s1])))) + (((float) Math.cos((ctx.values[_s3])))))))) / _t2 : 0f)))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((((((ctx.values[_s0])) > (0.9f)) ? 1f : 0f)) * (0.002f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((ctx.values[_s0])) > (0.9f)) ? 1f : 0f)) * (0.002f)))))));
}
}
}
