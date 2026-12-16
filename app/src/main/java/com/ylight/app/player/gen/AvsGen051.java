package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen051 {
private AvsGen051() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.3|0", new P1());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.3|1", new P2());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.3|3", new P3());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.4|0", new P4());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.4|1", new P5());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F1.4|3", new P6());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F2|0", new P7());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F3.0|0", new P8());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F3.0|1", new P9());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F3.0|2", new P10());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F3.1|0", new P11());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F4|0", new P12());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F4|1", new P13());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F4|2", new P14());
m.put("Winamp 5 Picks/Tuggummi - Club Seizure (color enhanced mix).avs|F5|0", new P15());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (-((ctx.values[_s1]))))));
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
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rd");
_s3 = ctx.slotFor("xpos");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("ypos");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("clr");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))))))) * (0.275f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * (((float) Math.cos((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))))))) * (0.275f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((-((ctx.values[_s0])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gps");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
_s3 = ctx.slotFor("color");
_s4 = ctx.slotFor("clr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (0.35f)) ? 1f : 0f)) != 0f ? ((((((EelRuntime.rand(ctx, 200.0f))) * (0.01f))) - (1.0f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (0.35f)) ? 1f : 0f)) != 0f ? ((((((EelRuntime.rand(ctx, 200.0f))) * (0.01f))) - (1.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((EelRuntime.rand(ctx, 50.0f))) * (0.01f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("rd");
_s2 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 750.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 96.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("pi");
_s2 = ctx.slotFor("rd");
_s3 = ctx.slotFor("xpos");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("ypos");
_s6 = ctx.slotFor("y");
_s7 = ctx.slotFor("clr");
_s8 = ctx.slotFor("c");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s0])) * (((float) Math.sin((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))))))) * (0.275f))) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((ctx.values[_s0])) * (((float) Math.cos((((((ctx.values[_s0])) * ((ctx.values[_s1])))) * ((ctx.values[_s2])))))))) * (0.275f))) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((-((ctx.values[_s0])))) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (ctx.values[_s8]))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gps");
_s1 = ctx.slotFor("xpos");
_s2 = ctx.slotFor("ypos");
_s3 = ctx.slotFor("color");
_s4 = ctx.slotFor("clr");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (0.35f)) ? 1f : 0f)) != 0f ? ((((((EelRuntime.rand(ctx, 200.0f))) * (0.01f))) - (1.0f))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s0])) > (0.35f)) ? 1f : 0f)) != 0f ? ((((((EelRuntime.rand(ctx, 200.0f))) * (0.01f))) - (1.0f))) : ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s0])) > (0.1f)) ? 1f : 0f)) != 0f ? ((((EelRuntime.rand(ctx, 50.0f))) * (0.01f))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("rd");
_s2 = ctx.slotFor("pi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 750.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 96.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.975f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.975f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("cgt");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("rt");
_s8 = ctx.slotFor("cbt");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("gt");
_s11 = ctx.slotFor("crt");
_s12 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((EelRuntime.nz((ctx.values[_s0]))) ? 0f : 1f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.22f))) - (0.105f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) * (0.22f))) - (0.105f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s4])))))))) * (0.75f))) + ((((ctx.values[_s1])) * ((ctx.values[_s5])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s7])))))))) * (0.75f))) + ((((ctx.values[_s1])) * ((ctx.values[_s8])))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s10])))))))) * (0.75f))) + ((((ctx.values[_s1])) * ((ctx.values[_s11])))))) + (0.5f)))));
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
private int _s8;
private int _s9;
private int _s10;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
_s2 = ctx.slotFor("bt");
_s3 = ctx.slotFor("bts");
_s4 = ctx.slotFor("rt");
_s5 = ctx.slotFor("rts");
_s6 = ctx.slotFor("gt");
_s7 = ctx.slotFor("gts");
_s8 = ctx.slotFor("cgt");
_s9 = ctx.slotFor("cbt");
_s10 = ctx.slotFor("crt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.cos((ctx.values[_s6])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.cos((ctx.values[_s2])))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((float) Math.cos((ctx.values[_s4])))) * (0.2f)))));
}
}
public static final class P10 implements Eel.Program {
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
_s0 = ctx.slotFor("br");
_s1 = ctx.slotFor("bts");
_s2 = ctx.slotFor("gr");
_s3 = ctx.slotFor("gts");
_s4 = ctx.slotFor("rr");
_s5 = ctx.slotFor("rts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s2]), 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s4]), 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 101.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((EelRuntime.rand(ctx, 101.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.rand(ctx, 101.0f))) * (0.01f)))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.05f))) + (((((float) Math.sin((((ctx.values[_s0])) * (30.0f))))) * (0.05f)))))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("xt");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("yt");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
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
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xr");
_s1 = ctx.slotFor("yr");
_s2 = ctx.slotFor("xts");
_s3 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.rand(ctx, 100.0f))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.1f))) * (0.13f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s1]), 0.1f))) * (0.13f)))));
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
private int _s6;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("z");
_s3 = ctx.slotFor("z1");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("x1");
_s6 = ctx.slotFor("y1");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((ctx.values[_s0])) + ((((Math.abs((ctx.values[_s0])))) * (2.0f))))) - (1.25f))) + ((((((ctx.values[_s1])) * ((ctx.values[_s1])))) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((ctx.values[_s2])) < (0.15f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s2])) * (1.75f))) - (0.4f))) : ((-((ctx.values[_s2])))))) - ((((ctx.values[_s0])) * (0.9f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s1])) * (0.75f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t0 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s5])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t1 = ((ctx.values[_s3]))) != 0f ? ((ctx.values[_s6])) / _t1 : 0f))));
}
}
}
