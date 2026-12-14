package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen171 {
private MilkGen171() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Idiot - Star Of Annon.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("rad");
_s1 = ctx.slotFor("x");
_s2 = ctx.slotFor("q6");
_s3 = ctx.slotFor("rad_cycle");
_s4 = ctx.slotFor("rot");
_s5 = ctx.slotFor("q1");
_s6 = ctx.slotFor("rote");
_s7 = ctx.slotFor("zoom");
_s8 = ctx.slotFor("ang");
_s9 = ctx.slotFor("q2");
_s10 = ctx.slotFor("zoome");
_s11 = ctx.slotFor("q4");
_s12 = ctx.slotFor("Q3");
_s13 = ctx.slotFor("Q1");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((((((ctx.values[_s0])) * ((ctx.values[_s0])))) * ((ctx.values[_s1])))) * (60.0f))) * ((ctx.values[_s0])))) * (((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s4])) + (((0.1f) * (((float) Math.sin((((ctx.values[_s3])) * (((float) Math.sin((((ctx.values[_s0])) * (3.14f))))))))))))) + (((((0.01f) * (((float) Math.sin((ctx.values[_s5])))))) * (((float) Math.tan((ctx.values[_s0]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s7])) + (((0.1f) * (((float) Math.sin((((((((((ctx.values[_s0])) * (3.14f))) * (((float) Math.sin((((ctx.values[_s8])) * (3.14f))))))) * (((float) Math.sin((ctx.values[_s9])))))) - ((ctx.values[_s6]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s10])) + (((((0.05f) * (((float) Math.sin((((((ctx.values[_s0])) * (3.14f))) * ((ctx.values[_s9])))))))) * (((float) Math.sin((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((((ctx.values[_s6])) * ((ctx.values[_s0])))) + (((_t0 = (2.0f)) != 0f ? (((((((_t1 = (2.0f)) != 0f ? ((ctx.values[_s8])) / _t1 : 0f)) * (((float) Math.sin((ctx.values[_s12])))))) * (0f))) / _t0 : 0f)))) + (((((0.1f) * (((float) Math.sin((((ctx.values[_s8])) * (3.14f))))))) * (((float) Math.sin((ctx.values[_s13]))))))))));
}
}
}
