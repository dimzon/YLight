package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen376 {
private MilkGen376() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot - In death there is life (Geiss Layered Mix).milk|M|frame", new P0());
m.put("Zylot - In death there is life (Geiss Layered Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s2])) * (1.33f))))))))) + ((((ctx.values[_s3])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + (((0.2f) * (((float) Math.sin((ctx.values[_s2])))))))) + ((((ctx.values[_s5])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s2])) * (0.988f))))))))) + ((((ctx.values[_s7])) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) + ((((ctx.values[_s3])) * (0.01f)))))));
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("treb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * (0.01f))) * ((ctx.values[_s2]))))))));
}
}
}
