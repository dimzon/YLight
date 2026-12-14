package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen238 {
private MilkGen238() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Redi Jedi - off the fadar.milk|M|init", new P0());
m.put("Redi Jedi - off the fadar.milk|M|frame", new P1());
m.put("Redi Jedi - off the fadar.milk|M|pixel", new P2());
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
_s0 = ctx.slotFor("beatrate");
_s1 = ctx.slotFor("avgbeatrate");
_s2 = ctx.slotFor("bbtime");
_s3 = ctx.slotFor("lbbtime");
_s4 = ctx.slotFor("avgdb");
_s5 = ctx.slotFor("vol");
_s6 = ctx.slotFor("avgvol");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 5.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", 0.5f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", 0.2f)));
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
private int _s27;
private int _s28;
private int _s29;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("bass");
_s1 = ctx.slotFor("lbass");
_s2 = ctx.slotFor("fps");
_s3 = ctx.slotFor("db");
_s4 = ctx.slotFor("avgdb");
_s5 = ctx.slotFor("rawbeatb");
_s6 = ctx.slotFor("time");
_s7 = ctx.slotFor("lbbtime");
_s8 = ctx.slotFor("avgbeatrate");
_s9 = ctx.slotFor("bass_att");
_s10 = ctx.slotFor("beatb");
_s11 = ctx.slotFor("bbtime");
_s12 = ctx.slotFor("beatrate");
_s13 = ctx.slotFor("bc");
_s14 = ctx.slotFor("vol");
_s15 = ctx.slotFor("avgvol");
_s16 = ctx.slotFor("mtime");
_s17 = ctx.slotFor("q2");
_s18 = ctx.slotFor("q1");
_s19 = ctx.slotFor("q3");
_s20 = ctx.slotFor("q4");
_s21 = ctx.slotFor("q5");
_s22 = ctx.slotFor("zoom");
_s23 = ctx.slotFor("decay");
_s24 = ctx.slotFor("warp");
_s25 = ctx.slotFor("wrap");
_s26 = ctx.slotFor("ob_r");
_s27 = ctx.slotFor("treb");
_s28 = ctx.slotFor("ob_g");
_s29 = ctx.slotFor("ob_b");
}
float _t0;
float _t1;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (((((ctx.values[_s0])) - ((ctx.values[_s1])))) * ((ctx.values[_s2]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", (((((ctx.values[_s4])) * (0.99f))) + ((((Math.abs((ctx.values[_s3])))) * (0.01f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((ctx.values[_s3])) > ((((ctx.values[_s4])) * (2.0f)))) ? 1f : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((((ctx.values[_s5])) * (((((((ctx.values[_s6])) - ((ctx.values[_s7])))) > (((0.75f) * ((ctx.values[_s8]))))) ? 1f : 0f)))) * (((((ctx.values[_s9])) > (0.3f)) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (((ctx.values[_s6])) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((((ctx.values[_s10])) * ((((ctx.values[_s11])) - ((ctx.values[_s7])))))) + (((((1.0f) - ((ctx.values[_s10])))) * ((ctx.values[_s12]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", (((((ctx.values[_s10])) * ((((((ctx.values[_s8])) * (0.999f))) + ((((ctx.values[_s12])) * (0.001f))))))) + (((((1.0f) - ((ctx.values[_s10])))) * ((ctx.values[_s8]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (((((ctx.values[_s6])) * ((ctx.values[_s10])))) + (((((1.0f) - ((ctx.values[_s10])))) * ((ctx.values[_s7]))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", (((ctx.values[_s13])) + ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", (((((ctx.values[_s5])) * ((((ctx.values[_s3])) - ((ctx.values[_s4])))))) * (0.01f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", (((((ctx.values[_s15])) * (0.99f))) + ((((ctx.values[_s14])) * (0.05f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", (((ctx.values[_s16])) + ((Math.min((((ctx.values[_s15])) * (0.5f)), 0.25f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", (ctx.values[_s16]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", (ctx.values[_s10]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", (ctx.values[_s3]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((_t0 = ((ctx.values[_s8]))) != 0f ? (60.0f) / _t0 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((_t1 = (4.0f)) != 0f ? ((ctx.values[_s13])) % _t1 : 0f)) == (0.0f)) ? 1f : 0f)) * ((ctx.values[_s10]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", 0.99f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s25, "=", 1.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((float) Math.sin((((((ctx.values[_s17])) * (0.01f))) + ((((ctx.values[_s0])) * (0.01f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((((((float) Math.cos((((((((ctx.values[_s17])) * (0.001f))) * ((ctx.values[_s20])))) + ((((ctx.values[_s27])) * (0.01f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((((((float) Math.sin((((((ctx.values[_s6])) * (0.001f))) * ((ctx.values[_s20])))))) * (0.5f))) + (0.5f)))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("q2");
_s1 = ctx.slotFor("treb_att");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("zoom");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("bass_att");
_s6 = ctx.slotFor("rot");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((1.0f) + (((((float) Math.sin((((ctx.values[_s0])) + ((((((ctx.values[_s1])) * (6.0f))) * ((ctx.values[_s2])))))))) * (0.1f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.sin((((((((ctx.values[_s0])) * (0.05f))) * ((ctx.values[_s4])))) + ((((((ctx.values[_s5])) * (3.0f))) * ((ctx.values[_s2])))))))) * (0.1f)))));
}
}
}
