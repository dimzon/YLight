package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen009 {
private AvsGen009() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/NemoOrange - Building Blocks.avs|F2|0", new P0());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F2|1", new P1());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F2|3", new P2());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F3|0", new P3());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F3|1", new P4());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F3|3", new P5());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F4|0", new P6());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F4|1", new P7());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F4|3", new P8());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F5|0", new P9());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F5|1", new P10());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F5|3", new P11());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F7|0", new P12());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F7|1", new P13());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F7|3", new P14());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F8|0", new P15());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F8|1", new P16());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F8|2", new P17());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F8|3", new P18());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F15|0", new P19());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F15|1", new P20());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F15|2", new P21());
m.put("Community Picks/NemoOrange - Building Blocks.avs|F15|3", new P22());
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
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.5f))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (((_t0 = (4.0f)) != 0f ? (1.0f) / _t0 : 0f)))) + (((_t1 = (4.0f)) != 0f ? (3.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s3])) + (((_t2 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t2 : 0f)))))) * (((_t3 = (4.0f)) != 0f ? (1.0f) / _t3 : 0f)))) + (((_t4 = (4.0f)) != 0f ? (3.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s3])) - (((_t5 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t5 : 0f)))))) * (((_t6 = (4.0f)) != 0f ? (1.0f) / _t6 : 0f)))) + (((_t7 = (4.0f)) != 0f ? (3.0f) / _t7 : 0f))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (2.0f)))));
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
_s1 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.5f))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (((_t0 = (4.0f)) != 0f ? (1.0f) / _t0 : 0f)))) + (((_t1 = (4.0f)) != 0f ? (3.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s3])) + (((_t2 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t2 : 0f)))))) * (((_t3 = (4.0f)) != 0f ? (1.0f) / _t3 : 0f)))) + (((_t4 = (4.0f)) != 0f ? (3.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s3])) - (((_t5 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t5 : 0f)))))) * (((_t6 = (4.0f)) != 0f ? (1.0f) / _t6 : 0f)))) + (((_t7 = (4.0f)) != 0f ? (3.0f) / _t7 : 0f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (2.0f)))));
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
_s1 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-(0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (((_t0 = (4.0f)) != 0f ? (1.0f) / _t0 : 0f)))) + (((_t1 = (4.0f)) != 0f ? (2.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s3])) + (((_t2 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t2 : 0f)))))) * (((_t3 = (4.0f)) != 0f ? (1.0f) / _t3 : 0f)))) + (((_t4 = (4.0f)) != 0f ? (2.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s3])) - (((_t5 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t5 : 0f)))))) * (((_t6 = (4.0f)) != 0f ? (1.0f) / _t6 : 0f)))) + (((_t7 = (4.0f)) != 0f ? (2.0f) / _t7 : 0f))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (2.0f)))));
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
_s1 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s1])) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (((_t0 = (4.0f)) != 0f ? (1.0f) / _t0 : 0f)))) + (((_t1 = (4.0f)) != 0f ? (1.0f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((ctx.values[_s3])) + (((_t2 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t2 : 0f)))))) * (((_t3 = (4.0f)) != 0f ? (1.0f) / _t3 : 0f)))) + (((_t4 = (4.0f)) != 0f ? (1.0f) / _t4 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin((((ctx.values[_s3])) - (((_t5 = (3.0f)) != 0f ? (((3.14f) * (2.0f))) / _t5 : 0f)))))) * (((_t6 = (4.0f)) != 0f ? (1.0f) / _t6 : 0f)))) + (((_t7 = (4.0f)) != 0f ? (1.0f) / _t7 : 0f))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (2.0f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xm");
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("ym");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) + ((ctx.values[_s4])))) * ((ctx.values[_s2]))))));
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
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("chu");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("s");
_s4 = ctx.slotFor("k1");
_s5 = ctx.slotFor("k2");
_s6 = ctx.slotFor("xm");
_s7 = ctx.slotFor("ym");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 2.0f))) + (2.0f))) - (((_t0 = (3.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, 0.4f, 0.4f) * 0.5f)) * (10.0f))) % _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.25f) + (((0.25f) * ((EelRuntime.sgn((((EelRuntime.rand(ctx, 2.0f))) - (0.5f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.pow(2.0f, (-((((ctx.values[_s0])) - (1.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.pow(2.0f, (ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((2.0f) * ((((((ctx.values[_s0])) * ((ctx.values[_s0])))) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((1.0f) * ((((((ctx.values[_s0])) * ((ctx.values[_s0])))) + (1.0f))))) - (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((((((EelRuntime.rand(ctx, (ctx.values[_s4])))) - ((ctx.values[_s5])))) + ((ctx.values[_s1])))) * (1.0f))) * (0.333f))) * ((ctx.values[_s2])))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((((((((EelRuntime.rand(ctx, (ctx.values[_s4])))) - ((ctx.values[_s5])))) - ((ctx.values[_s1])))) * (1.0f))) * (0.25f))) * ((ctx.values[_s2])))) + (0.1f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((3.0f) - (((_t0 = (4.0f)) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, 0.4f, 0.4f) * 0.5f)) * (20.0f))) % _t0 : 0f))))));
}
}
public static final class P15 implements Eel.Program {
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
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xb");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
_s1 = ctx.slotFor("xb");
_s2 = ctx.slotFor("yb");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (1.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s0])) + (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (3.0f)) != 0f ? (1.0f) / _t0 : 0f)) * ((((EelRuntime.rand(ctx, 6.0f))) - (3.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (4.0f)) != 0f ? (1.0f) / _t1 : 0f)) * ((((EelRuntime.rand(ctx, 8.0f))) - (4.0f)))))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P19 implements Eel.Program {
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
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("tb");
_s2 = ctx.slotFor("ra");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s2]))))))))));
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
_s0 = ctx.slotFor("ra");
_s1 = ctx.slotFor("u");
_s2 = ctx.slotFor("tb");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (3.0f)) != 0f ? (3.14f) / _t0 : 0f)) * ((EelRuntime.rand(ctx, 6.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.rand(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.02f)))));
}
}
public static final class P22 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("tb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) == (2.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.02f)))));
}
}
}
