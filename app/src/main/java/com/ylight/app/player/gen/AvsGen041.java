package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen041 {
private AvsGen041() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.3|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.3|1", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.3|3", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.4|0", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.4|1", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.4|3", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F1.6|0", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F3|0", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F3|1", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Chinook.avs|F3|2", new P9());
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
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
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
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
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
public static final class P4 implements Eel.Program {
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
public static final class P5 implements Eel.Program {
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
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.sqr(((float) Math.sin((((((ctx.values[_s0])) * (2.0f))) + (2.0f)))))))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xm");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("ym");
_s4 = ctx.slotFor("d");
_s5 = ctx.slotFor("r");
_s6 = ctx.slotFor("r1");
_s7 = ctx.slotFor("r2");
_s8 = ctx.slotFor("d1");
_s9 = ctx.slotFor("r3");
_s10 = ctx.slotFor("d2");
_s11 = ctx.slotFor("r4");
_s12 = ctx.slotFor("alpha");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s2])) * ((ctx.values[_s2])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((float) Math.atan2((ctx.values[_s0]), (ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t0 = (((1.0f) + ((ctx.values[_s4]))))) != 0f ? ((ctx.values[_s4])) / _t0 : 0f)) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.cos((((ctx.values[_s5])) + ((ctx.values[_s7])))))) * (((float) Math.sin((((((ctx.values[_s4])) * (2.0f))) + ((ctx.values[_s8]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.sin((((((ctx.values[_s5])) * (2.0f))) + ((ctx.values[_s9])))))) * (((float) Math.cos((((ctx.values[_s4])) + ((ctx.values[_s10]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.66f) + (((((float) Math.sin((((((((ctx.values[_s5])) * (4.0f))) + ((ctx.values[_s11])))) + (((float) Math.sin((((((ctx.values[_s4])) * (2.0f))) + ((ctx.values[_s7])))))))))) * (0.33f)))))));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1");
_s1 = ctx.slotFor("d1r");
_s2 = ctx.slotFor("d2");
_s3 = ctx.slotFor("d2r");
_s4 = ctx.slotFor("r1");
_s5 = ctx.slotFor("r1r");
_s6 = ctx.slotFor("r2");
_s7 = ctx.slotFor("r2r");
_s8 = ctx.slotFor("r3");
_s9 = ctx.slotFor("r3r");
_s10 = ctx.slotFor("x1");
_s11 = ctx.slotFor("xm");
_s12 = ctx.slotFor("y1");
_s13 = ctx.slotFor("ym");
_s14 = ctx.slotFor("x1r");
_s15 = ctx.slotFor("y1r");
_s16 = ctx.slotFor("x1c");
_s17 = ctx.slotFor("y1c");
_s18 = ctx.slotFor("r4");
_s19 = ctx.slotFor("r4r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((float) Math.sin((ctx.values[_s10])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.sin((ctx.values[_s12])))) * (0.4f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s14])) * (0.9f))) + ((((ctx.values[_s16])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) * (0.9f))) + ((((ctx.values[_s17])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((ctx.values[_s19]))))));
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
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d1r");
_s1 = ctx.slotFor("d2r");
_s2 = ctx.slotFor("r1r");
_s3 = ctx.slotFor("r2r");
_s4 = ctx.slotFor("r3r");
_s5 = ctx.slotFor("r4r");
_s6 = ctx.slotFor("x1c");
_s7 = ctx.slotFor("y1c");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 25.0f))) / _t2 : 0f)) - (0.125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t3 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.35f, 0.0f))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t5 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.25f, 0.0f))) / _t5 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((_t6 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.05f, 0.0f))) / _t6 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t7 = (8.0f)) != 0f ? ((EelRuntime.visBandAvg(ctx.wave, 0.15f, 0.0f))) / _t7 : 0f))));
}
}
}
