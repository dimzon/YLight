package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen076 {
private AvsGen076() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - superscope love.avs|F2|0", new P0());
m.put("Winamp 5 Picks/justin - superscope love.avs|F2|1", new P1());
m.put("Winamp 5 Picks/justin - superscope love.avs|F2|2", new P2());
m.put("Winamp 5 Picks/justin - superscope love.avs|F2|3", new P3());
m.put("Winamp 5 Picks/justin - superscope love.avs|F3|0", new P4());
m.put("Winamp 5 Picks/justin - superscope love.avs|F3|1", new P5());
m.put("Winamp 5 Picks/justin - superscope love.avs|F3|2", new P6());
m.put("Winamp 5 Picks/justin - superscope love.avs|F3|3", new P7());
m.put("Winamp 5 Picks/justin - superscope love.avs|F4|0", new P8());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("q");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t2 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t3 = (4.0f)) != 0f ? ((ctx.values[_s7])) / _t3 : 0f))));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("q");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((1.0f) * (0.2f))) + ((((ctx.values[_s0])) * (0.8f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (-(1.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 32.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("v");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("q");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (4.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t1 = ((ctx.values[_s2]))) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t2 = (4.0f)) != 0f ? ((ctx.values[_s7])) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t3 = (2.0f)) != 0f ? ((ctx.values[_s7])) / _t3 : 0f))));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("q");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((1.0f) * (0.2f))) + ((((ctx.values[_s0])) * (0.8f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 32.0f)));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.99f) * (((float) Math.atan((ctx.values[_s0])))))) * (((0.9f) + (((0.1f) * (((float) Math.cos((ctx.values[_s1]))))))))))));
}
}
}
