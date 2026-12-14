package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen240 {
private MilkGen240() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Reenen - phoenix.milk|M|frame", new P0());
m.put("Reenen - phoenix.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("wave_r");
_s7 = ctx.slotFor("wave_b");
_s8 = ctx.slotFor("dy");
_s9 = ctx.slotFor("sx");
_s10 = ctx.slotFor("wave_x");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (20.0f)) != 0f ? ((((((((ctx.values[_s0])) * (5.0f))) + ((((ctx.values[_s1])) * (3.0f))))) + ((((ctx.values[_s2])) * (2.0f))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + (((_t1 = (10.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f)))) + (((0.1f) * (((float) Math.sin(((3.21f) * ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((_t2 = (10.0f)) != 0f ? ((ctx.values[_s3])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t3 = (10.0f)) != 0f ? ((ctx.values[_s3])) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) - (((_t4 = (30.0f)) != 0f ? ((ctx.values[_s3])) / _t4 : 0f)))) + (((0.0015f) * (((float) Math.sin(((0.56f) * ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((_t5 = (50.0f)) != 0f ? ((ctx.values[_s3])) / _t5 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((_t6 = (50.0f)) != 0f ? ((ctx.values[_s3])) / _t6 : 0f))))));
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
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("q3");
_s6 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((0.5f) > ((ctx.values[_s0]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((EelRuntime.nz(((((ctx.values[_s2])) > (0.55f)) ? 1f : 0f)) || EelRuntime.nz((((0.45f) > ((ctx.values[_s2]))) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((float) Math.pow((((ctx.values[_s4])) + (0.95f)), 4.0f))) - (1.0f))) * (0.1f))) * ((((ctx.values[_s0])) + (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((EelRuntime.nz((ctx.values[_s1])) || EelRuntime.nz((ctx.values[_s3]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : ((ctx.values[_s6]))))));
}
}
}
