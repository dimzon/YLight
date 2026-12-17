package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen064 {
private MilkGen064() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi + Rovastar - landing on Fractopia.milk|M|frame", new P0());
m.put("Flexi + Rovastar - landing on Fractopia.milk|M|pixel", new P2());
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
private int _s34;
private int _s35;
private int _s36;
private int _s37;
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("att");
_s4 = ctx.slotFor("volume");
_s5 = ctx.slotFor("frame");
_s6 = ctx.slotFor("bass_att");
_s7 = ctx.slotFor("xamptarg");
_s8 = ctx.slotFor("xamp");
_s9 = ctx.slotFor("xpos");
_s10 = ctx.slotFor("xspeed");
_s11 = ctx.slotFor("xdir");
_s12 = ctx.slotFor("treb_att");
_s13 = ctx.slotFor("yamptarg");
_s14 = ctx.slotFor("yamp");
_s15 = ctx.slotFor("ypos");
_s16 = ctx.slotFor("yspeed");
_s17 = ctx.slotFor("ydir");
_s18 = ctx.slotFor("beatrate");
_s19 = ctx.slotFor("lastbeat");
_s20 = ctx.slotFor("time");
_s21 = ctx.slotFor("meanbass_att");
_s22 = ctx.slotFor("peakbass_att");
_s23 = ctx.slotFor("beat");
_s24 = ctx.slotFor("wave_x");
_s25 = ctx.slotFor("wave_y");
_s26 = ctx.slotFor("wave_mystery");
_s27 = ctx.slotFor("ib_r");
_s28 = ctx.slotFor("mv_r");
_s29 = ctx.slotFor("wave_b");
_s30 = ctx.slotFor("ib_b");
_s31 = ctx.slotFor("mv_b");
_s32 = ctx.slotFor("q3");
_s33 = ctx.slotFor("q1");
_s34 = ctx.slotFor("q2");
_s35 = ctx.slotFor("monitor");
_s36 = ctx.slotFor("movement");
_s37 = ctx.slotFor("fps");
_s38 = ctx.slotFor("rot");
_s39 = ctx.slotFor("cx");
_s40 = ctx.slotFor("y_pos");
_s41 = ctx.slotFor("cy");
_s42 = ctx.slotFor("q8");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.3f) * ((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s5])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.25f) * ((ctx.values[_s4])))) * ((ctx.values[_s6]))), 0.5f))) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + (((0.5f) * ((((ctx.values[_s7])) - ((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((Math.abs((ctx.values[_s9])))) > ((ctx.values[_s8]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s9])))))) : (((((((Math.abs((ctx.values[_s10])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s9])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) + ((((ctx.values[_s11])) * ((ctx.values[_s8])))))) - ((ctx.values[_s9])))) - ((((((ctx.values[_s10])) * (0.055f))) * (((((Math.abs((ctx.values[_s9])))) < ((ctx.values[_s8]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.001f) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s5])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.15f) * ((ctx.values[_s4])))) * ((ctx.values[_s12]))), 0.5f))) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) + (((0.5f) * ((((ctx.values[_s13])) - ((ctx.values[_s14]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((Math.abs((ctx.values[_s15])))) > ((ctx.values[_s14]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s15])))))) : (((((((Math.abs((ctx.values[_s16])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s15])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((((ctx.values[_s16])) + ((((ctx.values[_s17])) * ((ctx.values[_s14])))))) - ((ctx.values[_s15])))) - ((((((ctx.values[_s16])) * (0.055f))) * (((((Math.abs((ctx.values[_s15])))) < ((ctx.values[_s14]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((0.001f) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s18])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s4])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s4])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s18]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.1f) * ((((((ctx.values[_s21])) * (9.0f))) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s6]), (ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s4])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s22])) - ((ctx.values[_s6])))) < (((0.05f) * ((ctx.values[_s22]))))) ? 1f : 0f)))) * (((((((ctx.values[_s20])) - ((ctx.values[_s19])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s18])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (Math.max((((ctx.values[_s23])) != 0f ? (((((((((ctx.values[_s20])) - ((ctx.values[_s19])))) < (((2.0f) * ((ctx.values[_s18]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s18])) * (9.0f))) + ((ctx.values[_s20])))) - ((ctx.values[_s19])))))) : ((ctx.values[_s18])))) : ((ctx.values[_s18]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((ctx.values[_s23])) * ((ctx.values[_s6])))) + (((((((1.0f) - ((ctx.values[_s23])))) * ((ctx.values[_s22])))) * (((((((((((ctx.values[_s20])) - ((ctx.values[_s19])))) > (((2.0f) * ((ctx.values[_s18]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s20])) - ((ctx.values[_s19])))) > (((2.0f) * ((ctx.values[_s18]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s23])) * ((ctx.values[_s20])))) + (((((1.0f) - ((ctx.values[_s23])))) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.max((ctx.values[_s22]), ((1.1f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s9])) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((1.0f) - ((((ctx.values[_s15])) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((-(0.17f))) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.637f) * ((ctx.values[_s20])))))))) + (((0.4f) * (((float) Math.sin(((0.949f) * ((ctx.values[_s20]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s23])) != 0f ? (1.0f) : ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s29])) : ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s26]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((1.0f) - ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (((ctx.values[_s15])) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (ctx.values[_s25]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((ctx.values[_s36])) + (((0.4f) * (((_t2 = ((ctx.values[_s37]))) != 0f ? ((((((ctx.values[_s1])) + ((ctx.values[_s6])))) + (((0.1f) * (((float) Math.pow((((((ctx.values[_s1])) + (((0.6f) * ((ctx.values[_s6])))))) + (((0.2f) * ((ctx.values[_s12]))))), 3.0f))))))) / _t2 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((((ctx.values[_s36])) > (10000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((1.0f) * (((float) Math.sin((ctx.values[_s36]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s40])) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s36]))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("myy");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("q2");
_s5 = ctx.slotFor("myx");
_s6 = ctx.slotFor("q8");
_s7 = ctx.slotFor("dx");
_s8 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s3])) - ((ctx.values[_s4])))) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((3.0f) * (((float) Math.sin((((ctx.values[_s6])) * (0.675f))))))) * (((((2.0f) * ((ctx.values[_s5])))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((3.0f) * (((float) Math.sin((((ctx.values[_s6])) * (0.675f))))))) * ((((((ctx.values[_s5])) * ((ctx.values[_s5])))) - ((((ctx.values[_s2])) * ((ctx.values[_s2]))))))))));
}
}
}
