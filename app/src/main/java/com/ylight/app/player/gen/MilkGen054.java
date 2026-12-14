package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen054 {
private MilkGen054() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S.+Phat Cool Bug.milk|M|init", new P0());
m.put("Eo.S.+Phat Cool Bug.milk|M|frame", new P1());
m.put("Eo.S.+Phat Cool Bug.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("mv_r");
_s7 = ctx.slotFor("mv_g");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("musictime");
_s10 = ctx.slotFor("q4");
_s11 = ctx.slotFor("q5");
_s12 = ctx.slotFor("dx");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("rot");
_s15 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.55f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s5])) * (1.324f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s5])) * (1.371f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.02f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.01f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.1f))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.cos((((ctx.values[_s9])) * (0.069f))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s14]))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q4");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("rd");
_s5 = ctx.slotFor("cx");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("zm");
_s8 = ctx.slotFor("nx");
_s9 = ctx.slotFor("ny");
_s10 = ctx.slotFor("ag");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((((ctx.values[_s0])) - (0.5f))) - ((ctx.values[_s1])))) * (1.7f))))) + ((EelRuntime.sqr((((((((ctx.values[_s2])) - (0.5f))) + ((ctx.values[_s3])))) * (1.2f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((-(5.5f))) * (((float) Math.log(Math.max(1e-12f, ((((float) Math.sqrt(Math.max(0f, 2.0f)))) - ((ctx.values[_s4]))))))))) - (0.24f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((Math.max((Math.abs((ctx.values[_s7]))), 0.99f))) * ((EelRuntime.sgn((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s0])) - (0.5f))) - ((ctx.values[_s1])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s2])) - (0.5f))) + ((ctx.values[_s3])))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s8])))) + ((EelRuntime.sqr((ctx.values[_s9])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.atan(((_t0 = ((ctx.values[_s8]))) != 0f ? ((ctx.values[_s9])) / _t0 : 0f))))));
}
}
}
