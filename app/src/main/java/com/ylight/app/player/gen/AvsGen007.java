package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen007 {
private AvsGen007() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.1|0", new P0());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.1|1", new P1());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.1|2", new P2());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.1|3", new P3());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.2|0", new P4());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.2|1", new P5());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.2|3", new P6());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.3|0", new P7());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.3|1", new P8());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.3|3", new P9());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.4|0", new P10());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.4|1", new P11());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F2.4|2", new P12());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F3|0", new P13());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F3|1", new P14());
m.put("Community Picks/S_KuPeRS - Curvism 002 (Tuggummi's Paprika Mix).avs|F3|2", new P15());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("b1");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("rc");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("gc");
_s9 = ctx.slotFor("green");
_s10 = ctx.slotFor("bc");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((_t0 = (2.0f)) != 0f ? ((-((Math.abs(((float) Math.sin((((((ctx.values[_s2])) * (4.0f))) * (((0.75f) + (((_t1 = (4.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + ((ctx.values[_s3])))))) / _t1 : 0f)))))))))))) / _t0 : 0f)) * ((ctx.values[_s4])))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("b1");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("rnd");
_s4 = ctx.slotFor("rc");
_s5 = ctx.slotFor("gc");
_s6 = ctx.slotFor("bc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.03f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) > (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s2])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) == (3.0f)) ? 1f : 0f)) != 0f ? ((EelRuntime.rand(ctx, 3.0f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("rc");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("gc");
_s9 = ctx.slotFor("green");
_s10 = ctx.slotFor("bc");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t0 = (6.0f)) != 0f ? ((((-((ctx.values[_s2])))) * ((Math.abs(((float) Math.sin((((((ctx.values[_s3])) * (4.0f))) * (((0.75f) + (((_t1 = (4.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + ((ctx.values[_s4])))))) / _t1 : 0f)))))))))))) / _t0 : 0f)) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((EelRuntime.nz((ctx.values[_s2]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s10]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("rnd");
_s3 = ctx.slotFor("rc");
_s4 = ctx.slotFor("gc");
_s5 = ctx.slotFor("bc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (3.0f)) ? 1f : 0f)) != 0f ? ((EelRuntime.rand(ctx, 3.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s2])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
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
private int _s8;
private int _s9;
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("rc");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("gc");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("bc");
_s10 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (6.0f)) != 0f ? ((-((Math.abs(((float) Math.sin((((((ctx.values[_s2])) * (4.0f))) * (((0.75f) + (((_t1 = (4.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + ((ctx.values[_s3])))))) / _t1 : 0f)))))))))))) / _t0 : 0f)) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s7]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("rnd");
_s3 = ctx.slotFor("rc");
_s4 = ctx.slotFor("gc");
_s5 = ctx.slotFor("bc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (6.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (3.0f)) ? 1f : 0f)) != 0f ? ((EelRuntime.rand(ctx, 3.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s2])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s2])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s2])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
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
private int _s6;
private int _s7;
private int _s8;
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("xm");
_s3 = ctx.slotFor("b1");
_s4 = ctx.slotFor("x1");
_s5 = ctx.slotFor("bm1");
_s6 = ctx.slotFor("ym");
_s7 = ctx.slotFor("b2");
_s8 = ctx.slotFor("y1");
_s9 = ctx.slotFor("bm2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.01f))) + ((((Math.abs(((float) Math.sin((((((ctx.values[_s1])) * (((((1.25f) + ((ctx.values[_s2])))) + ((((ctx.values[_s3])) * (0.1f))))))) + ((ctx.values[_s4])))))))) * ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((float) Math.sin((((((ctx.values[_s0])) * (((((1.25f) + ((ctx.values[_s6])))) + ((((ctx.values[_s7])) * (0.1f))))))) + ((ctx.values[_s8])))))) * ((ctx.values[_s9]))))))));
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
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("x1r");
_s2 = ctx.slotFor("y1");
_s3 = ctx.slotFor("y1r");
_s4 = ctx.slotFor("x2");
_s5 = ctx.slotFor("x2r");
_s6 = ctx.slotFor("xm");
_s7 = ctx.slotFor("y2");
_s8 = ctx.slotFor("y2r");
_s9 = ctx.slotFor("ym");
_s10 = ctx.slotFor("b1");
_s11 = ctx.slotFor("bm1");
_s12 = ctx.slotFor("b2");
_s13 = ctx.slotFor("bm2");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s4])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t1 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s7])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t2 = (((20.0f) - ((ctx.values[_s10]))))) != 0f ? (1.0f) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((_t3 = (((20.0f) - ((ctx.values[_s12]))))) != 0f ? (1.0f) / _t3 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1r");
_s1 = ctx.slotFor("x2r");
_s2 = ctx.slotFor("y1r");
_s3 = ctx.slotFor("y2r");
_s4 = ctx.slotFor("b1");
_s5 = ctx.slotFor("b2");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f)) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t1 : 0f)) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t2 : 0f)) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t3 : 0f)) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (EelRuntime.rand(ctx, 15.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (EelRuntime.rand(ctx, 15.0f)))));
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
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("r1");
_s2 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (((1.2f) + ((((ctx.values[_s2])) * (1.2f)))))) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1");
_s1 = ctx.slotFor("r1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.98f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1r");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
}
