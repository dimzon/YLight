package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen000 {
private AvsGen000() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.0|0", new P0());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.0|1", new P1());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.0|2", new P2());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.3|0", new P3());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.3|1", new P4());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.3|3", new P5());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.4|0", new P6());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.4|1", new P7());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.4|3", new P8());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.5|0", new P9());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.5|1", new P10());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.5|3", new P11());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.6|0", new P12());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.6|1", new P13());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F2.6|3", new P14());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F5|0", new P15());
m.put("Community Picks/Acid - Twitchy liquid shit (mixing plastics mix by tuggummi).avs|F6.1|0", new P16());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("zoom");
_s5 = ctx.slotFor("srt");
_s6 = ctx.slotFor("str");
_s7 = ctx.slotFor("xr");
_s8 = ctx.slotFor("t");
_s9 = ctx.slotFor("yr");
_s10 = ctx.slotFor("j");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s2])) * ((ctx.values[_s4])))) - ((((ctx.values[_s1])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s6])) * (((float) Math.cos((((((ctx.values[_s1])) * ((ctx.values[_s7])))) - ((ctx.values[_s8]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((ctx.values[_s0])) * ((ctx.values[_s4])))) + ((((ctx.values[_s3])) * ((ctx.values[_s5])))))) + ((((ctx.values[_s6])) * (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s9])))) - ((ctx.values[_s10]))))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("vol");
_s1 = ctx.slotFor("spd");
_s2 = ctx.slotFor("str");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("tv");
_s5 = ctx.slotFor("j");
_s6 = ctx.slotFor("jv");
_s7 = ctx.slotFor("rt");
_s8 = ctx.slotFor("rtv");
_s9 = ctx.slotFor("srt");
_s10 = ctx.slotFor("zt");
_s11 = ctx.slotFor("zts");
_s12 = ctx.slotFor("zoom");
_s13 = ctx.slotFor("xt");
_s14 = ctx.slotFor("xts");
_s15 = ctx.slotFor("yt");
_s16 = ctx.slotFor("yts");
_s17 = ctx.slotFor("xr");
_s18 = ctx.slotFor("yr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.91f))) + ((EelRuntime.visBandAvg(ctx.spec, 0.5f, 1.0f) * 0.5f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.0025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.0125f) + ((((Math.min(1.5f, (ctx.values[_s0])))) * (0.0225f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) - ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((ctx.values[_s7])))) * ((ctx.values[_s2])))) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.98f) + ((((Math.abs(((float) Math.sin((ctx.values[_s10])))))) * (0.025f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s15])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((0.5f) + ((((Math.abs(((float) Math.sin((ctx.values[_s13])))))) * (0.5f))))) * (((float) Math.PI))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((0.5f) + ((((Math.abs(((float) Math.sin((ctx.values[_s15])))))) * (0.5f))))) * (((float) Math.PI))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
_s1 = ctx.slotFor("tv");
_s2 = ctx.slotFor("jv");
_s3 = ctx.slotFor("rtv");
_s4 = ctx.slotFor("zts");
_s5 = ctx.slotFor("xts");
_s6 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * ((ctx.values[_s0])))) * (0.5f)))));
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
_s0 = ctx.slotFor("vv");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (2.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P4 implements Eel.Program {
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
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("vv");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) * (2.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P7 implements Eel.Program {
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
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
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
_s0 = ctx.slotFor("vv");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.0f))) * (2.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P10 implements Eel.Program {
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
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("vv");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.visBandAvg(ctx.wave, 0.4f, 0.0f))) * (2.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (-(0.99f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t1 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t2 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P13 implements Eel.Program {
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
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.pow((((ctx.values[_s0])) * (0.75f)), ((((((float) Math.sin((((ctx.values[_s0])) + (((((float) Math.PI)) * (0.5f))))))) * (0.25f))) + (0.5f)))))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.75f)))));
}
}
}
