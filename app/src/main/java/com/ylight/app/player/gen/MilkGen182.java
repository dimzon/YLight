package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen182 {
private MilkGen182() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Krash & Rovastar - Cerebral Demons - Phat + Eo.S. Stars Remix.milk|M|init", new P0());
m.put("Krash & Rovastar - Cerebral Demons - Phat + Eo.S. Stars Remix.milk|M|frame", new P1());
m.put("Krash & Rovastar - Cerebral Demons - Phat + Eo.S. Stars Remix.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("flip");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
private int _s43;
private int _s44;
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
_s23 = ctx.slotFor("dx");
_s24 = ctx.slotFor("dx_residual");
_s25 = ctx.slotFor("dy");
_s26 = ctx.slotFor("dy_residual");
_s27 = ctx.slotFor("bass_thresh");
_s28 = ctx.slotFor("rot");
_s29 = ctx.slotFor("treb");
_s30 = ctx.slotFor("mtime");
_s31 = ctx.slotFor("fps");
_s32 = ctx.slotFor("q8");
_s33 = ctx.slotFor("q1");
_s34 = ctx.slotFor("q2");
_s35 = ctx.slotFor("ib_r");
_s36 = ctx.slotFor("ib_g");
_s37 = ctx.slotFor("ib_b");
_s38 = ctx.slotFor("q3");
_s39 = ctx.slotFor("q4");
_s40 = ctx.slotFor("q5");
_s41 = ctx.slotFor("q6");
_s42 = ctx.slotFor("monitor");
_s43 = ctx.slotFor("flip");
_s44 = ctx.slotFor("sx");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s2])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s2])) * (0.722f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s2])) * (1.931f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((0.2125f) * ((ctx.values[_s1])))) + (((0.7154f) * ((ctx.values[_s4])))))) + (((0.0721f) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s1]))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s23])) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((((((ctx.values[_s9])) > ((ctx.values[_s27]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s9])) > ((ctx.values[_s27]))) ? 1f : 0f)))) * ((((((((ctx.values[_s27])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((((ctx.values[_s27])) == (2.0f)) ? 1f : 0f)) * (0.003f))) * (((float) Math.sin((((ctx.values[_s2])) * (7.0f))))))) + (((((1.0f) - (((((ctx.values[_s27])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((((((ctx.values[_s27])) == (2.0f)) ? 1f : 0f)) * (0.001f))) * (((float) Math.sin((((ctx.values[_s2])) * (9.0f))))))) + (((((1.0f) - (((((ctx.values[_s27])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s26]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s5])) + ((ctx.values[_s6])))) + ((ctx.values[_s29])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s30])) + ((((((ctx.values[_s7])) * (0.01f))) * (((_t2 = ((ctx.values[_s31]))) != 0f ? (37.0f) / _t2 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s30]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((((float) Math.sin((ctx.values[_s30])))) * (((float) Math.sin((((ctx.values[_s30])) * (3.0f))))))) * (0.4f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((((float) Math.cos((((ctx.values[_s30])) * (1.3f))))) * (((float) Math.sin((((ctx.values[_s30])) * (5.4f))))))) * (0.4f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((float) Math.tan((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (Math.min(1.0f, (Math.max((ctx.values[_s35]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((float) Math.tan((((ctx.values[_s2])) + (2.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (Math.min(1.0f, (Math.max((ctx.values[_s36]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((float) Math.tan((((ctx.values[_s2])) + (4.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (Math.min(1.0f, (Math.max((ctx.values[_s37]), 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", ((10.0f) + (((8.0f) * (((((0.6f) * (((float) Math.sin(((0.223f) * ((ctx.values[_s2])))))))) + (((0.4f) * (((float) Math.sin(((0.153f) * ((ctx.values[_s2]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((_t3 = ((ctx.values[_s38]))) != 0f ? (1.0f) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", ((0.5f) * ((EelRuntime.sgn((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((0.5f) * ((EelRuntime.sgn((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s42, "=", (ctx.values[_s39]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (-((ctx.values[_s43]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s44, "=", (ctx.values[_s43]))));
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
_s18 = ctx.slotFor("time");
_s19 = ctx.slotFor("sy");
_s20 = ctx.slotFor("zoom");
}
float _t0;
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s17])) * (((float) Math.sin((ctx.values[_s18])))))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t0 = ((ctx.values[_s9]))) != 0f ? (1.2f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 1.1f)));
}
}
}
