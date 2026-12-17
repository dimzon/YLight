package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen247 {
private MilkGen247() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Krash - Cerebral Demons (Beat Pulse Mix).milk|M|init", new P0());
m.put("Rovastar & Krash - Cerebral Demons (Beat Pulse Mix).milk|M|frame", new P1());
m.put("Rovastar & Krash - Cerebral Demons (Beat Pulse Mix).milk|M|pixel", new P2());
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
_s24 = ctx.slotFor("rot");
_s25 = ctx.slotFor("mid_att");
_s26 = ctx.slotFor("volume");
_s27 = ctx.slotFor("beatrate");
_s28 = ctx.slotFor("lastbeat");
_s29 = ctx.slotFor("meanbass_att");
_s30 = ctx.slotFor("peakbass_att");
_s31 = ctx.slotFor("beat");
_s32 = ctx.slotFor("countertime");
_s33 = ctx.slotFor("counter");
_s34 = ctx.slotFor("oldq3");
_s35 = ctx.slotFor("q3");
_s36 = ctx.slotFor("monitor");
_s37 = ctx.slotFor("q2");
_s38 = ctx.slotFor("q1");
_s39 = ctx.slotFor("ib_r");
_s40 = ctx.slotFor("ib_b");
_s41 = ctx.slotFor("ib_g");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s2])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s2])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s2])) * (1.931f)))))))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.15f) * ((((((((ctx.values[_s10])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) + ((ctx.values[_s25]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((ctx.values[_s27])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s26])) < (0.01f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s27]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((ctx.values[_s28])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.1f) * ((((((ctx.values[_s29])) * (9.0f))) + ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s10])) > ((ctx.values[_s30]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s10])) : ((ctx.values[_s30]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((ctx.values[_s26])) > (0.8f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s30])) - ((ctx.values[_s10])))) < (((0.05f) * ((ctx.values[_s30]))))) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s28])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s27])) - (0.1f)))))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f))) : (0.0f))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (Math.max((((ctx.values[_s31])) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s28])))) < (((2.0f) * ((ctx.values[_s27]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s27])) * (9.0f))) + ((ctx.values[_s2])))) - ((ctx.values[_s28])))))) : ((ctx.values[_s27])))) : ((ctx.values[_s27]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((((((ctx.values[_s31])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s28])))) > (((2.0f) * ((ctx.values[_s27]))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s30])) * (0.95f))) : ((((ctx.values[_s30])) * (0.995f))))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s31])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s28]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s31])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s32]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", (((-(1.0f))) * (((float) Math.pow((Math.min((((((ctx.values[_s2])) - ((ctx.values[_s32])))) - (2.3f)), 0.0f)), 5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s34])) + (((0.002f) * ((ctx.values[_s33]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((0.25f) * (((float) Math.cos((ctx.values[_s35]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + (((0.25f) * (((float) Math.cos((ctx.values[_s35]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((1.1f) * ((ctx.values[_s13])))) + (((0.25f) * (((float) Math.sin((ctx.values[_s35])))))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((((((1.1f) * ((ctx.values[_s20])))) + (((0.25f) * (((float) Math.sin((ctx.values[_s35])))))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((0.5f) + (((0.3f) * (((float) Math.cos(((1.763f) * ((ctx.values[_s35])))))))))) + (((0.1f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((0.5f) + (((0.3f) * (((float) Math.cos(((1.132f) * ((ctx.values[_s35])))))))))) + (((0.1f) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((1.763f) * ((ctx.values[_s35])))))))))) + (((0.1f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((1.132f) * ((ctx.values[_s35])))))))))) + (((0.1f) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s35])) * (2.87f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((0.5f) + (((30.0f) * (((float) Math.pow((ctx.values[_s13]), 3.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((0.5f) + (((30.0f) * (((float) Math.pow((ctx.values[_s20]), 3.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (ctx.values[_s40]))));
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
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("q1");
_s5 = ctx.slotFor("newx");
_s6 = ctx.slotFor("q2");
_s7 = ctx.slotFor("newy");
_s8 = ctx.slotFor("newrad");
_s9 = ctx.slotFor("newzoom");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("rad");
_s13 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * (10.0f))) - (0.5f)))))) * (0.1f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s2])) * (10.0f))) - (0.5f)))))) * (0.1f))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s6])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s5])) * ((ctx.values[_s5])))) + (((((0.5625f) * ((ctx.values[_s7])))) * ((ctx.values[_s7]))))))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.pow(((1.05f) + (((0.03f) * ((ctx.values[_s8]))))), ((float) Math.pow(((0.01f) + (((float) Math.sin((((ctx.values[_s8])) * ((ctx.values[_s8]))))))), (((((ctx.values[_s8])) * (2.0f))) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * ((ctx.values[_s9])))) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s7])) * ((ctx.values[_s9])))) - ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((2.0f) * ((ctx.values[_s8])))) * (((((0.5f) * (((0.5f) - ((ctx.values[_s12])))))) + (0.1f)))))));
}
}
}
