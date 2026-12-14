package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen232 {
private MilkGen232() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Phat_Zylot_Eo.S._Krash I_hope_someone_will_see_this_triping_v2b.milk|M|frame", new P0());
m.put("Phat_Zylot_Eo.S._Krash I_hope_someone_will_see_this_triping_v2b.milk|M|pixel", new P1());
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
private int _s25;
private int _s26;
private int _s27;
private int _s28;
private int _s29;
private int _s30;
private int _s31;
private int _s32;
private int _s33;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_a");
_s1 = ctx.slotFor("counter2");
_s2 = ctx.slotFor("counter1");
_s3 = ctx.slotFor("cdelay2");
_s4 = ctx.slotFor("colorcounter");
_s5 = ctx.slotFor("cdelay1");
_s6 = ctx.slotFor("ib_r");
_s7 = ctx.slotFor("ib_g");
_s8 = ctx.slotFor("ib_b");
_s9 = ctx.slotFor("ob_r");
_s10 = ctx.slotFor("ob_g");
_s11 = ctx.slotFor("ob_b");
_s12 = ctx.slotFor("q1");
_s13 = ctx.slotFor("q2");
_s14 = ctx.slotFor("q3");
_s15 = ctx.slotFor("decay");
_s16 = ctx.slotFor("musictime");
_s17 = ctx.slotFor("mid");
_s18 = ctx.slotFor("xpos");
_s19 = ctx.slotFor("ypos");
_s20 = ctx.slotFor("q4");
_s21 = ctx.slotFor("q5");
_s22 = ctx.slotFor("bass");
_s23 = ctx.slotFor("att");
_s24 = ctx.slotFor("volume");
_s25 = ctx.slotFor("beatrate");
_s26 = ctx.slotFor("lastbeat");
_s27 = ctx.slotFor("time");
_s28 = ctx.slotFor("meanbass_att");
_s29 = ctx.slotFor("bass_att");
_s30 = ctx.slotFor("peakbass_att");
_s31 = ctx.slotFor("beat");
_s32 = ctx.slotFor("mybeat");
_s33 = ctx.slotFor("echo_orient");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s2])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s4])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f))) : (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s5])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s5])) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) + (1.0f))) : ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) * (((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) + (2.1f))))) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((float) Math.sin((ctx.values[_s2]))))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) * (((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) * (0.5f))))) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s2])) + (1.75f))) * (0.4f))))) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) + (2.0f))))) : (0.0f)))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s2])) + (2.1f))))) : (((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (4.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (5.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((ctx.values[_s2])))) : (((((((ctx.values[_s4])) == (6.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", 0.9999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((((((((ctx.values[_s17])) * ((ctx.values[_s17])))) * ((ctx.values[_s17])))) * (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.sin((((ctx.values[_s16])) * (0.6f))))) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((float) Math.sin((((ctx.values[_s16])) * (0.4f))))) * (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.3f) * ((((((ctx.values[_s22])) + ((ctx.values[_s17])))) + ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s25])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s24])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s26])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s27])) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.1f) * ((((((ctx.values[_s28])) * (9.0f))) + ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s24])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s30])) - ((ctx.values[_s29])))) < (((0.05f) * ((ctx.values[_s30]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s27])) - ((ctx.values[_s26])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s25])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (Math.max((((ctx.values[_s31])) != 0f ? (((((((((ctx.values[_s27])) - ((ctx.values[_s26])))) < (((2.0f) * ((ctx.values[_s25]))))) ? 1f : 0f)) != 0f ? (((0.5f) * ((((((ctx.values[_s25])) + ((ctx.values[_s27])))) - ((ctx.values[_s26])))))) : ((ctx.values[_s25])))) : ((ctx.values[_s25]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s31])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s27])) - ((ctx.values[_s26])))) > (((2.0f) * ((ctx.values[_s25]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s30])) * (0.95f))) : ((((ctx.values[_s30])) * (0.995f))))) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s31])) != 0f ? ((ctx.values[_s27])) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (Math.max((((ctx.values[_s31])) != 0f ? ((ctx.values[_s29])) : ((ctx.values[_s30]))), ((1.1f) * ((ctx.values[_s28]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s31])) != 0f ? ((((ctx.values[_s32])) + (1.0f))) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((((((ctx.values[_s32])) > (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s32]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("sx");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("sy");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("cx");
_s6 = ctx.slotFor("q5");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("x");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("rd");
_s11 = ctx.slotFor("zm");
_s12 = ctx.slotFor("ag");
_s13 = ctx.slotFor("time");
_s14 = ctx.slotFor("star");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((-(1.0f))) + ((((ctx.values[_s0])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(1.0f))) - ((((ctx.values[_s2])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((((((ctx.values[_s8])) - (0.5f))) - ((ctx.values[_s4])))) * (2.0f))))) + ((EelRuntime.sqr((((((((ctx.values[_s9])) - (0.5f))) + ((ctx.values[_s6])))) * (1.5f))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", 0.994f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.atan(((_t0 = ((((((ctx.values[_s8])) - (0.5f))) - ((ctx.values[_s4]))))) != 0f ? ((((((ctx.values[_s9])) - (0.5f))) + ((ctx.values[_s6])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t1 = (5.0f)) != 0f ? (((((float) Math.sin((((((ctx.values[_s12])) * (6.0f))) + ((ctx.values[_s13])))))) * (((((2.0f) - ((ctx.values[_s10])))) - ((ctx.values[_s12])))))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((_t2 = (20.0f)) != 0f ? ((ctx.values[_s14])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s11]))));
}
}
}
