package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen275 {
private MilkGen275() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Hallucinogenic Pyramids (Beat Time Mix).milk|M|frame", new P0());
m.put("Rovastar - Hallucinogenic Pyramids (Beat Time Mix).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("decay");
_s5 = ctx.slotFor("frame");
_s6 = ctx.slotFor("treb");
_s7 = ctx.slotFor("treb_att");
_s8 = ctx.slotFor("treb_effect");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("mid_att");
_s11 = ctx.slotFor("mid_effect");
_s12 = ctx.slotFor("ob_size");
_s13 = ctx.slotFor("ib_size");
_s14 = ctx.slotFor("ob_r");
_s15 = ctx.slotFor("ib_g");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.823f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.916f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.023f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.5f) * (((((0.6f) * (((float) Math.sin(((0.808f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.949f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) - (((0.03f) * ((((((_t0 = (30.0f)) != 0f ? ((ctx.values[_s5])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((((Math.max((ctx.values[_s6]), (ctx.values[_s7])))) - (1.25f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((((Math.max((ctx.values[_s9]), (ctx.values[_s10])))) - (1.25f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((0.005f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((0.005f) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s14])) - (((0.2f) * ((ctx.values[_s8])))))) + (((0.2f) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) + (((0.2f) * ((ctx.values[_s11])))))) - (((0.2f) * ((ctx.values[_s8]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("beat_time");
_s2 = ctx.slotFor("ok_to_change");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("bass_effect");
_s6 = ctx.slotFor("effect");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > ((((ctx.values[_s1])) + (5.0f)))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((Math.max((ctx.values[_s3]), (ctx.values[_s4])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) != 0f ? ((ctx.values[_s0])) : ((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s0])) == ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? ((Math.abs((((ctx.values[_s6])) - (1.0f))))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.max((((Math.max((ctx.values[_s3]), (ctx.values[_s4])))) - (1.34f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((ctx.values[_s6])) > (0.0f)) ? 1f : 0f)) != 0f ? (((0.4f) * ((ctx.values[_s7])))) : (((0.4f) * ((ctx.values[_s8])))))) + (0.6f))) - (((0.13f) * ((Math.min((ctx.values[_s5]), 0.3f)))))))));
}
}
}
