package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen149 {
private MilkGen149() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Aurora Totalis.milk|M|init", new P0());
m.put("Goody - Aurora Totalis.milk|M|frame", new P1());
m.put("Goody - Aurora Totalis.milk|M|pixel", new P3());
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
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb_att");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("redsine");
_s7 = ctx.slotFor("greensine");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("bluesine");
_s10 = ctx.slotFor("redif");
_s11 = ctx.slotFor("greenif");
_s12 = ctx.slotFor("blueif");
_s13 = ctx.slotFor("q4");
_s14 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.3333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s5])) * (3.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s2])))) * (((float) Math.sin((((ctx.values[_s5])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.5f) + (((((0.15f) * ((ctx.values[_s8])))) * (((float) Math.sin((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s1])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : (((((((ctx.values[_s10])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s10])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s2])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : (((((((ctx.values[_s11])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s11])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s8])) > (1.2f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s9])) : (((((((ctx.values[_s12])) > (0.95f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s12])) * (0.85f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.95f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s5])) * (0.52f))))))) * (((float) Math.cos((((ctx.values[_s5])) * (0.39f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.95f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s5])) * (0.44f))))))) * (((float) Math.cos((((ctx.values[_s5])) * (0.71f)))))))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("treb_att");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((0.05f) * ((ctx.values[_s1])))) * ((ctx.values[_s2]))))))));
}
}
}
