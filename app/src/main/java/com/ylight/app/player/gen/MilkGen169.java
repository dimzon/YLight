package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen169 {
private MilkGen169() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - Marphets Surreal Dream (Hypnotic Spiral Mix).milk|M|pixel", new P1());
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
private int _s10;
private int _s11;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("q3");
_s3 = ctx.slotFor("x");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("y");
_s6 = ctx.slotFor("q6");
_s7 = ctx.slotFor("q2");
_s8 = ctx.slotFor("q1");
_s9 = ctx.slotFor("q5");
_s10 = ctx.slotFor("swirl");
_s11 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((((((((((ctx.values[_s0])) * (0f))) - ((((((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s1])) * ((ctx.values[_s2])))))))) * ((ctx.values[_s1])))) * (0f))))) - ((((((ctx.values[_s3])) * (0.05f))) * (((float) Math.sin((ctx.values[_s4])))))))) - ((((((ctx.values[_s5])) * (0.05f))) * (((float) Math.sin((ctx.values[_s6])))))))) - ((((ctx.values[_s0])) * (((float) Math.sin(((((((ctx.values[_s7])) - ((((ctx.values[_s1])) * (2.0f))))) > ((((ctx.values[_s2])) + ((((ctx.values[_s1])) * (2.0f)))))) ? 1f : 0f)))))))) + ((((((ctx.values[_s0])) * (0.25f))) * (((float) Math.sin(((((((ctx.values[_s8])) + ((ctx.values[_s1])))) > ((((ctx.values[_s7])) - ((((((ctx.values[_s9])) * ((ctx.values[_s1])))) * (2.0f)))))) ? 1f : 0f))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s8])) > ((ctx.values[_s7]))) ? 1f : 0f)) != 0f ? ((((((ctx.values[_s10])) + (1.1f))) - (0.02f))) : ((((ctx.values[_s11])) - (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((((ctx.values[_s8])) > ((ctx.values[_s7]))) ? 1f : 0f)) != 0f ? ((ctx.values[_s10])) : ((-((ctx.values[_s10]))))))));
}
}
}
