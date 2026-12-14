package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen161 {
private MilkGen161() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - Unstable Sonic Reactor - Final.milk|M|frame", new P0());
m.put("Goody - Unstable Sonic Reactor - Final.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("echo_alpha");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("wave_r");
_s6 = ctx.slotFor("wave_g");
_s7 = ctx.slotFor("wave_b");
_s8 = ctx.slotFor("wave_mystery");
_s9 = ctx.slotFor("asepctx");
_s10 = ctx.slotFor("asepcty");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.85f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s1])) * (0.922f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.0f) + (((((((((ctx.values[_s3])) > (1.0f)) ? 1f : 0f)) * (0.01f))) * (((float) Math.sin((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.75f) + (((0.25f) * (((float) Math.sin((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.75f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (0.882f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.25f) * (((float) Math.sin((((ctx.values[_s1])) * (1.347f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * ((ctx.values[_s9])))) * ((ctx.values[_s10]))))));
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("volsine");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("rot");
_s8 = ctx.slotFor("sy");
_s9 = ctx.slotFor("sx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) * (0.05f))) * (((float) Math.sin((((ctx.values[_s3])) * (((((((0.1f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s1])))))) + (((0.1f) * ((ctx.values[_s2]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((((((ctx.values[_s6])) < (0.3f)) ? 1f : 0f)) * (1.0f))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((0.25f) * (((float) Math.sin((((ctx.values[_s6])) * (0.38f))))))) * (((((ctx.values[_s6])) > (0.48f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((((0.08f) * (((float) Math.sin((((((ctx.values[_s6])) * (12.0f))) + ((ctx.values[_s3])))))))) * (((float) Math.cos((((((ctx.values[_s3])) * (0.11f))) + ((((ctx.values[_s3])) * (0.233f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((((((((ctx.values[_s6])) < (0.4f)) ? 1f : 0f)) * (0.019f))) * (((float) Math.sin((((ctx.values[_s3])) * (0.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((((((ctx.values[_s6])) < (0.4f)) ? 1f : 0f)) * (0.019f))) * (((float) Math.sin((((ctx.values[_s3])) * (0.46f)))))))))));
}
}
}
