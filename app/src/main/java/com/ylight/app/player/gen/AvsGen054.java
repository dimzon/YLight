package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen054 {
private AvsGen054() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F1.0|1", new P0());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F1.0|2", new P1());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F1.2|0", new P2());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F1.2|1", new P3());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F1.3|0", new P4());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.1|0", new P5());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.1|1", new P6());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.1|2", new P7());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.1|3", new P8());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.2|0", new P9());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.3|0", new P10());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.3|1", new P11());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.3|2", new P12());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.1|0", new P13());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.1|1", new P14());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.1|2", new P15());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.1|3", new P16());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.2|0", new P17());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.3|0", new P18());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.3|1", new P19());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.4.3|2", new P20());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.1|0", new P21());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.1|1", new P22());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.1|2", new P23());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.1|3", new P24());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.2|0", new P25());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.3|0", new P26());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.3|1", new P27());
m.put("Winamp 5 Picks/Tuggummi - Scope in Spotlight II.avs|F3.5.3|2", new P28());
}
public static final class P0 implements Eel.Program {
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
_s0 = ctx.slotFor("sxt");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("cxt");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("xt");
_s5 = ctx.slotFor("xts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((float) Math.sin((ctx.values[_s4])))) * (4.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((float) Math.cos((((ctx.values[_s4])) * (0.5f))))) * (2.0f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (0.2f)))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.05f))) * (0.5f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((float) Math.sqrt(Math.max(0f, (ctx.values[_s0]))))) * (3.0f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.97f))) - ((((EelRuntime.sqr((ctx.values[_s0])))) * (0.06f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((((ctx.values[_s0])) * (0.02f)))))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("sz");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) - ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zt");
_s1 = ctx.slotFor("zts");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("cts");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.75f) + ((((Math.abs(((float) Math.sin((ctx.values[_s0])))))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin(((2.07f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin(((4.18f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.4f))) + (0.6f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zts");
_s1 = ctx.slotFor("cts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.002f)))));
}
}
public static final class P8 implements Eel.Program {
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
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.001f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("w");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((ctx.values[_s0])))) * (0.25f))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s2])))) * (0.175f))) * ((ctx.values[_s6]))))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("sz");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) - ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zt");
_s1 = ctx.slotFor("zts");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("cts");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.75f) + ((((Math.abs(((float) Math.sin((ctx.values[_s0])))))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin(((2.07f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin(((4.18f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.4f))) + (0.6f)))));
}
}
public static final class P15 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zts");
_s1 = ctx.slotFor("cts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.002f)))));
}
}
public static final class P16 implements Eel.Program {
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
public static final class P17 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P18 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.001f)));
}
}
public static final class P19 implements Eel.Program {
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
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("w");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((ctx.values[_s0])))) * (0.25f))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s2])))) * (0.175f))) * ((ctx.values[_s6]))))));
}
}
public static final class P20 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
}
}
public static final class P21 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("sz");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * ((ctx.values[_s1])))) - ((((ctx.values[_s1])) * (0.5f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zt");
_s1 = ctx.slotFor("zts");
_s2 = ctx.slotFor("sz");
_s3 = ctx.slotFor("ct");
_s4 = ctx.slotFor("cts");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.75f) + ((((Math.abs(((float) Math.sin((ctx.values[_s0])))))) * (0.75f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin(((2.07f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((float) Math.sin(((4.18f) + ((ctx.values[_s3])))))) * (0.4f))) + (0.6f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s3])))) * (0.4f))) + (0.6f)))));
}
}
public static final class P23 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zts");
_s1 = ctx.slotFor("cts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.001f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 101.0f))) - (50.0f))) * (0.002f)))));
}
}
public static final class P24 implements Eel.Program {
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
public static final class P25 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P26 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.001f)));
}
}
public static final class P27 implements Eel.Program {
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
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yt");
_s3 = ctx.slotFor("yts");
_s4 = ctx.slotFor("w");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("h");
_s7 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((ctx.values[_s0])))) * (0.25f))) * ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((ctx.values[_s2])))) * (0.175f))) * ((ctx.values[_s6]))))));
}
}
public static final class P28 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("spd");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("yts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((EelRuntime.rand(ctx, 201.0f))) - (100.0f))) * ((ctx.values[_s0]))))));
}
}
}
