package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen022 {
private MilkGen022() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Bmelgren - Pentultimate Nerual Slipstream (Tweak 2).milk|M|frame", new P0());
m.put("Bmelgren - Pentultimate Nerual Slipstream (Tweak 2).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("mid_att");
_s9 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (333.0f))))))))) + ((((ctx.values[_s3])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (222.0f))))))))) + ((((ctx.values[_s5])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (111.0f))))))))) + ((((ctx.values[_s7])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.4f) * (((float) Math.sin((((ctx.values[_s8])) * (0.05f)))))))));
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
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("ray");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("zoom");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.pow((ctx.values[_s0]), 1.8f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f)) * (1.4f))) + (((0.3f) * (((float) Math.sin((((ctx.values[_s2])) * ((((ctx.values[_s3])) * (5.0f))))))))))) + ((((ctx.values[_s3])) * (0.2f)))))));
}
}
}
