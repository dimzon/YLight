package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen040 {
private MilkGen040() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S. - ddg_phat_mix - Bitcore Tweak.milk|M|init", new P0());
m.put("Eo.S. - ddg_phat_mix - Bitcore Tweak.milk|M|frame", new P1());
m.put("Eo.S. - ddg_phat_mix - Bitcore Tweak.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 8.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("tm");
_s2 = ctx.slotFor("tm2");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("zooma");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("mid");
_s8 = ctx.slotFor("treb");
_s9 = ctx.slotFor("vol");
_s10 = ctx.slotFor("zoom");
_s11 = ctx.slotFor("rot");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin((((ctx.values[_s0])) * (0.5f))))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((ctx.values[_s0])))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((float) Math.sin((((((((ctx.values[_s3])) * (6.28f))) * (3.0f))) + ((ctx.values[_s1])))))) > (0.0f)) ? 1f : 0f)) * ((((((float) Math.sin((((((((ctx.values[_s4])) * (6.28f))) * (2.0f))) + ((ctx.values[_s2])))))) > (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((Math.min(((((float) Math.sin((((((((ctx.values[_s3])) * (6.28f))) * (3.0f))) + ((ctx.values[_s1])))))) + (1.0f)), 1.0f))) * ((Math.min(((((float) Math.sin((((((((ctx.values[_s4])) * (6.28f))) * (2.0f))) + ((ctx.values[_s1])))))) + (1.0f)), 1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (1.5f)) != 0f ? (((((2.0f) * ((ctx.values[_s6])))) * (((((2.0f) * ((ctx.values[_s7])))) * ((ctx.values[_s8])))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((0.9f) * ((ctx.values[_s5])))) + (((0.99f) * (((1.0f) - ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((0.9f) * ((ctx.values[_s5])))) * ((((ctx.values[_s9])) * (0.008f))))) - (0.03f)))));
}
}
}
