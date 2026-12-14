package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen047 {
private MilkGen047() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. - pointfield 04 arcs demon_phat edit_v3.milk|M|init", new P0());
m.put("Eo.S. - pointfield 04 arcs demon_phat edit_v3.milk|M|frame", new P1());
m.put("Eo.S. - pointfield 04 arcs demon_phat edit_v3.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("q3");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s2]))));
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
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("warp");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("cy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t0 = (200.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) * ((ctx.values[_s0])))) * ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (6.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f)) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) * ((ctx.values[_s3]))))));
}
}
}
