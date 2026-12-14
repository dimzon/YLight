package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen480 {
private MilkGen480() {}
public static void register(Map<String, Eel.Program> m) {
m.put("fiShbRaiN - one step beyond (jelly remix).milk|M|frame", new P0());
m.put("fiShbRaiN - one step beyond (jelly remix).milk|M|pixel", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("treb");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (0.6f)))));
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
_s0 = ctx.slotFor("treb");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("rot1");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("rot2");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("rot3");
_s8 = ctx.slotFor("rot4");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("rot5");
_s11 = ctx.slotFor("rot");
_s12 = ctx.slotFor("zoom1");
_s13 = ctx.slotFor("zoom2");
_s14 = ctx.slotFor("zoom3");
_s15 = ctx.slotFor("ang");
_s16 = ctx.slotFor("zoom4");
_s17 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((((ctx.values[_s0])) > (1.1f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s4])))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((((ctx.values[_s0])) > (1.2f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s4])))) * (((float) Math.sin((ctx.values[_s6])))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s0])) > (1.3f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s0])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((((((((ctx.values[_s0])) > (1.4f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s9])))) * ((ctx.values[_s2])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((ctx.values[_s3]), (Math.max((ctx.values[_s5]), (Math.max((ctx.values[_s7]), (Math.max((ctx.values[_s8]), (ctx.values[_s10]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((((ctx.values[_s4])) > (1.1f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s9])))) * ((-(0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((((((ctx.values[_s4])) > (1.2f)) ? 1f : 0f)) * ((ctx.values[_s1])))) * ((ctx.values[_s9])))) * (((float) Math.sin((ctx.values[_s6])))))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((((((ctx.values[_s4])) > (1.4f)) ? 1f : 0f)) * ((ctx.values[_s15])))) * ((ctx.values[_s9])))) * ((-(0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.max((ctx.values[_s12]), (Math.max((ctx.values[_s13]), (Math.max((ctx.values[_s14]), (ctx.values[_s16]))))))))));
}
}
}
