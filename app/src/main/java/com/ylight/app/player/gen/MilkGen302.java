package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen302 {
private MilkGen302() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Shifter & Eo.S+Phat - Fractical dancer (inside the neural net).milk|M|init", new P0());
m.put("Shifter & Eo.S+Phat - Fractical dancer (inside the neural net).milk|M|frame", new P1());
m.put("Shifter & Eo.S+Phat - Fractical dancer (inside the neural net).milk|M|pixel", new P2());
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
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
private int _s20;
private int _s21;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("warp");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("tin");
_s4 = ctx.slotFor("tic");
_s5 = ctx.slotFor("ra");
_s6 = ctx.slotFor("treb_avg");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("mid_avg");
_s9 = ctx.slotFor("mid");
_s10 = ctx.slotFor("bass_avg");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("rb");
_s13 = ctx.slotFor("vav");
_s14 = ctx.slotFor("q1");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("q3");
_s17 = ctx.slotFor("q4");
_s18 = ctx.slotFor("tm");
_s19 = ctx.slotFor("td");
_s20 = ctx.slotFor("q6");
_s21 = ctx.slotFor("q7");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.min((((ctx.values[_s2])) - ((ctx.values[_s3]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * ((((((ctx.values[_s6])) * (((((_t0 = ((ctx.values[_s4]))) != 0f ? (1.0f) / _t0 : 0f)) - ((ctx.values[_s5])))))) + ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s4])) * ((((((ctx.values[_s8])) * (((((_t1 = ((ctx.values[_s4]))) != 0f ? (1.0f) / _t1 : 0f)) - ((ctx.values[_s5])))))) + ((((ctx.values[_s5])) * ((ctx.values[_s9]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s4])) * ((((((ctx.values[_s10])) * (((((_t2 = ((ctx.values[_s4]))) != 0f ? (1.0f) / _t2 : 0f)) - ((ctx.values[_s5])))))) + ((((ctx.values[_s5])) * ((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s4])) * ((((((ctx.values[_s13])) * (((((_t3 = ((ctx.values[_s4]))) != 0f ? (1.0f) / _t3 : 0f)) - ((ctx.values[_s12])))))) + ((((((ctx.values[_s12])) * ((((((ctx.values[_s11])) + ((ctx.values[_s7])))) + ((ctx.values[_s9])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s13])) > ((ctx.values[_s18]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s18])) + ((ctx.values[_s4])))) : ((((ctx.values[_s18])) - ((((ctx.values[_s4])) * (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s19])) + ((((((ctx.values[_s4])) * ((ctx.values[_s18])))) * (4.0f))))) * (((((ctx.values[_s19])) < (10000.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((0.75f) + (((((float) Math.sin((ctx.values[_s19])))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s18]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("rd");
_s4 = ctx.slotFor("q7");
_s5 = ctx.slotFor("sz");
_s6 = ctx.slotFor("q6");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("q4");
_s9 = ctx.slotFor("rad");
_s10 = ctx.slotFor("warp");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((ctx.values[_s0])) - (0.5f))) * (((1.5f) + (((((float) Math.sin((((ctx.values[_s1])) * (0.11f))))) * (0.2f))))))))) + ((EelRuntime.sqr((((((ctx.values[_s2])) - (0.5f))) * (((3.5f) + (((((float) Math.sin((((ctx.values[_s1])) * (0.15f))))) * (0.2f))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.01f) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((_t0 = (2.5f)) != 0f ? ((((ctx.values[_s3])) * ((ctx.values[_s3])))) / _t0 : 0f)) + ((ctx.values[_s5])))) - ((((ctx.values[_s6])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((2.0f) * ((ctx.values[_s8])))) + ((((((((Math.max(((1.0f) - ((((ctx.values[_s9])) * (2.0f)))), 0.0f))) * (8.0f))) * (3.0f))) * ((ctx.values[_s8]))))))));
}
}
}
