package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen179 {
private MilkGen179() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Krash & Rovastar - A Million Miles from Earth (Ripple Mix).milk|M|frame", new P0());
m.put("Krash & Rovastar - A Million Miles from Earth (Ripple Mix).milk|M|pixel", new P1());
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
private int _s22;
private int _s23;
private int _s24;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("thresh");
_s8 = ctx.slotFor("test");
_s9 = ctx.slotFor("dx_r");
_s10 = ctx.slotFor("dy_r");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("dx");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("mv_x");
_s15 = ctx.slotFor("mv_y");
_s16 = ctx.slotFor("mv_dx");
_s17 = ctx.slotFor("mv_dy");
_s18 = ctx.slotFor("mv_a");
_s19 = ctx.slotFor("xpos");
_s20 = ctx.slotFor("ypos");
_s21 = ctx.slotFor("wave_x");
_s22 = ctx.slotFor("wave_y");
_s23 = ctx.slotFor("q1");
_s24 = ctx.slotFor("q2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.3f) * (((float) Math.sin((((ctx.values[_s1])) * (0.894f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.53f) + (((0.33f) * (((float) Math.sin((((ctx.values[_s1])) * (1.14f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.4f) + (((0.1f) * (((1.0f) - ((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s6])) > ((ctx.values[_s7]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s6])) > ((ctx.values[_s7]))) ? 1f : 0f)))) * ((((((((ctx.values[_s7])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((ctx.values[_s7])) == (2.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s8])) * (0.002f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - ((ctx.values[_s8])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s8])) * (0.002f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s1])))))))) + (((((1.0f) - ((ctx.values[_s8])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - (((0.01f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.1f) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((1.1f) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((((ctx.values[_s4])) > (1.3f)) ? 1f : 0f)) != 0f ? (((21.0f) * ((ctx.values[_s9])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s8])) != 0f ? (2.0f) : (64.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s8])) != 0f ? (64.0f) : (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s8])) != 0f ? ((-(0.1f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s8])) != 0f ? (0.0f) : ((-(0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s8])) != 0f ? (1.0f) : (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((0.05f) * (((((80.0f) * ((ctx.values[_s9])))) - ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.05f) * (((((80.0f) * ((ctx.values[_s10])))) - ((ctx.values[_s20]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((0.5f) - ((ctx.values[_s19])))) + (((0.1f) * (((float) Math.sin(((2.0f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((0.5f) - ((ctx.values[_s20])))) + (((0.1f) * (((float) Math.cos(((2.0f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((1.0f) - ((ctx.values[_s22]))))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("newx");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("newy");
_s6 = ctx.slotFor("newrad");
_s7 = ctx.slotFor("newzoom");
_s8 = ctx.slotFor("dx");
_s9 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + (((((0.5625f) * ((ctx.values[_s5])))) * ((ctx.values[_s5]))))))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.pow(1.03f, ((float) Math.pow(((0.01f) + (((float) Math.sin((((ctx.values[_s6])) * ((ctx.values[_s6]))))))), (((((ctx.values[_s6])) * (2.0f))) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((Math.min(((5.0f) * ((ctx.values[_s6]))), 1.0f))) * ((ctx.values[_s8])))) + ((((Math.max((((((-((ctx.values[_s6])))) * (5.0f))) + (1.0f)), 0.0f))) * ((((((ctx.values[_s2])) * ((ctx.values[_s7])))) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((Math.min(((5.0f) * ((ctx.values[_s6]))), 1.0f))) * ((ctx.values[_s9])))) + ((((Math.max((((((-((ctx.values[_s6])))) * (5.0f))) + (1.0f)), 0.0f))) * ((((((ctx.values[_s5])) * ((ctx.values[_s7])))) - ((ctx.values[_s5]))))))))));
}
}
}
