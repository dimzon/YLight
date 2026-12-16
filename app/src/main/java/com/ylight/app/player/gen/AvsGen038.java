package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen038 {
private AvsGen038() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|H1.2|frame", new P4());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|H1.3|frame", new P5());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.5|0", new P6());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.5|1", new P7());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.5|2", new P8());
m.put("Winamp 5 Picks/L1quid - Take the Veil.avs|F1.5|3", new P9());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos(((((2.0f) * ((ctx.values[_s0])))) + ((ctx.values[_s1])))))) * (0.9f))) * ((((((ctx.values[_s2])) * (0.5f))) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + ((ctx.values[_s1])))))) * (0.9f))) * ((((((ctx.values[_s2])) * (0.5f))) + (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (Math.abs((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("$PI");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((0.9f) * ((ctx.values[_s1])))) + (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) > ((((ctx.values[_s2])) * (2.0f)))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) - ((((ctx.values[_s2])) * (2.0f))))) : ((ctx.values[_s0]))))));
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
_s0 = ctx.slotFor("sc");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("reg00");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s2, "=", 1.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("dt");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("sc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg00");
_s1 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s0])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("reg00");
_s1 = ctx.slotFor("enabled");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.globals != null ? ctx.globals.regs[0] : ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 1, 0, _s0, "=", 0.0f)));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dr");
_s1 = ctx.slotFor("speed");
_s2 = ctx.slotFor("dx");
_s3 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s0])))) * ((ctx.values[_s1]))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("$PI");
_s1 = ctx.slotFor("dr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) * ((ctx.values[_s0]))))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("speed");
_s1 = ctx.slotFor("$PI");
_s2 = ctx.slotFor("dr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.05f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 200.0f))) / _t0 : 0f)) * ((ctx.values[_s1]))))));
}
}
}
