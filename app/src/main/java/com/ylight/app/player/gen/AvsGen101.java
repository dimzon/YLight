package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen101 {
private AvsGen101() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.0|3", new P3());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.3|0", new P4());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.3|1", new P5());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F1.3|3", new P6());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F2|0", new P7());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F2|1", new P8());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F2|2", new P9());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F2|3", new P10());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F5|2", new P13());
m.put("Winamp 5 Picks/UnConeD -Zero-G Maze III.avs|F5|3", new P14());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("px");
_s2 = ctx.slotFor("py");
_s3 = ctx.slotFor("s");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("t");
_s7 = ctx.slotFor("hu");
_s8 = ctx.slotFor("cv");
_s9 = ctx.slotFor("red");
_s10 = ctx.slotFor("green");
_s11 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((float) Math.sin((((EelRuntime.visBandAvg(ctx.wave, (((((ctx.values[_s0])) * (0.33f))) + (0.33f)), 0.0f))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((EelRuntime.visBandAvg(ctx.wave, (((ctx.values[_s0])) * (0.33f)), 0.0f))) * (5.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((Math.abs((ctx.values[_s1])))) < ((Math.abs((ctx.values[_s2]))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s3])) != 0f ? ((ctx.values[_s4])) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) != 0f ? ((ctx.values[_s2])) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) + ((((EelRuntime.visBandAvg(ctx.wave, (((((ctx.values[_s0])) * (0.33f))) + (0.66f)), 0.0f))) * (0.1f))))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f))))) * (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((ctx.values[_s7])))) * ((ctx.values[_s8])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", ((((((float) Math.sin((((ctx.values[_s7])) + (2.09f))))) * ((ctx.values[_s8])))) + ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((float) Math.sin((((ctx.values[_s7])) + (4.18f))))) * ((ctx.values[_s8])))) + ((ctx.values[_s8]))))));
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
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.rand(ctx, 628.0f))) * (0.01f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("tpi");
_s2 = ctx.slotFor("r");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("y");
_s5 = ctx.slotFor("s");
_s6 = ctx.slotFor("cv");
_s7 = ctx.slotFor("red");
_s8 = ctx.slotFor("green");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) * ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((float) Math.cos((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((Math.abs((ctx.values[_s3])))) < ((Math.abs((ctx.values[_s4]))))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s5])) != 0f ? ((((ctx.values[_s3])) * (1.4f))) : ((EelRuntime.sgn((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s5])) != 0f ? ((EelRuntime.sgn((ctx.values[_s4])))) : ((((ctx.values[_s4])) * (1.4f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((Math.abs((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f))))) * (0.2f))) + (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s6]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("tpi");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f)))) * (2.0f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
public static final class P8 implements Eel.Program {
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
_s1 = ctx.slotFor("hue");
_s2 = ctx.slotFor("red");
_s3 = ctx.slotFor("green");
_s4 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (0.02f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((float) Math.sin((((ctx.values[_s1])) + ((ctx.values[_s0])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (2.09f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((float) Math.sin((((((ctx.values[_s1])) + (4.18f))) + ((ctx.values[_s0])))))) * (0.5f))) + (0.9f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("hue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((EelRuntime.rand(ctx, 314.0f))) * (0.01f)))))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
}
}
public static final class P13 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 2.0f))) * (2.0f))) - (1.0f)))));
}
}
public static final class P14 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("pat");
_s2 = ctx.slotFor("ph");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.rand(ctx, 30.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
