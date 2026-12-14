package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen374 {
private MilkGen374() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot & Rovastar - A Million Miles From Earth (Fog Of Time Mix (Vessel reMix) ).milk|M|frame", new P0());
m.put("Zylot & Rovastar - A Million Miles From Earth (Fog Of Time Mix (Vessel reMix) ).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("thresh");
_s6 = ctx.slotFor("dx_r");
_s7 = ctx.slotFor("dy_r");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("mv_l");
_s12 = ctx.slotFor("mv_y");
_s13 = ctx.slotFor("mv_dy");
_s14 = ctx.slotFor("zoom");
_s15 = ctx.slotFor("wave_r");
_s16 = ctx.slotFor("ib_b");
_s17 = ctx.slotFor("wave_b");
_s18 = ctx.slotFor("wave_g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.9f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s1])) * (0.894f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.43f) + (((0.13f) * (((float) Math.sin((((ctx.values[_s1])) * (0.14f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)))) * ((((((((ctx.values[_s5])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.1f) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((1.1f) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((((ctx.values[_s10])) + ((ctx.values[_s4])))) > (2.6f)) ? 1f : 0f)) != 0f ? (((21.0f) * ((ctx.values[_s6])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s10])) > (1.3f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 10000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (-(0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - (((0.02f) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s3]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) < (((0.3f) + (((0.1f) * (((float) Math.sin((ctx.values[_s1]))))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + ((-(0.6f))))) : ((ctx.values[_s2]))))));
}
}
}
