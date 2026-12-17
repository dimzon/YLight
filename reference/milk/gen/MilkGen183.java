package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen183 {
private MilkGen183() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Krash & Rovastar - The Devil Is In The Details.milk|M|frame", new P0());
m.put("Krash & Rovastar - The Devil Is In The Details.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("bass");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("frame");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("xamptarg");
_s11 = ctx.slotFor("xamp");
_s12 = ctx.slotFor("xpos");
_s13 = ctx.slotFor("xspeed");
_s14 = ctx.slotFor("xdir");
_s15 = ctx.slotFor("wave_x");
_s16 = ctx.slotFor("treb_att");
_s17 = ctx.slotFor("yamptarg");
_s18 = ctx.slotFor("yamp");
_s19 = ctx.slotFor("ypos");
_s20 = ctx.slotFor("yspeed");
_s21 = ctx.slotFor("ydir");
_s22 = ctx.slotFor("wave_y");
_s23 = ctx.slotFor("q2");
_s24 = ctx.slotFor("q1");
_s25 = ctx.slotFor("ib_r");
_s26 = ctx.slotFor("ib_b");
_s27 = ctx.slotFor("ib_g");
_s28 = ctx.slotFor("q3");
_s29 = ctx.slotFor("q4");
_s30 = ctx.slotFor("q5");
_s31 = ctx.slotFor("q6");
_s32 = ctx.slotFor("rot");
_s33 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s2])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s2])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s2])) * (1.931f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.167f) * ((((ctx.values[_s5])) + ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((_t0 = (15.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s7])))) * ((ctx.values[_s9]))), 0.5f))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.5f) * ((((ctx.values[_s10])) - ((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((Math.abs((ctx.values[_s12])))) > ((ctx.values[_s11]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s12])))))) : (((((((Math.abs((ctx.values[_s13])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s12])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s13])) + ((((ctx.values[_s14])) * ((ctx.values[_s11])))))) - ((ctx.values[_s12])))) - ((((((ctx.values[_s13])) * (0.055f))) * (((((Math.abs((ctx.values[_s12])))) < ((ctx.values[_s11]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((0.001f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((1.25f) * ((ctx.values[_s12])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s8])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s7])))) * ((ctx.values[_s16]))), 0.5f))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((0.5f) * ((((ctx.values[_s17])) - ((ctx.values[_s18]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((Math.abs((ctx.values[_s19])))) > ((ctx.values[_s18]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s19])))))) : (((((((Math.abs((ctx.values[_s20])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s19])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s20])) + ((((ctx.values[_s21])) * ((ctx.values[_s18])))))) - ((ctx.values[_s19])))) - ((((((ctx.values[_s20])) * (0.055f))) * (((((Math.abs((ctx.values[_s19])))) < ((ctx.values[_s18]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + (((0.001f) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((1.25f) * ((ctx.values[_s19])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((1.1f) * ((ctx.values[_s12])))) + (((0.25f) * ((ctx.values[_s19])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((1.1f) * ((ctx.values[_s19])))) + (((0.25f) * ((ctx.values[_s12])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((0.3f) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.06f) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.25f) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((10.0f) + (((8.0f) * (((((0.6f) * (((float) Math.sin(((0.423f) * ((ctx.values[_s2])))))))) + (((0.4f) * (((float) Math.sin(((0.253f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((_t2 = ((ctx.values[_s28]))) != 0f ? (1.0f) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((0.5f) * ((EelRuntime.sgn((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((0.5f) * ((EelRuntime.sgn((ctx.values[_s19]))))))));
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
private int _s15;
private int _s16;
private int _s17;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("q5");
_s3 = ctx.slotFor("q4");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("q6");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("newx");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("newy");
_s12 = ctx.slotFor("newrad");
_s13 = ctx.slotFor("newzoom");
_s14 = ctx.slotFor("dx");
_s15 = ctx.slotFor("dy");
_s16 = ctx.slotFor("rad");
_s17 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) - ((ctx.values[_s2]))))))) + ((ctx.values[_s2])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s5])) * ((ctx.values[_s1])))) - ((ctx.values[_s6]))))))) + ((ctx.values[_s6])))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s8])) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s10])) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s9])) * ((ctx.values[_s9])))) + (((((0.5625f) * ((ctx.values[_s11])))) * ((ctx.values[_s11]))))))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.pow(((1.05f) + (((0.03f) * ((ctx.values[_s12]))))), ((float) Math.pow(((0.01f) + (((float) Math.sin((((ctx.values[_s12])) * ((ctx.values[_s12]))))))), (((((ctx.values[_s12])) * (2.0f))) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s9])) * ((ctx.values[_s13])))) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s11])) * ((ctx.values[_s13])))) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((2.0f) * ((ctx.values[_s12])))) * (((((0.5f) * (((0.5f) - ((ctx.values[_s16])))))) + (0.1f)))))));
}
}
}
