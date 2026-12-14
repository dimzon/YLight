package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen072 {
private AvsGen072() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F1.0|0", new P0());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F1.0|1", new P1());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F1.0|2", new P2());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F1.3|0", new P3());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F1.3|1", new P4());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F4|0", new P5());
m.put("Winamp 5 Picks/Tuggummi - Aqua-fumes.avs|F4|1", new P6());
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
_s0 = ctx.slotFor("p");
_s1 = ctx.slotFor("dd");
_s2 = ctx.slotFor("d");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("syt");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("cxt");
_s7 = ctx.slotFor("r");
_s8 = ctx.slotFor("st");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.98f) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((float) Math.sin((((ctx.values[_s2])) * ((ctx.values[_s1])))))) * ((ctx.values[_s1])))) + ((((ctx.values[_s3])) * ((ctx.values[_s4])))))) + ((((ctx.values[_s5])) * ((ctx.values[_s6]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((ctx.values[_s8]))))));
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
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("gts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("xt");
_s5 = ctx.slotFor("xts");
_s6 = ctx.slotFor("p");
_s7 = ctx.slotFor("syt");
_s8 = ctx.slotFor("cxt");
_s9 = ctx.slotFor("st");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) * (0.7f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((ctx.values[_s2])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.sin((ctx.values[_s4])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((float) Math.sin((ctx.values[_s0])))) * (0.1f)))));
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
_s0 = ctx.slotFor("yts");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("gts");
_s3 = ctx.slotFor("p");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.8f, 0.0f))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f))) * (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((EelRuntime.visBandAvg(ctx.spec, 0.0f, 0.0f) * 0.5f)) * (0.125f)))));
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
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.3f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sqrt(Math.max(0f, (ctx.values[_s0]))))) * (5.0f)))));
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
_s0 = ctx.slotFor("yt");
_s1 = ctx.slotFor("yts");
_s2 = ctx.slotFor("xt");
_s3 = ctx.slotFor("xts");
_s4 = ctx.slotFor("x");
_s5 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((0.5f) + (((((float) Math.cos((ctx.values[_s2])))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((((float) Math.sin((ctx.values[_s0])))) * (0.1f)))))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("yts");
_s1 = ctx.slotFor("xts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) * (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.8f, 0.0f))) * (0.3f)))));
}
}
}
