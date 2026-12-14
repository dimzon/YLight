package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen545 {
private MilkGen545() {}
public static void register(Map<String, Eel.Program> m) {
m.put("shifter & fiShbRaiN - witchcraft (i'm melting).milk|M|frame", new P0());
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
_s0 = ctx.slotFor("bl");
_s1 = ctx.slotFor("ul");
_s2 = ctx.slotFor("rate");
_s3 = ctx.slotFor("cha");
_s4 = ctx.slotFor("gv");
_s5 = ctx.slotFor("fps");
_s6 = ctx.slotFor("gamma");
_s7 = ctx.slotFor("monitor");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.8f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 7.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 11.9f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.01f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s4])) > ((ctx.values[_s0]))) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s4])) < ((ctx.values[_s1]))) ? 1f : 0f)) != 0f ? (((((((ctx.values[_s5])) > ((ctx.values[_s2]))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s4])) + ((ctx.values[_s3])))) : ((((ctx.values[_s4])) - ((ctx.values[_s3])))))) : ((((ctx.values[_s1])) - (0.1f))))) : ((((ctx.values[_s0])) + (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (ctx.values[_s4]))));
}
}
}
