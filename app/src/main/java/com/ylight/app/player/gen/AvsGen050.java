package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen050 {
private AvsGen050() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.0|3", new P3());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.0|0", new P4());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.0|1", new P5());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.0|3", new P6());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.1|0", new P7());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.1|1", new P8());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.1|3", new P9());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.2|0", new P10());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.2|1", new P11());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.2|3", new P12());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.3|0", new P13());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.3|1", new P14());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.3|3", new P15());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.4|0", new P16());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.4|1", new P17());
m.put("Winamp 5 Picks/Tuggummi - Pina Colada.avs|F1.1.4|3", new P18());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("st");
_s4 = ctx.slotFor("sxt2");
_s5 = ctx.slotFor("xt");
_s6 = ctx.slotFor("syt");
_s7 = ctx.slotFor("yt2");
_s8 = ctx.slotFor("syt2");
_s9 = ctx.slotFor("yt");
_s10 = ctx.slotFor("sxt");
_s11 = ctx.slotFor("xt2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((((ctx.values[_s0])) * (0.95f))) - ((((ctx.values[_s2])) * ((ctx.values[_s3])))))) + (((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (0.02f))))) + (((((float) Math.sin((((((ctx.values[_s2])) * ((ctx.values[_s6])))) + ((ctx.values[_s7])))))) * (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s2])) * (0.95f))) + ((((ctx.values[_s1])) * ((ctx.values[_s3])))))) + (((((float) Math.sin((((((ctx.values[_s2])) * ((ctx.values[_s8])))) + ((ctx.values[_s9])))))) * (0.02f))))) + (((((float) Math.cos((((((ctx.values[_s0])) * ((ctx.values[_s10])))) + ((ctx.values[_s11])))))) * (0.04f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("ts");
_s6 = ctx.slotFor("st");
_s7 = ctx.slotFor("xt2");
_s8 = ctx.slotFor("xts2");
_s9 = ctx.slotFor("yt2");
_s10 = ctx.slotFor("yts2");
_s11 = ctx.slotFor("xt3");
_s12 = ctx.slotFor("xts3");
_s13 = ctx.slotFor("yt3");
_s14 = ctx.slotFor("yts3");
_s15 = ctx.slotFor("xt4");
_s16 = ctx.slotFor("xts4");
_s17 = ctx.slotFor("yt4");
_s18 = ctx.slotFor("yts4");
_s19 = ctx.slotFor("sxt");
_s20 = ctx.slotFor("syt");
_s21 = ctx.slotFor("gsp");
_s22 = ctx.slotFor("sxt2");
_s23 = ctx.slotFor("syt2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((ctx.values[_s4])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((ctx.values[_s18]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((4.0f) + (((((float) Math.sin((ctx.values[_s11])))) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((4.0f) + (((((float) Math.sin((ctx.values[_s13])))) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (EelRuntime.visBandAvg(ctx.spec, 0.01f, 0.03f) * 0.5f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((16.0f) + (((((float) Math.sin((ctx.values[_s15])))) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((16.0f) + (((((float) Math.sin((ctx.values[_s17])))) * (4.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
_s1 = ctx.slotFor("gsp");
_s2 = ctx.slotFor("xts");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("ts");
_s5 = ctx.slotFor("xts2");
_s6 = ctx.slotFor("yts2");
_s7 = ctx.slotFor("xts3");
_s8 = ctx.slotFor("yts3");
_s9 = ctx.slotFor("xts4");
_s10 = ctx.slotFor("yts4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((10.0f) + ((EelRuntime.rand(ctx, 40.0f))))) * ((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.006f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gsp");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0]))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("gsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f)) * (2.25f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("gsp");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) - (0.5f)))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("gsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f)) * (2.25f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (5.0f)) != 0f ? (0.55f) / _t0 : 0f))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gsp");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) + (0.5f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("gsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f)) * (2.25f)))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (5.0f)) != 0f ? (0.55f) / _t0 : 0f)) * (2.0f)))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gsp");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) + (0.5f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("gsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f)) * (2.25f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (5.0f)) != 0f ? (0.55f) / _t0 : 0f)) * (3.0f)))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gsp");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) * ((ctx.values[_s0])))) - (0.5f)))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("c");
_s1 = ctx.slotFor("gsp");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f)) * (2.25f)))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("c");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (5.0f)) != 0f ? (0.55f) / _t0 : 0f)) * (4.0f)))));
}
}
}
