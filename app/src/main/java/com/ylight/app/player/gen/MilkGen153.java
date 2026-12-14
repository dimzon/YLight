package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen153 {
private MilkGen153() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Lights in the Sky.milk|M|init", new P0());
m.put("Goody - Lights in the Sky.milk|M|frame", new P1());
m.put("Goody - Lights in the Sky.milk|M|pixel", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("q4");
_s4 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((0.05f) * (((float) Math.cos((((ctx.values[_s2])) * (0.52f))))))) * (((float) Math.cos((((ctx.values[_s2])) * (0.39f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((0.05f) * (((float) Math.sin((((ctx.values[_s2])) * (0.44f))))))) * (((float) Math.cos((((ctx.values[_s2])) * (0.71f)))))))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (0.01f))) + (((((0.75f) * ((ctx.values[_s1])))) * ((ctx.values[_s2]))))))));
}
}
}
