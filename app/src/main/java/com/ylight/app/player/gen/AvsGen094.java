package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen094 {
private AvsGen094() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.2|0", new P4());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.2|1", new P5());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.2|2", new P6());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F1.2|3", new P7());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F2|0", new P8());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F2|1", new P9());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F2|2", new P10());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F2|3", new P11());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.1|0", new P12());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.1|1", new P13());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.1|2", new P14());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.1|3", new P15());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.3|0", new P16());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.3|1", new P17());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.3|2", new P18());
m.put("Winamp 5 Picks/UnConeD - Plankton.avs|F3.3|3", new P19());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sd1");
_s1 = ctx.slotFor("sd2");
_s2 = ctx.slotFor("ssd1");
_s3 = ctx.slotFor("sd3");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("th");
_s6 = ctx.slotFor("xx");
_s7 = ctx.slotFor("yy");
_s8 = ctx.slotFor("xf");
_s9 = ctx.slotFor("yf");
_s10 = ctx.slotFor("np");
_s11 = ctx.slotFor("lx");
_s12 = ctx.slotFor("x");
_s13 = ctx.slotFor("ly");
_s14 = ctx.slotFor("y");
_s15 = ctx.slotFor("ti");
_s16 = ctx.slotFor("red");
_s17 = ctx.slotFor("green");
_s18 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (65536.0f)) != 0f ? ((((((((ctx.values[_s0])) * (0.83f))) + ((((ctx.values[_s1])) * (2.29f))))) + (3491.0f))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (65536.0f)) != 0f ? ((((((((ctx.values[_s1])) * (0.89f))) + ((((ctx.values[_s3])) * (1.49f))))) + (4177.0f))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t2 = (65536.0f)) != 0f ? ((((((ctx.values[_s3])) * (1.79f))) + ((((ctx.values[_s0])) * (0.73f))))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((((((_t3 = (2.0f)) != 0f ? ((ctx.values[_s0])) % _t3 : 0f)) * (2.0f))) - (1.0f))) * (((((_t4 = (65536.0f)) != 0f ? ((ctx.values[_s3])) / _t4 : 0f)) + (1.0f))))) * ((ctx.values[_s4])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t5 = (32768.0f)) != 0f ? ((ctx.values[_s0])) / _t5 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t6 = (32768.0f)) != 0f ? ((ctx.values[_s1])) / _t6 : 0f)) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) + (((((float) Math.cos((ctx.values[_s5])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s7])) + (((((float) Math.sin((ctx.values[_s5])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((Math.abs((ctx.values[_s8])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s8])) + ((((EelRuntime.sgn((-((ctx.values[_s8])))))) * (2.0f))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((Math.abs((ctx.values[_s9])))) > (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s9])) + ((((EelRuntime.sgn((-((ctx.values[_s9])))))) * (2.0f))))) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s10])) != 0f ? ((ctx.values[_s11])) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s10])) != 0f ? ((ctx.values[_s13])) : ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s8])) - (((((((float) Math.sin((ctx.values[_s5])))) * ((((ctx.values[_s15])) + (0.07f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s9])) + (((((((float) Math.cos((ctx.values[_s5])))) * ((((ctx.values[_s15])) + (0.07f))))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((1.0f) - ((ctx.values[_s10]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("sd1");
_s3 = ctx.slotFor("sd2");
_s4 = ctx.slotFor("sd3");
_s5 = ctx.slotFor("np");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.85f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) - (0.01f))) + ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1247.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 9941.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 6421.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.5f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("mx");
_s2 = ctx.slotFor("ms");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("my");
_s5 = ctx.slotFor("xx");
_s6 = ctx.slotFor("yy");
_s7 = ctx.slotFor("t1");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("tpi");
_s10 = ctx.slotFor("xo");
_s11 = ctx.slotFor("df1");
_s12 = ctx.slotFor("d");
_s13 = ctx.slotFor("t2");
_s14 = ctx.slotFor("yo");
_s15 = ctx.slotFor("df2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))) + ((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * ((ctx.values[_s2])))) + ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (((1.0f) - ((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((((float) Math.sin((((((((ctx.values[_s6])) * (4.0f))) + (((float) Math.cos((((((ctx.values[_s5])) + ((((ctx.values[_s6])) * (7.0f))))) + ((ctx.values[_s7])))))))) + (1.0f))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s8])) + ((ctx.values[_s5])))))))))) * ((ctx.values[_s9])))) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((float) Math.cos((((((((((((((ctx.values[_s5])) * (3.0f))) + ((ctx.values[_s12])))) + ((((ctx.values[_s8])) * (0.9f))))) + ((ctx.values[_s13])))) + (((float) Math.sin((((((ctx.values[_s5])) - ((ctx.values[_s6])))) - ((((ctx.values[_s7])) * (0.71f))))))))) - (1.0f))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s12])) - ((ctx.values[_s6])))))))))) * ((ctx.values[_s9])))) - ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s5])) + (((((((float) Math.sin((((((ctx.values[_s5])) * (16.0f))) + ((ctx.values[_s11])))))) + (1.0f))) * (0.03f))))) + (((0.01f) * (((((((((float) Math.sin((ctx.values[_s13])))) * (0.5f))) + (0.5f))) + (0.02f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s6])) + (((((float) Math.sin((((((ctx.values[_s6])) * (16.0f))) + ((ctx.values[_s15])))))) * (0.005f))))) + (((0.01f) * (((float) Math.sin((ctx.values[_s7]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s2])))) + ((((ctx.values[_s3])) * (((1.0f) - ((ctx.values[_s2])))))))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s3])) * ((ctx.values[_s2])))) + ((((ctx.values[_s0])) * (((1.0f) - ((ctx.values[_s2])))))))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s6]))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("t2");
_s2 = ctx.slotFor("xo");
_s3 = ctx.slotFor("yo");
_s4 = ctx.slotFor("tpi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - (0.0613f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (0.09f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (0.09f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s2])) + ((ctx.values[_s4])))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + ((ctx.values[_s4])))) : ((ctx.values[_s3]))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("t2");
_s2 = ctx.slotFor("mx");
_s3 = ctx.slotFor("my");
_s4 = ctx.slotFor("ms");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((_t1 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.rand(ctx, 2.0f)))));
}
}
public static final class P7 implements Eel.Program {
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
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("t2");
_s2 = ctx.slotFor("tpi");
_s3 = ctx.slotFor("xo");
_s4 = ctx.slotFor("yo");
_s5 = ctx.slotFor("mx");
_s6 = ctx.slotFor("my");
_s7 = ctx.slotFor("ms");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("cr");
_s5 = ctx.slotFor("sr");
_s6 = ctx.slotFor("xx");
_s7 = ctx.slotFor("yy");
_s8 = ctx.slotFor("xm");
_s9 = ctx.slotFor("ym");
_s10 = ctx.slotFor("xp");
_s11 = ctx.slotFor("yp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((((((((ctx.values[_s0])) * (0.56f))) - (((float) Math.sin((((ctx.values[_s0])) * (0.57f))))))) * (13.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((-(((float) Math.sin((ctx.values[_s1])))))) * ((ctx.values[_s0])))) * (1.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos((ctx.values[_s1])))) * ((ctx.values[_s0])))) * (1.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s4])))) - ((((ctx.values[_s3])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s2])) * ((ctx.values[_s5])))) + ((((ctx.values[_s3])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s6])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s7])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.pow((Math.abs((ctx.values[_s2]))), (((ctx.values[_s10])) - ((((ctx.values[_s3])) * (0.1f))))))) * ((EelRuntime.sgn((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.pow((Math.abs((ctx.values[_s3]))), (((ctx.values[_s11])) - ((((ctx.values[_s2])) * (0.1f))))))) * ((EelRuntime.sgn((ctx.values[_s3]))))))));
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
private int _s7;
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("xo");
_s3 = ctx.slotFor("yt");
_s4 = ctx.slotFor("yo");
_s5 = ctx.slotFor("rt");
_s6 = ctx.slotFor("ro");
_s7 = ctx.slotFor("xm");
_s8 = ctx.slotFor("ym");
_s9 = ctx.slotFor("xp");
_s10 = ctx.slotFor("yp");
_s11 = ctx.slotFor("cr");
_s12 = ctx.slotFor("sr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.sin((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s0])))))) * (0.1f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.sin((((((ctx.values[_s3])) - ((ctx.values[_s5])))) + ((((ctx.values[_s0])) * (0.71f))))))) * (0.1f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ro");
_s1 = ctx.slotFor("xo");
_s2 = ctx.slotFor("yo");
_s3 = ctx.slotFor("bc");
_s4 = ctx.slotFor("xt");
_s5 = ctx.slotFor("yt");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((_t0 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (1.0f))) * (0.06f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (1.0f))) * (0.06f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t2 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) - (1.0f))) * (0.06f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (4.0f)) != 0f ? ((((ctx.values[_s3])) + (1.0f))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) != 0f ? ((ctx.values[_s4])) : ((((ctx.values[_s4])) + (((_t4 = (20.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) != 0f ? ((ctx.values[_s5])) : ((((ctx.values[_s5])) + (((_t5 = (20.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t5 : 0f))))))));
}
}
public static final class P11 implements Eel.Program {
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
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("yt");
_s2 = ctx.slotFor("xo");
_s3 = ctx.slotFor("yo");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("bc");
_s6 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.4f, 0.0f))) * (10.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.04f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
}
}
public static final class P12 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("rf");
_s6 = ctx.slotFor("ci");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("go");
_s9 = ctx.slotFor("gf");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bo");
_s12 = ctx.slotFor("bf");
_s13 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.2f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s5])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s9])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s11])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s12])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
}
}
public static final class P13 implements Eel.Program {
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("aa");
_s2 = ctx.slotFor("ro");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("go");
_s5 = ctx.slotFor("got");
_s6 = ctx.slotFor("bo");
_s7 = ctx.slotFor("bot");
_s8 = ctx.slotFor("ci");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.8f))) + ((((ctx.values[_s3])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.8f))) + ((((ctx.values[_s5])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.8f))) + ((((ctx.values[_s7])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.95f))) + (0.01f)))));
}
}
public static final class P14 implements Eel.Program {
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
_s0 = ctx.slotFor("aa");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("got");
_s3 = ctx.slotFor("bot");
_s4 = ctx.slotFor("ci");
_s5 = ctx.slotFor("rf");
_s6 = ctx.slotFor("gf");
_s7 = ctx.slotFor("bf");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
}
}
public static final class P16 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("rf");
_s6 = ctx.slotFor("ci");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("go");
_s9 = ctx.slotFor("gf");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bo");
_s12 = ctx.slotFor("bf");
_s13 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.2f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s5])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s9])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.pow(((((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s11])))) + ((((((ctx.values[_s1])) * (2.0f))) * ((ctx.values[_s12])))))))) * (0.4f))) + (0.4f))) * ((ctx.values[_s6]))), 1.3f)))));
}
}
public static final class P17 implements Eel.Program {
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("aa");
_s2 = ctx.slotFor("ro");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("go");
_s5 = ctx.slotFor("got");
_s6 = ctx.slotFor("bo");
_s7 = ctx.slotFor("bot");
_s8 = ctx.slotFor("ci");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.8f))) + ((((ctx.values[_s3])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.8f))) + ((((ctx.values[_s5])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) * (0.8f))) + ((((ctx.values[_s7])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.95f))) + (0.01f)))));
}
}
public static final class P18 implements Eel.Program {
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
_s0 = ctx.slotFor("aa");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("got");
_s3 = ctx.slotFor("bot");
_s4 = ctx.slotFor("ci");
_s5 = ctx.slotFor("rf");
_s6 = ctx.slotFor("gf");
_s7 = ctx.slotFor("bf");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
_s4 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
}
}
}
