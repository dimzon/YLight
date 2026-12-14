package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen145 {
private AvsGen145() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/mig - Starslappin.avs|F6|0", new P0());
m.put("Winamp 5 Picks/mig - Starslappin.avs|F6|1", new P1());
m.put("Winamp 5 Picks/mig - Starslappin.avs|F6|2", new P2());
m.put("Winamp 5 Picks/mig - Starslappin.avs|F6|3", new P3());
m.put("Winamp 5 Picks/mig - Starslappin.avs|F11|0", new P4());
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
_s0 = ctx.slotFor("b");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("dv");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("r");
_s5 = ctx.slotFor("sz");
_s6 = ctx.slotFor("x");
_s7 = ctx.slotFor("y");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s0])) != 0f ? (0.0f) : ((((((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (3.14159f))) * (128.0f))) + (((_t0 = (2.0f)) != 0f ? ((ctx.values[_s3])) / _t0 : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((ctx.values[_s4])))) * ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s5]))))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("t");
_s3 = ctx.slotFor("sz");
_s4 = ctx.slotFor("n");
_s5 = ctx.slotFor("dv");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((_t0 = ((ctx.values[_s1]))) != 0f ? ((((((ctx.values[_s0])) * (3.1415f))) * (2.0f))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.abs(((float) Math.sin((((ctx.values[_s2])) - (3.1415f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((ctx.values[_s4])) < (12.0f)) ? 1f : 0f)) != 0f ? (((((_t1 = (2.0f)) != 0f ? ((ctx.values[_s4])) / _t1 : 0f)) - (1.0f))) : ((((((12.0f) == ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (3.0f) : ((((((14.0f) == ((ctx.values[_s4]))) ? 1f : 0f)) != 0f ? (6.0f) : (((((((ctx.values[_s4])) < (20.0f)) ? 1f : 0f)) != 0f ? (2.0f) : (4.0f)))))))))));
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
_s0 = ctx.slotFor("f");
_s1 = ctx.slotFor("c");
_s2 = ctx.slotFor("g");
_s3 = ctx.slotFor("n");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) - (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((Math.abs(((((_t0 = (7.0f)) != 0f ? ((ctx.values[_s2])) % _t0 : 0f)) - (3.0f))))) * (2.0f))) + (4.0f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("f");
_s3 = ctx.slotFor("c");
_s4 = ctx.slotFor("mn");
_s5 = ctx.slotFor("dv");
_s6 = ctx.slotFor("dn");
_s7 = ctx.slotFor("g");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 100.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 1000.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 10.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", 13.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.abs(((((_t0 = (17.0f)) != 0f ? ((ctx.values[_s7])) % _t0 : 0f)) - (8.0f))))) * (2.0f))) + (4.0f)))));
}
}
public static final class P4 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("red");
_s1 = ctx.slotFor("green");
_s2 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.min(1.0f, (((ctx.values[_s0])) * (2.0f))))) - ((ctx.values[_s0])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((Math.min(1.0f, (((ctx.values[_s0])) * (2.0f))))) - ((ctx.values[_s0])))) * (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
}
}
}
