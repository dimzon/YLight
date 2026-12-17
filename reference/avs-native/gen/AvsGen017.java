package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen017 {
private AvsGen017() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Zamuz - Explosive Virus.avs|F1.3|0", new P0());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F2.2|0", new P1());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F2.2|3", new P2());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F2.3|0", new P3());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F2.3|3", new P4());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F2.4|0", new P5());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F4|0", new P6());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F4|1", new P7());
m.put("Community Picks/Zamuz - Explosive Virus.avs|F4|2", new P8());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (1.035f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("x");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin(((_t0 = (3.0f)) != 0f ? ((-((ctx.values[_s0])))) / _t0 : 0f)))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * (2.0f))) - (1.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("x");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sin(((_t0 = (3.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * (2.0f))) - (1.0f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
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
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("yd");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("xd");
_s4 = ctx.slotFor("z");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("rd");
_s7 = ctx.slotFor("d");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((ctx.values[_s0])) * (4.0f))) + ((((ctx.values[_s1])) * (7.0f))))))) + (((float) Math.sin((((((ctx.values[_s2])) * (4.0f))) + ((((ctx.values[_s3])) * (7.0f))))))))) + (9.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t0 = ((ctx.values[_s4]))) != 0f ? ((ctx.values[_s7])) / _t0 : 0f)) * (3.4f)))));
}
}
public static final class P7 implements Eel.Program {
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
_s0 = ctx.slotFor("ax");
_s1 = ctx.slotFor("xd");
_s2 = ctx.slotFor("ay");
_s3 = ctx.slotFor("yd");
_s4 = ctx.slotFor("ar");
_s5 = ctx.slotFor("rd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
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
_s0 = ctx.slotFor("ax");
_s1 = ctx.slotFor("ay");
_s2 = ctx.slotFor("ar");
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
}
