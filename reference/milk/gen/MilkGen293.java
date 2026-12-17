package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen293 {
private MilkGen293() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rozzor & Aderrasi - Canon.milk|M|frame", new P0());
m.put("Rozzor & Aderrasi - Canon.milk|M|pixel", new P1());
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
private int _s15;
private int _s16;
private int _s17;
private int _s18;
private int _s19;
private int _s20;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_mystery");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("q1");
_s3 = ctx.slotFor("time");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("wave_g");
_s6 = ctx.slotFor("wave_r");
_s7 = ctx.slotFor("ob_r");
_s8 = ctx.slotFor("ob_g");
_s9 = ctx.slotFor("ob_b");
_s10 = ctx.slotFor("ib_g");
_s11 = ctx.slotFor("ib_r");
_s12 = ctx.slotFor("bass_att");
_s13 = ctx.slotFor("kick");
_s14 = ctx.slotFor("dx_r");
_s15 = ctx.slotFor("dy_r");
_s16 = ctx.slotFor("dy");
_s17 = ctx.slotFor("dx");
_s18 = ctx.slotFor("warp");
_s19 = ctx.slotFor("treb");
_s20 = ctx.slotFor("q2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.25f) * (((float) Math.tan(((3.0f) * ((ctx.values[_s1]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((float) Math.cos((ctx.values[_s3])))) + ((Math.abs(((float) Math.cos((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((float) Math.sin((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((((-(1.0f))) * (((float) Math.cos((ctx.values[_s3])))))) + ((Math.abs((((-(1.0f))) * (((float) Math.cos((ctx.values[_s3])))))))))) + (((0.2f) * (((((float) Math.cos(((float) Math.sin((ctx.values[_s3])))))) + ((((Math.abs(((float) Math.cos(((float) Math.sin((ctx.values[_s3])))))))) + (((float) Math.cos(((float) Math.sin((ctx.values[_s3]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s6])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s6])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s6])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((((ctx.values[_s5])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s5])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s5])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((ctx.values[_s4])) > (1.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (((((((ctx.values[_s4])) > (0.0f)) ? 1f : 0f)) != 0f ? ((Math.abs((ctx.values[_s4])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s5]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", ((float) Math.sin((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((((((((ctx.values[_s12])) > ((ctx.values[_s13]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s12])) > ((ctx.values[_s13]))) ? 1f : 0f)))) * ((((((((ctx.values[_s13])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((((ctx.values[_s13])) == (2.0f)) ? 1f : 0f)) * (0.018f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s3])))))))) + (((((1.0f) - (((((ctx.values[_s13])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((((((ctx.values[_s13])) == (2.0f)) ? 1f : 0f)) * (0.015f))) * (((float) Math.sin(((7.0f) * ((ctx.values[_s3])))))))) + (((((1.0f) - (((((ctx.values[_s13])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s15]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((((((2.0f) * ((ctx.values[_s15])))) * (0.5f))) * (((float) Math.sin(((0.8f) * ((ctx.values[_s3]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((((((2.0f) * ((ctx.values[_s14])))) * (0.5f))) * (((float) Math.sin((ctx.values[_s3]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((((((ctx.values[_s13])) < (0.0f)) ? 1f : 0f)) != 0f ? (((0.5f) * ((ctx.values[_s19])))) : (0.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s13]))));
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
_s1 = ctx.slotFor("rad");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("dy");
_s4 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((((0.3f) * (((((((0.2f) * (((float) Math.sin(((1.0f) - ((ctx.values[_s1])))))))) * (5.0f))) - (((((0.2f) * (((float) Math.sin(((0.05f) * ((ctx.values[_s1])))))))) * (5.0f))))))) * ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((ctx.values[_s3])) > ((-(0.5f)))) ? 1f : 0f)) != 0f ? (((1.0f) - ((((ctx.values[_s0])) * (2.0f))))) : ((((ctx.values[_s0])) * ((ctx.values[_s2]))))))));
}
}
}
