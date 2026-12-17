package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen021 {
private AvsGen021() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.0|0", new P0());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.0|1", new P1());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.0|3", new P2());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.1|0", new P3());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.1|1", new P4());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.1|3", new P5());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F2.2|0", new P6());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F3|0", new P7());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F3|1", new P8());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F3|2", new P9());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F4|0", new P10());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F4|1", new P11());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F4|2", new P12());
m.put("Community Picks/duo - Alienated (evilrice trinity tron remix).avs|F4|3", new P13());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("g1");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((1.0f) - (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.5f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g1");
_s1 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.02f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g1");
_s1 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("green");
_s5 = ctx.slotFor("b1");
_s6 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s5])))) + (0.5f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.04f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.pow((ctx.values[_s0]), 3.0f))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.pow((ctx.values[_s1]), 2.0f))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (((float) Math.tan((ctx.values[_s1])))))) * (2.0f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dy");
_s1 = ctx.slotFor("ddy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((float) Math.cos((ctx.values[_s1])))) * (0.05f)))))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ddy");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.05f)))));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("px");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("py");
_s4 = ctx.slotFor("pfx");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("pf");
_s7 = ctx.slotFor("pfy");
_s8 = ctx.slotFor("y1");
_s9 = ctx.slotFor("dy");
_s10 = ctx.slotFor("z1");
_s11 = ctx.slotFor("x2");
_s12 = ctx.slotFor("y2");
_s13 = ctx.slotFor("d");
_s14 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * ((ctx.values[_s0])))) * (1.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (1.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s4])) * ((ctx.values[_s3])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s3])) - (((((float) Math.cos((ctx.values[_s6])))) * (((0.5f) + ((((ctx.values[_s7])) * (0.4f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((Math.max((((((-(((float) Math.sqrt(Math.max(0f, ((((float) Math.pow((ctx.values[_s5]), 4.0f))) + (((float) Math.pow((ctx.values[_s8]), 4.0f)))))))))) + (((((float) Math.cos((((((((ctx.values[_s7])) + ((ctx.values[_s1])))) + (((float) Math.sin((ctx.values[_s9])))))) - (0.5f))))) * (1.5f))))) - (((((float) Math.cos((ctx.values[_s4])))) * (0.6f)))), (-(((float) Math.cos((ctx.values[_s1])))))))) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((_t0 = (((1.2f) + ((ctx.values[_s10]))))) != 0f ? ((((ctx.values[_s1])) * (2.5f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((_t1 = (((1.0f) + ((ctx.values[_s10]))))) != 0f ? ((((ctx.values[_s3])) * (2.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((ctx.values[_s11])) * (((float) Math.cos((((((ctx.values[_s13])) * (2.0f))) + ((ctx.values[_s4])))))))) * (0.02f))) + ((((ctx.values[_s11])) * (0.8f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((((ctx.values[_s12])) * (((float) Math.cos((((((ctx.values[_s13])) * (2.0f))) + ((ctx.values[_s4])))))))) * (0.02f))) + ((ctx.values[_s12])))) - ((((ctx.values[_s6])) * (1.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s10])) + (0.9f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pfr");
_s1 = ctx.slotFor("pbr");
_s2 = ctx.slotFor("dv");
_s3 = ctx.slotFor("rs");
_s4 = ctx.slotFor("rc");
_s5 = ctx.slotFor("pfx");
_s6 = ctx.slotFor("pbx");
_s7 = ctx.slotFor("pfy");
_s8 = ctx.slotFor("pby");
_s9 = ctx.slotFor("pf");
_s10 = ctx.slotFor("pfs");
_s11 = ctx.slotFor("dy");
_s12 = ctx.slotFor("ddy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.sin(((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.cos(((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + ((ctx.values[_s6])))) - ((((ctx.values[_s5])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) + ((ctx.values[_s8])))) - ((((ctx.values[_s7])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) + ((ctx.values[_s12]))))));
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
_s0 = ctx.slotFor("pbr");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("pby");
_s3 = ctx.slotFor("bc");
_s4 = ctx.slotFor("pfs");
_s5 = ctx.slotFor("ddy");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (500.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) < (0.0f)) ? 1f : 0f)) != 0f ? ((-(0.1f))) : (((_t3 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.2f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dv");
_s1 = ctx.slotFor("pfs");
_s2 = ctx.slotFor("bc");
_s3 = ctx.slotFor("inc");
_s4 = ctx.slotFor("lmt");
_s5 = ctx.slotFor("bcn");
_s6 = ctx.slotFor("pbr");
_s7 = ctx.slotFor("pbz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.03f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) * (6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
}
}
}
