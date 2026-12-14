package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen085 {
private MilkGen085() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - jellyfish jam.milk|M|frame", new P0());
m.put("Flexi - jellyfish jam.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.01f)));
}
}
public static final class P2 implements Eel.Program {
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("vx");
_s2 = ctx.slotFor("vy");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("xx");
_s7 = ctx.slotFor("yy");
_s8 = ctx.slotFor("cz");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("cx");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("w");
_s13 = ctx.slotFor("mx");
_s14 = ctx.slotFor("dx");
_s15 = ctx.slotFor("my");
_s16 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s0])) * (0.2f))))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s0])) * (0.2f))))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s0])) * (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s3])))) + (((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s3])))) - (((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.33f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((_t0 = ((ctx.values[_s9]))) != 0f ? (1.0f) / _t0 : 0f)) * (((1.0f) + (((float) Math.sqrt(Math.max(0f, (((((EelRuntime.sqr((ctx.values[_s8])))) + ((EelRuntime.sqr((((ctx.values[_s3])) - ((ctx.values[_s10])))))))) + ((EelRuntime.sqr((((ctx.values[_s4])) - ((ctx.values[_s11])))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s3])) - ((ctx.values[_s13])))) * ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s4])) - ((ctx.values[_s15])))) * ((ctx.values[_s12]))))));
}
}
}
