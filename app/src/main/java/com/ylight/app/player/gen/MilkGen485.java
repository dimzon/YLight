package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen485 {
private MilkGen485() {}
public static void register(Map<String, Eel.Program> m) {
m.put("flexi - color strike.milk|M|frame", new P0());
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
private int _s28;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("m");
_s5 = ctx.slotFor("monitor");
_s6 = ctx.slotFor("res");
_s7 = ctx.slotFor("beat");
_s8 = ctx.slotFor("diff");
_s9 = ctx.slotFor("fps");
_s10 = ctx.slotFor("d_x");
_s11 = ctx.slotFor("d_y");
_s12 = ctx.slotFor("r");
_s13 = ctx.slotFor("z");
_s14 = ctx.slotFor("zoom");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("dx");
_s17 = ctx.slotFor("dy");
_s18 = ctx.slotFor("wave_a");
_s19 = ctx.slotFor("rr");
_s20 = ctx.slotFor("gg");
_s21 = ctx.slotFor("bb");
_s22 = ctx.slotFor("mx");
_s23 = ctx.slotFor("mn");
_s24 = ctx.slotFor("g");
_s25 = ctx.slotFor("b");
_s26 = ctx.slotFor("wave_r");
_s27 = ctx.slotFor("wave_g");
_s28 = ctx.slotFor("wave_b");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) * (8.0f))) + ((((ctx.values[_s1])) * (5.0f))))) + ((((ctx.values[_s2])) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.97f))) + ((((ctx.values[_s3])) * (0.08f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s3])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)))) * (((((ctx.values[_s3])) > (16.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((1.0f) - ((ctx.values[_s7])))) * ((ctx.values[_s8])))) + ((((ctx.values[_s7])) * ((((ctx.values[_s3])) - ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s7])) * ((((ctx.values[_s3])) + ((((ctx.values[_s4])) * (0.1f))))))) + (((((1.0f) - ((ctx.values[_s7])))) * ((((ctx.values[_s6])) - (((_t0 = ((ctx.values[_s9]))) != 0f ? (((((0.1f) + ((((ctx.values[_s8])) * (0.02f))))) * (60.0f))) / _t0 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max(0.0f, (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) != 0f ? ((((((EelRuntime.rand(ctx, 2000.0f))) - (1000.0f))) * (0.001f))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s7])) != 0f ? ((((((EelRuntime.rand(ctx, 2000.0f))) - (1000.0f))) * (0.001f))) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s7])) != 0f ? ((((((EelRuntime.rand(ctx, 2000.0f))) - (1000.0f))) * (0.001f))) : ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s7])) != 0f ? ((((EelRuntime.rand(ctx, 1000.0f))) * (0.001f))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((1.01f) + ((((ctx.values[_s13])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s12])) * (0.04f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s10])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s11])) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((_t1 = (1000.0f)) != 0f ? ((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((_t2 = (1000.0f)) != 0f ? ((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (((_t3 = (1000.0f)) != 0f ? ((((EelRuntime.rand(ctx, 100.0f))) - (50.0f))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.max(0.0f, (Math.min(1.0f, (ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((Math.max((ctx.values[_s19]), (ctx.values[_s20]))), (ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.min((Math.min((ctx.values[_s19]), (ctx.values[_s20]))), (ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t4 = ((((ctx.values[_s22])) - ((ctx.values[_s23]))))) != 0f ? ((((ctx.values[_s19])) - ((ctx.values[_s23])))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t5 = ((((ctx.values[_s22])) - ((ctx.values[_s23]))))) != 0f ? ((((ctx.values[_s20])) - ((ctx.values[_s23])))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((_t6 = ((((ctx.values[_s22])) - ((ctx.values[_s23]))))) != 0f ? ((((ctx.values[_s21])) - ((ctx.values[_s23])))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s25]))));
}
}
}
