package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen184 {
private MilkGen184() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Krash + Geiss + martin - War Machine (Stahl's ultimate Mash Mix).milk|M|frame", new P0());
m.put("Krash + Geiss + martin - War Machine (Stahl's ultimate Mash Mix).milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("wave_g");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("ob_r");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("att");
_s10 = ctx.slotFor("volume");
_s11 = ctx.slotFor("beatrate");
_s12 = ctx.slotFor("lastbeat");
_s13 = ctx.slotFor("meanbass_att");
_s14 = ctx.slotFor("peakbass_att");
_s15 = ctx.slotFor("beat");
_s16 = ctx.slotFor("beatcounter");
_s17 = ctx.slotFor("mode");
_s18 = ctx.slotFor("mode2");
_s19 = ctx.slotFor("mode3");
_s20 = ctx.slotFor("q1");
_s21 = ctx.slotFor("q2");
_s22 = ctx.slotFor("q3");
_s23 = ctx.slotFor("q4");
_s24 = ctx.slotFor("q5");
_s25 = ctx.slotFor("wave_x");
_s26 = ctx.slotFor("wave_y");
_s27 = ctx.slotFor("decay");
_s28 = ctx.slotFor("frame");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.45f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (0.701f))))))) + (((0.3f) * (((float) Math.cos((((ctx.values[_s2])) * (0.438f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (((0.4f) * (((((0.5f) * (((float) Math.sin((((ctx.values[_s2])) * (4.782f))))))) + (((0.5f) * (((float) Math.cos((((ctx.values[_s2])) * (0.522f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.4f) * (((float) Math.sin((((ctx.values[_s2])) * (1.731f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)) * ((((ctx.values[_s5])) - ((ctx.values[_s6])))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.3f) * ((((((ctx.values[_s6])) + ((ctx.values[_s8])))) + ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s11])) == (0.0f)) ? 1f : 0f)))) * (((((((ctx.values[_s10])) < (0.01f)) ? 1f : 0f)) + (((((1.0f) - (((((ctx.values[_s10])) < (0.01f)) ? 1f : 0f)))) * ((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + (((((((ctx.values[_s12])) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.1f) * ((((((ctx.values[_s13])) * (9.0f))) + ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.max((ctx.values[_s5]), (ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((ctx.values[_s10])) > (0.8f)) ? 1f : 0f)) * (((((((ctx.values[_s14])) - ((ctx.values[_s5])))) < (((0.05f) * ((ctx.values[_s14]))))) ? 1f : 0f)))) * (((((((ctx.values[_s2])) - ((ctx.values[_s12])))) > (((0.1f) + (((0.5f) * ((((ctx.values[_s11])) - (0.1f)))))))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((((ctx.values[_s15])) != 0f ? (((((((((ctx.values[_s2])) - ((ctx.values[_s12])))) < (((2.0f) * ((ctx.values[_s11]))))) ? 1f : 0f)) != 0f ? (((0.1f) * ((((((((ctx.values[_s11])) * (9.0f))) + ((ctx.values[_s2])))) - ((ctx.values[_s12])))))) : ((ctx.values[_s11])))) : ((ctx.values[_s11]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s15])) * ((ctx.values[_s5])))) + (((((((1.0f) - ((ctx.values[_s15])))) * ((ctx.values[_s14])))) * (((((((((((ctx.values[_s2])) - ((ctx.values[_s12])))) > (((2.0f) * ((ctx.values[_s11]))))) ? 1f : 0f)) * (0.95f))) + (((((1.0f) - (((((((ctx.values[_s2])) - ((ctx.values[_s12])))) > (((2.0f) * ((ctx.values[_s11]))))) ? 1f : 0f)))) * (0.995f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s15])) * ((ctx.values[_s2])))) + (((((1.0f) - ((ctx.values[_s15])))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (Math.max((ctx.values[_s14]), ((1.1f) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s15])) * ((((((_t0 = (2.0f)) != 0f ? ((ctx.values[_s16])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)))) != 0f ? (((1.0f) - ((ctx.values[_s17])))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s15])) != 0f ? (((_t1 = (8.0f)) != 0f ? ((((((ctx.values[_s18])) + ((EelRuntime.rand(ctx, 7.0f))))) + (1.0f))) % _t1 : 0f)) : ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s15])) != 0f ? (((_t2 = (8.0f)) != 0f ? ((((((ctx.values[_s19])) + ((EelRuntime.rand(ctx, 7.0f))))) + (1.0f))) % _t2 : 0f)) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((2.0f) * ((ctx.values[_s17])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s18])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t3 = ((ctx.values[_s21]))) != 0f ? (1.0f) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((ctx.values[_s19])) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((_t4 = ((ctx.values[_s23]))) != 0f ? (1.0f) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (((((EelRuntime.rand(ctx, (ctx.values[_s21])))) + (0.5f))) * ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", (((((EelRuntime.rand(ctx, (ctx.values[_s23])))) + (0.5f))) * ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) - (((0.1f) * ((((((_t5 = (50.0f)) != 0f ? ((ctx.values[_s28])) % _t5 : 0f)) == (0.0f)) ? 1f : 0f))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("q2");
_s2 = ctx.slotFor("q3");
_s3 = ctx.slotFor("cx");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("q4");
_s6 = ctx.slotFor("q5");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("q1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) - (0.5f)))))) + (0.5f))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s4])) * ((ctx.values[_s5])))) - (0.5f)))))) + (0.5f))) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (((float) Math.pow((-(1.0f)), ((((float) ((int) (0.0f) & (int) ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) - (0.5f)))))) + (((float) ((int) (0.0f) & (int) ((((((ctx.values[_s4])) * ((ctx.values[_s5])))) - (0.5f)))))))))))) * ((ctx.values[_s9]))))));
}
}
}
