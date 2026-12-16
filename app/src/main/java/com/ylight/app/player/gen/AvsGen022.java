package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen022 {
private AvsGen022() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/duo - alien intercourse 4.avs|F3.1|0", new P0());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.1|2", new P1());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.1|3", new P2());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.2|0", new P3());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.2|1", new P4());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.2|2", new P5());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.2|3", new P6());
m.put("Community Picks/duo - alien intercourse 4.avs|F3.5|0", new P7());
m.put("Community Picks/duo - alien intercourse 4.avs|F4|0", new P8());
m.put("Community Picks/duo - alien intercourse 4.avs|F4|1", new P9());
m.put("Community Picks/duo - alien intercourse 4.avs|F4|2", new P10());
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
_s0 = ctx.slotFor("v1");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("v2");
_s3 = ctx.slotFor("i");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("bc");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) < (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s1])) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s5])) > (15.0f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s1])) * (0.4f))) + (0.5f))) : ((((ctx.values[_s2])) + (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s5])) < (0.0f)) ? 1f : 0f)) != 0f ? ((((Math.min((ctx.values[_s1]), (((-((ctx.values[_s7])))) - ((((((EelRuntime.sgn((ctx.values[_s1])))) * (0.1f))) * (0.5f))))))) + (2.0f))) : ((ctx.values[_s6]))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bc");
_s1 = ctx.slotFor("lmt");
_s2 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? ((-(10.0f))) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? (((5.0f) + ((EelRuntime.rand(ctx, 10.0f))))) : (30.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("bc");
_s2 = ctx.slotFor("lmt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 30.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 25.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v1");
_s1 = ctx.slotFor("v");
_s2 = ctx.slotFor("v2");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("i");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("col");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("red");
_s9 = ctx.slotFor("green");
_s10 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) < (1.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s1])) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s0])) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s6])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s6])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s6])) * ((ctx.values[_s7]))))));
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
_s0 = ctx.slotFor("v1");
_s1 = ctx.slotFor("v2");
_s2 = ctx.slotFor("pf");
_s3 = ctx.slotFor("pfs");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pfs");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) != 0f ? (0.0f) : (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 30.0f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((Math.abs((ctx.values[_s0])))) + (0.02f)))));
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
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("rs");
_s2 = ctx.slotFor("dc");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("rc");
_s5 = ctx.slotFor("ds");
_s6 = ctx.slotFor("d");
_s7 = ctx.slotFor("r1");
_s8 = ctx.slotFor("bdA");
_s9 = ctx.slotFor("r2");
_s10 = ctx.slotFor("bdB");
_s11 = ctx.slotFor("r3");
_s12 = ctx.slotFor("bd");
_s13 = ctx.slotFor("pfz");
_s14 = ctx.slotFor("mr");
_s15 = ctx.slotFor("r");
_s16 = ctx.slotFor("a1");
_s17 = ctx.slotFor("a2");
_s18 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t0 = (((((0.7f) + ((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))))) + ((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * ((ctx.values[_s5]))))))) != 0f ? ((ctx.values[_s6])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) != 0f ? ((EelRuntime.sqr((((ctx.values[_s6])) + ((ctx.values[_s6])))))) : ((EelRuntime.sqr((((ctx.values[_s6])) + ((ctx.values[_s6]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) != 0f ? ((EelRuntime.sqr((((ctx.values[_s6])) * (2.0f))))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) != 0f ? ((EelRuntime.sqr((((ctx.values[_s6])) + ((((ctx.values[_s6])) * (0.4f))))))) : ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((_t1 = ((ctx.values[_s12]))) != 0f ? ((ctx.values[_s6])) / _t1 : 0f)) - (0.1f))) + (((float) Math.sin((((ctx.values[_s13])) * (0.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s2])) - ((Math.abs((((ctx.values[_s1])) + ((((ctx.values[_s4])) * ((((ctx.values[_s6])) * ((ctx.values[_s4]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((((ctx.values[_s15])) + ((ctx.values[_s15])))) + ((ctx.values[_s14])))) - ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((((((ctx.values[_s3])) * ((ctx.values[_s3])))) + ((((ctx.values[_s0])) * ((ctx.values[_s0])))))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.sin((((ctx.values[_s6])) - (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (Math.min((ctx.values[_s16]), (ctx.values[_s17]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pfd");
_s1 = ctx.slotFor("pbd");
_s2 = ctx.slotFor("ds");
_s3 = ctx.slotFor("dc");
_s4 = ctx.slotFor("pfr");
_s5 = ctx.slotFor("pbr");
_s6 = ctx.slotFor("rs");
_s7 = ctx.slotFor("rc");
_s8 = ctx.slotFor("pfz");
_s9 = ctx.slotFor("pbz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) + ((ctx.values[_s9])))) - ((((ctx.values[_s8])) * (0.2f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbd");
_s1 = ctx.slotFor("pbr");
_s2 = ctx.slotFor("pbz");
_s3 = ctx.slotFor("rdn");
_s4 = ctx.slotFor("r1");
_s5 = ctx.slotFor("r2");
_s6 = ctx.slotFor("r3");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (300.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (150.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) - (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.rand(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) == (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s3])) == (2.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s3])) == (3.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
}
}
}
