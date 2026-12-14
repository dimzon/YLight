package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen218 {
private MilkGen218() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Waaa.milk|M|frame", new P0());
m.put("ORB - Waaa.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("vol");
_s7 = ctx.slotFor("basssum");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("stickybit");
_s10 = ctx.slotFor("volAvg");
_s11 = ctx.slotFor("sample1");
_s12 = ctx.slotFor("volAvg2");
_s13 = ctx.slotFor("sample2");
_s14 = ctx.slotFor("bit2");
_s15 = ctx.slotFor("edge");
_s16 = ctx.slotFor("diff");
_s17 = ctx.slotFor("q3");
_s18 = ctx.slotFor("difftime");
_s19 = ctx.slotFor("q2");
_s20 = ctx.slotFor("monitor");
_s21 = ctx.slotFor("mv_a");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (1000.0f)) ? 1f : 0f)) != 0f ? (1000.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s3])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s1])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))), 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((EelRuntime.nz(((((ctx.values[_s14])) == ((ctx.values[_s9]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - ((((((ctx.values[_s10])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((((ctx.values[_s12])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((ctx.values[_s13])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (((_t2 = ((ctx.values[_s13]))) != 0f ? ((ctx.values[_s12])) / _t2 : 0f))) != 0f ? ((ctx.values[_s7])) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t3 = (((_t4 = ((ctx.values[_s11]))) != 0f ? ((ctx.values[_s10])) / _t4 : 0f))) != 0f ? ((ctx.values[_s7])) / _t3 : 0f)) : ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s16])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) > (2000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((Math.abs(((float) Math.cos((ctx.values[_s8])))))) * (3.14f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((ctx.values[_s16])) > (10.0f)) ? 1f : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q3");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("q2");
_s4 = ctx.slotFor("decay_r");
_s5 = ctx.slotFor("decay_g");
_s6 = ctx.slotFor("decay_b");
_s7 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) + (((((0.05f) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((0.2f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s3])) * (0.35f))))))) + (0.85f))) + (((0.1f) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((0.2f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s3])) * (0.5f))))))) + (0.85f))) + (((0.1f) * (((float) Math.sin(((0.7f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((0.2f) * ((ctx.values[_s1])))) * (((float) Math.sin((((ctx.values[_s3])) * (0.4f))))))) + (0.85f))) + (((0.1f) * (((float) Math.sin(((0.8f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
}
}
}
