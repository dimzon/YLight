package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen111 {
private MilkGen111() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi, fishbrain, Geiss + Martin - tokamak witchery.milk|M|frame", new P0());
m.put("Flexi, fishbrain, Geiss + Martin - tokamak witchery.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("q2");
_s8 = ctx.slotFor("warp");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("bb");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("mm");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("tt");
_s15 = ctx.slotFor("treb");
_s16 = ctx.slotFor("mx");
_s17 = ctx.slotFor("mn");
_s18 = ctx.slotFor("ob_r");
_s19 = ctx.slotFor("ob_b");
_s20 = ctx.slotFor("ob_g");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.98f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.2f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s4])) * (2.0f))) - (1.0f))) + (((0.6f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s6])) * (2.0f))) - (1.0f))) + (((0.6f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s10])) * (0.99f))) + ((((ctx.values[_s11])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) * (0.99f))) + ((((ctx.values[_s13])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s14])) * (0.99f))) + ((((ctx.values[_s15])) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((Math.max((ctx.values[_s10]), (ctx.values[_s12]))), (ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.min((Math.min((ctx.values[_s10]), (ctx.values[_s12]))), (ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t0 = ((((ctx.values[_s16])) - ((ctx.values[_s17]))))) != 0f ? ((((ctx.values[_s10])) - ((ctx.values[_s17])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t1 = ((((ctx.values[_s16])) - ((ctx.values[_s17]))))) != 0f ? ((((ctx.values[_s12])) - ((ctx.values[_s17])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t2 = ((((ctx.values[_s16])) - ((ctx.values[_s17]))))) != 0f ? ((((ctx.values[_s14])) - ((ctx.values[_s17])))) / _t2 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("du");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("dv");
_s6 = ctx.slotFor("dist");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("ang2");
_s9 = ctx.slotFor("mult");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5])))) + ((((ctx.values[_s7])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.05f) * (((float) Math.sin((((ctx.values[_s6])) * (0.05f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) * (((float) Math.sin((((((ctx.values[_s8])) * (2.0f))) - (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s9])) * (((float) Math.cos((((((ctx.values[_s8])) * (2.0f))) - (1.5f)))))))));
}
}
}
