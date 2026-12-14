package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen155 {
private AvsGen155() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/zxe-Urantia.avs|F1.0.2|0", new P0());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F1.0.2|3", new P1());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F1.0.3|0", new P2());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F1.0.3|3", new P3());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F1.2|1", new P5());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F5|0", new P6());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F5|1", new P7());
m.put("Winamp 5 Picks/zxe-Urantia.avs|F5|2", new P8());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
public static final class P1 implements Eel.Program {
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
public static final class P2 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P5 implements Eel.Program {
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("t1");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.abs((ctx.values[_s0])))) + (((_t0 = (2.0f)) != 0f ? (((((_t1 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t1 : 0f)) * (((float) Math.sin((ctx.values[_s2])))))) / _t0 : 0f)))) + (((_t2 = (2.0f)) != 0f ? (((((_t3 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t3 : 0f)) * (((float) Math.cos((ctx.values[_s4])))))) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (2.9f))) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (Math.min((ctx.values[_s0]), 0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s0])))) - (((1.0f) * ((ctx.values[_s0])))))) + (0.3f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("gt");
_s2 = ctx.slotFor("t1");
_s3 = ctx.slotFor("gr");
_s4 = ctx.slotFor("bt");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.011f))) + (((_t0 = (5.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (0.05f))) + (((_t1 = (5.0f)) != 0f ? ((ctx.values[_s3])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 1.0f)));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("v");
_s1 = ctx.slotFor("gt");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("bt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, ((0.3f) * ((ctx.values[_s0]))), ((0.1f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.visBandAvg(ctx.wave, ((0.2f) * ((ctx.values[_s0]))), ((0.1f) * ((ctx.values[_s0]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.1f)));
}
}
}
