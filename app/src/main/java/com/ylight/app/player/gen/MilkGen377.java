package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen377 {
private MilkGen377() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot - Crosshair Dimension (Light of Ages).milk|M|init", new P0());
m.put("Zylot - Crosshair Dimension (Light of Ages).milk|M|frame", new P1());
m.put("Zylot - Crosshair Dimension (Light of Ages).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bassc");
_s1 = ctx.slotFor("midc");
_s2 = ctx.slotFor("mcount");
_s3 = ctx.slotFor("bcount");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("warp");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("bassc");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("midc");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("q2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) > ((ctx.values[_s3]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + ((((ctx.values[_s2])) * (0.07f))))) : ((((ctx.values[_s3])) - (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + ((((ctx.values[_s4])) * (0.07f))))) : ((((ctx.values[_s5])) - (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s5]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.pow((ctx.values[_s0]), 2.0f)))));
}
}
}
