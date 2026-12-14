package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen309 {
private MilkGen309() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & Boz + Eo.S + Geiss + Phat + Rovastar + Zylot - Machine Code (Relief Block Mix).milk|M|init", new P0());
m.put("Stahlregen & Boz + Eo.S + Geiss + Phat + Rovastar + Zylot - Machine Code (Relief Block Mix).milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
public void exec(Eel.Context ctx) {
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
_s0 = ctx.slotFor("dy");
_s1 = ctx.slotFor("red_rand");
_s2 = ctx.slotFor("blue_rand");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("wave_r");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("wave_g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.0085f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 100.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 100.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((0.01f) * ((ctx.values[_s1])))) + (((0.2f) * (((float) Math.sin((((ctx.values[_s3])) * (1.311f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((0.01f) * ((ctx.values[_s2])))) - (((0.2f) * (((float) Math.sin((((ctx.values[_s3])) * (1.46f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((1.0f) - (((0.5f) * ((((ctx.values[_s4])) + ((ctx.values[_s5])))))))) + (((0.2f) * (((float) Math.cos((((ctx.values[_s3])) * (0.789f)))))))))));
}
}
}
