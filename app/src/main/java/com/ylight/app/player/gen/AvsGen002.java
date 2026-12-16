package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen002 {
private AvsGen002() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.0.1|0", new P0());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.0.1|1", new P1());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.0.1|2", new P2());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.0.1|3", new P3());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.3|0", new P4());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.3|1", new P5());
m.put("Community Picks/Degnic - Fractal (slo-mo metallic) (u).avs|F1.3|2", new P6());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("z");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("pi");
_s4 = ctx.slotFor("t");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
_s7 = ctx.slotFor("w");
_s8 = ctx.slotFor("h");
_s9 = ctx.slotFor("x");
_s10 = ctx.slotFor("y");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((3.5f) - ((((EelRuntime.sgn((ctx.values[_s0])))) * (1.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.sin((((((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (2.0f))) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.cos((((((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (2.0f))) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((_t0 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s5])) / _t0 : 0f)) * (((_t1 = ((ctx.values[_s7]))) != 0f ? ((ctx.values[_s8])) / _t1 : 0f)))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((_t2 = ((ctx.values[_s1]))) != 0f ? ((ctx.values[_s6])) / _t2 : 0f)) * (0.9f)))));
}
}
public static final class P1 implements Eel.Program {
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
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("n");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("gts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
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
_s0 = ctx.slotFor("gts");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.35f, 0.15f))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.7f, 0.15f))) * (0.3f)))));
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
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("z");
_s2 = ctx.slotFor("x1");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("zz");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d0");
_s7 = ctx.slotFor("d");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("g");
_s10 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + (((((float) Math.cos((((ctx.values[_s1])) * (1.3f))))) * (0.42f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) + (((((float) Math.cos((((ctx.values[_s4])) * (1.3f))))) * (0.42f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s2])) * ((ctx.values[_s2])))) + ((((ctx.values[_s5])) * ((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s7])) * ((ctx.values[_s6])))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (2.0f))) + (((((float) Math.sin((ctx.values[_s9])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s3])) * ((ctx.values[_s3]))))))))) < (0.76f)) ? 1f : 0f))));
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
_s0 = ctx.slotFor("z");
_s1 = ctx.slotFor("z1");
_s2 = ctx.slotFor("zz");
_s3 = ctx.slotFor("z2");
_s4 = ctx.slotFor("g");
_s5 = ctx.slotFor("g1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) - (0.08f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) - (0.08f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.98f))) + ((ctx.values[_s5]))))));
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
_s0 = ctx.slotFor("z1");
_s1 = ctx.slotFor("z2");
_s2 = ctx.slotFor("g1");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 16.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 16.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 1.0f, 0.0f))) * (0.35f)))));
}
}
}
