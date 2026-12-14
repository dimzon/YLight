package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen043 {
private AvsGen043() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/yathosho - interlaced.avs|F2|0", new P0());
m.put("Community Picks/yathosho - interlaced.avs|F2|1", new P1());
m.put("Community Picks/yathosho - interlaced.avs|F2|2", new P2());
m.put("Community Picks/yathosho - interlaced.avs|F2|3", new P3());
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("bt1");
_s3 = ctx.slotFor("fr");
_s4 = ctx.slotFor("bt");
_s5 = ctx.slotFor("db");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) * (((((((float) Math.sin((((((ctx.values[_s1])) * ((ctx.values[_s2])))) + ((ctx.values[_s3])))))) * ((ctx.values[_s4])))) + (2.0f))))) * ((ctx.values[_s5]))))));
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
_s0 = ctx.slotFor("fr");
_s1 = ctx.slotFor("df");
_s2 = ctx.slotFor("db");
_s3 = ctx.slotFor("dbt");
_s4 = ctx.slotFor("dbd");
_s5 = ctx.slotFor("bt");
_s6 = ctx.slotFor("btd");
_s7 = ctx.slotFor("btt");
_s8 = ctx.slotFor("bt1");
_s9 = ctx.slotFor("bttd");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s2])) == ((ctx.values[_s3]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s2])) : ((((ctx.values[_s2])) + ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s5])) > (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) - ((ctx.values[_s6])))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) == ((ctx.values[_s8]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s7])) : ((((ctx.values[_s8])) + ((ctx.values[_s9]))))))));
}
}
public static final class P2 implements Eel.Program {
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
_s0 = ctx.slotFor("bt");
_s1 = ctx.slotFor("btd");
_s2 = ctx.slotFor("btt");
_s3 = ctx.slotFor("bt1");
_s4 = ctx.slotFor("bttd");
_s5 = ctx.slotFor("df");
_s6 = ctx.slotFor("dbt");
_s7 = ctx.slotFor("db");
_s8 = ctx.slotFor("dbd");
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 40.0f))) / _t2 : 0f)) - (0.2f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((_t3 = (10.0f)) != 0f ? ((EelRuntime.rand(ctx, 15.0f))) / _t3 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((_t4 = (20.0f)) != 0f ? ((((ctx.values[_s6])) - ((ctx.values[_s7])))) / _t4 : 0f))));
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
}
