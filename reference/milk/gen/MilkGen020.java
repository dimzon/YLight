package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen020 {
private MilkGen020() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - What Cannot Be Undone.milk|M|frame", new P0());
m.put("Aderrasi - What Cannot Be Undone.milk|M|pixel", new P1());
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
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.35f) * (((float) Math.sin(((1.4f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.5f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((0.35f) * (((float) Math.sin(((1.7f) * ((ctx.values[_s1])))))))))) - (((0.25f) * (((float) Math.sin(((1.11f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + (((0.35f) * (((float) Math.sin(((1.84f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.3f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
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
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("dy");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("x");
_s9 = ctx.slotFor("nx");
_s10 = ctx.slotFor("ny");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + ((ctx.values[_s4])))) + (((((((ctx.values[_s6])) < (0.5f)) ? 1f : 0f)) * (0.005f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) - ((ctx.values[_s4])))) - (((((((ctx.values[_s6])) > (0.5f)) ? 1f : 0f)) * (0.005f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s7])) + ((ctx.values[_s3])))) + (((((((ctx.values[_s6])) > (((float) Math.sin((ctx.values[_s2]))))) ? 1f : 0f)) * (0.005f))))) - (((((((ctx.values[_s6])) < (((0.8f) * (((float) Math.sin((ctx.values[_s2]))))))) ? 1f : 0f)) * (0.005f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s7])) + ((ctx.values[_s3])))) + (((((((ctx.values[_s6])) > (((0.76f) * (((float) Math.sin(((1.2f) * ((ctx.values[_s2]))))))))) ? 1f : 0f)) * (0.005f))))) - (((((((ctx.values[_s6])) < (((0.55f) * (((float) Math.sin(((2.0f) * ((ctx.values[_s2]))))))))) ? 1f : 0f)) * (0.005f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((0.8f) * ((ctx.values[_s8])))) * (((float) Math.sin((ctx.values[_s2])))))) - (((((0.4f) * ((ctx.values[_s8])))) * (((float) Math.sin(((1.22f) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((0.8f) * ((ctx.values[_s6])))) * (((float) Math.cos((ctx.values[_s2])))))) - (((((0.4f) * ((ctx.values[_s6])))) * (((float) Math.cos(((1.4f) * ((ctx.values[_s2]))))))))))));
}
}
}
