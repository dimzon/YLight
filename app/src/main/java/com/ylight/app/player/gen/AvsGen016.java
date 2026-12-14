package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen016 {
private AvsGen016() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Tonic - Zoomed Picture from One Insect.avs|F4|0", new P0());
m.put("Community Picks/Tonic - Zoomed Picture from One Insect.avs|F4|1", new P1());
m.put("Community Picks/Tonic - Zoomed Picture from One Insect.avs|F4|2", new P2());
m.put("Community Picks/Tonic - Zoomed Picture from One Insect.avs|F4|3", new P3());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("o");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("w");
_s5 = ctx.slotFor("d");
_s6 = ctx.slotFor("h");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t0 = ((ctx.values[_s4]))) != 0f ? (((((((_t1 = (((((float) Math.sqrt(Math.max(0f, ((((((((((float) Math.cos((((ctx.values[_s5])) * ((ctx.values[_s0])))))) * ((ctx.values[_s0])))) * (1.0f))) + ((((ctx.values[_s5])) * (((float) Math.sin(((((((_t2 = ((ctx.values[_s4]))) != 0f ? ((ctx.values[_s6])) / _t2 : 0f)) * ((ctx.values[_s2])))) * ((ctx.values[_s2])))))))))) - (1.0f)))))) + (2.0f)))) != 0f ? ((ctx.values[_s5])) / _t1 : 0f)) * (0.25f))) * (320.0f))) / _t0 : 0f))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("q");
_s2 = ctx.slotFor("o");
_s3 = ctx.slotFor("p");
_s4 = ctx.slotFor("i");
_s5 = ctx.slotFor("j");
_s6 = ctx.slotFor("l");
_s7 = ctx.slotFor("di");
_s8 = ctx.slotFor("f");
}
float _t0;
float _t1;
float _t2;
float _t3;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((_t0 = (1.085f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f)) + ((ctx.values[_s1])))) + (((_t1 = (4.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (EelRuntime.visBandAvg(ctx.wave, 0.0f, 0.0f)))))) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((_t2 = (1.15f)) != 0f ? ((ctx.values[_s2])) / _t2 : 0f)) + ((ctx.values[_s3])))) + (((_t3 = (4.0f)) != 0f ? (((float) Math.sqrt(Math.max(0f, (EelRuntime.visBandAvg(ctx.wave, 0.2f, 0.0f)))))) / _t3 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s4])) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (Math.max(((((((ctx.values[_s7])) > (3.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) - (0.03f))) : ((((ctx.values[_s4])) + (0.04f)))), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.98f))) + ((ctx.values[_s1]))))));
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
_s0 = ctx.slotFor("q");
_s1 = ctx.slotFor("p");
_s2 = ctx.slotFor("i");
_s3 = ctx.slotFor("di");
_s4 = ctx.slotFor("j");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((_t0 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 25.0f))) / _t0 : 0f)) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t1 = (50.0f)) != 0f ? ((EelRuntime.rand(ctx, 25.0f))) / _t1 : 0f)) - (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (-((ctx.values[_s4]))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("j");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
}
}
}
