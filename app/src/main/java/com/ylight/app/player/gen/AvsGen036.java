package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen036 {
private AvsGen036() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/el-vis - hubble002.avs|F1.1|0", new P0());
m.put("Community Picks/el-vis - hubble002.avs|F1.1|2", new P1());
m.put("Community Picks/el-vis - hubble002.avs|F1.1|3", new P2());
m.put("Community Picks/el-vis - hubble002.avs|F5|0", new P3());
m.put("Community Picks/el-vis - hubble002.avs|F5|1", new P4());
m.put("Community Picks/el-vis - hubble002.avs|F5|2", new P5());
m.put("Community Picks/el-vis - hubble002.avs|F10|0", new P6());
m.put("Community Picks/el-vis - hubble002.avs|F10|1", new P7());
m.put("Community Picks/el-vis - hubble002.avs|F10|2", new P8());
m.put("Community Picks/el-vis - hubble002.avs|F10|3", new P9());
m.put("Community Picks/el-vis - hubble002.avs|F11|0", new P10());
m.put("Community Picks/el-vis - hubble002.avs|F11|1", new P11());
m.put("Community Picks/el-vis - hubble002.avs|F11|2", new P12());
m.put("Community Picks/el-vis - hubble002.avs|F11|3", new P13());
m.put("Community Picks/el-vis - hubble002.avs|F12|0", new P14());
m.put("Community Picks/el-vis - hubble002.avs|F12|1", new P15());
m.put("Community Picks/el-vis - hubble002.avs|F12|2", new P16());
m.put("Community Picks/el-vis - hubble002.avs|F12|3", new P17());
m.put("Community Picks/el-vis - hubble002.avs|F13|0", new P18());
m.put("Community Picks/el-vis - hubble002.avs|F13|1", new P19());
m.put("Community Picks/el-vis - hubble002.avs|F13|2", new P20());
m.put("Community Picks/el-vis - hubble002.avs|F16|0", new P21());
m.put("Community Picks/el-vis - hubble002.avs|F16|3", new P22());
m.put("Community Picks/el-vis - hubble002.avs|F17|0", new P23());
m.put("Community Picks/el-vis - hubble002.avs|F17|3", new P24());
m.put("Community Picks/el-vis - hubble002.avs|F18|0", new P25());
m.put("Community Picks/el-vis - hubble002.avs|F18|1", new P26());
m.put("Community Picks/el-vis - hubble002.avs|F18|3", new P27());
m.put("Community Picks/el-vis - hubble002.avs|F19|0", new P28());
m.put("Community Picks/el-vis - hubble002.avs|F19|1", new P29());
m.put("Community Picks/el-vis - hubble002.avs|F19|3", new P30());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("vs");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("pi");
_s4 = ctx.slotFor("v");
_s5 = ctx.slotFor("vbx");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("vby");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("rd");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("bl");
_s12 = ctx.slotFor("blue");
_s13 = ctx.slotFor("gr");
_s14 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s0]), 0.0f) * 0.5f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-(0.5f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (((float) Math.sin((((((((ctx.values[_s0])) * ((ctx.values[_s3])))) * (40.0f))) + ((((ctx.values[_s4])) * ((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s2])) * ((ctx.values[_s0])))) * (((float) Math.cos((((((((ctx.values[_s0])) * ((ctx.values[_s3])))) * (40.0f))) + ((((ctx.values[_s4])) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s9]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (ctx.values[_s11]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (ctx.values[_s13]))));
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
_s0 = ctx.slotFor("rd");
_s1 = ctx.slotFor("bl");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("n");
_s4 = ctx.slotFor("vbx");
_s5 = ctx.slotFor("vby");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 11.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 11.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 11.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.rand(ctx, 1000.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t3 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t4 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t4 : 0f))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1000.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("t2");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("bt1");
_s5 = ctx.slotFor("bt2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((((float) Math.cos((ctx.values[_s0])))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((0.5f) + (((((float) Math.sin((ctx.values[_s2])))) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s5]))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt1");
_s1 = ctx.slotFor("bt2");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t1 : 0f))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xp");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("p2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yp");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("rd");
_s8 = ctx.slotFor("red");
_s9 = ctx.slotFor("gr");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bl");
_s12 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) - ((ctx.values[_s2]))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("xp");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("rd");
_s5 = ctx.slotFor("bl");
_s6 = ctx.slotFor("gr");
_s7 = ctx.slotFor("bfr1");
_s8 = ctx.slotFor("bfr2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.5f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.5f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t3 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t3 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t4 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t4 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t5 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t5 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ds");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("p2");
_s5 = ctx.slotFor("p3");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("r1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 30.0f))) / _t0 : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? (180.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) * ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xp");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("p2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yp");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("rd");
_s8 = ctx.slotFor("red");
_s9 = ctx.slotFor("gr");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bl");
_s12 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) - ((ctx.values[_s2]))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("xp");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("rd");
_s5 = ctx.slotFor("bl");
_s6 = ctx.slotFor("gr");
_s7 = ctx.slotFor("bfr1");
_s8 = ctx.slotFor("bfr2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.5f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.5f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t3 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t3 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t4 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t4 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t5 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t5 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f))));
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
_s0 = ctx.slotFor("ds");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("p2");
_s5 = ctx.slotFor("p3");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("r1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 30.0f))) / _t0 : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? (180.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) * ((ctx.values[_s3]))))));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xp");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("p2");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("yp");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("rd");
_s8 = ctx.slotFor("red");
_s9 = ctx.slotFor("gr");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bl");
_s12 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s5])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (((float) Math.cos((((((ctx.values[_s3])) * ((ctx.values[_s2])))) * (40.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s7])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s9])) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s11])) - ((ctx.values[_s2]))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("xp");
_s2 = ctx.slotFor("yp");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("rd");
_s5 = ctx.slotFor("bl");
_s6 = ctx.slotFor("gr");
_s7 = ctx.slotFor("bfr1");
_s8 = ctx.slotFor("bfr2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.5f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.5f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t3 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t3 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t4 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t4 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t5 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 5.0f))) / _t5 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t7 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ds");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("p2");
_s5 = ctx.slotFor("p3");
_s6 = ctx.slotFor("yp");
_s7 = ctx.slotFor("r1");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 30.0f))) / _t0 : 0f)) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 800.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? (180.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t2 : 0f)) * ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("d1");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("d2");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("d3");
_s6 = ctx.slotFor("r");
_s7 = ctx.slotFor("fr4");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((1.0f) - (((((((((_t0 = (2.0f)) != 0f ? ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) + ((((ctx.values[_s3])) * ((ctx.values[_s4])))))) / _t0 : 0f)) + (0.5f))) * (0.7f))) * ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
}
}
public static final class P19 implements Eel.Program {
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
_s0 = ctx.slotFor("fr1");
_s1 = ctx.slotFor("bfr1");
_s2 = ctx.slotFor("d1");
_s3 = ctx.slotFor("fr2");
_s4 = ctx.slotFor("bfr2");
_s5 = ctx.slotFor("d2");
_s6 = ctx.slotFor("fr3");
_s7 = ctx.slotFor("bfr3");
_s8 = ctx.slotFor("d3");
_s9 = ctx.slotFor("fr4");
_s10 = ctx.slotFor("bfr4");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.cos((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (Math.abs(((float) Math.sin((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + ((ctx.values[_s10]))))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bfr1");
_s1 = ctx.slotFor("bfr2");
_s2 = ctx.slotFor("bfr3");
_s3 = ctx.slotFor("bfr4");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f)) - (0.05f)))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
}
}
public static final class P22 implements Eel.Program {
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
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
}
}
public static final class P24 implements Eel.Program {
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
public static final class P25 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
}
}
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
}
}
public static final class P27 implements Eel.Program {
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
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((2.0f) * ((ctx.values[_s0])))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
}
}
public static final class P29 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
}
}
public static final class P30 implements Eel.Program {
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
}
