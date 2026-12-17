package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen077 {
private AvsGen077() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.0|3", new P3());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.1|0", new P4());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.2|0", new P5());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.2|1", new P6());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F1.2|2", new P7());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F2|0", new P8());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F2|1", new P9());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F2|2", new P10());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F2|3", new P11());
m.put("Winamp 5 Picks/justin - the landscape is killing me (wa5remix).avs|F3|0", new P12());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) - (0.5f))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) * (0.3f))) + ((ctx.values[_s3]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rv");
_s1 = ctx.slotFor("red");
_s2 = ctx.slotFor("gv");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("bv");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("bseek");
_s7 = ctx.slotFor("gseek");
_s8 = ctx.slotFor("rseek");
_s9 = ctx.slotFor("p");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s6])) * (0.1f))) + ((((ctx.values[_s4])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s7])) * (0.1f))) + ((((ctx.values[_s2])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s8])) * (0.1f))) + ((((ctx.values[_s0])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) * (0.97f)))));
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
_s0 = ctx.slotFor("bseek");
_s1 = ctx.slotFor("gseek");
_s2 = ctx.slotFor("rseek");
_s3 = ctx.slotFor("p");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((0.1f) + (((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 90.0f))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.1f) + (((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 90.0f))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.1f) + (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 90.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (10.0f)) != 0f ? ((((EelRuntime.rand(ctx, 5.0f))) - (2.5f))) / _t3 : 0f))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (6.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((ctx.values[_s0])))) - (0.01f))) + (((((float) Math.cos((((ctx.values[_s1])) * (16.0f))))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) - (0.03f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("seekd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("w");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("h");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("seekd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t0 = (32.0f)) != 0f ? (((((float) Math.sin((((ctx.values[_s0])) * (3.0f))))) * ((ctx.values[_s1])))) / _t0 : 0f)) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((_t1 = (32.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f)) * (((float) Math.cos((ctx.values[_s0])))))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("seekd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (8.0f)) != 0f ? (3.14159f) / _t0 : 0f))))));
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
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.atan((ctx.values[_s0])))) * (((float) Math.cos((ctx.values[_s1]))))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.98f)))));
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
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (2.5f)) != 0f ? (3.14159f) / _t0 : 0f))));
}
}
public static final class P11 implements Eel.Program {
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
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("red");
_s1 = ctx.slotFor("green");
_s2 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (5.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (6.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (7.0f)))));
}
}
}
