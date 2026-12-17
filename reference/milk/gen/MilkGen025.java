package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen025 {
private MilkGen025() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Che - Escape.milk|M|frame", new P0());
m.put("Che - Escape.milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("le");
_s4 = ctx.slotFor("th");
_s5 = ctx.slotFor("pulse");
_s6 = ctx.slotFor("pulsefreq");
_s7 = ctx.slotFor("time");
_s8 = ctx.slotFor("lastpulse");
_s9 = ctx.slotFor("beatfreq");
_s10 = ctx.slotFor("lastbeat");
_s11 = ctx.slotFor("bt");
_s12 = ctx.slotFor("hccp");
_s13 = ctx.slotFor("btblock");
_s14 = ctx.slotFor("beat");
_s15 = ctx.slotFor("fps");
_s16 = ctx.slotFor("q8");
_s17 = ctx.slotFor("ccl");
_s18 = ctx.slotFor("minorccl");
_s19 = ctx.slotFor("q7");
_s20 = ctx.slotFor("q6");
_s21 = ctx.slotFor("ob_size");
_s22 = ctx.slotFor("ib_a");
_s23 = ctx.slotFor("wave_r");
_s24 = ctx.slotFor("wave_g");
_s25 = ctx.slotFor("wave_b");
_s26 = ctx.slotFor("ib_r");
_s27 = ctx.slotFor("ib_g");
_s28 = ctx.slotFor("ib_b");
_s29 = ctx.slotFor("echo_alpha");
_s30 = ctx.slotFor("echo_zoom");
_s31 = ctx.slotFor("echo_orient");
_s32 = ctx.slotFor("mvrot");
_s33 = ctx.slotFor("mv_r");
_s34 = ctx.slotFor("mv_g");
_s35 = ctx.slotFor("mv_b");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((1.4f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s1])))))) + (((0.5f) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s5])) != 0f ? (((((0.8f) * ((ctx.values[_s6])))) + (((0.2f) * ((((ctx.values[_s7])) - ((ctx.values[_s8])))))))) : ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s5])) != 0f ? ((ctx.values[_s7])) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t0 = (((((0.5f) * ((ctx.values[_s9])))) + (((0.5f) * ((ctx.values[_s6]))))))) != 0f ? ((((ctx.values[_s7])) - ((ctx.values[_s10])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((_t1 = ((((ctx.values[_s11])) + (0.2f)))) != 0f ? (0.03f) / _t1 : 0f)) + (((0.5f) * (((((EelRuntime.nz(((((ctx.values[_s11])) > (0.8f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s11])) < (1.2f)) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (((((float) Math.pow(((float) Math.sin((((((ctx.values[_s11])) - (1.0f))) * (7.854f)))), 4.0f))) - (1.0f))) : (0.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((EelRuntime.nz(((((ctx.values[_s3])) > ((((ctx.values[_s4])) + ((ctx.values[_s12]))))) ? 1f : 0f)) && EelRuntime.nz((ctx.values[_s13]))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((1.0f) - (((((ctx.values[_s3])) > ((((ctx.values[_s4])) + ((ctx.values[_s12]))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s14])) != 0f ? ((ctx.values[_s7])) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (2.0f) : ((((ctx.values[_s14])) != 0f ? (((((0.8f) * ((ctx.values[_s9])))) + (((0.2f) * ((((ctx.values[_s7])) - ((ctx.values[_s10])))))))) : ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) > ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s3])) + (((_t2 = ((((ctx.values[_s3])) + (10.0f)))) != 0f ? (114.0f) / _t2 : 0f)))) - (7.407f))) : ((((((ctx.values[_s4])) + (((_t3 = ((((ctx.values[_s4])) - (12.0f)))) != 0f ? ((((ctx.values[_s4])) * (0.07f))) / _t3 : 0f)))) + (((((((((ctx.values[_s4])) < (2.7f)) ? 1f : 0f)) * (0.1f))) * (((2.7f) - ((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > (6.0f)) ? 1f : 0f)) != 0f ? (6.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t4 = ((ctx.values[_s15]))) != 0f ? (30.0f) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s3])) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s17])) + (((2.0E-4f) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((3.7f) * ((ctx.values[_s17])))) + (((0.01f) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.3f) + (((0.3f) * (((float) Math.sin(((((16.0f) * ((ctx.values[_s17])))) + (((0.007f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.5f) + (((0.4f) * (((float) Math.sin(((((0.01f) * ((ctx.values[_s18])))) + ((ctx.values[_s17]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((0.7f) + (((0.3f) * (((float) Math.sin(((((0.04f) * ((ctx.values[_s17])))) + (((0.01f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((0.7f) + (((0.3f) * (((float) Math.sin(((((0.02f) * ((ctx.values[_s17])))) + (((0.012f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((0.3f) + (((0.3f) * (((float) Math.sin(((((36.0f) * ((ctx.values[_s17])))) + (((0.013f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.25f) + (((0.25f) * (((float) Math.sin(((((72.0f) * ((ctx.values[_s17])))) + (((0.016f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.25f) + (((0.25f) * (((float) Math.sin(((((48.0f) * ((ctx.values[_s17])))) + (((0.021f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((0.5f) + (((0.3f) * (((float) Math.sin(((86.0f) * ((ctx.values[_s17])))))))))) + (((0.2f) * (((0.028f) * ((ctx.values[_s18]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.5f) + (((0.5f) * (((float) Math.cos(((((68.0f) * ((ctx.values[_s17])))) + (((0.0041f) * ((ctx.values[_s18]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", ((float) Math.exp(((float) Math.sin(((((13.7f) * ((ctx.values[_s17])))) + (((0.017f) * ((ctx.values[_s18]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((_t5 = (4.0f)) != 0f ? ((ctx.values[_s17])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", ((_t6 = (6.0f)) != 0f ? ((ctx.values[_s17])) % _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((((((ctx.values[_s32])) > (2.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s32])) > (4.0f)) ? 1f : 0f)) != 0f ? (0.039f) : (((((((ctx.values[_s32])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.137f) : (0.835f))))) : (((((((ctx.values[_s32])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.651f) : (((((((ctx.values[_s32])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.773f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((ctx.values[_s32])) > (2.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s32])) > (4.0f)) ? 1f : 0f)) != 0f ? (0.267f) : (((((((ctx.values[_s32])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.886f) : (0.176f))))) : (((((((ctx.values[_s32])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.804f) : (((((((ctx.values[_s32])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.38f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((((((ctx.values[_s32])) > (2.0f)) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s32])) > (4.0f)) ? 1f : 0f)) != 0f ? (0.694f) : (((((((ctx.values[_s32])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.776f) : (0.851f))))) : (((((((ctx.values[_s32])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.114f) : (((((((ctx.values[_s32])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.145f)))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q7");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("zone");
_s4 = ctx.slotFor("q8");
_s5 = ctx.slotFor("q6");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("zoomexp");
_s8 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((float) Math.sin(((((((((float) Math.sin(((49.0f) * ((ctx.values[_s0])))))) * (14.0f))) * ((ctx.values[_s1])))) - (((((((float) Math.sin(((36.0f) * ((ctx.values[_s0])))))) * (14.0f))) * ((ctx.values[_s2])))))))) < ((-(0.2f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((1.0f) + (((((0.33f) * ((ctx.values[_s4])))) * ((((ctx.values[_s3])) != 0f ? ((((-(0.5f))) + (((0.1f) * (((float) Math.sin(((1.08f) * ((ctx.values[_s5])))))))))) : (((0.5f) + (((0.1f) * (((float) Math.sin(((0.96f) * ((ctx.values[_s5]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.exp(((float) Math.sin((((ctx.values[_s3])) != 0f ? ((ctx.values[_s5])) : ((-((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s4])) * (0.03f))) * (((float) Math.sin((((((ctx.values[_s5])) + ((ctx.values[_s0])))) + ((((ctx.values[_s0])) * ((ctx.values[_s3]))))))))))));
}
}
}
