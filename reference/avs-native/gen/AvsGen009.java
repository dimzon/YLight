package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen009 {
private AvsGen009() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F1.1|0", new P0());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F1.1|1", new P1());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F1.2|0", new P2());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F1.3|0", new P3());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F1.4|0", new P4());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F2|0", new P5());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F3|0", new P6());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F4|0", new P7());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F4|1", new P8());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F4|2", new P9());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F5|0", new P10());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F5|1", new P11());
m.put("Community Picks/Tuggummi - Shiny metal curves.avs|F5|2", new P12());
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
_s1 = ctx.slotFor("g");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("c");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("blue");
_s7 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s1])) * (0.2f))) - (0.9f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((EelRuntime.visBandAvg(ctx.wave, (ctx.values[_s0]), 0.1f))) * (1.5f))) + (0.125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s4])) * (4.0f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) * (3.0f))) + (0.125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s4])) * (2.0f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("w");
_s1 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (0.5f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.01f)))));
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.02f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.03f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.6f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.6f))) - (0.4f)))));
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("xt");
_s3 = ctx.slotFor("xt2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (0.8f))) + (((((float) Math.sin((((((((ctx.values[_s1])) * (2.0f))) + ((ctx.values[_s2])))) + (((((float) Math.cos((((((ctx.values[_s0])) * (2.0f))) + ((ctx.values[_s3])))))) * (0.5f))))))) * (0.2f)))))));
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
_s0 = ctx.slotFor("xt");
_s1 = ctx.slotFor("xts");
_s2 = ctx.slotFor("xt2");
_s3 = ctx.slotFor("xts2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("xts");
_s1 = ctx.slotFor("xts2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.1f, 0.0f))) * (0.125f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f))) * (0.125f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((float) Math.sin((((ctx.values[_s2])) * (0.75f)))))));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("gts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
}
}
public static final class P12 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("gts");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((EelRuntime.visBandAvg(ctx.wave, 0.01f, 0.02f))) * (0.05f)))));
}
}
}
