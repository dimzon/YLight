package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen008 {
private MilkGen008() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Ert (Wary Mix).milk|M|frame", new P0());
m.put("Aderrasi - Ert (Wary Mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("bass_tick");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("treb_tick");
_s4 = ctx.slotFor("mid_att");
_s5 = ctx.slotFor("mid_tick");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("bass_shift");
_s8 = ctx.slotFor("treb_shift");
_s9 = ctx.slotFor("mid_shift");
_s10 = ctx.slotFor("wave_r");
_s11 = ctx.slotFor("wave_g");
_s12 = ctx.slotFor("wave_b");
_s13 = ctx.slotFor("q1");
_s14 = ctx.slotFor("q2");
_s15 = ctx.slotFor("q3");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("treb");
_s18 = ctx.slotFor("ib_r");
_s19 = ctx.slotFor("ib_g");
_s20 = ctx.slotFor("ib_b");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((ctx.values[_s2])) > ((ctx.values[_s3]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s2])) > ((ctx.values[_s3]))) ? 1f : 0f)))) * ((((((((ctx.values[_s3])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)))) * ((((((((ctx.values[_s5])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.95f))) * (((float) Math.sin((((ctx.values[_s6])) * (5.0f))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) * (0.95f))) * (((float) Math.sin((((ctx.values[_s6])) * (5.0f))))))) + (((((1.0f) - (((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)) * (0.95f))) * (((float) Math.sin((((ctx.values[_s6])) * (5.0f))))))) + (((((1.0f) - (((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((Math.abs(((0.05f) * (((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s17])) / _t0 : 0f)) * (((float) Math.cos((((ctx.values[_s0])) * ((ctx.values[_s8])))))))) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((1.0f) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((1.0f) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((1.0f) - ((ctx.values[_s12]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("rot");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("q3");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("r");
_s12 = ctx.slotFor("zoom");
_s13 = ctx.slotFor("cx");
_s14 = ctx.slotFor("cy");
_s15 = ctx.slotFor("dx");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((0.05f) * ((((((((ctx.values[_s6])) * ((ctx.values[_s7])))) + (((0.55f) * ((ctx.values[_s8])))))) * (((((0.5f) * (((float) Math.sin((ctx.values[_s2])))))) - (((float) Math.cos(((0.5f) - (((2.0f) * (((2.5f) * ((ctx.values[_s6]))))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((0.05f) * (((((((ctx.values[_s2])) > (((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s8])) * ((ctx.values[_s9])))) * ((ctx.values[_s7])))) / _t0 : 0f))) ? 1f : 0f)) != 0f ? (((((((((((float) Math.sin(((2.0f) * ((ctx.values[_s6])))))) * (((6.5f) * ((ctx.values[_s6])))))) * (2.0f))) * ((ctx.values[_s10])))) - ((ctx.values[_s11])))) : ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((0.1f) * (((((ctx.values[_s12])) == (0.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.025f) * ((((((ctx.values[_s6])) * (6.0f))) + ((((ctx.values[_s8])) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - (((0.25f) * (((((float) Math.cos((ctx.values[_s2])))) - (((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (1.2f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - (((0.25f) * (((((float) Math.sin((ctx.values[_s2])))) + (((0.5f) * (((float) Math.cos(((1.22f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((ctx.values[_s6])) * (0.1f)))))));
}
}
}
