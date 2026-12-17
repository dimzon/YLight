package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen002 {
private MilkGen002() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi + Geiss - Airhandler (Kali Mix) - Painterly Kaleidoscope 2.milk|M|frame", new P0());
m.put("Aderrasi + Geiss - Airhandler (Kali Mix) - Painterly Kaleidoscope 2.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s1])) * (1.33f)))))))))));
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
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("sx");
_s6 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.05f) * (((((((float) Math.sin(((6.0f) * ((ctx.values[_s1])))))) + (((((float) Math.sin(((float) Math.sin((((((((ctx.values[_s2])) * (2.0f))) * (((float) Math.sin((ctx.values[_s2])))))) * ((ctx.values[_s3])))))))) * (0.3f))))) - (((((float) Math.cos((ctx.values[_s3])))) * (0.1f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((0.5f) * (((float) Math.sin(((0.5f) - ((ctx.values[_s3])))))))) * (((float) Math.cos(((((0.02f) * (((0.5f) - ((ctx.values[_s3])))))) + ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s3])))))) * (((float) Math.sin(((0.733f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) < (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s3])))))) * (((float) Math.cos(((0.953f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((((0.05f) * (((1.0f) - ((ctx.values[_s3])))))) * (((((ctx.values[_s3])) < (0.5f)) ? 1f : 0f))))))));
}
}
}
