package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen015 {
private AvsGen015() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Tonic - One More (BW Contest).avs|F0.1|0", new P0());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F0.1|3", new P1());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F3|0", new P2());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F3|1", new P3());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F3|2", new P4());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F6|0", new P5());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F6|1", new P6());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F6|2", new P7());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F6|3", new P8());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F9|0", new P9());
m.put("Community Picks/Tonic - One More (BW Contest).avs|F9|2", new P10());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("v");
_s3 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) - (0.5f))) * (0.14f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s2])) * (0.1f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((0.8f) + (((0.175f) * (((float) Math.cos((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) * (((0.8f) + (((0.175f) * (((float) Math.cos((ctx.values[_s1])))))))))) - (((0.1f) * ((Math.abs(((float) Math.cos((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.3f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.95f))) + (((_t0 = (5.0f)) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("dt");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) - (1.0f)))));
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
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t1");
_s4 = ctx.slotFor("dd");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("alpha");
_s7 = ctx.slotFor("r");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (2.0f)) != 0f ? (((float) Math.cos((ctx.values[_s1])))) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((_t1 = (2.0f)) != 0f ? (((float) Math.sin((ctx.values[_s3])))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t2 = (((((((_t3 = (8.0f)) != 0f ? (((float) Math.cos(((_t4 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t4 : 0f)))) / _t3 : 0f)) + (0.5f))) + (((_t5 = (4.0f)) != 0f ? ((ctx.values[_s4])) / _t5 : 0f))))) != 0f ? (((_t6 = ((((((((ctx.values[_s2])) * (((float) Math.cos((ctx.values[_s1])))))) + ((((ctx.values[_s0])) * (((float) Math.sin((ctx.values[_s1])))))))) + (1.45f)))) != 0f ? ((ctx.values[_s5])) / _t6 : 0f)) / _t2 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((2.0f) * (((float) Math.acos(EelRuntime.clamp(((1.5f) * ((ctx.values[_s5]))), -1f, 1f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (((_t7 = (2.0f)) != 0f ? ((ctx.values[_s1])) / _t7 : 0f))))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("t1");
_s3 = ctx.slotFor("dt1");
_s4 = ctx.slotFor("ddc");
_s5 = ctx.slotFor("dd");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.95f))) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s2])) * (0.9f))) + ((ctx.values[_s3])))) + ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s4])) < (3.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + (((_t0 = (2.0f)) != 0f ? (1.0f) / _t0 : 0f)))) : (((((((ctx.values[_s4])) < (6.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) - (((_t1 = (3.0f)) != 0f ? (1.0f) / _t1 : 0f)))) : (0.0f)))))));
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
_s0 = ctx.slotFor("dt");
_s1 = ctx.slotFor("dt1");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("ddc");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 80.0f))) / _t0 : 0f)) - (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 60.0f))) / _t1 : 0f)) - (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + (((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)))) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("dt");
_s2 = ctx.slotFor("t1");
_s3 = ctx.slotFor("t2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1.0f)));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > ((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))) ? 1f : 0f)) != 0f ? (((float) Math.cos((ctx.values[_s1])))) : (((float) Math.sin((ctx.values[_s1]))))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("o");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((_t0 = (8.0f)) != 0f ? (3.1415f) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (5.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (1.0f)))));
}
}
}
