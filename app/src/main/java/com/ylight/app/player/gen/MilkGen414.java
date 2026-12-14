package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen414 {
private MilkGen414() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Tokyo corridor (shifter tumbling cubes remix).milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("vol");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("mid_att");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("q8");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("tin");
_s10 = ctx.slotFor("tic");
_s11 = ctx.slotFor("tb");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("tm");
_s14 = ctx.slotFor("q3");
_s15 = ctx.slotFor("tt");
_s16 = ctx.slotFor("q4");
_s17 = ctx.slotFor("aq1");
_s18 = ctx.slotFor("aq2");
_s19 = ctx.slotFor("aq3");
_s20 = ctx.slotFor("aq4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.1f) * ((((((ctx.values[_s1])) * (9.0f))) + ((((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))) * (0.333333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.4f) + ((((ctx.values[_s1])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((ctx.values[_s10])) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s10])) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s13])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((((ctx.values[_s10])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s15])) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.min((ctx.values[_s5]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 9.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0.0f)));
}
}
}
