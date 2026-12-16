package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen245 {
private MilkGen245() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Rovastar & Idiot24-7 - Balk Acid.milk|M|frame", new P0());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("bass_att");
_s3 = ctx.slotFor("rot");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("mv_r");
_s6 = ctx.slotFor("mv_b");
_s7 = ctx.slotFor("mv_g");
_s8 = ctx.slotFor("wave_g");
_s9 = ctx.slotFor("wave_r");
_s10 = ctx.slotFor("wave_b");
_s11 = ctx.slotFor("wave_x");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("treb");
_s14 = ctx.slotFor("ob_a");
_s15 = ctx.slotFor("ob_r");
_s16 = ctx.slotFor("ob_b");
_s17 = ctx.slotFor("ob_g");
_s18 = ctx.slotFor("mv_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((((ctx.values[_s0])) + (((0.028f) * ((((ctx.values[_s1])) + ((ctx.values[_s2])))))))) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.1f) * (((float) Math.sin((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s4])) * (1.23f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s4])) * (1.26f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((0.5f) + (((0.5f) * (((float) Math.sin((((ctx.values[_s4])) * (1.19f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.2f))) * (((float) Math.sin((((ctx.values[_s4])) * (0.13f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.13f) * (((float) Math.sin((ctx.values[_s4]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) * (((float) Math.sin((ctx.values[_s4]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s11])) - (((0.5f) * (((float) Math.sin((((ctx.values[_s4])) * (0.13f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((((((ctx.values[_s12])) + ((ctx.values[_s13])))) > (2.6f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s4])) * (2.87f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s4])) * (2.914f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.5f) + (((0.4f) * (((float) Math.sin((((ctx.values[_s4])) * (2.768f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", 3.25f)));
}
}
}
