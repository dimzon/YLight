package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen331 {
private MilkGen331() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Unchained & Rovastar - Rainbow Obscura.milk|M|frame", new P0());
m.put("Unchained & Rovastar - Rainbow Obscura.milk|M|pixel", new P1());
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
private int _s8;
private int _s9;
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("wave_x");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("treb_effect");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("net_effect");
_s9 = ctx.slotFor("zoom");
_s10 = ctx.slotFor("rot");
_s11 = ctx.slotFor("rot_residual");
_s12 = ctx.slotFor("bass_thresh");
_s13 = ctx.slotFor("time");
_s14 = ctx.slotFor("shift");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.01f) * ((EelRuntime.rand(ctx, 100.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((1.0f) + (((float) Math.sin((((-((ctx.values[_s1])))) * (3.1415f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.abs(((float) Math.sin(((((2.0f) * ((ctx.values[_s1])))) * (3.1415f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((float) Math.sin((((ctx.values[_s1])) * (3.1415f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((ctx.values[_s5])) > (1.4f)) ? 1f : 0f)) != 0f ? (((float) Math.pow(0.99f, (ctx.values[_s5])))) : (1.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s7])) > (((0.8f) * ((ctx.values[_s5]))))) ? 1f : 0f)) != 0f ? (1.0f) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (ctx.values[_s8]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((((ctx.values[_s7])) > ((ctx.values[_s12]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s7])) > ((ctx.values[_s12]))) ? 1f : 0f)))) * ((((((((ctx.values[_s12])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.tan((((ctx.values[_s13])) * (7.0f))))) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((ctx.values[_s14])) > (0.0f)) ? 1f : 0f)) != 0f ? (0.0f) : (((((((ctx.values[_s14])) < ((-(0.1f)))) ? 1f : 0f)) != 0f ? ((-(0.1f))) : ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((((((ctx.values[_s12])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s14])) : ((ctx.values[_s11]))))));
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
_s0 = ctx.slotFor("rot");
_s1 = ctx.slotFor("ang");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("zoom");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((((float) Math.sin((ctx.values[_s1])))) == (0.0f)) ? 1f : 0f)) != 0f ? ((-((ctx.values[_s0])))) : (((0.05f) * (((float) Math.sin((((((ctx.values[_s2])) * (4.0f))) * (((float) Math.sin((((ctx.values[_s3])) * (0.8f)))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((ctx.values[_s0])) * (((float) Math.sin((((ctx.values[_s3])) * (2.0f)))))))))));
}
}
}
