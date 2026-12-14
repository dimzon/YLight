package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen303 {
private MilkGen303() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Shreyas - Carnival.milk|M|init", new P0());
m.put("Shreyas - Carnival.milk|M|frame", new P1());
m.put("Shreyas - Carnival.milk|M|pixel", new P2());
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
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("ti");
_s4 = ctx.slotFor("t1");
_s5 = ctx.slotFor("q2");
_s6 = ctx.slotFor("t");
_s7 = ctx.slotFor("q3");
_s8 = ctx.slotFor("q4");
_s9 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.67f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) > (1.3f)) ? 1f : 0f)) != 0f ? (0.3f) : ((((ctx.values[_s3])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + (0.01f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s1])))) * (((float) Math.cos((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s4])))) * (((float) Math.cos((ctx.values[_s6])))))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos((((ctx.values[_s1])) + (1.0f))))) * (((float) Math.sin((((ctx.values[_s1])) - (6.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s3]))));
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("sy");
_s6 = ctx.slotFor("mid");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((ctx.values[_s0])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s2])))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((((ctx.values[_s4])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((ctx.values[_s6])) * (0.01f)))))));
}
}
}
