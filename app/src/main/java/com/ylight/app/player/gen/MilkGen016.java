package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen016 {
private MilkGen016() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Songflower (Hybrid Plant).milk|M|init", new P0());
m.put("Aderrasi - Songflower (Hybrid Plant).milk|M|frame", new P1());
m.put("Aderrasi - Songflower (Hybrid Plant).milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("leafset");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("pfthresh");
_s7 = ctx.slotFor("pfdx_r");
_s8 = ctx.slotFor("pfdy_r");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("q3");
_s12 = ctx.slotFor("ob_r");
_s13 = ctx.slotFor("ob_g");
_s14 = ctx.slotFor("ob_b");
_s15 = ctx.slotFor("echo_zoom");
_s16 = ctx.slotFor("echo_orient");
_s17 = ctx.slotFor("dx");
_s18 = ctx.slotFor("dy");
_s19 = ctx.slotFor("ocog");
_s20 = ctx.slotFor("bass");
_s21 = ctx.slotFor("cog");
_s22 = ctx.slotFor("q4");
_s23 = ctx.slotFor("orcog");
_s24 = ctx.slotFor("rcog");
_s25 = ctx.slotFor("q5");
_s26 = ctx.slotFor("ib_r");
_s27 = ctx.slotFor("ib_g");
_s28 = ctx.slotFor("ib_b");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.6f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((4.1f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(1.0f))) + (((((((1.0f) - ((ctx.values[_s1])))) + (1.0f))) - ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)) * (3.0f))) + (((((1.0f) - (((((ctx.values[_s5])) > ((ctx.values[_s6]))) ? 1f : 0f)))) * ((((((((ctx.values[_s6])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((((ctx.values[_s6])) == (3.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s0])))))))) + (((((1.0f) - (((((ctx.values[_s6])) == (3.0f)) ? 1f : 0f)))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((((ctx.values[_s6])) == (3.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s0])))))))) + (((((1.0f) - (((((ctx.values[_s6])) == (3.0f)) ? 1f : 0f)))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) - ((((Math.abs((ctx.values[_s9])))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((1.0f) - ((((Math.abs((ctx.values[_s10])))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((1.0f) - ((((Math.abs((ctx.values[_s11])))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) - ((Math.min((Math.max(0.75f, ((50.0f) * ((ctx.values[_s7]))))), 1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((16.0f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((12.1f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((12.1f) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s19])) + (((0.005f) * ((((((((ctx.values[_s20])) + ((ctx.values[_s5])))) + ((((ctx.values[_s20])) * ((ctx.values[_s5])))))) - (2.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s21])) < (30000.0f)) ? 1f : 0f)) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s21]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s23])) + (((0.5f) * ((((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s24])) < (20000.0f)) ? 1f : 0f)) * ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s24]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((1.0f) - ((((Math.abs((ctx.values[_s9])))) * (((float) Math.sin((ctx.values[_s22]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", ((0.75f) * (((float) Math.cos((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((1.0f) - ((((Math.abs((ctx.values[_s11])))) * (((float) Math.cos((ctx.values[_s25]))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("tg1");
_s6 = ctx.slotFor("tg2");
_s7 = ctx.slotFor("tg3");
_s8 = ctx.slotFor("ladder");
_s9 = ctx.slotFor("leaf");
_s10 = ctx.slotFor("leafset");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("rad");
_s13 = ctx.slotFor("ang");
_s14 = ctx.slotFor("q4");
_s15 = ctx.slotFor("rot");
_s16 = ctx.slotFor("sx");
_s17 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((4.0f) * ((ctx.values[_s4])))) * (((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f)))) + (((((4.0f) * ((ctx.values[_s3])))) * (((((ctx.values[_s5])) < (0.5f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.abs(((float) Math.sin(((1.0f) * ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((5.0f) * (((((ctx.values[_s8])) < (0.2f)) ? 1f : 0f)))) + (((((8.0f) * (((((ctx.values[_s8])) > (0.2f)) ? 1f : 0f)))) * (((((ctx.values[_s8])) < (0.4f)) ? 1f : 0f)))))) + (((((12.0f) * (((((ctx.values[_s8])) > (0.4f)) ? 1f : 0f)))) * (((((ctx.values[_s8])) < (0.6f)) ? 1f : 0f)))))) + (((((18.0f) * (((((ctx.values[_s8])) > (0.6f)) ? 1f : 0f)))) * (((((ctx.values[_s8])) < (0.8f)) ? 1f : 0f)))))) + (((24.0f) * (((((ctx.values[_s8])) > (0.8f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s9])) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((0.05f) * (((0.75f) - (((float) Math.sin((((ctx.values[_s10])) * (5.0f))))))))) * (((1.0f) - ((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - ((Math.abs(((0.05f) * (((0.75f) - (((float) Math.cos(((4.0f) * ((ctx.values[_s13]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((((((((ctx.values[_s7])) * (((float) Math.tan(((4.0f) * ((ctx.values[_s14])))))))) * (((((ctx.values[_s11])) < (0.22f)) ? 1f : 0f)))) * (((((ctx.values[_s11])) > ((-(0.22f)))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((0.0095f) * (((((((float) Math.sin(((10.0f) * ((ctx.values[_s13])))))) + (((((float) Math.sin(((float) Math.sin((((((((ctx.values[_s2])) * (2.0f))) * (((float) Math.sin((ctx.values[_s2])))))) * ((ctx.values[_s12])))))))) * (0.3f))))) - (((((float) Math.cos((ctx.values[_s12])))) * (0.1f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + (((((0.08f) * ((Math.abs(((0.746f) - ((ctx.values[_s12])))))))) * (((float) Math.sin(((((2.2f) * (((0.5f) - ((ctx.values[_s12])))))) + (((5.7f) * (((float) Math.sin(((0.1f) * ((ctx.values[_s2]))))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s12])))))) * (((float) Math.sin(((0.733f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) < (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((((((0.01f) * (((((0.99f) * (1.0f))) - ((ctx.values[_s12])))))) * (((float) Math.cos(((0.953f) * ((ctx.values[_s2])))))))) * ((((((float) Math.sin((ctx.values[_s2])))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - (((((0.015f) * (((((0.5f) * ((Math.abs(3.0f))))) - ((ctx.values[_s12])))))) * (((((ctx.values[_s12])) < (1.5f)) ? 1f : 0f))))))));
}
}
}
