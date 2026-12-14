package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen308 {
private MilkGen308() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & Flexi + Geiss + Rovastar + Unchained - Blurred Echoes (reflecto fucukp).milk|M|frame", new P0());
m.put("Stahlregen & Flexi + Geiss + Rovastar + Unchained - Blurred Echoes (reflecto fucukp).milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("treb");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("wave_r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.45f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (1.33f))))))))) + (((0.25f) * (((float) Math.sin((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((0.45f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (1.13f))))))))) + (((0.25f) * (((0.33f) * ((((((ctx.values[_s3])) + ((ctx.values[_s1])))) + ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((0.45f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s0])) * (1.23f))))))))) + (((0.25f) * (((float) Math.sin((ctx.values[_s3]))))))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("dy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (0.5f)) ? 1f : 0f)) != 0f ? (((_t0 = (10.0f)) != 0f ? (((float) Math.sin(((0.5f) - ((ctx.values[_s0])))))) / _t0 : 0f)) : (((_t1 = (35.0f)) != 0f ? (((float) Math.log10(Math.max(1e-12f, ((_t2 = ((ctx.values[_s0]))) != 0f ? (1.0f) / _t2 : 0f))))) / _t1 : 0f))))));
}
}
}
