package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen053 {
private MilkGen053() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Eo.S.+Phat Cool Bug v2 + (Krash's beat detection).milk|M|init", new P0());
m.put("Eo.S.+Phat Cool Bug v2 + (Krash's beat detection).milk|M|frame", new P1());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("vol");
_s5 = ctx.slotFor("time");
_s6 = ctx.slotFor("mv_r");
_s7 = ctx.slotFor("mv_g");
_s8 = ctx.slotFor("zoom");
_s9 = ctx.slotFor("musictime");
_s10 = ctx.slotFor("fps");
_s11 = ctx.slotFor("q4");
_s12 = ctx.slotFor("q5");
_s13 = ctx.slotFor("dx");
_s14 = ctx.slotFor("dy");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("monitor");
_s17 = ctx.slotFor("att");
_s18 = ctx.slotFor("volume");
_s19 = ctx.slotFor("beatrate");
_s20 = ctx.slotFor("lastbeat");
_s21 = ctx.slotFor("meanbass_att");
_s22 = ctx.slotFor("bass_att");
_s23 = ctx.slotFor("peakbass_att");
_s24 = ctx.slotFor("beat");
_s25 = ctx.slotFor("beatcounter");
_s26 = ctx.slotFor("mode");
_s27 = ctx.slotFor("flip");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.55f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s5])) * (1.324f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.4f) * (((float) Math.cos((((ctx.values[_s5])) * (1.371f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((((ctx.values[_s4])) * (((_t0 = ((ctx.values[_s10]))) != 0f ? (75.0f) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.02f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.01f))))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.sin((((ctx.values[_s9])) * (0.1f))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.cos((((ctx.values[_s9])) * (0.069f))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s15]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.3f) * ((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s17]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s18])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s18])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s19]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((((((ctx.values[_s20])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((0.1f) * ((((((ctx.values[_s21])) * (9.0f))) + ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.max((ctx.values[_s22]), (ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (Math.max((((ctx.values[_s24])) != 0f ? (((((((((ctx.values[_s5])) - ((ctx.values[_s20])))) < (((2.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s19])) * (9.0f))) + ((ctx.values[_s5])))) - ((ctx.values[_s20])))))) : ((ctx.values[_s19])))) : ((ctx.values[_s19]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((ctx.values[_s24])) * ((ctx.values[_s22])))) + (((((((1.0f) - ((ctx.values[_s24])))) * ((ctx.values[_s23])))) * (((((((((((ctx.values[_s5])) - ((ctx.values[_s20])))) > (((2.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s5])) - ((ctx.values[_s20])))) > (((2.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((ctx.values[_s24])) * ((ctx.values[_s5])))) + (((((1.0f) - ((ctx.values[_s24])))) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (Math.max((ctx.values[_s23]), ((1.1f) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((((ctx.values[_s18])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s23])) - ((ctx.values[_s22])))) < (((0.05f) * ((ctx.values[_s23]))))) ? 1f : 0f)))) * (((((((ctx.values[_s5])) - ((ctx.values[_s20])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s19])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((ctx.values[_s25])) + ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((ctx.values[_s24])) * ((((((_t1 = (2.0f)) != 0f ? ((ctx.values[_s25])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? (((1.0f) - ((ctx.values[_s26])))) : ((ctx.values[_s26]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((((2.0f) * ((ctx.values[_s26])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((((ctx.values[_s27])) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((_t2 = (4.0f)) != 0f ? ((-((ctx.values[_s5])))) / _t2 : 0f)) * ((ctx.values[_s27]))))));
}
}
}
