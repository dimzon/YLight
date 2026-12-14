package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen098 {
private AvsGen098() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F1|0", new P0());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F1|1", new P1());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F1|2", new P2());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F7|0", new P3());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F7|1", new P4());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F7|2", new P5());
m.put("Winamp 5 Picks/UnConeD -Retrosquares.avs|F7|3", new P6());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pp");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("pc");
_s4 = ctx.slotFor("lx1");
_s5 = ctx.slotFor("lx2");
_s6 = ctx.slotFor("ly1");
_s7 = ctx.slotFor("ly2");
_s8 = ctx.slotFor("gx");
_s9 = ctx.slotFor("gy");
_s10 = ctx.slotFor("gxt");
_s11 = ctx.slotFor("gyt");
_s12 = ctx.slotFor("ip");
_s13 = ctx.slotFor("alpha");
_s14 = ctx.slotFor("lv");
_s15 = ctx.slotFor("py");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((EelRuntime.nz(((((ctx.values[_s1])) > (0.95f)) ? 1f : 0f)) && EelRuntime.nz(((((ctx.values[_s2])) < ((-(0.95f)))) ? 1f : 0f))) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) != 0f ? (94.0f) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) != 0f ? (94.0f) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s3])) != 0f ? (61.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s3])) != 0f ? (61.0f) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = (1000.0f)) != 0f ? ((((((ctx.values[_s4])) * (351.0f))) + ((ctx.values[_s8])))) % _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t1 = (1000.0f)) != 0f ? ((((((ctx.values[_s6])) * (411.0f))) + ((ctx.values[_s9])))) % _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (1000.0f)) != 0f ? ((((((ctx.values[_s5])) * (351.0f))) + ((ctx.values[_s10])))) % _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t3 = (1000.0f)) != 0f ? ((((((ctx.values[_s7])) * (411.0f))) + ((ctx.values[_s11])))) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((EelRuntime.sgn(((((float) Math.sin((((ctx.values[_s4])) + ((ctx.values[_s6])))))) - (0.7f))))) * (((1.0f) - ((ctx.values[_s12])))))) + ((((EelRuntime.sgn(((((float) Math.sin((((ctx.values[_s5])) + ((ctx.values[_s7])))))) - (0.7f))))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s2])) < ((-(0.95f)))) ? 1f : 0f)) != 0f ? ((ctx.values[_s13])) : ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((ctx.values[_s2])) > (0.95f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s14])) : ((ctx.values[_s13]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s1]))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("py");
_s2 = ctx.slotFor("lx1");
_s3 = ctx.slotFor("ly1");
_s4 = ctx.slotFor("lx2");
_s5 = ctx.slotFor("ly2");
_s6 = ctx.slotFor("ip");
_s7 = ctx.slotFor("lv");
_s8 = ctx.slotFor("pp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 94.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 61.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 94.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 61.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s6])) < (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s6])) + (0.04f))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ip");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("gx");
_s3 = ctx.slotFor("gxt");
_s4 = ctx.slotFor("gy");
_s5 = ctx.slotFor("gyt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) < (1.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s4])) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s0])) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s3])) : ((((((EelRuntime.rand(ctx, 100.0f))) + (40.0f))) + (321.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s1])) != 0f ? ((ctx.values[_s5])) : ((((((EelRuntime.rand(ctx, 100.0f))) + (50.0f))) + (711.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("zo2");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("af");
_s4 = ctx.slotFor("cr");
_s5 = ctx.slotFor("sr");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("xo0");
_s8 = ctx.slotFor("yo0");
_s9 = ctx.slotFor("d0");
_s10 = ctx.slotFor("xo1");
_s11 = ctx.slotFor("yo1");
_s12 = ctx.slotFor("d1");
_s13 = ctx.slotFor("hv");
_s14 = ctx.slotFor("lhv");
_s15 = ctx.slotFor("t");
_s16 = ctx.slotFor("cg");
_s17 = ctx.slotFor("sg");
_s18 = ctx.slotFor("alpha");
_s19 = ctx.slotFor("xo2");
_s20 = ctx.slotFor("yo2");
_s21 = ctx.slotFor("iaf");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((1.3f) + ((((ctx.values[_s1])) * (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (((1.3f) + ((((ctx.values[_s1])) * (0.3f))))))) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((((ctx.values[_s2])) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s5])))) - ((((ctx.values[_s2])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) - ((ctx.values[_s7])))))) + ((EelRuntime.sqr((((ctx.values[_s2])) - ((ctx.values[_s8])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) - ((ctx.values[_s10])))))) + ((EelRuntime.sqr((((ctx.values[_s2])) - ((ctx.values[_s11])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t0 = (((1.0f) + (((((((((((float) Math.sin((((((ctx.values[_s12])) * (3.0f))) - ((((ctx.values[_s15])) * (2.0f))))))) + (((float) Math.sin((((((ctx.values[_s9])) * (4.0f))) + ((((ctx.values[_s15])) * (0.14f))))))))) + (((float) Math.sin((((((((ctx.values[_s0])) * ((ctx.values[_s16])))) + ((((ctx.values[_s2])) * ((ctx.values[_s17])))))) - ((((ctx.values[_s15])) * (5.97f))))))))) * (0.25f))) + (0.5f)))))) != 0f ? (1.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((1.5f) - ((((ctx.values[_s13])) * (1.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * ((ctx.values[_s13])))) - ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s13])))) - ((ctx.values[_s20])))) * ((ctx.values[_s21]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("ti");
_s2 = ctx.slotFor("xo0");
_s3 = ctx.slotFor("mf1");
_s4 = ctx.slotFor("yo0");
_s5 = ctx.slotFor("xo1");
_s6 = ctx.slotFor("yo1");
_s7 = ctx.slotFor("mf2");
_s8 = ctx.slotFor("xo2");
_s9 = ctx.slotFor("yo2");
_s10 = ctx.slotFor("zo2");
_s11 = ctx.slotFor("ro");
_s12 = ctx.slotFor("cr");
_s13 = ctx.slotFor("sr");
_s14 = ctx.slotFor("h");
_s15 = ctx.slotFor("w");
_s16 = ctx.slotFor("iaf");
_s17 = ctx.slotFor("af");
_s18 = ctx.slotFor("cg");
_s19 = ctx.slotFor("sg");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.035f))) - ((((ctx.values[_s1])) * (0.15f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.906f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.322f))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.415f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin(((((((((float) Math.sin((((((ctx.values[_s0])) * (0.172f))) + ((ctx.values[_s3])))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.579f))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.365f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.117f))))) * (((float) Math.cos((((((ctx.values[_s0])) * (0.41f))) - ((ctx.values[_s3])))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.44f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.249f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.342f))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.175f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.0402f))))) * (((float) Math.cos((((((ctx.values[_s0])) * (0.0636f))) + ((ctx.values[_s7])))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.011f))))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.0213f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0507f))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.099f))))))))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.0326f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.0951f))))))) * (5.0f))) - (((float) Math.cos((((ctx.values[_s0])) * (0.0747f))))))))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + (((((float) Math.sin(((((((((float) Math.sin((((ctx.values[_s0])) * (0.1326f))))) * (((float) Math.cos((((ctx.values[_s0])) * (0.1951f))))))) * (5.0f))) - (((float) Math.cos((((((ctx.values[_s0])) * (0.1747f))) + ((ctx.values[_s7])))))))))) * (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t0 = ((ctx.values[_s14]))) != 0f ? ((ctx.values[_s15])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((_t1 = ((ctx.values[_s15]))) != 0f ? ((ctx.values[_s14])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((float) Math.cos((((ctx.values[_s9])) + ((ctx.values[_s10])))))) * (5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((float) Math.sin((((ctx.values[_s9])) + ((ctx.values[_s10])))))) * (5.0f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("mf1");
_s2 = ctx.slotFor("mf2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 100.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 200.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.rand(ctx, 200.0f)))));
}
}
}
