package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen049 {
private AvsGen049() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.2|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.2|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.2|2", new P2());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.2|3", new P3());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.3|0", new P4());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.3|1", new P5());
m.put("Winamp 5 Picks/Tuggummi - Odour Control.avs|F1.3|2", new P6());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("g");
_s4 = ctx.slotFor("syt");
_s5 = ctx.slotFor("st");
_s6 = ctx.slotFor("ct");
_s7 = ctx.slotFor("x");
_s8 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (EelRuntime.visBandAvg(ctx.wave, ((((((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) + ((ctx.values[_s2])))))) * (0.5f))) + (0.5f)), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((((((ctx.values[_s0])) * (3.0f))) - (1.5f))) - ((ctx.values[_s4])))) * ((ctx.values[_s5])))) + ((((ctx.values[_s3])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((((((ctx.values[_s0])) * (3.0f))) - (1.5f))) + ((ctx.values[_s4])))) * ((ctx.values[_s6])))) - ((((ctx.values[_s3])) * ((ctx.values[_s5]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("yt");
_s1 = ctx.slotFor("yts");
_s2 = ctx.slotFor("w");
_s3 = ctx.slotFor("h");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("syt");
_s6 = ctx.slotFor("rt");
_s7 = ctx.slotFor("rts");
_s8 = ctx.slotFor("st");
_s9 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.sqrt(Math.max(0f, (((ctx.values[_s2])) + ((ctx.values[_s3]))))))) * (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.sin((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.cos((ctx.values[_s6]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("yts");
_s1 = ctx.slotFor("rts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.09f, 0.06f))) * (0.1f)))));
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
private int _s11;
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("d1");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("sxta");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("syta");
_s7 = ctx.slotFor("asp1");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("z");
_s10 = ctx.slotFor("yt");
_s11 = ctx.slotFor("sxtb");
_s12 = ctx.slotFor("asp2");
_s13 = ctx.slotFor("sytb");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) * (1.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) + ((ctx.values[_s6])))) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s3])))) + ((EelRuntime.sqr((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan2((ctx.values[_s3]), (ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) + ((ctx.values[_s1])))) - ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * ((ctx.values[_s9])))) + (((((float) Math.sin((((((ctx.values[_s5])) * (20.0f))) + ((ctx.values[_s10])))))) * (0.0055f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((ctx.values[_s8])))) * ((ctx.values[_s0])))) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((float) Math.cos((ctx.values[_s8])))) * ((ctx.values[_s0])))) * ((ctx.values[_s12])))) - ((ctx.values[_s13]))))));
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
private int _s12;
private int _s13;
private int _s14;
private int _s15;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("h");
_s2 = ctx.slotFor("asp1");
_s3 = ctx.slotFor("asp2");
_s4 = ctx.slotFor("yt");
_s5 = ctx.slotFor("yts");
_s6 = ctx.slotFor("p");
_s7 = ctx.slotFor("z");
_s8 = ctx.slotFor("xt");
_s9 = ctx.slotFor("xts");
_s10 = ctx.slotFor("yt2");
_s11 = ctx.slotFor("yts2");
_s12 = ctx.slotFor("sxta");
_s13 = ctx.slotFor("syta");
_s14 = ctx.slotFor("sxtb");
_s15 = ctx.slotFor("sytb");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s0]))) != 0f ? ((ctx.values[_s1])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t1 = ((ctx.values[_s2]))) != 0f ? (1.0f) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.925f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.95f) - ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((float) Math.sin((ctx.values[_s8])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((float) Math.sin((ctx.values[_s4])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s12])) * (1.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s13])) * (1.05f)))));
}
}
public static final class P6 implements Eel.Program {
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
_s1 = ctx.slotFor("yts");
_s2 = ctx.slotFor("p");
_s3 = ctx.slotFor("xts");
_s4 = ctx.slotFor("yts2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 51.0f))) - (25.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.01f, 0.02f) * 0.5f)) * (0.15f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.09f, 0.06f))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.15f, 0.1f))) * (0.1f)))));
}
}
}
