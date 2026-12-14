package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen153 {
private MilkGen153() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Goody - LSD Zoomtunnel.milk|M|init", new P0());
m.put("Goody - LSD Zoomtunnel.milk|M|frame", new P1());
m.put("Goody - LSD Zoomtunnel.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("decay");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.1f)));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("sx");
_s1 = ctx.slotFor("sy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
}
}
public static final class P2 implements Eel.Program {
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
_s0 = ctx.slotFor("pi");
_s1 = ctx.slotFor("bass");
_s2 = ctx.slotFor("mid");
_s3 = ctx.slotFor("treb");
_s4 = ctx.slotFor("time");
_s5 = ctx.slotFor("volsine");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("rad");
_s8 = ctx.slotFor("rot");
_s9 = ctx.slotFor("ang");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 3.14159f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((((((((ctx.values[_s1])) + ((ctx.values[_s2])))) + ((ctx.values[_s3])))) * (0.05f))) * (((float) Math.sin((((ctx.values[_s4])) * (((((((0.1f) * ((ctx.values[_s1])))) + (((0.1f) * ((ctx.values[_s2])))))) + (((0.1f) * ((ctx.values[_s3]))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((ctx.values[_s6])) + (((((((ctx.values[_s7])) > (0.38f)) ? 1f : 0f)) * (((float) Math.atan((((ctx.values[_s7])) * ((ctx.values[_s7]))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((float) Math.atan((((((((ctx.values[_s8])) * (4.0f))) * ((ctx.values[_s9])))) * (((((0.1f) * (((float) Math.sin(((16.0f) * ((ctx.values[_s9])))))))) * (((((ctx.values[_s7])) > (0.5f)) ? 1f : 0f))))))))));
}
}
}
