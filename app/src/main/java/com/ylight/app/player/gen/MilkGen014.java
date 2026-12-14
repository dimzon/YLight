package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen014 {
private MilkGen014() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Aderrasi - Potion of Spirits.milk|M|frame", new P0());
m.put("Aderrasi - Potion of Spirits.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("warp");
_s5 = ctx.slotFor("ob_r");
_s6 = ctx.slotFor("ob_b");
_s7 = ctx.slotFor("ob_g");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((1.6f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((0.5f) + (((0.5f) * (((float) Math.sin(((4.1f) * ((ctx.values[_s0]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((-(1.0f))) + (((((((1.0f) - ((ctx.values[_s1])))) + (1.0f))) - ((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((ctx.values[_s3])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s2])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s1])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) > (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + ((((ctx.values[_s2])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) < (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + ((((ctx.values[_s1])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) < (0.0f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s3])) * ((((((float) Math.sin(((0.1f) * ((ctx.values[_s0])))))) < (0.0f)) ? 1f : 0f))))))));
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
private int _s10;
private int _s11;
private int _s12;
private int _s13;
private int _s14;
private int _s15;
private int _s16;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass_att");
_s1 = ctx.slotFor("thresh");
_s2 = ctx.slotFor("time");
_s3 = ctx.slotFor("dx_r");
_s4 = ctx.slotFor("dy_r");
_s5 = ctx.slotFor("tg1");
_s6 = ctx.slotFor("tg2");
_s7 = ctx.slotFor("tg3");
_s8 = ctx.slotFor("x");
_s9 = ctx.slotFor("six");
_s10 = ctx.slotFor("dx");
_s11 = ctx.slotFor("y");
_s12 = ctx.slotFor("dy");
_s13 = ctx.slotFor("rad");
_s14 = ctx.slotFor("zoom");
_s15 = ctx.slotFor("ang");
_s16 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)) * (2.0f))) + (((((1.0f) - (((((ctx.values[_s0])) > ((ctx.values[_s1]))) ? 1f : 0f)))) * ((((((((ctx.values[_s1])) - (1.3f))) * (0.96f))) + (1.3f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.05f))) * (((float) Math.sin(((5.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) * (0.056f))) * (((float) Math.sin(((6.0f) * ((ctx.values[_s2])))))))) + (((((1.0f) - (((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)))) * ((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (Math.abs(((float) Math.sin((ctx.values[_s2]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((((22.0f) * (((((ctx.values[_s5])) > (0.75f)) ? 1f : 0f)))) + (((12.0f) * (((((ctx.values[_s5])) < (0.25f)) ? 1f : 0f)))))) + (((((18.0f) * (((((ctx.values[_s5])) > (0.25f)) ? 1f : 0f)))) * (((((ctx.values[_s5])) < (0.5f)) ? 1f : 0f)))))) + (((((12.0f) * (((((ctx.values[_s5])) > (0.5f)) ? 1f : 0f)))) * (((((ctx.values[_s5])) < (0.75f)) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((ctx.values[_s1])) == (2.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((float) Math.sin((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((ctx.values[_s3])) * (((float) Math.sin((Math.abs((((ctx.values[_s7])) * ((ctx.values[_s11])))))))))) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((((ctx.values[_s4])) * (((float) Math.sin((Math.abs((((ctx.values[_s7])) * ((ctx.values[_s8])))))))))) * (((float) Math.cos((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((((ctx.values[_s3])) * (((float) Math.pow((ctx.values[_s13]), (((ctx.values[_s11])) * (2.0f))))))) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s12])) + ((((((ctx.values[_s4])) * (((float) Math.pow((ctx.values[_s13]), (((ctx.values[_s8])) * (2.0f))))))) * (((float) Math.sin((ctx.values[_s2]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s14])) - (((((0.0825f) * (((float) Math.pow((ctx.values[_s13]), (((ctx.values[_s8])) * (6.0f))))))) * (((float) Math.cos((((ctx.values[_s15])) * (6.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) - (((((0.0525f) * (((((((0.75f) * (((float) Math.sin(((1.25f) * ((ctx.values[_s2])))))))) * (((float) Math.pow((ctx.values[_s13]), (ctx.values[_s8])))))) * (((float) Math.sin(((1.45f) * ((ctx.values[_s2])))))))))) * (((float) Math.sin((ctx.values[_s2]))))))))));
}
}
}
