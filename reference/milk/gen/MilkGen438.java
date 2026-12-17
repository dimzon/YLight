package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen438 {
private MilkGen438() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/shifter - brain coral (left brained).milk|M|frame", new P0());
m.put("affected/shifter - brain coral (left brained).milk|M|pixel", new P1());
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
private int _s23;
private int _s24;
private int _s25;
private int _s26;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("time");
_s2 = ctx.slotFor("tin");
_s3 = ctx.slotFor("tic");
_s4 = ctx.slotFor("bass_att");
_s5 = ctx.slotFor("treb_att");
_s6 = ctx.slotFor("mid_att");
_s7 = ctx.slotFor("vol");
_s8 = ctx.slotFor("ra");
_s9 = ctx.slotFor("vav");
_s10 = ctx.slotFor("bass");
_s11 = ctx.slotFor("treb");
_s12 = ctx.slotFor("mid");
_s13 = ctx.slotFor("treb_avg");
_s14 = ctx.slotFor("mid_avg");
_s15 = ctx.slotFor("bass_avg");
_s16 = ctx.slotFor("tt");
_s17 = ctx.slotFor("mt");
_s18 = ctx.slotFor("bt");
_s19 = ctx.slotFor("vt");
_s20 = ctx.slotFor("q1");
_s21 = ctx.slotFor("q2");
_s22 = ctx.slotFor("q3");
_s23 = ctx.slotFor("q4");
_s24 = ctx.slotFor("q5");
_s25 = ctx.slotFor("monitor");
_s26 = ctx.slotFor("rot");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (Math.min((((ctx.values[_s1])) - ((ctx.values[_s2]))), 0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((((ctx.values[_s4])) + ((ctx.values[_s5])))) + ((ctx.values[_s6])))) * (0.333333f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t0 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t0 : 0f)) * (0.25f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s9])) * (((((_t1 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t1 : 0f)) - ((ctx.values[_s8])))))) + ((((((ctx.values[_s8])) * ((((((ctx.values[_s10])) + ((ctx.values[_s11])))) + ((ctx.values[_s12])))))) * (0.33333f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t2 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t2 : 0f)) * (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s13])) * (((((_t3 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t3 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s11]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s14])) * (((((_t4 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t4 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s12]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((_t5 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t5 : 0f)) * (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((ctx.values[_s3])) * ((((((ctx.values[_s15])) * (((((_t6 = ((ctx.values[_s3]))) != 0f ? (1.0f) / _t6 : 0f)) - ((ctx.values[_s8])))))) + ((((ctx.values[_s8])) * ((ctx.values[_s10]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((((ctx.values[_s3])) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + ((((ctx.values[_s3])) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((ctx.values[_s18])) + ((((ctx.values[_s3])) * ((ctx.values[_s10]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (((ctx.values[_s19])) + ((((ctx.values[_s3])) * ((ctx.values[_s9]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (ctx.values[_s1]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((ctx.values[_s9])) * (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((0.02f) + ((((ctx.values[_s15])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((3.1416f) + (1.57f))) + ((((((ctx.values[_s13])) + ((ctx.values[_s14])))) * (0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (ctx.values[_s19]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", (ctx.values[_s23]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((0.025f) * (((0.7f) + ((((ctx.values[_s9])) * (0.25f)))))))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mod");
_s1 = ctx.slotFor("y");
_s2 = ctx.slotFor("cx");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.1f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((ctx.values[_s1])) > (0.5f)) ? 1f : 0f)) != 0f ? ((-(1.0f))) : (2.0f)))));
}
}
}
