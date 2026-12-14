package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen375 {
private MilkGen375() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot & Rovastar - Sully's Trip (The Worstest Mix).milk|M|init", new P0());
m.put("Zylot & Rovastar - Sully's Trip (The Worstest Mix).milk|M|frame", new P1());
m.put("Zylot & Rovastar - Sully's Trip (The Worstest Mix).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("colorcounter");
_s1 = ctx.slotFor("counter1");
_s2 = ctx.slotFor("counter2");
_s3 = ctx.slotFor("cdelay1");
_s4 = ctx.slotFor("cdelay2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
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
_s0 = ctx.slotFor("counter2");
_s1 = ctx.slotFor("counter1");
_s2 = ctx.slotFor("cdelay2");
_s3 = ctx.slotFor("colorcounter");
_s4 = ctx.slotFor("cdelay1");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_g");
_s7 = ctx.slotFor("ob_b");
_s8 = ctx.slotFor("bass_att");
_s9 = ctx.slotFor("bass_thresh");
_s10 = ctx.slotFor("treb_att");
_s11 = ctx.slotFor("treb_thresh");
_s12 = ctx.slotFor("mid_att");
_s13 = ctx.slotFor("mid_thresh");
_s14 = ctx.slotFor("mid_mid_att");
_s15 = ctx.slotFor("vol_thresh");
_s16 = ctx.slotFor("time");
_s17 = ctx.slotFor("wave_r");
_s18 = ctx.slotFor("wave_g");
_s19 = ctx.slotFor("wave_b");
_s20 = ctx.slotFor("bass_counter");
_s21 = ctx.slotFor("treb_counter");
_s22 = ctx.slotFor("mid_counter");
_s23 = ctx.slotFor("vol_counter");
_s24 = ctx.slotFor("bass_cycler");
_s25 = ctx.slotFor("treb_cycler");
_s26 = ctx.slotFor("mid_cycler");
_s27 = ctx.slotFor("vol_cycler");
_s28 = ctx.slotFor("q1");
_s29 = ctx.slotFor("q2");
_s30 = ctx.slotFor("q3");
_s31 = ctx.slotFor("q4");
_s32 = ctx.slotFor("q5");
_s33 = ctx.slotFor("q6");
_s34 = ctx.slotFor("q7");
_s35 = ctx.slotFor("q8");
_s36 = ctx.slotFor("wave_mystery");
_s37 = ctx.slotFor("bass");
_s38 = ctx.slotFor("mv_b");
_s39 = ctx.slotFor("residual");
_s40 = ctx.slotFor("ib_size");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (0.2f))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : ((((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s3])) % _t0 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f))) : (((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s4])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s4])) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + (1.0f))) : ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s3])) == (4.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s0])) + (2.1f))))) : (((((((ctx.values[_s3])) == (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((float) Math.sin((ctx.values[_s1]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s0])) * (0.5f))))) : (((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s1])) + (1.75f))) * (0.4f))))) : (((((((ctx.values[_s3])) == (4.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s3])) == (5.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s3])) == (6.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s0])) + (2.0f))))) : (0.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s1])) + (2.1f))))) : (((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (4.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (5.0f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((ctx.values[_s1])))) : (((((((ctx.values[_s3])) == (6.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (1.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((ctx.values[_s8])) > ((ctx.values[_s9]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s8])) > ((ctx.values[_s9]))) ? 1f : 0f)))) * ((((((((ctx.values[_s9])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s11]))) ? 1f : 0f)))) * ((((((((ctx.values[_s11])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((ctx.values[_s12])) > ((ctx.values[_s13]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s14])) > ((ctx.values[_s13]))) ? 1f : 0f)))) * ((((((((ctx.values[_s13])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s9])) + ((ctx.values[_s13])))) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin((ctx.values[_s16])))))))) + (((0.1f) * (((float) Math.sin((((ctx.values[_s16])) * (10.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((_t1 = (1.5f)) != 0f ? ((ctx.values[_s16])) / _t1 : 0f)))))))) + (((0.1f) * (((float) Math.sin((((ctx.values[_s16])) * (12.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((_t2 = (1.75f)) != 0f ? ((ctx.values[_s16])) / _t2 : 0f)))))))) + (((0.1f) * (((float) Math.sin((((ctx.values[_s16])) * (14.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((((ctx.values[_s9])) == (2.0f)) ? 1f : 0f)) * (1.0f))) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((((ctx.values[_s11])) == (2.0f)) ? 1f : 0f)) * (1.0f))) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((((ctx.values[_s13])) == (2.0f)) ? 1f : 0f)) * (1.0f))) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s15])) == (2.0f)) ? 1f : 0f)) * (1.0f))) + ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t3 = (8.0f)) != 0f ? ((ctx.values[_s20])) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((_t4 = (8.0f)) != 0f ? ((ctx.values[_s21])) % _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((_t5 = (8.0f)) != 0f ? ((ctx.values[_s22])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((_t6 = (8.0f)) != 0f ? ((ctx.values[_s27])) % _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s27]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((ctx.values[_s36])) + (((0.1f) * (((float) Math.sin((ctx.values[_s35])))))))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (((((ctx.values[_s37])) + ((ctx.values[_s8])))) - (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((((((((ctx.values[_s9])) == (2.0f)) ? 1f : 0f)) * (0.016f))) * (((float) Math.sin((((ctx.values[_s16])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s9])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s39]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (((ctx.values[_s37])) * (0.01f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("rad_cycle");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("q8");
_s6 = ctx.slotFor("ang");
_s7 = ctx.slotFor("q3");
_s8 = ctx.slotFor("Rad");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("Q6");
_s11 = ctx.slotFor("Q7");
_s12 = ctx.slotFor("Q3");
_s13 = ctx.slotFor("rot");
_s14 = ctx.slotFor("X");
_s15 = ctx.slotFor("Q4");
_s16 = ctx.slotFor("Q2");
_s17 = ctx.slotFor("zoom");
_s18 = ctx.slotFor("zoomexp");
_s19 = ctx.slotFor("raD");
_s20 = ctx.slotFor("Q1");
_s21 = ctx.slotFor("q5");
_s22 = ctx.slotFor("d");
_s23 = ctx.slotFor("dx");
_s24 = ctx.slotFor("r");
_s25 = ctx.slotFor("dy");
_s26 = ctx.slotFor("time");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1])))) * (60.0f))) * ((ctx.values[_s0])))) * (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) != 0f ? (((((((((0.06f) * (((float) Math.sin((((((ctx.values[_s3])) - (((3.0f) * (0f))))) - ((((((ctx.values[_s1])) * ((ctx.values[_s6])))) * ((ctx.values[_s7])))))))))) * (((((ctx.values[_s8])) == ((((ctx.values[_s1])) + ((ctx.values[_s9]))))) ? 1f : 0f)))) * (((float) Math.sin((ctx.values[_s10])))))) - (((0.3f) * (((float) Math.sin((ctx.values[_s11])))))))) : (((0.02f) * (((float) Math.sin((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) != 0f ? (((((((((((((2.0f) * ((ctx.values[_s13])))) * ((ctx.values[_s0])))) + (1.0f))) - (((((0.01f) * ((ctx.values[_s2])))) * ((ctx.values[_s0])))))) - ((((ctx.values[_s14])) - (((0.3f) * (((float) Math.sin((ctx.values[_s15])))))))))) + ((((((ctx.values[_s1])) * (0.25f))) * (((float) Math.sin((ctx.values[_s16])))))))) : (1.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((1.0f) - (((0.1f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) != 0f ? (((((_t0 = ((ctx.values[_s9]))) != 0f ? (((((((ctx.values[_s1])) == ((ctx.values[_s19]))) ? 1f : 0f)) * (((float) Math.sin((ctx.values[_s12])))))) / _t0 : 0f)) * (((float) Math.sin((ctx.values[_s20])))))) : (((((((((0.009f) * (((float) Math.sin((ctx.values[_s21])))))) * ((ctx.values[_s1])))) * ((ctx.values[_s0])))) + ((((ctx.values[_s22])) * (((float) Math.sin((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s5]))) ? 1f : 0f)) != 0f ? (((((_t1 = ((ctx.values[_s1]))) != 0f ? (((((((ctx.values[_s9])) == ((ctx.values[_s0]))) ? 1f : 0f)) * (((float) Math.sin((ctx.values[_s4])))))) / _t1 : 0f)) * (((float) Math.sin((ctx.values[_s21])))))) : (((((((((0.009f) * (((float) Math.sin((ctx.values[_s12])))))) * ((ctx.values[_s9])))) * ((ctx.values[_s0])))) + ((((ctx.values[_s24])) * (((float) Math.sin((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((ctx.values[_s9])) > (((float) Math.sin((((((ctx.values[_s6])) * (3.0f))) + ((ctx.values[_s26]))))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((ctx.values[_s9])) > (((float) Math.sin((((((ctx.values[_s6])) * (3.0f))) + ((ctx.values[_s26]))))))) ? 1f : 0f))));
}
}
}
