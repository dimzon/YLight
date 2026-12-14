package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen530 {
private MilkGen530() {}
public static void register(Map<String, Eel.Program> m) {
m.put("new/Serge - MilkDrop2077.R266.milk|M|frame", new P0());
m.put("new/Serge - MilkDrop2077.R266.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("red_value");
_s4 = ctx.slotFor("blue_value");
_s5 = ctx.slotFor("green_value");
_s6 = ctx.slotFor("wave_r");
_s7 = ctx.slotFor("wave_b");
_s8 = ctx.slotFor("wave_g");
_s9 = ctx.slotFor("cx");
_s10 = ctx.slotFor("q1");
_s11 = ctx.slotFor("cy");
_s12 = ctx.slotFor("q2");
_s13 = ctx.slotFor("q3");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("decay");
_s16 = ctx.slotFor("frame");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) > (1.15f)) ? 1f : 0f)) != 0f ? (((((3.0f) * (((1.0f) - ((ctx.values[_s0])))))) + ((Math.abs(((((float) Math.sin((((ctx.values[_s1])) * (0.3f))))) * (0.1f))))))) : (((((((ctx.values[_s2])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((_t0 = (10.0f)) != 0f ? (((float) Math.sin(((_t1 = (2.5f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)))) / _t0 : 0f)) + (0.65f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s0])) > (1.15f)) ? 1f : 0f)) != 0f ? (((0.5f) + ((Math.abs(((((float) Math.sin((((ctx.values[_s1])) * (0.3f))))) * (0.1f))))))) : (((((((ctx.values[_s2])) > (1.0f)) ? 1f : 0f)) != 0f ? (((0.7f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s1])) * (1.123f))))))))) : (((((0.3f) - ((ctx.values[_s2])))) - (((_t2 = (10.0f)) != 0f ? (((float) Math.sin(((_t3 = (2.5f)) != 0f ? ((ctx.values[_s1])) / _t3 : 0f)))) / _t2 : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s0])) > (1.15f)) ? 1f : 0f)) != 0f ? (((1.0f) - ((Math.abs(((((float) Math.sin((((ctx.values[_s1])) * (0.3f))))) * (0.1f))))))) : (((((((ctx.values[_s2])) > (1.0f)) ? 1f : 0f)) != 0f ? (((0.6f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s1])) * (1.123f))))))))) : (((((_t4 = (10.0f)) != 0f ? (((float) Math.sin(((_t5 = (2.5f)) != 0f ? ((ctx.values[_s1])) / _t5 : 0f)))) / _t4 : 0f)) + (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s9])) * (2.0f))) - (1.0f))) + (((0.62f) * (((((0.6f) * (((float) Math.sin(((0.374f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.294f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s11])) * (2.0f))) - (1.0f))) + (((0.62f) * (((((0.6f) * (((float) Math.sin(((0.393f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s9])) * (2.0f))) - (1.0f))) + (((0.62f) * (((((0.6f) * (((float) Math.sin(((0.174f) * ((-((ctx.values[_s1])))))))))) + (((0.4f) * (((float) Math.sin(((0.364f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((((ctx.values[_s11])) * (2.0f))) - (1.0f))) + (((0.62f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.271f) * ((-((ctx.values[_s1]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) - (((0.01f) * ((((((_t6 = (5.0f)) != 0f ? ((ctx.values[_s16])) % _t6 : 0f)) == (0.0f)) ? 1f : 0f))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("du");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("q2");
_s6 = ctx.slotFor("dv");
_s7 = ctx.slotFor("dist");
_s8 = ctx.slotFor("ang2");
_s9 = ctx.slotFor("mult");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("q3");
_s13 = ctx.slotFor("q4");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s4])) + ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = ((((ctx.values[_s7])) + (0.4f)))) != 0f ? (0.008f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t1 = (4.0f)) != 0f ? ((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s8])) - (1.5f))))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t2 = (4.0f)) != 0f ? ((((ctx.values[_s9])) * (((float) Math.cos((((ctx.values[_s8])) - (1.5f))))))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((1.0f) - ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) - ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((1.0f) - ((ctx.values[_s1])))) * (2.0f))) - (1.0f))) - ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t3 = ((((ctx.values[_s7])) + (0.4f)))) != 0f ? (0.008f) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((_t4 = (4.0f)) != 0f ? ((((ctx.values[_s9])) * (((float) Math.sin((((ctx.values[_s8])) + (1.5f))))))) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((_t5 = (4.0f)) != 0f ? ((((ctx.values[_s9])) * (((float) Math.cos((((ctx.values[_s8])) + (1.5f))))))) / _t5 : 0f))))));
}
}
}
