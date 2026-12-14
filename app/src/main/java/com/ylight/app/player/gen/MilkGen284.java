package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen284 {
private MilkGen284() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar - Ritual Halostar.milk|M|frame", new P0());
m.put("Rovastar - Ritual Halostar.milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("bass_att");
_s2 = ctx.slotFor("treb_att");
_s3 = ctx.slotFor("state");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("wave_b");
_s6 = ctx.slotFor("wave_g");
_s7 = ctx.slotFor("wave_r");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("wave_mystery");
_s10 = ctx.slotFor("zoom");
_s11 = ctx.slotFor("bass");
_s12 = ctx.slotFor("treb");
_s13 = ctx.slotFor("le");
_s14 = ctx.slotFor("th");
_s15 = ctx.slotFor("pulse");
_s16 = ctx.slotFor("pulsefreq");
_s17 = ctx.slotFor("lastpulse");
_s18 = ctx.slotFor("beatfreq");
_s19 = ctx.slotFor("lastbeat");
_s20 = ctx.slotFor("bt");
_s21 = ctx.slotFor("hccp");
_s22 = ctx.slotFor("btblock");
_s23 = ctx.slotFor("beat");
_s24 = ctx.slotFor("fps");
_s25 = ctx.slotFor("q3");
_s26 = ctx.slotFor("ccl");
_s27 = ctx.slotFor("minorccl");
_s28 = ctx.slotFor("q4");
_s29 = ctx.slotFor("beatcounter");
_s30 = ctx.slotFor("beateven");
_s31 = ctx.slotFor("q5");
_s32 = ctx.slotFor("oldq8");
_s33 = ctx.slotFor("mid");
_s34 = ctx.slotFor("mid_att");
_s35 = ctx.slotFor("q8");
_s36 = ctx.slotFor("q9");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s1])) > (1.3f)) ? 1f : 0f)) != 0f ? (3.0f) : (((((((ctx.values[_s2])) > (1.3f)) ? 1f : 0f)) != 0f ? (2.0f) : (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (((0.2f) + (((0.2f) * (((float) Math.sin((ctx.values[_s4])))))))) : (((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (((0.9f) + (((0.1f) * (((float) Math.sin((ctx.values[_s4])))))))) : (((0.6f) + (((0.08f) * (((float) Math.sin((ctx.values[_s4]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.49f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (((0.7f) + (((0.1f) * (((float) Math.sin((((ctx.values[_s4])) * (0.888f))))))))) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((((1.0f) - ((ctx.values[_s10])))) * (10.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((1.4f) * ((ctx.values[_s1])))) + (((0.1f) * ((ctx.values[_s11])))))) + (((0.5f) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s16])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s15])) != 0f ? (((((0.8f) * ((ctx.values[_s16])))) + (((0.2f) * ((((ctx.values[_s4])) - ((ctx.values[_s17])))))))) : ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s15])) != 0f ? ((ctx.values[_s4])) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = (((((0.5f) * ((ctx.values[_s18])))) + (((0.5f) * ((ctx.values[_s16]))))))) != 0f ? ((((ctx.values[_s4])) - ((ctx.values[_s19])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((_t1 = ((((ctx.values[_s20])) + (0.2f)))) != 0f ? (0.03f) / _t1 : 0f)) + (((0.5f) * (((((EelRuntime.nz(((((ctx.values[_s20])) > (0.8f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s20])) < (1.2f)) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (((((float) Math.pow(((float) Math.sin((((((ctx.values[_s20])) - (1.0f))) * (7.854f)))), 4.0f))) - (1.0f))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((EelRuntime.nz(((((ctx.values[_s13])) > ((((ctx.values[_s14])) + ((ctx.values[_s21]))))) ? 1f : 0f)) && EelRuntime.nz((ctx.values[_s22]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((1.0f) - (((((ctx.values[_s13])) > ((((ctx.values[_s14])) + ((ctx.values[_s21]))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s23])) != 0f ? ((ctx.values[_s4])) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s23])) != 0f ? (((((0.8f) * ((ctx.values[_s18])))) + (((0.2f) * ((((ctx.values[_s4])) - ((ctx.values[_s19])))))))) : ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s13])) > ((ctx.values[_s14]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s13])) + (((_t2 = ((((ctx.values[_s13])) + (10.0f)))) != 0f ? (114.0f) / _t2 : 0f)))) - (7.407f))) : ((((((ctx.values[_s14])) + (((_t3 = ((((ctx.values[_s14])) - (12.0f)))) != 0f ? ((((ctx.values[_s14])) * (0.07f))) / _t3 : 0f)))) + (((((((((ctx.values[_s14])) < (2.7f)) ? 1f : 0f)) * (0.1f))) * (((2.7f) - ((ctx.values[_s14]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s14])) > (6.0f)) ? 1f : 0f)) != 0f ? (6.0f) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((_t4 = ((ctx.values[_s24]))) != 0f ? (30.0f) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + (((0.01f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", (((ctx.values[_s23])) != 0f ? ((((ctx.values[_s29])) + (1.0f))) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s29])) > (7.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s29])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (ctx.values[_s30]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", (((ctx.values[_s32])) + (((0.005f) * (((_t6 = ((ctx.values[_s24]))) != 0f ? (((float) Math.pow(((((((((((((1.2f) * ((ctx.values[_s11])))) + (((0.4f) * ((ctx.values[_s1])))))) + (((0.1f) * ((ctx.values[_s12])))))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s33])))))) + (((0.1f) * ((ctx.values[_s34]))))), 6.0f))) / _t6 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s35]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((0.0125f) * ((((ctx.values[_s35])) + ((ctx.values[_s4]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q5");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("grid");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("cy");
_s6 = ctx.slotFor("rad");
_s7 = ctx.slotFor("q8");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("rot");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("dy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t0 = (2.0f)) != 0f ? ((Math.abs((((((ctx.values[_s0])) * (18.0f))) + (((3.0f) * ((ctx.values[_s1])))))))) % _t0 : 0f)) + (((_t1 = (2.0f)) != 0f ? ((Math.abs((((((ctx.values[_s2])) * (18.0f))) + (((3.0f) * ((ctx.values[_s1])))))))) % _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) + (((0.5f) * (((((EelRuntime.nz((ctx.values[_s3]))) ? 0f : 1f)) != 0f ? (((((float) Math.cos((((((ctx.values[_s6])) * (10.0f))) * (((float) Math.sin((ctx.values[_s7])))))))) * (0.07f))) : (((((float) Math.cos((((((ctx.values[_s0])) * (10.0f))) * (((float) Math.sin((ctx.values[_s7])))))))) * (0.07f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.01f) * (((1.0f) - ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((0.4f) * ((ctx.values[_s3])))) * (((((0.008f) * (((float) Math.sin((((((((ctx.values[_s2])) * (2.0f))) - (1.0f))) * (48.0f))))))) + (((0.008f) * (((float) Math.sin((((((((ctx.values[_s2])) * (2.0f))) - (1.0f))) * (64.0f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((0.4f) * ((ctx.values[_s3])))) * (((((0.008f) * (((float) Math.cos((((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) * (64.0f))))))) + (((0.008f) * (((float) Math.cos((((((((ctx.values[_s0])) * (2.0f))) - (1.0f))) * (48.0f)))))))))))));
}
}
}
