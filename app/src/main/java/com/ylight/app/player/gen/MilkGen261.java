package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen261 {
private MilkGen261() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - A Million Miles From Earth (Wormhole Mix).milk|M|frame", new P0());
m.put("Rovastar - A Million Miles From Earth (Wormhole Mix).milk|M|pixel", new P1());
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
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("thresh");
_s8 = ctx.slotFor("dx_r");
_s9 = ctx.slotFor("dy_r");
_s10 = ctx.slotFor("q1");
_s11 = ctx.slotFor("dx");
_s12 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s1])) * (0.894f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.53f) + (((0.33f) * (((float) Math.sin((((ctx.values[_s1])) * (1.14f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.2f) + (((0.2f) * (((1.0f) - ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s6])) > ((ctx.values[_s7]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s6])) > ((ctx.values[_s7]))) ? 1f : 0f)))) * ((((((((ctx.values[_s7])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s7])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s7])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((ctx.values[_s7])) == (2.0f)) ? 1f : 0f)) * (0.004f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - (((((ctx.values[_s7])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.1f) * ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.1f) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((((ctx.values[_s4])) > (1.35f)) ? 1f : 0f)) != 0f ? (((31.0f) * ((ctx.values[_s8])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s4])) > (1.3f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s12]))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("zoomexp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (((((0.01f) * ((ctx.values[_s1])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.0f) + (((0.2f) * ((((ctx.values[_s2])) - (((0.2f) * ((ctx.values[_s1]))))))))))));
}
}
}
