package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen325 {
private MilkGen325() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen + Flexi - gimme color (Bubble Spinner Mix).milk|M|frame", new P0());
m.put("Stahlregen + Flexi - gimme color (Bubble Spinner Mix).milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("db");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("dm");
_s3 = ctx.slotFor("mid_att");
_s4 = ctx.slotFor("dt");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("dbmt");
_s7 = ctx.slotFor("vv");
_s8 = ctx.slotFor("bb");
_s9 = ctx.slotFor("mm");
_s10 = ctx.slotFor("tt");
_s11 = ctx.slotFor("q1");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("q3");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("q5");
_s16 = ctx.slotFor("q6");
_s17 = ctx.slotFor("q7");
_s18 = ctx.slotFor("q8");
_s19 = ctx.slotFor("q9");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.6f) * ((ctx.values[_s0])))) + (((0.25f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.6f) * ((ctx.values[_s2])))) + (((0.25f) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((0.6f) * ((ctx.values[_s4])))) + (((0.25f) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((0.5f) * ((ctx.values[_s6])))) + (((0.33f) * ((((((ctx.values[_s0])) + ((ctx.values[_s2])))) + ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.1f) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.1f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.1f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.1f) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.5f) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.cos((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s10])) - ((ctx.values[_s8])))) + (((0.15f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s8])) - ((ctx.values[_s10])))) + (((0.15f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((0.15f) * ((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.5f) + (((0.5f) * (((float) Math.cos(((0.21f) * ((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((0.05f) * ((ctx.values[_s11])))))))))) + (((0.2f) * (((float) Math.cos(((0.3f) * ((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((0.3f) + (((0.7f) * (((float) Math.sin(((0.27f) * ((ctx.values[_s11]))))))))))));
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
_s0 = ctx.slotFor("q4");
_s1 = ctx.slotFor("vx");
_s2 = ctx.slotFor("q5");
_s3 = ctx.slotFor("vy");
_s4 = ctx.slotFor("z");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("q1");
_s8 = ctx.slotFor("d");
_s9 = ctx.slotFor("xx");
_s10 = ctx.slotFor("yy");
_s11 = ctx.slotFor("q3");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("q2");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("cz");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("w");
_s18 = ctx.slotFor("dx");
_s19 = ctx.slotFor("dy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.25f) + (((((float) Math.cos((((ctx.values[_s0])) * (0.2f))))) * (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.25f) + (((((float) Math.sin((((ctx.values[_s2])) * (0.2f))))) * (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s5])))) + (((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s5])))) - (((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.2f) + (((0.4f) * (((float) Math.sin(((0.2f) * ((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((0.5f) + (((0.1f) * (((float) Math.tan((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((0.2f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", 0.32f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((_t0 = ((ctx.values[_s16]))) != 0f ? (1.0f) / _t0 : 0f)) * (((1.0f) + (((float) Math.sqrt(Math.max(0f, (((((EelRuntime.sqr((((ctx.values[_s4])) - ((ctx.values[_s15])))))) + ((EelRuntime.sqr((((ctx.values[_s5])) - ((ctx.values[_s12])))))))) + ((EelRuntime.sqr((((ctx.values[_s6])) - ((ctx.values[_s14])))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((-((ctx.values[_s5])))) * ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((-((ctx.values[_s6])))) * ((ctx.values[_s17]))))));
}
}
}
