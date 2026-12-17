package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen021 {
private MilkGen021() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Bmelgren & Krash - Rainbow Orb Peacock (Lonely Signal Gone Mad Mix).milk|M|frame", new P0());
m.put("Bmelgren & Krash - Rainbow Orb Peacock (Lonely Signal Gone Mad Mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("mid");
_s4 = ctx.slotFor("x_wave_x");
_s5 = ctx.slotFor("wave_r");
_s6 = ctx.slotFor("wave_g");
_s7 = ctx.slotFor("wave_b");
_s8 = ctx.slotFor("treb_att");
_s9 = ctx.slotFor("treb_effect");
_s10 = ctx.slotFor("bass_att");
_s11 = ctx.slotFor("net_effect");
_s12 = ctx.slotFor("zoom");
_s13 = ctx.slotFor("rot");
_s14 = ctx.slotFor("rot_residual");
_s15 = ctx.slotFor("bass_thresh");
_s16 = ctx.slotFor("time");
_s17 = ctx.slotFor("shift");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.3f) * (((float) Math.sin((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) + (((float) Math.sin((((-((ctx.values[_s4])))) * (6.28f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs(((float) Math.sin(((((2.0f) * ((ctx.values[_s4])))) * (6.28f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((((ctx.values[_s4])) * (6.28f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s8])) > (1.4f)) ? 1f : 0f)) != 0f ? (((float) Math.pow(0.99f, (ctx.values[_s8])))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s10])) > (((0.8f) * ((ctx.values[_s8]))))) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) * (1.027f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s15]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s15]))) ? 1f : 0f)))) * ((((((((ctx.values[_s15])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((float) Math.tan((((ctx.values[_s16])) * (7.0f))))) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s17])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s17])) < ((-(0.1f)))) ? 1f : 0f)) != 0f ? ((-(0.1f))) : ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s15])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s17])) : ((ctx.values[_s14]))))));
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
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("rad");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((((float) Math.sin((ctx.values[_s1])))) == (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s0])) : (((_t0 = ((EelRuntime.sqr((((ctx.values[_s2])) * (1.5f)))))) != 0f ? (((float) Math.sin(((1.0f) - ((ctx.values[_s3])))))) / _t0 : 0f))))))));
}
}
}
