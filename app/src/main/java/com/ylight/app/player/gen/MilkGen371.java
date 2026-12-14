package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen371 {
private MilkGen371() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot & Idiot - Face BDRV et  AL  rmx ketama mix.milk|M|frame", new P0());
m.put("Zylot & Idiot - Face BDRV et  AL  rmx ketama mix.milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("ang");
_s8 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((1.2f) * ((Math.abs(((((2.0f) * ((ctx.values[_s4])))) * (((((((1.5f) * (((((((float) Math.sin(((2.0f) * ((ctx.values[_s0])))))) * (((0.5f) - ((ctx.values[_s6])))))) * (((float) Math.sin(((8.0f) * ((ctx.values[_s7])))))))))) * ((ctx.values[_s0])))) * (4.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((1.2f) * ((Math.abs(((((2.0f) * ((ctx.values[_s3])))) * (((((((1.5f) * (((((((float) Math.sin(((4.0f) * ((ctx.values[_s0])))))) * (((1.0f) - ((ctx.values[_s6])))))) * (((float) Math.sin(((8.0f) * ((ctx.values[_s7])))))))))) * ((ctx.values[_s0])))) * (4.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((2.0f) * ((((ctx.values[_s4])) * (((((2.5f) * (((((((float) Math.cos(((3.0f) * ((ctx.values[_s0])))))) * (0.5f))) - ((((ctx.values[_s6])) * (((float) Math.sin(((12.0f) * ((ctx.values[_s6])))))))))))) * ((ctx.values[_s0]))))))))))));
}
}
}
