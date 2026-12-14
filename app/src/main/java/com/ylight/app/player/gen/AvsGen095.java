package com.ylight.app.player.gen;
import com.ylight.app.player.Eel;
import com.ylight.app.player.EelRuntime;
import java.util.Map;
public final class AvsGen095 {
private AvsGen095() {}
public static void register(Map<String, Eel.Program> m) {
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.1|0", new P0());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.1|1", new P1());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.1|2", new P2());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.1|3", new P3());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.3|0", new P4());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.3|1", new P5());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.3|2", new P6());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F1.3|3", new P7());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F3|0", new P8());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F3|1", new P9());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F3|2", new P10());
m.put("Winamp 5 Picks/UnConeD - TC Plasma.avs|F3|3", new P11());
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
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("y");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("go");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("bo");
_s9 = ctx.slotFor("blue");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.2f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((_t0 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t0 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((_t1 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s6])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t1 : 0f)) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((_t2 = (2.0f)) != 0f ? (((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((ctx.values[_s1])) * (2.0f))))))) / _t2 : 0f)) + (0.5f)))));
}
}
public static final class P1 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("aa");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
}
}
public static final class P2 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("aa");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
}
}
public static final class P3 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
}
}
public static final class P4 implements Eel.Program {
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
_s0 = ctx.slotFor("y");
_s1 = ctx.slotFor("i");
_s2 = ctx.slotFor("x");
_s3 = ctx.slotFor("t");
_s4 = ctx.slotFor("ro");
_s5 = ctx.slotFor("red");
_s6 = ctx.slotFor("go");
_s7 = ctx.slotFor("green");
_s8 = ctx.slotFor("bo");
_s9 = ctx.slotFor("blue");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((((ctx.values[_s1])) * (0.5f))) - (0.1f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s4])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s6])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s9, "=", ((((((float) Math.sin((((((ctx.values[_s3])) + ((ctx.values[_s8])))) + ((((ctx.values[_s1])) * (2.0f))))))) * (0.5f))) + (0.5f)))));
}
}
public static final class P5 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
_s1 = ctx.slotFor("aa");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) - (0.05f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((ctx.values[_s1])) * (0.7f)))));
}
}
public static final class P6 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("aa");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
float _t0;
float _t1;
float _t2;
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", ((((_t0 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t0 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((_t1 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t1 : 0f)) * (6.28f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((_t2 = (100.0f)) != 0f ? ((EelRuntime.rand(ctx, 100.0f))) / _t2 : 0f)) * (6.28f)))));
}
}
public static final class P7 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("n");
_s1 = ctx.slotFor("ro");
_s2 = ctx.slotFor("go");
_s3 = ctx.slotFor("bo");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 50.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", 0.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", 2.0f)));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", 4.0f)));
}
}
public static final class P8 implements Eel.Program {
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
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("x");
_s1 = ctx.slotFor("cx");
_s2 = ctx.slotFor("x1");
_s3 = ctx.slotFor("y");
_s4 = ctx.slotFor("cy");
_s5 = ctx.slotFor("y1");
_s6 = ctx.slotFor("d1");
_s7 = ctx.slotFor("t");
_s8 = ctx.slotFor("r1");
_s9 = ctx.slotFor("bx");
_s10 = ctx.slotFor("x2");
_s11 = ctx.slotFor("by");
_s12 = ctx.slotFor("y2");
_s13 = ctx.slotFor("d2");
_s14 = ctx.slotFor("r2");
_s15 = ctx.slotFor("aa");
_s16 = ctx.slotFor("bb");
_s17 = ctx.slotFor("dy");
_s18 = ctx.slotFor("cc");
_s19 = ctx.slotFor("dx");
_s20 = ctx.slotFor("d");
_s21 = ctx.slotFor("dd");
_s22 = ctx.slotFor("alpha");
_s23 = ctx.slotFor("pa");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", (((ctx.values[_s0])) - ((ctx.values[_s1]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", (((ctx.values[_s3])) - ((ctx.values[_s4]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s2])))) + ((EelRuntime.sqr((ctx.values[_s5])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s8, "=", ((((float) Math.atan2((ctx.values[_s5]), (-((ctx.values[_s2])))))) + ((((ctx.values[_s7])) * (0.141f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s10, "=", (((ctx.values[_s0])) - ((ctx.values[_s9]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s12, "=", (((ctx.values[_s3])) - ((ctx.values[_s11]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s13, "=", ((float) Math.sqrt(Math.max(0f, (((EelRuntime.sqr((ctx.values[_s10])))) + ((EelRuntime.sqr((ctx.values[_s12])))))))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s14, "=", ((((float) Math.atan2((ctx.values[_s12]), (-((ctx.values[_s10])))))) - ((((ctx.values[_s7])) * (0.0791f)))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s15, "=", ((((((float) Math.sin((((((((ctx.values[_s2])) * (2.5f))) + (((float) Math.sin((((((ctx.values[_s3])) * ((ctx.values[_s0])))) * (((float) Math.sin((((((ctx.values[_s14])) * (0.5f))) + ((ctx.values[_s7])))))))))))) + ((ctx.values[_s7])))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s16, "=", ((((((float) Math.sin((((((((ctx.values[_s6])) * (3.0f))) + (((((float) Math.cos((((((((ctx.values[_s3])) + ((ctx.values[_s0])))) + ((((ctx.values[_s7])) * (0.7419f))))) * (3.0f))))) * (0.5f))))) + (((float) Math.sin((((((ctx.values[_s14])) * (0.1f))) + ((((ctx.values[_s7])) * (0.3791f))))))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s18, "=", ((((((float) Math.cos((((((ctx.values[_s13])) * (3.0f))) + (((float) Math.cos((((((((ctx.values[_s8])) * (0.1f))) + ((((ctx.values[_s3])) * (3.0f))))) + ((ctx.values[_s17])))))))))) * (0.5f))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s21, "=", ((((((((float) Math.cos((((((((ctx.values[_s0])) + ((ctx.values[_s19])))) + ((ctx.values[_s7])))) + ((ctx.values[_s6])))))) * (0.25f))) + (((((float) Math.sin((((((ctx.values[_s7])) + ((((ctx.values[_s20])) * (2.0f))))) + ((ctx.values[_s12])))))) * (0.25f))))) + (0.5f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s23, "=", (ctx.values[_s22]))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", (((((((ctx.values[_s15])) * ((ctx.values[_s16])))) * ((ctx.values[_s18])))) * ((ctx.values[_s21]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s22, "=", ((((float) Math.pow((((((ctx.values[_s23])) + ((((ctx.values[_s22])) * (15.0f))))) * (0.0625f)), 0.2f))) - (0.2f)))));
}
}
public static final class P9 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
private int _s1;
private int _s2;
private int _s3;
private int _s4;
private int _s5;
private int _s6;
private int _s7;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
_s1 = ctx.slotFor("t");
_s2 = ctx.slotFor("cx");
_s3 = ctx.slotFor("cy");
_s4 = ctx.slotFor("bx");
_s5 = ctx.slotFor("by");
_s6 = ctx.slotFor("dx");
_s7 = ctx.slotFor("dy");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (((ctx.values[_s0])) * (0.8f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s1, "=", (((((ctx.values[_s1])) - (0.05f))) - ((ctx.values[_s0]))))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s2, "=", ((((((((((float) Math.cos((((ctx.values[_s1])) * (0.97f))))) * (((float) Math.sin((((ctx.values[_s1])) * (0.371f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.129f))))))))) * (3.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s3, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * (0.771f))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.771f))))))) * (((float) Math.cos(((float) Math.sin((((((ctx.values[_s1])) * (0.179f))) + (1.0f))))))))) * (3.0f))) - (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s4, "=", ((((((((((float) Math.sin((((ctx.values[_s1])) * (0.197f))))) * (((float) Math.sin((((ctx.values[_s1])) * (0.873f))))))) * (((float) Math.cos(((float) Math.sin((((ctx.values[_s1])) * (0.129f))))))))) * (3.0f))) + (3.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s5, "=", ((((((((((float) Math.cos((((ctx.values[_s1])) * (0.476f))))) * (((float) Math.cos((((ctx.values[_s1])) * (0.431f))))))) * (((float) Math.cos(((float) Math.sin((((((ctx.values[_s1])) * (0.291f))) + (2.0f))))))))) * (3.0f))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s6, "=", ((((float) Math.cos((((ctx.values[_s1])) * (0.4771f))))) + (2.0f)))));
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s7, "=", ((((float) Math.sin((((ctx.values[_s1])) * (0.491f))))) + (3.0f)))));
}
}
public static final class P10 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("ti");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", 0.2f)));
}
}
public static final class P11 implements Eel.Program {
private Eel.Context _ctx;
private int _s0;
public void exec(Eel.Context ctx) {
if (ctx != _ctx) {
_ctx = ctx;
_s0 = ctx.slotFor("t");
}
EelRuntime.touch((EelRuntime.assignVar(ctx, 0, -1, _s0, "=", (EelRuntime.rand(ctx, 100.0f)))));
}
}
}
