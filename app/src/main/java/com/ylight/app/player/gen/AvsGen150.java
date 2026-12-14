package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen150 {
private AvsGen150() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.3|0", new P0());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.3|1", new P1());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.3|2", new P2());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.3|3", new P3());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.4|0", new P4());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.4|1", new P5());
m.put("Winamp 5 Picks/p-k - bumpy.avs|F1.4|2", new P6());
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("x1");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("y1");
_s4 = ctx.slotFor("pi");
_s5 = ctx.slotFor("yd");
_s6 = ctx.slotFor("xd");
_s7 = ctx.slotFor("d");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (2.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin(((((float) Math.cos((((((((ctx.values[_s2])) * (2.0f))) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * (((float) Math.cos((((((((ctx.values[_s0])) * (2.0f))) * ((ctx.values[_s4])))) + ((ctx.values[_s6])))))))))) * (0.45f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s7])) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((((ctx.values[_s7])) * ((ctx.values[_s3]))))))));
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
_s0 = ctx.slotFor("xd2");
_s1 = ctx.slotFor("xd2s");
_s2 = ctx.slotFor("yd2");
_s3 = ctx.slotFor("yd2s");
_s4 = ctx.slotFor("xd");
_s5 = ctx.slotFor("yd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.cos((((ctx.values[_s0])) + ((ctx.values[_s1])))))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((((ctx.values[_s2])) + ((ctx.values[_s3])))))) * (4.0f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xd2s");
_s1 = ctx.slotFor("yd2s");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (7.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (7.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) * (0.1f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("r1");
_s2 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.8f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1");
_s1 = ctx.slotFor("r1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.05f)))));
}
}
}
