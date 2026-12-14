package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen320 {
private MilkGen320() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & fishbrain + flexi + geiss - The Machine that conquered the Aether.milk|M|frame", new P0());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (12.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.38f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.54f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.434f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.384f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.477f) * ((ctx.values[_s0]))))))))))))))));
}
}
}
