package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen312 {
private MilkGen312() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & Flexi + Geiss - Liquidity (Dynamic Swirls).milk|M|frame", new P0());
m.put("Stahlregen & Flexi + Geiss - Liquidity (Dynamic Swirls).milk|M|pixel", new P2());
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
_s8 = ctx.slotFor("q3");
_s9 = ctx.slotFor("q4");
_s10 = ctx.slotFor("decay");
_s11 = ctx.slotFor("frame");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.98f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.047f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.835f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.081f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.35f) * (((((0.6f) * (((float) Math.sin(((0.814f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.011f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s4])) * (2.0f))) - (1.0f))) + (((0.32f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s6])) * (2.0f))) - (1.0f))) + (((0.52f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((ctx.values[_s4])) * (2.0f))) - (1.0f))) + (((0.32f) * (((((0.6f) * (((float) Math.sin(((0.174f) * ((-((ctx.values[_s1])))))))))) + (((0.4f) * (((float) Math.sin(((0.364f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s6])) * (2.0f))) - (1.0f))) + (((0.52f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.271f) * ((-((ctx.values[_s1]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - (((0.01f) * ((((((_t0 = (5.0f)) != 0f ? ((ctx.values[_s11])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f))))))));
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
_s7 = ctx.slotFor("ang2");
_s8 = ctx.slotFor("mult");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("q3");
_s12 = ctx.slotFor("q4");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = ((((ctx.values[_s6])) + (0.4f)))) != 0f ? (0.012f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s8])) * (((float) Math.sin((((ctx.values[_s7])) - (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((float) Math.cos((((ctx.values[_s7])) - (1.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s3])) * (2.0f))) - (1.0f))) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t1 = ((((ctx.values[_s6])) + (0.4f)))) != 0f ? (0.012f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s8])) * (((float) Math.sin((((ctx.values[_s7])) + (1.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s8])) * (((float) Math.cos((((ctx.values[_s7])) + (1.5f)))))))))));
}
}
}
