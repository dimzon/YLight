package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen173 {
private MilkGen173() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - What Is.milk|M|pixel", new P1());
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
private int _s12;
private int _s13;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("no_effect");
_s1 = ctx.slotFor("rot");
_s2 = ctx.slotFor("ang");
_s3 = ctx.slotFor("q3");
_s4 = ctx.slotFor("rad");
_s5 = ctx.slotFor("x");
_s6 = ctx.slotFor("q4");
_s7 = ctx.slotFor("y");
_s8 = ctx.slotFor("q6");
_s9 = ctx.slotFor("q1");
_s10 = ctx.slotFor("q2");
_s11 = ctx.slotFor("zoom");
_s12 = ctx.slotFor("raD");
_s13 = ctx.slotFor("q5");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((ctx.values[_s0])) > (5.0f)) ? 1f : 0f)) != 0f ? ((((((((((((ctx.values[_s1])) * (0f))) - ((((((((ctx.values[_s1])) * (((float) Math.sin((((ctx.values[_s2])) + ((((-((ctx.values[_s2])))) * ((ctx.values[_s3])))))))))) * ((ctx.values[_s4])))) * (0f))))) - ((((((ctx.values[_s5])) * (0.05f))) * (((float) Math.sin((ctx.values[_s6])))))))) - ((((((ctx.values[_s7])) * (0.05f))) * (((float) Math.sin((((((ctx.values[_s8])) - ((ctx.values[_s5])))) + ((((ctx.values[_s7])) * ((ctx.values[_s4])))))))))))) - ((((ctx.values[_s1])) * (((float) Math.sin(((((ctx.values[_s9])) == ((ctx.values[_s10]))) ? 1f : 0f)))))))) : (((0.1f) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s0])) > (5.0f)) ? 1f : 0f)) != 0f ? ((((((((ctx.values[_s11])) + ((((((ctx.values[_s12])) * (0.03f))) * (((float) Math.sin((((ctx.values[_s10])) + ((ctx.values[_s13])))))))))) - ((((((ctx.values[_s5])) * (0.05f))) * (((float) Math.sin((((ctx.values[_s6])) + ((ctx.values[_s8])))))))))) + ((((((((ctx.values[_s7])) * (0.1f))) * (0.25f))) * (((float) Math.sin((((ctx.values[_s13])) - ((ctx.values[_s3])))))))))) : (((1.0f) + (((0.1f) * (((float) Math.sin((ctx.values[_s4]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s9])) - ((((ctx.values[_s3])) * (((float) Math.sin(((((ctx.values[_s9])) > ((ctx.values[_s10]))) ? 1f : 0f))))))))));
}
}
}
