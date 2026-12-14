package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen315 {
private MilkGen315() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Stahlregen & bdrv + fiSHbRAiN + flexi + Geiss + shifter - Starcraft (Hyperion RMX V3).milk|M|frame", new P0());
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
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("cy");
_s7 = ctx.slotFor("mid_att");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("q23");
_s11 = ctx.slotFor("q24");
_s12 = ctx.slotFor("q25");
_s13 = ctx.slotFor("q26");
_s14 = ctx.slotFor("q27");
_s15 = ctx.slotFor("q28");
_s16 = ctx.slotFor("q29");
_s17 = ctx.slotFor("q30");
_s18 = ctx.slotFor("q31");
_s19 = ctx.slotFor("q32");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.935f) * ((ctx.values[_s0])))) + (((0.04f) * (((((0.6f) * (((float) Math.sin(((0.339f) * ((ctx.values[_s1])))))))) + (((0.1f) * (((float) Math.sin(((0.276f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.04f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s3])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s3]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.471f) * ((ctx.values[_s5])))))))) + (((0.4f) * (((float) Math.sin(((0.297f) * ((ctx.values[_s5]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.379f) * ((ctx.values[_s7])))))))) + (((0.4f) * (((float) Math.sin(((0.351f) * ((ctx.values[_s7]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.003f) * (((((0.6f) * (((float) Math.sin(((0.234f) * ((ctx.values[_s3])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s3]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.02f) * (((((((float) Math.sin((((ctx.values[_s3])) * (2.134f))))) + (((float) Math.sin((((ctx.values[_s3])) * (1.7134f))))))) + (((float) Math.sin((((ctx.values[_s3])) * (2.834f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.01f) * (((((((float) Math.sin((((ctx.values[_s3])) * (1.134f))))) + (((float) Math.sin((((ctx.values[_s3])) * (0.7134f))))))) + (((float) Math.sin((((ctx.values[_s3])) * (2.334f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.01f) * (((((((float) Math.sin((((ctx.values[_s3])) * (1.8834f))))) + (((float) Math.sin((((ctx.values[_s3])) * (1.0144f))))))) + (((float) Math.sin((((ctx.values[_s3])) * (1.334f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((_t2 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t2 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s12])) - (3.14f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((_t3 = (12000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t3 : 0f)) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((_t4 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t5 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((_t6 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t6 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s17])) - (3.14f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((_t7 = (14000.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t7 : 0f)) + (0.1f)))));
}
}
}
