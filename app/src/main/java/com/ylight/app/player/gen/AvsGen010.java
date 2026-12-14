package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen010 {
private AvsGen010() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.0.0|0", new P0());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.0.0|1", new P1());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.0.0|3", new P2());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.2|1", new P4());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.2|3", new P5());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.3|0", new P6());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.3|1", new P7());
m.put("Community Picks/NemoOrange - Clockwork.avs|F1.3|3", new P8());
m.put("Community Picks/NemoOrange - Clockwork.avs|F3|0", new P9());
m.put("Community Picks/NemoOrange - Clockwork.avs|F3|1", new P10());
m.put("Community Picks/NemoOrange - Clockwork.avs|F4|0", new P11());
m.put("Community Picks/NemoOrange - Clockwork.avs|F4|1", new P12());
m.put("Community Picks/NemoOrange - Clockwork.avs|F4|2", new P13());
m.put("Community Picks/NemoOrange - Clockwork.avs|F4|3", new P14());
m.put("Community Picks/NemoOrange - Clockwork.avs|F5|0", new P15());
m.put("Community Picks/NemoOrange - Clockwork.avs|F5|1", new P16());
m.put("Community Picks/NemoOrange - Clockwork.avs|F5|2", new P17());
m.put("Community Picks/NemoOrange - Clockwork.avs|F5|3", new P18());
m.put("Community Picks/NemoOrange - Clockwork.avs|F9|0", new P19());
m.put("Community Picks/NemoOrange - Clockwork.avs|F9|1", new P20());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("reg11");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("c");
_s3 = ctx.slotFor("red");
_s4 = ctx.slotFor("green");
_s5 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[11] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s2]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg11");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("reg33");
_s3 = ctx.slotFor("ym");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[11] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.globals != null ? ctx.globals.regs[33] : ctx.values[_s2]))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P6 implements Eel.Program {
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("ym");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("pb");
_s6 = ctx.slotFor("c");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) * (0.6f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((((ctx.values[_s2])) * (6.0f))) + ((ctx.values[_s5])))))) * (0.3f))) + (0.35f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * (4.0f))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s6])) * (1.5f))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) * (1.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("e");
_s2 = ctx.slotFor("pb");
_s3 = ctx.slotFor("ym");
_s4 = ctx.slotFor("reg11");
_s5 = ctx.slotFor("reg33");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((ctx.values[_s0])) > (1.0f)) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s1])) != 0f ? ((-(1.0f))) : ((((ctx.values[_s0])) + (0.04f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) != 0f ? ((((EelRuntime.rand(ctx, 628.0f))) * (0.01f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s1])) != 0f ? ((((((EelRuntime.rand(ctx, 15.0f))) - (5.0f))) * (0.04f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 11, _s4, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 33, _s5, "=", (ctx.values[_s3]))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-(1.0f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xm");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ym");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("reg11");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("e");
_s3 = ctx.slotFor("ym");
_s4 = ctx.slotFor("xm");
_s5 = ctx.slotFor("reg22");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[11] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((ctx.values[_s1])) == ((-(1.0f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) != 0f ? ((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * ((-(0.1f))))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) != 0f ? ((((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.1f))) : ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 22, _s5, "=", (ctx.values[_s3]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("$PI");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("xj");
_s4 = ctx.slotFor("s");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("yj");
_s8 = ctx.slotFor("ym");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("linesize");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * (2.0f))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3])))) * ((ctx.values[_s4])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s7])))) * ((ctx.values[_s4])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 3.0f)));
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
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("ym");
_s2 = ctx.slotFor("xt1");
_s3 = ctx.slotFor("xb2");
_s4 = ctx.slotFor("xt2");
_s5 = ctx.slotFor("sxt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.4f, 0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? (1.0f) : ((((ctx.values[_s1])) - (0.013f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * (0.98f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((ctx.values[_s2])))) * (0.2f))) + (((((float) Math.sin((ctx.values[_s4])))) * (0.6f)))))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xb2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.01f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("j");
_s3 = ctx.slotFor("xj");
_s4 = ctx.slotFor("yj");
_s5 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((ctx.values[_s0]), (ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f))));
}
}
public static final class P15 implements Eel.Program {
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
_s1 = ctx.slotFor("$PI");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("xj");
_s4 = ctx.slotFor("s");
_s5 = ctx.slotFor("sxt");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("yj");
_s8 = ctx.slotFor("ym");
_s9 = ctx.slotFor("y");
_s10 = ctx.slotFor("linesize");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * (2.0f))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((float) Math.sin((ctx.values[_s2])))) * ((ctx.values[_s3])))) * ((ctx.values[_s4])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((float) Math.cos((ctx.values[_s2])))) * ((ctx.values[_s7])))) * ((ctx.values[_s4])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", 3.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("g");
_s1 = ctx.slotFor("s");
_s2 = ctx.slotFor("ym");
_s3 = ctx.slotFor("xt1");
_s4 = ctx.slotFor("xb2");
_s5 = ctx.slotFor("xt2");
_s6 = ctx.slotFor("sxt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > ((((ctx.values[_s1])) * (0.5f)))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) + (0.03f))) : ((((ctx.values[_s1])) - (0.03f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) < ((-(1.0f)))) ? 1f : 0f)) != 0f ? (1.0f) : ((((ctx.values[_s2])) - (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (0.0277f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) * (0.98f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.2f))) + (((((float) Math.sin((ctx.values[_s5])))) * (0.6f)))))));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xb2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 20.0f))) - (10.0f))) * (0.01f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("j");
_s3 = ctx.slotFor("xj");
_s4 = ctx.slotFor("yj");
_s5 = ctx.slotFor("n");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (Math.max((ctx.values[_s0]), (ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s0])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("m");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - ((ctx.values[_s2]))))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("m");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.005f)))));
}
}
}
