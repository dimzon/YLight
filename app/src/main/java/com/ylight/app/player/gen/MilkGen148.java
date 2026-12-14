package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen148 {
private MilkGen148() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Acid Angel - REvisitation.milk|M|frame", new P0());
m.put("Goody - Acid Angel - REvisitation.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("redsine");
_s6 = ctx.slotFor("greensine");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("bluesine");
_s9 = ctx.slotFor("redif");
_s10 = ctx.slotFor("greenif");
_s11 = ctx.slotFor("blueif");
_s12 = ctx.slotFor("ob_r");
_s13 = ctx.slotFor("ob_g");
_s14 = ctx.slotFor("ob_b");
_s15 = ctx.slotFor("wave_x");
_s16 = ctx.slotFor("wave_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) * (0.3333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s0])))) * (((float) Math.sin((((ctx.values[_s4])) * (1.21f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s4])) * (1.133f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s7])))) * (((float) Math.sin((((ctx.values[_s4])) * (1.114f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s0])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : (((((((ctx.values[_s9])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s9])) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s1])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : (((((((ctx.values[_s10])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s10])) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s7])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : (((((((ctx.values[_s11])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s11])) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((0.2f) * (((float) Math.sin(((0.32f) * ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((0.2f) * (((float) Math.cos(((0.32f) * ((ctx.values[_s4]))))))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("dx");
_s6 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) + (((0.005f) * (((float) Math.sin((((ctx.values[_s2])) * (1.463f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) + (((0.005f) * (((float) Math.sin((((ctx.values[_s2])) * (1.222f)))))))))));
}
}
}
