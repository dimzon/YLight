package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen007 {
private MilkGen007() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Contortion (Escher's Tunnel Mix).milk|M|frame", new P0());
m.put("Aderrasi - Contortion (Escher's Tunnel Mix).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("ing");
_s9 = ctx.slotFor("wave_x");
_s10 = ctx.slotFor("wave_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.25f) * (((float) Math.sin(((1.4f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.25f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((0.25f) * (((float) Math.sin(((1.7f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.11f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + (((0.25f) * (((float) Math.sin(((1.84f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.3f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.3f) + (((0.3f) * (((float) Math.sin(((1.56f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.3f) + (((0.3f) * (((float) Math.sin(((2.15f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.3f) + (((0.3f) * (((float) Math.cos(((1.4f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((2.0f) * (((float) Math.sin(((0.25f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.0257f) * (((float) Math.sin((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.0257f) * (((float) Math.cos((ctx.values[_s1]))))))))));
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
private int _s11;
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("cy");
_s11 = ctx.slotFor("mid");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("dx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((((((((ctx.values[_s6])) > (1.0f)) ? 1f : 0f)) * (0.25f))) * (((1.0f) - ((ctx.values[_s7])))))) * (((100.0f) * ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.2f) * (((0.5f) - ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((((((((ctx.values[_s6])) > (1.0f)) ? 1f : 0f)) * (0.25f))) * (((float) Math.sin((ctx.values[_s2])))))) * (((100.0f) * ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((((((((((ctx.values[_s11])) > (1.0f)) ? 1f : 0f)) * (0.25f))) * (((float) Math.cos((ctx.values[_s2])))))) * (((100.0f) * ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((ctx.values[_s3]))))));
}
}
}
