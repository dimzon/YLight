package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen406 {
private MilkGen406() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Mstress & Juppy - Dancer.milk|M|init", new P0());
m.put("affected/Mstress & Juppy - Dancer.milk|M|frame", new P1());
m.put("affected/Mstress & Juppy - Dancer.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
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
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("meanmid");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("middiff");
_s4 = ctx.slotFor("mi");
_s5 = ctx.slotFor("mi_prg");
_s6 = ctx.slotFor("gam");
_s7 = ctx.slotFor("q1");
_s8 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.3f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.01f) * ((((((ctx.values[_s1])) * (99.0f))) + ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) - ((ctx.values[_s1])))) * (15.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.min(((((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s3])))) * (0.005f)), 0.11f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs((((ctx.values[_s6])) - (((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s5]))));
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
private int _s7;
private int _s8;
private int _s9;
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ylim");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("dx");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("x");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("cy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) - (((((((ctx.values[_s2])) < ((ctx.values[_s0]))) ? 1f : 0f)) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((((0.01f) * ((ctx.values[_s5])))) * (((1.0f) - ((((ctx.values[_s6])) * (2.0f))))))) * (((((ctx.values[_s2])) < ((ctx.values[_s0]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.051f) * (((((ctx.values[_s2])) < ((ctx.values[_s0]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (16.0f)) != 0f ? (((float) (int) ((((ctx.values[_s8])) * (16.0f))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t1 = (16.0f)) != 0f ? (((float) (int) ((((ctx.values[_s2])) * (16.0f))))) / _t1 : 0f))));
}
}
}
