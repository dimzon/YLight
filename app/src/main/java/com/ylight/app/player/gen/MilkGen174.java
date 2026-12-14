package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen174 {
private MilkGen174() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot24-7 - Ascending to heaven 2.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_b");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((1.0f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((1.0f) * (((((1.6f) * (((float) Math.sin(((1.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((1.0f) * (((((1.5f) * (((float) Math.sin(((1.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.0f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.14f) * (((float) Math.sin((ctx.values[_s1]))))))));
}
}
}
