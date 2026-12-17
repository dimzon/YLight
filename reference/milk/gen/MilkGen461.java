package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen461 {
private MilkGen461() {}
public static void register(Map<String, Eel.Program> m) {
m.put("cope - digital sea.milk|M|frame", new P0());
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
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("mid");
_s2 = ctx.slotFor("treb");
_s3 = ctx.slotFor("vol");
_s4 = ctx.slotFor("mtime");
_s5 = ctx.slotFor("q3");
_s6 = ctx.slotFor("vola");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("mid_att");
_s9 = ctx.slotFor("treb_att");
_s10 = ctx.slotFor("q1");
_s11 = ctx.slotFor("time");
_s12 = ctx.slotFor("q6");
_s13 = ctx.slotFor("q7");
_s14 = ctx.slotFor("bass_thresh");
_s15 = ctx.slotFor("monitor");
_s16 = ctx.slotFor("zoom");
_s17 = ctx.slotFor("wave_x");
_s18 = ctx.slotFor("wave_y");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((((ctx.values[_s0])) + ((ctx.values[_s1])))) + ((ctx.values[_s2])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) * ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + ((((ctx.values[_s3])) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s4])) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((0.1f) * ((((((ctx.values[_s6])) * (9.0f))) + ((((((((ctx.values[_s7])) + ((ctx.values[_s8])))) + ((ctx.values[_s9])))) * (0.333333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((0.5f) + (((0.3f) * (((float) Math.sin((((-((ctx.values[_s11])))) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((0.5f) + (((0.3f) * (((float) Math.cos((-((ctx.values[_s11]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (ctx.values[_s14]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((0.05f) * ((ctx.values[_s3]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((0.5f) * (((float) Math.sin((((ctx.values[_s4])) * (2.0f)))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + (((0.5f) * (((float) Math.sin((((-((ctx.values[_s4])))) * (1.34f)))))))))));
}
}
}
