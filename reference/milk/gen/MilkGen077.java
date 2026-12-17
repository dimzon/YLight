package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen077 {
private MilkGen077() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Flexi - gold plated maelstrom of chaos [mirrorized].milk|M|frame", new P0());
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
private int _s21;
private int _s22;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("time");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("rot");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("dy");
_s5 = ctx.slotFor("db");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("bb");
_s8 = ctx.slotFor("dt");
_s9 = ctx.slotFor("treb");
_s10 = ctx.slotFor("tt");
_s11 = ctx.slotFor("dm");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("mm");
_s14 = ctx.slotFor("w");
_s15 = ctx.slotFor("q11");
_s16 = ctx.slotFor("q12");
_s17 = ctx.slotFor("q13");
_s18 = ctx.slotFor("q14");
_s19 = ctx.slotFor("q15");
_s20 = ctx.slotFor("q16");
_s21 = ctx.slotFor("q17");
_s22 = ctx.slotFor("q18");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s0])) * (12.3f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.03f) * (((((0.6f) * (((float) Math.sin(((0.38f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.54f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.434f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.277f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((ctx.values[_s4])) + (((0.002f) * (((((0.6f) * (((float) Math.sin(((0.384f) * ((ctx.values[_s0])))))))) + (((0.4f) * (((float) Math.sin(((0.477f) * ((ctx.values[_s0]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((ctx.values[_s5])) * (0.98f))) + ((((ctx.values[_s6])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) + ((((ctx.values[_s5])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s8])) * (0.98f))) + ((((ctx.values[_s9])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + ((((ctx.values[_s8])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((ctx.values[_s11])) * (0.98f))) + ((((ctx.values[_s12])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((((ctx.values[_s11])) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s7])) - ((ctx.values[_s10])))) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((float) Math.sin((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((float) Math.cos((ctx.values[_s14]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((0.5f) + (((((float) Math.sin((((((ctx.values[_s7])) - ((ctx.values[_s13])))) * (0.1f))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((0.5f) + (((((float) Math.sin((((((ctx.values[_s10])) - ((ctx.values[_s13])))) * (0.1f))))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", 4.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", 0.06f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((float) Math.sin((-((ctx.values[_s14]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((float) Math.cos((-((ctx.values[_s14]))))))));
}
}
}
