package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen016 {
private AvsGen016() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F1|0", new P0());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F1|3", new P1());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F2|0", new P2());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F4|0", new P3());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F4|1", new P4());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F4|2", new P5());
m.put("Community Picks/Yathosho - SKOGSKLOCKA(TM).avs|F4|3", new P6());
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
_s0 = ctx.slotFor("i");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("c");
_s4 = ctx.slotFor("red");
_s5 = ctx.slotFor("blue");
_s6 = ctx.slotFor("green");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s0])) * (2.0f))) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s3]))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 800.0f)));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
}
}
public static final class P3 implements Eel.Program {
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
_s0 = ctx.slotFor("ct");
_s1 = ctx.slotFor("d");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("bt1");
_s5 = ctx.slotFor("fr");
_s6 = ctx.slotFor("bt");
_s7 = ctx.slotFor("db");
_s8 = ctx.slotFor("r");
_s9 = ctx.slotFor("sr");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((_t0 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t0 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s1])) * (((((((float) Math.sin((((((((ctx.values[_s2])) * ((ctx.values[_s3])))) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * ((ctx.values[_s6])))) + (2.0f))))) * ((ctx.values[_s7])))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((_t1 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t1 : 0f)) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * (((((((float) Math.sin((((((ctx.values[_s2])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * ((ctx.values[_s6])))) + (1.5f))))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((((_t2 = (3.0f)) != 0f ? ((ctx.values[_s0])) % _t2 : 0f)) == (2.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s1])) * (((((((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s4])))) + ((ctx.values[_s5])))))) * ((ctx.values[_s6])))) + (1.5f))))) : ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((ctx.values[_s8])) + ((ctx.values[_s9]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sr");
_s1 = ctx.slotFor("dsr");
_s2 = ctx.slotFor("fr");
_s3 = ctx.slotFor("bt");
_s4 = ctx.slotFor("btd");
_s5 = ctx.slotFor("btt");
_s6 = ctx.slotFor("bt1");
_s7 = ctx.slotFor("bttd");
_s8 = ctx.slotFor("db");
_s9 = ctx.slotFor("dbt");
_s10 = ctx.slotFor("dbd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((ctx.values[_s3])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) - ((ctx.values[_s4])))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s5])) == ((ctx.values[_s6]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s5])) : ((((ctx.values[_s6])) + ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s8])) == ((ctx.values[_s9]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s8])) : ((((ctx.values[_s8])) + ((ctx.values[_s10]))))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bt");
_s1 = ctx.slotFor("btd");
_s2 = ctx.slotFor("btt");
_s3 = ctx.slotFor("bt1");
_s4 = ctx.slotFor("bttd");
_s5 = ctx.slotFor("dbt");
_s6 = ctx.slotFor("db");
_s7 = ctx.slotFor("dbd");
_s8 = ctx.slotFor("dsr");
_s9 = ctx.slotFor("ct");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s0])) < (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s0])) + (0.2f))) : ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (100.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((EelRuntime.rand(ctx, 4.0f))) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((_t1 = (10.0f)) != 0f ? ((((ctx.values[_s2])) - ((ctx.values[_s3])))) / _t1 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 50.0f))) / _t2 : 0f)) + (0.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((_t3 = (10.0f)) != 0f ? ((((ctx.values[_s5])) - ((ctx.values[_s6])))) / _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t4 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 10.0f))) / _t4 : 0f)) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s9])) == (3.0f)) ? 1f : 0f)) != 0f ? (0.0f) : ((((ctx.values[_s9])) + (0.1f)))))));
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
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("db");
_s2 = ctx.slotFor("ct");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((float) Math.acos(EelRuntime.clamp((-(1.0f)), -1f, 1f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.3f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
}
}
}
