package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen001 {
private AvsGen001() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F1.0|0", new P0());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F1.0|1", new P1());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F1.0|3", new P2());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F1.1|0", new P3());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F4|0", new P4());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F6|0", new P5());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F6|1", new P6());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F6|3", new P7());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F7|0", new P8());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F7|1", new P9());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F7|3", new P10());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F9|0", new P11());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F9|1", new P12());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F9|3", new P13());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F10|0", new P14());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F10|1", new P15());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F10|3", new P16());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F11|0", new P17());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F11|1", new P18());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F11|2", new P19());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F12|0", new P20());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F12|1", new P21());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F12|2", new P22());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F12|3", new P23());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F14.0|0", new P24());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F14.0|2", new P25());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F14.1|0", new P26());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F14.1|1", new P27());
m.put("Community Picks/Amphirion - Geometric Sustinance.avs|F14.1|2", new P28());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("green1");
_s4 = ctx.slotFor("red1");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) - (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
}
}
public static final class P1 implements Eel.Program {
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
public static final class P2 implements Eel.Program {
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
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.04f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) ((int) ((((ctx.values[_s0])) * ((ctx.values[_s0])))) & (int) (((float) Math.log(Math.max(1e-12f, (((ctx.values[_s0])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) ((int) ((((ctx.values[_s1])) * ((ctx.values[_s1])))) & (int) (((float) Math.log(Math.max(1e-12f, (((ctx.values[_s1])) * (2.0f)))))))))));
}
}
public static final class P5 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(0.5f)))));
}
}
public static final class P6 implements Eel.Program {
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
public static final class P7 implements Eel.Program {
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
public static final class P8 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
}
}
public static final class P9 implements Eel.Program {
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
public static final class P10 implements Eel.Program {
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
public static final class P11 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.5f)));
}
}
public static final class P12 implements Eel.Program {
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
public static final class P13 implements Eel.Program {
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
public static final class P14 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(0.5f)))));
}
}
public static final class P15 implements Eel.Program {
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
public static final class P16 implements Eel.Program {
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
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s1])))))))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (((float) Math.sin((((ctx.values[_s2])) + ((ctx.values[_s3])))))))) + ((ctx.values[_s3]))))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P19 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (0.05f)))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("sr");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("d");
_s4 = ctx.slotFor("sd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t0 = ((((ctx.values[_s2])) - (2.1f)))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f)) * ((ctx.values[_s4]))))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sr");
_s1 = ctx.slotFor("dsr");
_s2 = ctx.slotFor("fr");
_s3 = ctx.slotFor("sd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.2f) + (((0.6f) * (((float) Math.sin((ctx.values[_s2]))))))))));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dsr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sr");
_s1 = ctx.slotFor("dsr");
_s2 = ctx.slotFor("fr");
_s3 = ctx.slotFor("sd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P24 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((((float) Math.cos((ctx.values[_s0])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((((float) Math.sin((ctx.values[_s0])))) * (0.3f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.1f)))));
}
}
public static final class P25 implements Eel.Program {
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
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P27 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xtd");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("ytd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xtd");
_s1 = ctx.slotFor("ytd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (1000.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) - (0.05f)))));
}
}
}
