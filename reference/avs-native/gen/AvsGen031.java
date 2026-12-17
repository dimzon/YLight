package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen031 {
private AvsGen031() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Community Picks/yathosho - sakura.avs|F1.1|0", new P0());
m.put("Community Picks/yathosho - sakura.avs|F2|0", new P1());
m.put("Community Picks/yathosho - sakura.avs|F2|1", new P2());
m.put("Community Picks/yathosho - sakura.avs|F2|2", new P3());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("r");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 2.0f)));
}
}
public static final class P1 implements Eel.Program {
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
_s1 = ctx.slotFor("s");
_s2 = ctx.slotFor("ti");
_s3 = ctx.slotFor("r");
_s4 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (((3.0f) - (((float) Math.sin((((((((ctx.values[_s0])) * (3.14159f))) * ((ctx.values[_s1])))) - ((ctx.values[_s2]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s3])) * (2.0f))) - (((((float) Math.sin((ctx.values[_s4])))) * ((ctx.values[_s0]))))))));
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
_s0 = ctx.slotFor("s");
_s1 = ctx.slotFor("ti");
_s2 = ctx.slotFor("sc");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("te");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) + ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) * (0.94f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) - (0.04f)))));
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
_s0 = ctx.slotFor("te");
_s1 = ctx.slotFor("b");
_s2 = ctx.slotFor("sc");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((((float) Math.sin((((ctx.values[_s0])) + ((ctx.values[_s1])))))) > (0.0f)) ? 1f : 0f)) != 0f ? (0.32f) : ((-(0.38f)))))));
}
}
}
