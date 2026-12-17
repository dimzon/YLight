package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen155 {
private MilkGen155() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Need - Transcendance remix.milk|M|init", new P0());
m.put("Goody - Need - Transcendance remix.milk|M|frame", new P1());
m.put("Goody - Need - Transcendance remix.milk|M|pixel", new P3());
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
_s12 = ctx.slotFor("q4");
_s13 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) * (0.3333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s0])))) * (((float) Math.sin((((ctx.values[_s4])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s4])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s7])))) * (((float) Math.sin((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s0])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : (((((((ctx.values[_s9])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s9])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s1])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : (((((((ctx.values[_s10])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s10])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s7])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : (((((((ctx.values[_s11])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s11])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s4])) * (0.52f))))))) * (((float) Math.cos((((ctx.values[_s4])) * (0.39f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s4])) * (0.44f))))))) * (((float) Math.cos((((ctx.values[_s4])) * (0.71f)))))))))));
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
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("sy");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("sx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.015f) * ((ctx.values[_s1])))))) + (((((0.025f) * ((ctx.values[_s2])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.1f) * (((float) Math.cos(((((float) Math.sin((((((ctx.values[_s4])) * (40.0f))) + ((ctx.values[_s5])))))) - (((((((float) Math.sin(((((20.0f) * ((ctx.values[_s6])))) + ((ctx.values[_s5])))))) * (0.5f))) * ((ctx.values[_s2]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.025f) * (((float) Math.sin(((((float) Math.cos((((((ctx.values[_s6])) * (40.0f))) + ((ctx.values[_s5])))))) + (((((((float) Math.cos((((((ctx.values[_s4])) * (20.0f))) + ((ctx.values[_s5])))))) * (0.5f))) * ((ctx.values[_s2]))))))))))))));
}
}
}
