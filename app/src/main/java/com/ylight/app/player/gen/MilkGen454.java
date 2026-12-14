package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class MilkGen454 {
private MilkGen454() {}
public static void register(Map<String, Eel.Program> m) {
m.put("affected/yin - 100 - Through the ether - Bitcore Tweak.milk|M|init", new P0());
m.put("affected/yin - 100 - Through the ether - Bitcore Tweak.milk|M|frame", new P1());
m.put("affected/yin - 100 - Through the ether - Bitcore Tweak.milk|M|pixel", new P2());
}
public static final class P0 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("max_bass");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 1.2f)));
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
private int _s30;
private int _s31;
private int _s32;
private int _s33;
private int _s34;
private int _s35;
private int _s36;
private int _s37;
private int _s38;
private int _s39;
private int _s40;
private int _s41;
private int _s42;
private int _s43;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("mv_b");
_s1 = ctx.slotFor("wave_r");
_s2 = ctx.slotFor("mv_g");
_s3 = ctx.slotFor("wave_b");
_s4 = ctx.slotFor("mv_r");
_s5 = ctx.slotFor("wave_g");
_s6 = ctx.slotFor("bass");
_s7 = ctx.slotFor("b");
_s8 = ctx.slotFor("mid");
_s9 = ctx.slotFor("m");
_s10 = ctx.slotFor("treb");
_s11 = ctx.slotFor("t");
_s12 = ctx.slotFor("time");
_s13 = ctx.slotFor("bass_att");
_s14 = ctx.slotFor("q1");
_s15 = ctx.slotFor("q2");
_s16 = ctx.slotFor("q3");
_s17 = ctx.slotFor("endframe");
_s18 = ctx.slotFor("f");
_s19 = ctx.slotFor("beat_avg");
_s20 = ctx.slotFor("beat");
_s21 = ctx.slotFor("max_bass");
_s22 = ctx.slotFor("frame");
_s23 = ctx.slotFor("trig");
_s24 = ctx.slotFor("interval");
_s25 = ctx.slotFor("FPS");
_s26 = ctx.slotFor("q4");
_s27 = ctx.slotFor("wave_a");
_s28 = ctx.slotFor("rot");
_s29 = ctx.slotFor("ob_size");
_s30 = ctx.slotFor("ob_r");
_s31 = ctx.slotFor("ob_g");
_s32 = ctx.slotFor("ob_b");
_s33 = ctx.slotFor("ob_a");
_s34 = ctx.slotFor("mv_x");
_s35 = ctx.slotFor("zoom");
_s36 = ctx.slotFor("sure");
_s37 = ctx.slotFor("lastbeat");
_s38 = ctx.slotFor("pbass");
_s39 = ctx.slotFor("dbass");
_s40 = ctx.slotFor("maxdbass");
_s41 = ctx.slotFor("cheat");
_s42 = ctx.slotFor("sx");
_s43 = ctx.slotFor("monitor");
}
float _t0;
float _t1;
float _t2;
float _t3;
float _t4;
float _t5;
float _t6;
float _t7;
float _t8;
float _t9;
float _t10;
float _t11;
float _t12;
float _t13;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (ctx.values[_s0]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", (ctx.values[_s2]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (ctx.values[_s4]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", (Math.max((((ctx.values[_s6])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", (Math.max((((ctx.values[_s8])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s11, "=", (Math.max((((ctx.values[_s10])) - (1.0f)), 0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((0.6f) * ((Math.abs(((float) Math.sin((((((((ctx.values[_s12])) * (2.6f))) + (1.23f))) + (((float) Math.cos((((((ctx.values[_s12])) * (4.87f))) + (2.145f))))))))))))) + (((_t0 = (30.0f)) != 0f ? ((ctx.values[_s7])) / _t0 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((0.6f) * ((Math.abs(((float) Math.sin((((((((ctx.values[_s12])) * (4.451f))) + (2.89f))) + (((float) Math.cos((((((ctx.values[_s12])) * (3.74f))) + (0.78f))))))))))))) + (((_t1 = (30.0f)) != 0f ? ((ctx.values[_s9])) / _t1 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", ((((0.6f) * ((Math.abs(((float) Math.sin((((((((ctx.values[_s12])) * (3.845f))) + (1.23f))) + (((float) Math.cos((((((ctx.values[_s12])) * (2.6f))) + (3.0f))))))))))))) + (((_t2 = (30.0f)) != 0f ? ((ctx.values[_s11])) / _t2 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((3.14f) * (((float) Math.cos((((((((ctx.values[_s12])) * (1.45f))) + (1.54f))) + (((float) Math.cos((((((((ctx.values[_s13])) * (0.1f))) + ((ctx.values[_s12])))) + (3.22f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((3.14f) * (((float) Math.cos((((((((ctx.values[_s12])) * (2.4f))) + (2.69f))) + (((float) Math.cos((((((((ctx.values[_s13])) * (0.1f))) + ((ctx.values[_s12])))) + (0.65f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((_t3 = (50.0f)) != 0f ? ((ctx.values[_s12])) % _t3 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((ctx.values[_s17])) == (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((((((ctx.values[_s19])) == (0.0f)) ? 1f : 0f)) != 0f ? ((ctx.values[_s6])) : ((ctx.values[_s19]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s19, "=", ((_t4 = (2.0f)) != 0f ? ((((ctx.values[_s19])) + ((ctx.values[_s6])))) / _t4 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((ctx.values[_s20])) * (((((((ctx.values[_s18])) * ((ctx.values[_s13])))) > ((ctx.values[_s21]))) ? 1f : 0f)))) != 0f ? (((0.99f) * ((ctx.values[_s13])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", (((((((_t5 = (3000.0f)) != 0f ? ((ctx.values[_s22])) % _t5 : 0f)) == (0.0f)) ? 1f : 0f)) != 0f ? (((0.8f) * ((ctx.values[_s21])))) : ((((ctx.values[_s21])) * (0.9999f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((ctx.values[_s21])) > (((10.0f) * ((ctx.values[_s19]))))) ? 1f : 0f)) != 0f ? (((10.0f) * ((ctx.values[_s19])))) : ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((((ctx.values[_s20])) == (1.0f)) ? 1f : 0f)) * (((((ctx.values[_s13])) > ((ctx.values[_s21]))) ? 1f : 0f)))) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((((ctx.values[_s23])) == (1.0f)) ? 1f : 0f)) * (((((ctx.values[_s17])) == (0.0f)) ? 1f : 0f)))) != 0f ? ((((ctx.values[_s22])) + (((4.0f) * ((Math.min((ctx.values[_s24]), (ctx.values[_s25])))))))) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", ((((((ctx.values[_s22])) == ((ctx.values[_s17]))) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s23]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s17, "=", ((((((ctx.values[_s22])) > ((ctx.values[_s17]))) ? 1f : 0f)) != 0f ? (0.0f) : ((ctx.values[_s17]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s26, "=", ((((((ctx.values[_s17])) > (0.0f)) ? 1f : 0f)) != 0f ? (1.0f) : (0.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s27, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", ((0.1f) * (((float) Math.sin((((((ctx.values[_s12])) * (1.53f))) + (((float) Math.cos((((((ctx.values[_s12])) * (4.676f))) + (3.43f)))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s28, "=", (((ctx.values[_s28])) * (((1.0f) + (((0.4f) * ((ctx.values[_s26]))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s29, "=", ((0.3f) + (((0.7f) * ((Math.abs(((float) Math.cos((((((((ctx.values[_s12])) * (2.45f))) + (1.566f))) + (((float) Math.sin((((((ctx.values[_s12])) * (5.0f))) + (2.43f)))))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s30, "=", (((ctx.values[_s4])) * (((_t6 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t6 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s31, "=", (((ctx.values[_s2])) * (((_t7 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t7 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s32, "=", (((ctx.values[_s0])) * (((_t8 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t8 : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s33, "=", ((0.05f) * ((Math.abs(((float) Math.cos((((((((ctx.values[_s12])) * (2.45f))) + (1.566f))) + (((float) Math.sin((((ctx.values[_s12])) + (2.0f)))))))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s34, "=", ((((((ctx.values[_s26])) == (1.0f)) ? 1f : 0f)) != 0f ? (((54.0f) + (((10.0f) * (((float) Math.cos((((ctx.values[_s12])) * (10.0f))))))))) : (64.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((((((EelRuntime.rand(ctx, ((40.0f) + (((60.0f) * ((ctx.values[_s26])))))))) == (25.0f)) ? 1f : 0f)) != 0f ? (1.6f) : ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", ((((((ctx.values[_s36])) == (0.0f)) ? 1f : 0f)) != 0f ? (0.6f) : ((ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", ((((((ctx.values[_s24])) == (0.0f)) ? 1f : 0f)) != 0f ? (40.0f) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", ((((((ctx.values[_s37])) == (0.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s22])) - ((ctx.values[_s25])))) : ((ctx.values[_s37]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s39, "=", ((_t9 = ((ctx.values[_s25]))) != 0f ? ((((ctx.values[_s6])) - ((ctx.values[_s38])))) / _t9 : 0f))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", ((((((ctx.values[_s39])) > (((0.6f) * ((ctx.values[_s40]))))) ? 1f : 0f)) * (((((((ctx.values[_s22])) - ((ctx.values[_s37])))) > (((_t10 = (3.0f)) != 0f ? ((ctx.values[_s25])) / _t10 : 0f))) ? 1f : 0f))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((((ctx.values[_s20])) * (((((Math.abs((((ctx.values[_s22])) - ((((ctx.values[_s24])) + ((ctx.values[_s37])))))))) < (((_t11 = (5.0f)) != 0f ? ((ctx.values[_s25])) / _t11 : 0f))) ? 1f : 0f)))) != 0f ? ((Math.min(((0.095f) + ((ctx.values[_s36]))), 1.0f))) : ((((((ctx.values[_s20])) * ((((ctx.values[_s36])) - (0.095f))))) + (((((((1.0f) - ((ctx.values[_s20])))) * ((ctx.values[_s36])))) * (0.9996f)))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (Math.max(0.5f, (ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", ((((((((ctx.values[_s22])) > ((((((ctx.values[_s37])) + ((ctx.values[_s24])))) + (((float) (int) (((_t12 = (10.0f)) != 0f ? ((ctx.values[_s25])) / _t12 : 0f))))))) ? 1f : 0f)) * (((((ctx.values[_s36])) > (0.91f)) ? 1f : 0f)))) != 0f ? (1.0f) : ((ctx.values[_s41]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s20, "=", (((ctx.values[_s41])) != 0f ? (1.0f) : ((ctx.values[_s20]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s36, "=", (((ctx.values[_s41])) != 0f ? (((0.95f) * ((ctx.values[_s36])))) : ((ctx.values[_s36]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (Math.max((((ctx.values[_s40])) * (0.999f)), (ctx.values[_s39]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (Math.max(0.012f, (ctx.values[_s40]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s40, "=", (Math.min(0.02f, (ctx.values[_s40]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s24, "=", (((ctx.values[_s20])) != 0f ? ((((ctx.values[_s22])) - ((ctx.values[_s37])))) : ((ctx.values[_s24]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s37, "=", (((ctx.values[_s20])) != 0f ? ((((ctx.values[_s22])) - ((((ctx.values[_s41])) * (((float) (int) (((_t13 = (10.0f)) != 0f ? ((ctx.values[_s25])) / _t13 : 0f)))))))) : ((ctx.values[_s37]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s41, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s38, "=", (ctx.values[_s6]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s35, "=", ((((((ctx.values[_s20])) == (1.0f)) ? 1f : 0f)) != 0f ? ((((ctx.values[_s35])) + ((((ctx.values[_s6])) * (0.7f))))) : ((ctx.values[_s35]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s43, "=", (ctx.values[_s42]))));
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ang");
_s1 = ctx.slotFor("q1");
_s2 = ctx.slotFor("rad");
_s3 = ctx.slotFor("dx");
_s4 = ctx.slotFor("q4");
_s5 = ctx.slotFor("dy");
_s6 = ctx.slotFor("zoom");
_s7 = ctx.slotFor("bass");
_s8 = ctx.slotFor("q2");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s1])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.02f) * ((ctx.values[_s2])))) * (((float) Math.sin((ctx.values[_s1])))))))))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s1])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.02f) * ((ctx.values[_s2])))) * (((float) Math.cos((ctx.values[_s1])))))))))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s1])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s6])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.2f) * ((ctx.values[_s2])))) * ((ctx.values[_s7])))))))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s8])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s3])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.02f) * ((ctx.values[_s2])))) * (((float) Math.sin((ctx.values[_s8])))))))))) : ((ctx.values[_s3]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s8])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s5])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.02f) * ((ctx.values[_s2])))) * (((float) Math.cos((ctx.values[_s8])))))))))) : ((ctx.values[_s5]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((((Math.abs((((ctx.values[_s0])) - ((ctx.values[_s8])))))) < (((0.4f) * (((float) Math.sqrt(Math.max(0f, (ctx.values[_s2])))))))) ? 1f : 0f)) != 0f ? ((((ctx.values[_s6])) + (((((1.0f) - ((ctx.values[_s4])))) * (((((0.2f) * ((ctx.values[_s2])))) * ((ctx.values[_s7])))))))) : ((ctx.values[_s6]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", (((((ctx.values[_s6])) - (((((((1.0f) - ((ctx.values[_s4])))) * (0.04f))) * ((ctx.values[_s2])))))) + ((((ctx.values[_s4])) * (0.1f)))))));
}
}
}
