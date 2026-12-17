package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen195 {
private MilkGen195() {}
public static void register(Map<String, Eel.Program> m) {
m.put("ORB - Blue Emotion.milk|M|init", new P0());
m.put("ORB - Blue Emotion.milk|M|frame", new P1());
m.put("ORB - Blue Emotion.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoomy");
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("basstime");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("bass_att");
_s4 = ctx.slotFor("mid");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("vol");
_s7 = ctx.slotFor("basssum");
_s8 = ctx.slotFor("time");
_s9 = ctx.slotFor("stickybit");
_s10 = ctx.slotFor("volAvg");
_s11 = ctx.slotFor("sample1");
_s12 = ctx.slotFor("volAvg2");
_s13 = ctx.slotFor("sample2");
_s14 = ctx.slotFor("bit2");
_s15 = ctx.slotFor("edge");
_s16 = ctx.slotFor("diff");
_s17 = ctx.slotFor("q3");
_s18 = ctx.slotFor("state");
_s19 = ctx.slotFor("q4");
_s20 = ctx.slotFor("difftime");
_s21 = ctx.slotFor("q2");
_s22 = ctx.slotFor("zoom_in");
_s23 = ctx.slotFor("q5");
_s24 = ctx.slotFor("tex_saw");
_s25 = ctx.slotFor("flag");
_s26 = ctx.slotFor("state_echo");
_s27 = ctx.slotFor("q8");
_s28 = ctx.slotFor("monitor");
_s29 = ctx.slotFor("lock");
_s30 = ctx.slotFor("prev_edge");
_s31 = ctx.slotFor("zoomy");
_s32 = ctx.slotFor("echo_zoom");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (450.0f)) ? 1f : 0f)) != 0f ? (450.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > (495.0f)) ? 1f : 0f)) != 0f ? (450.0f) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s3])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.pow((((((ctx.values[_s1])) + ((ctx.values[_s4])))) + ((ctx.values[_s5]))), 2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((ctx.values[_s6])) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((EelRuntime.nz(((((ctx.values[_s14])) == ((ctx.values[_s9]))) ? 1f : 0f))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) - ((((((ctx.values[_s10])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) - ((((((ctx.values[_s12])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - ((((((ctx.values[_s11])) * ((ctx.values[_s15])))) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) - ((((((ctx.values[_s13])) * ((ctx.values[_s15])))) * (((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (1.0f)) ? 1f : 0f)) != 0f ? (((_t1 = (((_t2 = ((ctx.values[_s13]))) != 0f ? ((ctx.values[_s12])) / _t2 : 0f))) != 0f ? ((ctx.values[_s7])) / _t1 : 0f)) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((ctx.values[_s9])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t3 = (((_t4 = ((ctx.values[_s11]))) != 0f ? ((ctx.values[_s10])) / _t4 : 0f))) != 0f ? ((ctx.values[_s7])) / _t3 : 0f)) : ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((_t5 = (2.0f)) != 0f ? ((ctx.values[_s8])) % _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s18])) > (5.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((((ctx.values[_s16])) > (3.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s18]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((((ctx.values[_s16])) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s20]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s20])) > (2000.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((ctx.values[_s22])) + (((((ctx.values[_s16])) > (4.0f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s22])) > (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s24])) - (((0.002f) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((((ctx.values[_s24])) < (0.1f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((ctx.values[_s24])) < (0.1f)) ? 1f : 0f)) != 0f ? (0.6f) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((ctx.values[_s26])) + ((ctx.values[_s25]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s29])) == (0.0f)) ? 1f : 0f)) != 0f ? (((EelRuntime.nz(((((ctx.values[_s25])) == ((ctx.values[_s30]))) ? 1f : 0f))) ? 0f : 1f)) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s26])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((ctx.values[_s26])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((((ctx.values[_s26])) == (2.0f)) ? 1f : 0f)) * (((((ctx.values[_s31])) < (0.3505f)) ? 1f : 0f)))) != 0f ? (0.0f) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((((ctx.values[_s26])) == (3.0f)) ? 1f : 0f)) * (((((ctx.values[_s31])) < (0.205f)) ? 1f : 0f)))) != 0f ? (0.0f) : ((ctx.values[_s29]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s31])) - ((((((ctx.values[_s31])) * (0.02f))) * ((ctx.values[_s29]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", ((((((((ctx.values[_s26])) == (4.0f)) ? 1f : 0f)) * (1.05f))) + (((((EelRuntime.nz(((((ctx.values[_s26])) == (4.0f)) ? 1f : 0f))) ? 0f : 1f)) * ((ctx.values[_s31]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (ctx.values[_s31]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s26])) > (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (ctx.values[_s25]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q5");
_s1 = ctx.slotFor("q3");
_s2 = ctx.slotFor("zoom");
_s3 = ctx.slotFor("saw_r");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("saw_g");
_s6 = ctx.slotFor("saw_b");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("decay_r");
_s10 = ctx.slotFor("decay_g");
_s11 = ctx.slotFor("decay_b");
_s12 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((1.0f) - (((((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) * (0.1f))) * ((ctx.values[_s1])))))) + (((((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) * (0.1f))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((1.0E-4f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((1.2E-4f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((1.1E-4f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) > (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((5.0f) - ((((((ctx.values[_s7])) * ((ctx.values[_s8])))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((5.0f) - ((((((ctx.values[_s8])) * ((ctx.values[_s7])))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((5.0f) - ((((((ctx.values[_s7])) * ((ctx.values[_s8])))) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
}
}
}
