package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen105 {
private MilkGen105() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - the early bird.milk|M|frame", new P0());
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
private int _s22;
private int _s23;
private int _s24;
private int _s25;
private int _s26;
private int _s27;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("h");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("a");
_s5 = ctx.slotFor("w1v");
_s6 = ctx.slotFor("w2v");
_s7 = ctx.slotFor("w2");
_s8 = ctx.slotFor("monitor");
_s9 = ctx.slotFor("w1");
_s10 = ctx.slotFor("w1a");
_s11 = ctx.slotFor("w2a");
_s12 = ctx.slotFor("av");
_s13 = ctx.slotFor("bb");
_s14 = ctx.slotFor("bass");
_s15 = ctx.slotFor("mm");
_s16 = ctx.slotFor("mid");
_s17 = ctx.slotFor("tt");
_s18 = ctx.slotFor("treb");
_s19 = ctx.slotFor("mi");
_s20 = ctx.slotFor("ma");
_s21 = ctx.slotFor("q5");
_s22 = ctx.slotFor("avn");
_s23 = ctx.slotFor("avo");
_s24 = ctx.slotFor("q1");
_s25 = ctx.slotFor("q2");
_s26 = ctx.slotFor("q3");
_s27 = ctx.slotFor("q4");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((((ctx.values[_s3])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (0.986f))) + ((((ctx.values[_s4])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((-((((ctx.values[_s2])) - (0.5f))))) * (0.4f))) + (((float) Math.sqrt(Math.max(0f, (-((Math.min(0.0f, (((((ctx.values[_s5])) + ((ctx.values[_s6])))) * (0.1f)))))))))))) - (0.175f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s5])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.98f))) + ((((ctx.values[_s10])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((-((ctx.values[_s9])))) * (20.0f))) - ((((ctx.values[_s11])) * (0.1f))))) + ((((ctx.values[_s12])) * (30.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s6])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.98f))) + ((((ctx.values[_s11])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((-((((ctx.values[_s7])) - ((ctx.values[_s9])))))) * (20.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.99f))) + ((((ctx.values[_s14])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) * (0.99f))) + ((((ctx.values[_s16])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) * (0.99f))) + ((((ctx.values[_s18])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.min((Math.min((ctx.values[_s13]), (ctx.values[_s15]))), (ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (Math.max((Math.max((ctx.values[_s13]), (ctx.values[_s15]))), (ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((((ctx.values[_s13])) + ((ctx.values[_s15])))) + ((ctx.values[_s17])))) - ((ctx.values[_s19])))) - ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = ((((ctx.values[_s20])) - ((ctx.values[_s19]))))) != 0f ? ((((ctx.values[_s12])) - ((ctx.values[_s19])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.abs((((ctx.values[_s23])) - ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((((ctx.values[_s2])) * (0.8f))) + (0.12f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s7])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.1f) + ((((ctx.values[_s23])) * (0.1f)))))));
}
}
}
