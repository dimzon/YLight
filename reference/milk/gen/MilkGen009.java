package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen009 {
private MilkGen009() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Ghast Entity.milk|M|frame", new P0());
m.put("Aderrasi - Ghast Entity.milk|M|pixel", new P1());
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.25f) * (((float) Math.sin(((1.4f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.25f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((0.25f) * (((float) Math.sin(((1.7f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.11f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + (((0.25f) * (((float) Math.sin(((1.84f) * ((ctx.values[_s1])))))))))) + (((0.25f) * (((float) Math.sin(((2.3f) * ((ctx.values[_s1]))))))))))));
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
private int _s11;
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("bass");
_s9 = ctx.slotFor("ang");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("dx");
_s12 = ctx.slotFor("sx");
_s13 = ctx.slotFor("sy");
_s14 = ctx.slotFor("treb");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("mid");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (0.08f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((0.5f) - ((((((((ctx.values[_s6])) * ((ctx.values[_s7])))) * (0.2f))) * ((Math.abs(((float) Math.cos((((((ctx.values[_s7])) * ((ctx.values[_s8])))) - (((0.7f) * (((float) Math.sin((((ctx.values[_s9])) * (12.0f))))))))))))))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) + (((((float) Math.sin((ctx.values[_s2])))) * (((0.4f) * ((ctx.values[_s7])))))))) - (((((float) Math.sin(((((((((3.0f) * ((ctx.values[_s8])))) * (((float) Math.cos((((ctx.values[_s9])) * (16.0f))))))) * (0.3f))) - ((ctx.values[_s7])))))) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) + (((((float) Math.cos(((1.25f) * ((ctx.values[_s2])))))) * (((0.4f) * ((ctx.values[_s7])))))))) - (((((float) Math.cos(((((((((3.0f) * ((ctx.values[_s14])))) * (((float) Math.sin((((ctx.values[_s9])) * (16.0f))))))) * (0.3f))) - ((ctx.values[_s7])))))) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) - (((((float) Math.tan((ctx.values[_s2])))) * (((0.3f) * ((ctx.values[_s7])))))))) - (((((float) Math.sin((((((((ctx.values[_s16])) * (((float) Math.sin((((ctx.values[_s9])) * (6.0f))))))) * (0.3f))) - ((ctx.values[_s7])))))) * (0.1f)))))));
}
}
}
