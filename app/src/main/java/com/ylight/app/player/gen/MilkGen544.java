package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen544 {
private MilkGen544() {}
public static void register(Map<String, Eel.Program> m) {
m.put("raron - fourth state of Milkdrop 2.milk|M|init", new P0());
m.put("raron - fourth state of Milkdrop 2.milk|M|frame", new P1());
m.put("raron - fourth state of Milkdrop 2.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("q4");
_s3 = ctx.slotFor("q5");
_s4 = ctx.slotFor("q6");
_s5 = ctx.slotFor("q8");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("bass");
_s9 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s0])) * (0.4f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (0.14f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (0.21f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s0])) * (0.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((1.01f) + (((0.01f) * (((float) Math.cos((((ctx.values[_s6])) * (3.1415f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((-(0.002f))) * ((ctx.values[_s8]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("dx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.001f) * (((float) Math.sin((((ctx.values[_s0])) * ((ctx.values[_s1]))))))))));
}
}
}
