package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen493 {
private MilkGen493() {}
public static void register(Map<String, Eel.Program> m) {
m.put("martin + suksma + fed + goody and others - blarfff [Zebra puke mash-up by Stahlregen].milk|M|frame", new P0());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("warp");
_s2 = ctx.slotFor("echo_alpha");
_s3 = ctx.slotFor("fps");
_s4 = ctx.slotFor("dec_med");
_s5 = ctx.slotFor("dec_slow");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("treb");
_s8 = ctx.slotFor("beat");
_s9 = ctx.slotFor("avg");
_s10 = ctx.slotFor("peak");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("t0");
_s13 = ctx.slotFor("is_beat");
_s14 = ctx.slotFor("FR");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("rot");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("sy");
_s19 = ctx.slotFor("treb_att");
_s20 = ctx.slotFor("sx");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) * ((ctx.values[_s0])))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (1.25f)) ? 1f : 0f)) * (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.pow(0.9f, ((_t0 = ((ctx.values[_s3]))) != 0f ? (30.0f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.pow(0.99f, ((_t1 = ((ctx.values[_s3]))) != 0f ? (30.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.max((Math.max((ctx.values[_s0]), (ctx.values[_s6]))), (ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) * ((ctx.values[_s5])))) + ((((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s8])) > (((((0.5f) + ((ctx.values[_s9])))) + ((ctx.values[_s10]))))) ? 1f : 0f)) * (((((ctx.values[_s11])) > ((((ctx.values[_s12])) + (0.2f)))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s13])) * ((ctx.values[_s11])))) + (((((1.0f) - ((ctx.values[_s13])))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s13])) * ((ctx.values[_s8])))) + (((((((1.0f) - ((ctx.values[_s13])))) * ((ctx.values[_s10])))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s13])) != 0f ? (((((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : (1.0f))) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((((((((ctx.values[_s0])) > (1.3f)) ? 1f : 0f)) * (((float) Math.sin((ctx.values[_s11])))))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s16])) + ((ctx.values[_s15])))) * ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((((((((ctx.values[_s0])) > (1.3f)) ? 1f : 0f)) * ((ctx.values[_s0])))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((((((((((ctx.values[_s19])) > (1.2f)) ? 1f : 0f)) * ((ctx.values[_s19])))) * (0.002f))) * (((float) Math.sin((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((((((((((ctx.values[_s19])) > (1.2f)) ? 1f : 0f)) * ((ctx.values[_s19])))) * (0.002f))) * (((float) Math.sin((ctx.values[_s11]))))))))));
}
}
}
