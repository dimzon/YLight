package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen315 {
private MilkGen315() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & Geiss + TobiasWolfBoi - Space Gelatin (Color Xplosion).milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("dx");
_s7 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min(1.0f, (Math.max(0.0f, (((((ctx.values[_s0])) - (1.0f))) * (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.01f) * (((((0.6f) * (((float) Math.sin(((0.038f) * ((ctx.values[_s5])))))))) + (((0.4f) * (((float) Math.sin(((0.054f) * ((ctx.values[_s5]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.434f) * ((ctx.values[_s5])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s5]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.384f) * ((ctx.values[_s5])))))))) + (((0.4f) * (((float) Math.sin(((0.477f) * ((ctx.values[_s5]))))))))))))))));
}
}
}
