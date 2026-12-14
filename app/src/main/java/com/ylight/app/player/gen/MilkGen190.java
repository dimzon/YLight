package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen190 {
private MilkGen190() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Mstress & Zylot - Acid UFO.milk|M|init", new P0());
m.put("Mstress & Zylot - Acid UFO.milk|M|frame", new P1());
m.put("Mstress & Zylot - Acid UFO.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("oldx");
_s1 = ctx.slotFor("oldy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.5f)));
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
private int _s31;
private int _s32;
private int _s33;
private int _s34;
private int _s35;
private int _s36;
private int _s37;
private int _s38;
private int _s39;
private int _s40;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("mid");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("wave_b");
_s7 = ctx.slotFor("counter2");
_s8 = ctx.slotFor("counter1");
_s9 = ctx.slotFor("cdelay2");
_s10 = ctx.slotFor("colorcounter");
_s11 = ctx.slotFor("cdelay1");
_s12 = ctx.slotFor("ob_r");
_s13 = ctx.slotFor("ob_g");
_s14 = ctx.slotFor("ob_b");
_s15 = ctx.slotFor("bass_att");
_s16 = ctx.slotFor("mbass");
_s17 = ctx.slotFor("xmovn");
_s18 = ctx.slotFor("ymovn");
_s19 = ctx.slotFor("beat");
_s20 = ctx.slotFor("xmov");
_s21 = ctx.slotFor("ymov");
_s22 = ctx.slotFor("oldx");
_s23 = ctx.slotFor("q1");
_s24 = ctx.slotFor("oldy");
_s25 = ctx.slotFor("q2");
_s26 = ctx.slotFor("out_x");
_s27 = ctx.slotFor("out_y");
_s28 = ctx.slotFor("wave_x");
_s29 = ctx.slotFor("wave_y");
_s30 = ctx.slotFor("decay");
_s31 = ctx.slotFor("treble");
_s32 = ctx.slotFor("volume");
_s33 = ctx.slotFor("beatrate");
_s34 = ctx.slotFor("lastbeat");
_s35 = ctx.slotFor("time");
_s36 = ctx.slotFor("meanbass_att");
_s37 = ctx.slotFor("runmeanbass");
_s38 = ctx.slotFor("peakbass_att");
_s39 = ctx.slotFor("q3");
_s40 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.3f) * ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.3f) * ((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.min(1.0f, (Math.max(0.0f, ((0.3f) * ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s8])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s8])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s8])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s7])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s7])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s10])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s8])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f))) : (((((((ctx.values[_s7])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s10])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s11])) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s10])) + (1.0f))) : ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s10])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s10])) == (3.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s10])) == (4.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s7])) + (2.1f))))) : (((((((ctx.values[_s10])) == (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s10])) == (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((float) Math.sin((ctx.values[_s8]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s10])) == (2.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s7])) * (0.5f))))) : (((((((ctx.values[_s10])) == (3.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s8])) + (1.75f))) * (0.4f))))) : (((((((ctx.values[_s10])) == (4.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s10])) == (5.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s10])) == (6.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s7])) + (2.0f))))) : (0.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s10])) == (1.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s8])) + (2.1f))))) : (((((((ctx.values[_s10])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s10])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s10])) == (4.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s10])) == (5.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((ctx.values[_s8])))) : (((((((ctx.values[_s10])) == (6.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (Math.max((ctx.values[_s15]), 3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((0.1f) * ((EelRuntime.rand(ctx, 10.0f))))) * ((ctx.values[_s16])))) * (0.015f))) * (((1.0f) - (((2.0f) * (((((EelRuntime.rand(ctx, 10.0f))) > (5.0f)) ? 1f : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.pow(((((float) Math.pow((((ctx.values[_s16])) * (0.015f)), 2.0f))) - (((float) Math.pow((ctx.values[_s17]), 2.0f)))), ((_t1 = (2.0f)) != 0f ? (1.0f) / _t1 : 0f)))) * (((1.0f) - (((2.0f) * (((((EelRuntime.rand(ctx, 10.0f))) > (5.0f)) ? 1f : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s19])) != 0f ? ((ctx.values[_s17])) : ((((ctx.values[_s20])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s19])) != 0f ? ((ctx.values[_s18])) : ((((ctx.values[_s21])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((EelRuntime.nz(((((((ctx.values[_s23])) + ((ctx.values[_s20])))) > (0.9f)) ? 1f : 0f)) || EelRuntime.nz(((((((ctx.values[_s23])) + ((ctx.values[_s20])))) < (0.1f)) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((EelRuntime.nz(((((((ctx.values[_s25])) + ((ctx.values[_s21])))) > (0.9f)) ? 1f : 0f)) || EelRuntime.nz(((((((ctx.values[_s25])) + ((ctx.values[_s21])))) < (0.1f)) ? 1f : 0f))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((((((-(2.0f))) * ((ctx.values[_s20])))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s21])) + ((((((-(2.0f))) * ((ctx.values[_s21])))) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s23])) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s25])) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s28]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s29]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) - (((0.91f) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((0.3f) * ((ctx.values[_s1])))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((ctx.values[_s33])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s33])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s32])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s32])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s33]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((ctx.values[_s34])) + (((((((ctx.values[_s34])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s35]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.1f) * ((((((ctx.values[_s36])) * (9.0f))) + ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((_t2 = (3.0f)) != 0f ? ((((((ctx.values[_s37])) * (2.0f))) + ((ctx.values[_s15])))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (Math.max((ctx.values[_s15]), (ctx.values[_s38]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((((((ctx.values[_s32])) > (0.8f)) ? 1f : 0f)) * (((((ctx.values[_s15])) > ((((ctx.values[_s37])) * (1.1f)))) ? 1f : 0f)))) * (((((((ctx.values[_s38])) - ((ctx.values[_s15])))) < (((0.05f) * ((ctx.values[_s38]))))) ? 1f : 0f)))) * (((((((ctx.values[_s35])) - ((ctx.values[_s34])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s33])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (Math.max((((ctx.values[_s19])) != 0f ? (((((((((ctx.values[_s35])) - ((ctx.values[_s34])))) < (((2.0f) * ((ctx.values[_s33]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s33])) * (9.0f))) + ((ctx.values[_s35])))) - ((ctx.values[_s34])))))) : ((ctx.values[_s33])))) : ((ctx.values[_s33]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((ctx.values[_s19])) * ((ctx.values[_s15])))) + (((((((1.0f) - ((ctx.values[_s19])))) * ((ctx.values[_s38])))) * (((((((((((ctx.values[_s35])) - ((ctx.values[_s34])))) > (((2.0f) * ((ctx.values[_s33]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s35])) - ((ctx.values[_s34])))) > (((2.0f) * ((ctx.values[_s33]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((((ctx.values[_s19])) * ((ctx.values[_s35])))) + (((((1.0f) - ((ctx.values[_s19])))) * ((ctx.values[_s34]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (Math.max((ctx.values[_s38]), ((1.1f) * ((ctx.values[_s36]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (((ctx.values[_s32])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (ctx.values[_s36]))));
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
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("mx");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("my");
_s6 = ctx.slotFor("mrad");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("cy");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("q3");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("dx");
_s13 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) - (((1.0f) - ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.pow(((((float) Math.pow((ctx.values[_s2]), 2.0f))) + (((float) Math.pow((ctx.values[_s5]), 2.0f)))), 0.5f))) * (((float) Math.pow(2.0f, 0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) + (((((((((((((((ctx.values[_s6])) - (0.18f))) < (0.0f)) ? 1f : 0f)) * (0.5f))) * (((float) Math.sin((((ctx.values[_s6])) * (40.0f))))))) * ((((ctx.values[_s6])) - (0.1f))))) * (40.0f))))) - (((((((((((((((((ctx.values[_s6])) - (0.18f))) > (0.0f)) ? 1f : 0f)) * (0.3f))) * (((float) Math.sin((((ctx.values[_s6])) * (2.0f))))))) * ((((ctx.values[_s6])) - (0.1f))))) * (((float) Math.sin((((((((ctx.values[_s7])) - (0.5f))) * ((((ctx.values[_s8])) - (0.5f))))) * (6.28f))))))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - (((((((((((((ctx.values[_s6])) - (0.18f))) > (0.0f)) ? 1f : 0f)) * (0.05f))) * ((ctx.values[_s6])))) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((((((((ctx.values[_s6])) - (0.18f))) < (0.0f)) ? 1f : 0f)) * (0.015f))) * (((_t0 = ((ctx.values[_s6]))) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((((((((ctx.values[_s6])) - (0.18f))) < (0.0f)) ? 1f : 0f)) * (0.015f))) * (((_t1 = ((ctx.values[_s6]))) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))))))));
}
}
}
