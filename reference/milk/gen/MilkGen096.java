package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen096 {
private MilkGen096() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - psychenapping.milk|M|init", new P0());
m.put("Flexi - psychenapping.milk|M|frame", new P1());
m.put("Flexi - psychenapping.milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q11");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (((float) Math.asin(EelRuntime.clamp(1.0f, -1f, 1f))))) != 0f ? (0.5f) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("ib_r");
_s2 = ctx.slotFor("ib_g");
_s3 = ctx.slotFor("ib_b");
_s4 = ctx.slotFor("wave_r");
_s5 = ctx.slotFor("wave_g");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("wave_x");
_s8 = ctx.slotFor("wave_y");
_s9 = ctx.slotFor("t");
_s10 = ctx.slotFor("fps");
_s11 = ctx.slotFor("q12");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (1.25f))) * (4.0f))))) * (0.3f))) + (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (4.0f))))) * (0.3f))) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin(((((_t0 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) * (4.0f))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((1.0f) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s0])) * (3.0f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s0])) * (2.187f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((_t1 = ((ctx.values[_s10]))) != 0f ? (2.5f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) > (2.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s9])) - (2.0f))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (-((ctx.values[_s9]))))));
}
}
public static final class P3 implements Eel.Program {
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
private int _s17;
private int _s18;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("cx1");
_s4 = ctx.slotFor("cy1");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("d");
_s8 = ctx.slotFor("dir");
_s9 = ctx.slotFor("x1");
_s10 = ctx.slotFor("y1");
_s11 = ctx.slotFor("mid");
_s12 = ctx.slotFor("x2");
_s13 = ctx.slotFor("y2");
_s14 = ctx.slotFor("treb");
_s15 = ctx.slotFor("x3");
_s16 = ctx.slotFor("y3");
_s17 = ctx.slotFor("dx");
_s18 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s2])) * (0.618f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s2])) * (1.618f))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s0])) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((ctx.values[_s2])) * (2.618f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((ctx.values[_s2])) * (3.14f))))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((-((ctx.values[_s11])))) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((((-((ctx.values[_s2])))) * (2.618f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((((-((ctx.values[_s2])))) * (1.14f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((((ctx.values[_s5])) - ((ctx.values[_s3])))))) + ((((((ctx.values[_s6])) - ((ctx.values[_s4])))) * ((((ctx.values[_s6])) - ((ctx.values[_s4])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((-((ctx.values[_s14])))) * ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) - ((((ctx.values[_s7])) * ((ctx.values[_s7])))))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s4])))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s7])) > ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((-(((float) Math.sin((((ctx.values[_s5])) - ((ctx.values[_s3])))))))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s9])) + ((ctx.values[_s12])))) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s10])) + ((ctx.values[_s13])))) + ((ctx.values[_s16]))))));
}
}
}
