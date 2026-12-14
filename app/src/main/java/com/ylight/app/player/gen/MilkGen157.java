package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen157 {
private MilkGen157() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Need.milk|M|init", new P0());
m.put("Goody - Need.milk|M|frame", new P1());
m.put("Goody - Need.milk|M|pixel", new P3());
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
private int _s15;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("mid");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("vol");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("redsine");
_s8 = ctx.slotFor("greensine");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("bluesine");
_s11 = ctx.slotFor("redif");
_s12 = ctx.slotFor("greenif");
_s13 = ctx.slotFor("blueif");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))) * (0.3333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s2])))) * (((float) Math.sin((((ctx.values[_s6])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s3])))) * (((float) Math.sin((((ctx.values[_s6])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s9])))) * (((float) Math.sin((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s2])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : (((((((ctx.values[_s11])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s11])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s3])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : (((((((ctx.values[_s12])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s12])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s9])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s10])) : (((((((ctx.values[_s13])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s13])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.5f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s6])) * (0.52f))))))) * (((float) Math.cos((((ctx.values[_s6])) * (0.39f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s6])) * (0.44f))))))) * (((float) Math.cos((((ctx.values[_s6])) * (0.71f)))))))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sy");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("treb_att");
_s5 = ctx.slotFor("sx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.1f) * (((float) Math.cos(((((float) Math.sin((((((ctx.values[_s1])) * (40.0f))) + ((ctx.values[_s2])))))) - (((((((float) Math.sin(((((20.0f) * ((ctx.values[_s3])))) + ((ctx.values[_s2])))))) * (0.5f))) * ((ctx.values[_s4]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.1f) * (((float) Math.sin(((((float) Math.cos((((((ctx.values[_s3])) * (40.0f))) + ((ctx.values[_s2])))))) + (((((((float) Math.cos((((((ctx.values[_s1])) * (20.0f))) + ((ctx.values[_s2])))))) * (0.5f))) * ((ctx.values[_s4]))))))))))))));
}
}
}
