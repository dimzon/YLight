package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen323 {
private MilkGen323() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen + Flexi - psychotic flower gelatine burst.milk|M|frame", new P0());
m.put("Stahlregen + Flexi - psychotic flower gelatine burst.milk|M|pixel", new P2());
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
_s10 = ctx.slotFor("x");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("q1");
_s13 = ctx.slotFor("q2");
_s14 = ctx.slotFor("aspectx");
_s15 = ctx.slotFor("q4");
_s16 = ctx.slotFor("aspecty");
_s17 = ctx.slotFor("q5");
_s18 = ctx.slotFor("wave_x");
_s19 = ctx.slotFor("wave_y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) * (8.0f))) + ((((ctx.values[_s1])) * (5.0f))))) + ((((ctx.values[_s2])) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.97f))) + ((((ctx.values[_s3])) * (0.08f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s3])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)))) * (((((ctx.values[_s3])) > (16.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((1.0f) - ((ctx.values[_s7])))) * ((ctx.values[_s8])))) + ((((ctx.values[_s7])) * ((((ctx.values[_s3])) - ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s7])) * ((((ctx.values[_s3])) + ((((ctx.values[_s4])) * (0.1f))))))) + (((((1.0f) - ((ctx.values[_s7])))) * ((((ctx.values[_s6])) - (((_t0 = ((ctx.values[_s9]))) != 0f ? (((((0.1f) + ((((ctx.values[_s8])) * (0.02f))))) * (60.0f))) / _t0 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.max(0.0f, (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s7])) != 0f ? ((((((EelRuntime.rand(ctx, 60.0f))) * (0.01f))) + (0.2f))) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s12]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((1.0f) - ((ctx.values[_s13]))))));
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
_s0 = ctx.slotFor("q1");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("v");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s4])) - ((ctx.values[_s1])))))) + ((EelRuntime.sqr((((ctx.values[_s5])) - ((ctx.values[_s3])))))))))), 0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s4])) - ((ctx.values[_s1])))) * ((ctx.values[_s8])))) * ((((ctx.values[_s6])) - ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s5])) - ((ctx.values[_s3])))) * ((ctx.values[_s8])))) * ((((ctx.values[_s6])) - ((ctx.values[_s7]))))))));
}
}
}
