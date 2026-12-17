package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen313 {
private MilkGen313() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & aderrasi + martin + rocke + rovastar - Charmed Spun Sugar.milk|M|frame", new P0());
m.put("Stahlregen & aderrasi + martin + rocke + rovastar - Charmed Spun Sugar.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("wave_mystery");
_s6 = ctx.slotFor("decay");
_s7 = ctx.slotFor("frame");
_s8 = ctx.slotFor("mv_b");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("cy");
_s11 = ctx.slotFor("q1");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.1f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.072f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.1f) * (((((0.6f) * (((float) Math.sin(((0.888f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.918f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.335f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.4f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) * (((float) Math.sin(((0.35f) * ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - (((0.01f) * ((((((_t0 = (50.0f)) != 0f ? ((ctx.values[_s7])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.2f) * (((float) Math.sin((((ctx.values[_s1])) * (1.411f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.08f) * (((float) Math.sin((((ctx.values[_s1])) * (1.315f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.08f) * (((float) Math.sin((((ctx.values[_s1])) * (1.127f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin(((((((float) Math.sin(((1.211f) * ((ctx.values[_s1])))))) + (((float) Math.cos(((0.887f) * ((ctx.values[_s1])))))))) - (((float) Math.sin(((1.453f) * ((ctx.values[_s1]))))))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("ang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.1f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (((0.15f) * (((float) Math.sin((((ctx.values[_s3])) - ((ctx.values[_s4]))))))))))));
}
}
}
