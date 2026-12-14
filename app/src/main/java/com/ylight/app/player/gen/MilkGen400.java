package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen400 {
private MilkGen400() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Flexi + bdrv - what to do [Phat edit].milk|M|init", new P0());
m.put("affected/Flexi + bdrv - what to do [Phat edit].milk|M|frame", new P1());
m.put("affected/Flexi + bdrv - what to do [Phat edit].milk|M|pixel", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("mv_r");
_s7 = ctx.slotFor("mv_g");
_s8 = ctx.slotFor("musictime");
_s9 = ctx.slotFor("q4");
_s10 = ctx.slotFor("q5");
_s11 = ctx.slotFor("dx");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("rot");
_s14 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.55f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s5])) * (1.324f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s5])) * (1.371f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((((ctx.values[_s8])) * (0.1f))))) * (0.07f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.cos((((ctx.values[_s8])) * (0.069f))))) * (0.07f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("sy");
_s5 = ctx.slotFor("rad");
_s6 = ctx.slotFor("a");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("dy");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("ak");
_s11 = ctx.slotFor("block");
_s12 = ctx.slotFor("rd");
_s13 = ctx.slotFor("q4");
_s14 = ctx.slotFor("q5");
_s15 = ctx.slotFor("cy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.04f) * (((float) Math.sin((((((ctx.values[_s1])) * (((float) (int) ((ctx.values[_s2])))))) + ((((ctx.values[_s3])) * (2.6f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s8])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s8])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) < (0.01f)) ? 1f : 0f)) != 0f ? (0.01f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (100.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((-(((float) Math.sin(((((((6.0f) * ((ctx.values[_s7])))) + (((((_t0 = (5.0f)) != 0f ? (((((_t1 = (5.0f)) != 0f ? ((ctx.values[_s2])) % _t1 : 0f)) * (3.0f))) % _t0 : 0f)) * ((ctx.values[_s9])))))) + ((ctx.values[_s2])))))))) * (((((1.0f) - ((ctx.values[_s7])))) + (((0.2f) * (((float) Math.sin(((0.54f) * ((ctx.values[_s2])))))))))))) * (((((ctx.values[_s7])) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s10])) < ((-(0.15f)))) ? 1f : 0f)) != 0f ? ((ctx.values[_s10])) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s11])) != 0f ? (1.0f) : (0.97f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr(0.0f))) + ((EelRuntime.sqr(((((((float) Math.sin((((((ctx.values[_s9])) * (3.0f))) + (((_t2 = (8.0f)) != 0f ? ((ctx.values[_s3])) / _t2 : 0f)))))) * (0.2f))) + (0.6f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s12])) * ((ctx.values[_s12])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((((ctx.values[_s7])) - (0.5f))) - ((ctx.values[_s13])))) * (1.7f))))) + ((EelRuntime.sqr((((((((ctx.values[_s9])) - (0.5f))) + ((ctx.values[_s14])))) * (1.2f)))))))))) + (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((-(1.0f))) * (((float) Math.pow((ctx.values[_s12]), ((((float) Math.sin((ctx.values[_s3])))) + (3.5f))))))) * (3.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.5f))) + (1.0f)))));
}
}
}
