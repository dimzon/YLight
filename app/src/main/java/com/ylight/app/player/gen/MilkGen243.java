package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen243 {
private MilkGen243() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rocke - Cold Love (Tei Zwaa).milk|M|frame", new P0());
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
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("wave_g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s1])) * (3.14f))))))))) + (((0.2f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s1])) * (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.2f) * ((ctx.values[_s2]))))))));
}
}
}
