package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen067 {
private AvsGen067() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.0|0", new P0());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.0|1", new P1());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.0|2", new P2());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.1.0|0", new P3());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.1.0|1", new P4());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F2.1.0|3", new P5());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F5|0", new P6());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F5|1", new P7());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F5|2", new P8());
m.put("Winamp 5 Picks/amphirion - nebulous (skupers remix).avs|F6.0|0", new P9());
}
public static final class P0 implements Eel.Program {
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("xtd");
_s3 = ctx.slotFor("xt");
_s4 = ctx.slotFor("ytd");
_s5 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((0.025f) * (((float) Math.sin((((((((ctx.values[_s1])) * (2.0f))) * (((1.0f) + (((float) Math.sin((ctx.values[_s2])))))))) + ((ctx.values[_s3])))))))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((0.025f) * (((float) Math.sin((((((((ctx.values[_s0])) * (2.0f))) * (((2.0f) - (((float) Math.sin((ctx.values[_s4])))))))) + ((ctx.values[_s5])))))))) * (2.0f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("xtd");
_s5 = ctx.slotFor("xtds");
_s6 = ctx.slotFor("ytd");
_s7 = ctx.slotFor("ytds");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xts");
_s1 = ctx.slotFor("yts");
_s2 = ctx.slotFor("xtd");
_s3 = ctx.slotFor("ytd");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f)) - (0.05f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) * (3.14159f))) * (23.0f))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s3])) * (((float) Math.cos(((((_t0 = (34.0f)) != 0f ? ((ctx.values[_s2])) / _t0 : 0f)) + ((ctx.values[_s1])))))))) + (((((float) Math.sin((((ctx.values[_s2])) - ((ctx.values[_s1])))))) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s3])) * (((float) Math.sin(((((_t1 = (34.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f)) + ((ctx.values[_s1])))))))) + (((float) Math.cos((((ctx.values[_s2])) + ((ctx.values[_s1]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((ctx.values[_s2])) * (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s0])) - (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos(((_t2 = (3.0f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f)))) + (1.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 400.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s1 = ctx.slotFor("xm");
_s2 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = (((1.0f) + ((((EelRuntime.sqr((((ctx.values[_s0])) + ((ctx.values[_s1])))))) * (0.5f)))))) != 0f ? ((ctx.values[_s2])) / _t0 : 0f))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xm");
_s1 = ctx.slotFor("xmc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xmc");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) - (1.0f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((-((ctx.values[_s0])))) * (0.5f)))));
}
}
}
