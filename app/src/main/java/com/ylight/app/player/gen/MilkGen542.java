package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen542 {
private MilkGen542() {}
public static void register(Map<String, Eel.Program> m) {
m.put("phat_It'sJustNumbers_remix3.milk|M|init", new P0());
m.put("phat_It'sJustNumbers_remix3.milk|M|frame", new P1());
m.put("phat_It'sJustNumbers_remix3.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mv_x");
_s1 = ctx.slotFor("mv_y");
_s2 = ctx.slotFor("nut");
_s3 = ctx.slotFor("stp");
_s4 = ctx.slotFor("stq");
_s5 = ctx.slotFor("rtp");
_s6 = ctx.slotFor("rtq");
_s7 = ctx.slotFor("wvr");
_s8 = ctx.slotFor("decay");
_s9 = ctx.slotFor("dcsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 64.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 48.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
}
}
public static final class P1 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("ib_b");
_s5 = ctx.slotFor("ib_g");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("ob_g");
_s9 = ctx.slotFor("ob_r");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.9999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(0.999f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin(((_t0 = (10.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)))) * (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin(((_t1 = (20.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f)))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.cos(((_t2 = (15.0f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin(((_t3 = (17.0f)) != 0f ? ((ctx.values[_s2])) / _t3 : 0f)))) * (0.3f))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin(((((_t4 = (17.0f)) != 0f ? ((ctx.values[_s2])) / _t4 : 0f)) + (0.9f))))) + (((0.5f) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((((_t5 = (20.0f)) != 0f ? ((ctx.values[_s2])) / _t5 : 0f)) + (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.cos(((_t6 = (15.0f)) != 0f ? ((ctx.values[_s2])) / _t6 : 0f)))) + (0.3f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("xtc");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("speed");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("acid");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("morphine");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("dmt");
_s10 = ctx.slotFor("saliva");
_s11 = ctx.slotFor("rad");
_s12 = ctx.slotFor("cx");
_s13 = ctx.slotFor("cy");
_s14 = ctx.slotFor("dx");
_s15 = ctx.slotFor("dy");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("warp");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin(((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))) * (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((40.0f) - (((((((ctx.values[_s2])) > (0.9f)) ? 1f : 0f)) * (15.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) * (((float) Math.sin(((_t1 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) * (((float) Math.cos(((_t2 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t2 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((_t3 = (3.0f)) != 0f ? ((((((ctx.values[_s8])) * ((ctx.values[_s8])))) * ((ctx.values[_s8])))) / _t3 : 0f)) > (2.5f)) ? 1f : 0f)) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s8])) > (0.9f)) ? 1f : 0f)) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s9])) * ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s10])) * ((ctx.values[_s11])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sin((((ctx.values[_s6])) * ((ctx.values[_s3])))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.cos((((ctx.values[_s4])) * ((ctx.values[_s3])))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((float) Math.cos((((ctx.values[_s4])) * (((((float) Math.sin(((_t4 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t4 : 0f)))) * (0.1f))))))) + ((((ctx.values[_s6])) * (((((float) Math.cos(((_t5 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t5 : 0f)))) * (0.1f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((-(1.0f))) * (((((((((((float) Math.sin(((_t6 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t6 : 0f)))) * (0.5f))) + (0.5f))) * (3.0f))) * ((ctx.values[_s4])))))) + (((((((((((float) Math.cos(((_t7 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t7 : 0f)))) * (0.5f))) + (0.5f))) * (3.0f))) * ((ctx.values[_s6]))))))));
}
}
}
