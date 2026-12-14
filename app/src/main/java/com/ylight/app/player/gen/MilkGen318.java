package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen318 {
private MilkGen318() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & fishbrain + geiss + martin  - Flowercraft.milk|M|frame", new P0());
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
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("treb_mem");
_s1 = ctx.slotFor("treb_att");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("wave_r");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ib_g");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("q32");
_s10 = ctx.slotFor("q31");
_s11 = ctx.slotFor("q30");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.25f) * ((ctx.values[_s0])))) + (((0.25f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.7f) + (((0.4f) * (((float) Math.sin((((((ctx.values[_s2])) + ((ctx.values[_s0])))) * (0.133f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.7f) + (((0.4f) * (((float) Math.sin((((((ctx.values[_s2])) + ((ctx.values[_s0])))) * (0.2333f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.7f) + (((0.4f) * (((float) Math.cos((((((ctx.values[_s2])) + ((ctx.values[_s0])))) * (0.3533f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s5]))));
}
}
}
