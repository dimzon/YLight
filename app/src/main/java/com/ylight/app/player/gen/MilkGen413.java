package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen413 {
private MilkGen413() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/Stahlregen & Eo.S + Geiss + ORB + Phat - Fruitsticks (Flexi-Tex Shader).milk|M|frame", new P0());
m.put("affected/Stahlregen & Eo.S + Geiss + ORB + Phat - Fruitsticks (Flexi-Tex Shader).milk|M|pixel", new P2());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("wave_r");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("wave_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("bass");
_s5 = ctx.slotFor("treb");
_s6 = ctx.slotFor("mid");
_s7 = ctx.slotFor("volz");
_s8 = ctx.slotFor("mtime");
_s9 = ctx.slotFor("q32");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.933f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((1.045f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s2])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.9f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.956f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((ctx.values[_s3])) + (((0.4f) * (((((0.6f) * (((float) Math.sin(((0.91f) * ((ctx.values[_s1])))))))) + (((0.4f) * (((float) Math.sin(((0.92f) * ((ctx.values[_s1]))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((ctx.values[_s7])) * ((ctx.values[_s7]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((0.05f) + ((ctx.values[_s8])))) + (((0.1f) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((0.3f) * ((ctx.values[_s8]))))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("dx");
_s2 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((0.01f) * (((float) Math.cos((((ctx.values[_s0])) + (1.57f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((-(0.01f))) * (((float) Math.sin((((ctx.values[_s0])) + (1.57f)))))))));
}
}
}
