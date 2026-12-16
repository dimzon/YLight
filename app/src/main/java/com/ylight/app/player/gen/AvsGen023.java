package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen023 {
private AvsGen023() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/duo - warm freeform.avs|F1.1.1|0", new P0());
m.put("Community Picks/duo - warm freeform.avs|F1.1.1|2", new P1());
m.put("Community Picks/duo - warm freeform.avs|F1.1.1|3", new P2());
m.put("Community Picks/duo - warm freeform.avs|F1.1.2|0", new P3());
m.put("Community Picks/duo - warm freeform.avs|F1.1.3|0", new P4());
m.put("Community Picks/duo - warm freeform.avs|F1.1.3|1", new P5());
m.put("Community Picks/duo - warm freeform.avs|F1.1.3|2", new P6());
m.put("Community Picks/duo - warm freeform.avs|F1.3|0", new P7());
m.put("Community Picks/duo - warm freeform.avs|F1.3|1", new P8());
m.put("Community Picks/duo - warm freeform.avs|F1.3|2", new P9());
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
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("col");
_s4 = ctx.slotFor("r1");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("green");
_s7 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.999f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((EelRuntime.visBandAvg(ctx.spec, 0.2f, 0.0f) * 0.5f)) > (0.1f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) != 0f ? ((((ctx.values[_s3])) != 0f ? (0.0f) : (1.0f))) : ((((ctx.values[_s3])) != 0f ? (1.0f) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) != 0f ? ((((ctx.values[_s3])) != 0f ? (1.0f) : (0.0f))) : ((((ctx.values[_s3])) != 0f ? (0.0f) : (1.0f)))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bc");
_s1 = ctx.slotFor("r1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) == (15.0f)) ? 1f : 0f)) != 0f ? ((-(15.0f))) : ((((ctx.values[_s0])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) < (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.05f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("pfx");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("pfy");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("rs");
_s7 = ctx.slotFor("rc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((((((ctx.values[_s0])) * (((float) Math.sin((((((ctx.values[_s1])) * (2.0f))) + ((ctx.values[_s2])))))))) * (((float) Math.cos((((((ctx.values[_s3])) * (2.0f))) + ((ctx.values[_s4])))))))) * (0.1f))) + ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((float) Math.sin(((((float) Math.sin((((ctx.values[_s6])) - ((ctx.values[_s7])))))) + ((ctx.values[_s2])))))) * (0.1f)))))));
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
_s0 = ctx.slotFor("pfx");
_s1 = ctx.slotFor("pbx");
_s2 = ctx.slotFor("pfy");
_s3 = ctx.slotFor("pby");
_s4 = ctx.slotFor("pf");
_s5 = ctx.slotFor("pbr");
_s6 = ctx.slotFor("rs");
_s7 = ctx.slotFor("rc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) - ((((ctx.values[_s0])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s2])) + ((ctx.values[_s3])))) - ((((ctx.values[_s2])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) + ((ctx.values[_s5])))) - ((((ctx.values[_s4])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sin((((ctx.values[_s4])) * (0.2f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((float) Math.cos((((ctx.values[_s4])) * (0.2f)))))));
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
_s0 = ctx.slotFor("pbx");
_s1 = ctx.slotFor("pby");
_s2 = ctx.slotFor("pbr");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 20.0f))) / _t2 : 0f)) - (0.05f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("pf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((ctx.values[_s1])) * (0.2f)))))));
}
}
public static final class P8 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pf");
_s1 = ctx.slotFor("pbr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + ((ctx.values[_s1])))) - ((((ctx.values[_s0])) * (0.1f)))))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("pbr");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
}
