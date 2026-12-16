package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen058 {
private AvsGen058() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.2|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.2|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.2|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.2|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.3|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.3|1", new P5());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.3|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F1.3|3", new P7());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F2|0", new P8());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F2|1", new P9());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F2|2", new P10());
m.put("Winamp 5 Picks/UnConeD - Cartoon Trip.avs|F2|3", new P11());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("bo");
_s3 = ctx.slotFor("d");
_s4 = ctx.slotFor("i");
_s5 = ctx.slotFor("fpi");
_s6 = ctx.slotFor("r");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("hu");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("green");
_s12 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) * (0.6f))) + (0.9f))) + (((((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s2])))))) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) + ((((ctx.values[_s4])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin(((((((float) Math.cos((ctx.values[_s6])))) * ((ctx.values[_s3])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin(((((((float) Math.sin((ctx.values[_s6])))) * ((ctx.values[_s3])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.sin((((ctx.values[_s9])) + ((ctx.values[_s4])))))) * (0.3f))) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((((ctx.values[_s9])) + (2.09f))) + ((ctx.values[_s4])))))) * (0.3f))) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((float) Math.sin((((((ctx.values[_s9])) + (4.09f))) + ((ctx.values[_s4])))))) * (0.3f))) + (0.3f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("hu");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.03f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bo");
_s1 = ctx.slotFor("hu");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bo");
_s2 = ctx.slotFor("fpi");
_s3 = ctx.slotFor("hu");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yy");
_s4 = ctx.slotFor("cx");
_s5 = ctx.slotFor("xo");
_s6 = ctx.slotFor("x1");
_s7 = ctx.slotFor("cy");
_s8 = ctx.slotFor("yo");
_s9 = ctx.slotFor("y1");
_s10 = ctx.slotFor("d1");
_s11 = ctx.slotFor("ct1");
_s12 = ctx.slotFor("st1");
_s13 = ctx.slotFor("x2");
_s14 = ctx.slotFor("y2");
_s15 = ctx.slotFor("d2");
_s16 = ctx.slotFor("ct");
_s17 = ctx.slotFor("x3");
_s18 = ctx.slotFor("st");
_s19 = ctx.slotFor("y3");
_s20 = ctx.slotFor("d3");
_s21 = ctx.slotFor("dd3");
_s22 = ctx.slotFor("rd");
_s23 = ctx.slotFor("r3");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) - ((ctx.values[_s4])))) - ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s2])) - ((ctx.values[_s7])))) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sqrt(Math.max(0f, (Math.max(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s6])))) + ((EelRuntime.sqr((ctx.values[_s9])))))))), 0.25f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s6])) + ((ctx.values[_s4])))) + ((ctx.values[_s5])))) + (((_t0 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s11])) * (0.1f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s7])))) + ((ctx.values[_s8])))) + (((_t1 = ((ctx.values[_s10]))) != 0f ? ((((ctx.values[_s12])) * (0.1f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s0])) - ((ctx.values[_s4])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s2])) - ((ctx.values[_s7])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sqrt(Math.max(0f, (Math.max(((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s13])))) + ((EelRuntime.sqr((ctx.values[_s14])))))))), 0.25f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s6])) + ((ctx.values[_s4])))) - ((ctx.values[_s5])))) - (((_t2 = ((ctx.values[_s15]))) != 0f ? ((((ctx.values[_s11])) * (0.1f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s7])))) - ((ctx.values[_s8])))) - (((_t3 = ((ctx.values[_s15]))) != 0f ? ((((ctx.values[_s12])) * (0.1f))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((((ctx.values[_s0])) - ((ctx.values[_s4])))) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s2])) - ((ctx.values[_s7])))) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s17])))) + ((EelRuntime.sqr((ctx.values[_s19])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sqrt(Math.max(0f, (Math.max((((ctx.values[_s21])) * (8.0f)), 0.4f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((float) Math.atan2((ctx.values[_s19]), (ctx.values[_s17])))) + (((((_t4 = ((ctx.values[_s20]))) != 0f ? (0.15f) / _t4 : 0f)) * ((ctx.values[_s22]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((float) Math.cos((ctx.values[_s23])))) * ((ctx.values[_s20])))) + ((ctx.values[_s4])))) - ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((((float) Math.sin((ctx.values[_s23])))) * ((ctx.values[_s20])))) + ((ctx.values[_s7])))) - ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((((ctx.values[_s6])) + ((ctx.values[_s13])))) + ((ctx.values[_s17])))) * (0.335f))) - (0.002f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s9])) + ((ctx.values[_s14])))) + ((ctx.values[_s19])))) * (0.335f)))));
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
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("tti");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("xo");
_s6 = ctx.slotFor("yo");
_s7 = ctx.slotFor("t1");
_s8 = ctx.slotFor("ct1");
_s9 = ctx.slotFor("st1");
_s10 = ctx.slotFor("ct");
_s11 = ctx.slotFor("st");
_s12 = ctx.slotFor("ti");
_s13 = ctx.slotFor("tii");
_s14 = ctx.slotFor("rd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.015f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((((ctx.values[_s0])) * (0.97f))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((ctx.values[_s0])) * (0.77f))))) * (((float) Math.cos((((ctx.values[_s0])) * (1.03f))))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((((((((float) Math.sin((((ctx.values[_s0])) * (0.71f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.453f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.391f))))))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.cos((ctx.values[_s4])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((ctx.values[_s4])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) - (0.012f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.cos((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s13])) * (0.3f))) + ((((ctx.values[_s12])) * (0.7f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.sqrt(Math.max(0f, (Math.abs(((float) Math.cos((ctx.values[_s0]))))))))) * ((EelRuntime.sgn(((float) Math.cos((ctx.values[_s0]))))))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("t1");
_s2 = ctx.slotFor("t2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 1000.0f))) / _t2 : 0f))));
}
}
public static final class P8 implements Eel.Program {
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xc");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yc");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("df");
_s7 = ctx.slotFor("ro");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s0])))) + ((EelRuntime.sqr((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s2]), (ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.cos((ctx.values[_s5])))) * ((ctx.values[_s4])))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((ctx.values[_s5])))) * ((ctx.values[_s4])))) + ((ctx.values[_s3]))))));
}
}
public static final class P9 implements Eel.Program {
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dti");
_s2 = ctx.slotFor("dt");
_s3 = ctx.slotFor("ro");
_s4 = ctx.slotFor("df");
_s5 = ctx.slotFor("xc");
_s6 = ctx.slotFor("yc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.05f))) - ((((ctx.values[_s1])) * (0.38f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((float) Math.sin((((ctx.values[_s2])) + (((float) Math.cos((ctx.values[_s0])))))))) * (((float) Math.cos((((((ctx.values[_s2])) * (0.317f))) + ((ctx.values[_s3])))))))) * (0.2f))) + (0.45f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (0.015f))) + ((((ctx.values[_s1])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((((((((float) Math.sin((((ctx.values[_s0])) * (0.71f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.453f))))))) * (((float) Math.sin(((float) Math.cos((((ctx.values[_s0])) * (0.391f))))))))) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.cos((ctx.values[_s3])))) * (0.5f))) * (((1.0f) - ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.5f))) * (((1.0f) - ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.3f) * 0.5f)) * (4.0f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dt");
_s1 = ctx.slotFor("mvo");
_s2 = ctx.slotFor("t");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
