package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen549 {
private MilkGen549() {}
public static void register(Map<String, Eel.Program> m) {
m.put("stahlregen + geiss + shifter - babylon.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("ib_r");
_s5 = ctx.slotFor("ib_g");
_s6 = ctx.slotFor("ib_b");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("vol");
_s11 = ctx.slotFor("monitor");
_s12 = ctx.slotFor("res");
_s13 = ctx.slotFor("beat");
_s14 = ctx.slotFor("diff");
_s15 = ctx.slotFor("fps");
_s16 = ctx.slotFor("x");
_s17 = ctx.slotFor("y");
_s18 = ctx.slotFor("rot");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.12f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.22f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((0.5f) * (0.5f))) * (((float) Math.sin((((ctx.values[_s0])) * (1.32f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s7])) * (8.0f))) + ((((ctx.values[_s8])) * (4.0f))))) + ((((ctx.values[_s9])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) * (((((ctx.values[_s10])) > (17.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((ctx.values[_s10])) > ((ctx.values[_s12]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((1.0f) - ((ctx.values[_s13])))) * ((ctx.values[_s14])))) + ((((ctx.values[_s13])) * ((((ctx.values[_s10])) - ((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s13])) * ((((ctx.values[_s10])) + (((2.0f) * ((ctx.values[_s14])))))))) + (((((1.0f) - ((ctx.values[_s13])))) * ((((ctx.values[_s12])) - (((_t0 = ((ctx.values[_s15]))) != 0f ? ((((((((ctx.values[_s14])) * (0.04f))) + (0.12f))) * (60.0f))) / _t0 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (Math.max(0.0f, (ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s13])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s13])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s18])) + (((0.05f) * (((((float) Math.sin((ctx.values[_s7])))) * (((float) Math.sin((ctx.values[_s7])))))))))) * (((((((ctx.values[_s16])) > ((ctx.values[_s17]))) ? 1f : 0f)) != 0f ? (1.0f) : ((-(1.0f)))))))));
}
}
}
