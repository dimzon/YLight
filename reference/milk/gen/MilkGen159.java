package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen159 {
private MilkGen159() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - The Wild Vort.milk|M|init", new P0());
m.put("Goody - The Wild Vort.milk|M|frame", new P1());
m.put("Goody - The Wild Vort.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.1f)));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("redsine");
_s5 = ctx.slotFor("mid");
_s6 = ctx.slotFor("greensine");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("bluesine");
_s9 = ctx.slotFor("redif");
_s10 = ctx.slotFor("greenif");
_s11 = ctx.slotFor("blueif");
_s12 = ctx.slotFor("ib_r");
_s13 = ctx.slotFor("ib_g");
_s14 = ctx.slotFor("ib_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s2])))) * (((float) Math.sin((((ctx.values[_s3])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s5])))) * (((float) Math.sin((((ctx.values[_s3])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s7])))) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.9f) * (((((((ctx.values[_s2])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s4])) : (((((((ctx.values[_s9])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s9])) * (0.98f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.8f) * (((((((ctx.values[_s5])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : (((((((ctx.values[_s10])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s10])) * (0.8f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.8f) * (((((((ctx.values[_s7])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : (((((((ctx.values[_s11])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s11])) * (0.8f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s11]))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("mid_att");
_s3 = ctx.slotFor("ang2");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin((((((((ctx.values[_s0])) * (3.0f))) + ((ctx.values[_s1])))) + (((0.05f) * (((float) Math.sin((((ctx.values[_s1])) * (((((ctx.values[_s2])) > (1.2f)) ? 1f : 0f))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.2f) * ((ctx.values[_s3]))))));
}
}
}
