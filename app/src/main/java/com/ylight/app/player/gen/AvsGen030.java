package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen030 {
private AvsGen030() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/zamuz - spiritual.avs|F1.1|0", new P0());
m.put("Community Picks/zamuz - spiritual.avs|F1.1|1", new P1());
m.put("Community Picks/zamuz - spiritual.avs|F1.1|2", new P2());
m.put("Community Picks/zamuz - spiritual.avs|F1.1|3", new P3());
m.put("Community Picks/zamuz - spiritual.avs|F1.2|0", new P4());
m.put("Community Picks/zamuz - spiritual.avs|F1.2|1", new P5());
m.put("Community Picks/zamuz - spiritual.avs|F1.2|2", new P6());
m.put("Community Picks/zamuz - spiritual.avs|F1.2|3", new P7());
m.put("Community Picks/zamuz - spiritual.avs|F1.3|0", new P8());
m.put("Community Picks/zamuz - spiritual.avs|F1.3|1", new P9());
m.put("Community Picks/zamuz - spiritual.avs|F1.3|2", new P10());
m.put("Community Picks/zamuz - spiritual.avs|F1.3|3", new P11());
m.put("Community Picks/zamuz - spiritual.avs|F1.4|0", new P12());
m.put("Community Picks/zamuz - spiritual.avs|F1.4|1", new P13());
m.put("Community Picks/zamuz - spiritual.avs|F1.4|2", new P14());
m.put("Community Picks/zamuz - spiritual.avs|F2|0", new P15());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("sr");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (6.0f)) != 0f ? ((((((ctx.values[_s0])) * (1.5f))) - (0.75f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (6.0f)) != 0f ? (((0.7f) * ((ctx.values[_s2])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((ctx.values[_s4])) + ((((ctx.values[_s2])) * (10.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s8])))))) + ((((ctx.values[_s3])) * (((float) Math.cos((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s8])))))) - ((((ctx.values[_s3])) * (((float) Math.sin((ctx.values[_s8]))))))))));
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
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("sr");
_s2 = ctx.slotFor("ax");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("ay");
_s5 = ctx.slotFor("sy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + (((_t0 = (1.1f)) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (((_t1 = (1.1f)) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))))));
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
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("ax");
_s2 = ctx.slotFor("ay");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? (0.1f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (((_t3 = (2.0f)) != 0f ? (0.1f) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (((_t5 = (2.0f)) != 0f ? (0.1f) / _t5 : 0f))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("green");
_s6 = ctx.slotFor("red");
_s7 = ctx.slotFor("blue");
_s8 = ctx.slotFor("sr");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (6.0f)) != 0f ? ((((((ctx.values[_s0])) * (1.5f))) - (0.75f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (6.0f)) != 0f ? (((0.7f) * ((ctx.values[_s2])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((ctx.values[_s4])) + ((((ctx.values[_s2])) * (10.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s8])))))) + ((((ctx.values[_s3])) * (((float) Math.cos((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s8])))))) - ((((ctx.values[_s3])) * (((float) Math.sin((ctx.values[_s8]))))))))));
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
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("sr");
_s2 = ctx.slotFor("ax");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("ay");
_s5 = ctx.slotFor("sy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + (((_t0 = (1.1f)) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (((_t1 = (1.1f)) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))))));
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
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("ax");
_s2 = ctx.slotFor("ay");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? (0.1f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (((_t3 = (2.0f)) != 0f ? (0.1f) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (((_t5 = (2.0f)) != 0f ? (0.1f) / _t5 : 0f))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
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
private int _s9;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("sr");
_s9 = ctx.slotFor("y");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (6.0f)) != 0f ? ((((((ctx.values[_s0])) * (1.5f))) - (0.75f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (6.0f)) != 0f ? (((0.7f) * ((ctx.values[_s2])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((ctx.values[_s4])) + ((((ctx.values[_s2])) * (10.0f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s1])) * (((float) Math.sin((ctx.values[_s8])))))) + ((((ctx.values[_s3])) * (((float) Math.cos((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s1])) * (((float) Math.cos((ctx.values[_s8])))))) - ((((ctx.values[_s3])) * (((float) Math.sin((ctx.values[_s8]))))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("sr");
_s2 = ctx.slotFor("ax");
_s3 = ctx.slotFor("sx");
_s4 = ctx.slotFor("ay");
_s5 = ctx.slotFor("sy");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + (((_t0 = (1.1f)) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + (((_t1 = (1.1f)) != 0f ? ((ctx.values[_s5])) / _t1 : 0f))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("ax");
_s2 = ctx.slotFor("ay");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? (0.1f) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t2 : 0f)) - (((_t3 = (2.0f)) != 0f ? (0.1f) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (((_t5 = (2.0f)) != 0f ? (0.1f) / _t5 : 0f))))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 10.0f)));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("sr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = ((((((ctx.values[_s0])) * (0.2f))) + (3.0f)))) != 0f ? ((((ctx.values[_s0])) * (2.95f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((0.03f) * (((float) Math.sin((ctx.values[_s2]))))))))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
_s1 = ctx.slotFor("sr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ar");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (((_t1 = (2.0f)) != 0f ? (0.1f) / _t1 : 0f))))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((-((ctx.values[_s0])))) * (3.0f))) + (1.4f)))));
}
}
}
