package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen090 {
private AvsGen090() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/new taste.avs|F0.1|0", new P0());
m.put("Winamp 5 Picks/new taste.avs|F0.1|1", new P1());
m.put("Winamp 5 Picks/new taste.avs|F0.1|2", new P2());
m.put("Winamp 5 Picks/new taste.avs|F0.1|3", new P3());
m.put("Winamp 5 Picks/new taste.avs|F0.2|0", new P4());
m.put("Winamp 5 Picks/new taste.avs|F0.2|1", new P5());
m.put("Winamp 5 Picks/new taste.avs|F0.2|2", new P6());
m.put("Winamp 5 Picks/new taste.avs|F0.2|3", new P7());
m.put("Winamp 5 Picks/new taste.avs|F0.4|0", new P8());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("q");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("rv");
_s6 = ctx.slotFor("rseek2");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("gv");
_s9 = ctx.slotFor("gseek2");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bv");
_s12 = ctx.slotFor("bseek2");
_s13 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) + (0.3f))) * (((float) Math.cos((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((_t1 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)) + (0.3f))) * (((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((_t2 = ((ctx.values[_s4]))) != 0f ? ((((ctx.values[_s0])) * (16.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (((3.14159f) * (2.0f)))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) - (((3.14159f) * (2.0f))))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s5])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s6])) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s9])) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s11])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s12])) * ((ctx.values[_s0]))))))));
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
_s0 = ctx.slotFor("rv");
_s1 = ctx.slotFor("rseek");
_s2 = ctx.slotFor("gv");
_s3 = ctx.slotFor("gseek");
_s4 = ctx.slotFor("bv");
_s5 = ctx.slotFor("bseek");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.9f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rseek");
_s1 = ctx.slotFor("gseek");
_s2 = ctx.slotFor("bseek");
_s3 = ctx.slotFor("rseek2");
_s4 = ctx.slotFor("gseek2");
_s5 = ctx.slotFor("bseek2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t5 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t5 : 0f))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("q");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("q");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("rv");
_s6 = ctx.slotFor("rseek2");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("gv");
_s9 = ctx.slotFor("gseek2");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("bv");
_s12 = ctx.slotFor("bseek2");
_s13 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t0 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) + (0.3f))) * (((float) Math.cos((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((_t1 = (4.0f)) != 0f ? ((ctx.values[_s0])) / _t1 : 0f)) + (0.3f))) * (((float) Math.sin((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((_t2 = ((ctx.values[_s4]))) != 0f ? ((((ctx.values[_s0])) * (16.0f))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) > (((3.14159f) * (2.0f)))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) - (((3.14159f) * (2.0f))))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s5])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s6])) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s9])) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((ctx.values[_s11])) * (((1.0f) - ((ctx.values[_s0])))))) + ((((ctx.values[_s12])) * ((ctx.values[_s0]))))))));
}
}
public static final class P5 implements Eel.Program {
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
_s0 = ctx.slotFor("rv");
_s1 = ctx.slotFor("rseek");
_s2 = ctx.slotFor("gv");
_s3 = ctx.slotFor("gseek");
_s4 = ctx.slotFor("bv");
_s5 = ctx.slotFor("bseek");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.9f))) + ((((ctx.values[_s1])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (0.9f))) + ((((ctx.values[_s3])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.9f))) + ((((ctx.values[_s5])) * (0.1f)))))));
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
_s0 = ctx.slotFor("rseek");
_s1 = ctx.slotFor("gseek");
_s2 = ctx.slotFor("bseek");
_s3 = ctx.slotFor("rseek2");
_s4 = ctx.slotFor("gseek2");
_s5 = ctx.slotFor("bseek2");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t5 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t5 : 0f))));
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
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("q");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (3.14159f)) != 0f ? (((float) Math.sin((((ctx.values[_s0])) * (3.14159f))))) / _t0 : 0f))));
}
}
}
