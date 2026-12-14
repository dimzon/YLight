package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen297 {
private MilkGen297() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & StudioMusic - Vertigyny (Geiss Shape Mod).milk|M|frame", new P0());
m.put("Rozzor & StudioMusic - Vertigyny (Geiss Shape Mod).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("slowtime");
_s1 = ctx.slotFor("beat");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("bass");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("vol_now");
_s8 = ctx.slotFor("frame");
_s9 = ctx.slotFor("vol_mean");
_s10 = ctx.slotFor("ib_r");
_s11 = ctx.slotFor("ib_g");
_s12 = ctx.slotFor("ib_b");
_s13 = ctx.slotFor("redneg");
_s14 = ctx.slotFor("greenneg");
_s15 = ctx.slotFor("blueneg");
_s16 = ctx.slotFor("ff");
_s17 = ctx.slotFor("wave_r");
_s18 = ctx.slotFor("wave_g");
_s19 = ctx.slotFor("wave_b");
_s20 = ctx.slotFor("rot");
_s21 = ctx.slotFor("zoom");
_s22 = ctx.slotFor("ob_r");
_s23 = ctx.slotFor("ob_g");
_s24 = ctx.slotFor("ob_b");
_s25 = ctx.slotFor("q1");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((0.4f) * ((ctx.values[_s3])))) + (((0.1f) * ((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((_t0 = (50.0f)) != 0f ? ((ctx.values[_s8])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s9])) - (((0.5f) * ((((ctx.values[_s9])) - ((ctx.values[_s7])))))))) : (((0.1f) * ((((((ctx.values[_s9])) * (9.0f))) + ((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s7])) > (((1.5f) * ((ctx.values[_s9]))))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.235f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.335f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.435f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s10])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s11])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s12])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((((ctx.values[_s13])) != 0f ? (((((EelRuntime.nz((ctx.values[_s14])) || EelRuntime.nz((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s10])))))) : ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((((ctx.values[_s14])) != 0f ? (((((((((ctx.values[_s14])) + ((ctx.values[_s15])))) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s11])))))) : ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((1.0f) - ((((ctx.values[_s15])) != 0f ? (((1.0f) + ((ctx.values[_s12])))) : ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t1 = (100.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((_t2 = (2.0f)) != 0f ? (((float) Math.sin(((_t3 = ((ctx.values[_s3]))) != 0f ? (((5.0f) * ((ctx.values[_s16])))) / _t3 : 0f)))) / _t2 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((_t4 = (2.0f)) != 0f ? (((float) Math.cos(((_t5 = ((ctx.values[_s6]))) != 0f ? ((ctx.values[_s16])) / _t5 : 0f)))) / _t4 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((_t6 = (2.0f)) != 0f ? (((float) Math.cos(((_t7 = ((ctx.values[_s5]))) != 0f ? (((3.0f) * ((ctx.values[_s16])))) / _t7 : 0f)))) / _t6 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + (((0.04f) * (((((0.6f) * (((float) Math.sin(((0.381f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.579f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (Math.max(0.97f, (Math.min(((0.15f) + (((0.7f) * ((ctx.values[_s4]))))), 1.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.sin((((ctx.values[_s1])) * (((float) Math.cos((((ctx.values[_s0])) * (0.735f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((float) Math.sin((((ctx.values[_s3])) * (((float) Math.cos((((ctx.values[_s0])) * (0.635f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((float) Math.sin((((ctx.values[_s3])) * (((float) Math.cos((((ctx.values[_s0])) * (0.535f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s22])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s23])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((ctx.values[_s24])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((1.0f) - ((((ctx.values[_s13])) != 0f ? (((((EelRuntime.nz((ctx.values[_s14])) || EelRuntime.nz((ctx.values[_s15]))) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s22])))))) : ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((1.0f) - ((((ctx.values[_s14])) != 0f ? (((((((((ctx.values[_s14])) + ((ctx.values[_s15])))) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((1.0f) + ((ctx.values[_s23])))))) : ((ctx.values[_s23]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((1.0f) - ((((ctx.values[_s15])) != 0f ? (((1.0f) + ((ctx.values[_s24])))) : ((ctx.values[_s24]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((float) Math.sin((ctx.values[_s0]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("q2");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("warp");
_s6 = ctx.slotFor("ang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) > (0.603f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((((ctx.values[_s1])) != 0f ? (0.0f) : (((((float) Math.sin((((ctx.values[_s3])) * (0.7243f))))) * (0.5f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((ctx.values[_s1])) != 0f ? (0.0f) : ((((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s3])) * (0.734f))))))) * (0.8f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((((((ctx.values[_s0])) > (0.2166f)) ? 1f : 0f)) != 0f ? (((float) Math.sin((((ctx.values[_s6])) * ((ctx.values[_s0])))))) : (0.0f)))))));
}
}
}
