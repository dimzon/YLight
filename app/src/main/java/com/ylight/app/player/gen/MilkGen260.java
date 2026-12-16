package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen260 {
private MilkGen260() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - 3am Somewhere.milk|M|init", new P0());
m.put("Rovastar - 3am Somewhere.milk|M|frame", new P1());
m.put("Rovastar - 3am Somewhere.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0000001E7f)));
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
private int _s41;
private int _s42;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("att");
_s8 = ctx.slotFor("vol");
_s9 = ctx.slotFor("frame");
_s10 = ctx.slotFor("bass_att");
_s11 = ctx.slotFor("xamptarg");
_s12 = ctx.slotFor("xamp");
_s13 = ctx.slotFor("xpos");
_s14 = ctx.slotFor("xspeed");
_s15 = ctx.slotFor("xdir");
_s16 = ctx.slotFor("wave_x");
_s17 = ctx.slotFor("treb_att");
_s18 = ctx.slotFor("yamptarg");
_s19 = ctx.slotFor("yamp");
_s20 = ctx.slotFor("ypos");
_s21 = ctx.slotFor("yspeed");
_s22 = ctx.slotFor("ydir");
_s23 = ctx.slotFor("wave_y");
_s24 = ctx.slotFor("dx");
_s25 = ctx.slotFor("dx_residual");
_s26 = ctx.slotFor("dy");
_s27 = ctx.slotFor("dy_residual");
_s28 = ctx.slotFor("bass_thresh");
_s29 = ctx.slotFor("rot");
_s30 = ctx.slotFor("q2");
_s31 = ctx.slotFor("q1");
_s32 = ctx.slotFor("ib_r");
_s33 = ctx.slotFor("ib_b");
_s34 = ctx.slotFor("ib_g");
_s35 = ctx.slotFor("treb");
_s36 = ctx.slotFor("sy");
_s37 = ctx.slotFor("sx");
_s38 = ctx.slotFor("myframes");
_s39 = ctx.slotFor("frametest");
_s40 = ctx.slotFor("q3");
_s41 = ctx.slotFor("q4");
_s42 = ctx.slotFor("ib_a");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s2])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s2])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.631f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((0.167f) * ((((((ctx.values[_s5])) + ((ctx.values[_s6])))) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s9])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s8])))) * ((ctx.values[_s10]))), 0.5f))) : ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((0.5f) * ((((ctx.values[_s11])) - ((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((Math.abs((ctx.values[_s13])))) > ((ctx.values[_s12]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s13])))))) : (((((((Math.abs((ctx.values[_s14])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s13])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((((ctx.values[_s14])) + ((((ctx.values[_s15])) * ((ctx.values[_s12])))))) - ((ctx.values[_s13])))) - ((((((ctx.values[_s14])) * (0.055f))) * (((((Math.abs((ctx.values[_s13])))) < ((ctx.values[_s12]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((0.001f) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((1.25f) * ((ctx.values[_s13])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s9])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s8])))) * ((ctx.values[_s17]))), 0.5f))) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((0.5f) * ((((ctx.values[_s18])) - ((ctx.values[_s19]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((Math.abs((ctx.values[_s20])))) > ((ctx.values[_s19]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s20])))))) : (((((((Math.abs((ctx.values[_s21])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s20])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((ctx.values[_s21])) + ((((ctx.values[_s22])) * ((ctx.values[_s19])))))) - ((ctx.values[_s20])))) - ((((((ctx.values[_s21])) * (0.055f))) * (((((Math.abs((ctx.values[_s20])))) < ((ctx.values[_s19]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.001f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((1.25f) * ((ctx.values[_s20])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) + ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + ((ctx.values[_s27]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((((ctx.values[_s10])) > ((ctx.values[_s28]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s10])) > ((ctx.values[_s28]))) ? 1f : 0f)))) * ((((((((ctx.values[_s28])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((((((((ctx.values[_s28])) == (2.0f)) ? 1f : 0f)) * (0.003f))) * (((float) Math.sin((((ctx.values[_s2])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s28])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((((((ctx.values[_s28])) == (2.0f)) ? 1f : 0f)) * (0.001f))) * (((float) Math.sin((((ctx.values[_s2])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s28])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((1.1f) * ((ctx.values[_s13])))) + (((0.25f) * ((ctx.values[_s20])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((1.1f) * ((ctx.values[_s20])))) + (((0.25f) * ((ctx.values[_s13])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((0.3f) + ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((0.06f) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((0.25f) + ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((((((ctx.values[_s5])) + ((ctx.values[_s10])))) > (3.2f)) ? 1f : 0f)) != 0f ? (((1.0f) + (((0.1f) * (((1.0f) - ((ctx.values[_s35])))))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((((ctx.values[_s5])) + ((ctx.values[_s10])))) > (3.2f)) ? 1f : 0f)) != 0f ? (((1.0f) + (((0.1f) * ((ctx.values[_s6])))))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((_t2 = (4.0f)) != 0f ? ((ctx.values[_s9])) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((((ctx.values[_s38])) > (1.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((15.0f) + ((((ctx.values[_s39])) != 0f ? ((ctx.values[_s38])) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", (((ctx.values[_s39])) != 0f ? (((_t3 = (((15.0f) + ((ctx.values[_s38]))))) != 0f ? (1.0f) / _t3 : 0f)) : (((_t4 = (14.0f)) != 0f ? (1.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", ((((((((ctx.values[_s5])) + ((ctx.values[_s10])))) > (2.2f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("q4");
_s3 = ctx.slotFor("cx");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("q1");
_s7 = ctx.slotFor("newx");
_s8 = ctx.slotFor("q2");
_s9 = ctx.slotFor("newy");
_s10 = ctx.slotFor("newrad");
_s11 = ctx.slotFor("newzoom");
_s12 = ctx.slotFor("dx");
_s13 = ctx.slotFor("dy");
_s14 = ctx.slotFor("bass");
_s15 = ctx.slotFor("bass_att");
_s16 = ctx.slotFor("treb");
_s17 = ctx.slotFor("treb_att");
_s18 = ctx.slotFor("rad");
_s19 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) - (0.5f)))))) * ((ctx.values[_s2])))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s4])) * ((ctx.values[_s1])))) - (0.5f)))))) * ((ctx.values[_s2])))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s8])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s7])) * ((ctx.values[_s7])))) + (((((0.5625f) * ((ctx.values[_s9])))) * ((ctx.values[_s9]))))))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.pow(((0.95f) + (((0.07f) * ((ctx.values[_s10]))))), ((float) Math.pow(((0.01f) + (((float) Math.sin((((ctx.values[_s10])) * ((ctx.values[_s10]))))))), (((((ctx.values[_s10])) * (2.0f))) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s7])) * ((ctx.values[_s11])))) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s9])) * ((ctx.values[_s11])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s12])) * (0.4f))) * (((0.1f) + (((0.6f) * ((((ctx.values[_s14])) + ((ctx.values[_s15]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s13])) * (0.2f))) * (((0.1f) + (((0.6f) * ((((ctx.values[_s16])) + ((ctx.values[_s17]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((2.3f) * ((ctx.values[_s10])))) * (((((0.5f) * (((0.5f) - ((ctx.values[_s18])))))) + (0.1f)))))));
}
}
}
