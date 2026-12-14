package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen235 {
private MilkGen235() {}
public static void register(Map<String, Eel.Program> m) {
m.put("PieturP - triptrap_(getting_concrete_visions_through_a_diafragma_version).milk|M|init", new P0());
m.put("PieturP - triptrap_(getting_concrete_visions_through_a_diafragma_version).milk|M|frame", new P1());
m.put("PieturP - triptrap_(getting_concrete_visions_through_a_diafragma_version).milk|M|pixel", new P2());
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
private int _s20;
private int _s21;
private int _s22;
private int _s23;
private int _s24;
private int _s25;
private int _s26;
private int _s27;
private int _s28;
private int _s29;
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
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("zoomin");
_s13 = ctx.slotFor("zoomi");
_s14 = ctx.slotFor("time");
_s15 = ctx.slotFor("zval");
_s16 = ctx.slotFor("zuse");
_s17 = ctx.slotFor("monitor");
_s18 = ctx.slotFor("r");
_s19 = ctx.slotFor("t");
_s20 = ctx.slotFor("q1");
_s21 = ctx.slotFor("mv_dx");
_s22 = ctx.slotFor("mv_dy");
_s23 = ctx.slotFor("ib_r");
_s24 = ctx.slotFor("ib_g");
_s25 = ctx.slotFor("ib_b");
_s26 = ctx.slotFor("ib_a");
_s27 = ctx.slotFor("treb");
_s28 = ctx.slotFor("ib_size");
_s29 = ctx.slotFor("wave_r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.995f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) + ((((((ctx.values[_s12])) * (10.0f))) * (0.001f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s12])) > (2.0f)) ? 1f : 0f)) + ((((ctx.values[_s13])) * (0.975f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((float) Math.cos((((ctx.values[_s14])) * (0.3f))))) * (((((ctx.values[_s13])) > (2.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s15])) * (0.05f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s11])) > (1.3f)) ? 1f : 0f)) + ((((ctx.values[_s18])) * (0.95f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((ctx.values[_s18])) < (5.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s19])) * ((ctx.values[_s4])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((float) Math.sin((ctx.values[_s14])))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((float) Math.cos((ctx.values[_s14])))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", 0.375f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 0.475f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s11])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s27])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", 1.0f)));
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
