package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen528 {
private MilkGen528() {}
public static void register(Map<String, Eel.Program> m) {
m.put("new/Serge - MilkDrop2077.R015.milk|M|init", new P0());
m.put("new/Serge - MilkDrop2077.R015.milk|M|frame", new P1());
m.put("new/Serge - MilkDrop2077.R015.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.11f)));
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
_s1 = ctx.slotFor("rot1");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("wave_x");
_s5 = ctx.slotFor("wave_r");
_s6 = ctx.slotFor("wave_g");
_s7 = ctx.slotFor("wave_b");
_s8 = ctx.slotFor("cx");
_s9 = ctx.slotFor("cy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (1.18f)) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.58f) + (((((float) Math.cos((((ctx.values[_s3])) * (2.6f))))) * (0.32f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t0 = (100.0f)) != 0f ? (((float) (int) ((EelRuntime.rand(ctx, 101.0f))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t1 = (100.0f)) != 0f ? (((float) (int) ((EelRuntime.rand(ctx, 101.0f))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t2 = (100.0f)) != 0f ? (((float) (int) ((EelRuntime.rand(ctx, 101.0f))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.43f) + (((((((float) Math.sin((((ctx.values[_s3])) * (3.0f))))) * (0.85f))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.51f) + (((((((float) Math.cos((((ctx.values[_s3])) * (3.0f))))) * (0.77f))) * ((ctx.values[_s1]))))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (0.38f)) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s1])))) : ((ctx.values[_s1]))))));
}
}
}
