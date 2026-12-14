package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen379 {
private MilkGen379() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Zylot - Star Ornament.milk|M|frame", new P0());
m.put("Zylot - Star Ornament.milk|M|pixel", new P1());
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
_s0 = ctx.slotFor("warp");
_s1 = ctx.slotFor("decay");
_s2 = ctx.slotFor("bass");
_s3 = ctx.slotFor("mid");
_s4 = ctx.slotFor("att");
_s5 = ctx.slotFor("vol");
_s6 = ctx.slotFor("frame");
_s7 = ctx.slotFor("bass_att");
_s8 = ctx.slotFor("xamptarg");
_s9 = ctx.slotFor("xamp");
_s10 = ctx.slotFor("xpos");
_s11 = ctx.slotFor("xspeed");
_s12 = ctx.slotFor("xdir");
_s13 = ctx.slotFor("xaccel");
_s14 = ctx.slotFor("treb_att");
_s15 = ctx.slotFor("yamptarg");
_s16 = ctx.slotFor("yamp");
_s17 = ctx.slotFor("ypos");
_s18 = ctx.slotFor("yspeed");
_s19 = ctx.slotFor("ydir");
_s20 = ctx.slotFor("yaccel");
_s21 = ctx.slotFor("q1");
_s22 = ctx.slotFor("q2");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.92f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((_t0 = (6.0f)) != 0f ? ((((((ctx.values[_s2])) + ((ctx.values[_s3])))) + ((ctx.values[_s4])))) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((((_t1 = (15.0f)) != 0f ? ((ctx.values[_s6])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.5f) * ((ctx.values[_s5])))) * ((ctx.values[_s7]))), 0.5f))) : ((ctx.values[_s8]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (((ctx.values[_s9])) + (((0.5f) * ((((ctx.values[_s8])) - ((ctx.values[_s9]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", ((((((Math.abs((ctx.values[_s10])))) > ((ctx.values[_s9]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s10])))))) : (((((((Math.abs((ctx.values[_s11])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s10])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((((((ctx.values[_s12])) * ((ctx.values[_s9])))) - ((ctx.values[_s10])))) - ((((((ctx.values[_s11])) * (0.055f))) * (((((Math.abs((ctx.values[_s10])))) < ((ctx.values[_s9]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((((((ctx.values[_s11])) + ((((ctx.values[_s12])) * ((ctx.values[_s9])))))) - ((ctx.values[_s10])))) - ((((((ctx.values[_s11])) * (0.055f))) * (((((Math.abs((ctx.values[_s10])))) < ((ctx.values[_s9]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s10])) + (((0.001f) * ((ctx.values[_s11]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((((_t2 = (15.0f)) != 0f ? ((ctx.values[_s6])) % _t2 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? ((Math.min(((((0.3f) * ((ctx.values[_s5])))) * ((ctx.values[_s14]))), 0.5f))) : ((ctx.values[_s15]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + (((0.5f) * ((((ctx.values[_s15])) - ((ctx.values[_s16]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((Math.abs((ctx.values[_s17])))) > ((ctx.values[_s16]))) ? 1f : 0f)) != 0f ? ((-((EelRuntime.sgn((ctx.values[_s17])))))) : (((((((Math.abs((ctx.values[_s18])))) < (0.1f)) ? 1f : 0f)) != 0f ? (((((2.0f) * (((((ctx.values[_s17])) > (0.0f)) ? 1f : 0f)))) - (1.0f))) : ((ctx.values[_s19]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((((((ctx.values[_s19])) * ((ctx.values[_s16])))) - ((ctx.values[_s17])))) - ((((((ctx.values[_s18])) * (0.055f))) * (((((Math.abs((ctx.values[_s17])))) < ((ctx.values[_s16]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (((((((ctx.values[_s18])) + ((((ctx.values[_s19])) * ((ctx.values[_s16])))))) - ((ctx.values[_s17])))) - ((((((ctx.values[_s18])) * (0.055f))) * (((((Math.abs((ctx.values[_s17])))) < ((ctx.values[_s16]))) ? 1f : 0f))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (((ctx.values[_s17])) + (((0.001f) * ((ctx.values[_s18]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (ctx.values[_s17]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (ctx.values[_s10]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("zoom");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("q2");
_s3 = ctx.slotFor("rad");
_s4 = ctx.slotFor("treb");
_s5 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) + ((((((ctx.values[_s1])) * ((ctx.values[_s2])))) * (2.0f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((10.0f) + ((((((ctx.values[_s3])) * ((ctx.values[_s4])))) * (0.1f)))))));
}
}
}
