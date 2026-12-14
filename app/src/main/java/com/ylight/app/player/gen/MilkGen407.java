package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen407 {
private MilkGen407() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Mstress - Acoustic Nerve Impulses.milk|M|init", new P0());
m.put("affected/Mstress - Acoustic Nerve Impulses.milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oldy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.4f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("ib_g");
_s2 = ctx.slotFor("ib_b");
_s3 = ctx.slotFor("ib_r");
_s4 = ctx.slotFor("ob_b");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("meanbass");
_s8 = ctx.slotFor("bass");
_s9 = ctx.slotFor("meantreb");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("meanmid");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("bassdiff");
_s14 = ctx.slotFor("trebdiff");
_s15 = ctx.slotFor("middiff");
_s16 = ctx.slotFor("volume");
_s17 = ctx.slotFor("beatrate");
_s18 = ctx.slotFor("lastbeat");
_s19 = ctx.slotFor("meanbass_att");
_s20 = ctx.slotFor("bass_att");
_s21 = ctx.slotFor("runmeanbass");
_s22 = ctx.slotFor("peakbass_att");
_s23 = ctx.slotFor("beat");
_s24 = ctx.slotFor("q1");
_s25 = ctx.slotFor("y");
_s26 = ctx.slotFor("temp");
_s27 = ctx.slotFor("oldy");
_s28 = ctx.slotFor("monitor");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((Math.abs(((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((Math.abs(((float) Math.sin(((0.3f) * ((ctx.values[_s0])))))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((Math.abs(((float) Math.sin(((0.7f) * ((ctx.values[_s0])))))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (100.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (512.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (10.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (10.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (512.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.abs(((float) Math.sin((((((ctx.values[_s0])) * (100.0f))) + ((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.01f) * ((((((ctx.values[_s7])) * (99.0f))) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.01f) * ((((((ctx.values[_s9])) * (99.0f))) + ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((0.01f) * ((((((ctx.values[_s11])) * (99.0f))) + ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s8])) - ((ctx.values[_s7])))) * (15.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s10])) - ((ctx.values[_s9])))) * (15.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s12])) - ((ctx.values[_s11])))) * (15.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s13])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s15])) > (0.0f)) ? 1f : 0f)) * ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.2f) * ((ctx.values[_s14]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.2f) * ((ctx.values[_s15]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.2f) * ((ctx.values[_s13]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((0.3f) * ((ctx.values[_s8])))) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s17])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s17])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s16])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s16])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s17]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((((((ctx.values[_s18])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((0.1f) * ((((((ctx.values[_s19])) * (9.0f))) + ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((_t0 = (3.0f)) != 0f ? ((((((ctx.values[_s21])) * (2.0f))) + ((ctx.values[_s20])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s20]), (ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((((ctx.values[_s16])) > (0.8f)) ? 1f : 0f)) * (((((ctx.values[_s20])) > ((((ctx.values[_s21])) * (1.1f)))) ? 1f : 0f)))) * (((((((ctx.values[_s22])) - ((ctx.values[_s20])))) < (((0.05f) * ((ctx.values[_s22]))))) ? 1f : 0f)))) * (((((((ctx.values[_s0])) - ((ctx.values[_s18])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s17])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (Math.max((((ctx.values[_s23])) != 0f ? (((((((((ctx.values[_s0])) - ((ctx.values[_s18])))) < (((2.0f) * ((ctx.values[_s17]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s17])) * (9.0f))) + ((ctx.values[_s0])))) - ((ctx.values[_s18])))))) : ((ctx.values[_s17])))) : ((ctx.values[_s17]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s23])) * ((ctx.values[_s20])))) + (((((((1.0f) - ((ctx.values[_s23])))) * ((ctx.values[_s22])))) * (((((((((((ctx.values[_s0])) - ((ctx.values[_s18])))) > (((2.0f) * ((ctx.values[_s17]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s0])) - ((ctx.values[_s18])))) > (((2.0f) * ((ctx.values[_s17]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((ctx.values[_s23])) * ((ctx.values[_s0])))) + (((((1.0f) - ((ctx.values[_s23])))) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s22]), ((1.1f) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s27])) : ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s26])) : ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s25]))));
}
}
}
