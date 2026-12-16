package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen043 {
private AvsGen043() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.0|0", new P0());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.1.0|0", new P1());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.1.0|1", new P2());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.1.0|2", new P3());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.1.0|3", new P4());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.3|0", new P5());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.3|1", new P6());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.3|3", new P7());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.4|0", new P8());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.4|1", new P9());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.4|3", new P10());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.5|0", new P11());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.5|1", new P12());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.5|3", new P13());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.6|0", new P14());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.6|1", new P15());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.0.6|3", new P16());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.1|0", new P17());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.4|0", new P18());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.4|1", new P19());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F1.4|2", new P20());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F2|0", new P21());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F2|1", new P22());
m.put("Winamp 5 Picks/S_KuPeRS - Inverse Kinetics.avs|F2|2", new P23());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.95f)))));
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
private int _s6;
private int _s7;
private int _s8;
private int _s9;
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("b2");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("pi");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("red");
_s9 = ctx.slotFor("blue");
_s10 = ctx.slotFor("green");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s2])) * ((ctx.values[_s3])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s4])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t0 = (5.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s4])) * (2.0f))) + ((ctx.values[_s7])))))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", 0.62f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((0.22f) + (((_t1 = (10.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s4])) * (2.0f))) + ((ctx.values[_s7])))))) / _t1 : 0f))))));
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
_s0 = ctx.slotFor("b1");
_s1 = ctx.slotFor("b2");
_s2 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.95f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((2.0f) - ((((ctx.values[_s0])) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.05f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("b1");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (0.05f)) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s0]))))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 20.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("spec");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (21.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.atan2((ctx.values[_s6]), (ctx.values[_s4])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((_t1 = (2.0f)) != 0f ? ((ctx.values[_s8])) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s8])) * ((ctx.values[_s5])))) * (2.0f)))));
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
_s1 = ctx.slotFor("count");
_s2 = ctx.slotFor("Frames");
_s3 = ctx.slotFor("specf");
_s4 = ctx.slotFor("spec");
_s5 = ctx.slotFor("specd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) == ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s3]), 0.0f) * 0.5f)) - ((ctx.values[_s4])))) / _t0 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("frames");
_s3 = ctx.slotFor("specf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 51.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.05f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("spec");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (21.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.atan2((ctx.values[_s6]), (ctx.values[_s4])))) + ((ctx.values[_s7])))) + (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s8])) * ((ctx.values[_s5])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("count");
_s2 = ctx.slotFor("Frames");
_s3 = ctx.slotFor("specf");
_s4 = ctx.slotFor("spec");
_s5 = ctx.slotFor("specd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) == ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s3]), 0.0f) * 0.5f)) - ((ctx.values[_s4])))) / _t0 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("frames");
_s3 = ctx.slotFor("specf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 51.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.1f)));
}
}
public static final class P11 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("spec");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (21.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.atan2((ctx.values[_s6]), (ctx.values[_s4])))) + ((ctx.values[_s7])))) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s8])) * ((ctx.values[_s5])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
}
}
public static final class P12 implements Eel.Program {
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
_s1 = ctx.slotFor("count");
_s2 = ctx.slotFor("Frames");
_s3 = ctx.slotFor("specf");
_s4 = ctx.slotFor("spec");
_s5 = ctx.slotFor("specd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) == ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s3]), 0.0f) * 0.5f)) - ((ctx.values[_s4])))) / _t0 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("frames");
_s3 = ctx.slotFor("specf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 51.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.15f)));
}
}
public static final class P14 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("pi");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("spec");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (10.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * ((ctx.values[_s2])))) * (21.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1])))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s4])) * ((ctx.values[_s4])))) + ((((ctx.values[_s6])) * ((ctx.values[_s6])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.atan2((ctx.values[_s6]), (ctx.values[_s4])))) + ((ctx.values[_s7])))) - (((_t1 = (2.0f)) != 0f ? ((ctx.values[_s2])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sin((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s3])))) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((1.0f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((ctx.values[_s8])) * ((ctx.values[_s5])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s8])) * (((1.0f) - ((ctx.values[_s5]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
}
}
public static final class P15 implements Eel.Program {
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
_s1 = ctx.slotFor("count");
_s2 = ctx.slotFor("Frames");
_s3 = ctx.slotFor("specf");
_s4 = ctx.slotFor("spec");
_s5 = ctx.slotFor("specd");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.025f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s1])) == ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s1])) + (1.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s1])) == (0.0f)) ? 1f : 0f)) != 0f ? (((_t0 = ((ctx.values[_s2]))) != 0f ? ((((EelRuntime.visBandAvg(ctx.spec, (ctx.values[_s3]), 0.0f) * 0.5f)) - ((ctx.values[_s4])))) / _t0 : 0f)) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
}
}
public static final class P16 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("frames");
_s3 = ctx.slotFor("specf");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 51.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.2f)));
}
}
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("r1");
_s3 = ctx.slotFor("alpha");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((float) Math.sin((((((((ctx.values[_s0])) * (3.0f))) + ((((ctx.values[_s1])) * (2.0f))))) + ((ctx.values[_s2])))))) * (3.0f)))));
}
}
public static final class P19 implements Eel.Program {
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
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r1r");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t0 : 0f)) - (0.05f)))));
}
}
public static final class P21 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("x1");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("sy");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("cz");
_s7 = ctx.slotFor("sz");
_s8 = ctx.slotFor("d");
_s9 = ctx.slotFor("dm");
_s10 = ctx.slotFor("r");
_s11 = ctx.slotFor("xm");
_s12 = ctx.slotFor("ym");
_s13 = ctx.slotFor("d1");
_s14 = ctx.slotFor("d2");
_s15 = ctx.slotFor("r1");
_s16 = ctx.slotFor("r2");
_s17 = ctx.slotFor("dd");
_s18 = ctx.slotFor("alpha");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s2])) * ((ctx.values[_s6])))) - ((((ctx.values[_s5])) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s2])) * ((ctx.values[_s7])))) + ((((ctx.values[_s5])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sqrt(Math.max(0f, (((((ctx.values[_s0])) * ((ctx.values[_s0])))) + ((((ctx.values[_s3])) * ((ctx.values[_s3])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((float) Math.sin((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) + ((ctx.values[_s11])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) + ((ctx.values[_s12])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((((ctx.values[_s0])) - ((ctx.values[_s11])))))) + ((EelRuntime.sqr((((ctx.values[_s3])) - ((ctx.values[_s12])))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.atan2((((ctx.values[_s0])) + ((ctx.values[_s11]))), (((ctx.values[_s3])) + ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.atan2((((ctx.values[_s0])) - ((ctx.values[_s11]))), (((ctx.values[_s3])) - ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((_t0 = ((ctx.values[_s13]))) != 0f ? (1.0f) / _t0 : 0f)) * (0.05f))) + (((((_t1 = ((ctx.values[_s14]))) != 0f ? (1.0f) / _t1 : 0f)) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s15])) + ((ctx.values[_s16]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((float) Math.sin((ctx.values[_s10])))) * ((ctx.values[_s8])))) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.cos((ctx.values[_s10])))) * ((ctx.values[_s8])))) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((float) Math.log(Math.max(1e-12f, ((_t2 = ((ctx.values[_s8]))) != 0f ? (1.0f) / _t2 : 0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((1.0f) * ((ctx.values[_s17])))) - (((((((ctx.values[_s9])) < (0.07f)) ? 1f : 0f)) != 0f ? (1.0f) : ((((Math.abs((ctx.values[_s8])))) * (1.05f)))))))));
}
}
public static final class P22 implements Eel.Program {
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
_s0 = ctx.slotFor("rx");
_s1 = ctx.slotFor("rxo");
_s2 = ctx.slotFor("s");
_s3 = ctx.slotFor("ry");
_s4 = ctx.slotFor("ryo");
_s5 = ctx.slotFor("rz");
_s6 = ctx.slotFor("rzo");
_s7 = ctx.slotFor("cx");
_s8 = ctx.slotFor("sy");
_s9 = ctx.slotFor("cz");
_s10 = ctx.slotFor("sz");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s2])) * ((((ctx.values[_s1])) * (0.9f))))) + (((((1.0f) - ((ctx.values[_s2])))) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((1.0f) - ((ctx.values[_s2])))) * ((((ctx.values[_s4])) * (0.9f))))) + ((((ctx.values[_s2])) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.cos((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos((ctx.values[_s3])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((float) Math.sin((ctx.values[_s5]))))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("rxo");
_s2 = ctx.slotFor("ryo");
_s3 = ctx.slotFor("rzo");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 25.0f))) / _t0 : 0f)) - (0.125f))))) + (((((1.0f) - ((ctx.values[_s0])))) * (((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t1 : 0f)) - (0.05f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((1.0f) - ((ctx.values[_s0])))) * (((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 25.0f))) / _t2 : 0f)) - (0.125f))))) + ((((ctx.values[_s0])) * (((((_t3 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t3 : 0f)) - (0.05f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (0.05f)))));
}
}
}
