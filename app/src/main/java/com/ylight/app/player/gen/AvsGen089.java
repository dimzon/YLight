package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen089 {
private AvsGen089() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/mig - Swoo - Slow.avs|F2|0", new P0());
m.put("Winamp 5 Picks/mig - Swoo - Slow.avs|F15|0", new P1());
m.put("Winamp 5 Picks/mig - Swoo - Slow.avs|F16|0", new P2());
m.put("Winamp 5 Picks/mig - Swoo - Slow.avs|F17.0|0", new P3());
m.put("Winamp 5 Picks/mig - Swoo - Slow.avs|F18|0", new P4());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
_s1 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (0.02f))) + (((0.03f) * ((ctx.values[_s1]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (((1.0f) - ((((((ctx.values[_s1])) - (0.05f))) * (0.05f)))))))));
}
}
public static final class P1 implements Eel.Program {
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
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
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
_s0 = ctx.slotFor("d");
_s1 = ctx.slotFor("r");
_s2 = ctx.slotFor("$PI");
_s3 = ctx.slotFor("dl");
_s4 = ctx.slotFor("rl");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((1.0f) - (((((float) Math.sin((((((ctx.values[_s1])) - ((((ctx.values[_s2])) * (0.5f))))) * (5.0f))))) * (0.45f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + (((((float) Math.cos((((ctx.values[_s0])) * (8.0f))))) * (0.55f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s0])) * (((1.0f) - ((((((ctx.values[_s0])) - (0.4f))) * (0.03f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s1])) + ((((((ctx.values[_s0])) - (0.4f))) * (0.13f)))))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("d");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (-((ctx.values[_s0]))))));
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
