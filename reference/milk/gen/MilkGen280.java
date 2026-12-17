package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen280 {
private MilkGen280() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Mosaics Of Ages.milk|M|frame", new P0());
m.put("Rovastar - Mosaics Of Ages.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("ob_r");
_s2 = ctx.slotFor("ob_g");
_s3 = ctx.slotFor("ob_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("ib_size");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ib_g");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("dx");
_s10 = ctx.slotFor("dy");
_s11 = ctx.slotFor("bass_att");
_s12 = ctx.slotFor("bass");
_s13 = ctx.slotFor("mid");
_s14 = ctx.slotFor("mid_att");
_s15 = ctx.slotFor("volume");
_s16 = ctx.slotFor("beatrate");
_s17 = ctx.slotFor("lastbeat");
_s18 = ctx.slotFor("meanbass_att");
_s19 = ctx.slotFor("peakbass_att");
_s20 = ctx.slotFor("beat");
_s21 = ctx.slotFor("beatcounter");
_s22 = ctx.slotFor("beateven");
_s23 = ctx.slotFor("q2");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.3f) - (((0.3f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s0])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.6f) - (((0.4f) * (((float) Math.sin((((ctx.values[_s0])) * (2.924f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.35f) - (((0.3f) * (((float) Math.cos((((ctx.values[_s0])) * (0.816f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.02f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (3.034f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (2.547f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s0])) * (1.431f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) - (((0.008f) * (((float) Math.sin((((ctx.values[_s0])) * (0.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - (((0.008f) * (((float) Math.sin((((ctx.values[_s0])) * (0.2f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.15f) * ((((((((ctx.values[_s11])) + ((ctx.values[_s12])))) + ((ctx.values[_s13])))) + ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s16])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s15])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s17])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s0])) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.1f) * ((((((ctx.values[_s18])) * (9.0f))) + ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s11])) > ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s11])) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s15])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s19])) - ((ctx.values[_s11])))) < (((0.05f) * ((ctx.values[_s19]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s0])) - ((ctx.values[_s17])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s16])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((((ctx.values[_s20])) != 0f ? (((((((((ctx.values[_s0])) - ((ctx.values[_s17])))) < (((2.0f) * ((ctx.values[_s16]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s16])) * (9.0f))) + ((ctx.values[_s0])))) - ((ctx.values[_s17])))))) : ((ctx.values[_s16])))) : ((ctx.values[_s16]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s20])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s0])) - ((ctx.values[_s17])))) > (((2.0f) * ((ctx.values[_s16]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s19])) * (0.95f))) : ((((ctx.values[_s19])) * (0.995f))))) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s20])) != 0f ? ((ctx.values[_s0])) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s20])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s21])) + (1.0f))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s21])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s21])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("qx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("qy");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("box");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("cx");
_s12 = ctx.slotFor("cy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * (10.0f))) - (0.5f)))))) * (0.1f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s2])) * (10.0f))) - (0.5f)))))) * (0.1f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((1.0f) - ((ctx.values[_s4])))) + (((_t0 = (2.0f)) != 0f ? (((0.5f) * ((Math.abs((((((ctx.values[_s0])) * (3.0f))) - (((0.4f) * (((float) Math.sin((ctx.values[_s5])))))))))))) % _t0 : 0f)))) + (((_t1 = (2.0f)) != 0f ? (((0.5f) * ((Math.abs((((((ctx.values[_s2])) * (3.0f))) + (((0.4f) * (((float) Math.sin((ctx.values[_s5])))))))))))) % _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((3.0f) * ((ctx.values[_s3])))) + (((3.0f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((8.05f) + (((((float) Math.sin((((ctx.values[_s0])) + (((0.137f) * ((ctx.values[_s7])))))))) - (((float) Math.cos((((ctx.values[_s2])) + (((0.213f) * ((ctx.values[_s7]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s6])) > (1.5f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) * (0.1f))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s6])) > (1.5f)) ? 1f : 0f)) != 0f ? (((1.0f) * (((float) Math.sin(((0.385f) * ((ctx.values[_s7])))))))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((ctx.values[_s10])) * (((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * (4.0f))) - (0.5f)))))))) * (0.25f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((ctx.values[_s10])) * (((float) ((int) (0.0f) & (int) ((((((ctx.values[_s2])) * (4.0f))) - (0.5f)))))))) * (0.25f))) + (0.05f)))));
}
}
}
