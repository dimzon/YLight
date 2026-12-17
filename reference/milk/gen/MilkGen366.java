package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen366 {
private MilkGen366() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Unchained vs Rovastar vs Zylot - Tripmaker (Trip Machine v3).milk|M|init", new P0());
m.put("Unchained vs Rovastar vs Zylot - Tripmaker (Trip Machine v3).milk|M|frame", new P1());
m.put("Unchained vs Rovastar vs Zylot - Tripmaker (Trip Machine v3).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("beatcounter");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
private int _s30;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("volume");
_s10 = ctx.slotFor("beatrate");
_s11 = ctx.slotFor("lastbeat");
_s12 = ctx.slotFor("meanbass_att");
_s13 = ctx.slotFor("peakbass_att");
_s14 = ctx.slotFor("beat");
_s15 = ctx.slotFor("beatcounter");
_s16 = ctx.slotFor("beateven");
_s17 = ctx.slotFor("mycounter");
_s18 = ctx.slotFor("oldq2");
_s19 = ctx.slotFor("q2");
_s20 = ctx.slotFor("ib_r");
_s21 = ctx.slotFor("ib_g");
_s22 = ctx.slotFor("ib_b");
_s23 = ctx.slotFor("ob_r");
_s24 = ctx.slotFor("ob_g");
_s25 = ctx.slotFor("ob_b");
_s26 = ctx.slotFor("wave_a");
_s27 = ctx.slotFor("ob_size");
_s28 = ctx.slotFor("q1");
_s29 = ctx.slotFor("monitor");
_s30 = ctx.slotFor("mv_a");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (0.222f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (0.333f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (0.444f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + (0.01f))) - ((((ctx.values[_s6])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.3f) * ((((ctx.values[_s7])) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s10])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s9])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.1f) * ((((((ctx.values[_s12])) * (9.0f))) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s6])) > ((ctx.values[_s13]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s9])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s13])) - ((ctx.values[_s6])))) < (((0.05f) * ((ctx.values[_s13]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s11])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s10])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (Math.max((((ctx.values[_s14])) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s11])))) < (((2.0f) * ((ctx.values[_s10]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s10])) * (9.0f))) + ((ctx.values[_s2])))) - ((ctx.values[_s11])))))) : ((ctx.values[_s10])))) : ((ctx.values[_s10]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s14])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s11])))) > (((2.0f) * ((ctx.values[_s10]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s13])) * (0.95f))) : ((((ctx.values[_s13])) * (0.995f))))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s14])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (Math.max((((ctx.values[_s14])) != 0f ? ((ctx.values[_s6])) : ((ctx.values[_s13]))), ((1.1f) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s15])) + (1.0f))) : ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s15])) > (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s15])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s16])) != 0f ? ((((ctx.values[_s14])) != 0f ? (((((((ctx.values[_s17])) > (4.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s17])) + (1.0f))))) : ((ctx.values[_s17])))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s14])) != 0f ? ((((ctx.values[_s16])) != 0f ? (2.0f) : ((((ctx.values[_s17])) + (3.0f))))) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s2])) * (0.965f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s2])) * (1.123f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + (((0.25f) * (((float) Math.sin((((ctx.values[_s2])) * (1.046f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (0.865f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (1.103f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + (((0.15f) * (((float) Math.sin((((ctx.values[_s2])) * (1.086f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.05f) * ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s28])) * (0.02f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("zoomexp");
_s6 = ctx.slotFor("cx");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.1f) * (((float) Math.sin((((((ctx.values[_s1])) * ((((ctx.values[_s2])) + (2.0f))))) - ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((100.0f) * (((((float) Math.sqrt(Math.max(0f, 2.0f)))) - (((float) Math.sin((((((ctx.values[_s4])) * (3.14f))) * ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) ((int) ((((ctx.values[_s8])) + (0.0f))) & (int) (((float) Math.sin(((float) ((int) (((float) ((int) (0.0f) & (int) ((((((ctx.values[_s1])) * (20.0f))) + (0.0f)))))) & (int) ((((ctx.values[_s3])) * (10.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((Math.abs((((ctx.values[_s8])) - ((ctx.values[_s4]))))))))));
}
}
}
