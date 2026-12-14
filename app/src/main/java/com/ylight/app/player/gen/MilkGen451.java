package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen451 {
private MilkGen451() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/shifter - tumbling cubes (endless) radial blur.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("fin");
_s3 = ctx.slotFor("sw");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("tic");
_s6 = ctx.slotFor("monitor");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("mid_att");
_s10 = ctx.slotFor("treb_att");
_s11 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) - ((ctx.values[_s2])))) > (0.06f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s3])) != 0f ? ((ctx.values[_s1])) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) != 0f ? (0.85f) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.1f) * ((((((ctx.values[_s7])) * (9.0f))) + ((((((((ctx.values[_s8])) + ((ctx.values[_s9])))) + ((ctx.values[_s10])))) * (0.333333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((5.0f) - ((((ctx.values[_s7])) * (3.5f)))))));
}
}
}
