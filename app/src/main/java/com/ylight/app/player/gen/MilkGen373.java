package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen373 {
private MilkGen373() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot & Krash - Snowflake Halo (Ice Cube mix).milk|M|frame", new P0());
m.put("Zylot & Krash - Snowflake Halo (Ice Cube mix).milk|M|pixel", new P1());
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("frame");
_s1 = ctx.slotFor("ff");
_s2 = ctx.slotFor("wave_r");
_s3 = ctx.slotFor("wave_g");
_s4 = ctx.slotFor("wave_b");
_s5 = ctx.slotFor("zoom");
_s6 = ctx.slotFor("bass_att");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((_t0 = (100.0f)) != 0f ? ((ctx.values[_s0])) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (2.0f)) != 0f ? (((float) Math.sin(((_t2 = (2.0f)) != 0f ? (((5.0f) * ((ctx.values[_s1])))) / _t2 : 0f)))) / _t1 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t3 = (2.0f)) != 0f ? (((float) Math.cos(((_t4 = (3.0f)) != 0f ? ((ctx.values[_s1])) / _t4 : 0f)))) / _t3 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((_t5 = (2.0f)) != 0f ? (((float) Math.cos(((_t6 = (2.0f)) != 0f ? (((3.0f) * ((ctx.values[_s1])))) / _t6 : 0f)))) / _t5 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) - (((((((ctx.values[_s5])) < (0.96f)) ? 1f : 0f)) != 0f ? (0.0f) : (0.008f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s5])) + (((0.15f) * ((ctx.values[_s6]))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("angval");
_s3 = ctx.slotFor("rot");
}
float _t0;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) + ((Math.abs(((((3.14f) * (((float) Math.sin((((ctx.values[_s1])) * (0.345f))))))) + (((3.14f) * (((float) Math.sin((((ctx.values[_s1])) * (0.234f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((_t0 = (1.0f)) != 0f ? (((((2.0f) * ((Math.abs(((((float) Math.sin((ctx.values[_s1])))) - (0.5f))))))) - ((ctx.values[_s2])))) / _t0 : 0f))));
}
}
}
