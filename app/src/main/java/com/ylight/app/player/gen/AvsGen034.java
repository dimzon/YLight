package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen034 {
private AvsGen034() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F1.2.0|0", new P0());
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F1.2.0|1", new P1());
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F1.2.0|2", new P2());
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F1.2.0|3", new P3());
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F3|0", new P4());
m.put("Winamp 5 Picks/Degnic-Adrealine rush.avs|F5|0", new P5());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("u");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("tt");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
_s9 = ctx.slotFor("z1");
_s10 = ctx.slotFor("red");
_s11 = ctx.slotFor("blue");
_s12 = ctx.slotFor("green");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (1000.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.cos((((((((ctx.values[_s3])) * (30.0f))) + ((ctx.values[_s4])))) + (((((_t0 = (30.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f)) * (0.1f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.cos((((ctx.values[_s3])) + ((((ctx.values[_s6])) * (0.2f))))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sin((((ctx.values[_s3])) + ((((ctx.values[_s6])) * (0.2f))))))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.cos((((((ctx.values[_s1])) * ((ctx.values[_s2])))) + ((ctx.values[_s6])))))) * (0.3f))) + (((((_t1 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t1 : 0f)) * (0.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) * ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((_t2 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t2 : 0f)) * (0.5f))) + (((((float) Math.cos((ctx.values[_s4])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((1.0f) - ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", 0.6f)));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("t1");
_s2 = ctx.slotFor("tt");
_s3 = ctx.slotFor("t2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - ((ctx.values[_s3]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t1");
_s1 = ctx.slotFor("t2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.15f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.3f, 0.1f))) * (0.15f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 200.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * (((((1.0f) - (((float) Math.sin((ctx.values[_s0])))))) + (0.6f))))) * (0.1f)))))) * (0.7f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.4f))) + (0.015f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) * (0.4f))) + (0.015f)))));
}
}
}
