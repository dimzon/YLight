package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen060 {
private AvsGen060() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F1.0.0|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F1.0.0|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F1.0.0|3", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F2|0", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F2|1", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F2|2", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - ...hidden track....avs|F2|3", new P6());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("pi");
_s4 = ctx.slotFor("c");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((1.0f) - ((Math.abs((((((ctx.values[_s0])) * (2.0f))) - (1.0f))))))) + (((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s3])))) * (20.0f))))) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s4]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 500.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P3 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("xi");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("sy");
_s5 = ctx.slotFor("yi");
_s6 = ctx.slotFor("cz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("g1");
_s9 = ctx.slotFor("d");
_s10 = ctx.slotFor("r");
_s11 = ctx.slotFor("xm");
_s12 = ctx.slotFor("ym");
_s13 = ctx.slotFor("d1");
_s14 = ctx.slotFor("xm1");
_s15 = ctx.slotFor("ym1");
_s16 = ctx.slotFor("d2");
_s17 = ctx.slotFor("xm2");
_s18 = ctx.slotFor("ym2");
_s19 = ctx.slotFor("d3");
_s20 = ctx.slotFor("r1");
_s21 = ctx.slotFor("r2");
_s22 = ctx.slotFor("r3");
_s23 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s2])) * ((ctx.values[_s6])))) - ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * ((ctx.values[_s7])))) + ((((ctx.values[_s5])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin(((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s3])) * ((ctx.values[_s3]))))))))) + ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) + ((ctx.values[_s11])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) + ((ctx.values[_s12])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) + ((ctx.values[_s14])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) + ((ctx.values[_s15])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) + ((ctx.values[_s17])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) + ((ctx.values[_s18])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.atan2((((ctx.values[_s0])) + ((ctx.values[_s11]))), (((ctx.values[_s3])) + ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.atan2((((ctx.values[_s0])) + ((ctx.values[_s14]))), (((ctx.values[_s3])) + ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.atan2((((ctx.values[_s0])) + ((ctx.values[_s17]))), (((ctx.values[_s3])) + ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((_t0 = ((ctx.values[_s13]))) != 0f ? ((ctx.values[_s9])) / _t0 : 0f)) + (((_t1 = ((ctx.values[_s16]))) != 0f ? ((ctx.values[_s9])) / _t1 : 0f)))) + (((_t2 = ((ctx.values[_s19]))) != 0f ? ((ctx.values[_s9])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((ctx.values[_s10])) + ((ctx.values[_s20])))) + ((ctx.values[_s21])))) + ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((ctx.values[_s10])))) * ((ctx.values[_s9])))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos((ctx.values[_s10])))) * ((ctx.values[_s9])))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((((Math.min((((ctx.values[_s13])) * (2.0f)), 1.0f))) * ((Math.min((((ctx.values[_s16])) * (2.0f)), 1.0f))))) * ((Math.min((((ctx.values[_s19])) * (2.0f)), 1.0f)))))));
}
}
public static final class P4 implements Eel.Program {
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
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("x1r");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("y1r");
_s4 = ctx.slotFor("xm");
_s5 = ctx.slotFor("ym");
_s6 = ctx.slotFor("rm");
_s7 = ctx.slotFor("dm");
_s8 = ctx.slotFor("pi");
_s9 = ctx.slotFor("rm1");
_s10 = ctx.slotFor("xm1");
_s11 = ctx.slotFor("ym1");
_s12 = ctx.slotFor("rm2");
_s13 = ctx.slotFor("xm2");
_s14 = ctx.slotFor("ym2");
_s15 = ctx.slotFor("rx");
_s16 = ctx.slotFor("rxo");
_s17 = ctx.slotFor("s");
_s18 = ctx.slotFor("ry");
_s19 = ctx.slotFor("ryo");
_s20 = ctx.slotFor("rz");
_s21 = ctx.slotFor("rzo");
_s22 = ctx.slotFor("rzo2");
_s23 = ctx.slotFor("cx");
_s24 = ctx.slotFor("sy");
_s25 = ctx.slotFor("cz");
_s26 = ctx.slotFor("sz");
_s27 = ctx.slotFor("g1");
_s28 = ctx.slotFor("g1r");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.atan2((ctx.values[_s4]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) + (((_t0 = (3.0f)) != 0f ? ((((ctx.values[_s8])) * (2.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin((ctx.values[_s9])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.cos((ctx.values[_s9])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s6])) + (((_t1 = (3.0f)) != 0f ? ((((ctx.values[_s8])) * (4.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.sin((ctx.values[_s12])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.cos((ctx.values[_s12])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((ctx.values[_s17])) * ((((ctx.values[_s16])) * (0.9f))))) + (((((1.0f) - ((ctx.values[_s17])))) * ((ctx.values[_s16]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((1.0f) - ((ctx.values[_s17])))) * ((((ctx.values[_s19])) * (0.9f))))) + ((((ctx.values[_s17])) * ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s20])) + ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s21])) * (0.9f))) + ((((ctx.values[_s22])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.cos((ctx.values[_s15])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((float) Math.cos((ctx.values[_s18])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", ((float) Math.cos((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((float) Math.sin((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", (((ctx.values[_s27])) + ((ctx.values[_s28]))))));
}
}
public static final class P5 implements Eel.Program {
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
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("x1r");
_s2 = ctx.slotFor("y1r");
_s3 = ctx.slotFor("rxo");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rzo2");
_s6 = ctx.slotFor("g1r");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((1.0f) - ((ctx.values[_s0])))) * (((_t2 = (10.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) / _t2 : 0f)))) + ((((ctx.values[_s0])) * (((_t3 = (6.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.8f, 0.0f))) / _t3 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((1.0f) - ((ctx.values[_s0])))) * (((_t4 = (6.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.05f, 0.0f))) / _t4 : 0f)))) + ((((ctx.values[_s0])) * (((_t5 = (10.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.0f))) / _t5 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t6 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f)) - (0.05f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
}
