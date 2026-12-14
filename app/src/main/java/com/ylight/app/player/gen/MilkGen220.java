package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen220 {
private MilkGen220() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat_Eo.S. - Just more trash.milk|M|frame", new P0());
m.put("Phat_Eo.S. - Just more trash.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("ib_r");
_s3 = ctx.slotFor("ib_g");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("q3");
_s11 = ctx.slotFor("decay");
_s12 = ctx.slotFor("musictime");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("bass");
_s15 = ctx.slotFor("xpos");
_s16 = ctx.slotFor("ypos");
_s17 = ctx.slotFor("q4");
_s18 = ctx.slotFor("q5");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.tan((((ctx.values[_s1])) * (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.min((ctx.values[_s2]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((ctx.values[_s2]), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.tan((((((ctx.values[_s1])) * (1.0f))) + (2.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.min((ctx.values[_s3]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.max((ctx.values[_s3]), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.tan((((((ctx.values[_s1])) * (1.0f))) + (4.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.min((ctx.values[_s4]), 1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.max((ctx.values[_s4]), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s2])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s3])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((_t0 = (2.0f)) != 0f ? ((((ctx.values[_s13])) + ((ctx.values[_s14])))) / _t0 : 0f)) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.sin((((ctx.values[_s12])) * (0.4f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.sin((((ctx.values[_s12])) * (0.4f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s16]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("rd");
_s2 = ctx.slotFor("sx");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("ag");
_s5 = ctx.slotFor("sy");
_s6 = ctx.slotFor("q4");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("q5");
_s9 = ctx.slotFor("cy");
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("zm");
_s13 = ctx.slotFor("star");
_s14 = ctx.slotFor("dx");
_s15 = ctx.slotFor("dy");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-(0.95f))) + ((((((ctx.values[_s0])) * (0.5f))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((-(0.95f))) - ((((((ctx.values[_s3])) * (0.5f))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.5f) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((((ctx.values[_s10])) - (0.5f))) - ((ctx.values[_s6])))) * (2.0f))))) + ((EelRuntime.sqr((((((((ctx.values[_s11])) - (0.5f))) + ((ctx.values[_s8])))) * (1.5f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.95f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.atan(((_t0 = ((((((ctx.values[_s10])) - (0.5f))) - ((ctx.values[_s6]))))) != 0f ? ((((((ctx.values[_s11])) - (0.5f))) + ((ctx.values[_s8])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t1 = (5.0f)) != 0f ? (((((float) Math.atan((((ctx.values[_s4])) * (6.0f))))) * (((((4.0f) - ((ctx.values[_s1])))) - ((ctx.values[_s4])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((_t2 = (20.0f)) != 0f ? ((((ctx.values[_s13])) * ((ctx.values[_s4])))) / _t2 : 0f)) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sin((((ctx.values[_s11])) * (140.0f))))) * ((((ctx.values[_s0])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.cos((((ctx.values[_s10])) * (140.0f))))) * ((((ctx.values[_s0])) * (0.01f)))))));
}
}
}
