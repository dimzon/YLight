package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen249 {
private MilkGen249() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Loadus + Zylot - FractalDrop (Spark Machine v2.0).milk|M|frame", new P0());
m.put("Rovastar & Loadus + Zylot - FractalDrop (Spark Machine v2.0).milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("movement");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.01f) * ((((ctx.values[_s1])) + ((ctx.values[_s2])))))))) + (((0.001f) * (((float) Math.pow((((ctx.values[_s1])) + (1.0f)), 3.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("ang");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) ((int) ((((ctx.values[_s0])) + (0.0f))) & (int) (((float) Math.pow((((((ctx.values[_s1])) * (6.0f))) + ((((ctx.values[_s2])) * (((float) Math.sin((((((ctx.values[_s3])) * (4.0f))) + ((((ctx.values[_s4])) * (10.0f)))))))))), (((ctx.values[_s5])) * ((ctx.values[_s6])))))))))));
}
}
}
