package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen237 {
private MilkGen237() {}
public static void register(Map<String, Eel.Program> m) {
m.put("PieturP - triptrap_(ultimate-trip-mix).milk|M|init", new P0());
m.put("PieturP - triptrap_(ultimate-trip-mix).milk|M|frame", new P1());
m.put("PieturP - triptrap_(ultimate-trip-mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("beatvol");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.04f)));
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
private int _s18;
private int _s19;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("decay");
_s2 = ctx.slotFor("maat");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("val");
_s5 = ctx.slotFor("echo_zoom");
_s6 = ctx.slotFor("ob_size");
_s7 = ctx.slotFor("ob_g");
_s8 = ctx.slotFor("ob_r");
_s9 = ctx.slotFor("ob_b");
_s10 = ctx.slotFor("ob_a");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("zoomin");
_s13 = ctx.slotFor("zval");
_s14 = ctx.slotFor("zuse");
_s15 = ctx.slotFor("monitor");
_s16 = ctx.slotFor("bass");
_s17 = ctx.slotFor("r");
_s18 = ctx.slotFor("t");
_s19 = ctx.slotFor("q1");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((((ctx.values[_s3])) > (1.5f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) < (16.0f)) ? 1f : 0f)) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s2])) > (8.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (0.6f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) * (0.99f))) : (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t0 = (2.0f)) != 0f ? (((((((float) Math.sin((ctx.values[_s11])))) * (0.5f))) + (0.5f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.cos((((ctx.values[_s11])) * (0.3f))))) * ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s13])) * (0.05f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s16])) > (1.3f)) ? 1f : 0f)) + ((((ctx.values[_s17])) * (0.95f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((ctx.values[_s17])) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s18])) * ((ctx.values[_s4])))) * (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dx");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("q1");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (((0.05f) * (((float) Math.sin((((ctx.values[_s1])) * (32.0f))))))))) * (((((float) Math.cos((((ctx.values[_s2])) * (8.0f))))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) - (((0.05f) * (((float) Math.sin((((ctx.values[_s5])) * (18.0f))))))))) * (((((float) Math.sin((((ctx.values[_s2])) * (8.0f))))) * ((ctx.values[_s3]))))))));
}
}
}
