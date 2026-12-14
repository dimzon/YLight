package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen107 {
private AvsGen107() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F3|0", new P0());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F3|1", new P1());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F3|2", new P2());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.1|0", new P3());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.1|1", new P4());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.1|2", new P5());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.1|3", new P6());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.3|1", new P7());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.0.3|2", new P8());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.1.0|0", new P9());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.1.0|1", new P10());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.1.0|2", new P11());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.2|0", new P12());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.2|1", new P13());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.2|2", new P14());
m.put("Winamp 5 Picks/jheriko - not quite a bendy tunnel (skupers remix).avs|F4.2|3", new P15());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("r1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1");
_s1 = ctx.slotFor("r1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P2 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("alpha");
_s5 = ctx.slotFor("re");
_s6 = ctx.slotFor("bl");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((2.0f) * ((ctx.values[_s0])))) - (1.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((0.5f) * ((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f))))) + (((0.8f) * ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f)))))) + ((Math.abs(((0.3f) * (((float) Math.sin((((ctx.values[_s3])) + (((2.0f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((((0.7f) * ((((((ctx.values[_s5])) * ((ctx.values[_s4])))) + (0.2f))))) * (((1.4f) - ((ctx.values[_s6])))))) + (((((((1.0f) - ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f)))) * (((float) Math.cos(((((2.3f) * ((ctx.values[_s3])))) + (1.0f))))))) * ((Math.abs(((0.2f) * (((float) Math.sin((((((((-(12.0f))) * ((ctx.values[_s3])))) + (((6.0f) * (((float) Math.cos(((((8.0f) * ((ctx.values[_s3])))) - (((13.0f) * ((ctx.values[_s0])))))))))))) + (((7.0f) * ((ctx.values[_s0])))))))))))))))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((((0.7f) * ((ctx.values[_s5])))) * ((ctx.values[_s4])))) + (((((((1.0f) - ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f)))) * (((float) Math.cos(((2.3f) * ((ctx.values[_s3])))))))) * ((Math.abs(((0.4f) * (((float) Math.sin((((((((-(19.0f))) * ((ctx.values[_s3])))) + (((17.0f) * (((float) Math.cos(((((4.0f) * ((ctx.values[_s3])))) - (((3.0f) * ((ctx.values[_s0])))))))))))) + (((7.0f) * ((ctx.values[_s0])))))))))))))))) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((((((0.7f) * ((ctx.values[_s6])))) * ((ctx.values[_s4])))) + (0.2f))) + (((((((1.0f) - ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f)))) * (((float) Math.sin(((2.0f) * ((ctx.values[_s3])))))))) * ((Math.abs(((0.6f) * (((float) Math.sin((((((((-(13.0f))) * ((ctx.values[_s3])))) - (((12.0f) * (((float) Math.cos(((((5.0f) * ((ctx.values[_s3])))) - (((3.0f) * ((ctx.values[_s0])))))))))))) + (((4.0f) * ((ctx.values[_s0])))))))))))))))) + (0.05f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("re");
_s1 = ctx.slotFor("tr");
_s2 = ctx.slotFor("bl");
_s3 = ctx.slotFor("tb");
_s4 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.9f) * ((ctx.values[_s0])))) + (((0.1f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.9f) * ((ctx.values[_s2])))) + (((0.1f) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (0.02f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("tr");
_s1 = ctx.slotFor("tb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.min((Math.abs((((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.0f))) * (2.0f)))), 1.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((1.22f) * ((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.0f)))))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tr");
_s2 = ctx.slotFor("tb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (Math.min((Math.abs((((EelRuntime.visBandAvg(ctx.wave, 0.5f, 0.0f))) * (2.0f)))), 1.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.22f) * ((Math.abs((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.0f)))))))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("ym");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ym");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 3.0f))) + (1.0f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1");
_s1 = ctx.slotFor("x1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x1r");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("asp");
_s4 = ctx.slotFor("y1");
_s5 = ctx.slotFor("z1");
_s6 = ctx.slotFor("crz");
_s7 = ctx.slotFor("srz");
_s8 = ctx.slotFor("x2");
_s9 = ctx.slotFor("y2");
_s10 = ctx.slotFor("cry");
_s11 = ctx.slotFor("sry");
_s12 = ctx.slotFor("z2");
_s13 = ctx.slotFor("crx");
_s14 = ctx.slotFor("srx");
_s15 = ctx.slotFor("stretch");
_s16 = ctx.slotFor("a");
_s17 = ctx.slotFor("ox");
_s18 = ctx.slotFor("oy");
_s19 = ctx.slotFor("oz");
_s20 = ctx.slotFor("b");
_s21 = ctx.slotFor("c");
_s22 = ctx.slotFor("t");
_s23 = ctx.slotFor("ta");
_s24 = ctx.slotFor("scale");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s2])) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s1])) * ((ctx.values[_s6])))) - ((((ctx.values[_s4])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s1])) * ((ctx.values[_s7])))) + ((((ctx.values[_s4])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s8])) * ((ctx.values[_s10])))) + ((((ctx.values[_s5])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((-((ctx.values[_s8])))) * ((ctx.values[_s11])))) + ((((ctx.values[_s5])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s9])) * ((ctx.values[_s13])))) - ((((ctx.values[_s12])) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s9])) * ((ctx.values[_s14])))) + ((((ctx.values[_s12])) * ((ctx.values[_s13]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((2.0f) * ((((((((-((ctx.values[_s15])))) * ((EelRuntime.sqr((ctx.values[_s1])))))) + (((2.0f) * ((EelRuntime.sqr((ctx.values[_s4])))))))) + (((2.0f) * ((EelRuntime.sqr((ctx.values[_s5]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((2.0f) * ((((((((((-((ctx.values[_s15])))) * ((ctx.values[_s17])))) * ((ctx.values[_s1])))) + (((((2.0f) * ((ctx.values[_s18])))) * ((ctx.values[_s4])))))) + (((((2.0f) * ((ctx.values[_s19])))) * ((ctx.values[_s5]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((2.0f) * ((((((((((-((ctx.values[_s15])))) * ((EelRuntime.sqr((ctx.values[_s17])))))) + (((2.0f) * ((EelRuntime.sqr((ctx.values[_s18])))))))) + (((2.0f) * ((EelRuntime.sqr((ctx.values[_s19])))))))) - (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((EelRuntime.sqr((ctx.values[_s20])))) - ((((ctx.values[_s16])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s22])) < (0.0f)) ? 1f : 0f)) != 0f ? (1000.0f) : (((float) Math.sqrt(Math.max(0f, (ctx.values[_s22])))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((_t0 = ((ctx.values[_s16]))) != 0f ? ((((-((ctx.values[_s20])))) - ((ctx.values[_s22])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((((ctx.values[_s22])) < (0.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((2.0f) * ((((((ctx.values[_s15])) * ((EelRuntime.sqr((ctx.values[_s1])))))) + (((0.7f) * ((((EelRuntime.sqr((ctx.values[_s4])))) + ((EelRuntime.sqr((ctx.values[_s5]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((2.0f) * ((((((((ctx.values[_s15])) * ((ctx.values[_s17])))) * ((ctx.values[_s1])))) + (((0.7f) * ((((((ctx.values[_s18])) * ((ctx.values[_s4])))) + ((((ctx.values[_s19])) * ((ctx.values[_s5]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((2.0f) * ((((((((ctx.values[_s15])) * ((EelRuntime.sqr((ctx.values[_s17])))))) + (((0.7f) * ((((EelRuntime.sqr((ctx.values[_s18])))) + ((EelRuntime.sqr((ctx.values[_s19])))))))))) - (9.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (((EelRuntime.sqr((ctx.values[_s20])))) - ((((ctx.values[_s16])) * ((ctx.values[_s21]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s23])) < (0.0f)) ? 1f : 0f)) != 0f ? (1000.0f) : (((float) Math.sqrt(Math.max(0f, (ctx.values[_s23])))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((_t1 = ((ctx.values[_s16]))) != 0f ? ((((-((ctx.values[_s20])))) + ((ctx.values[_s23])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s23])) < (0.0f)) ? 1f : 0f)) != 0f ? (100.0f) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (Math.min((ctx.values[_s23]), (ctx.values[_s22]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((((ctx.values[_s1])) * ((ctx.values[_s22])))) + ((ctx.values[_s17])))) * (0.4f))) * ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.asin(EelRuntime.clamp(((float) Math.sin(((float) Math.atan2((((((ctx.values[_s4])) * ((ctx.values[_s22])))) + ((ctx.values[_s18]))), (((((((ctx.values[_s5])) * ((ctx.values[_s22])))) + ((ctx.values[_s19])))) - (1.0f)))))), -1f, 1f)))) * ((ctx.values[_s24]))))));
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
_s0 = ctx.slotFor("dt");
_s1 = ctx.slotFor("ox");
_s2 = ctx.slotFor("oy");
_s3 = ctx.slotFor("dt2");
_s4 = ctx.slotFor("oz");
_s5 = ctx.slotFor("dz");
_s6 = ctx.slotFor("rx");
_s7 = ctx.slotFor("ry");
_s8 = ctx.slotFor("rz");
_s9 = ctx.slotFor("drz2");
_s10 = ctx.slotFor("crz");
_s11 = ctx.slotFor("srz");
_s12 = ctx.slotFor("cry");
_s13 = ctx.slotFor("sry");
_s14 = ctx.slotFor("crx");
_s15 = ctx.slotFor("srx");
_s16 = ctx.slotFor("w");
_s17 = ctx.slotFor("h");
_s18 = ctx.slotFor("asp");
_s19 = ctx.slotFor("ddt2");
_s20 = ctx.slotFor("tdt");
_s21 = ctx.slotFor("drz");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) * (((float) Math.sin(((((1.4f) * (((float) Math.cos(((0.37f) * ((ctx.values[_s0])))))))) - (1.77f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((2.5f) + (((0.4f) * (((float) Math.sin(((0.37f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((-(1.2f))) + (((0.4f) * (((float) Math.cos(((0.28f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (1.0f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : ((((ctx.values[_s5])) + (0.02f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((-(((float) Math.atan2((-((ctx.values[_s2]))), (-((ctx.values[_s4])))))))) + (((0.5f) * (((float) Math.cos(((((0.38f) * (3.0f))) * (((float) Math.sin(((0.2f) * ((ctx.values[_s3])))))))))))))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((-(((float) Math.atan2((ctx.values[_s1]), ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s4]))))))))))))) + (((0.8f) * (((float) Math.sin(((0.28f) * (((float) Math.cos(((0.3f) * ((ctx.values[_s3]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.cos((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.cos((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sin((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.cos((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((_t0 = ((ctx.values[_s16]))) != 0f ? ((ctx.values[_s17])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((((ctx.values[_s19])) * (0.9f))) + (((0.1f) * ((ctx.values[_s20]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s9])) * (0.8f))) + (((0.2f) * ((ctx.values[_s21]))))))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("drz");
_s1 = ctx.slotFor("tdt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((0.06f) * ((EelRuntime.visBandAvg(ctx.wave, 0.75f, 0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.2f) * ((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("stretch");
_s1 = ctx.slotFor("scale");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
}
}
}
